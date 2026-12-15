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
public abstract class rsa extends FrameLayout implements xxb, ov7, gi3, yf9 {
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
    public final fra G1;
    public final a H;
    public final ArrayList H0;
    public vm5 H1;
    public final cva I;
    public final ArrayList I0;
    public final ayb I1;
    public final jva J;
    public final ArrayList J0;
    public final j55 J1;
    public final wqa K;
    public final ArrayList K0;
    public final q9d K1;
    public final lsa L;
    public final mqa L0;
    public boolean L1;
    public final fsa M;
    public final jqa M0;
    public final qo M1;
    public final esa N;
    public final lm1 N0;
    public ArrayList N1;
    public final esa O;
    public AnimatorSet O0;
    public jy8 O1;
    public final esa P;
    public final poa P0;
    public final fva P1;
    public final asa Q;
    public final ArrayList Q0;
    public int Q1;
    public final gra R;
    public float R0;
    public boolean R1;
    public final era S;
    public final rm3 S0;
    public int S1;
    public final cra T;
    public final FrameLayout T0;
    public AnimatorSet T1;
    public final csa U;
    public final iqa U0;
    public final SparseArray U1;
    public final dsa V;
    public final int V0;
    public long V1;
    public final xqa W;
    public final Paint W0;
    public boolean W1;
    public boolean X0;
    public int X1;
    public boolean Y0;
    public final tqa Y1;
    public yd9 Z0;
    public vfb Z1;
    public boolean a;
    public final lpa a0;
    public final int[] a1;
    public float a2;
    public boolean b;
    public final mpa b0;
    public int b1;
    public boolean b2;
    public boolean c;
    public final qpa c0;
    public final SparseArray[] c1;
    public SpannableStringBuilder c2;
    public boolean d;
    public final dra d0;
    public int d1;
    public int d2;
    public int e;
    public final z06 e0;
    public boolean e1;
    public qra e2;
    public int f;
    public final zqa f0;
    public long f1;
    public tm0 f2;
    public final osa g0;
    public TLRPC.ChatFull g1;
    public rz8 g2;
    public float h;
    public final kpa h0;
    public TLRPC.UserFull h1;
    public boolean h2;
    public final osa i0;
    public AnimatorSet i1;
    public int i2;
    public final mra j0;
    public boolean j1;
    public int j2;
    public final mra k0;
    public boolean k1;
    public int k2;
    public final mra l0;
    public boolean l1;
    public int l2;
    public final jra m0;
    public final long m1;
    public m45 m2;
    public float n;
    public final lra[] n0;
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
    public final wpa u1;
    public int u2;
    public final hb9 v0;
    public float v1;
    public boolean v2;
    public int w;
    public final t7 w0;
    public final gsa[] w1;
    public int w2;
    public int x;
    public final t7 x0;
    public final jsa x1;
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

    public rsa(android.content.Context r40, long r41, defpackage.jsa r43, int r44, java.util.ArrayList r45, org.telegram.tgnet.TLRPC.ChatFull r46, org.telegram.tgnet.TLRPC.UserFull r47, int r48, int r49, org.telegram.ui.ActionBar.e r50, defpackage.fra r51, int r52, defpackage.ayb r53, defpackage.tm0 r54) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rsa.<init>(android.content.Context, long, jsa, int, java.util.ArrayList, org.telegram.tgnet.TLRPC$ChatFull, org.telegram.tgnet.TLRPC$UserFull, int, int, org.telegram.ui.ActionBar.e, fra, int, ayb, tm0):void");
    }

    public static wi H(int i, long j, ayb aybVar, Context context) {
        wi wiVar = new wi(context, aybVar);
        ImageView imageView = (ImageView) wiVar.d;
        TextView textView = (TextView) wiVar.c;
        if (i == 0) {
            if (si3.B(j)) {
                textView.setText(ii6.M0(2131747842, null));
                return wiVar;
            }
            textView.setText(ii6.M0(2131747844, null));
            return wiVar;
        } else if (i == 1) {
            if (si3.B(j)) {
                textView.setText(ii6.M0(2131747803, null));
                return wiVar;
            }
            textView.setText(ii6.M0(2131747804, null));
            return wiVar;
        } else if (i == 2) {
            if (si3.B(j)) {
                textView.setText(ii6.M0(2131747798, null));
                return wiVar;
            }
            textView.setText(ii6.M0(2131747799, null));
            return wiVar;
        } else if (i == 3) {
            if (si3.B(j)) {
                textView.setText(ii6.M0(2131747800, null));
                return wiVar;
            }
            textView.setText(ii6.M0(2131747801, null));
            return wiVar;
        } else if (i == 4) {
            if (si3.B(j)) {
                textView.setText(ii6.M0(2131747805, null));
                return wiVar;
            }
            textView.setText(ii6.M0(2131747806, null));
            return wiVar;
        } else if (i == 5) {
            if (si3.B(j)) {
                textView.setText(ii6.M0(2131747802, null));
                return wiVar;
            }
            textView.setText(ii6.M0(2131747854, null));
            return wiVar;
        } else if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(ii6.M0(2131747852, null));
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
        if (view instanceof usa) {
            return ((usa) view).getMessageId();
        }
        if (view instanceof joa) {
            return ((joa) view).getMessage().f1();
        }
        if (view instanceof foa) {
            return ((foa) view).getMessage().f1();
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

    public static cgb b(rsa rsaVar) {
        return rsaVar.getStoriesController();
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

    private osa getReorderingAlbumAdapter() {
        return y1(x1(getClosestTab())).c;
    }

    public cgb getStoriesController() {
        return mj7.s1(this.y1.getCurrentAccount()).O1();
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

    public static void q1(lra lraVar, gsa[] gsaVarArr, boolean z) {
        uy9 uy9Var;
        if (z) {
            if (hoa.r1 > 0 && lraVar.G == null && !lraVar.I && lraVar.h.getFastScroll() != null && lraVar.h.getFastScroll().b0 && lraVar.h.getFastScroll().getVisibility() == 0 && gsaVarArr[0].e() >= 50) {
                int i = hoa.r1;
                int i2 = i - 1;
                if (i != i2) {
                    hoa.r1 = i2;
                    org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", hoa.r1).apply();
                }
                lraVar.I = true;
                Context context = lraVar.getContext();
                k09 k09Var = new k09(context, (byte) 7);
                TextView textView = new TextView(context);
                jo4.u(14.0f, 2131745042, 1, textView, null);
                textView.setMaxLines(3);
                int i3 = eyb.ag;
                gzb.X(textView, i3, null);
                int M = bm.M(6.0f);
                int i4 = eyb.bg;
                ShapeDrawable Y = eyb.Y(M, eyb.v0(null, i4, false));
                czb M2 = gzb.M(i4);
                k09Var.setBackground(Y);
                gzb.j(k09Var, Y, M2, null, null);
                k09Var.addView(textView, j3f.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
                ?? view = new View(context);
                view.a = new Random();
                Paint paint = new Paint(1);
                view.b = paint;
                Paint paint2 = new Paint(1);
                view.c = paint2;
                view.f = 1.0f;
                view.h = 0.0f;
                paint.setColor(hp2.o(eyb.v0(null, i3, false), 76));
                paint2.setColor(eyb.v0(null, i3, false));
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
                k09Var.addView((View) view, j3f.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                lraVar.G = k09Var;
                lraVar.addView(k09Var, j3f.c(-2.0f, -2));
                lraVar.G.setAlpha(0.0f);
                lraVar.G.setScaleX(0.8f);
                lraVar.G.setScaleY(0.8f);
                lraVar.G.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                lraVar.invalidate();
                uy9 uy9Var2 = new uy9(lraVar, k09Var, (byte) 27);
                lraVar.H = uy9Var2;
                bm.g3(uy9Var2, 4000L);
            }
        } else if (lraVar.G != null && (uy9Var = lraVar.H) != null) {
            bm.r(uy9Var);
            lraVar.H.run();
            lraVar.H = null;
            lraVar.G = null;
        }
    }

    public void setHeaderEnabled(boolean z) {
        cva cvaVar = this.I;
        if (cvaVar != null) {
            cvaVar.setEnabled(z);
        } else {
            this.H.setEnabled(z);
        }
    }

    private void setPageOverscan(kra kraVar) {
        if (this.h2 && kraVar != null) {
            kraVar.k3 = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) kraVar.getLayoutParams();
            if (marginLayoutParams != null) {
                int i = marginLayoutParams.topMargin;
                int i2 = -this.j2;
                if (i != i2 || marginLayoutParams.bottomMargin != (-this.k2)) {
                    marginLayoutParams.topMargin = i2;
                    marginLayoutParams.bottomMargin = -this.k2;
                    kraVar.setLayoutParams(marginLayoutParams);
                }
            }
        }
    }

    public void setReorderSaveShown(boolean z) {
        float f;
        float f2;
        fva fvaVar = this.P1;
        if (fvaVar != null) {
            fvaVar.c(z, true);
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
        scaleX.scaleY(f3).withEndAction(new apa(this, z, (byte) 1)).start();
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

    public final void A(defpackage.lra r35, defpackage.eg9 r36, defpackage.ob6 r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rsa.A(lra, eg9, ob6):void");
    }

    public final void A0(String str) {
        getStoriesController().q(this.m1, str, new ipa(this, (byte) 0));
    }

    public final osa A1(int i) {
        qsa z1;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rsa.B(android.view.MotionEvent):boolean");
    }

    public final void B0(TL_stories.StoryItem storyItem, wfb wfbVar) {
        getStoriesController().b(wfbVar.a, this.m1, storyItem);
        bm.g3(new uy9(this, wfbVar, (byte) 29), 100L);
    }

    public final osa B1(int i) {
        qsa z1;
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
                ((jva) t7Var).Y(z5, z);
            }
            jva jvaVar = this.J;
            if (jvaVar != null) {
                if (z4 && s() && !n0() && h0(closestTab)) {
                    z6 = true;
                }
                jvaVar.Y(z6, z3);
            }
        }
    }

    public final void C0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.m1, str, new uo9(this, storyItem, (byte) 9));
    }

    public final int C1(jg9 jg9Var) {
        if (jg9Var == this.f0) {
            return 8;
        }
        if (jg9Var == this.h0) {
            return 9;
        }
        for (qsa qsaVar : this.r2.values()) {
            if (qsaVar.c == jg9Var) {
                return qsaVar.a;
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
        lra[] lraVarArr = this.n0;
        lra lraVar = lraVarArr[0];
        if (lraVar != null && lraVarArr[1] != null) {
            float f2 = 0.0f;
            qpa qpaVar = this.c0;
            if (qpaVar != null) {
                if (m0(lraVar.F) && lraVarArr[0].F != 9) {
                    c = 1;
                } else {
                    c = 0;
                }
                if (lraVarArr[1].getVisibility() == 0) {
                    if (m0(lraVarArr[1].F) && lraVarArr[1].F != 9) {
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
                        measuredWidth = lraVarArr[0].getMeasuredWidth();
                        abs = 0.0f;
                    }
                    qpaVar.setTranslationX(measuredWidth);
                } else {
                    qpaVar.setTranslationX(lraVarArr[c ^ 1].getTranslationX());
                    abs = 1.0f - (Math.abs(qpaVar.getTranslationX()) / qpaVar.getMeasuredWidth());
                }
                float f3 = 0.0f;
                for (int i = 0; i < lraVarArr.length; i++) {
                    if (lraVarArr[i].getVisibility() == 0) {
                        upa upaVar = lraVarArr[i].h;
                        if (upaVar.getChildCount() == 0) {
                            childAt = null;
                        } else {
                            childAt = upaVar.getChildAt(0);
                        }
                        if (childAt == null) {
                            T = -1;
                        } else {
                            T = RecyclerView.T(childAt);
                        }
                        if (T == 0) {
                            f = childAt.getY() - upaVar.getPaddingTop();
                        } else if (upaVar.getChildCount() == 0) {
                            f = 0.0f;
                        } else {
                            f = -bm.M(48.0f);
                        }
                        f3 += Utilities.l(1.0f - (lraVarArr[i].getTranslationX() / lraVarArr[i].getMeasuredWidth())) * f;
                    }
                }
                float l = Utilities.l(1.0f - ((-f3) / bm.O(48.0f)));
                float U1 = bm.U1(0.9f, 1.0f, l);
                qpaVar.setAlpha(l);
                qpaVar.setScaleX(U1);
                qpaVar.setScaleY(U1);
                qpaVar.setTranslationY(this.Q1 + f3);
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

    public final void D0(HashSet hashSet, TL_stories.StoryItem storyItem, t06 t06Var, wfb wfbVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(wfbVar.a));
        long j = this.m1;
        if (contains) {
            getStoriesController().b(wfbVar.a, j, storyItem);
            a0 = ii6.a0(null, null, 2131744291, wfbVar.b);
        } else {
            cgb storiesController = getStoriesController();
            int i = wfbVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = ii6.a0(null, null, 2131744051, wfbVar.b);
        }
        m41.b0(this.y1).Q(2131623990, 36, bm.V2(a0)).j();
        t06Var.v();
    }

    public final int D1(jg9 jg9Var) {
        if (jg9Var == this.g0) {
            return 8;
        }
        if (jg9Var == this.i0) {
            return 9;
        }
        for (qsa qsaVar : this.r2.values()) {
            if (qsaVar.d == jg9Var) {
                return qsaVar.a;
            }
        }
        return -1;
    }

    public final boolean E() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rsa.E():boolean");
    }

    public final void E0(int i, TL_stories.StoryItem storyItem) {
        getStoriesController().b(i, this.m1, storyItem);
    }

    public final void E1(boolean z) {
        lra[] lraVarArr;
        lra[] lraVarArr2;
        t7 t7Var;
        xg9 xg9Var;
        boolean z3;
        boolean z4;
        boolean z5;
        xg9 xg9Var2;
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
        xg9 xg9Var3;
        int i8;
        int i9;
        boolean z9;
        int i10;
        boolean z10;
        int i11;
        boolean z11;
        boolean z12;
        int i12;
        xg9 xg9Var4;
        mpa mpaVar = this.b0;
        if (mpaVar != null) {
            mpaVar.j();
        }
        int i13 = 0;
        while (true) {
            lraVarArr = this.n0;
            if (i13 >= lraVarArr.length) {
                break;
            }
            lraVarArr[i13].h.H0();
            i13++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) lraVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = bm.M(M0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        jg9 adapter = lraVarArr[z ? 1 : 0].h.getAdapter();
        jg9 jg9Var = this.f0;
        z06 z06Var = this.e0;
        if (adapter == jg9Var) {
            z06Var.h(null);
        }
        boolean z13 = this.Y0;
        cva cvaVar = this.I;
        fra fraVar = this.G1;
        a aVar = this.H;
        String str = "";
        asa asaVar = this.Q;
        t7 t7Var2 = this.q0;
        int i14 = 100;
        if (z13 && this.X0) {
            lra lraVar = lraVarArr[z ? 1 : 0];
            if (lraVar.f == null) {
                lraVar.f = new xg9();
            }
            lra lraVar2 = lraVarArr[z ? 1 : 0];
            xg9 xg9Var5 = lraVar2.f;
            dsa dsaVar = this.V;
            jra jraVar = this.m0;
            mra mraVar = this.k0;
            mra mraVar2 = this.l0;
            mra mraVar3 = this.j0;
            if (z) {
                int i15 = lraVar2.F;
                if (i15 != 0) {
                    xg9Var4 = xg9Var5;
                    if (i15 != 2 && i15 != 5 && i15 != 6 && (i15 != 7 || fraVar.Y())) {
                        if (t7Var2 != null) {
                            str = t7Var2.getSearchField().getText().toString();
                        }
                        String str2 = str;
                        int i16 = lraVarArr[z ? 1 : 0].F;
                        if (i16 == 1) {
                            if (mraVar3 != null) {
                                mraVar3.G(str2, false);
                                if (adapter != mraVar3) {
                                    h1(adapter);
                                    lraVarArr[z ? 1 : 0].h.setAdapter(mraVar3);
                                }
                            }
                        } else if (i16 == 3) {
                            if (mraVar2 != null) {
                                mraVar2.G(str2, false);
                                if (adapter != mraVar2) {
                                    h1(adapter);
                                    lraVarArr[z ? 1 : 0].h.setAdapter(mraVar2);
                                }
                            }
                        } else if (i16 == 4) {
                            if (mraVar != null) {
                                mraVar.G(str2, false);
                                if (adapter != mraVar) {
                                    h1(adapter);
                                    lraVarArr[z ? 1 : 0].h.setAdapter(mraVar);
                                }
                            }
                        } else if (i16 == 7) {
                            if (jraVar != null) {
                                jraVar.F(str2, false);
                                if (adapter != jraVar) {
                                    h1(adapter);
                                    lraVarArr[z ? 1 : 0].h.setAdapter(jraVar);
                                }
                            }
                        } else if (i16 == 11) {
                            if (dsaVar != null) {
                                dsaVar.E(this.Z0, str2);
                                if (adapter != dsaVar) {
                                    h1(adapter);
                                    lraVarArr[z ? 1 : 0].h.setAdapter(dsaVar);
                                }
                            }
                        } else if (i16 == 15 && asaVar != null && adapter != asaVar) {
                            h1(adapter);
                            upa upaVar = lraVarArr[z ? 1 : 0].h;
                            asaVar.r = upaVar;
                            upaVar.setAdapter(asaVar);
                        }
                    }
                }
                this.Y0 = false;
                jqa jqaVar = this.M0;
                if (jqaVar != null) {
                    jqaVar.g(false);
                }
                this.X0 = false;
                E1(true);
                return;
            }
            xg9Var4 = xg9Var5;
            if (lraVar2.h != null) {
                int i17 = lraVar2.F;
                if (i17 == 1) {
                    if (adapter != mraVar3) {
                        h1(adapter);
                        lraVarArr[z ? 1 : 0].h.setAdapter(mraVar3);
                    }
                    mraVar3.f();
                } else if (i17 == 3) {
                    if (adapter != mraVar2) {
                        h1(adapter);
                        lraVarArr[z ? 1 : 0].h.setAdapter(mraVar2);
                    }
                    mraVar2.f();
                } else if (i17 == 4) {
                    if (adapter != mraVar) {
                        h1(adapter);
                        lraVarArr[z ? 1 : 0].h.setAdapter(mraVar);
                    }
                    mraVar.f();
                } else if (i17 == 7) {
                    if (adapter != jraVar) {
                        h1(adapter);
                        lraVarArr[z ? 1 : 0].h.setAdapter(jraVar);
                    }
                    jraVar.f();
                } else if (i17 == 11) {
                    if (adapter != dsaVar) {
                        h1(adapter);
                        lraVarArr[z ? 1 : 0].h.setAdapter(dsaVar);
                    }
                    dsaVar.f();
                }
            }
            lraVarArr2 = lraVarArr;
            t7Var = t7Var2;
            xg9Var3 = xg9Var4;
            i3 = 4;
            z5 = false;
            z8 = false;
            i5 = 8;
        } else {
            lra lraVar3 = lraVarArr[z ? 1 : 0];
            if (lraVar3.e == null) {
                lraVar3.e = new xg9();
            }
            lra lraVar4 = lraVarArr[z ? 1 : 0];
            xg9 xg9Var6 = lraVar4.e;
            lraVar4.h.setPinnedHeaderShadowDrawable(null);
            int i18 = lraVarArr[z ? 1 : 0].F;
            if (i18 == 8 || x0(i18)) {
                layoutParams.topMargin = bm.M(M0());
            }
            upa upaVar2 = lraVarArr[z ? 1 : 0].h;
            int paddingLeft = upaVar2.getPaddingLeft();
            lra lraVar5 = lraVarArr[z ? 1 : 0];
            lraVarArr2 = lraVarArr;
            upa upaVar3 = lraVar5.h;
            int V = V(lraVar5.F);
            upaVar3.i3 = V;
            int paddingRight = lraVarArr2[z ? 1 : 0].h.getPaddingRight();
            upa upaVar4 = lraVarArr2[z ? 1 : 0].h;
            int U = U(w0());
            upaVar4.j3 = U;
            upaVar2.setPadding(paddingLeft, V, paddingRight, U);
            int i19 = lraVarArr2[z ? 1 : 0].F;
            int[] iArr = this.p1;
            jg9 jg9Var2 = this.N;
            era eraVar = this.S;
            csa csaVar = this.U;
            View view = this.a0;
            xqa xqaVar = this.W;
            t7Var = t7Var2;
            gsa[] gsaVarArr = this.w1;
            if (i19 == 0) {
                jg9 jg9Var3 = this.K;
                if (adapter != jg9Var3) {
                    h1(adapter);
                    lraVarArr2[z ? 1 : 0].h.setAdapter(jg9Var3);
                }
                int i20 = -bm.M(1.0f);
                layoutParams.rightMargin = i20;
                layoutParams.leftMargin = i20;
                gsa gsaVar = gsaVarArr[0];
                if (gsaVar.h && !gsaVar.e.isEmpty()) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                i14 = iArr[0];
                lraVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.B0);
                xg9Var = gsaVarArr[0].x;
                z5 = z11;
                z3 = false;
            } else {
                if (i19 == 1) {
                    gsa gsaVar2 = gsaVarArr[1];
                    if (gsaVar2.h && !gsaVar2.e.isEmpty()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (adapter != jg9Var2) {
                        h1(adapter);
                        lraVarArr2[z ? 1 : 0].h.setAdapter(jg9Var2);
                    }
                } else if (i19 == 2) {
                    gsa gsaVar3 = gsaVarArr[2];
                    if (gsaVar3.h && !gsaVar3.e.isEmpty()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    jg9 jg9Var4 = this.O;
                    if (adapter != jg9Var4) {
                        h1(adapter);
                        lraVarArr2[z ? 1 : 0].h.setAdapter(jg9Var4);
                    }
                } else {
                    if (i19 == 3) {
                        jg9 jg9Var5 = this.M;
                        if (adapter != jg9Var5) {
                            h1(adapter);
                            lraVarArr2[z ? 1 : 0].h.setAdapter(jg9Var5);
                        }
                    } else if (i19 == 4) {
                        gsa gsaVar4 = gsaVarArr[4];
                        if (gsaVar4.h && !gsaVar4.e.isEmpty()) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        jg9 jg9Var6 = this.P;
                        if (adapter != jg9Var6) {
                            h1(adapter);
                            lraVarArr2[z ? 1 : 0].h.setAdapter(jg9Var6);
                        }
                    } else {
                        if (i19 == 5) {
                            jg9 jg9Var7 = this.R;
                            if (adapter != jg9Var7) {
                                h1(adapter);
                                lraVarArr2[z ? 1 : 0].h.setAdapter(jg9Var7);
                            }
                        } else if (i19 == 15) {
                            if (adapter != asaVar) {
                                h1(adapter);
                                upa upaVar5 = lraVarArr2[z ? 1 : 0].h;
                                asaVar.r = upaVar5;
                                upaVar5.setAdapter(asaVar);
                            }
                        } else if (i19 == 6) {
                            if (adapter != eraVar) {
                                h1(adapter);
                                lraVarArr2[z ? 1 : 0].h.setAdapter(eraVar);
                            }
                        } else if (i19 == 7) {
                            jg9 jg9Var8 = this.d0;
                            if (adapter != jg9Var8) {
                                h1(adapter);
                                lraVarArr2[z ? 1 : 0].h.setAdapter(jg9Var8);
                            }
                        } else if (m0(i19)) {
                            jg9 A1 = A1(lraVarArr2[z ? 1 : 0].F);
                            if (adapter != A1) {
                                h1(adapter);
                                lraVarArr2[z ? 1 : 0].h.setAdapter(A1);
                                lraVarArr2[z ? 1 : 0].h.getClass();
                            }
                            lra lraVar6 = lraVarArr2[z ? 1 : 0];
                            if (lraVar6.F != 9) {
                                z06Var.h(lraVar6.h);
                            }
                            i14 = iArr[1];
                        } else {
                            int i21 = lraVarArr2[z ? 1 : 0].F;
                            if (i21 == 10) {
                                jg9 jg9Var9 = this.T;
                                if (adapter != jg9Var9) {
                                    h1(adapter);
                                    lraVarArr2[z ? 1 : 0].h.setAdapter(jg9Var9);
                                }
                            } else if (i21 == 11) {
                                if (adapter != csaVar) {
                                    h1(adapter);
                                    lraVarArr2[z ? 1 : 0].h.setAdapter(csaVar);
                                    z06 z06Var2 = csaVar.w;
                                    upa upaVar6 = lraVarArr2[z ? 1 : 0].h;
                                    csaVar.s = upaVar6;
                                    z06Var2.h(upaVar6);
                                }
                                xg9Var = csaVar.r;
                                z3 = true;
                                z5 = false;
                            } else if (i21 == 12) {
                                if (adapter != null) {
                                    h1(adapter);
                                    lraVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (xqaVar.getParent() != lraVarArr2[z ? 1 : 0]) {
                                    bm.E2(xqaVar);
                                    lraVarArr2[z ? 1 : 0].addView(xqaVar, j3f.d(-1, -1.0f, 119, 0.0f, 56.0f, 0.0f, 0.0f));
                                    o1(bm.M(56.0f) + this.i2, xqaVar);
                                }
                            } else if (i21 == 13) {
                                if (adapter != null) {
                                    h1(adapter);
                                    lraVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != lraVarArr2[z ? 1 : 0]) {
                                    bm.E2(view);
                                    lraVarArr2[z ? 1 : 0].addView(view);
                                    o1(this.i2, view);
                                }
                            } else if (i21 == 14) {
                                if (adapter != null) {
                                    h1(adapter);
                                    lraVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (mpaVar != null && mpaVar.getParent() != lraVarArr2[z ? 1 : 0]) {
                                    bm.E2(mpaVar);
                                    lraVarArr2[z ? 1 : 0].addView(mpaVar);
                                    lraVarArr2[z ? 1 : 0].w.setVisibility(4);
                                }
                            }
                        }
                        xg9Var = xg9Var6;
                        z3 = false;
                        z5 = false;
                    }
                    xg9Var = xg9Var6;
                    z3 = true;
                    z5 = false;
                }
                z5 = z4;
                xg9Var = xg9Var6;
                z3 = true;
            }
            N1(lraVarArr2[z ? 1 : 0]);
            if (z3) {
                lraVarArr2[z ? 1 : 0].h.setSections(false);
                xg9Var2 = xg9Var;
            } else {
                upa upaVar7 = lraVarArr2[z ? 1 : 0].h;
                upaVar7.getClass();
                xg9Var2 = xg9Var;
                gzb.l(upaVar7, 20, eyb.c6, upaVar7.o2);
                upaVar7.U2 = false;
                upaVar7.I2 = null;
                upaVar7.J2 = null;
                upaVar7.M2 = 0.0f;
                upaVar7.N2 = null;
                upaVar7.O2 = null;
                upaVar7.K2 = null;
                qf9 qf9Var = upaVar7.H2;
                if (qf9Var != null) {
                    upaVar7.u0(qf9Var);
                    upaVar7.H2 = null;
                }
                jl0 jl0Var = upaVar7.S2;
                if (jl0Var != null) {
                    upaVar7.u0(jl0Var);
                    upaVar7.S2 = null;
                }
            }
            M1(lraVarArr2[z ? 1 : 0]);
            lra lraVar7 = lraVarArr2[z ? 1 : 0];
            int i22 = lraVar7.F;
            upa upaVar8 = lraVar7.h;
            if (i22 == 11) {
                upaVar8.setItemAnimator(lraVar7.d);
            } else {
                upaVar8.setItemAnimator(null);
                if (csaVar != null && lraVarArr2[z ? 1 : 0].h == csaVar.s) {
                    z06 z06Var3 = csaVar.w;
                    csaVar.s = null;
                    z06Var3.h(null);
                }
            }
            if (xqaVar != null && lraVarArr2[z ? 1 : 0].F != 12 && xqaVar.getParent() == lraVarArr2[z ? 1 : 0]) {
                xqaVar.a.onRemoveFromParent();
                lraVarArr2[z ? 1 : 0].removeView(xqaVar);
            }
            if (view != null && lraVarArr2[z ? 1 : 0].F != 13) {
                ViewParent parent = view.getParent();
                lra lraVar8 = lraVarArr2[z ? 1 : 0];
                if (parent == lraVar8) {
                    lraVar8.removeView(view);
                }
            }
            if (mpaVar != null && lraVarArr2[z ? 1 : 0].F != 14) {
                ViewParent parent2 = mpaVar.getParent();
                lra lraVar9 = lraVarArr2[z ? 1 : 0];
                if (parent2 == lraVar9) {
                    lraVar9.removeView(mpaVar);
                }
            }
            int i23 = lraVarArr2[z ? 1 : 0].F;
            if (i23 != 0 && i23 != 11 && !m0(i23) && (i8 = lraVarArr2[z ? 1 : 0].F) != 2 && i8 != 5 && i8 != 6 && ((i8 != 7 || fraVar.Y()) && (i9 = lraVarArr2[z ? 1 : 0].F) != 10 && i9 != 13 && i9 != 14)) {
                if (z) {
                    if (t7Var != null && t7Var.getVisibility() == 4) {
                        if (cvaVar != null) {
                            z10 = cvaVar.N;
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
            int i24 = lraVarArr2[z ? 1 : 0].F;
            if (i24 == 6) {
                if (!eraVar.e && !eraVar.h && eraVar.d.isEmpty()) {
                    eraVar.E(0L);
                }
            } else if (i24 != 7) {
                if (m0(i24)) {
                    osa A12 = A1(lraVarArr2[z ? 1 : 0].F);
                    if (A12 != null) {
                        vfb vfbVar = A12.s;
                        A12.Q();
                        gqa gqaVar = lraVarArr2[z ? 1 : 0].w;
                        if (vfbVar != null && (vfbVar.k() || (f0() && vfbVar.g() > 0))) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        gqaVar.e(z6, z);
                        if (vfbVar != null && vfbVar.g() > 0 && !u0()) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        z5 = z7;
                    }
                } else {
                    int i25 = lraVarArr2[z ? 1 : 0].F;
                    if (i25 != 10 && i25 != 11 && i25 != 12 && i25 != 13 && i25 != 14) {
                        if (i25 == 15) {
                            i25 = 8;
                        }
                        gsa gsaVar5 = gsaVarArr[i25];
                        if (!gsaVar5.g && !gsaVar5.i[0] && gsaVar5.a.isEmpty()) {
                            gsaVarArr[i25].g = true;
                            jg9Var2.f();
                            if (i25 == 0) {
                                byte b = gsaVarArr[0].q;
                                if (b == 1) {
                                    i2 = 6;
                                } else if (b == 2) {
                                    i2 = 7;
                                }
                                e eVar = this.y1;
                                eVar.getMediaDataController().Q0(this.m1, 50, 0, 0, i2, this.G, 1, eVar.getClassGuid(), gsaVarArr[i2].p, null, null);
                            }
                            i2 = i25;
                            e eVar2 = this.y1;
                            eVar2.getMediaDataController().Q0(this.m1, 50, 0, 0, i2, this.G, 1, eVar2.getClassGuid(), gsaVarArr[i2].p, null, null);
                        }
                    }
                }
            }
            int i26 = lraVarArr2[z ? 1 : 0].F;
            if (i26 != 8 && !x0(i26)) {
                lra lraVar10 = lraVarArr2[z ? 1 : 0];
                if (lraVar10.F == 9) {
                    if (v0()) {
                        lraVarArr2[z ? 1 : 0].w.b.setVisibility(8);
                        lraVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                    } else {
                        lraVarArr2[z ? 1 : 0].w.b.setVisibility(0);
                        lraVarArr2[z ? 1 : 0].w.setStickerType(11);
                        lraVarArr2[z ? 1 : 0].w.f.setVisibility(0);
                        lraVarArr2[z ? 1 : 0].w.f.h(g(), false);
                    }
                    lraVarArr2[z ? 1 : 0].w.d.setText(ii6.M0(2131747892, null));
                    gd6 gd6Var = lraVarArr2[z ? 1 : 0].w.e;
                    if (w0()) {
                        str = ii6.M0(2131747893, null);
                    }
                    gd6Var.setText(str);
                    i3 = 4;
                    lraVarArr2[z ? 1 : 0].w.f.setOnClickListener(new qoa(this, (byte) 4));
                    i5 = 8;
                } else {
                    i3 = 4;
                    lraVar10.w.b.setVisibility(0);
                    lraVarArr2[z ? 1 : 0].w.setStickerType(1);
                    lraVarArr2[z ? 1 : 0].w.d.setText(ii6.M0(2131747813, null));
                    lraVarArr2[z ? 1 : 0].w.e.setText(ii6.M0(2131745447, null));
                    i5 = 8;
                    lraVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                }
            } else {
                i3 = 4;
                lra lraVar11 = lraVarArr2[z ? 1 : 0];
                gqa gqaVar2 = lraVar11.w;
                boolean x0 = x0(lraVar11.F);
                int x1 = x1(lraVarArr2[z ? 1 : 0].F);
                mf0 mf0Var = gqaVar2.b;
                o61 o61Var = gqaVar2.f;
                if (!x0 && !v0() && !o0()) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                mf0Var.setVisibility(i4);
                if (x0) {
                    o61Var.setVisibility(0);
                    o61Var.h(ii6.M0(2131744365, null), false);
                    i5 = 8;
                } else if (v0()) {
                    i5 = 8;
                    o61Var.setVisibility(8);
                } else {
                    i5 = 8;
                    gqaVar2.setStickerType(11);
                    if (!u0()) {
                        i6 = 0;
                    } else {
                        i6 = 8;
                    }
                    o61Var.setVisibility(i6);
                    o61Var.h(g(), false);
                }
                lza lzaVar = gqaVar2.d;
                if (x0) {
                    lzaVar.setText(ii6.M0(2131744343, null));
                    gqaVar2.e.setText(ii6.M0(2131744344, null));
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
                    lzaVar.setText(ii6.M0(i7, null));
                    gd6 gd6Var2 = gqaVar2.e;
                    if (w0()) {
                        str = ii6.M0(2131747794, null);
                    }
                    gd6Var2.setText(str);
                }
                o61Var.setOnClickListener(new r29(this, x0, x1, (byte) 1));
            }
            z8 = false;
            lraVarArr2[z ? 1 : 0].h.setVisibility(0);
            xg9Var3 = xg9Var2;
        }
        int i27 = i14;
        lra lraVar12 = lraVarArr2[z ? 1 : 0];
        lraVar12.b = z5;
        I1(lraVar12, z8);
        lraVarArr2[z ? 1 : 0].x.x1(i27);
        lraVarArr2[z ? 1 : 0].h.d0();
        if (xg9Var3 != null) {
            lraVarArr2[z ? 1 : 0].h.setRecycledViewPool(xg9Var3);
            lraVarArr2[z ? 1 : 0].n.setRecycledViewPool(xg9Var3);
        }
        if (this.A0 == 2) {
            if (cvaVar != null) {
                z12 = cvaVar.N;
            } else {
                z12 = aVar.o0;
            }
            if (z12) {
                this.C0 = true;
                if (cvaVar != null) {
                    cvaVar.x(true);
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
        lpa lpaVar = this.a0;
        if (lpaVar != null) {
            lpaVar.h();
            lpaVar.j();
        }
        p1(false);
        O1(z);
        csa csaVar = this.U;
        if (csaVar != null) {
            csaVar.x.clear();
        }
        return true;
    }

    public final void F0(int i, TL_stories.StoryItem storyItem, String str) {
        jy8 jy8Var = new jy8(this, i, storyItem, (byte) 11);
        cgb storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.m1, arrayList);
        m41.b0(this.y1).K(2131623980, bm.V2(ii6.G(1, "StoryRemovedFromAlbumTitle", str)), ii6.M0(2131743443, null), jy8Var).j();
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
        cva cvaVar = this.I;
        if (cvaVar != null) {
            t7Var = cvaVar.A().a(i, i2);
        } else {
            int i3 = eyb.t8;
            int e0 = e0(i3);
            int i4 = eyb.s8;
            t7 t7Var2 = new t7(context, null, e0, e0(i4), false, null);
            t7Var2.setIcon(i2);
            t7Var2.setDuplicateParentStateEnabled(false);
            this.E0.addView(t7Var2, new LinearLayout.LayoutParams(bm.M(54.0f), -1));
            this.Q0.add(t7Var2);
            hb9 iconView = t7Var2.getIconView();
            ayb aybVar = this.I1;
            if (iconView != null) {
                gzb.s(t7Var2.getIconView(), i4, aybVar, PorterDuff.Mode.SRC_IN);
            }
            if (t7Var2.getBackground() != null) {
                Drawable background = t7Var2.getBackground();
                czb M = gzb.M(i3);
                t7Var2.setBackground(background);
                gzb.j(t7Var2, background, null, M, aybVar);
            }
            t7Var = t7Var2;
        }
        t7Var.setContentDescription(str);
        t7Var.setOnClickListener(new lb(this, i, (byte) 7));
        return t7Var;
    }

    public final void G0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.m1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        m41.b0(this.y1).G(2131623980, 5000, ii6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void G1() {
        if (this.I == null) {
            try {
                int e0 = e0(eyb.s8);
                int e02 = e0(eyb.t8);
                if (e0 != this.w2 || e02 != this.x2) {
                    this.w2 = e0;
                    this.x2 = e02;
                    t7[] t7VarArr = {this.x0, this.w0, this.y0, this.z0, this.o0};
                    for (int i = 0; i < 5; i++) {
                        t7 t7Var = t7VarArr[i];
                        if (t7Var != null) {
                            t7Var.setIconColor(e0);
                            if (t7Var.getBackground() != null) {
                                eyb.F1(t7Var.getBackground(), e02, true);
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
            post(new poa(this, (byte) 14));
            return;
        }
        wqa wqaVar = this.K;
        if (wqaVar != null) {
            wqaVar.f();
        }
        esa esaVar = this.N;
        if (esaVar != null) {
            esaVar.f();
        }
        esa esaVar2 = this.O;
        if (esaVar2 != null) {
            esaVar2.f();
        }
        fsa fsaVar = this.M;
        if (fsaVar != null) {
            fsaVar.X(false);
        }
        esa esaVar3 = this.P;
        if (esaVar3 != null) {
            esaVar3.f();
        }
        asa asaVar = this.Q;
        if (asaVar != null) {
            asaVar.f();
        }
        gra graVar = this.R;
        if (graVar != null) {
            graVar.f();
        }
        zqa zqaVar = this.f0;
        if (zqaVar != null) {
            zqaVar.f();
        }
        for (qsa qsaVar : this.r2.values()) {
            qsaVar.c.f();
        }
    }

    public boolean I() {
        return this instanceof bl5;
    }

    public final void I0(int i, long j) {
        rfb A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        TL_stories.TL_deleteAlbum tL_deleteAlbum = new TL_stories.TL_deleteAlbum();
        tL_deleteAlbum.peer = mj7.s1(i2).j1(A.b);
        tL_deleteAlbum.album_id = ((wfb) A.h.remove(c)).a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_deleteAlbum, null);
        A.g(true);
    }

    public final void I1(lra lraVar, boolean z) {
        boolean z3;
        Integer num = 1;
        int i = 0;
        if (lraVar.b && this.d) {
            z3 = true;
        } else {
            z3 = false;
        }
        lf9 fastScroll = lraVar.h.getFastScroll();
        ObjectAnimator objectAnimator = lraVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            lraVar.c.cancel();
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
                lraVar.c = ofFloat;
                ofFloat.setDuration(150L).start();
                fastScroll.setTag(num);
            }
        } else if (fastScroll.getTag() != null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, property, fastScroll.getAlpha(), 0.0f);
            ofFloat2.addListener(new gj4(fastScroll));
            lraVar.c = ofFloat2;
            ofFloat2.setDuration(150L).start();
            fastScroll.animate().setListener(null).cancel();
            fastScroll.setTag(null);
        }
    }

    public final void J() {
        mpa mpaVar = this.b0;
        if (mpaVar != null && mpaVar.h()) {
            g39 currentPage = mpaVar.getCurrentPage();
            if (currentPage != null) {
                currentPage.b();
            }
            mpaVar.m(false, false);
        }
        qpa qpaVar = this.c0;
        if (qpaVar != null && qpaVar.f) {
            v1(false);
        }
    }

    public final void J0(int i, String str, long j) {
        rfb A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((wfb) A.h.get(c)).b = str;
        TL_stories.TL_updateAlbum tL_updateAlbum = new TL_stories.TL_updateAlbum();
        tL_updateAlbum.peer = mj7.s1(i2).j1(A.b);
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
                int i = eyb.t8;
                xv9 c0 = eyb.c0(e0(i), 5, -1);
                czb M = gzb.M(i);
                t7Var.setBackground(c0);
                gzb.j(t7Var, c0, null, M, this.I1);
            }
        }
    }

    public final boolean K(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        lra[] lraVarArr = this.n0;
        motionEvent.offsetLocation(x - lraVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - lraVarArr[0].getY()) - lraVarArr[0].h.getFastScroll().getY());
        return lraVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public final void K0(boolean z) {
        long j = this.G;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0 && !u0()) {
            for (int i2 = 0; i2 < 4; i2++) {
                int i3 = y2[i2];
                gsa[] gsaVarArr = this.w1;
                if (!gsaVarArr[i3].h || z) {
                    long j2 = this.m1;
                    if (!si3.B(j2)) {
                        gsaVarArr[i3].h = false;
                        TLRPC.TL_messages_getSearchResultsPositions tL_messages_getSearchResultsPositions = new TLRPC.TL_messages_getSearchResultsPositions();
                        if (i3 == 0) {
                            byte b = gsaVarArr[i3].q;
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
                        ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tL_messages_getSearchResultsPositions, new au6(this, gsaVarArr[i3].p, i3, (byte) 2)), eVar.getClassGuid());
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
        mpa mpaVar = this.b0;
        if (mpaVar != null) {
            int M = bm.M(48.0f) + this.i2;
            rm3 rm3Var = this.S0;
            if (rm3Var != null) {
                i = (int) rm3Var.c(bm.M(7.0f));
            } else {
                i = 0;
            }
            mpaVar.setPaddingTop(M + i);
        }
    }

    public final boolean L(int i) {
        gsa[] gsaVarArr = this.x1.n;
        if (gsaVarArr == null) {
            return false;
        }
        gsa[] gsaVarArr2 = this.w1;
        if (i == 0) {
            gsa gsaVar = gsaVarArr2[i];
            if (!gsaVar.h) {
                int[] iArr = gsaVar.f;
                int[] iArr2 = gsaVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = gsaVarArr2[i].f;
            int[] iArr4 = gsaVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        gsaVarArr2[i].a.addAll(gsaVarArr[i].a);
        gsaVarArr2[i].c.addAll(gsaVarArr[i].c);
        for (Map.Entry entry : gsaVarArr[i].d.entrySet()) {
            gsaVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i2 = 0; i2 < 2; i2++) {
            gsaVarArr2[i].b[i2] = gsaVarArr[i].b[i2].clone();
            gsa gsaVar2 = gsaVarArr2[i];
            int[] iArr5 = gsaVar2.j;
            gsa gsaVar3 = gsaVarArr[i];
            iArr5[i2] = gsaVar3.j[i2];
            gsaVar2.i[i2] = gsaVar3.i[i2];
        }
        gsaVarArr2[i].e.addAll(gsaVarArr[i].e);
        return !gsaVarArr[i].a.isEmpty();
    }

    public final void L0(int i) {
        int i2;
        int i3 = 2;
        gsa[] gsaVarArr = this.w1;
        if (i == 0) {
            byte b = gsaVarArr[0].q;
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
        gsaVarArr[i].g = true;
        e eVar = this.y1;
        eVar.getMediaDataController().Q0(this.m1, 50, 0, gsaVarArr[i].k, i2, this.G, 1, eVar.getClassGuid(), gsaVarArr[i].p, null, null);
    }

    public final void L1(boolean z) {
        mpa mpaVar;
        qpa qpaVar;
        boolean z3 = true;
        C(true, true);
        hb9 hb9Var = this.v0;
        if (hb9Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.Y0 && (((mpaVar = this.b0) == null || !mpaVar.h()) && ((qpaVar = this.c0) == null || !qpaVar.f))) {
            f = Utilities.i(this.r0 + this.s0, 1.0f, 0.0f);
        }
        hb9Var.setAlpha(f);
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

    public final boolean M(int i, pra praVar) {
        final ?? r14;
        pra praVar2;
        pra praVar3;
        boolean z;
        boolean z3;
        vfb vfbVar;
        TLRPC.Chat M0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        lpa lpaVar;
        ?? r13;
        int i2;
        v6b v6bVar;
        boolean w;
        String str;
        c8 c8Var;
        boolean z4;
        pra praVar4;
        c8 c8Var2;
        c8 c8Var3;
        qsa z1;
        boolean m0 = m0(i);
        e eVar = this.y1;
        int currentAccount = eVar.getCurrentAccount();
        mj7 s1 = mj7.s1(currentAccount);
        long j = this.m1;
        TLRPC.User X1 = s1.X1(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        if (x0(i) && h && (z1 = z1(i)) != null) {
            int i3 = z1.b;
            praVar.e2(2131231771, new uoa(this, i3, (byte) 0), ii6.M0(2131744358, null), false, true);
            h(praVar, eVar, this.m1, i3);
            praVar.e2(2131232808, new uoa(this, i3, (byte) 2), ii6.M0(2131744350, null), false, true);
            praVar.e2(2131232118, new uoa(this, i3, (byte) 3), ii6.M0(2131744356, null), true, true);
            praVar.w0();
            i(praVar);
            return true;
        }
        if (i == 14) {
            mpa mpaVar = this.b0;
            if (mpaVar != null) {
                g39 currentPage = mpaVar.getCurrentPage();
                if (currentPage == null) {
                    v6bVar = null;
                } else {
                    v6bVar = currentPage.e;
                }
                if (v6bVar != null) {
                    long j2 = mpaVar.c;
                    int i4 = mpaVar.b;
                    if (j2 == glc.h(i4).e()) {
                        w = true;
                    } else if (j2 >= 0) {
                        w = false;
                    } else {
                        w = bf2.w(5, mj7.s1(i4).M0(Long.valueOf(-j2)));
                    }
                    Runnable[] runnableArr = new Runnable[1];
                    if (!v6bVar.c) {
                        str = 0;
                        c8Var = praVar.e2(2131231898, new uy9(v6bVar, runnableArr, (byte) 28), ii6.M0(2131750146, null), false, false);
                        z4 = true;
                    } else {
                        str = 0;
                        c8Var = null;
                        z4 = false;
                    }
                    if (mpaVar.b()) {
                        praVar.e2(2131231833, new poa(this, (byte) 12), ii6.M0(2131750047, str), false, true);
                        z4 = true;
                    }
                    if (mpaVar.e.h()) {
                        if (v6bVar.i().isEmpty() && !currentPage.d) {
                            praVar4 = praVar;
                        } else {
                            praVar.e2(2131232808, new poa(this, (byte) 13), ii6.M0(2131749981, str), false, true);
                            praVar4 = praVar;
                        }
                        z4 = true;
                    } else {
                        praVar4 = praVar;
                    }
                    if (z4) {
                        praVar4.w0();
                    }
                    c8 B0 = praVar4.B0(ii6.M0(2131750144, str));
                    c8 B02 = praVar4.B0(ii6.M0(2131750148, str));
                    c8 B03 = praVar4.B0(ii6.M0(2131750143, str));
                    c8 B04 = praVar4.B0(ii6.M0(2131750145, str));
                    if (w) {
                        praVar4.w0();
                        c8 B05 = praVar4.B0(ii6.M0(2131750150, str));
                        c8Var3 = praVar4.B0(ii6.M0(2131750149, str));
                        c8Var2 = B05;
                    } else {
                        c8Var2 = str;
                        c8Var3 = c8Var2;
                    }
                    v6b v6bVar2 = v6bVar;
                    eba ebaVar = new eba(c8Var, v6bVar2, B0, B02, B03, B04, w, c8Var2, c8Var3);
                    c8 c8Var4 = c8Var2;
                    c8 c8Var5 = c8Var3;
                    runnableArr[0] = ebaVar;
                    ebaVar.run();
                    k39.l(B0, v6bVar2, runnableArr[0], 1);
                    k39.l(B02, v6bVar2, runnableArr[0], 2);
                    k39.l(B03, v6bVar2, runnableArr[0], 4);
                    k39.l(B04, v6bVar2, runnableArr[0], 8);
                    if (w) {
                        k39.l(c8Var4, v6bVar2, runnableArr[0], 256);
                        k39.l(c8Var5, v6bVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        } else if (i == 13 && X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit && (lpaVar = this.a0) != null) {
            int itemsCount = lpaVar.getItemsCount();
            if (itemsCount < eVar.getMessagesController().n4.B2.f()) {
                r13 = 0;
                praVar.e2(2131232054, new poa(this, (byte) 5), ii6.M0(2131746359, null), false, true);
            } else {
                r13 = 0;
            }
            if (itemsCount > 1 && !lpaVar.d()) {
                praVar.e2(2131232808, new poa(this, (byte) 6), ii6.M0(2131746332, r13), false, true);
            }
            if (itemsCount > 0) {
                if (lpaVar.d()) {
                    i2 = 2131746330;
                } else {
                    i2 = 2131746331;
                }
                praVar.e2(2131232367, new poa(this, (byte) 7), ii6.M0(i2, r13), false, true);
            }
            if (!TextUtils.isEmpty(lpaVar.getCurrentLang())) {
                praVar.e2(2131232118, new poa(this, (byte) 8), ii6.a0(r13, r13, 2131746333, zdc.F0(lpaVar.getCurrentLang(), r13, r13, false)), true, true);
                return true;
            }
        } else if (i == 11) {
            praVar.e2(2131232123, new poa(this, (byte) 9), ii6.M0(2131745504, null), false, true);
            praVar.w0();
            praVar.e2(2131232193, new poa(this, (byte) 10), ii6.M0(2131754383, null), false, true);
            praVar.e2(2131232118, new poa(this, (byte) 11), ii6.M0(2131751549, null), false, true);
            return true;
        } else {
            if ((i == 8 || x0(i)) && h) {
                r14 = 1;
                praVar2 = praVar;
                praVar2.e2(2131231773, new poa(this, (byte) 3), ii6.M0(2131744367, null), false, true);
                praVar2.w0();
            } else {
                praVar2 = praVar;
                r14 = 1;
            }
            i(praVar2);
            if (!si3.B(j)) {
                if (X1 == null || !X1.bot) {
                    praVar2.e2(2131232087, new uoa(this, i, r14), ii6.M0(2131752617, null), false, true);
                    if (this.g1 != null && !w0() && (M0 = mj7.s1(currentAccount).M0(Long.valueOf(this.g1.id))) != null && (tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.edit_stories) {
                        praVar3 = praVar;
                        praVar3.e2(2131232061, new poa(this, (byte) 4), ii6.M0(2131747452, null), false, true);
                    } else {
                        praVar3 = praVar;
                    }
                    gsa[] gsaVarArr = this.w1;
                    if (!m0) {
                        gsa gsaVar = gsaVarArr[0];
                        if (!gsaVar.w || !gsaVar.v) {
                            boolean[] zArr = gsaVar.i;
                            if (zArr[0] && zArr[r14] && gsaVar.l) {
                                return r14;
                            }
                        }
                    }
                    praVar3.w0();
                    final c8 B06 = praVar3.B0(ii6.M0(2131748371, null));
                    final c8 B07 = praVar3.B0(ii6.M0(2131748370, null));
                    if (m0) {
                        final osa A1 = A1(i);
                        if (A1 != null && (vfbVar = A1.s) != null) {
                            B06.setChecked(vfbVar.n);
                            B07.setChecked(A1.s.o);
                        }
                        B06.setOnClickListener(new View.OnClickListener(this) {
                            public final rsa b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b = r5;
                                final osa osaVar = A1;
                                final c8 c8Var6 = B07;
                                final c8 c8Var7 = B06;
                                rsa rsaVar = this.b;
                                switch (b) {
                                    case 0:
                                        rsaVar.F1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                vfb vfbVar2;
                                                vfb vfbVar3;
                                                byte b2 = r4;
                                                c8 c8Var8 = c8Var6;
                                                c8 c8Var9 = c8Var7;
                                                osa osaVar2 = osaVar;
                                                switch (b2) {
                                                    case 0:
                                                        if (osaVar2 != null && (vfbVar2 = osaVar2.s) != null) {
                                                            boolean z5 = c8Var9.getCheckView().a.q;
                                                            boolean z6 = c8Var8.getCheckView().a.q;
                                                            vfbVar2.n = z5;
                                                            vfbVar2.o = z6;
                                                            vfbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (osaVar2 != null && (vfbVar3 = osaVar2.s) != null) {
                                                            boolean z7 = c8Var9.getCheckView().a.q;
                                                            boolean z8 = c8Var8.getCheckView().a.q;
                                                            vfbVar3.n = z7;
                                                            vfbVar3.o = z8;
                                                            vfbVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        rsaVar.F1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                vfb vfbVar2;
                                                vfb vfbVar3;
                                                byte b2 = r4;
                                                c8 c8Var8 = c8Var7;
                                                c8 c8Var9 = c8Var6;
                                                osa osaVar2 = osaVar;
                                                switch (b2) {
                                                    case 0:
                                                        if (osaVar2 != null && (vfbVar2 = osaVar2.s) != null) {
                                                            boolean z5 = c8Var9.getCheckView().a.q;
                                                            boolean z6 = c8Var8.getCheckView().a.q;
                                                            vfbVar2.n = z5;
                                                            vfbVar2.o = z6;
                                                            vfbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (osaVar2 != null && (vfbVar3 = osaVar2.s) != null) {
                                                            boolean z7 = c8Var9.getCheckView().a.q;
                                                            boolean z8 = c8Var8.getCheckView().a.q;
                                                            vfbVar3.n = z7;
                                                            vfbVar3.o = z8;
                                                            vfbVar3.d(true);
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
                            public final rsa b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b = r5;
                                final osa osaVar = A1;
                                final c8 c8Var6 = B06;
                                final c8 c8Var7 = B07;
                                rsa rsaVar = this.b;
                                switch (b) {
                                    case 0:
                                        rsaVar.F1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                vfb vfbVar2;
                                                vfb vfbVar3;
                                                byte b2 = r4;
                                                c8 c8Var8 = c8Var6;
                                                c8 c8Var9 = c8Var7;
                                                osa osaVar2 = osaVar;
                                                switch (b2) {
                                                    case 0:
                                                        if (osaVar2 != null && (vfbVar2 = osaVar2.s) != null) {
                                                            boolean z5 = c8Var9.getCheckView().a.q;
                                                            boolean z6 = c8Var8.getCheckView().a.q;
                                                            vfbVar2.n = z5;
                                                            vfbVar2.o = z6;
                                                            vfbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (osaVar2 != null && (vfbVar3 = osaVar2.s) != null) {
                                                            boolean z7 = c8Var9.getCheckView().a.q;
                                                            boolean z8 = c8Var8.getCheckView().a.q;
                                                            vfbVar3.n = z7;
                                                            vfbVar3.o = z8;
                                                            vfbVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        rsaVar.F1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                vfb vfbVar2;
                                                vfb vfbVar3;
                                                byte b2 = r4;
                                                c8 c8Var8 = c8Var7;
                                                c8 c8Var9 = c8Var6;
                                                osa osaVar2 = osaVar;
                                                switch (b2) {
                                                    case 0:
                                                        if (osaVar2 != null && (vfbVar2 = osaVar2.s) != null) {
                                                            boolean z5 = c8Var9.getCheckView().a.q;
                                                            boolean z6 = c8Var8.getCheckView().a.q;
                                                            vfbVar2.n = z5;
                                                            vfbVar2.o = z6;
                                                            vfbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (osaVar2 != null && (vfbVar3 = osaVar2.s) != null) {
                                                            boolean z7 = c8Var9.getCheckView().a.q;
                                                            boolean z8 = c8Var8.getCheckView().a.q;
                                                            vfbVar3.n = z7;
                                                            vfbVar3.o = z8;
                                                            vfbVar3.d(true);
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
                    byte b = gsaVarArr[0].q;
                    if (b != 0 && b != r14) {
                        z = false;
                    } else {
                        z = r14;
                    }
                    B06.setChecked(z);
                    byte b2 = gsaVarArr[0].q;
                    if (b2 != 0 && b2 != 2) {
                        z3 = false;
                    } else {
                        z3 = r14;
                    }
                    B07.setChecked(z3);
                    B06.setOnClickListener(new View.OnClickListener(this) {
                        public final rsa b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b3 = r4;
                            final c8 c8Var6 = B07;
                            final c8 c8Var7 = B06;
                            final rsa rsaVar = this.b;
                            switch (b3) {
                                case 0:
                                    rsaVar.F1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = r4;
                                            byte b5 = 0;
                                            c8 c8Var8 = c8Var6;
                                            c8 c8Var9 = c8Var7;
                                            rsa rsaVar2 = rsaVar;
                                            switch (b4) {
                                                case 0:
                                                    rsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    rsaVar2.y();
                                                    return;
                                                default:
                                                    rsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    rsaVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    rsaVar.F1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = r4;
                                            byte b5 = 0;
                                            c8 c8Var8 = c8Var7;
                                            c8 c8Var9 = c8Var6;
                                            rsa rsaVar2 = rsaVar;
                                            switch (b4) {
                                                case 0:
                                                    rsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    rsaVar2.y();
                                                    return;
                                                default:
                                                    rsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    rsaVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                            }
                        }
                    });
                    B07.setOnClickListener(new View.OnClickListener(this) {
                        public final rsa b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b3 = r14;
                            final c8 c8Var6 = B06;
                            final c8 c8Var7 = B07;
                            final rsa rsaVar = this.b;
                            switch (b3) {
                                case 0:
                                    rsaVar.F1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = r4;
                                            byte b5 = 0;
                                            c8 c8Var8 = c8Var6;
                                            c8 c8Var9 = c8Var7;
                                            rsa rsaVar2 = rsaVar;
                                            switch (b4) {
                                                case 0:
                                                    rsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    rsaVar2.y();
                                                    return;
                                                default:
                                                    rsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    rsaVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    rsaVar.F1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = r4;
                                            byte b5 = 0;
                                            c8 c8Var8 = c8Var7;
                                            c8 c8Var9 = c8Var6;
                                            rsa rsaVar2 = rsaVar;
                                            switch (b4) {
                                                case 0:
                                                    rsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    rsaVar2.y();
                                                    return;
                                                default:
                                                    rsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    rsaVar2.y();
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

    public final void M1(lra lraVar) {
        boolean z;
        boolean g1 = lraVar.h.g1();
        if (this.e2 != null) {
            if (g1) {
                lraVar.h.setSectionsDrawBackground(false);
                upa upaVar = lraVar.h;
                upaVar.setSectionsBackgroundDrawer(new y0a(this, upaVar, (byte) 6));
            }
            lraVar.setDrawPageBackground(false);
        } else {
            if (g1) {
                lraVar.h.setSectionsDrawBackground(this.h2);
            }
            if (this.h2 && !g1 && lraVar.F != 15) {
                z = true;
            } else {
                z = false;
            }
            lraVar.setDrawPageBackground(z);
        }
        if (lraVar.F == 15) {
            Drawable drawable = lraVar.P;
            if (drawable == null) {
                drawable = lraVar.getBackground();
            }
            Drawable d = kv8.d(drawable, this.y1.getCurrentAccount(), this.m1, eyb.I.o());
            if (!this.h2) {
                lraVar.setWallpaper(null);
                lraVar.setBackground(d);
                lraVar.setOutlineProvider(new sj((byte) 17));
                lraVar.setClipToOutline(true);
                return;
            }
            lraVar.setBackground(null);
            lraVar.setClipToOutline(false);
            lraVar.setWallpaper(d);
            return;
        }
        lraVar.setClipToOutline(false);
        lraVar.setBackground(null);
        lraVar.setWallpaper(null);
    }

    public final void N(int i, eg9 eg9Var, boolean z) {
        rra rraVar;
        ArrayList arrayList = this.w1[i].e;
        int K0 = ((ob6) eg9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    if (K0 <= ((rra) arrayList.get(i2)).b) {
                        rraVar = (rra) arrayList.get(i2);
                        break;
                    }
                    i2++;
                } else {
                    rraVar = null;
                    break;
                }
            }
            if (rraVar == null) {
                rraVar = (rra) o40.h(1, arrayList);
            }
            if (rraVar != null) {
                z0(i, rraVar.d, rraVar.b + 1, z);
            }
        }
    }

    public final void N1(lra lraVar) {
        boolean z;
        float f;
        int i;
        float f2;
        int i2 = lraVar.F;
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
        FrameLayout.LayoutParams d = j3f.d(-1, -1.0f, 119, f, f3, f2, f2);
        d.topMargin = Z(lraVar.F) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = lraVar.s.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        lraVar.s.setLayoutParams(d);
    }

    public final void O() {
        lra[] lraVarArr;
        lra lraVar;
        boolean z;
        int i;
        jg9 adapter;
        if (this.r1) {
            int i2 = 0;
            while (true) {
                lraVarArr = this.n0;
                if (i2 < lraVarArr.length) {
                    lraVar = lraVarArr[i2];
                    if (lraVar.F == this.s1) {
                        break;
                    }
                    i2++;
                } else {
                    lraVar = null;
                    break;
                }
            }
            if (lraVar != null) {
                boolean m0 = m0(lraVar.F);
                float f = this.q1;
                float f2 = 1.0f;
                int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                gsa[] gsaVarArr = this.w1;
                if (i3 == 0) {
                    this.r1 = false;
                    int i4 = this.t1;
                    int[] iArr = this.p1;
                    iArr[m0 ? 1 : 0] = i4;
                    if (!m0) {
                        hoa.A(i4);
                    } else if (Y(lraVar.F) >= 5) {
                        hoa.E(this.t1);
                    }
                    for (int i5 = 0; i5 < lraVarArr.length; i5++) {
                        lra lraVar2 = lraVarArr[i5];
                        if (lraVar2 != null && lraVar2.h != null && (((i = lraVar2.F) == 0 || m0(i)) && (adapter = lraVarArr[i5].h.getAdapter()) != null)) {
                            int b = adapter.b();
                            if (i5 == 0) {
                                gsaVarArr[0].g(false);
                            }
                            lraVarArr[i5].n.setVisibility(8);
                            lraVarArr[i5].x.x1(iArr[m0 ? 1 : 0]);
                            lraVarArr[i5].h.d0();
                            lraVarArr[i5].h.invalidate();
                            if (adapter.b() == b) {
                                bm.Y3(lraVarArr[i5].h);
                            } else {
                                adapter.f();
                            }
                        }
                    }
                    if (this.s >= 0) {
                        for (int i6 = 0; i6 < lraVarArr.length; i6++) {
                            lra lraVar3 = lraVarArr[i6];
                            if (lraVar3.F == this.s1) {
                                View m = lraVar3.r.m(this.s);
                                if (m != null) {
                                    this.w = m.getTop();
                                }
                                lra lraVar4 = lraVarArr[i6];
                                lraVar4.x.g1(this.s, (-lraVar4.h.getPaddingTop()) + this.w);
                            }
                        }
                        return;
                    }
                    i1();
                } else if (f == 0.0f) {
                    this.r1 = false;
                    if (this.s1 == 0) {
                        gsaVarArr[0].g(false);
                    }
                    lraVar.n.setVisibility(8);
                    lraVar.h.invalidate();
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
                    ofFloat.addUpdateListener(new lqa(this, lraVar, (byte) 0));
                    ofFloat.addListener(new nr1(this, z, m0 ? 1 : 0, lraVar));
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
            lra[] lraVarArr = this.n0;
            if (i < lraVarArr.length) {
                int childCount = lraVarArr[i].h.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = lraVarArr[i].h.getChildAt(i2);
                    if (childAt instanceof joa) {
                        ((joa) childAt).b(false, z);
                    } else if (childAt instanceof usa) {
                        ((usa) childAt).i(false, z);
                    } else if (childAt instanceof moa) {
                        ((moa) childAt).f(false, z);
                    } else if (childAt instanceof foa) {
                        ((foa) childAt).e(false, z);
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
        vfb vfbVar;
        vfb vfbVar2;
        this.K1.a();
        zqa zqaVar = this.f0;
        if (zqaVar != null && (vfbVar2 = zqaVar.s) != null && vfbVar2 != null) {
            vfbVar2.z(zqaVar.w);
        }
        kpa kpaVar = this.h0;
        if (kpaVar != null && (vfbVar = kpaVar.s) != null && vfbVar != null) {
            vfbVar.z(kpaVar.w);
        }
        for (qsa qsaVar : this.r2.values()) {
            psa psaVar = qsaVar.c;
            vfb vfbVar3 = psaVar.s;
            if (vfbVar3 != null && vfbVar3 != null) {
                vfbVar3.z(psaVar.w);
            }
        }
    }

    public final void P1(float f) {
        t7 t7Var = this.p0;
        if (t7Var == null) {
            return;
        }
        lra[] lraVarArr = this.n0;
        lra lraVar = lraVarArr[1];
        float f2 = 0.0f;
        if (lraVar != null && lraVar.F == 11) {
            f2 = 0.0f + f;
        }
        int i = 0;
        lra lraVar2 = lraVarArr[0];
        if (lraVar2 != null && lraVar2.F == 11) {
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
        lpa lpaVar;
        if (!o0()) {
            return ii6.M0(2131752992, null);
        }
        if (z && (lpaVar = this.a0) != null) {
            return lpaVar.getBotPreviewsSubtitle();
        }
        zqa zqaVar = this.f0;
        if (zqaVar != null && zqaVar.s != null) {
            i = 0;
            i2 = 0;
            for (int i3 = 0; i3 < zqaVar.s.i.size(); i3++) {
                bb7 bb7Var = (bb7) zqaVar.s.i.get(i3);
                TL_stories.StoryItem storyItem = bb7Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (bb7.M4(messageMedia.document)) {
                        i2++;
                    } else if (bb7Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        } else {
            i = 0;
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return ii6.M0(2131752992, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(ii6.G(i, "Images", new Object[0]));
        }
        if (i2 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(ii6.G(i2, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public final void Q0(int i, View view, bb7 bb7Var, int i2) {
        TLRPC.WebPage webPage;
        String str;
        char c;
        int i3;
        int i4;
        boolean z;
        if (bb7Var != null && !this.r1) {
            qpa qpaVar = this.c0;
            if (qpaVar == null || !qpaVar.f) {
                int i5 = 0;
                boolean z3 = false;
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                boolean z7 = false;
                i5 = 0;
                String str2 = null;
                vfb vfbVar = null;
                if (this.F1) {
                    int i6 = 8;
                    if (i2 != 8 || q()) {
                        if (bb7.B0(bb7Var.k) == this.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        SparseArray[] sparseArrayArr = this.c1;
                        if (sparseArrayArr[c].indexOfKey(bb7Var.f1()) >= 0) {
                            sparseArrayArr[c].remove(bb7Var.f1());
                            if (!bb7Var.s(null, false)) {
                                this.d1--;
                            }
                        } else {
                            if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                                sparseArrayArr[c].put(bb7Var.f1(), bb7Var);
                                if (!bb7Var.s(null, false)) {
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
                        if (view instanceof joa) {
                            joa joaVar = (joa) view;
                            if (sparseArrayArr[c].indexOfKey(bb7Var.f1()) >= 0) {
                                z3 = true;
                            }
                            joaVar.b(z3, true);
                        } else if (view instanceof vsa) {
                            vsa vsaVar = (vsa) view;
                            if (sparseArrayArr[c].indexOfKey(bb7Var.f1()) >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            vsaVar.b(0, z, true);
                        } else if (view instanceof moa) {
                            moa moaVar = (moa) view;
                            if (sparseArrayArr[c].indexOfKey(bb7Var.f1()) >= 0) {
                                z4 = true;
                            }
                            moaVar.f(z4, true);
                        } else if (view instanceof foa) {
                            foa foaVar = (foa) view;
                            if (sparseArrayArr[c].indexOfKey(bb7Var.f1()) >= 0) {
                                z5 = true;
                            }
                            foaVar.e(z5, true);
                        } else if (view instanceof mz2) {
                            mz2 mz2Var = (mz2) view;
                            if (sparseArrayArr[c].indexOfKey(bb7Var.f1()) >= 0) {
                                z6 = true;
                            }
                            mz2Var.c(z6, true);
                        } else if (view instanceof usa) {
                            usa usaVar = (usa) view;
                            if (sparseArrayArr[c].indexOfKey(bb7Var.f1()) >= 0) {
                                z7 = true;
                            }
                            usaVar.i(z7, true);
                        }
                    } else {
                        return;
                    }
                } else {
                    wpa wpaVar = this.u1;
                    gsa[] gsaVarArr = this.w1;
                    e eVar = this.y1;
                    if (i2 == 0) {
                        gsa gsaVar = gsaVarArr[i2];
                        int i7 = i - gsaVar.m;
                        if (i7 >= 0 && i7 < gsaVar.a.size()) {
                            PhotoViewer.r0().T1(null, eVar, null);
                            PhotoViewer.r0().n1(gsaVarArr[i2].a, i7, this.m1, this.f1, this.G, wpaVar);
                        }
                    } else if (i2 != 2 && i2 != 4) {
                        if (i2 == 5) {
                            PhotoViewer.r0().T1(null, eVar, null);
                            int indexOf = gsaVarArr[i2].a.indexOf(bb7Var);
                            if (indexOf < 0) {
                                PhotoViewer.r0().n1(jo4.t(bb7Var), 0, 0L, 0L, 0L, wpaVar);
                            } else {
                                PhotoViewer.r0().n1(gsaVarArr[i2].a, indexOf, this.m1, this.f1, this.G, wpaVar);
                            }
                        } else if (i2 == 1) {
                            if (view instanceof joa) {
                                joa joaVar2 = (joa) view;
                                TLRPC.Document F0 = bb7Var.F0();
                                if (joaVar2.H) {
                                    if (bb7Var.x()) {
                                        PhotoViewer.r0().T1(null, eVar, null);
                                        int indexOf2 = gsaVarArr[i2].a.indexOf(bb7Var);
                                        if (indexOf2 < 0) {
                                            PhotoViewer.r0().n1(jo4.t(bb7Var), 0, 0L, 0L, 0L, wpaVar);
                                            return;
                                        }
                                        PhotoViewer.r0().n1(gsaVarArr[i2].a, indexOf2, this.m1, this.f1, this.G, wpaVar);
                                        return;
                                    }
                                    bm.t2(bb7Var, eVar.getParentActivity(), eVar);
                                } else if (!joaVar2.G) {
                                    bb7 message = joaVar2.getMessage();
                                    message.P = true;
                                    eVar.getFileLoader().Z(F0, message, 0, 0);
                                    joaVar2.f(true);
                                } else {
                                    eVar.getFileLoader().g(F0);
                                    joaVar2.f(true);
                                }
                            }
                        } else if (i2 == 3) {
                            try {
                                if (bb7.o1(bb7Var.k) != null) {
                                    webPage = bb7.o1(bb7Var.k).webpage;
                                } else {
                                    webPage = null;
                                }
                                if (webPage != null && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                                    if (webPage.cached_page != null) {
                                        LaunchActivity launchActivity = LaunchActivity.I1;
                                        if (launchActivity == null || launchActivity.O() == null || LaunchActivity.I1.O().k(bb7Var) == null) {
                                            eVar.createArticleViewer(false).L(bb7Var, null, null, null);
                                            return;
                                        }
                                        return;
                                    }
                                    String str3 = webPage.embed_url;
                                    if (str3 != null && str3.length() != 0) {
                                        ky3.D0(eVar, bb7Var, this.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                        return;
                                    }
                                    str = webPage.url;
                                } else {
                                    str = null;
                                }
                                if (str == null) {
                                    ArrayList arrayList = ((moa) view).F;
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
                            osa A1 = A1(i2);
                            if (A1 != null) {
                                vfbVar = A1.s;
                            }
                            if (vfbVar != null) {
                                qmb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                                Context context = getContext();
                                int f1 = bb7Var.f1();
                                kgb a = kgb.a(this.n0[0].h);
                                a.e = new un9(vfbVar, (byte) 29);
                                if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                                    i5 = bm.M(68.0f);
                                }
                                a.s += i5;
                                orCreateStoryViewer.G(context, f1, vfbVar, a);
                            } else {
                                return;
                            }
                        }
                    } else if (view instanceof foa) {
                        ((foa) view).a();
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
        lra lraVar = this.n0[1];
        if (lraVar == null || lraVar.F != 11) {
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
        scaleX.scaleY(f3).withEndAction(new apa(this, z, (byte) 0)).setDuration(420L).setInterpolator(f73.h).start();
    }

    public final lra R(int i) {
        int i2 = 0;
        while (true) {
            lra[] lraVarArr = this.n0;
            if (i2 < lraVarArr.length) {
                lra lraVar = lraVarArr[i2];
                if (lraVar != null && lraVar.F == i) {
                    return lraVar;
                }
                i2++;
            } else {
                return null;
            }
        }
    }

    public final boolean R0(bb7 bb7Var, View view, int i, boolean z) {
        qpa qpaVar;
        char c;
        int i2;
        int i3;
        final TL_stories.StoryItem storyItem;
        zqa zqaVar;
        vfb vfbVar;
        if (!this.F1) {
            e eVar = this.y1;
            if (eVar.getParentActivity() != null && bb7Var != null && ((qpaVar = this.c0) == null || !qpaVar.f)) {
                bm.w1(eVar.getParentActivity().getCurrentFocus());
                long j = this.m1;
                int i4 = 8;
                if (z && ((x0(getClosestTab()) || getClosestTab() == 8) && !this.F1)) {
                    if (view instanceof usa) {
                        usa usaVar = (usa) view;
                        usaVar.k(usaVar.r, usaVar.n, true);
                    }
                    TL_stories.StoryItem storyItem2 = bb7Var.l;
                    if (storyItem2 != null) {
                        HashSet hashSet = new HashSet();
                        ArrayList<Integer> arrayList = storyItem2.albums;
                        if (arrayList != null) {
                            hashSet.addAll(arrayList);
                        }
                        boolean x0 = x0(getClosestTab());
                        t06 L = t06.L(eVar, view);
                        t06 M = L.M();
                        M.b(2131231246, ii6.M0(2131753742, null), new uo1(L, (byte) 0), false);
                        M.k();
                        t06.e(M, getStoriesController().A(j, true), hashSet, true, new fq9((Object) this, (Object) storyItem2, L, (byte) 24), new tv0(this, hashSet, storyItem2, L, (byte) 22));
                        L.b(2131231773, ii6.M0(2131744365, null), new j20(L, M, (byte) 12), false);
                        L.k();
                        L.b(2131232367, ii6.M0(2131744349, null), new qla(this, bb7Var, view, i, (byte) 4), false);
                        if (x0) {
                            int x1 = x1(getClosestTab());
                            String v = getStoriesController().v(x1, j);
                            L.b(2131232808, ii6.M0(2131744350, null), new uoa(this, x1, (byte) 4), false);
                            storyItem = storyItem2;
                            L.b(2131232339, ii6.M0(2131744351, null), new qla(this, x1, storyItem, v, (byte) 5), false);
                        } else {
                            storyItem = storyItem2;
                            if (getClosestTab() == 8 && (zqaVar = this.f0) != null && (vfbVar = zqaVar.s) != null) {
                                if (vfbVar.m(storyItem.id)) {
                                    L.b(2131231007, ii6.M0(2131744347, null), new Runnable(this) {
                                        public final rsa b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            rsa rsaVar = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rsaVar.I1, rsaVar.getContext());
                                                    String M0 = ii6.M0(2131751446, null);
                                                    de deVar = alertDialog$Builder.a;
                                                    deVar.S = M0;
                                                    deVar.U = ii6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(ii6.M0(2131751557, null), new gpa(rsaVar, storyItem3));
                                                    alertDialog$Builder.g(ii6.M0(2131752564, null), new kja((byte) 6));
                                                    deVar.show();
                                                    deVar.i();
                                                    return;
                                                case 1:
                                                    rsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    rsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    rsaVar.G0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                } else {
                                    L.b(2131231003, ii6.M0(2131744352, null), new Runnable(this) {
                                        public final rsa b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            rsa rsaVar = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rsaVar.I1, rsaVar.getContext());
                                                    String M0 = ii6.M0(2131751446, null);
                                                    de deVar = alertDialog$Builder.a;
                                                    deVar.S = M0;
                                                    deVar.U = ii6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(ii6.M0(2131751557, null), new gpa(rsaVar, storyItem3));
                                                    alertDialog$Builder.g(ii6.M0(2131752564, null), new kja((byte) 6));
                                                    deVar.show();
                                                    deVar.i();
                                                    return;
                                                case 1:
                                                    rsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    rsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    rsaVar.G0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                }
                            }
                            L.b(2131232061, ii6.M0(2131744357, null), new Runnable(this) {
                                public final rsa b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stories.StoryItem storyItem3 = storyItem;
                                    rsa rsaVar = this.b;
                                    switch (b) {
                                        case 0:
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rsaVar.I1, rsaVar.getContext());
                                            String M0 = ii6.M0(2131751446, null);
                                            de deVar = alertDialog$Builder.a;
                                            deVar.S = M0;
                                            deVar.U = ii6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                            alertDialog$Builder.j(ii6.M0(2131751557, null), new gpa(rsaVar, storyItem3));
                                            alertDialog$Builder.g(ii6.M0(2131752564, null), new kja((byte) 6));
                                            deVar.show();
                                            deVar.i();
                                            return;
                                        case 1:
                                            rsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                            return;
                                        case 2:
                                            rsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                            return;
                                        default:
                                            rsaVar.G0(storyItem3);
                                            return;
                                    }
                                }
                            }, false);
                        }
                        L.b(2131232118, ii6.M0(2131751557, null), new Runnable(this) {
                            public final rsa b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r3;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                rsa rsaVar = this.b;
                                switch (b) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rsaVar.I1, rsaVar.getContext());
                                        String M0 = ii6.M0(2131751446, null);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.S = M0;
                                        deVar.U = ii6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(ii6.M0(2131751557, null), new gpa(rsaVar, storyItem3));
                                        alertDialog$Builder.g(ii6.M0(2131752564, null), new kja((byte) 6));
                                        deVar.show();
                                        deVar.i();
                                        return;
                                    case 1:
                                        rsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        return;
                                    case 2:
                                        rsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        return;
                                    default:
                                        rsaVar.G0(storyItem3);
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
                    if (bb7.B0(bb7Var.k) == j) {
                        c = 0;
                    } else {
                        c = 1;
                    }
                    SparseArray[] sparseArrayArr = this.c1;
                    sparseArrayArr[c].put(bb7Var.f1(), bb7Var);
                    if (!bb7Var.s(null, false)) {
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
                    if (view instanceof joa) {
                        ((joa) view).b(true, true);
                    } else if (view instanceof vsa) {
                        ((vsa) view).b(i, true, true);
                    } else if (view instanceof moa) {
                        ((moa) view).f(true, true);
                    } else if (view instanceof foa) {
                        ((foa) view).e(true, true);
                    } else if (view instanceof mz2) {
                        ((mz2) view).c(true, true);
                    } else if (view instanceof usa) {
                        ((usa) view).i(true, true);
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
        vfb vfbVar;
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
                    bb7 bb7Var = (bb7) sparseArrayArr[0].valueAt(i3);
                    zqa zqaVar = this.f0;
                    if (zqaVar != null && (vfbVar = zqaVar.s) != null && !vfbVar.m(bb7Var.f1())) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rsa.S1(boolean):void");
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
        lra lraVar;
        int i;
        int i2;
        lra lraVar2;
        int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        lra[] lraVarArr = this.n0;
        if (i3 != 0 || lraVarArr[1].getVisibility() == 0) {
            if (this.k1) {
                lraVarArr[0].setTranslationX((-f) * lraVar2.getMeasuredWidth());
                lraVarArr[1].setTranslationX(lraVarArr[0].getMeasuredWidth() - (lraVarArr[0].getMeasuredWidth() * f));
            } else {
                lraVarArr[0].setTranslationX(lraVar.getMeasuredWidth() * f);
                lraVarArr[1].setTranslationX((lraVarArr[0].getMeasuredWidth() * f) - lraVarArr[0].getMeasuredWidth());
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
                lra lraVar3 = lraVarArr[0];
                lraVarArr[0] = lraVarArr[1];
                lraVarArr[1] = lraVar3;
                lraVar3.setVisibility(8);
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
            lra[] lraVarArr = this.n0;
            boolean z = false;
            lra lraVar = lraVarArr[0];
            if (lraVar != null) {
                int i = lraVar.F;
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
                        hoa.A(T);
                    } else if (Y(lraVarArr[0].F) >= 5 || x0(lraVarArr[0].F)) {
                        hoa.E(T);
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
            lra[] lraVarArr = this.n0;
            boolean z = false;
            lra lraVar = lraVarArr[0];
            if (lraVar != null) {
                if (!this.n1 || !m0(lraVar.F)) {
                    int i = lraVarArr[0].F;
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
                            hoa.A(T);
                        } else if (Y(lraVarArr[0].F) >= 5 || x0(lraVarArr[0].F)) {
                            hoa.E(T);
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
        lra[] lraVarArr = this.n0;
        lra lraVar = lraVarArr[1];
        if (lraVar != null && h0(lraVar.F)) {
            f2 = 0.0f + f;
        }
        lra lraVar2 = lraVarArr[0];
        if (lraVar2 != null && h0(lraVar2.F)) {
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
        msa msaVar = this.h0.x;
        if (msaVar != null) {
            if (z && getClosestTab() == 9) {
                z5 = true;
            } else {
                z5 = false;
            }
            msaVar.b(z5);
        }
        msa msaVar2 = this.f0.x;
        if (msaVar2 != null) {
            if (z && getClosestTab() == 8) {
                z4 = true;
            } else {
                z4 = false;
            }
            msaVar2.b(z4);
        }
        for (qsa qsaVar : this.r2.values()) {
            psa psaVar = qsaVar.c;
            if (psaVar.s != null) {
                msa msaVar3 = psaVar.x;
                if (z && getClosestTab() == qsaVar.a) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                msaVar3.b(z3);
            }
        }
        t7 t7Var = this.q0;
        if (t7Var != null) {
            jqa jqaVar = this.M0;
            if (jqaVar != null && jqaVar.a() && getSelectedTab() == 11) {
                i = 2131745508;
            } else {
                i = 2131745476;
            }
            t7Var.setSearchFieldHint(ii6.M0(i, null));
        }
        D();
        C(true, true);
    }

    public final float X(float f) {
        float f2 = 0.0f;
        if (n0()) {
            return 0.0f;
        }
        lra[] lraVarArr = this.n0;
        lra lraVar = lraVarArr[1];
        if (lraVar != null && t0(lraVar.F) && lraVarArr[1].F != 11) {
            f2 = 0.0f + f;
        }
        lra lraVar2 = lraVarArr[0];
        if (lraVar2 != null && t0(lraVar2.F) && lraVarArr[0].F != 11) {
            return (1.0f - f) + f2;
        }
        return f2;
    }

    public void X0(float f) {
        O0();
    }

    public final int Y(int i) {
        osa A1;
        vfb vfbVar;
        if (m0(i) && (A1 = A1(i)) != null && (vfbVar = A1.s) != null) {
            return vfbVar.g();
        }
        return 0;
    }

    public final void Y0(int i, long j, e eVar) {
        new jba(eVar, j, this.p1[1], new rt7(this, j, i, (byte) 2)).show();
    }

    public final int Z(int i) {
        float f;
        qpa qpaVar = this.c0;
        if (qpaVar != null && (x0(i) || i == 8)) {
            f = qpaVar.getVisibilityFactor() * bm.M(40.0f);
        } else {
            f = 0.0f;
        }
        return (int) f;
    }

    public final void Z0(int i, long j, e eVar) {
        dk.s0(eVar, ii6.M0(2131751557, null), bm.V2(ii6.a0(null, null, 2131744355, getStoriesController().v(i, j))), ii6.M0(2131751557, null), true, new ld2(this, j, i, (byte) 5));
    }

    public final void a1(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        ayb resourceProvider = eVar.getResourceProvider();
        fg fgVar = new fg(this, j, i, (byte) 6);
        Pattern pattern = dk.a;
        dk.O(context, eVar, ii6.M0(2131744342, null), ii6.M0(2131744341, null), ii6.M0(2131744340, null), v, 12, ii6.M0(2131745920, null), resourceProvider, fgVar);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.ui));
        hashSet.add(Integer.valueOf(eyb.X5));
        hashSet.add(Integer.valueOf(eyb.si));
        hashSet.add(Integer.valueOf(eyb.ti));
        hashSet.add(Integer.valueOf(eyb.E6));
        hashSet.add(Integer.valueOf(eyb.D6));
        hashSet.add(Integer.valueOf(eyb.t6));
        hashSet.add(Integer.valueOf(eyb.kj));
        hashSet.add(Integer.valueOf(eyb.ri));
        hashSet.add(Integer.valueOf(eyb.u6));
        hashSet.add(Integer.valueOf(eyb.D7));
        hashSet.add(Integer.valueOf(eyb.T8));
        hashSet.add(Integer.valueOf(eyb.R8));
        hashSet.add(Integer.valueOf(eyb.s6));
        hashSet.add(Integer.valueOf(eyb.g6));
        hashSet.add(Integer.valueOf(eyb.di));
        hashSet.add(Integer.valueOf(eyb.Y6));
        hashSet.add(Integer.valueOf(eyb.Z6));
        hashSet.add(Integer.valueOf(eyb.X6));
        hashSet.add(Integer.valueOf(eyb.r7));
        hashSet.add(Integer.valueOf(eyb.n7));
        hashSet.add(Integer.valueOf(eyb.q7));
        hashSet.add(Integer.valueOf(eyb.Vd));
        hashSet.add(Integer.valueOf(eyb.hd));
    }

    public final void b1(int i, boolean z) {
        lra[] lraVarArr = this.n0;
        if (lraVarArr[0].F == i) {
            return;
        }
        lra lraVar = lraVarArr[1];
        lraVar.F = i;
        lraVar.setVisibility(0);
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
            lra[] lraVarArr = this.n0;
            if (i2 >= lraVarArr.length) {
                break;
            }
            lra lraVar = lraVarArr[i2];
            if (lraVar != null) {
                int i4 = lraVar.F;
                if ((z && i == 8 && x0(i4)) || i4 == i) {
                    i3++;
                    width = lraVarArr[i2].getTranslationX();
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
            lra[] lraVarArr = this.n0;
            if (i2 < lraVarArr.length) {
                lra lraVar = lraVarArr[i2];
                if (lraVar != null) {
                    int i3 = lraVar.F;
                    if ((z && i == 8 && x0(i3)) || i3 == i) {
                        f = (1.0f - Math.abs(lraVarArr[i2].getTranslationX() / getWidth())) + f;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rsa.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        mqa mqaVar = this.L0;
        if (mqaVar != null) {
            canvas.save();
            canvas.translate(mqaVar.getX(), mqaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        iqa iqaVar = this.U0;
        if (iqaVar != null) {
            int i = iqaVar.U;
            if ((i == 3 || i == 1) && this.S0 == null) {
                canvas.save();
                canvas.translate(iqaVar.getX(), iqaVar.getY());
                iqaVar.setDrawOverlay(true);
                iqaVar.draw(canvas);
                iqaVar.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.h2 && (view instanceof lra) && this.l2 < this.j2) {
            canvas.save();
            canvas.clipRect(0, -this.l2, getWidth(), getHeight() + this.k2);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        } else if (view == this.U0 && this.S0 == null) {
            canvas.save();
            lra[] lraVarArr = this.n0;
            float top = lraVarArr[0].getTop();
            qpa qpaVar = this.c0;
            if (qpaVar != null && ((i = lraVarArr[0].F) == 8 || x0(i))) {
                top -= qpaVar.getVisualHeight();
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
        ayb aybVar = this.I1;
        if (aybVar != null) {
            return aybVar.i(i);
        }
        return eyb.v0(null, i, false);
    }

    public final void e1(ArrayList arrayList, boolean z) {
        boolean z3;
        boolean z4;
        zqa zqaVar = this.f0;
        if (zqaVar != null && zqaVar.s != null) {
            e eVar = this.y1;
            if (z && arrayList.size() > eVar.getMessagesController().n4.y2.f()) {
                o40.w(ii6.G(eVar.getMessagesController().n4.y2.f(), "StoriesPinLimit", new Object[0]), m41.b0(eVar), 2131623982, 36);
                return;
            }
            vfb vfbVar = zqaVar.s;
            int i = vfbVar.c;
            ArrayList arrayList2 = vfbVar.g;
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
            if (arrayList3.size() > mj7.s1(i).n4.y2.f()) {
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
                    vfbVar.d(true);
                    TL_stories.TL_togglePinnedToTop tL_togglePinnedToTop = new TL_stories.TL_togglePinnedToTop();
                    tL_togglePinnedToTop.id.addAll(arrayList2);
                    tL_togglePinnedToTop.peer = mj7.s1(i).j1(vfbVar.d);
                    ConnectionsManager.getInstance(i).sendRequest(tL_togglePinnedToTop, new eh2((byte) 11));
                }
                z5 = z3;
            }
            if (z5) {
                o40.w(ii6.G(eVar.getMessagesController().n4.y2.f(), "StoriesPinLimit", new Object[0]), m41.b0(eVar), 2131623982, 36);
            } else if (z) {
                m41.b0(eVar).I(2131624056, bm.V2(ii6.G(arrayList.size(), "StoriesPinned", new Object[0])), ii6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
            } else {
                o40.w(ii6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), m41.b0(eVar), 2131624062, 36);
            }
        }
    }

    public final void f(View view) {
        lra[] lraVarArr = this.n0;
        addView(view, Math.max(indexOfChild(lraVarArr[0]), indexOfChild(lraVarArr[1])) + 1, j3f.e(-1, 0, 48));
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
        lra lraVar;
        lpa lpaVar;
        int i2;
        int i3;
        int closestTab = getClosestTab();
        mqa mqaVar = this.L0;
        SparseIntArray sparseIntArray = mqaVar.P;
        int i4 = mqaVar.n;
        int i5 = -1;
        if (z) {
            i = 1;
        } else {
            i = -1;
        }
        int i6 = sparseIntArray.get(i4 + i, -1);
        qpa qpaVar = this.c0;
        if (qpaVar != null) {
            if (!x0(closestTab) && closestTab != 8) {
                if (x0(i6) || i6 == 8) {
                    i5 = qpaVar.getCurrentAlbumId();
                }
            } else {
                etc etcVar = qpaVar.b;
                SparseIntArray sparseIntArray2 = etcVar.c0;
                int i7 = etcVar.G;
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
                lra[] lraVarArr = this.n0;
                lra lraVar2 = lraVarArr[0];
                if (lraVar2 != null && lraVar2.F == 13 && (lpaVar = this.a0) != null) {
                    ds0 ds0Var = lpaVar.n;
                    if (!z) {
                    }
                }
                lra lraVar3 = lraVarArr[0];
                mpa mpaVar = this.b0;
                if (lraVar3 != null && lraVar3.F == 14 && mpaVar != null) {
                    ds0 ds0Var2 = mpaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.F1 || (lraVar = lraVarArr[0]) == null || lraVar.F != 13) && ((mpaVar == null || !mpaVar.h()) && (qpaVar == null || !qpaVar.f))) {
                    L1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    j0();
                    this.B1 = false;
                    this.A1 = true;
                    this.C1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    mqaVar.setEnabled(false);
                    lra lraVar4 = lraVarArr[1];
                    lraVar4.F = i6;
                    lraVar4.setVisibility(0);
                    this.k1 = z;
                    E1(true);
                    if (z) {
                        lraVarArr[1].setTranslationX(lraVarArr[0].getMeasuredWidth());
                    } else {
                        lraVarArr[1].setTranslationX(-lraVarArr[0].getMeasuredWidth());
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
                spannableStringBuilder.append((CharSequence) ii6.M0(2131746344, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.c2.setSpan(new ip2(2131231151, 0), 0, 1, 33);
                this.c2.append((CharSequence) "  ").append((CharSequence) ii6.M0(2131744369, null));
            }
        }
        return this.c2;
    }

    public final boolean g0() {
        SparseArray[] sparseArrayArr;
        bb7 bb7Var;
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
                if (num.intValue() > 0 && (bb7Var = (bb7) sparseArrayArr[i].get(num.intValue())) != null && (message = bb7Var.k) != null && message.noforwards) {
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

    public SparseArray<bb7> getActionModeSelected() {
        return this.c1[0];
    }

    public float getBottomButtonStoriesVisibility() {
        lra lraVar;
        lra lraVar2;
        boolean z;
        boolean z3;
        vfb vfbVar;
        vfb vfbVar2;
        float f = 1.0f;
        lra[] lraVarArr = this.n0;
        if (lraVarArr != null && (lraVar = lraVarArr[0]) != null && (lraVar2 = lraVarArr[1]) != null && lraVar.w != null && lraVar2.w != null) {
            int i = lraVar.F;
            int i2 = lraVar2.F;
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
                float visibilityFactor = 1.0f - lraVarArr[0].w.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - lraVarArr[1].w.getVisibilityFactor();
                osa A1 = A1(lraVarArr[0].F);
                if (i == 8 || (A1 != null && (vfbVar2 = A1.s) != null && vfbVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                osa A12 = A1(i2);
                if (i2 != 8 && (A12 == null || (vfbVar = A12.s) == null || vfbVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z3) {
                    f = visibilityFactor;
                }
                return bm.U1(visibilityFactor, f, Math.abs(lraVarArr[0].getTranslationX() / lraVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        lra[] lraVarArr = this.n0;
        lra lraVar = lraVarArr[1];
        if (lraVar != null && lraVar.getVisibility() == 0) {
            if (this.j1 && !this.l1) {
                return lraVarArr[1].F;
            }
            if (Math.abs(lraVarArr[1].getTranslationX()) < lraVarArr[1].getMeasuredWidth() / 2.0f) {
                return lraVarArr[1].F;
            }
        }
        return getSelectedTab();
    }

    public eg9 getCurrentListView() {
        xqa xqaVar;
        lra lraVar = this.n0[0];
        int i = lraVar.F;
        if (i == 13) {
            return this.a0.getCurrentListView();
        }
        if (i == 14) {
            return this.b0.getCurrentListView();
        }
        if (i == 12 && (xqaVar = this.W) != null) {
            return xqaVar.a.A0;
        }
        return lraVar.h;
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

    public hb9 getSearchOptionsItem() {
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
        qpa qpaVar = this.c0;
        if (qpaVar != null && currentTabId == 8) {
            int currentAlbumId = qpaVar.getCurrentAlbumId();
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
            lra[] lraVarArr = this.n0;
            if (i < lraVarArr.length) {
                lra lraVar = lraVarArr[i];
                if (lraVar != null) {
                    f = ((1.0f - Math.abs(lraVar.getTranslationX() / getWidth())) * lraVar.F) + f;
                }
                i++;
            } else {
                return f;
            }
        }
    }

    public ArrayList<izb> getThemeDescriptions() {
        ArrayList<izb> arrayList = new ArrayList<>();
        arrayList.add(new izb(this.D0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.t6));
        int i = eyb.t8;
        arrayList.add(new izb(this.o0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i));
        t7 t7Var = this.x0;
        if (t7Var != null) {
            arrayList.add(new izb(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i));
        }
        t7 t7Var2 = this.w0;
        if (t7Var2 != null) {
            arrayList.add(new izb(t7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i));
        }
        Drawable[] drawableArr = {this.G0};
        int i2 = eyb.s8;
        ImageView imageView = this.F0;
        arrayList.add(new izb(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (hzb) null, i2));
        arrayList.add(new izb(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i));
        arrayList.add(new izb(this.E0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.X5));
        arrayList.add(new izb(this.L0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (hzb) null, eyb.pi));
        mqa mqaVar = this.L0;
        arrayList.add(new izb(mqaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (hzb) null, eyb.oi));
        arrayList.add(new izb(mqaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (hzb) null, eyb.ni));
        arrayList.add(new izb(mqaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (hzb) null, eyb.qi));
        iqa iqaVar = this.U0;
        if (iqaVar != null) {
            arrayList.add(new izb(iqaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (hzb) null, eyb.p7));
            arrayList.add(new izb(iqaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (hzb) null, eyb.o7));
            arrayList.add(new izb(iqaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (hzb) null, eyb.s7));
            arrayList.add(new izb(iqaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (hzb) null, eyb.u7));
        }
        final int i3 = 0;
        while (true) {
            lra[] lraVarArr = this.n0;
            if (i3 < lraVarArr.length) {
                hzb hzbVar = new hzb() {
                    @Override
                    public final void b() {
                        lra[] lraVarArr2 = rsa.this.n0;
                        int i4 = i3;
                        upa upaVar = lraVarArr2[i4].h;
                        if (upaVar != null) {
                            int childCount = upaVar.getChildCount();
                            for (int i5 = 0; i5 < childCount; i5++) {
                                View childAt = lraVarArr2[i4].h.getChildAt(i5);
                                if (childAt instanceof vsa) {
                                    vsa vsaVar = (vsa) childAt;
                                    for (int i6 = 0; i6 < 6; i6++) {
                                        vsaVar.a[i6].e.invalidate();
                                    }
                                } else if (childAt instanceof h49) {
                                    ((h49) childAt).A(0);
                                } else if (childAt instanceof clc) {
                                    ((clc) childAt).i(0);
                                }
                            }
                        }
                    }

                    @Override
                    public final void a(float f) {
                    }
                };
                arrayList.add(new izb(lraVarArr[i3].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.m8));
                arrayList.add(new izb(lraVarArr[i3].h, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.c6));
                arrayList.add(new izb(lraVarArr[i3].w, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.W6));
                int i4 = eyb.b6;
                arrayList.add(new izb(lraVarArr[i3].h, 0, new Class[]{nh6.class}, new String[]{"progressBar"}, (Drawable[]) null, (hzb) null, i4));
                arrayList.add(new izb(lraVarArr[i3].h, 0, new Class[]{clc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, hzbVar, eyb.h6));
                arrayList.add(new izb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, hzbVar, eyb.I7));
                arrayList.add(new izb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, hzbVar, eyb.J7));
                arrayList.add(new izb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, hzbVar, eyb.K7));
                arrayList.add(new izb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, hzbVar, eyb.L7));
                arrayList.add(new izb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, hzbVar, eyb.M7));
                arrayList.add(new izb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, hzbVar, eyb.N7));
                arrayList.add(new izb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, hzbVar, eyb.O7));
                int i5 = eyb.c7;
                arrayList.add(new izb(lraVarArr[i3].h, 8192, new Class[]{joa.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, i5));
                int i6 = eyb.e7;
                arrayList.add(new izb(lraVarArr[i3].h, 16384, new Class[]{joa.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, i6));
                arrayList.add(new izb(lraVarArr[i3].h, 8, new Class[]{joa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (hzb) null, eyb.ij));
                arrayList.add(new izb(lraVarArr[i3].h, 0, new Class[]{nh6.class}, new String[]{"progressBar"}, (Drawable[]) null, (hzb) null, i4));
                arrayList.add(new izb(lraVarArr[i3].h, 8192, new Class[]{foa.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, i5));
                arrayList.add(new izb(lraVarArr[i3].h, 16384, new Class[]{foa.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, i6));
                arrayList.add(new izb(lraVarArr[i3].h, 8192, new Class[]{moa.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, i5));
                arrayList.add(new izb(lraVarArr[i3].h, 16384, new Class[]{moa.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, i6));
                arrayList.add(new izb(lraVarArr[i3].h, 8192, new Class[]{vsa.class}, (Paint) null, (Drawable[]) null, hzbVar, i5));
                arrayList.add(new izb(lraVarArr[i3].h, 16384, new Class[]{vsa.class}, (Paint) null, (Drawable[]) null, hzbVar, i6));
                arrayList.add(new izb(lraVarArr[i3].h, 0, new Class[]{mz2.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (hzb) null, eyb.ui));
                arrayList.add(new izb(lraVarArr[i3].h, 8192, new Class[]{mz2.class}, (Paint) null, (Drawable[]) null, hzbVar, i5));
                arrayList.add(new izb(lraVarArr[i3].h, 16384, new Class[]{mz2.class}, (Paint) null, (Drawable[]) null, hzbVar, i6));
                arrayList.add(new izb(lraVarArr[i3].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.B0}, (hzb) null, eyb.V6));
                arrayList.add(new izb(lraVarArr[i3].w.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.A6));
                arrayList.add(new izb(lraVarArr[i3].w.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.s6));
                i3++;
            } else {
                return arrayList;
            }
        }
    }

    public int getTopPanelShift() {
        return this.u2;
    }

    public final void h(pra praVar, e eVar, long j, int i) {
        String K;
        if (j > 0) {
            K = tlc.p(mj7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j)));
        } else {
            K = bf2.K(mj7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j)), false);
        }
        if (K == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        e37.u(sb, mj7.s1(eVar.getCurrentAccount()).P2, "/", K, "/a/");
        sb.append(i);
        String sb2 = sb.toString();
        praVar.e2(2131231765, new fq9(this, sb2, eVar, (byte) 23), ii6.M0(2131744348, null), false, true);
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

    public final void h1(jg9 jg9Var) {
        if (jg9Var instanceof lsa) {
            ArrayList arrayList = this.H0;
            ArrayList arrayList2 = this.I0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
        } else if (jg9Var == this.P) {
            ArrayList arrayList3 = this.J0;
            ArrayList arrayList4 = this.K0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
        } else {
            asa asaVar = this.Q;
            if (jg9Var == asaVar) {
                asaVar.r = null;
            }
        }
    }

    public final void i(pra praVar) {
        float f;
        final View[] viewArr = {praVar.e2(2131232448, new Runnable(this) {
            public final rsa b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                rsa rsaVar = this.b;
                switch (b) {
                    case 0:
                        rsaVar.T1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        rsaVar.U1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, ii6.M0(2131748368, null), false, false), praVar.e2(2131232449, new Runnable(this) {
            public final rsa b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                rsa rsaVar = this.b;
                switch (b) {
                    case 0:
                        rsaVar.T1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        rsaVar.U1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, ii6.M0(2131748367, null), false, false)};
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
        mpa mpaVar = this.b0;
        if (mpaVar != null && mpaVar.h()) {
            return mpaVar.g();
        }
        qpa qpaVar = this.c0;
        if (qpaVar != null && qpaVar.f) {
            if (!qpaVar.a()) {
                osa reorderingAlbumAdapter = getReorderingAlbumAdapter();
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
            lra[] lraVarArr = this.n0;
            if (i2 < lraVarArr.length) {
                upa upaVar = lraVarArr[i2].h;
                if (upaVar != null) {
                    int i3 = 0;
                    int i4 = 0;
                    for (int i5 = 0; i5 < upaVar.getChildCount(); i5++) {
                        View childAt = upaVar.getChildAt(i5);
                        if (childAt instanceof usa) {
                            usa usaVar = (usa) childAt;
                            int messageId = usaVar.getMessageId();
                            i4 = usaVar.getTop();
                            i3 = messageId;
                        }
                        if (childAt instanceof joa) {
                            joa joaVar = (joa) childAt;
                            int f1 = joaVar.getMessage().f1();
                            i4 = joaVar.getTop();
                            i3 = f1;
                        }
                        if (childAt instanceof foa) {
                            foa foaVar = (foa) childAt;
                            i3 = foaVar.getMessage().f1();
                            i4 = foaVar.getTop();
                        }
                        if (i3 != 0) {
                            break;
                        }
                    }
                    if (i3 != 0) {
                        int i6 = lraVarArr[i2].F;
                        int i7 = -1;
                        if (m0(i6)) {
                            osa A1 = A1(i6);
                            if (A1 != null && A1.s != null) {
                                int i8 = 0;
                                while (true) {
                                    if (i8 >= A1.s.i.size()) {
                                        break;
                                    } else if (i3 == ((bb7) A1.s.i.get(i8)).f1()) {
                                        i7 = i8;
                                        break;
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                            i = i7;
                        } else if (i6 >= 0) {
                            gsa[] gsaVarArr = this.w1;
                            if (i6 < gsaVarArr.length) {
                                int i9 = 0;
                                while (true) {
                                    if (i9 >= gsaVarArr[i6].a.size()) {
                                        break;
                                    } else if (i3 == ((bb7) gsaVarArr[i6].a.get(i9)).f1()) {
                                        i7 = i9;
                                        break;
                                    } else {
                                        i9++;
                                    }
                                }
                                i = gsaVarArr[i6].m + i7;
                            }
                        }
                        if (i7 >= 0) {
                            ((ob6) upaVar.getLayoutManager()).g1(i, (-lraVarArr[i2].h.getPaddingTop()) + i4);
                            if (this.r1) {
                                lra lraVar = lraVarArr[i2];
                                lraVar.r.g1(i, (-lraVar.h.getPaddingTop()) + i4);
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

    public final void j(upa upaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = upaVar.getChildCount();
        ro4 ro4Var = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = upaVar.getChildAt(i2);
            if (childAt instanceof ro4) {
                ro4Var = childAt;
            }
        }
        if (ro4Var != null) {
            upaVar.removeView(ro4Var);
        }
        getViewTreeObserver().addOnPreDrawListener(new rqa(this, upaVar, sparseBooleanArray, ro4Var, i));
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
        this.O0.addListener(new pqa(this, (byte) 0));
        this.O0.start();
    }

    public final void j1(int i) {
        mqa mqaVar;
        if (!this.R1 && (mqaVar = this.L0) != null) {
            mqaVar.h(null, i, mqaVar.Q.get(i));
        }
    }

    @Override
    public final void k(ki3 ki3Var) {
        int i;
        e eVar = this.y1;
        if (eVar != null && eVar.getMessagesController().O1().J(ki3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            qmb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
            Context context = eVar.getContext();
            long dialogId = ki3Var.getDialogId();
            kgb a = kgb.a((eg9) ki3Var.getParent());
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
        mqa mqaVar = this.L0;
        if (mqaVar != null) {
            if (x0(i)) {
                i2 = 8;
            } else {
                i2 = i;
            }
            mqaVar.j(f, i2);
        }
        qpa qpaVar = this.c0;
        if (qpaVar != null) {
            etc etcVar = qpaVar.b;
            if (x0(i)) {
                etcVar.h(f, x1(i));
            } else if (i == 8) {
                etcVar.h(f, 0);
            }
        }
    }

    @Override
    public final boolean l() {
        return false;
    }

    public boolean l0() {
        return !(this instanceof bl5);
    }

    public final void l1(ArrayList arrayList, TLRPC.ChatFull chatFull) {
        int i = 0;
        while (true) {
            lra[] lraVarArr = this.n0;
            if (i < lraVarArr.length) {
                lra lraVar = lraVarArr[i];
                if (lraVar.F != 7 || lraVar.h.getAdapter() == null || lraVarArr[i].h.getAdapter().b() == 0 || this.y1.getMessagesController().O1().j.size() <= 0) {
                    i++;
                } else {
                    return;
                }
            } else {
                if (this.G == 0) {
                    dra draVar = this.d0;
                    draVar.d = chatFull;
                    draVar.e = arrayList;
                }
                S1(true);
                for (int i2 = 0; i2 < lraVarArr.length; i2++) {
                    lra lraVar2 = lraVarArr[i2];
                    if (lraVar2.F == 7 && lraVar2.h.getAdapter() != null) {
                        bm.s2(lraVarArr[i2].h);
                    }
                }
                return;
            }
        }
    }

    public final void m(boolean z) {
        int i;
        hb9 hb9Var = this.v0;
        if (hb9Var != null && this.b2 != z) {
            this.b2 = z;
            if (!z && hb9Var.getAnimatedDrawable().b0 < 20) {
                hb9Var.getAnimatedDrawable().L(0);
            } else {
                eb9 animatedDrawable = hb9Var.getAnimatedDrawable();
                if (this.b2) {
                    i = 50;
                } else {
                    i = 100;
                }
                animatedDrawable.L(i);
            }
            hb9Var.getAnimatedDrawable().start();
        }
    }

    public final void m1(int i, int i2, int i3, int i4) {
        lra[] lraVarArr;
        boolean z;
        boolean z3;
        this.h2 = true;
        this.i2 = i;
        this.j2 = i2;
        this.k2 = i3;
        this.d2 = i4;
        p();
        mpa mpaVar = this.b0;
        if (mpaVar != null) {
            if (mpaVar.N != i2 || mpaVar.O != i3) {
                mpaVar.N = i2;
                mpaVar.O = i3;
                if (i2 == 0 && i3 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                mpaVar.setClipChildren(z);
                ds0 ds0Var = mpaVar.h;
                if (i2 == 0 && i3 == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ds0Var.setClipChildren(z3);
                mpaVar.q();
            }
            K1();
        }
        for (lra lraVar : this.n0) {
            if (lraVar != null) {
                lraVar.setClipChildren(false);
                M1(lraVar);
                setPageOverscan(lraVar.h);
                setPageOverscan(lraVar.n);
                int paddingTop = lraVar.h.getPaddingTop();
                upa upaVar = lraVar.h;
                int paddingLeft = upaVar.getPaddingLeft();
                upa upaVar2 = lraVar.h;
                int V = V(lraVar.F);
                upaVar2.i3 = V;
                int paddingRight = lraVar.h.getPaddingRight();
                upa upaVar3 = lraVar.h;
                int U = U(w0());
                upaVar3.j3 = U;
                upaVar.setPadding(paddingLeft, V, paddingRight, U);
                int paddingTop2 = paddingTop - lraVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    bm.K(lraVar.h, new toa(lraVar, paddingTop2, (byte) 1));
                }
                lraVar.w.setPadding(0, i, 0, i4);
                xqa xqaVar = this.W;
                if (xqaVar != null && xqaVar.getParent() == lraVar) {
                    o1(bm.M(56.0f) + i, xqaVar);
                }
                lpa lpaVar = this.a0;
                if (lpaVar != null && lpaVar.getParent() == lraVar) {
                    o1(i, lpaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    public final void n(int i) {
        int i2;
        lra R = R(this.s1);
        this.s = -1;
        if (R != null) {
            R.h.H0();
            this.t1 = i;
            R.n.setVisibility(0);
            boolean m0 = m0(this.s1);
            kra kraVar = R.n;
            if (m0) {
                kraVar.setAdapter(B1(this.s1));
            } else {
                kraVar.setAdapter(this.L);
            }
            kra kraVar2 = R.n;
            int paddingLeft = kraVar2.getPaddingLeft();
            kra kraVar3 = R.n;
            int V = V(R.F);
            kraVar3.i3 = V;
            int paddingRight = R.n.getPaddingRight();
            kra kraVar4 = R.n;
            int U = U(w0());
            kraVar4.j3 = U;
            kraVar2.setPadding(paddingLeft, V, paddingRight, U);
            R.r.x1(i);
            R.n.d0();
            int i3 = 0;
            while (true) {
                lra[] lraVarArr = this.n0;
                if (i3 >= lraVarArr.length) {
                    break;
                }
                lra lraVar = lraVarArr[i3];
                if (lraVar != null && ((i2 = lraVar.F) == 0 || m0(i2))) {
                    bm.Y3(lraVarArr[i3].h);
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
            ofFloat.addUpdateListener(new lqa(this, R, (byte) 1));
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
        cva cvaVar = this.I;
        if (cvaVar != null) {
            cvaVar.Y(i, z);
        }
    }

    public final boolean o0() {
        TLRPC.User X1;
        long j = this.m1;
        if (j > 0 && (X1 = mj7.s1(this.y1.getCurrentAccount()).X1(Long.valueOf(j))) != null && X1.bot) {
            return true;
        }
        return false;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i = 0;
        while (true) {
            lra[] lraVarArr = this.n0;
            if (i < lraVarArr.length) {
                upa upaVar = lraVarArr[i].h;
                if (upaVar != null) {
                    upaVar.getViewTreeObserver().addOnPreDrawListener(new sqa(this, i, (byte) 0));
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
        rsa rsaVar;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        fra fraVar = this.G1;
        if (fraVar.d() != null) {
            i3 = fraVar.d().getHeight();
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
                if (childAt instanceof lra) {
                    rsaVar = this;
                    i4 = i;
                    rsaVar.measureChildWithMargins(childAt, i4, 0, View.MeasureSpec.makeMeasureSpec(i3, 1073741824), 0);
                    upa upaVar = ((lra) childAt).h;
                    upaVar.setPadding(0, upaVar.g3, 0, upaVar.h3);
                } else {
                    rsaVar = this;
                    i4 = i;
                    i5 = i2;
                    rsaVar.measureChildWithMargins(childAt, i4, 0, i5, 0);
                    i6++;
                    this = rsaVar;
                    i = i4;
                    i2 = i5;
                }
            } else {
                rsaVar = this;
                i4 = i;
            }
            i5 = i2;
            i6++;
            this = rsaVar;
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
                    vm5 vm5Var = this.H1;
                    if (vm5Var != null) {
                        vm5Var.f(true);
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
                    lra[] lraVarArr = this.n0;
                    if (z4 && (!this.k1 ? x < 0 : x > 0)) {
                        if (x < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!f1(motionEvent, z)) {
                            this.B1 = true;
                            this.A1 = false;
                            lraVarArr[0].setTranslationX(0.0f);
                            lra lraVar = lraVarArr[1];
                            if (this.k1) {
                                i2 = lraVarArr[0].getMeasuredWidth();
                            } else {
                                i2 = -lraVarArr[0].getMeasuredWidth();
                            }
                            lraVar.setTranslationX(i2);
                            k1(0.0f, lraVarArr[1].F);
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
                        lraVarArr[0].setTranslationX(x);
                        if (this.k1) {
                            lraVarArr[1].setTranslationX(lraVarArr[0].getMeasuredWidth() + x);
                        } else {
                            lraVarArr[1].setTranslationX(x - lraVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / lraVarArr[0].getMeasuredWidth();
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
                        k1(abs2, lraVarArr[1].F);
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
            cva cvaVar = this.I;
            if (cvaVar != null) {
                if (z) {
                    R1();
                    cvaVar.f0();
                } else {
                    cvaVar.L();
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
            this.T1.addListener(new iaa((byte) 2, this, z));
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
            TLRPC.User X1 = mj7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j));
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
            lra[] lraVarArr = this.n0;
            if (i >= lraVarArr.length) {
                return false;
            }
            lra lraVar = lraVarArr[i];
            if (lraVar != null) {
                upa upaVar = lraVar.h;
                if (upaVar == null || !upaVar.f0()) {
                    kra kraVar = lraVarArr[i].n;
                    if (kraVar != null && kraVar.f0()) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rsa.r1(int, boolean):void");
    }

    public boolean s() {
        return !(this instanceof bl5);
    }

    public final boolean s0() {
        mpa mpaVar = this.b0;
        if (mpaVar == null || !mpaVar.h()) {
            qpa qpaVar = this.c0;
            if (qpaVar != null && qpaVar.f) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void s1(int i) {
        int x1 = x1(getClosestTab());
        qpa qpaVar = this.c0;
        if (x1 != i) {
            if (qpaVar != null) {
                qpaVar.b.f(i, qpaVar.d.i(i));
                return;
            }
            return;
        }
        qpaVar.setReorderingAlbums(true);
        qsa y1 = y1(i);
        psa psaVar = y1.c;
        lra R = R(y1.a);
        if (R == null) {
            return;
        }
        upa upaVar = R.h;
        for (int i2 = 0; i2 < upaVar.getChildCount(); i2++) {
            View childAt = upaVar.getChildAt(i2);
            if (childAt instanceof usa) {
                ((usa) childAt).l(true, true);
            }
        }
        if (psaVar != null) {
            if (!psaVar.y) {
                psaVar.y = true;
            }
            this.N1 = psaVar.P();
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
                    gsa[] gsaVarArr = this.w1;
                    if (i2 >= gsaVarArr.length) {
                        break;
                    }
                    if (gsaVarArr[i2].b[1].size() == 0) {
                        gsa gsaVar = gsaVarArr[i2];
                        gsaVar.j[1] = this.g1.migrated_from_max_id;
                        gsaVar.i[1] = false;
                    }
                    i2++;
                }
            }
        }
        TLRPC.ChatFull chatFull3 = this.g1;
        if (chatFull3 != null && z != chatFull3.stories_pinned_available) {
            mqa mqaVar = this.L0;
            if (mqaVar != null) {
                if (n0()) {
                    i = 9;
                } else {
                    i = 8;
                }
                mqaVar.setInitialTabId(i);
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

    public void setForwardRestrictedHint(vm5 vm5Var) {
        this.H1 = vm5Var;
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
            lra[] lraVarArr = this.n0;
            if (i6 >= lraVarArr.length) {
                break;
            }
            lraVarArr[i6].setTranslationY(this.Q1);
            i6++;
        }
        rm3 rm3Var = this.S0;
        if (rm3Var != null) {
            if (rm3Var != null) {
                rm3Var.setTranslationY(this.Q1);
            }
        } else {
            iqa iqaVar = this.U0;
            if (iqaVar != null) {
                iqaVar.setTranslationY(bm.M(48.0f) + i2);
            }
        }
        this.R0 = i2;
        lm1 lm1Var = this.N0;
        if (lm1Var.getTag() == null) {
            i5 = -bm.M(48.0f);
        }
        lm1Var.setTranslationY(i5 + this.R0);
    }

    public void setPagesBackground(qra qraVar) {
        lra[] lraVarArr;
        this.e2 = qraVar;
        for (lra lraVar : this.n0) {
            if (lraVar != null) {
                M1(lraVar);
                lraVar.invalidate();
            }
        }
    }

    public void setPagesGlassEngine(m45 m45Var) {
        lra[] lraVarArr;
        this.m2 = m45Var;
        mpa mpaVar = this.b0;
        if (mpaVar != null) {
            mpaVar.setGlassEngine(m45Var);
        }
        for (lra lraVar : this.n0) {
            if (lraVar != null) {
                lraVar.h.setCaptureSectionsDecoratorAllowed(true);
                m45Var.b(lraVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.d2 != i) {
            this.d2 = i;
            lra[] lraVarArr = this.n0;
            if (lraVarArr != null) {
                for (lra lraVar : lraVarArr) {
                    if (lraVar != null) {
                        upa upaVar = lraVar.h;
                        int paddingLeft = upaVar.getPaddingLeft();
                        upa upaVar2 = lraVar.h;
                        int i2 = upaVar2.g3;
                        int paddingRight = upaVar2.getPaddingRight();
                        upa upaVar3 = lraVar.h;
                        int U = U(w0());
                        upaVar3.j3 = U;
                        upaVar.setPadding(paddingLeft, i2, paddingRight, U);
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
                lra[] lraVarArr = this.n0;
                if (i < lraVarArr.length) {
                    I1(lraVarArr[i], true);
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
            lra[] lraVarArr = this.n0;
            if (i3 >= lraVarArr.length) {
                break;
            }
            gqa gqaVar = lraVarArr[i3].w;
            int measuredHeight = getMeasuredHeight();
            lra lraVar = lraVarArr[i3];
            gqa gqaVar2 = lraVar.w;
            int i4 = lraVar.F;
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
            if (gqaVar2.a.getMeasuredHeight() > 0) {
                M = gqaVar2.a.getMeasuredHeight();
            } else {
                if (z) {
                    f = 160.0f;
                } else {
                    f = 96.0f;
                }
                M = bm.M(f);
            }
            float f2 = (-(measuredHeight - Math.max(i, bm.M(30.0f) + (((M3 << 1) + M) - (gqaVar2.getPaddingTop() - gqaVar2.getPaddingBottom()))))) / 2.0f;
            gqaVar.setTranslationY(f2);
            lraVarArr[i3].s.setTranslationY(-f2);
            i3++;
        }
        lpa lpaVar = this.a0;
        if (lpaVar != null) {
            lpaVar.setVisibleHeight(i);
        }
        mpa mpaVar = this.b0;
        if (mpaVar != null) {
            mpaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        lra lraVar;
        lra[] lraVarArr = this.n0;
        if (lraVarArr != null && (lraVar = lraVarArr[0]) != null) {
            boolean m0 = m0(lraVar.F);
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
        lra[] lraVarArr;
        lra lraVar;
        if (!this.r1) {
            int i = 0;
            while (true) {
                lraVarArr = this.n0;
                if (i < lraVarArr.length) {
                    int i2 = lraVarArr[i].F;
                    if (i2 == 0 || m0(i2)) {
                        break;
                    }
                    i++;
                } else {
                    lraVar = null;
                    break;
                }
            }
            lraVar = lraVarArr[i];
            if (lraVar != null) {
                int i3 = lraVar.F;
                this.s1 = i3;
                boolean m0 = m0(i3);
                int[] iArr = this.p1;
                int T = T(m0 ? 1 : 0, iArr[m0 ? 1 : 0], z);
                this.t1 = T;
                if (T != iArr[m0 ? 1 : 0]) {
                    if (!this.n1 || !m0(this.s1)) {
                        lraVar.n.setVisibility(0);
                        boolean m02 = m0(this.s1);
                        kra kraVar = lraVar.n;
                        if (m02) {
                            kraVar.setAdapter(B1(this.s1));
                        } else {
                            kraVar.setAdapter(this.L);
                        }
                        kra kraVar2 = lraVar.n;
                        kraVar2.setPadding(kraVar2.getPaddingLeft(), V(this.s1), lraVar.n.getPaddingRight(), U(w0()));
                        lraVar.r.x1(T);
                        lraVar.n.d0();
                        lraVar.r.O = new kqa(this, lraVar, (byte) 0);
                        bm.Y3(lraVar.h);
                        this.r1 = true;
                        if (this.s1 == 0) {
                            this.w1[0].g(true);
                        }
                        this.q1 = 0.0f;
                        if (this.s >= 0) {
                            for (lra lraVar2 : lraVarArr) {
                                if (lraVar2.F == this.s1) {
                                    lraVar2.r.g1(this.s, this.w - lraVar2.n.getPaddingTop());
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
        lra lraVar;
        lra[] lraVarArr = this.n0;
        if (lraVarArr != null && (lraVar = lraVarArr[0]) != null && (!this.n1 || !m0(lraVar.F))) {
            boolean m0 = m0(lraVarArr[0].F);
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
            lra[] lraVarArr = this.n0;
            if (i < lraVarArr.length) {
                int childCount = lraVarArr[i].h.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = lraVarArr[i].h.getChildAt(i2);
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
        lra[] lraVarArr;
        try {
            this.J1.a(e0(eyb.X5));
            pe0 pe0Var = this.G0;
            if (pe0Var != null) {
                pe0Var.a(e0(eyb.s8));
            }
            NumberTextView numberTextView = this.D0;
            if (numberTextView != null) {
                numberTextView.setTextColor(e0(eyb.s8));
            }
            G1();
            invalidate();
            for (lra lraVar : this.n0) {
                if (lraVar != null && lraVar.M) {
                    lraVar.invalidate();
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
        qsa y1 = y1(x1(getClosestTab()));
        psa psaVar = y1.c;
        if (psaVar != null && psaVar.s != null) {
            ArrayList P = psaVar.P();
            ArrayList arrayList = this.N1;
            if (arrayList != null && !arrayList.equals(P)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z) {
                if (this.N1 == null || z3) {
                    psaVar.s.C(P, true);
                }
            } else if (z3) {
                psaVar.s.C(this.N1, false);
                psaVar.f();
            }
        }
        this.N1 = null;
        qpa qpaVar = this.c0;
        if (z) {
            qpaVar.setReorderingAlbums(false);
        } else {
            qpaVar.d(false, false);
        }
        lra R = R(y1.a);
        if (R != null) {
            upa upaVar = R.h;
            for (int i = 0; i < upaVar.getChildCount(); i++) {
                View childAt = upaVar.getChildAt(i);
                if (childAt instanceof usa) {
                    ((usa) childAt).l(false, true);
                }
            }
        }
        if (psaVar != null && psaVar.y) {
            psaVar.y = false;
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
        lra lraVar;
        lra lraVar2;
        int measuredWidth2;
        lra lraVar3;
        lra lraVar4;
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
                lra[] lraVarArr = this.n0;
                float x = lraVarArr[0].getX();
                this.i1 = new AnimatorSet();
                if (Math.abs(x) < lraVarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                this.l1 = z;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new eaa(this, (byte) 8));
                boolean z4 = this.l1;
                Property property = View.TRANSLATION_X;
                if (z4) {
                    measuredWidth = Math.abs(x);
                    boolean z5 = this.k1;
                    AnimatorSet animatorSet = this.i1;
                    if (z5) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(lraVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(lraVarArr[1], property, lraVar4.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(lraVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(lraVarArr[1], property, -lraVar3.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = lraVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z6 = this.k1;
                    AnimatorSet animatorSet2 = this.i1;
                    if (z6) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(lraVarArr[0], property, -lraVar2.getMeasuredWidth()), ObjectAnimator.ofFloat(lraVarArr[1], property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(lraVarArr[0], property, lraVar.getMeasuredWidth()), ObjectAnimator.ofFloat(lraVarArr[1], property, 0.0f), ofFloat);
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
                this.i1.addListener(new pqa(this, (byte) 1));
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
        lra[] lraVarArr;
        eg9 eg9Var;
        lpa lpaVar;
        xqa xqaVar;
        mpa mpaVar;
        View[] viewPages;
        for (lra lraVar : this.n0) {
            if (lraVar != null && lraVar.getVisibility() == 0) {
                if (lraVar.P != null) {
                    RectF rectF2 = this.o2;
                    if (itc.c(lraVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        lraVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (lraVar.F == 14 && (mpaVar = this.b0) != null && mpaVar.getParent() == lraVar) {
                    for (View view : mpaVar.h.getViewPages()) {
                        if ((view instanceof g39) && view.getVisibility() == 0) {
                            za zaVar = ((g39) view).f;
                            em0.a(zaVar, canvas, rectF, zaVar, viewGroup);
                        }
                    }
                } else {
                    if (lraVar.F == 12 && (xqaVar = this.W) != null && xqaVar.getParent() == lraVar) {
                        eg9Var = xqaVar.a.A0;
                    } else if (lraVar.F == 13 && (lpaVar = this.a0) != null && lpaVar.getParent() == lraVar) {
                        eg9Var = lpaVar.getCurrentListView();
                    } else {
                        eg9Var = lraVar.h;
                    }
                    if (eg9Var != null && eg9Var.getVisibility() == 0) {
                        em0.a(eg9Var, canvas, rectF, eg9Var, viewGroup);
                    }
                }
            }
        }
    }

    public final int x1(int i) {
        qsa z1 = z1(i);
        if (z1 == null) {
            return -1;
        }
        return z1.b;
    }

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rsa.y():void");
    }

    public final boolean y0() {
        if (!q() || ((getClosestTab() != 8 && getClosestTab() != 13 && !x0(getClosestTab())) || !this.F1)) {
            mpa mpaVar = this.b0;
            if (mpaVar == null || !mpaVar.h()) {
                qpa qpaVar = this.c0;
                if ((qpaVar == null || !qpaVar.f) && !this.r1 && !this.j1) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final qsa y1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.r2;
        qsa qsaVar = (qsa) hashMap.get(valueOf);
        if (qsaVar == null) {
            qsa qsaVar2 = new qsa(this, getContext(), i);
            hashMap.put(Integer.valueOf(i), qsaVar2);
            this.s2.put(Integer.valueOf(qsaVar2.a), Integer.valueOf(i));
            return qsaVar2;
        }
        return qsaVar;
    }

    public final void z() {
        mqa mqaVar = this.L0;
        if (!mqaVar.e(mqaVar.getCurrentTabId())) {
            int firstTabId = mqaVar.getFirstTabId();
            mqaVar.setInitialTabId(firstTabId);
            this.n0[0].F = firstTabId;
            E1(false);
        }
    }

    public final void z0(int i, int i2, int i3, boolean z) {
        gsa[] gsaVarArr = this.w1;
        gsaVarArr[i].a.clear();
        gsaVarArr[i].b[0].clear();
        gsaVarArr[i].b[1].clear();
        gsa gsaVar = gsaVarArr[i];
        gsaVar.j[0] = i2;
        gsaVar.i[0] = false;
        gsaVar.l = false;
        gsaVar.m = i3;
        gsaVar.n = (gsaVar.e() - i3) - 1;
        gsa gsaVar2 = gsaVarArr[i];
        if (gsaVar2.n < 0) {
            gsaVar2.n = 0;
        }
        gsaVar2.k = i2;
        gsaVar2.o = true;
        gsaVar2.g = false;
        gsaVar2.p++;
        lra R = R(i);
        if (R != null && R.h.getAdapter() != null) {
            R.h.getAdapter().f();
        }
        if (z) {
            int i4 = 0;
            while (true) {
                lra[] lraVarArr = this.n0;
                if (i4 < lraVarArr.length) {
                    lra lraVar = lraVarArr[i4];
                    if (lraVar.F == i) {
                        lraVar.x.g1(Math.min(gsaVarArr[i].e() - 1, gsaVarArr[i].m), 0);
                    }
                    i4++;
                } else {
                    return;
                }
            }
        }
    }

    public final qsa z1(int i) {
        Integer num = (Integer) this.s2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (qsa) this.r2.get(num);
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
