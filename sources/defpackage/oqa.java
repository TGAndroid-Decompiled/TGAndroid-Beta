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
public abstract class oqa extends FrameLayout implements kvb, ut7, oh3, wd9 {
    public byte A0;
    public boolean A1;
    public final Drawable B0;
    public boolean B1;
    public boolean C0;
    public int C1;
    public final NumberTextView D0;
    public int D1;
    public final wn4 E;
    public final LinearLayout E0;
    public VelocityTracker E1;
    public final boolean F;
    public final ImageView F0;
    public boolean F1;
    public final long G;
    public final je0 G0;
    public final dpa G1;
    public final a H;
    public final ArrayList H0;
    public uk5 H1;
    public final ata I;
    public final ArrayList I0;
    public final nvb I1;
    public final hta J;
    public final ArrayList J0;
    public final n35 J1;
    public final voa K;
    public final ArrayList K0;
    public final zfa K1;
    public final iqa L;
    public final loa L0;
    public boolean L1;
    public final cqa M;
    public final ioa M0;
    public final io M1;
    public final bqa N;
    public final km1 N0;
    public ArrayList N1;
    public final bqa O;
    public AnimatorSet O0;
    public j69 O1;
    public final bqa P;
    public final nma P0;
    public final dta P1;
    public final xpa Q;
    public final ArrayList Q0;
    public int Q1;
    public final epa R;
    public float R0;
    public boolean R1;
    public final cpa S;
    public final am3 S0;
    public int S1;
    public final apa T;
    public final FrameLayout T0;
    public AnimatorSet T1;
    public final zpa U;
    public final hoa U0;
    public final SparseArray U1;
    public final aqa V;
    public final int V0;
    public long V1;
    public final woa W;
    public final Paint W0;
    public boolean W1;
    public boolean X0;
    public int X1;
    public boolean Y0;
    public final soa Y1;
    public wb9 Z0;
    public odb Z1;
    public boolean a;
    public final lna a0;
    public final int[] a1;
    public float a2;
    public boolean b;
    public final mna b0;
    public int b1;
    public boolean b2;
    public boolean c;
    public final pna c0;
    public final SparseArray[] c1;
    public SpannableStringBuilder c2;
    public boolean d;
    public final bpa d0;
    public int d1;
    public int d2;
    public int e;
    public final yy5 e0;
    public boolean e1;
    public npa e2;
    public int f;
    public final yoa f0;
    public long f1;
    public nm0 f2;
    public final lqa g0;
    public TLRPC.ChatFull g1;
    public px8 g2;
    public float h;
    public final jna h0;
    public TLRPC.UserFull h1;
    public boolean h2;
    public final lqa i0;
    public AnimatorSet i1;
    public int i2;
    public final kpa j0;
    public boolean j1;
    public int j2;
    public final kpa k0;
    public boolean k1;
    public int k2;
    public final kpa l0;
    public boolean l1;
    public int l2;
    public final hpa m0;
    public final long m1;
    public t25 m2;
    public float n;
    public final jpa[] n0;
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
    public final vna u1;
    public int u2;
    public final g99 v0;
    public float v1;
    public boolean v2;
    public int w;
    public final t7 w0;
    public final dqa[] w1;
    public int w2;
    public int x;
    public final t7 x0;
    public final gqa x1;
    public int x2;
    public final Rect y;
    public final t7 y0;
    public final e y1;
    public final t7 z0;
    public int z1;
    public static final int[] y2 = {0, 1, 2, 4};
    public static final ci3 z2 = new ci3((byte) 3);
    public static final int A2 = ul.M(7.0f);
    public static final int B2 = ul.M(7.0f) + ul.M(14.0f);

    public oqa(android.content.Context r34, long r35, defpackage.gqa r37, int r38, java.util.ArrayList r39, org.telegram.tgnet.TLRPC.ChatFull r40, org.telegram.tgnet.TLRPC.UserFull r41, int r42, int r43, org.telegram.ui.ActionBar.e r44, defpackage.dpa r45, int r46, defpackage.nvb r47, defpackage.nm0 r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oqa.<init>(android.content.Context, long, gqa, int, java.util.ArrayList, org.telegram.tgnet.TLRPC$ChatFull, org.telegram.tgnet.TLRPC$UserFull, int, int, org.telegram.ui.ActionBar.e, dpa, int, nvb, nm0):void");
    }

    public static qi H(int i, long j, nvb nvbVar, Context context) {
        qi qiVar = new qi(context, nvbVar);
        ImageView imageView = (ImageView) qiVar.d;
        TextView textView = (TextView) qiVar.c;
        if (i == 0) {
            if (ai3.B(j)) {
                textView.setText(fg6.M0(2131747875, null));
                return qiVar;
            }
            textView.setText(fg6.M0(2131747877, null));
            return qiVar;
        } else if (i == 1) {
            if (ai3.B(j)) {
                textView.setText(fg6.M0(2131747836, null));
                return qiVar;
            }
            textView.setText(fg6.M0(2131747837, null));
            return qiVar;
        } else if (i == 2) {
            if (ai3.B(j)) {
                textView.setText(fg6.M0(2131747831, null));
                return qiVar;
            }
            textView.setText(fg6.M0(2131747832, null));
            return qiVar;
        } else if (i == 3) {
            if (ai3.B(j)) {
                textView.setText(fg6.M0(2131747833, null));
                return qiVar;
            }
            textView.setText(fg6.M0(2131747834, null));
            return qiVar;
        } else if (i == 4) {
            if (ai3.B(j)) {
                textView.setText(fg6.M0(2131747838, null));
                return qiVar;
            }
            textView.setText(fg6.M0(2131747839, null));
            return qiVar;
        } else if (i == 5) {
            if (ai3.B(j)) {
                textView.setText(fg6.M0(2131747835, null));
                return qiVar;
            }
            textView.setText(fg6.M0(2131747887, null));
            return qiVar;
        } else if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(fg6.M0(2131747885, null));
            return qiVar;
        } else {
            if (i == 7) {
                imageView.setImageDrawable(null);
                textView.setText("");
            }
            return qiVar;
        }
    }

    public static int S(View view) {
        if (view instanceof sqa) {
            return ((sqa) view).getMessageId();
        }
        if (view instanceof hma) {
            return ((hma) view).getMessage().f1();
        }
        if (view instanceof cma) {
            return ((cma) view).getMessage().f1();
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

    public static vdb b(oqa oqaVar) {
        return oqaVar.getStoriesController();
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
        if (se2.b0(this.y1.getCurrentAccount(), this.m1)) {
            return this.G;
        }
        return 0L;
    }

    private lqa getReorderingAlbumAdapter() {
        return y1(x1(getClosestTab())).c;
    }

    public vdb getStoriesController() {
        return qh7.s1(this.y1.getCurrentAccount()).O1();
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

    public static void q1(jpa jpaVar, dqa[] dqaVarArr, boolean z) {
        b4a b4aVar;
        if (z) {
            if (fma.q1 > 0 && jpaVar.G == null && !jpaVar.I && jpaVar.h.getFastScroll() != null && jpaVar.h.getFastScroll().b0 && jpaVar.h.getFastScroll().getVisibility() == 0 && dqaVarArr[0].e() >= 50) {
                int i = fma.q1;
                int i2 = i - 1;
                if (i != i2) {
                    fma.q1 = i2;
                    org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", fma.q1).apply();
                }
                jpaVar.I = true;
                Context context = jpaVar.getContext();
                gy8 gy8Var = new gy8(context, (byte) 7);
                TextView textView = new TextView(context);
                xg4.u(14.0f, 2131745081, 1, textView, null);
                textView.setMaxLines(3);
                int i3 = svb.gg;
                qwb.X(textView, i3, null);
                int M = ul.M(6.0f);
                int i4 = svb.hg;
                ShapeDrawable b0 = svb.b0(M, svb.x0(null, i4, false));
                mwb M2 = qwb.M(i4);
                gy8Var.setBackground(b0);
                qwb.j(gy8Var, b0, M2, null, null);
                gy8Var.addView(textView, n0f.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
                ?? view = new View(context);
                view.a = new Random();
                Paint paint = new Paint(1);
                view.b = paint;
                Paint paint2 = new Paint(1);
                view.c = paint2;
                view.f = 1.0f;
                view.h = 0.0f;
                paint.setColor(qo2.o(svb.x0(null, i3, false), 76));
                paint2.setColor(svb.x0(null, i3, false));
                Paint paint3 = new Paint();
                view.d = paint3;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint3.setShader(new LinearGradient(0.0f, ul.M(4.0f), 0.0f, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
                PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
                paint3.setXfermode(new PorterDuffXfermode(mode));
                Paint paint4 = new Paint();
                view.e = paint4;
                paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, ul.M(4.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
                paint4.setXfermode(new PorterDuffXfermode(mode));
                gy8Var.addView((View) view, n0f.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                jpaVar.G = gy8Var;
                jpaVar.addView(gy8Var, n0f.c(-2.0f, -2));
                jpaVar.G.setAlpha(0.0f);
                jpaVar.G.setScaleX(0.8f);
                jpaVar.G.setScaleY(0.8f);
                jpaVar.G.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                jpaVar.invalidate();
                b4a b4aVar2 = new b4a(jpaVar, gy8Var, (byte) 18);
                jpaVar.H = b4aVar2;
                ul.f3(b4aVar2, 4000L);
            }
        } else if (jpaVar.G != null && (b4aVar = jpaVar.H) != null) {
            ul.r(b4aVar);
            jpaVar.H.run();
            jpaVar.H = null;
            jpaVar.G = null;
        }
    }

    public void setHeaderEnabled(boolean z) {
        ata ataVar = this.I;
        if (ataVar != null) {
            ataVar.setEnabled(z);
        } else {
            this.H.setEnabled(z);
        }
    }

    private void setPageOverscan(ipa ipaVar) {
        if (this.h2 && ipaVar != null) {
            ipaVar.k3 = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ipaVar.getLayoutParams();
            if (marginLayoutParams != null) {
                int i = marginLayoutParams.topMargin;
                int i2 = -this.j2;
                if (i != i2 || marginLayoutParams.bottomMargin != (-this.k2)) {
                    marginLayoutParams.topMargin = i2;
                    marginLayoutParams.bottomMargin = -this.k2;
                    ipaVar.setLayoutParams(marginLayoutParams);
                }
            }
        }
    }

    public void setReorderSaveShown(boolean z) {
        float f;
        float f2;
        dta dtaVar = this.P1;
        if (dtaVar != null) {
            dtaVar.c(z, true);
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
        scaleX.scaleY(f3).withEndAction(new yma(this, z, (byte) 1)).start();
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

    public final void A(defpackage.jpa r34, defpackage.ce9 r35, defpackage.l96 r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oqa.A(jpa, ce9, l96):void");
    }

    public final void A0(String str) {
        getStoriesController().q(this.m1, str, new hna(this, (byte) 0));
    }

    public final lqa A1(int i) {
        nqa z1;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oqa.B(android.view.MotionEvent):boolean");
    }

    public final void B0(TL_stories.StoryItem storyItem, pdb pdbVar) {
        getStoriesController().b(pdbVar.a, this.m1, storyItem);
        ul.f3(new b4a(this, pdbVar, (byte) 20), 100L);
    }

    public final lqa B1(int i) {
        nqa z1;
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
                ((hta) t7Var).Y(z5, z);
            }
            hta htaVar = this.J;
            if (htaVar != null) {
                if (z4 && r() && !n0() && h0(closestTab)) {
                    z6 = true;
                }
                htaVar.Y(z6, z3);
            }
        }
    }

    public final void C0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.m1, str, new iy9(this, storyItem, (byte) 6));
    }

    public final int C1(ie9 ie9Var) {
        if (ie9Var == this.f0) {
            return 8;
        }
        if (ie9Var == this.h0) {
            return 9;
        }
        for (nqa nqaVar : this.r2.values()) {
            if (nqaVar.c == ie9Var) {
                return nqaVar.a;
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
        jpa[] jpaVarArr = this.n0;
        jpa jpaVar = jpaVarArr[0];
        if (jpaVar != null && jpaVarArr[1] != null) {
            float f2 = 0.0f;
            pna pnaVar = this.c0;
            if (pnaVar != null) {
                if (m0(jpaVar.F) && jpaVarArr[0].F != 9) {
                    c = 1;
                } else {
                    c = 0;
                }
                if (jpaVarArr[1].getVisibility() == 0) {
                    if (m0(jpaVarArr[1].F) && jpaVarArr[1].F != 9) {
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
                        measuredWidth = jpaVarArr[0].getMeasuredWidth();
                        abs = 0.0f;
                    }
                    pnaVar.setTranslationX(measuredWidth);
                } else {
                    pnaVar.setTranslationX(jpaVarArr[c ^ 1].getTranslationX());
                    abs = 1.0f - (Math.abs(pnaVar.getTranslationX()) / pnaVar.getMeasuredWidth());
                }
                float f3 = 0.0f;
                for (int i = 0; i < jpaVarArr.length; i++) {
                    if (jpaVarArr[i].getVisibility() == 0) {
                        tna tnaVar = jpaVarArr[i].h;
                        if (tnaVar.getChildCount() == 0) {
                            childAt = null;
                        } else {
                            childAt = tnaVar.getChildAt(0);
                        }
                        if (childAt == null) {
                            S = -1;
                        } else {
                            S = RecyclerView.S(childAt);
                        }
                        if (S == 0) {
                            f = childAt.getY() - tnaVar.getPaddingTop();
                        } else if (tnaVar.getChildCount() == 0) {
                            f = 0.0f;
                        } else {
                            f = -ul.M(48.0f);
                        }
                        f3 += Utilities.l(1.0f - (jpaVarArr[i].getTranslationX() / jpaVarArr[i].getMeasuredWidth())) * f;
                    }
                }
                float l = Utilities.l(1.0f - ((-f3) / ul.O(48.0f)));
                float T1 = ul.T1(0.9f, 1.0f, l);
                pnaVar.setAlpha(l);
                pnaVar.setScaleX(T1);
                pnaVar.setScaleY(T1);
                pnaVar.setTranslationY(this.Q1 + f3);
                f2 = abs;
            }
            am3 am3Var = this.S0;
            if (am3Var != null) {
                am3Var.setTranslationY(this.Q1);
            }
            if (this.a2 != f2) {
                this.a2 = f2;
                invalidate();
            }
        }
    }

    public final void D0(HashSet hashSet, TL_stories.StoryItem storyItem, sy5 sy5Var, pdb pdbVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(pdbVar.a));
        long j = this.m1;
        if (contains) {
            getStoriesController().b(pdbVar.a, j, storyItem);
            a0 = fg6.a0(null, null, 2131744330, pdbVar.b);
        } else {
            vdb storiesController = getStoriesController();
            int i = pdbVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = fg6.a0(null, null, 2131744090, pdbVar.b);
        }
        h41.b0(this.y1).Q(2131623990, 36, ul.U2(a0)).j();
        sy5Var.v();
    }

    public final int D1(ie9 ie9Var) {
        if (ie9Var == this.g0) {
            return 8;
        }
        if (ie9Var == this.i0) {
            return 9;
        }
        for (nqa nqaVar : this.r2.values()) {
            if (nqaVar.d == ie9Var) {
                return nqaVar.a;
            }
        }
        return -1;
    }

    public final boolean E() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oqa.E():boolean");
    }

    public final void E0(int i, TL_stories.StoryItem storyItem) {
        getStoriesController().b(i, this.m1, storyItem);
    }

    public final void E1(boolean z) {
        jpa[] jpaVarArr;
        jpa[] jpaVarArr2;
        t7 t7Var;
        we9 we9Var;
        boolean z3;
        boolean z4;
        boolean z5;
        we9 we9Var2;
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
        we9 we9Var3;
        int i8;
        int i9;
        boolean z9;
        int i10;
        boolean z10;
        int i11;
        boolean z11;
        boolean z12;
        int i12;
        we9 we9Var4;
        mna mnaVar = this.b0;
        if (mnaVar != null) {
            mnaVar.j();
        }
        int i13 = 0;
        while (true) {
            jpaVarArr = this.n0;
            if (i13 >= jpaVarArr.length) {
                break;
            }
            jpaVarArr[i13].h.G0();
            i13++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) jpaVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = ul.M(M0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        ie9 adapter = jpaVarArr[z ? 1 : 0].h.getAdapter();
        ie9 ie9Var = this.f0;
        yy5 yy5Var = this.e0;
        if (adapter == ie9Var) {
            yy5Var.h(null);
        }
        boolean z13 = this.Y0;
        ata ataVar = this.I;
        dpa dpaVar = this.G1;
        a aVar = this.H;
        String str = "";
        xpa xpaVar = this.Q;
        t7 t7Var2 = this.q0;
        int i14 = 100;
        if (z13 && this.X0) {
            jpa jpaVar = jpaVarArr[z ? 1 : 0];
            if (jpaVar.f == null) {
                jpaVar.f = new we9();
            }
            jpa jpaVar2 = jpaVarArr[z ? 1 : 0];
            we9 we9Var5 = jpaVar2.f;
            aqa aqaVar = this.V;
            hpa hpaVar = this.m0;
            kpa kpaVar = this.k0;
            kpa kpaVar2 = this.l0;
            kpa kpaVar3 = this.j0;
            if (z) {
                int i15 = jpaVar2.F;
                if (i15 != 0) {
                    we9Var4 = we9Var5;
                    if (i15 != 2 && i15 != 5 && i15 != 6 && (i15 != 7 || dpaVar.Y())) {
                        if (t7Var2 != null) {
                            str = t7Var2.getSearchField().getText().toString();
                        }
                        String str2 = str;
                        int i16 = jpaVarArr[z ? 1 : 0].F;
                        if (i16 == 1) {
                            if (kpaVar3 != null) {
                                kpaVar3.G(str2, false);
                                if (adapter != kpaVar3) {
                                    h1(adapter);
                                    jpaVarArr[z ? 1 : 0].h.setAdapter(kpaVar3);
                                }
                            }
                        } else if (i16 == 3) {
                            if (kpaVar2 != null) {
                                kpaVar2.G(str2, false);
                                if (adapter != kpaVar2) {
                                    h1(adapter);
                                    jpaVarArr[z ? 1 : 0].h.setAdapter(kpaVar2);
                                }
                            }
                        } else if (i16 == 4) {
                            if (kpaVar != null) {
                                kpaVar.G(str2, false);
                                if (adapter != kpaVar) {
                                    h1(adapter);
                                    jpaVarArr[z ? 1 : 0].h.setAdapter(kpaVar);
                                }
                            }
                        } else if (i16 == 7) {
                            if (hpaVar != null) {
                                hpaVar.F(str2, false);
                                if (adapter != hpaVar) {
                                    h1(adapter);
                                    jpaVarArr[z ? 1 : 0].h.setAdapter(hpaVar);
                                }
                            }
                        } else if (i16 == 11) {
                            if (aqaVar != null) {
                                aqaVar.E(this.Z0, str2);
                                if (adapter != aqaVar) {
                                    h1(adapter);
                                    jpaVarArr[z ? 1 : 0].h.setAdapter(aqaVar);
                                }
                            }
                        } else if (i16 == 15 && xpaVar != null && adapter != xpaVar) {
                            h1(adapter);
                            tna tnaVar = jpaVarArr[z ? 1 : 0].h;
                            xpaVar.r = tnaVar;
                            tnaVar.setAdapter(xpaVar);
                        }
                    }
                }
                this.Y0 = false;
                ioa ioaVar = this.M0;
                if (ioaVar != null) {
                    ioaVar.g(false);
                }
                this.X0 = false;
                E1(true);
                return;
            }
            we9Var4 = we9Var5;
            if (jpaVar2.h != null) {
                int i17 = jpaVar2.F;
                if (i17 == 1) {
                    if (adapter != kpaVar3) {
                        h1(adapter);
                        jpaVarArr[z ? 1 : 0].h.setAdapter(kpaVar3);
                    }
                    kpaVar3.f();
                } else if (i17 == 3) {
                    if (adapter != kpaVar2) {
                        h1(adapter);
                        jpaVarArr[z ? 1 : 0].h.setAdapter(kpaVar2);
                    }
                    kpaVar2.f();
                } else if (i17 == 4) {
                    if (adapter != kpaVar) {
                        h1(adapter);
                        jpaVarArr[z ? 1 : 0].h.setAdapter(kpaVar);
                    }
                    kpaVar.f();
                } else if (i17 == 7) {
                    if (adapter != hpaVar) {
                        h1(adapter);
                        jpaVarArr[z ? 1 : 0].h.setAdapter(hpaVar);
                    }
                    hpaVar.f();
                } else if (i17 == 11) {
                    if (adapter != aqaVar) {
                        h1(adapter);
                        jpaVarArr[z ? 1 : 0].h.setAdapter(aqaVar);
                    }
                    aqaVar.f();
                }
            }
            jpaVarArr2 = jpaVarArr;
            t7Var = t7Var2;
            we9Var3 = we9Var4;
            i3 = 4;
            z5 = false;
            z8 = false;
            i5 = 8;
        } else {
            jpa jpaVar3 = jpaVarArr[z ? 1 : 0];
            if (jpaVar3.e == null) {
                jpaVar3.e = new we9();
            }
            jpa jpaVar4 = jpaVarArr[z ? 1 : 0];
            we9 we9Var6 = jpaVar4.e;
            jpaVar4.h.setPinnedHeaderShadowDrawable(null);
            int i18 = jpaVarArr[z ? 1 : 0].F;
            if (i18 == 8 || x0(i18)) {
                layoutParams.topMargin = ul.M(M0());
            }
            tna tnaVar2 = jpaVarArr[z ? 1 : 0].h;
            int paddingLeft = tnaVar2.getPaddingLeft();
            jpa jpaVar5 = jpaVarArr[z ? 1 : 0];
            jpaVarArr2 = jpaVarArr;
            tna tnaVar3 = jpaVar5.h;
            int V = V(jpaVar5.F);
            tnaVar3.i3 = V;
            int paddingRight = jpaVarArr2[z ? 1 : 0].h.getPaddingRight();
            tna tnaVar4 = jpaVarArr2[z ? 1 : 0].h;
            int U = U(w0());
            tnaVar4.j3 = U;
            tnaVar2.setPadding(paddingLeft, V, paddingRight, U);
            int i19 = jpaVarArr2[z ? 1 : 0].F;
            int[] iArr = this.p1;
            ie9 ie9Var2 = this.N;
            cpa cpaVar = this.S;
            zpa zpaVar = this.U;
            View view = this.a0;
            woa woaVar = this.W;
            t7Var = t7Var2;
            dqa[] dqaVarArr = this.w1;
            if (i19 == 0) {
                ie9 ie9Var3 = this.K;
                if (adapter != ie9Var3) {
                    h1(adapter);
                    jpaVarArr2[z ? 1 : 0].h.setAdapter(ie9Var3);
                }
                int i20 = -ul.M(1.0f);
                layoutParams.rightMargin = i20;
                layoutParams.leftMargin = i20;
                dqa dqaVar = dqaVarArr[0];
                if (dqaVar.h && !dqaVar.e.isEmpty()) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                i14 = iArr[0];
                jpaVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.B0);
                we9Var = dqaVarArr[0].x;
                z5 = z11;
                z3 = false;
            } else {
                if (i19 == 1) {
                    dqa dqaVar2 = dqaVarArr[1];
                    if (dqaVar2.h && !dqaVar2.e.isEmpty()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (adapter != ie9Var2) {
                        h1(adapter);
                        jpaVarArr2[z ? 1 : 0].h.setAdapter(ie9Var2);
                    }
                } else if (i19 == 2) {
                    dqa dqaVar3 = dqaVarArr[2];
                    if (dqaVar3.h && !dqaVar3.e.isEmpty()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    ie9 ie9Var4 = this.O;
                    if (adapter != ie9Var4) {
                        h1(adapter);
                        jpaVarArr2[z ? 1 : 0].h.setAdapter(ie9Var4);
                    }
                } else {
                    if (i19 == 3) {
                        ie9 ie9Var5 = this.M;
                        if (adapter != ie9Var5) {
                            h1(adapter);
                            jpaVarArr2[z ? 1 : 0].h.setAdapter(ie9Var5);
                        }
                    } else if (i19 == 4) {
                        dqa dqaVar4 = dqaVarArr[4];
                        if (dqaVar4.h && !dqaVar4.e.isEmpty()) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        ie9 ie9Var6 = this.P;
                        if (adapter != ie9Var6) {
                            h1(adapter);
                            jpaVarArr2[z ? 1 : 0].h.setAdapter(ie9Var6);
                        }
                    } else {
                        if (i19 == 5) {
                            ie9 ie9Var7 = this.R;
                            if (adapter != ie9Var7) {
                                h1(adapter);
                                jpaVarArr2[z ? 1 : 0].h.setAdapter(ie9Var7);
                            }
                        } else if (i19 == 15) {
                            if (adapter != xpaVar) {
                                h1(adapter);
                                tna tnaVar5 = jpaVarArr2[z ? 1 : 0].h;
                                xpaVar.r = tnaVar5;
                                tnaVar5.setAdapter(xpaVar);
                            }
                        } else if (i19 == 6) {
                            if (adapter != cpaVar) {
                                h1(adapter);
                                jpaVarArr2[z ? 1 : 0].h.setAdapter(cpaVar);
                            }
                        } else if (i19 == 7) {
                            ie9 ie9Var8 = this.d0;
                            if (adapter != ie9Var8) {
                                h1(adapter);
                                jpaVarArr2[z ? 1 : 0].h.setAdapter(ie9Var8);
                            }
                        } else if (m0(i19)) {
                            ie9 A1 = A1(jpaVarArr2[z ? 1 : 0].F);
                            if (adapter != A1) {
                                h1(adapter);
                                jpaVarArr2[z ? 1 : 0].h.setAdapter(A1);
                                jpaVarArr2[z ? 1 : 0].h.getClass();
                            }
                            jpa jpaVar6 = jpaVarArr2[z ? 1 : 0];
                            if (jpaVar6.F != 9) {
                                yy5Var.h(jpaVar6.h);
                            }
                            i14 = iArr[1];
                        } else {
                            int i21 = jpaVarArr2[z ? 1 : 0].F;
                            if (i21 == 10) {
                                ie9 ie9Var9 = this.T;
                                if (adapter != ie9Var9) {
                                    h1(adapter);
                                    jpaVarArr2[z ? 1 : 0].h.setAdapter(ie9Var9);
                                }
                            } else if (i21 == 11) {
                                if (adapter != zpaVar) {
                                    h1(adapter);
                                    jpaVarArr2[z ? 1 : 0].h.setAdapter(zpaVar);
                                    yy5 yy5Var2 = zpaVar.w;
                                    tna tnaVar6 = jpaVarArr2[z ? 1 : 0].h;
                                    zpaVar.s = tnaVar6;
                                    yy5Var2.h(tnaVar6);
                                }
                                we9Var = zpaVar.r;
                                z3 = true;
                                z5 = false;
                            } else if (i21 == 12) {
                                if (adapter != null) {
                                    h1(adapter);
                                    jpaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (woaVar.getParent() != jpaVarArr2[z ? 1 : 0]) {
                                    ul.D2(woaVar);
                                    jpaVarArr2[z ? 1 : 0].addView(woaVar, n0f.d(-1, -1.0f, 119, 0.0f, 56.0f, 0.0f, 0.0f));
                                    o1(ul.M(56.0f) + this.i2, woaVar);
                                }
                            } else if (i21 == 13) {
                                if (adapter != null) {
                                    h1(adapter);
                                    jpaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != jpaVarArr2[z ? 1 : 0]) {
                                    ul.D2(view);
                                    jpaVarArr2[z ? 1 : 0].addView(view);
                                    o1(this.i2, view);
                                }
                            } else if (i21 == 14) {
                                if (adapter != null) {
                                    h1(adapter);
                                    jpaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (mnaVar != null && mnaVar.getParent() != jpaVarArr2[z ? 1 : 0]) {
                                    ul.D2(mnaVar);
                                    jpaVarArr2[z ? 1 : 0].addView(mnaVar);
                                    jpaVarArr2[z ? 1 : 0].w.setVisibility(4);
                                }
                            }
                        }
                        we9Var = we9Var6;
                        z3 = false;
                        z5 = false;
                    }
                    we9Var = we9Var6;
                    z3 = true;
                    z5 = false;
                }
                z5 = z4;
                we9Var = we9Var6;
                z3 = true;
            }
            N1(jpaVarArr2[z ? 1 : 0]);
            if (z3) {
                jpaVarArr2[z ? 1 : 0].h.setSections(false);
                we9Var2 = we9Var;
            } else {
                tna tnaVar7 = jpaVarArr2[z ? 1 : 0].h;
                tnaVar7.getClass();
                we9Var2 = we9Var;
                qwb.l(tnaVar7, 20, svb.i6, tnaVar7.o2);
                tnaVar7.U2 = false;
                tnaVar7.I2 = null;
                tnaVar7.J2 = null;
                tnaVar7.M2 = 0.0f;
                tnaVar7.N2 = null;
                tnaVar7.O2 = null;
                tnaVar7.K2 = null;
                od9 od9Var = tnaVar7.H2;
                if (od9Var != null) {
                    tnaVar7.t0(od9Var);
                    tnaVar7.H2 = null;
                }
                dl0 dl0Var = tnaVar7.S2;
                if (dl0Var != null) {
                    tnaVar7.t0(dl0Var);
                    tnaVar7.S2 = null;
                }
            }
            M1(jpaVarArr2[z ? 1 : 0]);
            jpa jpaVar7 = jpaVarArr2[z ? 1 : 0];
            int i22 = jpaVar7.F;
            tna tnaVar8 = jpaVar7.h;
            if (i22 == 11) {
                tnaVar8.setItemAnimator(jpaVar7.d);
            } else {
                tnaVar8.setItemAnimator(null);
                if (zpaVar != null && jpaVarArr2[z ? 1 : 0].h == zpaVar.s) {
                    yy5 yy5Var3 = zpaVar.w;
                    zpaVar.s = null;
                    yy5Var3.h(null);
                }
            }
            if (woaVar != null && jpaVarArr2[z ? 1 : 0].F != 12 && woaVar.getParent() == jpaVarArr2[z ? 1 : 0]) {
                woaVar.a.onRemoveFromParent();
                jpaVarArr2[z ? 1 : 0].removeView(woaVar);
            }
            if (view != null && jpaVarArr2[z ? 1 : 0].F != 13) {
                ViewParent parent = view.getParent();
                jpa jpaVar8 = jpaVarArr2[z ? 1 : 0];
                if (parent == jpaVar8) {
                    jpaVar8.removeView(view);
                }
            }
            if (mnaVar != null && jpaVarArr2[z ? 1 : 0].F != 14) {
                ViewParent parent2 = mnaVar.getParent();
                jpa jpaVar9 = jpaVarArr2[z ? 1 : 0];
                if (parent2 == jpaVar9) {
                    jpaVar9.removeView(mnaVar);
                }
            }
            int i23 = jpaVarArr2[z ? 1 : 0].F;
            if (i23 != 0 && i23 != 11 && !m0(i23) && (i8 = jpaVarArr2[z ? 1 : 0].F) != 2 && i8 != 5 && i8 != 6 && ((i8 != 7 || dpaVar.Y()) && (i9 = jpaVarArr2[z ? 1 : 0].F) != 10 && i9 != 13 && i9 != 14)) {
                if (z) {
                    if (t7Var != null && t7Var.getVisibility() == 4) {
                        if (ataVar != null) {
                            z10 = ataVar.N;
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
            int i24 = jpaVarArr2[z ? 1 : 0].F;
            if (i24 == 6) {
                if (!cpaVar.e && !cpaVar.h && cpaVar.d.isEmpty()) {
                    cpaVar.E(0L);
                }
            } else if (i24 != 7) {
                if (m0(i24)) {
                    lqa A12 = A1(jpaVarArr2[z ? 1 : 0].F);
                    if (A12 != null) {
                        odb odbVar = A12.s;
                        A12.Q();
                        foa foaVar = jpaVarArr2[z ? 1 : 0].w;
                        if (odbVar != null && (odbVar.k() || (f0() && odbVar.g() > 0))) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        foaVar.e(z6, z);
                        if (odbVar != null && odbVar.g() > 0 && !u0()) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        z5 = z7;
                    }
                } else {
                    int i25 = jpaVarArr2[z ? 1 : 0].F;
                    if (i25 != 10 && i25 != 11 && i25 != 12 && i25 != 13 && i25 != 14) {
                        if (i25 == 15) {
                            i25 = 8;
                        }
                        dqa dqaVar5 = dqaVarArr[i25];
                        if (!dqaVar5.g && !dqaVar5.i[0] && dqaVar5.a.isEmpty()) {
                            dqaVarArr[i25].g = true;
                            ie9Var2.f();
                            if (i25 == 0) {
                                byte b = dqaVarArr[0].q;
                                if (b == 1) {
                                    i2 = 6;
                                } else if (b == 2) {
                                    i2 = 7;
                                }
                                e eVar = this.y1;
                                eVar.getMediaDataController().Q0(this.m1, 50, 0, 0, i2, this.G, 1, eVar.getClassGuid(), dqaVarArr[i2].p, null, null);
                            }
                            i2 = i25;
                            e eVar2 = this.y1;
                            eVar2.getMediaDataController().Q0(this.m1, 50, 0, 0, i2, this.G, 1, eVar2.getClassGuid(), dqaVarArr[i2].p, null, null);
                        }
                    }
                }
            }
            int i26 = jpaVarArr2[z ? 1 : 0].F;
            if (i26 != 8 && !x0(i26)) {
                jpa jpaVar10 = jpaVarArr2[z ? 1 : 0];
                if (jpaVar10.F == 9) {
                    if (v0()) {
                        jpaVarArr2[z ? 1 : 0].w.b.setVisibility(8);
                        jpaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                    } else {
                        jpaVarArr2[z ? 1 : 0].w.b.setVisibility(0);
                        jpaVarArr2[z ? 1 : 0].w.setStickerType(11);
                        jpaVarArr2[z ? 1 : 0].w.f.setVisibility(0);
                        jpaVarArr2[z ? 1 : 0].w.f.h(g(), false);
                    }
                    jpaVarArr2[z ? 1 : 0].w.d.setText(fg6.M0(2131747925, null));
                    db6 db6Var = jpaVarArr2[z ? 1 : 0].w.e;
                    if (w0()) {
                        str = fg6.M0(2131747926, null);
                    }
                    db6Var.setText(str);
                    i3 = 4;
                    jpaVarArr2[z ? 1 : 0].w.f.setOnClickListener(new oma(this, (byte) 4));
                    i5 = 8;
                } else {
                    i3 = 4;
                    jpaVar10.w.b.setVisibility(0);
                    jpaVarArr2[z ? 1 : 0].w.setStickerType(1);
                    jpaVarArr2[z ? 1 : 0].w.d.setText(fg6.M0(2131747846, null));
                    jpaVarArr2[z ? 1 : 0].w.e.setText(fg6.M0(2131745480, null));
                    i5 = 8;
                    jpaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                }
            } else {
                i3 = 4;
                jpa jpaVar11 = jpaVarArr2[z ? 1 : 0];
                foa foaVar2 = jpaVar11.w;
                boolean x0 = x0(jpaVar11.F);
                int x1 = x1(jpaVarArr2[z ? 1 : 0].F);
                gf0 gf0Var = foaVar2.b;
                g61 g61Var = foaVar2.f;
                if (!x0 && !v0() && !o0()) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                gf0Var.setVisibility(i4);
                if (x0) {
                    g61Var.setVisibility(0);
                    g61Var.h(fg6.M0(2131744404, null), false);
                    i5 = 8;
                } else if (v0()) {
                    i5 = 8;
                    g61Var.setVisibility(8);
                } else {
                    i5 = 8;
                    foaVar2.setStickerType(11);
                    if (!u0()) {
                        i6 = 0;
                    } else {
                        i6 = 8;
                    }
                    g61Var.setVisibility(i6);
                    g61Var.h(g(), false);
                }
                hxa hxaVar = foaVar2.d;
                if (x0) {
                    hxaVar.setText(fg6.M0(2131744382, null));
                    foaVar2.e.setText(fg6.M0(2131744383, null));
                } else {
                    if (!u0()) {
                        if (w0()) {
                            i7 = 2131747855;
                        } else {
                            i7 = 2131747826;
                        }
                    } else {
                        i7 = 2131747883;
                    }
                    hxaVar.setText(fg6.M0(i7, null));
                    db6 db6Var2 = foaVar2.e;
                    if (w0()) {
                        str = fg6.M0(2131747827, null);
                    }
                    db6Var2.setText(str);
                }
                g61Var.setOnClickListener(new m09(this, x0, x1, (byte) 1));
            }
            z8 = false;
            jpaVarArr2[z ? 1 : 0].h.setVisibility(0);
            we9Var3 = we9Var2;
        }
        int i27 = i14;
        jpa jpaVar12 = jpaVarArr2[z ? 1 : 0];
        jpaVar12.b = z5;
        I1(jpaVar12, z8);
        jpaVarArr2[z ? 1 : 0].x.x1(i27);
        jpaVarArr2[z ? 1 : 0].h.c0();
        if (we9Var3 != null) {
            jpaVarArr2[z ? 1 : 0].h.setRecycledViewPool(we9Var3);
            jpaVarArr2[z ? 1 : 0].n.setRecycledViewPool(we9Var3);
        }
        if (this.A0 == 2) {
            if (ataVar != null) {
                z12 = ataVar.N;
            } else {
                z12 = aVar.o0;
            }
            if (z12) {
                this.C0 = true;
                if (ataVar != null) {
                    ataVar.x(true);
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
        lna lnaVar = this.a0;
        if (lnaVar != null) {
            lnaVar.h();
            lnaVar.j();
        }
        p1(false);
        O1(z);
        zpa zpaVar = this.U;
        if (zpaVar != null) {
            zpaVar.x.clear();
        }
        return true;
    }

    public final void F0(int i, TL_stories.StoryItem storyItem, String str) {
        j69 j69Var = new j69(this, i, storyItem, (byte) 8);
        vdb storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.m1, arrayList);
        h41.b0(this.y1).K(2131623980, ul.U2(fg6.G(1, "StoryRemovedFromAlbumTitle", str)), fg6.M0(2131743482, null), j69Var).j();
    }

    public final void F1(c8 c8Var, c8 c8Var2, Runnable runnable) {
        if (this.L1) {
            return;
        }
        if (!c8Var2.getCheckView().a.q && c8Var.getCheckView().a.q) {
            float f = -this.v1;
            this.v1 = f;
            ul.C3(f, c8Var, null);
            return;
        }
        c8Var.setChecked(!c8Var.getCheckView().a.q);
        runnable.run();
    }

    public final t7 G(Context context, int i, int i2, String str) {
        t7 t7Var;
        ata ataVar = this.I;
        if (ataVar != null) {
            t7Var = ataVar.A().a(i, i2);
        } else {
            int i3 = svb.z8;
            int e0 = e0(i3);
            int i4 = svb.y8;
            t7 t7Var2 = new t7(context, null, e0, e0(i4), false, null);
            t7Var2.setIcon(i2);
            t7Var2.setDuplicateParentStateEnabled(false);
            this.E0.addView(t7Var2, new LinearLayout.LayoutParams(ul.M(54.0f), -1));
            this.Q0.add(t7Var2);
            g99 iconView = t7Var2.getIconView();
            nvb nvbVar = this.I1;
            if (iconView != null) {
                qwb.s(t7Var2.getIconView(), i4, nvbVar, PorterDuff.Mode.SRC_IN);
            }
            if (t7Var2.getBackground() != null) {
                Drawable background = t7Var2.getBackground();
                mwb M = qwb.M(i3);
                t7Var2.setBackground(background);
                qwb.j(t7Var2, background, null, M, nvbVar);
            }
            t7Var = t7Var2;
        }
        t7Var.setContentDescription(str);
        t7Var.setOnClickListener(new kb(this, i, (byte) 7));
        return t7Var;
    }

    public final void G0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.m1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        h41.b0(this.y1).G(2131623980, 5000, fg6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void G1() {
        if (this.I == null) {
            try {
                int e0 = e0(svb.y8);
                int e02 = e0(svb.z8);
                if (e0 != this.w2 || e02 != this.x2) {
                    this.w2 = e0;
                    this.x2 = e02;
                    t7[] t7VarArr = {this.x0, this.w0, this.y0, this.z0, this.o0};
                    for (int i = 0; i < 5; i++) {
                        t7 t7Var = t7VarArr[i];
                        if (t7Var != null) {
                            t7Var.setIconColor(e0);
                            if (t7Var.getBackground() != null) {
                                svb.H1(t7Var.getBackground(), e02, true);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }

    public final void H0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void H1() {
        if (q0()) {
            post(new nma(this, (byte) 14));
            return;
        }
        voa voaVar = this.K;
        if (voaVar != null) {
            voaVar.f();
        }
        bqa bqaVar = this.N;
        if (bqaVar != null) {
            bqaVar.f();
        }
        bqa bqaVar2 = this.O;
        if (bqaVar2 != null) {
            bqaVar2.f();
        }
        cqa cqaVar = this.M;
        if (cqaVar != null) {
            cqaVar.X(false);
        }
        bqa bqaVar3 = this.P;
        if (bqaVar3 != null) {
            bqaVar3.f();
        }
        xpa xpaVar = this.Q;
        if (xpaVar != null) {
            xpaVar.f();
        }
        epa epaVar = this.R;
        if (epaVar != null) {
            epaVar.f();
        }
        yoa yoaVar = this.f0;
        if (yoaVar != null) {
            yoaVar.f();
        }
        for (nqa nqaVar : this.r2.values()) {
            nqaVar.c.f();
        }
    }

    public boolean I() {
        return this instanceof aj5;
    }

    public final void I0(int i, long j) {
        kdb A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        TL_stories.TL_deleteAlbum tL_deleteAlbum = new TL_stories.TL_deleteAlbum();
        tL_deleteAlbum.peer = qh7.s1(i2).j1(A.b);
        tL_deleteAlbum.album_id = ((pdb) A.h.remove(c)).a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_deleteAlbum, null);
        A.g(true);
    }

    public final void I1(jpa jpaVar, boolean z) {
        boolean z3;
        Integer num = 1;
        int i = 0;
        if (jpaVar.b && this.d) {
            z3 = true;
        } else {
            z3 = false;
        }
        jd9 fastScroll = jpaVar.h.getFastScroll();
        ObjectAnimator objectAnimator = jpaVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            jpaVar.c.cancel();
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
                jpaVar.c = ofFloat;
                ofFloat.setDuration(150L).start();
                fastScroll.setTag(num);
            }
        } else if (fastScroll.getTag() != null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, property, fastScroll.getAlpha(), 0.0f);
            ofFloat2.addListener(new oi4(fastScroll));
            jpaVar.c = ofFloat2;
            ofFloat2.setDuration(150L).start();
            fastScroll.animate().setListener(null).cancel();
            fastScroll.setTag(null);
        }
    }

    public final void J() {
        mna mnaVar = this.b0;
        if (mnaVar != null && mnaVar.h()) {
            b19 currentPage = mnaVar.getCurrentPage();
            if (currentPage != null) {
                currentPage.b();
            }
            mnaVar.m(false, false);
        }
        pna pnaVar = this.c0;
        if (pnaVar != null && pnaVar.f) {
            v1(false);
        }
    }

    public final void J0(int i, String str, long j) {
        kdb A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((pdb) A.h.get(c)).b = str;
        TL_stories.TL_updateAlbum tL_updateAlbum = new TL_stories.TL_updateAlbum();
        tL_updateAlbum.peer = qh7.s1(i2).j1(A.b);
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
                int i = svb.z8;
                kg0 f0 = svb.f0(e0(i), 5, -1);
                mwb M = qwb.M(i);
                t7Var.setBackground(f0);
                qwb.j(t7Var, f0, null, M, this.I1);
            }
        }
    }

    public final boolean K(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        jpa[] jpaVarArr = this.n0;
        motionEvent.offsetLocation(x - jpaVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - jpaVarArr[0].getY()) - jpaVarArr[0].h.getFastScroll().getY());
        return jpaVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public final void K0(boolean z) {
        long j = this.G;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0 && !u0()) {
            for (int i2 = 0; i2 < 4; i2++) {
                int i3 = y2[i2];
                dqa[] dqaVarArr = this.w1;
                if (!dqaVarArr[i3].h || z) {
                    long j2 = this.m1;
                    if (!ai3.B(j2)) {
                        dqaVarArr[i3].h = false;
                        TLRPC.TL_messages_getSearchResultsPositions tL_messages_getSearchResultsPositions = new TLRPC.TL_messages_getSearchResultsPositions();
                        if (i3 == 0) {
                            byte b = dqaVarArr[i3].q;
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
                        ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tL_messages_getSearchResultsPositions, new cs6(this, dqaVarArr[i3].p, i3, (byte) 2)), eVar.getClassGuid());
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
        mna mnaVar = this.b0;
        if (mnaVar != null) {
            int M = ul.M(48.0f) + this.i2;
            am3 am3Var = this.S0;
            if (am3Var != null) {
                i = (int) am3Var.c(ul.M(7.0f));
            } else {
                i = 0;
            }
            mnaVar.setPaddingTop(M + i);
        }
    }

    public final boolean L(int i) {
        dqa[] dqaVarArr = this.x1.n;
        if (dqaVarArr == null) {
            return false;
        }
        dqa[] dqaVarArr2 = this.w1;
        if (i == 0) {
            dqa dqaVar = dqaVarArr2[i];
            if (!dqaVar.h) {
                int[] iArr = dqaVar.f;
                int[] iArr2 = dqaVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = dqaVarArr2[i].f;
            int[] iArr4 = dqaVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        dqaVarArr2[i].a.addAll(dqaVarArr[i].a);
        dqaVarArr2[i].c.addAll(dqaVarArr[i].c);
        for (Map.Entry entry : dqaVarArr[i].d.entrySet()) {
            dqaVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i2 = 0; i2 < 2; i2++) {
            dqaVarArr2[i].b[i2] = dqaVarArr[i].b[i2].clone();
            dqa dqaVar2 = dqaVarArr2[i];
            int[] iArr5 = dqaVar2.j;
            dqa dqaVar3 = dqaVarArr[i];
            iArr5[i2] = dqaVar3.j[i2];
            dqaVar2.i[i2] = dqaVar3.i[i2];
        }
        dqaVarArr2[i].e.addAll(dqaVarArr[i].e);
        return !dqaVarArr[i].a.isEmpty();
    }

    public final void L0(int i) {
        int i2;
        int i3 = 2;
        dqa[] dqaVarArr = this.w1;
        if (i == 0) {
            byte b = dqaVarArr[0].q;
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
        dqaVarArr[i].g = true;
        e eVar = this.y1;
        eVar.getMediaDataController().Q0(this.m1, 50, 0, dqaVarArr[i].k, i2, this.G, 1, eVar.getClassGuid(), dqaVarArr[i].p, null, null);
    }

    public final void L1(boolean z) {
        mna mnaVar;
        pna pnaVar;
        boolean z3 = true;
        C(true, true);
        g99 g99Var = this.v0;
        if (g99Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.Y0 && (((mnaVar = this.b0) == null || !mnaVar.h()) && ((pnaVar = this.c0) == null || !pnaVar.f))) {
            f = Utilities.i(this.r0 + this.s0, 1.0f, 0.0f);
        }
        g99Var.setAlpha(f);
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

    public final boolean M(int i, mpa mpaVar) {
        final ?? r14;
        mpa mpaVar2;
        mpa mpaVar3;
        boolean z;
        boolean z3;
        odb odbVar;
        TLRPC.Chat M0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        lna lnaVar;
        ?? r13;
        int i2;
        o4b o4bVar;
        boolean w;
        String str;
        c8 c8Var;
        boolean z4;
        mpa mpaVar4;
        c8 c8Var2;
        c8 c8Var3;
        nqa z1;
        boolean m0 = m0(i);
        e eVar = this.y1;
        int currentAccount = eVar.getCurrentAccount();
        qh7 s1 = qh7.s1(currentAccount);
        long j = this.m1;
        TLRPC.User X1 = s1.X1(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        if (x0(i) && h && (z1 = z1(i)) != null) {
            int i3 = z1.b;
            mpaVar.X(2131231770, new sma(this, i3, (byte) 0), fg6.M0(2131744397, null), false, true);
            h(mpaVar, eVar, this.m1, i3);
            mpaVar.X(2131232805, new sma(this, i3, (byte) 2), fg6.M0(2131744389, null), false, true);
            mpaVar.X(2131232116, new sma(this, i3, (byte) 3), fg6.M0(2131744395, null), true, true);
            mpaVar.G();
            i(mpaVar);
            return true;
        }
        if (i == 14) {
            mna mnaVar = this.b0;
            if (mnaVar != null) {
                b19 currentPage = mnaVar.getCurrentPage();
                if (currentPage == null) {
                    o4bVar = null;
                } else {
                    o4bVar = currentPage.e;
                }
                if (o4bVar != null) {
                    long j2 = mnaVar.c;
                    int i4 = mnaVar.b;
                    if (j2 == uic.h(i4).e()) {
                        w = true;
                    } else if (j2 >= 0) {
                        w = false;
                    } else {
                        w = se2.w(5, qh7.s1(i4).M0(Long.valueOf(-j2)));
                    }
                    Runnable[] runnableArr = new Runnable[1];
                    if (!o4bVar.c) {
                        str = 0;
                        c8Var = mpaVar.X(2131231897, new b4a(o4bVar, runnableArr, (byte) 19), fg6.M0(2131750149, null), false, false);
                        z4 = true;
                    } else {
                        str = 0;
                        c8Var = null;
                        z4 = false;
                    }
                    if (mnaVar.b()) {
                        mpaVar.X(2131231832, new nma(this, (byte) 12), fg6.M0(2131750050, str), false, true);
                        z4 = true;
                    }
                    if (mnaVar.e.h()) {
                        if (o4bVar.i().isEmpty() && !currentPage.d) {
                            mpaVar4 = mpaVar;
                        } else {
                            mpaVar.X(2131232805, new nma(this, (byte) 13), fg6.M0(2131749984, str), false, true);
                            mpaVar4 = mpaVar;
                        }
                        z4 = true;
                    } else {
                        mpaVar4 = mpaVar;
                    }
                    if (z4) {
                        mpaVar4.G();
                    }
                    c8 H = mpaVar4.H(fg6.M0(2131750147, str));
                    c8 H2 = mpaVar4.H(fg6.M0(2131750151, str));
                    c8 H3 = mpaVar4.H(fg6.M0(2131750146, str));
                    c8 H4 = mpaVar4.H(fg6.M0(2131750148, str));
                    if (w) {
                        mpaVar4.G();
                        c8 H5 = mpaVar4.H(fg6.M0(2131750153, str));
                        c8Var3 = mpaVar4.H(fg6.M0(2131750152, str));
                        c8Var2 = H5;
                    } else {
                        c8Var2 = str;
                        c8Var3 = c8Var2;
                    }
                    o4b o4bVar2 = o4bVar;
                    i9a i9aVar = new i9a(c8Var, o4bVar2, H, H2, H3, H4, w, c8Var2, c8Var3);
                    c8 c8Var4 = c8Var2;
                    c8 c8Var5 = c8Var3;
                    runnableArr[0] = i9aVar;
                    i9aVar.run();
                    f19.l(H, o4bVar2, runnableArr[0], 1);
                    f19.l(H2, o4bVar2, runnableArr[0], 2);
                    f19.l(H3, o4bVar2, runnableArr[0], 4);
                    f19.l(H4, o4bVar2, runnableArr[0], 8);
                    if (w) {
                        f19.l(c8Var4, o4bVar2, runnableArr[0], 256);
                        f19.l(c8Var5, o4bVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        } else if (i == 13 && X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit && (lnaVar = this.a0) != null) {
            int itemsCount = lnaVar.getItemsCount();
            if (itemsCount < eVar.getMessagesController().n4.D2.f()) {
                r13 = 0;
                mpaVar.X(2131232052, new nma(this, (byte) 5), fg6.M0(2131746392, null), false, true);
            } else {
                r13 = 0;
            }
            if (itemsCount > 1 && !lnaVar.d()) {
                mpaVar.X(2131232805, new nma(this, (byte) 6), fg6.M0(2131746365, r13), false, true);
            }
            if (itemsCount > 0) {
                if (lnaVar.d()) {
                    i2 = 2131746363;
                } else {
                    i2 = 2131746364;
                }
                mpaVar.X(2131232365, new nma(this, (byte) 7), fg6.M0(i2, r13), false, true);
            }
            if (!TextUtils.isEmpty(lnaVar.getCurrentLang())) {
                mpaVar.X(2131232116, new nma(this, (byte) 8), fg6.a0(r13, r13, 2131746366, jbc.F0(lnaVar.getCurrentLang(), r13, r13, false)), true, true);
                return true;
            }
        } else if (i == 11) {
            mpaVar.X(2131232121, new nma(this, (byte) 9), fg6.M0(2131745537, null), false, true);
            mpaVar.G();
            mpaVar.X(2131232191, new nma(this, (byte) 10), fg6.M0(2131754383, null), false, true);
            mpaVar.X(2131232116, new nma(this, (byte) 11), fg6.M0(2131751548, null), false, true);
            return true;
        } else {
            if ((i == 8 || x0(i)) && h) {
                r14 = 1;
                mpaVar2 = mpaVar;
                mpaVar2.X(2131231772, new nma(this, (byte) 3), fg6.M0(2131744406, null), false, true);
                mpaVar2.G();
            } else {
                mpaVar2 = mpaVar;
                r14 = 1;
            }
            i(mpaVar2);
            if (!ai3.B(j)) {
                if (X1 == null || !X1.bot) {
                    mpaVar2.X(2131232085, new sma(this, i, r14), fg6.M0(2131752616, null), false, true);
                    if (this.g1 != null && !w0() && (M0 = qh7.s1(currentAccount).M0(Long.valueOf(this.g1.id))) != null && (tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.edit_stories) {
                        mpaVar3 = mpaVar;
                        mpaVar3.X(2131232059, new nma(this, (byte) 4), fg6.M0(2131747485, null), false, true);
                    } else {
                        mpaVar3 = mpaVar;
                    }
                    dqa[] dqaVarArr = this.w1;
                    if (!m0) {
                        dqa dqaVar = dqaVarArr[0];
                        if (!dqaVar.w || !dqaVar.v) {
                            boolean[] zArr = dqaVar.i;
                            if (zArr[0] && zArr[r14] && dqaVar.l) {
                                return r14;
                            }
                        }
                    }
                    mpaVar3.G();
                    final c8 H6 = mpaVar3.H(fg6.M0(2131748397, null));
                    final c8 H7 = mpaVar3.H(fg6.M0(2131748396, null));
                    if (m0) {
                        final lqa A1 = A1(i);
                        if (A1 != null && (odbVar = A1.s) != null) {
                            H6.setChecked(odbVar.n);
                            H7.setChecked(A1.s.o);
                        }
                        H6.setOnClickListener(new View.OnClickListener(this) {
                            public final oqa b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b = r5;
                                final lqa lqaVar = A1;
                                final c8 c8Var6 = H7;
                                final c8 c8Var7 = H6;
                                oqa oqaVar = this.b;
                                switch (b) {
                                    case 0:
                                        oqaVar.F1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                odb odbVar2;
                                                odb odbVar3;
                                                byte b2 = r4;
                                                c8 c8Var8 = c8Var6;
                                                c8 c8Var9 = c8Var7;
                                                lqa lqaVar2 = lqaVar;
                                                switch (b2) {
                                                    case 0:
                                                        if (lqaVar2 != null && (odbVar2 = lqaVar2.s) != null) {
                                                            boolean z5 = c8Var9.getCheckView().a.q;
                                                            boolean z6 = c8Var8.getCheckView().a.q;
                                                            odbVar2.n = z5;
                                                            odbVar2.o = z6;
                                                            odbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (lqaVar2 != null && (odbVar3 = lqaVar2.s) != null) {
                                                            boolean z7 = c8Var9.getCheckView().a.q;
                                                            boolean z8 = c8Var8.getCheckView().a.q;
                                                            odbVar3.n = z7;
                                                            odbVar3.o = z8;
                                                            odbVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        oqaVar.F1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                odb odbVar2;
                                                odb odbVar3;
                                                byte b2 = r4;
                                                c8 c8Var8 = c8Var7;
                                                c8 c8Var9 = c8Var6;
                                                lqa lqaVar2 = lqaVar;
                                                switch (b2) {
                                                    case 0:
                                                        if (lqaVar2 != null && (odbVar2 = lqaVar2.s) != null) {
                                                            boolean z5 = c8Var9.getCheckView().a.q;
                                                            boolean z6 = c8Var8.getCheckView().a.q;
                                                            odbVar2.n = z5;
                                                            odbVar2.o = z6;
                                                            odbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (lqaVar2 != null && (odbVar3 = lqaVar2.s) != null) {
                                                            boolean z7 = c8Var9.getCheckView().a.q;
                                                            boolean z8 = c8Var8.getCheckView().a.q;
                                                            odbVar3.n = z7;
                                                            odbVar3.o = z8;
                                                            odbVar3.d(true);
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
                        H7.setOnClickListener(new View.OnClickListener(this) {
                            public final oqa b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b = r5;
                                final lqa lqaVar = A1;
                                final c8 c8Var6 = H6;
                                final c8 c8Var7 = H7;
                                oqa oqaVar = this.b;
                                switch (b) {
                                    case 0:
                                        oqaVar.F1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                odb odbVar2;
                                                odb odbVar3;
                                                byte b2 = r4;
                                                c8 c8Var8 = c8Var6;
                                                c8 c8Var9 = c8Var7;
                                                lqa lqaVar2 = lqaVar;
                                                switch (b2) {
                                                    case 0:
                                                        if (lqaVar2 != null && (odbVar2 = lqaVar2.s) != null) {
                                                            boolean z5 = c8Var9.getCheckView().a.q;
                                                            boolean z6 = c8Var8.getCheckView().a.q;
                                                            odbVar2.n = z5;
                                                            odbVar2.o = z6;
                                                            odbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (lqaVar2 != null && (odbVar3 = lqaVar2.s) != null) {
                                                            boolean z7 = c8Var9.getCheckView().a.q;
                                                            boolean z8 = c8Var8.getCheckView().a.q;
                                                            odbVar3.n = z7;
                                                            odbVar3.o = z8;
                                                            odbVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        oqaVar.F1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                odb odbVar2;
                                                odb odbVar3;
                                                byte b2 = r4;
                                                c8 c8Var8 = c8Var7;
                                                c8 c8Var9 = c8Var6;
                                                lqa lqaVar2 = lqaVar;
                                                switch (b2) {
                                                    case 0:
                                                        if (lqaVar2 != null && (odbVar2 = lqaVar2.s) != null) {
                                                            boolean z5 = c8Var9.getCheckView().a.q;
                                                            boolean z6 = c8Var8.getCheckView().a.q;
                                                            odbVar2.n = z5;
                                                            odbVar2.o = z6;
                                                            odbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (lqaVar2 != null && (odbVar3 = lqaVar2.s) != null) {
                                                            boolean z7 = c8Var9.getCheckView().a.q;
                                                            boolean z8 = c8Var8.getCheckView().a.q;
                                                            odbVar3.n = z7;
                                                            odbVar3.o = z8;
                                                            odbVar3.d(true);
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
                    byte b = dqaVarArr[0].q;
                    if (b != 0 && b != r14) {
                        z = false;
                    } else {
                        z = r14;
                    }
                    H6.setChecked(z);
                    byte b2 = dqaVarArr[0].q;
                    if (b2 != 0 && b2 != 2) {
                        z3 = false;
                    } else {
                        z3 = r14;
                    }
                    H7.setChecked(z3);
                    H6.setOnClickListener(new View.OnClickListener(this) {
                        public final oqa b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b3 = r4;
                            final c8 c8Var6 = H7;
                            final c8 c8Var7 = H6;
                            final oqa oqaVar = this.b;
                            switch (b3) {
                                case 0:
                                    oqaVar.F1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = r4;
                                            byte b5 = 0;
                                            c8 c8Var8 = c8Var6;
                                            c8 c8Var9 = c8Var7;
                                            oqa oqaVar2 = oqaVar;
                                            switch (b4) {
                                                case 0:
                                                    oqaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    oqaVar2.y();
                                                    return;
                                                default:
                                                    oqaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    oqaVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    oqaVar.F1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = r4;
                                            byte b5 = 0;
                                            c8 c8Var8 = c8Var7;
                                            c8 c8Var9 = c8Var6;
                                            oqa oqaVar2 = oqaVar;
                                            switch (b4) {
                                                case 0:
                                                    oqaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    oqaVar2.y();
                                                    return;
                                                default:
                                                    oqaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    oqaVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                            }
                        }
                    });
                    H7.setOnClickListener(new View.OnClickListener(this) {
                        public final oqa b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b3 = r14;
                            final c8 c8Var6 = H6;
                            final c8 c8Var7 = H7;
                            final oqa oqaVar = this.b;
                            switch (b3) {
                                case 0:
                                    oqaVar.F1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = r4;
                                            byte b5 = 0;
                                            c8 c8Var8 = c8Var6;
                                            c8 c8Var9 = c8Var7;
                                            oqa oqaVar2 = oqaVar;
                                            switch (b4) {
                                                case 0:
                                                    oqaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    oqaVar2.y();
                                                    return;
                                                default:
                                                    oqaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    oqaVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    oqaVar.F1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = r4;
                                            byte b5 = 0;
                                            c8 c8Var8 = c8Var7;
                                            c8 c8Var9 = c8Var6;
                                            oqa oqaVar2 = oqaVar;
                                            switch (b4) {
                                                case 0:
                                                    oqaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    oqaVar2.y();
                                                    return;
                                                default:
                                                    oqaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    oqaVar2.y();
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

    public final void M1(jpa jpaVar) {
        boolean z;
        boolean g1 = jpaVar.h.g1();
        if (this.e2 != null) {
            if (g1) {
                jpaVar.h.setSectionsDrawBackground(false);
                tna tnaVar = jpaVar.h;
                tnaVar.setSectionsBackgroundDrawer(new b7a(this, tnaVar, (byte) 4));
            }
            jpaVar.setDrawPageBackground(false);
        } else {
            if (g1) {
                jpaVar.h.setSectionsDrawBackground(this.h2);
            }
            if (this.h2 && !g1 && jpaVar.F != 15) {
                z = true;
            } else {
                z = false;
            }
            jpaVar.setDrawPageBackground(z);
        }
        if (jpaVar.F == 15) {
            Drawable drawable = jpaVar.P;
            if (drawable == null) {
                drawable = jpaVar.getBackground();
            }
            Drawable d = jt8.d(drawable, this.y1.getCurrentAccount(), this.m1, svb.I.o());
            if (!this.h2) {
                jpaVar.setWallpaper(null);
                jpaVar.setBackground(d);
                jpaVar.setOutlineProvider(new mj((byte) 17));
                jpaVar.setClipToOutline(true);
                return;
            }
            jpaVar.setBackground(null);
            jpaVar.setClipToOutline(false);
            jpaVar.setWallpaper(d);
            return;
        }
        jpaVar.setClipToOutline(false);
        jpaVar.setBackground(null);
        jpaVar.setWallpaper(null);
    }

    public final void N(int i, ce9 ce9Var, boolean z) {
        opa opaVar;
        ArrayList arrayList = this.w1[i].e;
        int K0 = ((l96) ce9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    if (K0 <= ((opa) arrayList.get(i2)).b) {
                        opaVar = (opa) arrayList.get(i2);
                        break;
                    }
                    i2++;
                } else {
                    opaVar = null;
                    break;
                }
            }
            if (opaVar == null) {
                opaVar = (opa) f10.g(1, arrayList);
            }
            if (opaVar != null) {
                z0(i, opaVar.d, opaVar.b + 1, z);
            }
        }
    }

    public final void N1(jpa jpaVar) {
        boolean z;
        float f;
        int i;
        float f2;
        int i2 = jpaVar.F;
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
        FrameLayout.LayoutParams d = n0f.d(-1, -1.0f, 119, f, f3, f2, f2);
        d.topMargin = Z(jpaVar.F) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = jpaVar.s.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        jpaVar.s.setLayoutParams(d);
    }

    public final void O() {
        jpa[] jpaVarArr;
        jpa jpaVar;
        boolean z;
        int i;
        ie9 adapter;
        if (this.r1) {
            int i2 = 0;
            while (true) {
                jpaVarArr = this.n0;
                if (i2 < jpaVarArr.length) {
                    jpaVar = jpaVarArr[i2];
                    if (jpaVar.F == this.s1) {
                        break;
                    }
                    i2++;
                } else {
                    jpaVar = null;
                    break;
                }
            }
            if (jpaVar != null) {
                boolean m0 = m0(jpaVar.F);
                float f = this.q1;
                float f2 = 1.0f;
                int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                dqa[] dqaVarArr = this.w1;
                if (i3 == 0) {
                    this.r1 = false;
                    int i4 = this.t1;
                    int[] iArr = this.p1;
                    iArr[m0 ? 1 : 0] = i4;
                    if (!m0) {
                        fma.A(i4);
                    } else if (Y(jpaVar.F) >= 5) {
                        fma.E(this.t1);
                    }
                    for (int i5 = 0; i5 < jpaVarArr.length; i5++) {
                        jpa jpaVar2 = jpaVarArr[i5];
                        if (jpaVar2 != null && jpaVar2.h != null && (((i = jpaVar2.F) == 0 || m0(i)) && (adapter = jpaVarArr[i5].h.getAdapter()) != null)) {
                            int b = adapter.b();
                            if (i5 == 0) {
                                dqaVarArr[0].g(false);
                            }
                            jpaVarArr[i5].n.setVisibility(8);
                            jpaVarArr[i5].x.x1(iArr[m0 ? 1 : 0]);
                            jpaVarArr[i5].h.c0();
                            jpaVarArr[i5].h.invalidate();
                            if (adapter.b() == b) {
                                ul.X3(jpaVarArr[i5].h);
                            } else {
                                adapter.f();
                            }
                        }
                    }
                    if (this.s >= 0) {
                        for (int i6 = 0; i6 < jpaVarArr.length; i6++) {
                            jpa jpaVar3 = jpaVarArr[i6];
                            if (jpaVar3.F == this.s1) {
                                View m = jpaVar3.r.m(this.s);
                                if (m != null) {
                                    this.w = m.getTop();
                                }
                                jpa jpaVar4 = jpaVarArr[i6];
                                jpaVar4.x.g1(this.s, (-jpaVar4.h.getPaddingTop()) + this.w);
                            }
                        }
                        return;
                    }
                    i1();
                } else if (f == 0.0f) {
                    this.r1 = false;
                    if (this.s1 == 0) {
                        dqaVarArr[0].g(false);
                    }
                    jpaVar.n.setVisibility(8);
                    jpaVar.h.invalidate();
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
                    ofFloat.addUpdateListener(new koa(this, jpaVar, (byte) 0));
                    ofFloat.addListener(new mr1(this, z, m0 ? 1 : 0, jpaVar));
                    ofFloat.setInterpolator(n63.f);
                    ofFloat.setDuration(200L);
                    ofFloat.start();
                }
            }
        }
    }

    public final void O1(boolean z) {
        int i = 0;
        while (true) {
            jpa[] jpaVarArr = this.n0;
            if (i < jpaVarArr.length) {
                int childCount = jpaVarArr[i].h.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = jpaVarArr[i].h.getChildAt(i2);
                    if (childAt instanceof hma) {
                        ((hma) childAt).b(false, z);
                    } else if (childAt instanceof sqa) {
                        ((sqa) childAt).i(false, z);
                    } else if (childAt instanceof kma) {
                        ((kma) childAt).f(false, z);
                    } else if (childAt instanceof cma) {
                        ((cma) childAt).e(false, z);
                    } else if (childAt instanceof xy2) {
                        ((xy2) childAt).c(false, z);
                    } else if (childAt instanceof sh3) {
                        ((sh3) childAt).d0(false, z);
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
            if (!ul.Q1() && org.telegram.messenger.a.b.getResources().getConfiguration().orientation == 2) {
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
        odb odbVar;
        odb odbVar2;
        this.K1.a();
        yoa yoaVar = this.f0;
        if (yoaVar != null && (odbVar2 = yoaVar.s) != null && odbVar2 != null) {
            odbVar2.z(yoaVar.w);
        }
        jna jnaVar = this.h0;
        if (jnaVar != null && (odbVar = jnaVar.s) != null && odbVar != null) {
            odbVar.z(jnaVar.w);
        }
        for (nqa nqaVar : this.r2.values()) {
            mqa mqaVar = nqaVar.c;
            odb odbVar3 = mqaVar.s;
            if (odbVar3 != null && odbVar3 != null) {
                odbVar3.z(mqaVar.w);
            }
        }
    }

    public final void P1(float f) {
        t7 t7Var = this.p0;
        if (t7Var == null) {
            return;
        }
        jpa[] jpaVarArr = this.n0;
        jpa jpaVar = jpaVarArr[1];
        float f2 = 0.0f;
        if (jpaVar != null && jpaVar.F == 11) {
            f2 = 0.0f + f;
        }
        int i = 0;
        jpa jpaVar2 = jpaVarArr[0];
        if (jpaVar2 != null && jpaVar2.F == 11) {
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
        lna lnaVar;
        if (!o0()) {
            return fg6.M0(2131752991, null);
        }
        if (z && (lnaVar = this.a0) != null) {
            return lnaVar.getBotPreviewsSubtitle();
        }
        yoa yoaVar = this.f0;
        if (yoaVar != null && yoaVar.s != null) {
            i = 0;
            i2 = 0;
            for (int i3 = 0; i3 < yoaVar.s.i.size(); i3++) {
                k97 k97Var = (k97) yoaVar.s.i.get(i3);
                TL_stories.StoryItem storyItem = k97Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (k97.K4(messageMedia.document)) {
                        i2++;
                    } else if (k97Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        } else {
            i = 0;
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return fg6.M0(2131752991, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(fg6.G(i, "Images", new Object[0]));
        }
        if (i2 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(fg6.G(i2, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public final void Q0(int i, View view, k97 k97Var, int i2) {
        TLRPC.WebPage webPage;
        String str;
        char c;
        int i3;
        int i4;
        boolean z;
        if (k97Var != null && !this.r1) {
            pna pnaVar = this.c0;
            if (pnaVar == null || !pnaVar.f) {
                int i5 = 0;
                boolean z3 = false;
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                boolean z7 = false;
                i5 = 0;
                String str2 = null;
                odb odbVar = null;
                if (this.F1) {
                    int i6 = 8;
                    if (i2 != 8 || q()) {
                        if (k97.B0(k97Var.k) == this.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        SparseArray[] sparseArrayArr = this.c1;
                        if (sparseArrayArr[c].indexOfKey(k97Var.f1()) >= 0) {
                            sparseArrayArr[c].remove(k97Var.f1());
                            if (!k97Var.s(null, false)) {
                                this.d1--;
                            }
                        } else {
                            if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                                sparseArrayArr[c].put(k97Var.f1(), k97Var);
                                if (!k97Var.s(null, false)) {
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
                        if (view instanceof hma) {
                            hma hmaVar = (hma) view;
                            if (sparseArrayArr[c].indexOfKey(k97Var.f1()) >= 0) {
                                z3 = true;
                            }
                            hmaVar.b(z3, true);
                        } else if (view instanceof tqa) {
                            tqa tqaVar = (tqa) view;
                            if (sparseArrayArr[c].indexOfKey(k97Var.f1()) >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            tqaVar.b(0, z, true);
                        } else if (view instanceof kma) {
                            kma kmaVar = (kma) view;
                            if (sparseArrayArr[c].indexOfKey(k97Var.f1()) >= 0) {
                                z4 = true;
                            }
                            kmaVar.f(z4, true);
                        } else if (view instanceof cma) {
                            cma cmaVar = (cma) view;
                            if (sparseArrayArr[c].indexOfKey(k97Var.f1()) >= 0) {
                                z5 = true;
                            }
                            cmaVar.e(z5, true);
                        } else if (view instanceof xy2) {
                            xy2 xy2Var = (xy2) view;
                            if (sparseArrayArr[c].indexOfKey(k97Var.f1()) >= 0) {
                                z6 = true;
                            }
                            xy2Var.c(z6, true);
                        } else if (view instanceof sqa) {
                            sqa sqaVar = (sqa) view;
                            if (sparseArrayArr[c].indexOfKey(k97Var.f1()) >= 0) {
                                z7 = true;
                            }
                            sqaVar.i(z7, true);
                        }
                    } else {
                        return;
                    }
                } else {
                    vna vnaVar = this.u1;
                    dqa[] dqaVarArr = this.w1;
                    e eVar = this.y1;
                    if (i2 == 0) {
                        dqa dqaVar = dqaVarArr[i2];
                        int i7 = i - dqaVar.m;
                        if (i7 >= 0 && i7 < dqaVar.a.size()) {
                            PhotoViewer.r0().T1(null, eVar, null);
                            PhotoViewer.r0().n1(dqaVarArr[i2].a, i7, this.m1, this.f1, this.G, vnaVar);
                        }
                    } else if (i2 != 2 && i2 != 4) {
                        if (i2 == 5) {
                            PhotoViewer.r0().T1(null, eVar, null);
                            int indexOf = dqaVarArr[i2].a.indexOf(k97Var);
                            if (indexOf < 0) {
                                PhotoViewer.r0().n1(xg4.t(k97Var), 0, 0L, 0L, 0L, vnaVar);
                            } else {
                                PhotoViewer.r0().n1(dqaVarArr[i2].a, indexOf, this.m1, this.f1, this.G, vnaVar);
                            }
                        } else if (i2 == 1) {
                            if (view instanceof hma) {
                                hma hmaVar2 = (hma) view;
                                TLRPC.Document F0 = k97Var.F0();
                                if (hmaVar2.H) {
                                    if (k97Var.x()) {
                                        PhotoViewer.r0().T1(null, eVar, null);
                                        int indexOf2 = dqaVarArr[i2].a.indexOf(k97Var);
                                        if (indexOf2 < 0) {
                                            PhotoViewer.r0().n1(xg4.t(k97Var), 0, 0L, 0L, 0L, vnaVar);
                                            return;
                                        }
                                        PhotoViewer.r0().n1(dqaVarArr[i2].a, indexOf2, this.m1, this.f1, this.G, vnaVar);
                                        return;
                                    }
                                    ul.s2(k97Var, eVar.getParentActivity(), eVar);
                                } else if (!hmaVar2.G) {
                                    k97 message = hmaVar2.getMessage();
                                    message.P = true;
                                    eVar.getFileLoader().Z(F0, message, 0, 0);
                                    hmaVar2.f(true);
                                } else {
                                    eVar.getFileLoader().g(F0);
                                    hmaVar2.f(true);
                                }
                            }
                        } else if (i2 == 3) {
                            try {
                                if (k97.o1(k97Var.k) != null) {
                                    webPage = k97.o1(k97Var.k).webpage;
                                } else {
                                    webPage = null;
                                }
                                if (webPage != null && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                                    if (webPage.cached_page != null) {
                                        LaunchActivity launchActivity = LaunchActivity.H1;
                                        if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(k97Var) == null) {
                                            eVar.createArticleViewer(false).L(k97Var, null, null, null);
                                            return;
                                        }
                                        return;
                                    }
                                    String str3 = webPage.embed_url;
                                    if (str3 != null && str3.length() != 0) {
                                        rx3.D0(eVar, k97Var, this.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                        return;
                                    }
                                    str = webPage.url;
                                } else {
                                    str = null;
                                }
                                if (str == null) {
                                    ArrayList arrayList = ((kma) view).F;
                                    if (arrayList.size() > 0) {
                                        str2 = ((CharSequence) arrayList.get(0)).toString();
                                    }
                                    str = str2;
                                }
                                if (str != null) {
                                    c1(str);
                                }
                            } catch (Exception e) {
                                if4.g(e, true);
                            }
                        } else if (m0(i2)) {
                            lqa A1 = A1(i2);
                            if (A1 != null) {
                                odbVar = A1.s;
                            }
                            if (odbVar != null) {
                                dkb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                                Context context = getContext();
                                int f1 = k97Var.f1();
                                deb a = deb.a(this.n0[0].h);
                                a.e = new am9(odbVar, (byte) 28);
                                if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                                    i5 = ul.M(68.0f);
                                }
                                a.s += i5;
                                orCreateStoryViewer.G(context, f1, odbVar, a);
                            } else {
                                return;
                            }
                        }
                    } else if (view instanceof cma) {
                        ((cma) view).a();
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
        jpa jpaVar = this.n0[1];
        if (jpaVar == null || jpaVar.F != 11) {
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
        scaleX.scaleY(f3).withEndAction(new yma(this, z, (byte) 0)).setDuration(420L).setInterpolator(n63.h).start();
    }

    public final jpa R(int i) {
        int i2 = 0;
        while (true) {
            jpa[] jpaVarArr = this.n0;
            if (i2 < jpaVarArr.length) {
                jpa jpaVar = jpaVarArr[i2];
                if (jpaVar != null && jpaVar.F == i) {
                    return jpaVar;
                }
                i2++;
            } else {
                return null;
            }
        }
    }

    public final boolean R0(k97 k97Var, View view, int i, boolean z) {
        pna pnaVar;
        char c;
        int i2;
        int i3;
        final TL_stories.StoryItem storyItem;
        yoa yoaVar;
        odb odbVar;
        if (!this.F1) {
            e eVar = this.y1;
            if (eVar.getParentActivity() != null && k97Var != null && ((pnaVar = this.c0) == null || !pnaVar.f)) {
                ul.v1(eVar.getParentActivity().getCurrentFocus());
                long j = this.m1;
                int i4 = 8;
                if (z && ((x0(getClosestTab()) || getClosestTab() == 8) && !this.F1)) {
                    if (view instanceof sqa) {
                        sqa sqaVar = (sqa) view;
                        sqaVar.k(sqaVar.r, sqaVar.n, true);
                    }
                    TL_stories.StoryItem storyItem2 = k97Var.l;
                    if (storyItem2 != null) {
                        HashSet hashSet = new HashSet();
                        ArrayList<Integer> arrayList = storyItem2.albums;
                        if (arrayList != null) {
                            hashSet.addAll(arrayList);
                        }
                        boolean x0 = x0(getClosestTab());
                        sy5 L = sy5.L(eVar, view);
                        sy5 M = L.M();
                        M.b(2131231246, fg6.M0(2131753741, null), new uo1(L, (byte) 0), false);
                        M.k();
                        sy5.e(M, getStoriesController().A(j, true), hashSet, true, new et9(this, storyItem2, L, (byte) 21), new ov0(this, hashSet, storyItem2, L, (byte) 22));
                        L.b(2131231772, fg6.M0(2131744404, null), new f20(L, M, (byte) 12), false);
                        L.k();
                        L.b(2131232365, fg6.M0(2131744388, null), new xla(this, k97Var, view, i, (byte) 2), false);
                        if (x0) {
                            int x1 = x1(getClosestTab());
                            String v = getStoriesController().v(x1, j);
                            L.b(2131232805, fg6.M0(2131744389, null), new sma(this, x1, (byte) 4), false);
                            storyItem = storyItem2;
                            L.b(2131232337, fg6.M0(2131744390, null), new xla(this, x1, storyItem, v, (byte) 3), false);
                        } else {
                            storyItem = storyItem2;
                            if (getClosestTab() == 8 && (yoaVar = this.f0) != null && (odbVar = yoaVar.s) != null) {
                                if (odbVar.m(storyItem.id)) {
                                    L.b(2131231007, fg6.M0(2131744386, null), new Runnable(this) {
                                        public final oqa b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            oqa oqaVar = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, oqaVar.I1, oqaVar.getContext());
                                                    String M0 = fg6.M0(2131751445, null);
                                                    wd wdVar = alertDialog$Builder.a;
                                                    wdVar.S = M0;
                                                    wdVar.U = fg6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(fg6.M0(2131751556, null), new fna(oqaVar, storyItem3));
                                                    alertDialog$Builder.g(fg6.M0(2131752563, null), new dma((byte) 3));
                                                    wdVar.show();
                                                    wdVar.k();
                                                    return;
                                                case 1:
                                                    oqaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    oqaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    oqaVar.G0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                } else {
                                    L.b(2131231003, fg6.M0(2131744391, null), new Runnable(this) {
                                        public final oqa b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            oqa oqaVar = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, oqaVar.I1, oqaVar.getContext());
                                                    String M0 = fg6.M0(2131751445, null);
                                                    wd wdVar = alertDialog$Builder.a;
                                                    wdVar.S = M0;
                                                    wdVar.U = fg6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(fg6.M0(2131751556, null), new fna(oqaVar, storyItem3));
                                                    alertDialog$Builder.g(fg6.M0(2131752563, null), new dma((byte) 3));
                                                    wdVar.show();
                                                    wdVar.k();
                                                    return;
                                                case 1:
                                                    oqaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    oqaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    oqaVar.G0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                }
                            }
                            L.b(2131232059, fg6.M0(2131744396, null), new Runnable(this) {
                                public final oqa b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stories.StoryItem storyItem3 = storyItem;
                                    oqa oqaVar = this.b;
                                    switch (b) {
                                        case 0:
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, oqaVar.I1, oqaVar.getContext());
                                            String M0 = fg6.M0(2131751445, null);
                                            wd wdVar = alertDialog$Builder.a;
                                            wdVar.S = M0;
                                            wdVar.U = fg6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                            alertDialog$Builder.j(fg6.M0(2131751556, null), new fna(oqaVar, storyItem3));
                                            alertDialog$Builder.g(fg6.M0(2131752563, null), new dma((byte) 3));
                                            wdVar.show();
                                            wdVar.k();
                                            return;
                                        case 1:
                                            oqaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                            return;
                                        case 2:
                                            oqaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                            return;
                                        default:
                                            oqaVar.G0(storyItem3);
                                            return;
                                    }
                                }
                            }, false);
                        }
                        L.b(2131232116, fg6.M0(2131751556, null), new Runnable(this) {
                            public final oqa b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r3;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                oqa oqaVar = this.b;
                                switch (b) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, oqaVar.I1, oqaVar.getContext());
                                        String M0 = fg6.M0(2131751445, null);
                                        wd wdVar = alertDialog$Builder.a;
                                        wdVar.S = M0;
                                        wdVar.U = fg6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(fg6.M0(2131751556, null), new fna(oqaVar, storyItem3));
                                        alertDialog$Builder.g(fg6.M0(2131752563, null), new dma((byte) 3));
                                        wdVar.show();
                                        wdVar.k();
                                        return;
                                    case 1:
                                        oqaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        return;
                                    case 2:
                                        oqaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        return;
                                    default:
                                        oqaVar.G0(storyItem3);
                                        return;
                                }
                            }
                        }, true);
                        L.i = (byte) 3;
                        L.u = true;
                        L.v = true;
                        L.S = true;
                        L.T = (byte) 3;
                        Point point = ul.q;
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
                    if (k97.B0(k97Var.k) == j) {
                        c = 0;
                    } else {
                        c = 1;
                    }
                    SparseArray[] sparseArrayArr = this.c1;
                    sparseArrayArr[c].put(k97Var.f1(), k97Var);
                    if (!k97Var.s(null, false)) {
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
                        ul.y(view2);
                        arrayList2.add(ObjectAnimator.ofFloat(view2, View.SCALE_Y, 0.1f, 1.0f));
                        i5++;
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    this.e1 = false;
                    if (view instanceof hma) {
                        ((hma) view).b(true, true);
                    } else if (view instanceof tqa) {
                        ((tqa) view).b(i, true, true);
                    } else if (view instanceof kma) {
                        ((kma) view).f(true, true);
                    } else if (view instanceof cma) {
                        ((cma) view).e(true, true);
                    } else if (view instanceof xy2) {
                        ((xy2) view).c(true, true);
                    } else if (view instanceof sqa) {
                        ((sqa) view).i(true, true);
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
        odb odbVar;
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
                    k97 k97Var = (k97) sparseArrayArr[0].valueAt(i3);
                    yoa yoaVar = this.f0;
                    if (yoaVar != null && (odbVar = yoaVar.s) != null && !odbVar.m(k97Var.f1())) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oqa.S1(boolean):void");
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
        jpa jpaVar;
        int i;
        int i2;
        jpa jpaVar2;
        int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        jpa[] jpaVarArr = this.n0;
        if (i3 != 0 || jpaVarArr[1].getVisibility() == 0) {
            if (this.k1) {
                jpaVarArr[0].setTranslationX((-f) * jpaVar2.getMeasuredWidth());
                jpaVarArr[1].setTranslationX(jpaVarArr[0].getMeasuredWidth() - (jpaVarArr[0].getMeasuredWidth() * f));
            } else {
                jpaVarArr[0].setTranslationX(jpaVar.getMeasuredWidth() * f);
                jpaVarArr[1].setTranslationX((jpaVarArr[0].getMeasuredWidth() * f) - jpaVarArr[0].getMeasuredWidth());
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
                jpa jpaVar3 = jpaVarArr[0];
                jpaVarArr[0] = jpaVarArr[1];
                jpaVarArr[1] = jpaVar3;
                jpaVar3.setVisibility(8);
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
            jpa[] jpaVarArr = this.n0;
            boolean z = false;
            jpa jpaVar = jpaVarArr[0];
            if (jpaVar != null) {
                int i = jpaVar.F;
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
                        fma.A(T);
                    } else if (Y(jpaVarArr[0].F) >= 5 || x0(jpaVarArr[0].F)) {
                        fma.E(T);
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
            i = ul.M(52.0f);
        } else {
            i = 0;
        }
        return i2 + i;
    }

    public final Boolean U1(View view, View view2) {
        if (!this.r1) {
            jpa[] jpaVarArr = this.n0;
            boolean z = false;
            jpa jpaVar = jpaVarArr[0];
            if (jpaVar != null) {
                if (!this.n1 || !m0(jpaVar.F)) {
                    int i = jpaVarArr[0].F;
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
                            fma.A(T);
                        } else if (Y(jpaVarArr[0].F) >= 5 || x0(jpaVarArr[0].F)) {
                            fma.E(T);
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
        int Z = Z(i) + ul.M(54.0f) + i3 + this.u2;
        if (i == 9) {
            i2 = ul.M(64.0f);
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
        jpa[] jpaVarArr = this.n0;
        jpa jpaVar = jpaVarArr[1];
        if (jpaVar != null && h0(jpaVar.F)) {
            f2 = 0.0f + f;
        }
        jpa jpaVar2 = jpaVarArr[0];
        if (jpaVar2 != null && h0(jpaVar2.F)) {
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
        jqa jqaVar = this.h0.x;
        if (jqaVar != null) {
            if (z && getClosestTab() == 9) {
                z5 = true;
            } else {
                z5 = false;
            }
            jqaVar.b(z5);
        }
        jqa jqaVar2 = this.f0.x;
        if (jqaVar2 != null) {
            if (z && getClosestTab() == 8) {
                z4 = true;
            } else {
                z4 = false;
            }
            jqaVar2.b(z4);
        }
        for (nqa nqaVar : this.r2.values()) {
            mqa mqaVar = nqaVar.c;
            if (mqaVar.s != null) {
                jqa jqaVar3 = mqaVar.x;
                if (z && getClosestTab() == nqaVar.a) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                jqaVar3.b(z3);
            }
        }
        t7 t7Var = this.q0;
        if (t7Var != null) {
            ioa ioaVar = this.M0;
            if (ioaVar != null && ioaVar.a() && getSelectedTab() == 11) {
                i = 2131745541;
            } else {
                i = 2131745509;
            }
            t7Var.setSearchFieldHint(fg6.M0(i, null));
        }
        D();
        C(true, true);
    }

    public final float X(float f) {
        float f2 = 0.0f;
        if (n0()) {
            return 0.0f;
        }
        jpa[] jpaVarArr = this.n0;
        jpa jpaVar = jpaVarArr[1];
        if (jpaVar != null && t0(jpaVar.F) && jpaVarArr[1].F != 11) {
            f2 = 0.0f + f;
        }
        jpa jpaVar2 = jpaVarArr[0];
        if (jpaVar2 != null && t0(jpaVar2.F) && jpaVarArr[0].F != 11) {
            return (1.0f - f) + f2;
        }
        return f2;
    }

    public void X0(float f) {
        O0();
    }

    public final int Y(int i) {
        lqa A1;
        odb odbVar;
        if (m0(i) && (A1 = A1(i)) != null && (odbVar = A1.s) != null) {
            return odbVar.g();
        }
        return 0;
    }

    public final void Y0(int i, long j, e eVar) {
        new n9a(eVar, j, this.p1[1], new vr7(this, j, i, (byte) 2)).show();
    }

    public final int Z(int i) {
        float f;
        pna pnaVar = this.c0;
        if (pnaVar != null && (x0(i) || i == 8)) {
            f = pnaVar.getVisibilityFactor() * ul.M(40.0f);
        } else {
            f = 0.0f;
        }
        return (int) f;
    }

    public final void Z0(int i, long j, e eVar) {
        xj.s0(eVar, fg6.M0(2131751556, null), ul.U2(fg6.a0(null, null, 2131744394, getStoriesController().v(i, j))), fg6.M0(2131751556, null), true, new dd2(this, j, i, (byte) 6));
    }

    public final void a1(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        nvb resourceProvider = eVar.getResourceProvider();
        zf zfVar = new zf(this, j, i, (byte) 6);
        Pattern pattern = xj.a;
        xj.O(context, eVar, fg6.M0(2131744381, null), fg6.M0(2131744380, null), fg6.M0(2131744379, null), v, 12, fg6.M0(2131745953, null), resourceProvider, zfVar);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.Ai));
        hashSet.add(Integer.valueOf(svb.d6));
        hashSet.add(Integer.valueOf(svb.yi));
        hashSet.add(Integer.valueOf(svb.zi));
        hashSet.add(Integer.valueOf(svb.K6));
        hashSet.add(Integer.valueOf(svb.J6));
        hashSet.add(Integer.valueOf(svb.z6));
        hashSet.add(Integer.valueOf(svb.qj));
        hashSet.add(Integer.valueOf(svb.xi));
        hashSet.add(Integer.valueOf(svb.A6));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.Z8));
        hashSet.add(Integer.valueOf(svb.X8));
        hashSet.add(Integer.valueOf(svb.y6));
        hashSet.add(Integer.valueOf(svb.m6));
        hashSet.add(Integer.valueOf(svb.ji));
        hashSet.add(Integer.valueOf(svb.e7));
        hashSet.add(Integer.valueOf(svb.f7));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.x7));
        hashSet.add(Integer.valueOf(svb.t7));
        hashSet.add(Integer.valueOf(svb.w7));
        hashSet.add(Integer.valueOf(svb.be));
        hashSet.add(Integer.valueOf(svb.nd));
    }

    public final void b1(int i, boolean z) {
        jpa[] jpaVarArr = this.n0;
        if (jpaVarArr[0].F == i) {
            return;
        }
        jpa jpaVar = jpaVarArr[1];
        jpaVar.F = i;
        jpaVar.setVisibility(0);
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
            jpa[] jpaVarArr = this.n0;
            if (i2 >= jpaVarArr.length) {
                break;
            }
            jpa jpaVar = jpaVarArr[i2];
            if (jpaVar != null) {
                int i4 = jpaVar.F;
                if ((z && i == 8 && x0(i4)) || i4 == i) {
                    i3++;
                    width = jpaVarArr[i2].getTranslationX();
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
        boolean F3 = ul.F3(str);
        e eVar = this.y1;
        if (F3) {
            xj.n0(eVar, str, true, true);
        } else {
            q11.u(eVar.getParentActivity(), str);
        }
    }

    public final float d0(int i, boolean z) {
        float f = 0.0f;
        int i2 = 0;
        while (true) {
            jpa[] jpaVarArr = this.n0;
            if (i2 < jpaVarArr.length) {
                jpa jpaVar = jpaVarArr[i2];
                if (jpaVar != null) {
                    int i3 = jpaVar.F;
                    if ((z && i == 8 && x0(i3)) || i3 == i) {
                        f = (1.0f - Math.abs(jpaVarArr[i2].getTranslationX() / getWidth())) + f;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oqa.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        loa loaVar = this.L0;
        if (loaVar != null) {
            canvas.save();
            canvas.translate(loaVar.getX(), loaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        hoa hoaVar = this.U0;
        if (hoaVar != null) {
            int i = hoaVar.U;
            if ((i == 3 || i == 1) && this.S0 == null) {
                canvas.save();
                canvas.translate(hoaVar.getX(), hoaVar.getY());
                hoaVar.setDrawOverlay(true);
                hoaVar.draw(canvas);
                hoaVar.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.h2 && (view instanceof jpa) && this.l2 < this.j2) {
            canvas.save();
            canvas.clipRect(0, -this.l2, getWidth(), getHeight() + this.k2);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        } else if (view == this.U0 && this.S0 == null) {
            canvas.save();
            jpa[] jpaVarArr = this.n0;
            float top = jpaVarArr[0].getTop();
            pna pnaVar = this.c0;
            if (pnaVar != null && ((i = jpaVarArr[0].F) == 8 || x0(i))) {
                top -= pnaVar.getVisualHeight();
            }
            canvas.clipRect(0.0f, top, view.getMeasuredWidth(), view.getMeasuredHeight() + top + ul.M(12.0f));
            boolean drawChild2 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild2;
        } else {
            return super.drawChild(canvas, view, j);
        }
    }

    public final int e0(int i) {
        nvb nvbVar = this.I1;
        if (nvbVar != null) {
            return nvbVar.j(i);
        }
        return svb.x0(null, i, false);
    }

    public final void e1(ArrayList arrayList, boolean z) {
        boolean z3;
        boolean z4;
        yoa yoaVar = this.f0;
        if (yoaVar != null && yoaVar.s != null) {
            e eVar = this.y1;
            if (z && arrayList.size() > eVar.getMessagesController().n4.A2.f()) {
                f10.v(fg6.G(eVar.getMessagesController().n4.A2.f(), "StoriesPinLimit", new Object[0]), h41.b0(eVar), 2131623982, 36);
                return;
            }
            odb odbVar = yoaVar.s;
            int i = odbVar.c;
            ArrayList arrayList2 = odbVar.g;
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
            if (arrayList3.size() > qh7.s1(i).n4.A2.f()) {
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
                    odbVar.d(true);
                    TL_stories.TL_togglePinnedToTop tL_togglePinnedToTop = new TL_stories.TL_togglePinnedToTop();
                    tL_togglePinnedToTop.id.addAll(arrayList2);
                    tL_togglePinnedToTop.peer = qh7.s1(i).j1(odbVar.d);
                    ConnectionsManager.getInstance(i).sendRequest(tL_togglePinnedToTop, new sg2((byte) 11));
                }
                z5 = z3;
            }
            if (z5) {
                f10.v(fg6.G(eVar.getMessagesController().n4.A2.f(), "StoriesPinLimit", new Object[0]), h41.b0(eVar), 2131623982, 36);
            } else if (z) {
                h41.b0(eVar).I(2131624056, ul.U2(fg6.G(arrayList.size(), "StoriesPinned", new Object[0])), fg6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
            } else {
                f10.v(fg6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), h41.b0(eVar), 2131624062, 36);
            }
        }
    }

    public final void f(View view) {
        jpa[] jpaVarArr = this.n0;
        addView(view, Math.max(indexOfChild(jpaVarArr[0]), indexOfChild(jpaVarArr[1])) + 1, n0f.e(-1, 0, 48));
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
        jpa jpaVar;
        lna lnaVar;
        int i2;
        int i3;
        int closestTab = getClosestTab();
        loa loaVar = this.L0;
        SparseIntArray sparseIntArray = loaVar.P;
        int i4 = loaVar.n;
        int i5 = -1;
        if (z) {
            i = 1;
        } else {
            i = -1;
        }
        int i6 = sparseIntArray.get(i4 + i, -1);
        pna pnaVar = this.c0;
        if (pnaVar != null) {
            if (!x0(closestTab) && closestTab != 8) {
                if (x0(i6) || i6 == 8) {
                    i5 = pnaVar.getCurrentAlbumId();
                }
            } else {
                sqc sqcVar = pnaVar.b;
                SparseIntArray sparseIntArray2 = sqcVar.c0;
                int i7 = sqcVar.G;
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
                jpa[] jpaVarArr = this.n0;
                jpa jpaVar2 = jpaVarArr[0];
                if (jpaVar2 != null && jpaVar2.F == 13 && (lnaVar = this.a0) != null) {
                    xr0 xr0Var = lnaVar.n;
                    if (!z) {
                    }
                }
                jpa jpaVar3 = jpaVarArr[0];
                mna mnaVar = this.b0;
                if (jpaVar3 != null && jpaVar3.F == 14 && mnaVar != null) {
                    xr0 xr0Var2 = mnaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.F1 || (jpaVar = jpaVarArr[0]) == null || jpaVar.F != 13) && ((mnaVar == null || !mnaVar.h()) && (pnaVar == null || !pnaVar.f))) {
                    L1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    j0();
                    this.B1 = false;
                    this.A1 = true;
                    this.C1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    loaVar.setEnabled(false);
                    jpa jpaVar4 = jpaVarArr[1];
                    jpaVar4.F = i6;
                    jpaVar4.setVisibility(0);
                    this.k1 = z;
                    E1(true);
                    if (z) {
                        jpaVarArr[1].setTranslationX(jpaVarArr[0].getMeasuredWidth());
                    } else {
                        jpaVarArr[1].setTranslationX(-jpaVarArr[0].getMeasuredWidth());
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
                spannableStringBuilder.append((CharSequence) fg6.M0(2131746377, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.c2.setSpan(new ro2(2131231151, 0), 0, 1, 33);
                this.c2.append((CharSequence) "  ").append((CharSequence) fg6.M0(2131744408, null));
            }
        }
        return this.c2;
    }

    public final boolean g0() {
        SparseArray[] sparseArrayArr;
        k97 k97Var;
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
                if (num.intValue() > 0 && (k97Var = (k97) sparseArrayArr[i].get(num.intValue())) != null && (message = k97Var.k) != null && message.noforwards) {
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

    public SparseArray<k97> getActionModeSelected() {
        return this.c1[0];
    }

    public float getBottomButtonStoriesVisibility() {
        jpa jpaVar;
        jpa jpaVar2;
        boolean z;
        boolean z3;
        odb odbVar;
        odb odbVar2;
        float f = 1.0f;
        jpa[] jpaVarArr = this.n0;
        if (jpaVarArr != null && (jpaVar = jpaVarArr[0]) != null && (jpaVar2 = jpaVarArr[1]) != null && jpaVar.w != null && jpaVar2.w != null) {
            int i = jpaVar.F;
            int i2 = jpaVar2.F;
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
                float visibilityFactor = 1.0f - jpaVarArr[0].w.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - jpaVarArr[1].w.getVisibilityFactor();
                lqa A1 = A1(jpaVarArr[0].F);
                if (i == 8 || (A1 != null && (odbVar2 = A1.s) != null && odbVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                lqa A12 = A1(i2);
                if (i2 != 8 && (A12 == null || (odbVar = A12.s) == null || odbVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z3) {
                    f = visibilityFactor;
                }
                return ul.T1(visibilityFactor, f, Math.abs(jpaVarArr[0].getTranslationX() / jpaVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        jpa[] jpaVarArr = this.n0;
        jpa jpaVar = jpaVarArr[1];
        if (jpaVar != null && jpaVar.getVisibility() == 0) {
            if (this.j1 && !this.l1) {
                return jpaVarArr[1].F;
            }
            if (Math.abs(jpaVarArr[1].getTranslationX()) < jpaVarArr[1].getMeasuredWidth() / 2.0f) {
                return jpaVarArr[1].F;
            }
        }
        return getSelectedTab();
    }

    public ce9 getCurrentListView() {
        woa woaVar;
        jpa jpaVar = this.n0[0];
        int i = jpaVar.F;
        if (i == 13) {
            return this.a0.getCurrentListView();
        }
        if (i == 14) {
            return this.b0.getCurrentListView();
        }
        if (i == 12 && (woaVar = this.W) != null) {
            return woaVar.a.A0;
        }
        return jpaVar.h;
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

    public g99 getSearchOptionsItem() {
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
        pna pnaVar = this.c0;
        if (pnaVar != null && currentTabId == 8) {
            int currentAlbumId = pnaVar.getCurrentAlbumId();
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
            jpa[] jpaVarArr = this.n0;
            if (i < jpaVarArr.length) {
                jpa jpaVar = jpaVarArr[i];
                if (jpaVar != null) {
                    f = ((1.0f - Math.abs(jpaVar.getTranslationX() / getWidth())) * jpaVar.F) + f;
                }
                i++;
            } else {
                return f;
            }
        }
    }

    public ArrayList<swb> getThemeDescriptions() {
        ArrayList<swb> arrayList = new ArrayList<>();
        arrayList.add(new swb(this.D0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.z6));
        int i = svb.z8;
        arrayList.add(new swb(this.o0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        t7 t7Var = this.x0;
        if (t7Var != null) {
            arrayList.add(new swb(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        }
        t7 t7Var2 = this.w0;
        if (t7Var2 != null) {
            arrayList.add(new swb(t7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        }
        Drawable[] drawableArr = {this.G0};
        int i2 = svb.y8;
        ImageView imageView = this.F0;
        arrayList.add(new swb(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (rwb) null, i2));
        arrayList.add(new swb(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.E0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.d6));
        arrayList.add(new swb(this.L0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (rwb) null, svb.vi));
        loa loaVar = this.L0;
        arrayList.add(new swb(loaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.ui));
        arrayList.add(new swb(loaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.ti));
        arrayList.add(new swb(loaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.wi));
        hoa hoaVar = this.U0;
        if (hoaVar != null) {
            arrayList.add(new swb(hoaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (rwb) null, svb.v7));
            arrayList.add(new swb(hoaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (rwb) null, svb.u7));
            arrayList.add(new swb(hoaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (rwb) null, svb.y7));
            arrayList.add(new swb(hoaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (rwb) null, svb.A7));
        }
        final int i3 = 0;
        while (true) {
            jpa[] jpaVarArr = this.n0;
            if (i3 < jpaVarArr.length) {
                rwb rwbVar = new rwb() {
                    @Override
                    public final void b() {
                        jpa[] jpaVarArr2 = oqa.this.n0;
                        int i4 = i3;
                        tna tnaVar = jpaVarArr2[i4].h;
                        if (tnaVar != null) {
                            int childCount = tnaVar.getChildCount();
                            for (int i5 = 0; i5 < childCount; i5++) {
                                View childAt = jpaVarArr2[i4].h.getChildAt(i5);
                                if (childAt instanceof tqa) {
                                    tqa tqaVar = (tqa) childAt;
                                    for (int i6 = 0; i6 < 6; i6++) {
                                        tqaVar.a[i6].e.invalidate();
                                    }
                                } else if (childAt instanceof c29) {
                                    ((c29) childAt).A(0);
                                } else if (childAt instanceof ric) {
                                    ((ric) childAt).i(0);
                                }
                            }
                        }
                    }

                    @Override
                    public final void a(float f) {
                    }
                };
                arrayList.add(new swb(jpaVarArr[i3].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.s8));
                arrayList.add(new swb(jpaVarArr[i3].h, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.i6));
                arrayList.add(new swb(jpaVarArr[i3].w, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.c7));
                int i4 = svb.h6;
                arrayList.add(new swb(jpaVarArr[i3].h, 0, new Class[]{kf6.class}, new String[]{"progressBar"}, (Drawable[]) null, (rwb) null, i4));
                arrayList.add(new swb(jpaVarArr[i3].h, 0, new Class[]{ric.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, rwbVar, svb.n6));
                arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, rwbVar, svb.O7));
                arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, rwbVar, svb.P7));
                arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, rwbVar, svb.Q7));
                arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, rwbVar, svb.R7));
                arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, rwbVar, svb.S7));
                arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, rwbVar, svb.T7));
                arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, rwbVar, svb.U7));
                int i5 = svb.i7;
                arrayList.add(new swb(jpaVarArr[i3].h, 8192, new Class[]{hma.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i5));
                int i6 = svb.k7;
                arrayList.add(new swb(jpaVarArr[i3].h, 16384, new Class[]{hma.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i6));
                arrayList.add(new swb(jpaVarArr[i3].h, 8, new Class[]{hma.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (rwb) null, svb.oj));
                arrayList.add(new swb(jpaVarArr[i3].h, 0, new Class[]{kf6.class}, new String[]{"progressBar"}, (Drawable[]) null, (rwb) null, i4));
                arrayList.add(new swb(jpaVarArr[i3].h, 8192, new Class[]{cma.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i5));
                arrayList.add(new swb(jpaVarArr[i3].h, 16384, new Class[]{cma.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i6));
                arrayList.add(new swb(jpaVarArr[i3].h, 8192, new Class[]{kma.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i5));
                arrayList.add(new swb(jpaVarArr[i3].h, 16384, new Class[]{kma.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i6));
                arrayList.add(new swb(jpaVarArr[i3].h, 8192, new Class[]{tqa.class}, (Paint) null, (Drawable[]) null, rwbVar, i5));
                arrayList.add(new swb(jpaVarArr[i3].h, 16384, new Class[]{tqa.class}, (Paint) null, (Drawable[]) null, rwbVar, i6));
                arrayList.add(new swb(jpaVarArr[i3].h, 0, new Class[]{xy2.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (rwb) null, svb.Ai));
                arrayList.add(new swb(jpaVarArr[i3].h, 8192, new Class[]{xy2.class}, (Paint) null, (Drawable[]) null, rwbVar, i5));
                arrayList.add(new swb(jpaVarArr[i3].h, 16384, new Class[]{xy2.class}, (Paint) null, (Drawable[]) null, rwbVar, i6));
                arrayList.add(new swb(jpaVarArr[i3].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.B0}, (rwb) null, svb.b7));
                arrayList.add(new swb(jpaVarArr[i3].w.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.G6));
                arrayList.add(new swb(jpaVarArr[i3].w.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.y6));
                i3++;
            } else {
                return arrayList;
            }
        }
    }

    public int getTopPanelShift() {
        return this.u2;
    }

    public final void h(mpa mpaVar, e eVar, long j, int i) {
        String K;
        if (j > 0) {
            K = ijc.p(qh7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j)));
        } else {
            K = se2.K(qh7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j)), false);
        }
        if (K == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        ez6.u(sb, qh7.s1(eVar.getCurrentAccount()).P2, "/", K, "/a/");
        sb.append(i);
        String sb2 = sb.toString();
        mpaVar.X(2131231764, new et9(this, sb2, eVar, (byte) 20), fg6.M0(2131744387, null), false, true);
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

    public final void h1(ie9 ie9Var) {
        if (ie9Var instanceof iqa) {
            ArrayList arrayList = this.H0;
            ArrayList arrayList2 = this.I0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
        } else if (ie9Var == this.P) {
            ArrayList arrayList3 = this.J0;
            ArrayList arrayList4 = this.K0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
        } else {
            xpa xpaVar = this.Q;
            if (ie9Var == xpaVar) {
                xpaVar.r = null;
            }
        }
    }

    public final void i(mpa mpaVar) {
        float f;
        final View[] viewArr = {mpaVar.X(2131232446, new Runnable(this) {
            public final oqa b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                oqa oqaVar = this.b;
                switch (b) {
                    case 0:
                        oqaVar.T1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        oqaVar.U1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, fg6.M0(2131748394, null), false, false), mpaVar.X(2131232447, new Runnable(this) {
            public final oqa b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                oqa oqaVar = this.b;
                switch (b) {
                    case 0:
                        oqaVar.T1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        oqaVar.U1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, fg6.M0(2131748393, null), false, false)};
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
        mna mnaVar = this.b0;
        if (mnaVar != null && mnaVar.h()) {
            return mnaVar.g();
        }
        pna pnaVar = this.c0;
        if (pnaVar != null && pnaVar.f) {
            if (!pnaVar.a()) {
                lqa reorderingAlbumAdapter = getReorderingAlbumAdapter();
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
            jpa[] jpaVarArr = this.n0;
            if (i2 < jpaVarArr.length) {
                tna tnaVar = jpaVarArr[i2].h;
                if (tnaVar != null) {
                    int i3 = 0;
                    int i4 = 0;
                    for (int i5 = 0; i5 < tnaVar.getChildCount(); i5++) {
                        View childAt = tnaVar.getChildAt(i5);
                        if (childAt instanceof sqa) {
                            sqa sqaVar = (sqa) childAt;
                            int messageId = sqaVar.getMessageId();
                            i4 = sqaVar.getTop();
                            i3 = messageId;
                        }
                        if (childAt instanceof hma) {
                            hma hmaVar = (hma) childAt;
                            int f1 = hmaVar.getMessage().f1();
                            i4 = hmaVar.getTop();
                            i3 = f1;
                        }
                        if (childAt instanceof cma) {
                            cma cmaVar = (cma) childAt;
                            i3 = cmaVar.getMessage().f1();
                            i4 = cmaVar.getTop();
                        }
                        if (i3 != 0) {
                            break;
                        }
                    }
                    if (i3 != 0) {
                        int i6 = jpaVarArr[i2].F;
                        int i7 = -1;
                        if (m0(i6)) {
                            lqa A1 = A1(i6);
                            if (A1 != null && A1.s != null) {
                                int i8 = 0;
                                while (true) {
                                    if (i8 >= A1.s.i.size()) {
                                        break;
                                    } else if (i3 == ((k97) A1.s.i.get(i8)).f1()) {
                                        i7 = i8;
                                        break;
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                            i = i7;
                        } else if (i6 >= 0) {
                            dqa[] dqaVarArr = this.w1;
                            if (i6 < dqaVarArr.length) {
                                int i9 = 0;
                                while (true) {
                                    if (i9 >= dqaVarArr[i6].a.size()) {
                                        break;
                                    } else if (i3 == ((k97) dqaVarArr[i6].a.get(i9)).f1()) {
                                        i7 = i9;
                                        break;
                                    } else {
                                        i9++;
                                    }
                                }
                                i = dqaVarArr[i6].m + i7;
                            }
                        }
                        if (i7 >= 0) {
                            ((l96) tnaVar.getLayoutManager()).g1(i, (-jpaVarArr[i2].h.getPaddingTop()) + i4);
                            if (this.r1) {
                                jpa jpaVar = jpaVarArr[i2];
                                jpaVar.r.g1(i, (-jpaVar.h.getPaddingTop()) + i4);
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

    public final void j(tna tnaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = tnaVar.getChildCount();
        wn4 wn4Var = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = tnaVar.getChildAt(i2);
            if (childAt instanceof wn4) {
                wn4Var = childAt;
            }
        }
        if (wn4Var != null) {
            tnaVar.removeView(wn4Var);
        }
        getViewTreeObserver().addOnPreDrawListener(new qoa(this, tnaVar, sparseBooleanArray, wn4Var, i));
    }

    public final void j0() {
        ul.r(this.P0);
        km1 km1Var = this.N0;
        if (km1Var.getTag() == null) {
            return;
        }
        km1Var.setTag(null);
        AnimatorSet animatorSet = this.O0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.O0 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.O0 = animatorSet2;
        animatorSet2.setDuration(180L);
        this.O0.playTogether(ObjectAnimator.ofFloat(km1Var, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(km1Var, View.TRANSLATION_Y, (-ul.M(48.0f)) + this.R0));
        this.O0.setInterpolator(n63.g);
        this.O0.addListener(new ooa(this, (byte) 0));
        this.O0.start();
    }

    public final void j1(int i) {
        loa loaVar;
        if (!this.R1 && (loaVar = this.L0) != null) {
            loaVar.g(null, i, loaVar.Q.get(i));
        }
    }

    @Override
    public final void k(sh3 sh3Var) {
        int i;
        e eVar = this.y1;
        if (eVar != null && eVar.getMessagesController().O1().J(sh3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            dkb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
            Context context = eVar.getContext();
            long dialogId = sh3Var.getDialogId();
            deb a = deb.a((ce9) sh3Var.getParent());
            if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                i = ul.M(68.0f);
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
        loa loaVar = this.L0;
        if (loaVar != null) {
            if (x0(i)) {
                i2 = 8;
            } else {
                i2 = i;
            }
            loaVar.i(f, i2);
        }
        pna pnaVar = this.c0;
        if (pnaVar != null) {
            sqc sqcVar = pnaVar.b;
            if (x0(i)) {
                sqcVar.g(f, x1(i));
            } else if (i == 8) {
                sqcVar.g(f, 0);
            }
        }
    }

    @Override
    public final boolean l() {
        return false;
    }

    public boolean l0() {
        return !(this instanceof aj5);
    }

    public final void l1(ArrayList arrayList, TLRPC.ChatFull chatFull) {
        int i = 0;
        while (true) {
            jpa[] jpaVarArr = this.n0;
            if (i < jpaVarArr.length) {
                jpa jpaVar = jpaVarArr[i];
                if (jpaVar.F != 7 || jpaVar.h.getAdapter() == null || jpaVarArr[i].h.getAdapter().b() == 0 || this.y1.getMessagesController().O1().j.size() <= 0) {
                    i++;
                } else {
                    return;
                }
            } else {
                if (this.G == 0) {
                    bpa bpaVar = this.d0;
                    bpaVar.d = chatFull;
                    bpaVar.e = arrayList;
                }
                S1(true);
                for (int i2 = 0; i2 < jpaVarArr.length; i2++) {
                    jpa jpaVar2 = jpaVarArr[i2];
                    if (jpaVar2.F == 7 && jpaVar2.h.getAdapter() != null) {
                        ul.r2(jpaVarArr[i2].h);
                    }
                }
                return;
            }
        }
    }

    public final void m(boolean z) {
        int i;
        g99 g99Var = this.v0;
        if (g99Var != null && this.b2 != z) {
            this.b2 = z;
            if (!z && g99Var.getAnimatedDrawable().b0 < 20) {
                g99Var.getAnimatedDrawable().L(0);
            } else {
                d99 animatedDrawable = g99Var.getAnimatedDrawable();
                if (this.b2) {
                    i = 50;
                } else {
                    i = 100;
                }
                animatedDrawable.L(i);
            }
            g99Var.getAnimatedDrawable().start();
        }
    }

    public final void m1(int i, int i2, int i3, int i4) {
        jpa[] jpaVarArr;
        boolean z;
        boolean z3;
        this.h2 = true;
        this.i2 = i;
        this.j2 = i2;
        this.k2 = i3;
        this.d2 = i4;
        p();
        mna mnaVar = this.b0;
        if (mnaVar != null) {
            if (mnaVar.N != i2 || mnaVar.O != i3) {
                mnaVar.N = i2;
                mnaVar.O = i3;
                if (i2 == 0 && i3 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                mnaVar.setClipChildren(z);
                xr0 xr0Var = mnaVar.h;
                if (i2 == 0 && i3 == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                xr0Var.setClipChildren(z3);
                mnaVar.q();
            }
            K1();
        }
        for (jpa jpaVar : this.n0) {
            if (jpaVar != null) {
                jpaVar.setClipChildren(false);
                M1(jpaVar);
                setPageOverscan(jpaVar.h);
                setPageOverscan(jpaVar.n);
                int paddingTop = jpaVar.h.getPaddingTop();
                tna tnaVar = jpaVar.h;
                int paddingLeft = tnaVar.getPaddingLeft();
                tna tnaVar2 = jpaVar.h;
                int V = V(jpaVar.F);
                tnaVar2.i3 = V;
                int paddingRight = jpaVar.h.getPaddingRight();
                tna tnaVar3 = jpaVar.h;
                int U = U(w0());
                tnaVar3.j3 = U;
                tnaVar.setPadding(paddingLeft, V, paddingRight, U);
                int paddingTop2 = paddingTop - jpaVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    ul.K(jpaVar.h, new rma(jpaVar, paddingTop2, (byte) 1));
                }
                jpaVar.w.setPadding(0, i, 0, i4);
                woa woaVar = this.W;
                if (woaVar != null && woaVar.getParent() == jpaVar) {
                    o1(ul.M(56.0f) + i, woaVar);
                }
                lna lnaVar = this.a0;
                if (lnaVar != null && lnaVar.getParent() == jpaVar) {
                    o1(i, lnaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    public final void n(int i) {
        int i2;
        jpa R = R(this.s1);
        this.s = -1;
        if (R != null) {
            R.h.G0();
            this.t1 = i;
            R.n.setVisibility(0);
            boolean m0 = m0(this.s1);
            ipa ipaVar = R.n;
            if (m0) {
                ipaVar.setAdapter(B1(this.s1));
            } else {
                ipaVar.setAdapter(this.L);
            }
            ipa ipaVar2 = R.n;
            int paddingLeft = ipaVar2.getPaddingLeft();
            ipa ipaVar3 = R.n;
            int V = V(R.F);
            ipaVar3.i3 = V;
            int paddingRight = R.n.getPaddingRight();
            ipa ipaVar4 = R.n;
            int U = U(w0());
            ipaVar4.j3 = U;
            ipaVar2.setPadding(paddingLeft, V, paddingRight, U);
            R.r.x1(i);
            R.n.c0();
            int i3 = 0;
            while (true) {
                jpa[] jpaVarArr = this.n0;
                if (i3 >= jpaVarArr.length) {
                    break;
                }
                jpa jpaVar = jpaVarArr[i3];
                if (jpaVar != null && ((i2 = jpaVar.F) == 0 || m0(i2))) {
                    ul.X3(jpaVarArr[i3].h);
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
            ofFloat.addUpdateListener(new koa(this, R, (byte) 1));
            ofFloat.addListener(new px0(this, m0(R.F) ? 1 : 0, i, (byte) 3));
            ofFloat.setInterpolator(n63.f);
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
        ata ataVar = this.I;
        if (ataVar != null) {
            ataVar.Z(i, z);
        }
    }

    public final boolean o0() {
        TLRPC.User X1;
        long j = this.m1;
        if (j > 0 && (X1 = qh7.s1(this.y1.getCurrentAccount()).X1(Long.valueOf(j))) != null && X1.bot) {
            return true;
        }
        return false;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i = 0;
        while (true) {
            jpa[] jpaVarArr = this.n0;
            if (i < jpaVarArr.length) {
                tna tnaVar = jpaVarArr[i].h;
                if (tnaVar != null) {
                    tnaVar.getViewTreeObserver().addOnPreDrawListener(new roa(this, i, (byte) 0));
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
        oqa oqaVar;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        dpa dpaVar = this.G1;
        if (dpaVar.d() != null) {
            i3 = dpaVar.d().getHeight();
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
                if (childAt instanceof jpa) {
                    oqaVar = this;
                    i4 = i;
                    oqaVar.measureChildWithMargins(childAt, i4, 0, View.MeasureSpec.makeMeasureSpec(i3, 1073741824), 0);
                    tna tnaVar = ((jpa) childAt).h;
                    tnaVar.setPadding(0, tnaVar.g3, 0, tnaVar.h3);
                } else {
                    oqaVar = this;
                    i4 = i;
                    i5 = i2;
                    oqaVar.measureChildWithMargins(childAt, i4, 0, i5, 0);
                    i6++;
                    this = oqaVar;
                    i = i4;
                    i2 = i5;
                }
            } else {
                oqaVar = this;
                i4 = i;
            }
            i5 = i2;
            i6++;
            this = oqaVar;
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
                    uk5 uk5Var = this.H1;
                    if (uk5Var != null) {
                        uk5Var.f(true);
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 0 && !this.A1 && !this.B1) {
                    if (motionEvent.getY() >= ul.M(90.0f) + this.i2) {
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
                    jpa[] jpaVarArr = this.n0;
                    if (z4 && (!this.k1 ? x < 0 : x > 0)) {
                        if (x < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!f1(motionEvent, z)) {
                            this.B1 = true;
                            this.A1 = false;
                            jpaVarArr[0].setTranslationX(0.0f);
                            jpa jpaVar = jpaVarArr[1];
                            if (this.k1) {
                                i2 = jpaVarArr[0].getMeasuredWidth();
                            } else {
                                i2 = -jpaVarArr[0].getMeasuredWidth();
                            }
                            jpaVar.setTranslationX(i2);
                            k1(0.0f, jpaVarArr[1].F);
                            X0(getTabProgress());
                        }
                    }
                    if (this.B1 && !this.A1) {
                        if (Math.abs(x) >= ul.b1(true, 0.3f) && Math.abs(x) > abs) {
                            if (x < 0) {
                                z3 = true;
                            }
                            f1(motionEvent, z3);
                        }
                    } else if (this.A1) {
                        jpaVarArr[0].setTranslationX(x);
                        if (this.k1) {
                            jpaVarArr[1].setTranslationX(jpaVarArr[0].getMeasuredWidth() + x);
                        } else {
                            jpaVarArr[1].setTranslationX(x - jpaVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / jpaVarArr[0].getMeasuredWidth();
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
                        k1(abs2, jpaVarArr[1].F);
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
        o1((ul.M(6.666f) + i) - B2, this.S0);
        int i3 = i + i2;
        o1(i3, this.L0);
        o1(i3, this.E0);
        o1(ul.M(52.0f) + i + i2, this.N0);
        o1(ul.M(4.0f) + i + i2, this.M0);
        o1(ul.M(48.0f) + i + i2, this.c0);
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
            return se2.V(eVar.getMessagesController().M0(Long.valueOf(this.g1.id)));
        }
        return false;
    }

    public void p1(boolean z) {
        float f;
        if (this.F1 != z) {
            this.F1 = z;
            U0();
            ata ataVar = this.I;
            if (ataVar != null) {
                if (z) {
                    R1();
                    ataVar.g0();
                } else {
                    ataVar.L();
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
            this.T1.addListener(new m8a((byte) 2, this, z));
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
            TLRPC.User X1 = qh7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j));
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
            jpa[] jpaVarArr = this.n0;
            if (i >= jpaVarArr.length) {
                return false;
            }
            jpa jpaVar = jpaVarArr[i];
            if (jpaVar != null) {
                tna tnaVar = jpaVar.h;
                if (tnaVar == null || !tnaVar.e0()) {
                    ipa ipaVar = jpaVarArr[i].n;
                    if (ipaVar != null && ipaVar.e0()) {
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
        return !(this instanceof aj5);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oqa.r1(int, boolean):void");
    }

    public final boolean s0() {
        mna mnaVar = this.b0;
        if (mnaVar == null || !mnaVar.h()) {
            pna pnaVar = this.c0;
            if (pnaVar != null && pnaVar.f) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void s1(int i) {
        int x1 = x1(getClosestTab());
        pna pnaVar = this.c0;
        if (x1 != i) {
            if (pnaVar != null) {
                pnaVar.b.e(i, pnaVar.d.i(i));
                return;
            }
            return;
        }
        pnaVar.setReorderingAlbums(true);
        nqa y1 = y1(i);
        mqa mqaVar = y1.c;
        jpa R = R(y1.a);
        if (R == null) {
            return;
        }
        tna tnaVar = R.h;
        for (int i2 = 0; i2 < tnaVar.getChildCount(); i2++) {
            View childAt = tnaVar.getChildAt(i2);
            if (childAt instanceof sqa) {
                ((sqa) childAt).l(true, true);
            }
        }
        if (mqaVar != null) {
            if (!mqaVar.y) {
                mqaVar.y = true;
            }
            this.N1 = mqaVar.P();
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
                    dqa[] dqaVarArr = this.w1;
                    if (i2 >= dqaVarArr.length) {
                        break;
                    }
                    if (dqaVarArr[i2].b[1].size() == 0) {
                        dqa dqaVar = dqaVarArr[i2];
                        dqaVar.j[1] = this.g1.migrated_from_max_id;
                        dqaVar.i[1] = false;
                    }
                    i2++;
                }
            }
        }
        TLRPC.ChatFull chatFull3 = this.g1;
        if (chatFull3 != null && z != chatFull3.stories_pinned_available) {
            loa loaVar = this.L0;
            if (loaVar != null) {
                if (n0()) {
                    i = 9;
                } else {
                    i = 8;
                }
                loaVar.setInitialTabId(i);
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

    public void setForwardRestrictedHint(uk5 uk5Var) {
        this.H1 = uk5Var;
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
            jpa[] jpaVarArr = this.n0;
            if (i6 >= jpaVarArr.length) {
                break;
            }
            jpaVarArr[i6].setTranslationY(this.Q1);
            i6++;
        }
        am3 am3Var = this.S0;
        if (am3Var != null) {
            if (am3Var != null) {
                am3Var.setTranslationY(this.Q1);
            }
        } else {
            hoa hoaVar = this.U0;
            if (hoaVar != null) {
                hoaVar.setTranslationY(ul.M(48.0f) + i2);
            }
        }
        this.R0 = i2;
        km1 km1Var = this.N0;
        if (km1Var.getTag() == null) {
            i5 = -ul.M(48.0f);
        }
        km1Var.setTranslationY(i5 + this.R0);
    }

    public void setPagesBackground(npa npaVar) {
        jpa[] jpaVarArr;
        this.e2 = npaVar;
        for (jpa jpaVar : this.n0) {
            if (jpaVar != null) {
                M1(jpaVar);
                jpaVar.invalidate();
            }
        }
    }

    public void setPagesGlassEngine(t25 t25Var) {
        jpa[] jpaVarArr;
        this.m2 = t25Var;
        mna mnaVar = this.b0;
        if (mnaVar != null) {
            mnaVar.setGlassEngine(t25Var);
        }
        for (jpa jpaVar : this.n0) {
            if (jpaVar != null) {
                jpaVar.h.setCaptureSectionsDecoratorAllowed(true);
                t25Var.b(jpaVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.d2 != i) {
            this.d2 = i;
            jpa[] jpaVarArr = this.n0;
            if (jpaVarArr != null) {
                for (jpa jpaVar : jpaVarArr) {
                    if (jpaVar != null) {
                        tna tnaVar = jpaVar.h;
                        int paddingLeft = tnaVar.getPaddingLeft();
                        tna tnaVar2 = jpaVar.h;
                        int i2 = tnaVar2.g3;
                        int paddingRight = tnaVar2.getPaddingRight();
                        tna tnaVar3 = jpaVar.h;
                        int U = U(w0());
                        tnaVar3.j3 = U;
                        tnaVar.setPadding(paddingLeft, i2, paddingRight, U);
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
                jpa[] jpaVarArr = this.n0;
                if (i < jpaVarArr.length) {
                    I1(jpaVarArr[i], true);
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
            jpa[] jpaVarArr = this.n0;
            if (i3 >= jpaVarArr.length) {
                break;
            }
            foa foaVar = jpaVarArr[i3].w;
            int measuredHeight = getMeasuredHeight();
            jpa jpaVar = jpaVarArr[i3];
            foa foaVar2 = jpaVar.w;
            int i4 = jpaVar.F;
            if (i4 != 8 && !x0(i4)) {
                z = false;
            } else {
                z = true;
            }
            int M2 = ul.M(48.0f) + this.i2;
            if (z) {
                i2 = ul.M(42.0f);
            } else {
                i2 = 0;
            }
            int M3 = ul.M(12.0f) + M2 + i2;
            if (foaVar2.a.getMeasuredHeight() > 0) {
                M = foaVar2.a.getMeasuredHeight();
            } else {
                if (z) {
                    f = 160.0f;
                } else {
                    f = 96.0f;
                }
                M = ul.M(f);
            }
            float f2 = (-(measuredHeight - Math.max(i, ul.M(30.0f) + (((M3 << 1) + M) - (foaVar2.getPaddingTop() - foaVar2.getPaddingBottom()))))) / 2.0f;
            foaVar.setTranslationY(f2);
            jpaVarArr[i3].s.setTranslationY(-f2);
            i3++;
        }
        lna lnaVar = this.a0;
        if (lnaVar != null) {
            lnaVar.setVisibleHeight(i);
        }
        mna mnaVar = this.b0;
        if (mnaVar != null) {
            mnaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        jpa jpaVar;
        jpa[] jpaVarArr = this.n0;
        if (jpaVarArr != null && (jpaVar = jpaVarArr[0]) != null) {
            boolean m0 = m0(jpaVar.F);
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
        jpa[] jpaVarArr;
        jpa jpaVar;
        if (!this.r1) {
            int i = 0;
            while (true) {
                jpaVarArr = this.n0;
                if (i < jpaVarArr.length) {
                    int i2 = jpaVarArr[i].F;
                    if (i2 == 0 || m0(i2)) {
                        break;
                    }
                    i++;
                } else {
                    jpaVar = null;
                    break;
                }
            }
            jpaVar = jpaVarArr[i];
            if (jpaVar != null) {
                int i3 = jpaVar.F;
                this.s1 = i3;
                boolean m0 = m0(i3);
                int[] iArr = this.p1;
                int T = T(m0 ? 1 : 0, iArr[m0 ? 1 : 0], z);
                this.t1 = T;
                if (T != iArr[m0 ? 1 : 0]) {
                    if (!this.n1 || !m0(this.s1)) {
                        jpaVar.n.setVisibility(0);
                        boolean m02 = m0(this.s1);
                        ipa ipaVar = jpaVar.n;
                        if (m02) {
                            ipaVar.setAdapter(B1(this.s1));
                        } else {
                            ipaVar.setAdapter(this.L);
                        }
                        ipa ipaVar2 = jpaVar.n;
                        ipaVar2.setPadding(ipaVar2.getPaddingLeft(), V(this.s1), jpaVar.n.getPaddingRight(), U(w0()));
                        jpaVar.r.x1(T);
                        jpaVar.n.c0();
                        jpaVar.r.O = new joa(this, jpaVar, (byte) 0);
                        ul.X3(jpaVar.h);
                        this.r1 = true;
                        if (this.s1 == 0) {
                            this.w1[0].g(true);
                        }
                        this.q1 = 0.0f;
                        if (this.s >= 0) {
                            for (jpa jpaVar2 : jpaVarArr) {
                                if (jpaVar2.F == this.s1) {
                                    jpaVar2.r.g1(this.s, this.w - jpaVar2.n.getPaddingTop());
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
        jpa jpaVar;
        jpa[] jpaVarArr = this.n0;
        if (jpaVarArr != null && (jpaVar = jpaVarArr[0]) != null && (!this.n1 || !m0(jpaVar.F))) {
            boolean m0 = m0(jpaVarArr[0].F);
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
            jpa[] jpaVarArr = this.n0;
            if (i < jpaVarArr.length) {
                int childCount = jpaVarArr[i].h.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = jpaVarArr[i].h.getChildAt(i2);
                    if (childAt instanceof xy2) {
                        ImageReceiver photoImage = ((xy2) childAt).getPhotoImage();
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
        jpa[] jpaVarArr;
        try {
            this.J1.a(e0(svb.d6));
            je0 je0Var = this.G0;
            if (je0Var != null) {
                je0Var.a(e0(svb.y8));
            }
            NumberTextView numberTextView = this.D0;
            if (numberTextView != null) {
                numberTextView.setTextColor(e0(svb.y8));
            }
            G1();
            invalidate();
            for (jpa jpaVar : this.n0) {
                if (jpaVar != null && jpaVar.M) {
                    jpaVar.invalidate();
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public boolean v0() {
        return false;
    }

    public final void v1(boolean z) {
        boolean z3;
        nqa y1 = y1(x1(getClosestTab()));
        mqa mqaVar = y1.c;
        if (mqaVar != null && mqaVar.s != null) {
            ArrayList P = mqaVar.P();
            ArrayList arrayList = this.N1;
            if (arrayList != null && !arrayList.equals(P)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z) {
                if (this.N1 == null || z3) {
                    mqaVar.s.C(P, true);
                }
            } else if (z3) {
                mqaVar.s.C(this.N1, false);
                mqaVar.f();
            }
        }
        this.N1 = null;
        pna pnaVar = this.c0;
        if (z) {
            pnaVar.setReorderingAlbums(false);
        } else {
            pnaVar.d(false, false);
        }
        jpa R = R(y1.a);
        if (R != null) {
            tna tnaVar = R.h;
            for (int i = 0; i < tnaVar.getChildCount(); i++) {
                View childAt = tnaVar.getChildAt(i);
                if (childAt instanceof sqa) {
                    ((sqa) childAt).l(false, true);
                }
            }
        }
        if (mqaVar != null && mqaVar.y) {
            mqaVar.y = false;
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
        jpa jpaVar;
        jpa jpaVar2;
        int measuredWidth2;
        jpa jpaVar3;
        jpa jpaVar4;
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
                jpa[] jpaVarArr = this.n0;
                float x = jpaVarArr[0].getX();
                this.i1 = new AnimatorSet();
                if (Math.abs(x) < jpaVarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                this.l1 = z;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new dba(this, (byte) 5));
                boolean z4 = this.l1;
                Property property = View.TRANSLATION_X;
                if (z4) {
                    measuredWidth = Math.abs(x);
                    boolean z5 = this.k1;
                    AnimatorSet animatorSet = this.i1;
                    if (z5) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(jpaVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(jpaVarArr[1], property, jpaVar4.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(jpaVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(jpaVarArr[1], property, -jpaVar3.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = jpaVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z6 = this.k1;
                    AnimatorSet animatorSet2 = this.i1;
                    if (z6) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(jpaVarArr[0], property, -jpaVar2.getMeasuredWidth()), ObjectAnimator.ofFloat(jpaVarArr[1], property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(jpaVarArr[0], property, jpaVar.getMeasuredWidth()), ObjectAnimator.ofFloat(jpaVarArr[1], property, 0.0f), ofFloat);
                    }
                }
                this.i1.setInterpolator(z2);
                int measuredWidth3 = getMeasuredWidth();
                float f3 = measuredWidth3 / 2;
                float J = (ul.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth3)) * f3) + f3;
                float abs = Math.abs(f);
                if (abs > 0.0f) {
                    measuredWidth2 = Math.round(Math.abs(J / abs) * 1000.0f) << 2;
                } else {
                    measuredWidth2 = (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f);
                }
                this.i1.setDuration(Math.max(150, Math.min(measuredWidth2, 600)));
                this.i1.addListener(new ooa(this, (byte) 1));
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
        jpa[] jpaVarArr;
        ce9 ce9Var;
        lna lnaVar;
        woa woaVar;
        mna mnaVar;
        View[] viewPages;
        for (jpa jpaVar : this.n0) {
            if (jpaVar != null && jpaVar.getVisibility() == 0) {
                if (jpaVar.P != null) {
                    RectF rectF2 = this.o2;
                    if (wqc.c(jpaVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        jpaVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (jpaVar.F == 14 && (mnaVar = this.b0) != null && mnaVar.getParent() == jpaVar) {
                    for (View view : mnaVar.h.getViewPages()) {
                        if ((view instanceof b19) && view.getVisibility() == 0) {
                            ya yaVar = ((b19) view).f;
                            yl0.a(yaVar, canvas, rectF, yaVar, viewGroup);
                        }
                    }
                } else {
                    if (jpaVar.F == 12 && (woaVar = this.W) != null && woaVar.getParent() == jpaVar) {
                        ce9Var = woaVar.a.A0;
                    } else if (jpaVar.F == 13 && (lnaVar = this.a0) != null && lnaVar.getParent() == jpaVar) {
                        ce9Var = lnaVar.getCurrentListView();
                    } else {
                        ce9Var = jpaVar.h;
                    }
                    if (ce9Var != null && ce9Var.getVisibility() == 0) {
                        yl0.a(ce9Var, canvas, rectF, ce9Var, viewGroup);
                    }
                }
            }
        }
    }

    public final int x1(int i) {
        nqa z1 = z1(i);
        if (z1 == null) {
            return -1;
        }
        return z1.b;
    }

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oqa.y():void");
    }

    public final boolean y0() {
        if (!q() || ((getClosestTab() != 8 && getClosestTab() != 13 && !x0(getClosestTab())) || !this.F1)) {
            mna mnaVar = this.b0;
            if (mnaVar == null || !mnaVar.h()) {
                pna pnaVar = this.c0;
                if ((pnaVar == null || !pnaVar.f) && !this.r1 && !this.j1) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final nqa y1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.r2;
        nqa nqaVar = (nqa) hashMap.get(valueOf);
        if (nqaVar == null) {
            nqa nqaVar2 = new nqa(this, getContext(), i);
            hashMap.put(Integer.valueOf(i), nqaVar2);
            this.s2.put(Integer.valueOf(nqaVar2.a), Integer.valueOf(i));
            return nqaVar2;
        }
        return nqaVar;
    }

    public final void z() {
        loa loaVar = this.L0;
        if (!loaVar.d(loaVar.getCurrentTabId())) {
            int firstTabId = loaVar.getFirstTabId();
            loaVar.setInitialTabId(firstTabId);
            this.n0[0].F = firstTabId;
            E1(false);
        }
    }

    public final void z0(int i, int i2, int i3, boolean z) {
        dqa[] dqaVarArr = this.w1;
        dqaVarArr[i].a.clear();
        dqaVarArr[i].b[0].clear();
        dqaVarArr[i].b[1].clear();
        dqa dqaVar = dqaVarArr[i];
        dqaVar.j[0] = i2;
        dqaVar.i[0] = false;
        dqaVar.l = false;
        dqaVar.m = i3;
        dqaVar.n = (dqaVar.e() - i3) - 1;
        dqa dqaVar2 = dqaVarArr[i];
        if (dqaVar2.n < 0) {
            dqaVar2.n = 0;
        }
        dqaVar2.k = i2;
        dqaVar2.o = true;
        dqaVar2.g = false;
        dqaVar2.p++;
        jpa R = R(i);
        if (R != null && R.h.getAdapter() != null) {
            R.h.getAdapter().f();
        }
        if (z) {
            int i4 = 0;
            while (true) {
                jpa[] jpaVarArr = this.n0;
                if (i4 < jpaVarArr.length) {
                    jpa jpaVar = jpaVarArr[i4];
                    if (jpaVar.F == i) {
                        jpaVar.x.g1(Math.min(dqaVarArr[i].e() - 1, dqaVarArr[i].m), 0);
                    }
                    i4++;
                } else {
                    return;
                }
            }
        }
    }

    public final nqa z1(int i) {
        Integer num = (Integer) this.s2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (nqa) this.r2.get(num);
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
    public final void o(sh3 sh3Var) {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void v(sh3 sh3Var) {
    }

    @Override
    public final void w(sh3 sh3Var) {
    }
}
