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
public abstract class qsa extends FrameLayout implements vxb, nv7, gi3, xf9 {
    public byte A0;
    public boolean A1;
    public final Drawable B0;
    public boolean B1;
    public boolean C0;
    public int C1;
    public final NumberTextView D0;
    public int D1;
    public final qo4 E;
    public final LinearLayout E0;
    public VelocityTracker E1;
    public final boolean F;
    public final ImageView F0;
    public boolean F1;
    public final long G;
    public final pe0 G0;
    public final era G1;
    public final a H;
    public final ArrayList H0;
    public um5 H1;
    public final bva I;
    public final ArrayList I0;
    public final yxb I1;
    public final iva J;
    public final ArrayList J0;
    public final i55 J1;
    public final vqa K;
    public final ArrayList K0;
    public final o9d K1;
    public final ksa L;
    public final lqa L0;
    public boolean L1;
    public final esa M;
    public final iqa M0;
    public final qo M1;
    public final dsa N;
    public final lm1 N0;
    public ArrayList N1;
    public final dsa O;
    public AnimatorSet O0;
    public iy8 O1;
    public final dsa P;
    public final ooa P0;
    public final eva P1;
    public final zra Q;
    public final ArrayList Q0;
    public int Q1;
    public final fra R;
    public float R0;
    public boolean R1;
    public final dra S;
    public final rm3 S0;
    public int S1;
    public final bra T;
    public final FrameLayout T0;
    public AnimatorSet T1;
    public final bsa U;
    public final hqa U0;
    public final SparseArray U1;
    public final csa V;
    public final int V0;
    public long V1;
    public final wqa W;
    public final Paint W0;
    public boolean W1;
    public boolean X0;
    public int X1;
    public boolean Y0;
    public final sqa Y1;
    public xd9 Z0;
    public ufb Z1;
    public boolean a;
    public final kpa a0;
    public final int[] a1;
    public float a2;
    public boolean b;
    public final lpa b0;
    public int b1;
    public boolean b2;
    public boolean c;
    public final ppa c0;
    public final SparseArray[] c1;
    public SpannableStringBuilder c2;
    public boolean d;
    public final cra d0;
    public int d1;
    public int d2;
    public int e;
    public final y06 e0;
    public boolean e1;
    public pra e2;
    public int f;
    public final yqa f0;
    public long f1;
    public tm0 f2;
    public final nsa g0;
    public TLRPC.ChatFull g1;
    public qz8 g2;
    public float h;
    public final jpa h0;
    public TLRPC.UserFull h1;
    public boolean h2;
    public final nsa i0;
    public AnimatorSet i1;
    public int i2;
    public final lra j0;
    public boolean j1;
    public int j2;
    public final lra k0;
    public boolean k1;
    public int k2;
    public final lra l0;
    public boolean l1;
    public int l2;
    public final ira m0;
    public final long m1;
    public l45 m2;
    public float n;
    public final kra[] n0;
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
    public final vpa u1;
    public int u2;
    public final gb9 v0;
    public float v1;
    public boolean v2;
    public int w;
    public final t7 w0;
    public final fsa[] w1;
    public int w2;
    public int x;
    public final t7 x0;
    public final isa x1;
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

    public qsa(android.content.Context r40, long r41, defpackage.isa r43, int r44, java.util.ArrayList r45, org.telegram.tgnet.TLRPC.ChatFull r46, org.telegram.tgnet.TLRPC.UserFull r47, int r48, int r49, org.telegram.ui.ActionBar.e r50, defpackage.era r51, int r52, defpackage.yxb r53, defpackage.tm0 r54) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qsa.<init>(android.content.Context, long, isa, int, java.util.ArrayList, org.telegram.tgnet.TLRPC$ChatFull, org.telegram.tgnet.TLRPC$UserFull, int, int, org.telegram.ui.ActionBar.e, era, int, yxb, tm0):void");
    }

    public static wi H(int i, long j, yxb yxbVar, Context context) {
        wi wiVar = new wi(context, yxbVar);
        ImageView imageView = (ImageView) wiVar.d;
        TextView textView = (TextView) wiVar.c;
        if (i == 0) {
            if (si3.B(j)) {
                textView.setText(hi6.M0(2131747842, null));
                return wiVar;
            }
            textView.setText(hi6.M0(2131747844, null));
            return wiVar;
        } else if (i == 1) {
            if (si3.B(j)) {
                textView.setText(hi6.M0(2131747803, null));
                return wiVar;
            }
            textView.setText(hi6.M0(2131747804, null));
            return wiVar;
        } else if (i == 2) {
            if (si3.B(j)) {
                textView.setText(hi6.M0(2131747798, null));
                return wiVar;
            }
            textView.setText(hi6.M0(2131747799, null));
            return wiVar;
        } else if (i == 3) {
            if (si3.B(j)) {
                textView.setText(hi6.M0(2131747800, null));
                return wiVar;
            }
            textView.setText(hi6.M0(2131747801, null));
            return wiVar;
        } else if (i == 4) {
            if (si3.B(j)) {
                textView.setText(hi6.M0(2131747805, null));
                return wiVar;
            }
            textView.setText(hi6.M0(2131747806, null));
            return wiVar;
        } else if (i == 5) {
            if (si3.B(j)) {
                textView.setText(hi6.M0(2131747802, null));
                return wiVar;
            }
            textView.setText(hi6.M0(2131747854, null));
            return wiVar;
        } else if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(hi6.M0(2131747852, null));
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
        if (view instanceof tsa) {
            return ((tsa) view).getMessageId();
        }
        if (view instanceof ioa) {
            return ((ioa) view).getMessage().f1();
        }
        if (view instanceof eoa) {
            return ((eoa) view).getMessage().f1();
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

    public static bgb b(qsa qsaVar) {
        return qsaVar.getStoriesController();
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

    private nsa getReorderingAlbumAdapter() {
        return y1(x1(getClosestTab())).c;
    }

    public bgb getStoriesController() {
        return lj7.s1(this.y1.getCurrentAccount()).O1();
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

    public static void q1(kra kraVar, fsa[] fsaVarArr, boolean z) {
        ty9 ty9Var;
        if (z) {
            if (goa.r1 > 0 && kraVar.G == null && !kraVar.I && kraVar.h.getFastScroll() != null && kraVar.h.getFastScroll().b0 && kraVar.h.getFastScroll().getVisibility() == 0 && fsaVarArr[0].e() >= 50) {
                int i = goa.r1;
                int i2 = i - 1;
                if (i != i2) {
                    goa.r1 = i2;
                    org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", goa.r1).apply();
                }
                kraVar.I = true;
                Context context = kraVar.getContext();
                j09 j09Var = new j09(context, (byte) 7);
                TextView textView = new TextView(context);
                io4.u(14.0f, 2131745042, 1, textView, null);
                textView.setMaxLines(3);
                int i3 = cyb.ag;
                ezb.X(textView, i3, null);
                int M = bm.M(6.0f);
                int i4 = cyb.bg;
                ShapeDrawable Y = cyb.Y(M, cyb.v0(null, i4, false));
                azb M2 = ezb.M(i4);
                j09Var.setBackground(Y);
                ezb.j(j09Var, Y, M2, null, null);
                j09Var.addView(textView, h3f.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
                ?? view = new View(context);
                view.a = new Random();
                Paint paint = new Paint(1);
                view.b = paint;
                Paint paint2 = new Paint(1);
                view.c = paint2;
                view.f = 1.0f;
                view.h = 0.0f;
                paint.setColor(hp2.o(cyb.v0(null, i3, false), 76));
                paint2.setColor(cyb.v0(null, i3, false));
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
                j09Var.addView((View) view, h3f.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                kraVar.G = j09Var;
                kraVar.addView(j09Var, h3f.c(-2.0f, -2));
                kraVar.G.setAlpha(0.0f);
                kraVar.G.setScaleX(0.8f);
                kraVar.G.setScaleY(0.8f);
                kraVar.G.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                kraVar.invalidate();
                ty9 ty9Var2 = new ty9(kraVar, j09Var, (byte) 27);
                kraVar.H = ty9Var2;
                bm.g3(ty9Var2, 4000L);
            }
        } else if (kraVar.G != null && (ty9Var = kraVar.H) != null) {
            bm.r(ty9Var);
            kraVar.H.run();
            kraVar.H = null;
            kraVar.G = null;
        }
    }

    public void setHeaderEnabled(boolean z) {
        bva bvaVar = this.I;
        if (bvaVar != null) {
            bvaVar.setEnabled(z);
        } else {
            this.H.setEnabled(z);
        }
    }

    private void setPageOverscan(jra jraVar) {
        if (this.h2 && jraVar != null) {
            jraVar.k3 = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) jraVar.getLayoutParams();
            if (marginLayoutParams != null) {
                int i = marginLayoutParams.topMargin;
                int i2 = -this.j2;
                if (i != i2 || marginLayoutParams.bottomMargin != (-this.k2)) {
                    marginLayoutParams.topMargin = i2;
                    marginLayoutParams.bottomMargin = -this.k2;
                    jraVar.setLayoutParams(marginLayoutParams);
                }
            }
        }
    }

    public void setReorderSaveShown(boolean z) {
        float f;
        float f2;
        eva evaVar = this.P1;
        if (evaVar != null) {
            evaVar.c(z, true);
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
        scaleX.scaleY(f3).withEndAction(new zoa(this, z, (byte) 1)).start();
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

    public final void A(defpackage.kra r35, defpackage.dg9 r36, defpackage.nb6 r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qsa.A(kra, dg9, nb6):void");
    }

    public final void A0(String str) {
        getStoriesController().q(this.m1, str, new hpa(this, (byte) 0));
    }

    public final nsa A1(int i) {
        psa z1;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qsa.B(android.view.MotionEvent):boolean");
    }

    public final void B0(TL_stories.StoryItem storyItem, vfb vfbVar) {
        getStoriesController().b(vfbVar.a, this.m1, storyItem);
        bm.g3(new ty9(this, vfbVar, (byte) 29), 100L);
    }

    public final nsa B1(int i) {
        psa z1;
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
                ((iva) t7Var).Y(z5, z);
            }
            iva ivaVar = this.J;
            if (ivaVar != null) {
                if (z4 && s() && !n0() && h0(closestTab)) {
                    z6 = true;
                }
                ivaVar.Y(z6, z3);
            }
        }
    }

    public final void C0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.m1, str, new to9(this, storyItem, (byte) 9));
    }

    public final int C1(ig9 ig9Var) {
        if (ig9Var == this.f0) {
            return 8;
        }
        if (ig9Var == this.h0) {
            return 9;
        }
        for (psa psaVar : this.r2.values()) {
            if (psaVar.c == ig9Var) {
                return psaVar.a;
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
        kra[] kraVarArr = this.n0;
        kra kraVar = kraVarArr[0];
        if (kraVar != null && kraVarArr[1] != null) {
            float f2 = 0.0f;
            ppa ppaVar = this.c0;
            if (ppaVar != null) {
                if (m0(kraVar.F) && kraVarArr[0].F != 9) {
                    c = 1;
                } else {
                    c = 0;
                }
                if (kraVarArr[1].getVisibility() == 0) {
                    if (m0(kraVarArr[1].F) && kraVarArr[1].F != 9) {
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
                        measuredWidth = kraVarArr[0].getMeasuredWidth();
                        abs = 0.0f;
                    }
                    ppaVar.setTranslationX(measuredWidth);
                } else {
                    ppaVar.setTranslationX(kraVarArr[c ^ 1].getTranslationX());
                    abs = 1.0f - (Math.abs(ppaVar.getTranslationX()) / ppaVar.getMeasuredWidth());
                }
                float f3 = 0.0f;
                for (int i = 0; i < kraVarArr.length; i++) {
                    if (kraVarArr[i].getVisibility() == 0) {
                        tpa tpaVar = kraVarArr[i].h;
                        if (tpaVar.getChildCount() == 0) {
                            childAt = null;
                        } else {
                            childAt = tpaVar.getChildAt(0);
                        }
                        if (childAt == null) {
                            T = -1;
                        } else {
                            T = RecyclerView.T(childAt);
                        }
                        if (T == 0) {
                            f = childAt.getY() - tpaVar.getPaddingTop();
                        } else if (tpaVar.getChildCount() == 0) {
                            f = 0.0f;
                        } else {
                            f = -bm.M(48.0f);
                        }
                        f3 += Utilities.l(1.0f - (kraVarArr[i].getTranslationX() / kraVarArr[i].getMeasuredWidth())) * f;
                    }
                }
                float l = Utilities.l(1.0f - ((-f3) / bm.O(48.0f)));
                float U1 = bm.U1(0.9f, 1.0f, l);
                ppaVar.setAlpha(l);
                ppaVar.setScaleX(U1);
                ppaVar.setScaleY(U1);
                ppaVar.setTranslationY(this.Q1 + f3);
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

    public final void D0(HashSet hashSet, TL_stories.StoryItem storyItem, s06 s06Var, vfb vfbVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(vfbVar.a));
        long j = this.m1;
        if (contains) {
            getStoriesController().b(vfbVar.a, j, storyItem);
            a0 = hi6.a0(null, null, 2131744291, vfbVar.b);
        } else {
            bgb storiesController = getStoriesController();
            int i = vfbVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = hi6.a0(null, null, 2131744051, vfbVar.b);
        }
        m41.b0(this.y1).Q(2131623990, 36, bm.V2(a0)).j();
        s06Var.v();
    }

    public final int D1(ig9 ig9Var) {
        if (ig9Var == this.g0) {
            return 8;
        }
        if (ig9Var == this.i0) {
            return 9;
        }
        for (psa psaVar : this.r2.values()) {
            if (psaVar.d == ig9Var) {
                return psaVar.a;
            }
        }
        return -1;
    }

    public final boolean E() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qsa.E():boolean");
    }

    public final void E0(int i, TL_stories.StoryItem storyItem) {
        getStoriesController().b(i, this.m1, storyItem);
    }

    public final void E1(boolean z) {
        kra[] kraVarArr;
        kra[] kraVarArr2;
        t7 t7Var;
        wg9 wg9Var;
        boolean z3;
        boolean z4;
        boolean z5;
        wg9 wg9Var2;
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
        wg9 wg9Var3;
        int i8;
        int i9;
        boolean z9;
        int i10;
        boolean z10;
        int i11;
        boolean z11;
        boolean z12;
        int i12;
        wg9 wg9Var4;
        lpa lpaVar = this.b0;
        if (lpaVar != null) {
            lpaVar.j();
        }
        int i13 = 0;
        while (true) {
            kraVarArr = this.n0;
            if (i13 >= kraVarArr.length) {
                break;
            }
            kraVarArr[i13].h.H0();
            i13++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) kraVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = bm.M(M0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        ig9 adapter = kraVarArr[z ? 1 : 0].h.getAdapter();
        ig9 ig9Var = this.f0;
        y06 y06Var = this.e0;
        if (adapter == ig9Var) {
            y06Var.h(null);
        }
        boolean z13 = this.Y0;
        bva bvaVar = this.I;
        era eraVar = this.G1;
        a aVar = this.H;
        String str = "";
        zra zraVar = this.Q;
        t7 t7Var2 = this.q0;
        int i14 = 100;
        if (z13 && this.X0) {
            kra kraVar = kraVarArr[z ? 1 : 0];
            if (kraVar.f == null) {
                kraVar.f = new wg9();
            }
            kra kraVar2 = kraVarArr[z ? 1 : 0];
            wg9 wg9Var5 = kraVar2.f;
            csa csaVar = this.V;
            ira iraVar = this.m0;
            lra lraVar = this.k0;
            lra lraVar2 = this.l0;
            lra lraVar3 = this.j0;
            if (z) {
                int i15 = kraVar2.F;
                if (i15 != 0) {
                    wg9Var4 = wg9Var5;
                    if (i15 != 2 && i15 != 5 && i15 != 6 && (i15 != 7 || eraVar.Y())) {
                        if (t7Var2 != null) {
                            str = t7Var2.getSearchField().getText().toString();
                        }
                        String str2 = str;
                        int i16 = kraVarArr[z ? 1 : 0].F;
                        if (i16 == 1) {
                            if (lraVar3 != null) {
                                lraVar3.G(str2, false);
                                if (adapter != lraVar3) {
                                    h1(adapter);
                                    kraVarArr[z ? 1 : 0].h.setAdapter(lraVar3);
                                }
                            }
                        } else if (i16 == 3) {
                            if (lraVar2 != null) {
                                lraVar2.G(str2, false);
                                if (adapter != lraVar2) {
                                    h1(adapter);
                                    kraVarArr[z ? 1 : 0].h.setAdapter(lraVar2);
                                }
                            }
                        } else if (i16 == 4) {
                            if (lraVar != null) {
                                lraVar.G(str2, false);
                                if (adapter != lraVar) {
                                    h1(adapter);
                                    kraVarArr[z ? 1 : 0].h.setAdapter(lraVar);
                                }
                            }
                        } else if (i16 == 7) {
                            if (iraVar != null) {
                                iraVar.F(str2, false);
                                if (adapter != iraVar) {
                                    h1(adapter);
                                    kraVarArr[z ? 1 : 0].h.setAdapter(iraVar);
                                }
                            }
                        } else if (i16 == 11) {
                            if (csaVar != null) {
                                csaVar.E(this.Z0, str2);
                                if (adapter != csaVar) {
                                    h1(adapter);
                                    kraVarArr[z ? 1 : 0].h.setAdapter(csaVar);
                                }
                            }
                        } else if (i16 == 15 && zraVar != null && adapter != zraVar) {
                            h1(adapter);
                            tpa tpaVar = kraVarArr[z ? 1 : 0].h;
                            zraVar.r = tpaVar;
                            tpaVar.setAdapter(zraVar);
                        }
                    }
                }
                this.Y0 = false;
                iqa iqaVar = this.M0;
                if (iqaVar != null) {
                    iqaVar.g(false);
                }
                this.X0 = false;
                E1(true);
                return;
            }
            wg9Var4 = wg9Var5;
            if (kraVar2.h != null) {
                int i17 = kraVar2.F;
                if (i17 == 1) {
                    if (adapter != lraVar3) {
                        h1(adapter);
                        kraVarArr[z ? 1 : 0].h.setAdapter(lraVar3);
                    }
                    lraVar3.f();
                } else if (i17 == 3) {
                    if (adapter != lraVar2) {
                        h1(adapter);
                        kraVarArr[z ? 1 : 0].h.setAdapter(lraVar2);
                    }
                    lraVar2.f();
                } else if (i17 == 4) {
                    if (adapter != lraVar) {
                        h1(adapter);
                        kraVarArr[z ? 1 : 0].h.setAdapter(lraVar);
                    }
                    lraVar.f();
                } else if (i17 == 7) {
                    if (adapter != iraVar) {
                        h1(adapter);
                        kraVarArr[z ? 1 : 0].h.setAdapter(iraVar);
                    }
                    iraVar.f();
                } else if (i17 == 11) {
                    if (adapter != csaVar) {
                        h1(adapter);
                        kraVarArr[z ? 1 : 0].h.setAdapter(csaVar);
                    }
                    csaVar.f();
                }
            }
            kraVarArr2 = kraVarArr;
            t7Var = t7Var2;
            wg9Var3 = wg9Var4;
            i3 = 4;
            z5 = false;
            z8 = false;
            i5 = 8;
        } else {
            kra kraVar3 = kraVarArr[z ? 1 : 0];
            if (kraVar3.e == null) {
                kraVar3.e = new wg9();
            }
            kra kraVar4 = kraVarArr[z ? 1 : 0];
            wg9 wg9Var6 = kraVar4.e;
            kraVar4.h.setPinnedHeaderShadowDrawable(null);
            int i18 = kraVarArr[z ? 1 : 0].F;
            if (i18 == 8 || x0(i18)) {
                layoutParams.topMargin = bm.M(M0());
            }
            tpa tpaVar2 = kraVarArr[z ? 1 : 0].h;
            int paddingLeft = tpaVar2.getPaddingLeft();
            kra kraVar5 = kraVarArr[z ? 1 : 0];
            kraVarArr2 = kraVarArr;
            tpa tpaVar3 = kraVar5.h;
            int V = V(kraVar5.F);
            tpaVar3.i3 = V;
            int paddingRight = kraVarArr2[z ? 1 : 0].h.getPaddingRight();
            tpa tpaVar4 = kraVarArr2[z ? 1 : 0].h;
            int U = U(w0());
            tpaVar4.j3 = U;
            tpaVar2.setPadding(paddingLeft, V, paddingRight, U);
            int i19 = kraVarArr2[z ? 1 : 0].F;
            int[] iArr = this.p1;
            ig9 ig9Var2 = this.N;
            dra draVar = this.S;
            bsa bsaVar = this.U;
            View view = this.a0;
            wqa wqaVar = this.W;
            t7Var = t7Var2;
            fsa[] fsaVarArr = this.w1;
            if (i19 == 0) {
                ig9 ig9Var3 = this.K;
                if (adapter != ig9Var3) {
                    h1(adapter);
                    kraVarArr2[z ? 1 : 0].h.setAdapter(ig9Var3);
                }
                int i20 = -bm.M(1.0f);
                layoutParams.rightMargin = i20;
                layoutParams.leftMargin = i20;
                fsa fsaVar = fsaVarArr[0];
                if (fsaVar.h && !fsaVar.e.isEmpty()) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                i14 = iArr[0];
                kraVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.B0);
                wg9Var = fsaVarArr[0].x;
                z5 = z11;
                z3 = false;
            } else {
                if (i19 == 1) {
                    fsa fsaVar2 = fsaVarArr[1];
                    if (fsaVar2.h && !fsaVar2.e.isEmpty()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (adapter != ig9Var2) {
                        h1(adapter);
                        kraVarArr2[z ? 1 : 0].h.setAdapter(ig9Var2);
                    }
                } else if (i19 == 2) {
                    fsa fsaVar3 = fsaVarArr[2];
                    if (fsaVar3.h && !fsaVar3.e.isEmpty()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    ig9 ig9Var4 = this.O;
                    if (adapter != ig9Var4) {
                        h1(adapter);
                        kraVarArr2[z ? 1 : 0].h.setAdapter(ig9Var4);
                    }
                } else {
                    if (i19 == 3) {
                        ig9 ig9Var5 = this.M;
                        if (adapter != ig9Var5) {
                            h1(adapter);
                            kraVarArr2[z ? 1 : 0].h.setAdapter(ig9Var5);
                        }
                    } else if (i19 == 4) {
                        fsa fsaVar4 = fsaVarArr[4];
                        if (fsaVar4.h && !fsaVar4.e.isEmpty()) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        ig9 ig9Var6 = this.P;
                        if (adapter != ig9Var6) {
                            h1(adapter);
                            kraVarArr2[z ? 1 : 0].h.setAdapter(ig9Var6);
                        }
                    } else {
                        if (i19 == 5) {
                            ig9 ig9Var7 = this.R;
                            if (adapter != ig9Var7) {
                                h1(adapter);
                                kraVarArr2[z ? 1 : 0].h.setAdapter(ig9Var7);
                            }
                        } else if (i19 == 15) {
                            if (adapter != zraVar) {
                                h1(adapter);
                                tpa tpaVar5 = kraVarArr2[z ? 1 : 0].h;
                                zraVar.r = tpaVar5;
                                tpaVar5.setAdapter(zraVar);
                            }
                        } else if (i19 == 6) {
                            if (adapter != draVar) {
                                h1(adapter);
                                kraVarArr2[z ? 1 : 0].h.setAdapter(draVar);
                            }
                        } else if (i19 == 7) {
                            ig9 ig9Var8 = this.d0;
                            if (adapter != ig9Var8) {
                                h1(adapter);
                                kraVarArr2[z ? 1 : 0].h.setAdapter(ig9Var8);
                            }
                        } else if (m0(i19)) {
                            ig9 A1 = A1(kraVarArr2[z ? 1 : 0].F);
                            if (adapter != A1) {
                                h1(adapter);
                                kraVarArr2[z ? 1 : 0].h.setAdapter(A1);
                                kraVarArr2[z ? 1 : 0].h.getClass();
                            }
                            kra kraVar6 = kraVarArr2[z ? 1 : 0];
                            if (kraVar6.F != 9) {
                                y06Var.h(kraVar6.h);
                            }
                            i14 = iArr[1];
                        } else {
                            int i21 = kraVarArr2[z ? 1 : 0].F;
                            if (i21 == 10) {
                                ig9 ig9Var9 = this.T;
                                if (adapter != ig9Var9) {
                                    h1(adapter);
                                    kraVarArr2[z ? 1 : 0].h.setAdapter(ig9Var9);
                                }
                            } else if (i21 == 11) {
                                if (adapter != bsaVar) {
                                    h1(adapter);
                                    kraVarArr2[z ? 1 : 0].h.setAdapter(bsaVar);
                                    y06 y06Var2 = bsaVar.w;
                                    tpa tpaVar6 = kraVarArr2[z ? 1 : 0].h;
                                    bsaVar.s = tpaVar6;
                                    y06Var2.h(tpaVar6);
                                }
                                wg9Var = bsaVar.r;
                                z3 = true;
                                z5 = false;
                            } else if (i21 == 12) {
                                if (adapter != null) {
                                    h1(adapter);
                                    kraVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (wqaVar.getParent() != kraVarArr2[z ? 1 : 0]) {
                                    bm.E2(wqaVar);
                                    kraVarArr2[z ? 1 : 0].addView(wqaVar, h3f.d(-1, -1.0f, 119, 0.0f, 56.0f, 0.0f, 0.0f));
                                    o1(bm.M(56.0f) + this.i2, wqaVar);
                                }
                            } else if (i21 == 13) {
                                if (adapter != null) {
                                    h1(adapter);
                                    kraVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != kraVarArr2[z ? 1 : 0]) {
                                    bm.E2(view);
                                    kraVarArr2[z ? 1 : 0].addView(view);
                                    o1(this.i2, view);
                                }
                            } else if (i21 == 14) {
                                if (adapter != null) {
                                    h1(adapter);
                                    kraVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (lpaVar != null && lpaVar.getParent() != kraVarArr2[z ? 1 : 0]) {
                                    bm.E2(lpaVar);
                                    kraVarArr2[z ? 1 : 0].addView(lpaVar);
                                    kraVarArr2[z ? 1 : 0].w.setVisibility(4);
                                }
                            }
                        }
                        wg9Var = wg9Var6;
                        z3 = false;
                        z5 = false;
                    }
                    wg9Var = wg9Var6;
                    z3 = true;
                    z5 = false;
                }
                z5 = z4;
                wg9Var = wg9Var6;
                z3 = true;
            }
            N1(kraVarArr2[z ? 1 : 0]);
            if (z3) {
                kraVarArr2[z ? 1 : 0].h.setSections(false);
                wg9Var2 = wg9Var;
            } else {
                tpa tpaVar7 = kraVarArr2[z ? 1 : 0].h;
                tpaVar7.getClass();
                wg9Var2 = wg9Var;
                ezb.l(tpaVar7, 20, cyb.c6, tpaVar7.o2);
                tpaVar7.U2 = false;
                tpaVar7.I2 = null;
                tpaVar7.J2 = null;
                tpaVar7.M2 = 0.0f;
                tpaVar7.N2 = null;
                tpaVar7.O2 = null;
                tpaVar7.K2 = null;
                pf9 pf9Var = tpaVar7.H2;
                if (pf9Var != null) {
                    tpaVar7.u0(pf9Var);
                    tpaVar7.H2 = null;
                }
                jl0 jl0Var = tpaVar7.S2;
                if (jl0Var != null) {
                    tpaVar7.u0(jl0Var);
                    tpaVar7.S2 = null;
                }
            }
            M1(kraVarArr2[z ? 1 : 0]);
            kra kraVar7 = kraVarArr2[z ? 1 : 0];
            int i22 = kraVar7.F;
            tpa tpaVar8 = kraVar7.h;
            if (i22 == 11) {
                tpaVar8.setItemAnimator(kraVar7.d);
            } else {
                tpaVar8.setItemAnimator(null);
                if (bsaVar != null && kraVarArr2[z ? 1 : 0].h == bsaVar.s) {
                    y06 y06Var3 = bsaVar.w;
                    bsaVar.s = null;
                    y06Var3.h(null);
                }
            }
            if (wqaVar != null && kraVarArr2[z ? 1 : 0].F != 12 && wqaVar.getParent() == kraVarArr2[z ? 1 : 0]) {
                wqaVar.a.onRemoveFromParent();
                kraVarArr2[z ? 1 : 0].removeView(wqaVar);
            }
            if (view != null && kraVarArr2[z ? 1 : 0].F != 13) {
                ViewParent parent = view.getParent();
                kra kraVar8 = kraVarArr2[z ? 1 : 0];
                if (parent == kraVar8) {
                    kraVar8.removeView(view);
                }
            }
            if (lpaVar != null && kraVarArr2[z ? 1 : 0].F != 14) {
                ViewParent parent2 = lpaVar.getParent();
                kra kraVar9 = kraVarArr2[z ? 1 : 0];
                if (parent2 == kraVar9) {
                    kraVar9.removeView(lpaVar);
                }
            }
            int i23 = kraVarArr2[z ? 1 : 0].F;
            if (i23 != 0 && i23 != 11 && !m0(i23) && (i8 = kraVarArr2[z ? 1 : 0].F) != 2 && i8 != 5 && i8 != 6 && ((i8 != 7 || eraVar.Y()) && (i9 = kraVarArr2[z ? 1 : 0].F) != 10 && i9 != 13 && i9 != 14)) {
                if (z) {
                    if (t7Var != null && t7Var.getVisibility() == 4) {
                        if (bvaVar != null) {
                            z10 = bvaVar.N;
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
            int i24 = kraVarArr2[z ? 1 : 0].F;
            if (i24 == 6) {
                if (!draVar.e && !draVar.h && draVar.d.isEmpty()) {
                    draVar.E(0L);
                }
            } else if (i24 != 7) {
                if (m0(i24)) {
                    nsa A12 = A1(kraVarArr2[z ? 1 : 0].F);
                    if (A12 != null) {
                        ufb ufbVar = A12.s;
                        A12.Q();
                        fqa fqaVar = kraVarArr2[z ? 1 : 0].w;
                        if (ufbVar != null && (ufbVar.k() || (f0() && ufbVar.g() > 0))) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        fqaVar.e(z6, z);
                        if (ufbVar != null && ufbVar.g() > 0 && !u0()) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        z5 = z7;
                    }
                } else {
                    int i25 = kraVarArr2[z ? 1 : 0].F;
                    if (i25 != 10 && i25 != 11 && i25 != 12 && i25 != 13 && i25 != 14) {
                        if (i25 == 15) {
                            i25 = 8;
                        }
                        fsa fsaVar5 = fsaVarArr[i25];
                        if (!fsaVar5.g && !fsaVar5.i[0] && fsaVar5.a.isEmpty()) {
                            fsaVarArr[i25].g = true;
                            ig9Var2.f();
                            if (i25 == 0) {
                                byte b = fsaVarArr[0].q;
                                if (b == 1) {
                                    i2 = 6;
                                } else if (b == 2) {
                                    i2 = 7;
                                }
                                e eVar = this.y1;
                                eVar.getMediaDataController().Q0(this.m1, 50, 0, 0, i2, this.G, 1, eVar.getClassGuid(), fsaVarArr[i2].p, null, null);
                            }
                            i2 = i25;
                            e eVar2 = this.y1;
                            eVar2.getMediaDataController().Q0(this.m1, 50, 0, 0, i2, this.G, 1, eVar2.getClassGuid(), fsaVarArr[i2].p, null, null);
                        }
                    }
                }
            }
            int i26 = kraVarArr2[z ? 1 : 0].F;
            if (i26 != 8 && !x0(i26)) {
                kra kraVar10 = kraVarArr2[z ? 1 : 0];
                if (kraVar10.F == 9) {
                    if (v0()) {
                        kraVarArr2[z ? 1 : 0].w.b.setVisibility(8);
                        kraVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                    } else {
                        kraVarArr2[z ? 1 : 0].w.b.setVisibility(0);
                        kraVarArr2[z ? 1 : 0].w.setStickerType(11);
                        kraVarArr2[z ? 1 : 0].w.f.setVisibility(0);
                        kraVarArr2[z ? 1 : 0].w.f.h(g(), false);
                    }
                    kraVarArr2[z ? 1 : 0].w.d.setText(hi6.M0(2131747892, null));
                    fd6 fd6Var = kraVarArr2[z ? 1 : 0].w.e;
                    if (w0()) {
                        str = hi6.M0(2131747893, null);
                    }
                    fd6Var.setText(str);
                    i3 = 4;
                    kraVarArr2[z ? 1 : 0].w.f.setOnClickListener(new poa(this, (byte) 4));
                    i5 = 8;
                } else {
                    i3 = 4;
                    kraVar10.w.b.setVisibility(0);
                    kraVarArr2[z ? 1 : 0].w.setStickerType(1);
                    kraVarArr2[z ? 1 : 0].w.d.setText(hi6.M0(2131747813, null));
                    kraVarArr2[z ? 1 : 0].w.e.setText(hi6.M0(2131745447, null));
                    i5 = 8;
                    kraVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                }
            } else {
                i3 = 4;
                kra kraVar11 = kraVarArr2[z ? 1 : 0];
                fqa fqaVar2 = kraVar11.w;
                boolean x0 = x0(kraVar11.F);
                int x1 = x1(kraVarArr2[z ? 1 : 0].F);
                mf0 mf0Var = fqaVar2.b;
                o61 o61Var = fqaVar2.f;
                if (!x0 && !v0() && !o0()) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                mf0Var.setVisibility(i4);
                if (x0) {
                    o61Var.setVisibility(0);
                    o61Var.h(hi6.M0(2131744365, null), false);
                    i5 = 8;
                } else if (v0()) {
                    i5 = 8;
                    o61Var.setVisibility(8);
                } else {
                    i5 = 8;
                    fqaVar2.setStickerType(11);
                    if (!u0()) {
                        i6 = 0;
                    } else {
                        i6 = 8;
                    }
                    o61Var.setVisibility(i6);
                    o61Var.h(g(), false);
                }
                kza kzaVar = fqaVar2.d;
                if (x0) {
                    kzaVar.setText(hi6.M0(2131744343, null));
                    fqaVar2.e.setText(hi6.M0(2131744344, null));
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
                    kzaVar.setText(hi6.M0(i7, null));
                    fd6 fd6Var2 = fqaVar2.e;
                    if (w0()) {
                        str = hi6.M0(2131747794, null);
                    }
                    fd6Var2.setText(str);
                }
                o61Var.setOnClickListener(new q29(this, x0, x1, (byte) 1));
            }
            z8 = false;
            kraVarArr2[z ? 1 : 0].h.setVisibility(0);
            wg9Var3 = wg9Var2;
        }
        int i27 = i14;
        kra kraVar12 = kraVarArr2[z ? 1 : 0];
        kraVar12.b = z5;
        I1(kraVar12, z8);
        kraVarArr2[z ? 1 : 0].x.x1(i27);
        kraVarArr2[z ? 1 : 0].h.d0();
        if (wg9Var3 != null) {
            kraVarArr2[z ? 1 : 0].h.setRecycledViewPool(wg9Var3);
            kraVarArr2[z ? 1 : 0].n.setRecycledViewPool(wg9Var3);
        }
        if (this.A0 == 2) {
            if (bvaVar != null) {
                z12 = bvaVar.N;
            } else {
                z12 = aVar.o0;
            }
            if (z12) {
                this.C0 = true;
                if (bvaVar != null) {
                    bvaVar.x(true);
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
        kpa kpaVar = this.a0;
        if (kpaVar != null) {
            kpaVar.h();
            kpaVar.j();
        }
        p1(false);
        O1(z);
        bsa bsaVar = this.U;
        if (bsaVar != null) {
            bsaVar.x.clear();
        }
        return true;
    }

    public final void F0(int i, TL_stories.StoryItem storyItem, String str) {
        iy8 iy8Var = new iy8(this, i, storyItem, (byte) 11);
        bgb storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.m1, arrayList);
        m41.b0(this.y1).K(2131623980, bm.V2(hi6.G(1, "StoryRemovedFromAlbumTitle", str)), hi6.M0(2131743443, null), iy8Var).j();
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
        bva bvaVar = this.I;
        if (bvaVar != null) {
            t7Var = bvaVar.A().a(i, i2);
        } else {
            int i3 = cyb.t8;
            int e0 = e0(i3);
            int i4 = cyb.s8;
            t7 t7Var2 = new t7(context, null, e0, e0(i4), false, null);
            t7Var2.setIcon(i2);
            t7Var2.setDuplicateParentStateEnabled(false);
            this.E0.addView(t7Var2, new LinearLayout.LayoutParams(bm.M(54.0f), -1));
            this.Q0.add(t7Var2);
            gb9 iconView = t7Var2.getIconView();
            yxb yxbVar = this.I1;
            if (iconView != null) {
                ezb.s(t7Var2.getIconView(), i4, yxbVar, PorterDuff.Mode.SRC_IN);
            }
            if (t7Var2.getBackground() != null) {
                Drawable background = t7Var2.getBackground();
                azb M = ezb.M(i3);
                t7Var2.setBackground(background);
                ezb.j(t7Var2, background, null, M, yxbVar);
            }
            t7Var = t7Var2;
        }
        t7Var.setContentDescription(str);
        t7Var.setOnClickListener(new lb(this, i, (byte) 7));
        return t7Var;
    }

    public final void G0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.m1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        m41.b0(this.y1).G(2131623980, 5000, hi6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void G1() {
        if (this.I == null) {
            try {
                int e0 = e0(cyb.s8);
                int e02 = e0(cyb.t8);
                if (e0 != this.w2 || e02 != this.x2) {
                    this.w2 = e0;
                    this.x2 = e02;
                    t7[] t7VarArr = {this.x0, this.w0, this.y0, this.z0, this.o0};
                    for (int i = 0; i < 5; i++) {
                        t7 t7Var = t7VarArr[i];
                        if (t7Var != null) {
                            t7Var.setIconColor(e0);
                            if (t7Var.getBackground() != null) {
                                cyb.F1(t7Var.getBackground(), e02, true);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                bg4.g(e, true);
            }
        }
    }

    public final void H0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void H1() {
        if (q0()) {
            post(new ooa(this, (byte) 14));
            return;
        }
        vqa vqaVar = this.K;
        if (vqaVar != null) {
            vqaVar.f();
        }
        dsa dsaVar = this.N;
        if (dsaVar != null) {
            dsaVar.f();
        }
        dsa dsaVar2 = this.O;
        if (dsaVar2 != null) {
            dsaVar2.f();
        }
        esa esaVar = this.M;
        if (esaVar != null) {
            esaVar.X(false);
        }
        dsa dsaVar3 = this.P;
        if (dsaVar3 != null) {
            dsaVar3.f();
        }
        zra zraVar = this.Q;
        if (zraVar != null) {
            zraVar.f();
        }
        fra fraVar = this.R;
        if (fraVar != null) {
            fraVar.f();
        }
        yqa yqaVar = this.f0;
        if (yqaVar != null) {
            yqaVar.f();
        }
        for (psa psaVar : this.r2.values()) {
            psaVar.c.f();
        }
    }

    public boolean I() {
        return this instanceof al5;
    }

    public final void I0(int i, long j) {
        qfb A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        TL_stories.TL_deleteAlbum tL_deleteAlbum = new TL_stories.TL_deleteAlbum();
        tL_deleteAlbum.peer = lj7.s1(i2).j1(A.b);
        tL_deleteAlbum.album_id = ((vfb) A.h.remove(c)).a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_deleteAlbum, null);
        A.g(true);
    }

    public final void I1(kra kraVar, boolean z) {
        boolean z3;
        Integer num = 1;
        int i = 0;
        if (kraVar.b && this.d) {
            z3 = true;
        } else {
            z3 = false;
        }
        kf9 fastScroll = kraVar.h.getFastScroll();
        ObjectAnimator objectAnimator = kraVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            kraVar.c.cancel();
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
                kraVar.c = ofFloat;
                ofFloat.setDuration(150L).start();
                fastScroll.setTag(num);
            }
        } else if (fastScroll.getTag() != null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, property, fastScroll.getAlpha(), 0.0f);
            ofFloat2.addListener(new fj4(fastScroll));
            kraVar.c = ofFloat2;
            ofFloat2.setDuration(150L).start();
            fastScroll.animate().setListener(null).cancel();
            fastScroll.setTag(null);
        }
    }

    public final void J() {
        lpa lpaVar = this.b0;
        if (lpaVar != null && lpaVar.h()) {
            f39 currentPage = lpaVar.getCurrentPage();
            if (currentPage != null) {
                currentPage.b();
            }
            lpaVar.m(false, false);
        }
        ppa ppaVar = this.c0;
        if (ppaVar != null && ppaVar.f) {
            v1(false);
        }
    }

    public final void J0(int i, String str, long j) {
        qfb A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((vfb) A.h.get(c)).b = str;
        TL_stories.TL_updateAlbum tL_updateAlbum = new TL_stories.TL_updateAlbum();
        tL_updateAlbum.peer = lj7.s1(i2).j1(A.b);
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
                int i = cyb.t8;
                wv9 c0 = cyb.c0(e0(i), 5, -1);
                azb M = ezb.M(i);
                t7Var.setBackground(c0);
                ezb.j(t7Var, c0, null, M, this.I1);
            }
        }
    }

    public final boolean K(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        kra[] kraVarArr = this.n0;
        motionEvent.offsetLocation(x - kraVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - kraVarArr[0].getY()) - kraVarArr[0].h.getFastScroll().getY());
        return kraVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public final void K0(boolean z) {
        long j = this.G;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0 && !u0()) {
            for (int i2 = 0; i2 < 4; i2++) {
                int i3 = y2[i2];
                fsa[] fsaVarArr = this.w1;
                if (!fsaVarArr[i3].h || z) {
                    long j2 = this.m1;
                    if (!si3.B(j2)) {
                        fsaVarArr[i3].h = false;
                        TLRPC.TL_messages_getSearchResultsPositions tL_messages_getSearchResultsPositions = new TLRPC.TL_messages_getSearchResultsPositions();
                        if (i3 == 0) {
                            byte b = fsaVarArr[i3].q;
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
                        ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tL_messages_getSearchResultsPositions, new zt6(this, fsaVarArr[i3].p, i3, (byte) 2)), eVar.getClassGuid());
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
        lpa lpaVar = this.b0;
        if (lpaVar != null) {
            int M = bm.M(48.0f) + this.i2;
            rm3 rm3Var = this.S0;
            if (rm3Var != null) {
                i = (int) rm3Var.c(bm.M(7.0f));
            } else {
                i = 0;
            }
            lpaVar.setPaddingTop(M + i);
        }
    }

    public final boolean L(int i) {
        fsa[] fsaVarArr = this.x1.n;
        if (fsaVarArr == null) {
            return false;
        }
        fsa[] fsaVarArr2 = this.w1;
        if (i == 0) {
            fsa fsaVar = fsaVarArr2[i];
            if (!fsaVar.h) {
                int[] iArr = fsaVar.f;
                int[] iArr2 = fsaVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = fsaVarArr2[i].f;
            int[] iArr4 = fsaVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        fsaVarArr2[i].a.addAll(fsaVarArr[i].a);
        fsaVarArr2[i].c.addAll(fsaVarArr[i].c);
        for (Map.Entry entry : fsaVarArr[i].d.entrySet()) {
            fsaVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i2 = 0; i2 < 2; i2++) {
            fsaVarArr2[i].b[i2] = fsaVarArr[i].b[i2].clone();
            fsa fsaVar2 = fsaVarArr2[i];
            int[] iArr5 = fsaVar2.j;
            fsa fsaVar3 = fsaVarArr[i];
            iArr5[i2] = fsaVar3.j[i2];
            fsaVar2.i[i2] = fsaVar3.i[i2];
        }
        fsaVarArr2[i].e.addAll(fsaVarArr[i].e);
        return !fsaVarArr[i].a.isEmpty();
    }

    public final void L0(int i) {
        int i2;
        int i3 = 2;
        fsa[] fsaVarArr = this.w1;
        if (i == 0) {
            byte b = fsaVarArr[0].q;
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
        fsaVarArr[i].g = true;
        e eVar = this.y1;
        eVar.getMediaDataController().Q0(this.m1, 50, 0, fsaVarArr[i].k, i2, this.G, 1, eVar.getClassGuid(), fsaVarArr[i].p, null, null);
    }

    public final void L1(boolean z) {
        lpa lpaVar;
        ppa ppaVar;
        boolean z3 = true;
        C(true, true);
        gb9 gb9Var = this.v0;
        if (gb9Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.Y0 && (((lpaVar = this.b0) == null || !lpaVar.h()) && ((ppaVar = this.c0) == null || !ppaVar.f))) {
            f = Utilities.i(this.r0 + this.s0, 1.0f, 0.0f);
        }
        gb9Var.setAlpha(f);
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

    public final boolean M(int i, ora oraVar) {
        final ?? r14;
        ora oraVar2;
        ora oraVar3;
        boolean z;
        boolean z3;
        ufb ufbVar;
        TLRPC.Chat M0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        kpa kpaVar;
        ?? r13;
        int i2;
        u6b u6bVar;
        boolean w;
        String str;
        c8 c8Var;
        boolean z4;
        ora oraVar4;
        c8 c8Var2;
        c8 c8Var3;
        psa z1;
        boolean m0 = m0(i);
        e eVar = this.y1;
        int currentAccount = eVar.getCurrentAccount();
        lj7 s1 = lj7.s1(currentAccount);
        long j = this.m1;
        TLRPC.User X1 = s1.X1(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        if (x0(i) && h && (z1 = z1(i)) != null) {
            int i3 = z1.b;
            oraVar.e2(2131231771, new toa(this, i3, (byte) 0), hi6.M0(2131744358, null), false, true);
            h(oraVar, eVar, this.m1, i3);
            oraVar.e2(2131232808, new toa(this, i3, (byte) 2), hi6.M0(2131744350, null), false, true);
            oraVar.e2(2131232118, new toa(this, i3, (byte) 3), hi6.M0(2131744356, null), true, true);
            oraVar.w0();
            i(oraVar);
            return true;
        }
        if (i == 14) {
            lpa lpaVar = this.b0;
            if (lpaVar != null) {
                f39 currentPage = lpaVar.getCurrentPage();
                if (currentPage == null) {
                    u6bVar = null;
                } else {
                    u6bVar = currentPage.e;
                }
                if (u6bVar != null) {
                    long j2 = lpaVar.c;
                    int i4 = lpaVar.b;
                    if (j2 == dlc.h(i4).e()) {
                        w = true;
                    } else if (j2 >= 0) {
                        w = false;
                    } else {
                        w = bf2.w(5, lj7.s1(i4).M0(Long.valueOf(-j2)));
                    }
                    Runnable[] runnableArr = new Runnable[1];
                    if (!u6bVar.c) {
                        str = 0;
                        c8Var = oraVar.e2(2131231898, new ty9(u6bVar, runnableArr, (byte) 28), hi6.M0(2131750146, null), false, false);
                        z4 = true;
                    } else {
                        str = 0;
                        c8Var = null;
                        z4 = false;
                    }
                    if (lpaVar.b()) {
                        oraVar.e2(2131231833, new ooa(this, (byte) 12), hi6.M0(2131750047, str), false, true);
                        z4 = true;
                    }
                    if (lpaVar.e.h()) {
                        if (u6bVar.i().isEmpty() && !currentPage.d) {
                            oraVar4 = oraVar;
                        } else {
                            oraVar.e2(2131232808, new ooa(this, (byte) 13), hi6.M0(2131749981, str), false, true);
                            oraVar4 = oraVar;
                        }
                        z4 = true;
                    } else {
                        oraVar4 = oraVar;
                    }
                    if (z4) {
                        oraVar4.w0();
                    }
                    c8 B0 = oraVar4.B0(hi6.M0(2131750144, str));
                    c8 B02 = oraVar4.B0(hi6.M0(2131750148, str));
                    c8 B03 = oraVar4.B0(hi6.M0(2131750143, str));
                    c8 B04 = oraVar4.B0(hi6.M0(2131750145, str));
                    if (w) {
                        oraVar4.w0();
                        c8 B05 = oraVar4.B0(hi6.M0(2131750150, str));
                        c8Var3 = oraVar4.B0(hi6.M0(2131750149, str));
                        c8Var2 = B05;
                    } else {
                        c8Var2 = str;
                        c8Var3 = c8Var2;
                    }
                    u6b u6bVar2 = u6bVar;
                    dba dbaVar = new dba(c8Var, u6bVar2, B0, B02, B03, B04, w, c8Var2, c8Var3);
                    c8 c8Var4 = c8Var2;
                    c8 c8Var5 = c8Var3;
                    runnableArr[0] = dbaVar;
                    dbaVar.run();
                    j39.l(B0, u6bVar2, runnableArr[0], 1);
                    j39.l(B02, u6bVar2, runnableArr[0], 2);
                    j39.l(B03, u6bVar2, runnableArr[0], 4);
                    j39.l(B04, u6bVar2, runnableArr[0], 8);
                    if (w) {
                        j39.l(c8Var4, u6bVar2, runnableArr[0], 256);
                        j39.l(c8Var5, u6bVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        } else if (i == 13 && X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit && (kpaVar = this.a0) != null) {
            int itemsCount = kpaVar.getItemsCount();
            if (itemsCount < eVar.getMessagesController().n4.B2.f()) {
                r13 = 0;
                oraVar.e2(2131232054, new ooa(this, (byte) 5), hi6.M0(2131746359, null), false, true);
            } else {
                r13 = 0;
            }
            if (itemsCount > 1 && !kpaVar.d()) {
                oraVar.e2(2131232808, new ooa(this, (byte) 6), hi6.M0(2131746332, r13), false, true);
            }
            if (itemsCount > 0) {
                if (kpaVar.d()) {
                    i2 = 2131746330;
                } else {
                    i2 = 2131746331;
                }
                oraVar.e2(2131232367, new ooa(this, (byte) 7), hi6.M0(i2, r13), false, true);
            }
            if (!TextUtils.isEmpty(kpaVar.getCurrentLang())) {
                oraVar.e2(2131232118, new ooa(this, (byte) 8), hi6.a0(r13, r13, 2131746333, xdc.F0(kpaVar.getCurrentLang(), r13, r13, false)), true, true);
                return true;
            }
        } else if (i == 11) {
            oraVar.e2(2131232123, new ooa(this, (byte) 9), hi6.M0(2131745504, null), false, true);
            oraVar.w0();
            oraVar.e2(2131232193, new ooa(this, (byte) 10), hi6.M0(2131754383, null), false, true);
            oraVar.e2(2131232118, new ooa(this, (byte) 11), hi6.M0(2131751549, null), false, true);
            return true;
        } else {
            if ((i == 8 || x0(i)) && h) {
                r14 = 1;
                oraVar2 = oraVar;
                oraVar2.e2(2131231773, new ooa(this, (byte) 3), hi6.M0(2131744367, null), false, true);
                oraVar2.w0();
            } else {
                oraVar2 = oraVar;
                r14 = 1;
            }
            i(oraVar2);
            if (!si3.B(j)) {
                if (X1 == null || !X1.bot) {
                    oraVar2.e2(2131232087, new toa(this, i, r14), hi6.M0(2131752617, null), false, true);
                    if (this.g1 != null && !w0() && (M0 = lj7.s1(currentAccount).M0(Long.valueOf(this.g1.id))) != null && (tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.edit_stories) {
                        oraVar3 = oraVar;
                        oraVar3.e2(2131232061, new ooa(this, (byte) 4), hi6.M0(2131747452, null), false, true);
                    } else {
                        oraVar3 = oraVar;
                    }
                    fsa[] fsaVarArr = this.w1;
                    if (!m0) {
                        fsa fsaVar = fsaVarArr[0];
                        if (!fsaVar.w || !fsaVar.v) {
                            boolean[] zArr = fsaVar.i;
                            if (zArr[0] && zArr[r14] && fsaVar.l) {
                                return r14;
                            }
                        }
                    }
                    oraVar3.w0();
                    final c8 B06 = oraVar3.B0(hi6.M0(2131748371, null));
                    final c8 B07 = oraVar3.B0(hi6.M0(2131748370, null));
                    if (m0) {
                        final nsa A1 = A1(i);
                        if (A1 != null && (ufbVar = A1.s) != null) {
                            B06.setChecked(ufbVar.n);
                            B07.setChecked(A1.s.o);
                        }
                        B06.setOnClickListener(new View.OnClickListener(this) {
                            public final qsa b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b = r5;
                                final nsa nsaVar = A1;
                                final c8 c8Var6 = B07;
                                final c8 c8Var7 = B06;
                                qsa qsaVar = this.b;
                                switch (b) {
                                    case 0:
                                        qsaVar.F1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                ufb ufbVar2;
                                                ufb ufbVar3;
                                                byte b2 = r4;
                                                c8 c8Var8 = c8Var6;
                                                c8 c8Var9 = c8Var7;
                                                nsa nsaVar2 = nsaVar;
                                                switch (b2) {
                                                    case 0:
                                                        if (nsaVar2 != null && (ufbVar2 = nsaVar2.s) != null) {
                                                            boolean z5 = c8Var9.getCheckView().a.q;
                                                            boolean z6 = c8Var8.getCheckView().a.q;
                                                            ufbVar2.n = z5;
                                                            ufbVar2.o = z6;
                                                            ufbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (nsaVar2 != null && (ufbVar3 = nsaVar2.s) != null) {
                                                            boolean z7 = c8Var9.getCheckView().a.q;
                                                            boolean z8 = c8Var8.getCheckView().a.q;
                                                            ufbVar3.n = z7;
                                                            ufbVar3.o = z8;
                                                            ufbVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        qsaVar.F1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                ufb ufbVar2;
                                                ufb ufbVar3;
                                                byte b2 = r4;
                                                c8 c8Var8 = c8Var7;
                                                c8 c8Var9 = c8Var6;
                                                nsa nsaVar2 = nsaVar;
                                                switch (b2) {
                                                    case 0:
                                                        if (nsaVar2 != null && (ufbVar2 = nsaVar2.s) != null) {
                                                            boolean z5 = c8Var9.getCheckView().a.q;
                                                            boolean z6 = c8Var8.getCheckView().a.q;
                                                            ufbVar2.n = z5;
                                                            ufbVar2.o = z6;
                                                            ufbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (nsaVar2 != null && (ufbVar3 = nsaVar2.s) != null) {
                                                            boolean z7 = c8Var9.getCheckView().a.q;
                                                            boolean z8 = c8Var8.getCheckView().a.q;
                                                            ufbVar3.n = z7;
                                                            ufbVar3.o = z8;
                                                            ufbVar3.d(true);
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
                            public final qsa b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b = r5;
                                final nsa nsaVar = A1;
                                final c8 c8Var6 = B06;
                                final c8 c8Var7 = B07;
                                qsa qsaVar = this.b;
                                switch (b) {
                                    case 0:
                                        qsaVar.F1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                ufb ufbVar2;
                                                ufb ufbVar3;
                                                byte b2 = r4;
                                                c8 c8Var8 = c8Var6;
                                                c8 c8Var9 = c8Var7;
                                                nsa nsaVar2 = nsaVar;
                                                switch (b2) {
                                                    case 0:
                                                        if (nsaVar2 != null && (ufbVar2 = nsaVar2.s) != null) {
                                                            boolean z5 = c8Var9.getCheckView().a.q;
                                                            boolean z6 = c8Var8.getCheckView().a.q;
                                                            ufbVar2.n = z5;
                                                            ufbVar2.o = z6;
                                                            ufbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (nsaVar2 != null && (ufbVar3 = nsaVar2.s) != null) {
                                                            boolean z7 = c8Var9.getCheckView().a.q;
                                                            boolean z8 = c8Var8.getCheckView().a.q;
                                                            ufbVar3.n = z7;
                                                            ufbVar3.o = z8;
                                                            ufbVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        qsaVar.F1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                ufb ufbVar2;
                                                ufb ufbVar3;
                                                byte b2 = r4;
                                                c8 c8Var8 = c8Var7;
                                                c8 c8Var9 = c8Var6;
                                                nsa nsaVar2 = nsaVar;
                                                switch (b2) {
                                                    case 0:
                                                        if (nsaVar2 != null && (ufbVar2 = nsaVar2.s) != null) {
                                                            boolean z5 = c8Var9.getCheckView().a.q;
                                                            boolean z6 = c8Var8.getCheckView().a.q;
                                                            ufbVar2.n = z5;
                                                            ufbVar2.o = z6;
                                                            ufbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (nsaVar2 != null && (ufbVar3 = nsaVar2.s) != null) {
                                                            boolean z7 = c8Var9.getCheckView().a.q;
                                                            boolean z8 = c8Var8.getCheckView().a.q;
                                                            ufbVar3.n = z7;
                                                            ufbVar3.o = z8;
                                                            ufbVar3.d(true);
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
                    byte b = fsaVarArr[0].q;
                    if (b != 0 && b != r14) {
                        z = false;
                    } else {
                        z = r14;
                    }
                    B06.setChecked(z);
                    byte b2 = fsaVarArr[0].q;
                    if (b2 != 0 && b2 != 2) {
                        z3 = false;
                    } else {
                        z3 = r14;
                    }
                    B07.setChecked(z3);
                    B06.setOnClickListener(new View.OnClickListener(this) {
                        public final qsa b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b3 = r4;
                            final c8 c8Var6 = B07;
                            final c8 c8Var7 = B06;
                            final qsa qsaVar = this.b;
                            switch (b3) {
                                case 0:
                                    qsaVar.F1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = r4;
                                            byte b5 = 0;
                                            c8 c8Var8 = c8Var6;
                                            c8 c8Var9 = c8Var7;
                                            qsa qsaVar2 = qsaVar;
                                            switch (b4) {
                                                case 0:
                                                    qsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    qsaVar2.y();
                                                    return;
                                                default:
                                                    qsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    qsaVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    qsaVar.F1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = r4;
                                            byte b5 = 0;
                                            c8 c8Var8 = c8Var7;
                                            c8 c8Var9 = c8Var6;
                                            qsa qsaVar2 = qsaVar;
                                            switch (b4) {
                                                case 0:
                                                    qsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    qsaVar2.y();
                                                    return;
                                                default:
                                                    qsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    qsaVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                            }
                        }
                    });
                    B07.setOnClickListener(new View.OnClickListener(this) {
                        public final qsa b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b3 = r14;
                            final c8 c8Var6 = B06;
                            final c8 c8Var7 = B07;
                            final qsa qsaVar = this.b;
                            switch (b3) {
                                case 0:
                                    qsaVar.F1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = r4;
                                            byte b5 = 0;
                                            c8 c8Var8 = c8Var6;
                                            c8 c8Var9 = c8Var7;
                                            qsa qsaVar2 = qsaVar;
                                            switch (b4) {
                                                case 0:
                                                    qsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    qsaVar2.y();
                                                    return;
                                                default:
                                                    qsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    qsaVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    qsaVar.F1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = r4;
                                            byte b5 = 0;
                                            c8 c8Var8 = c8Var7;
                                            c8 c8Var9 = c8Var6;
                                            qsa qsaVar2 = qsaVar;
                                            switch (b4) {
                                                case 0:
                                                    qsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    qsaVar2.y();
                                                    return;
                                                default:
                                                    qsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    qsaVar2.y();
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

    public final void M1(kra kraVar) {
        boolean z;
        boolean g1 = kraVar.h.g1();
        if (this.e2 != null) {
            if (g1) {
                kraVar.h.setSectionsDrawBackground(false);
                tpa tpaVar = kraVar.h;
                tpaVar.setSectionsBackgroundDrawer(new x0a(this, tpaVar, (byte) 6));
            }
            kraVar.setDrawPageBackground(false);
        } else {
            if (g1) {
                kraVar.h.setSectionsDrawBackground(this.h2);
            }
            if (this.h2 && !g1 && kraVar.F != 15) {
                z = true;
            } else {
                z = false;
            }
            kraVar.setDrawPageBackground(z);
        }
        if (kraVar.F == 15) {
            Drawable drawable = kraVar.P;
            if (drawable == null) {
                drawable = kraVar.getBackground();
            }
            Drawable d = jv8.d(drawable, this.y1.getCurrentAccount(), this.m1, cyb.I.o());
            if (!this.h2) {
                kraVar.setWallpaper(null);
                kraVar.setBackground(d);
                kraVar.setOutlineProvider(new sj((byte) 17));
                kraVar.setClipToOutline(true);
                return;
            }
            kraVar.setBackground(null);
            kraVar.setClipToOutline(false);
            kraVar.setWallpaper(d);
            return;
        }
        kraVar.setClipToOutline(false);
        kraVar.setBackground(null);
        kraVar.setWallpaper(null);
    }

    public final void N(int i, dg9 dg9Var, boolean z) {
        qra qraVar;
        ArrayList arrayList = this.w1[i].e;
        int K0 = ((nb6) dg9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    if (K0 <= ((qra) arrayList.get(i2)).b) {
                        qraVar = (qra) arrayList.get(i2);
                        break;
                    }
                    i2++;
                } else {
                    qraVar = null;
                    break;
                }
            }
            if (qraVar == null) {
                qraVar = (qra) o40.h(1, arrayList);
            }
            if (qraVar != null) {
                z0(i, qraVar.d, qraVar.b + 1, z);
            }
        }
    }

    public final void N1(kra kraVar) {
        boolean z;
        float f;
        int i;
        float f2;
        int i2 = kraVar.F;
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
        FrameLayout.LayoutParams d = h3f.d(-1, -1.0f, 119, f, f3, f2, f2);
        d.topMargin = Z(kraVar.F) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = kraVar.s.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        kraVar.s.setLayoutParams(d);
    }

    public final void O() {
        kra[] kraVarArr;
        kra kraVar;
        boolean z;
        int i;
        ig9 adapter;
        if (this.r1) {
            int i2 = 0;
            while (true) {
                kraVarArr = this.n0;
                if (i2 < kraVarArr.length) {
                    kraVar = kraVarArr[i2];
                    if (kraVar.F == this.s1) {
                        break;
                    }
                    i2++;
                } else {
                    kraVar = null;
                    break;
                }
            }
            if (kraVar != null) {
                boolean m0 = m0(kraVar.F);
                float f = this.q1;
                float f2 = 1.0f;
                int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                fsa[] fsaVarArr = this.w1;
                if (i3 == 0) {
                    this.r1 = false;
                    int i4 = this.t1;
                    int[] iArr = this.p1;
                    iArr[m0 ? 1 : 0] = i4;
                    if (!m0) {
                        goa.A(i4);
                    } else if (Y(kraVar.F) >= 5) {
                        goa.E(this.t1);
                    }
                    for (int i5 = 0; i5 < kraVarArr.length; i5++) {
                        kra kraVar2 = kraVarArr[i5];
                        if (kraVar2 != null && kraVar2.h != null && (((i = kraVar2.F) == 0 || m0(i)) && (adapter = kraVarArr[i5].h.getAdapter()) != null)) {
                            int b = adapter.b();
                            if (i5 == 0) {
                                fsaVarArr[0].g(false);
                            }
                            kraVarArr[i5].n.setVisibility(8);
                            kraVarArr[i5].x.x1(iArr[m0 ? 1 : 0]);
                            kraVarArr[i5].h.d0();
                            kraVarArr[i5].h.invalidate();
                            if (adapter.b() == b) {
                                bm.Y3(kraVarArr[i5].h);
                            } else {
                                adapter.f();
                            }
                        }
                    }
                    if (this.s >= 0) {
                        for (int i6 = 0; i6 < kraVarArr.length; i6++) {
                            kra kraVar3 = kraVarArr[i6];
                            if (kraVar3.F == this.s1) {
                                View m = kraVar3.r.m(this.s);
                                if (m != null) {
                                    this.w = m.getTop();
                                }
                                kra kraVar4 = kraVarArr[i6];
                                kraVar4.x.g1(this.s, (-kraVar4.h.getPaddingTop()) + this.w);
                            }
                        }
                        return;
                    }
                    i1();
                } else if (f == 0.0f) {
                    this.r1 = false;
                    if (this.s1 == 0) {
                        fsaVarArr[0].g(false);
                    }
                    kraVar.n.setVisibility(8);
                    kraVar.h.invalidate();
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
                    ofFloat.addUpdateListener(new kqa(this, kraVar, (byte) 0));
                    ofFloat.addListener(new nr1(this, z, m0 ? 1 : 0, kraVar));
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
            kra[] kraVarArr = this.n0;
            if (i < kraVarArr.length) {
                int childCount = kraVarArr[i].h.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = kraVarArr[i].h.getChildAt(i2);
                    if (childAt instanceof ioa) {
                        ((ioa) childAt).b(false, z);
                    } else if (childAt instanceof tsa) {
                        ((tsa) childAt).i(false, z);
                    } else if (childAt instanceof loa) {
                        ((loa) childAt).f(false, z);
                    } else if (childAt instanceof eoa) {
                        ((eoa) childAt).e(false, z);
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
        ufb ufbVar;
        ufb ufbVar2;
        this.K1.a();
        yqa yqaVar = this.f0;
        if (yqaVar != null && (ufbVar2 = yqaVar.s) != null && ufbVar2 != null) {
            ufbVar2.z(yqaVar.w);
        }
        jpa jpaVar = this.h0;
        if (jpaVar != null && (ufbVar = jpaVar.s) != null && ufbVar != null) {
            ufbVar.z(jpaVar.w);
        }
        for (psa psaVar : this.r2.values()) {
            osa osaVar = psaVar.c;
            ufb ufbVar3 = osaVar.s;
            if (ufbVar3 != null && ufbVar3 != null) {
                ufbVar3.z(osaVar.w);
            }
        }
    }

    public final void P1(float f) {
        t7 t7Var = this.p0;
        if (t7Var == null) {
            return;
        }
        kra[] kraVarArr = this.n0;
        kra kraVar = kraVarArr[1];
        float f2 = 0.0f;
        if (kraVar != null && kraVar.F == 11) {
            f2 = 0.0f + f;
        }
        int i = 0;
        kra kraVar2 = kraVarArr[0];
        if (kraVar2 != null && kraVar2.F == 11) {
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
        kpa kpaVar;
        if (!o0()) {
            return hi6.M0(2131752992, null);
        }
        if (z && (kpaVar = this.a0) != null) {
            return kpaVar.getBotPreviewsSubtitle();
        }
        yqa yqaVar = this.f0;
        if (yqaVar != null && yqaVar.s != null) {
            i = 0;
            i2 = 0;
            for (int i3 = 0; i3 < yqaVar.s.i.size(); i3++) {
                ab7 ab7Var = (ab7) yqaVar.s.i.get(i3);
                TL_stories.StoryItem storyItem = ab7Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (ab7.M4(messageMedia.document)) {
                        i2++;
                    } else if (ab7Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        } else {
            i = 0;
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return hi6.M0(2131752992, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(hi6.G(i, "Images", new Object[0]));
        }
        if (i2 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(hi6.G(i2, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public final void Q0(int i, View view, ab7 ab7Var, int i2) {
        TLRPC.WebPage webPage;
        String str;
        char c;
        int i3;
        int i4;
        boolean z;
        if (ab7Var != null && !this.r1) {
            ppa ppaVar = this.c0;
            if (ppaVar == null || !ppaVar.f) {
                int i5 = 0;
                boolean z3 = false;
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                boolean z7 = false;
                i5 = 0;
                String str2 = null;
                ufb ufbVar = null;
                if (this.F1) {
                    int i6 = 8;
                    if (i2 != 8 || q()) {
                        if (ab7.B0(ab7Var.k) == this.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        SparseArray[] sparseArrayArr = this.c1;
                        if (sparseArrayArr[c].indexOfKey(ab7Var.f1()) >= 0) {
                            sparseArrayArr[c].remove(ab7Var.f1());
                            if (!ab7Var.s(null, false)) {
                                this.d1--;
                            }
                        } else {
                            if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                                sparseArrayArr[c].put(ab7Var.f1(), ab7Var);
                                if (!ab7Var.s(null, false)) {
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
                        if (view instanceof ioa) {
                            ioa ioaVar = (ioa) view;
                            if (sparseArrayArr[c].indexOfKey(ab7Var.f1()) >= 0) {
                                z3 = true;
                            }
                            ioaVar.b(z3, true);
                        } else if (view instanceof usa) {
                            usa usaVar = (usa) view;
                            if (sparseArrayArr[c].indexOfKey(ab7Var.f1()) >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            usaVar.b(0, z, true);
                        } else if (view instanceof loa) {
                            loa loaVar = (loa) view;
                            if (sparseArrayArr[c].indexOfKey(ab7Var.f1()) >= 0) {
                                z4 = true;
                            }
                            loaVar.f(z4, true);
                        } else if (view instanceof eoa) {
                            eoa eoaVar = (eoa) view;
                            if (sparseArrayArr[c].indexOfKey(ab7Var.f1()) >= 0) {
                                z5 = true;
                            }
                            eoaVar.e(z5, true);
                        } else if (view instanceof mz2) {
                            mz2 mz2Var = (mz2) view;
                            if (sparseArrayArr[c].indexOfKey(ab7Var.f1()) >= 0) {
                                z6 = true;
                            }
                            mz2Var.c(z6, true);
                        } else if (view instanceof tsa) {
                            tsa tsaVar = (tsa) view;
                            if (sparseArrayArr[c].indexOfKey(ab7Var.f1()) >= 0) {
                                z7 = true;
                            }
                            tsaVar.i(z7, true);
                        }
                    } else {
                        return;
                    }
                } else {
                    vpa vpaVar = this.u1;
                    fsa[] fsaVarArr = this.w1;
                    e eVar = this.y1;
                    if (i2 == 0) {
                        fsa fsaVar = fsaVarArr[i2];
                        int i7 = i - fsaVar.m;
                        if (i7 >= 0 && i7 < fsaVar.a.size()) {
                            PhotoViewer.r0().T1(null, eVar, null);
                            PhotoViewer.r0().n1(fsaVarArr[i2].a, i7, this.m1, this.f1, this.G, vpaVar);
                        }
                    } else if (i2 != 2 && i2 != 4) {
                        if (i2 == 5) {
                            PhotoViewer.r0().T1(null, eVar, null);
                            int indexOf = fsaVarArr[i2].a.indexOf(ab7Var);
                            if (indexOf < 0) {
                                PhotoViewer.r0().n1(io4.t(ab7Var), 0, 0L, 0L, 0L, vpaVar);
                            } else {
                                PhotoViewer.r0().n1(fsaVarArr[i2].a, indexOf, this.m1, this.f1, this.G, vpaVar);
                            }
                        } else if (i2 == 1) {
                            if (view instanceof ioa) {
                                ioa ioaVar2 = (ioa) view;
                                TLRPC.Document F0 = ab7Var.F0();
                                if (ioaVar2.H) {
                                    if (ab7Var.x()) {
                                        PhotoViewer.r0().T1(null, eVar, null);
                                        int indexOf2 = fsaVarArr[i2].a.indexOf(ab7Var);
                                        if (indexOf2 < 0) {
                                            PhotoViewer.r0().n1(io4.t(ab7Var), 0, 0L, 0L, 0L, vpaVar);
                                            return;
                                        }
                                        PhotoViewer.r0().n1(fsaVarArr[i2].a, indexOf2, this.m1, this.f1, this.G, vpaVar);
                                        return;
                                    }
                                    bm.t2(ab7Var, eVar.getParentActivity(), eVar);
                                } else if (!ioaVar2.G) {
                                    ab7 message = ioaVar2.getMessage();
                                    message.P = true;
                                    eVar.getFileLoader().Z(F0, message, 0, 0);
                                    ioaVar2.f(true);
                                } else {
                                    eVar.getFileLoader().g(F0);
                                    ioaVar2.f(true);
                                }
                            }
                        } else if (i2 == 3) {
                            try {
                                if (ab7.o1(ab7Var.k) != null) {
                                    webPage = ab7.o1(ab7Var.k).webpage;
                                } else {
                                    webPage = null;
                                }
                                if (webPage != null && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                                    if (webPage.cached_page != null) {
                                        LaunchActivity launchActivity = LaunchActivity.I1;
                                        if (launchActivity == null || launchActivity.O() == null || LaunchActivity.I1.O().k(ab7Var) == null) {
                                            eVar.createArticleViewer(false).L(ab7Var, null, null, null);
                                            return;
                                        }
                                        return;
                                    }
                                    String str3 = webPage.embed_url;
                                    if (str3 != null && str3.length() != 0) {
                                        jy3.D0(eVar, ab7Var, this.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                        return;
                                    }
                                    str = webPage.url;
                                } else {
                                    str = null;
                                }
                                if (str == null) {
                                    ArrayList arrayList = ((loa) view).F;
                                    if (arrayList.size() > 0) {
                                        str2 = ((CharSequence) arrayList.get(0)).toString();
                                    }
                                    str = str2;
                                }
                                if (str != null) {
                                    c1(str);
                                }
                            } catch (Exception e) {
                                bg4.g(e, true);
                            }
                        } else if (m0(i2)) {
                            nsa A1 = A1(i2);
                            if (A1 != null) {
                                ufbVar = A1.s;
                            }
                            if (ufbVar != null) {
                                nmb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                                Context context = getContext();
                                int f1 = ab7Var.f1();
                                jgb a = jgb.a(this.n0[0].h);
                                a.e = new tn9(ufbVar, (byte) 29);
                                if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                                    i5 = bm.M(68.0f);
                                }
                                a.s += i5;
                                orCreateStoryViewer.G(context, f1, ufbVar, a);
                            } else {
                                return;
                            }
                        }
                    } else if (view instanceof eoa) {
                        ((eoa) view).a();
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
        kra kraVar = this.n0[1];
        if (kraVar == null || kraVar.F != 11) {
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
        scaleX.scaleY(f3).withEndAction(new zoa(this, z, (byte) 0)).setDuration(420L).setInterpolator(f73.h).start();
    }

    public final kra R(int i) {
        int i2 = 0;
        while (true) {
            kra[] kraVarArr = this.n0;
            if (i2 < kraVarArr.length) {
                kra kraVar = kraVarArr[i2];
                if (kraVar != null && kraVar.F == i) {
                    return kraVar;
                }
                i2++;
            } else {
                return null;
            }
        }
    }

    public final boolean R0(ab7 ab7Var, View view, int i, boolean z) {
        ppa ppaVar;
        char c;
        int i2;
        int i3;
        final TL_stories.StoryItem storyItem;
        yqa yqaVar;
        ufb ufbVar;
        if (!this.F1) {
            e eVar = this.y1;
            if (eVar.getParentActivity() != null && ab7Var != null && ((ppaVar = this.c0) == null || !ppaVar.f)) {
                bm.w1(eVar.getParentActivity().getCurrentFocus());
                long j = this.m1;
                int i4 = 8;
                if (z && ((x0(getClosestTab()) || getClosestTab() == 8) && !this.F1)) {
                    if (view instanceof tsa) {
                        tsa tsaVar = (tsa) view;
                        tsaVar.k(tsaVar.r, tsaVar.n, true);
                    }
                    TL_stories.StoryItem storyItem2 = ab7Var.l;
                    if (storyItem2 != null) {
                        HashSet hashSet = new HashSet();
                        ArrayList<Integer> arrayList = storyItem2.albums;
                        if (arrayList != null) {
                            hashSet.addAll(arrayList);
                        }
                        boolean x0 = x0(getClosestTab());
                        s06 L = s06.L(eVar, view);
                        s06 M = L.M();
                        M.b(2131231246, hi6.M0(2131753742, null), new uo1(L, (byte) 0), false);
                        M.k();
                        s06.e(M, getStoriesController().A(j, true), hashSet, true, new eq9((Object) this, (Object) storyItem2, L, (byte) 24), new tv0(this, hashSet, storyItem2, L, (byte) 22));
                        L.b(2131231773, hi6.M0(2131744365, null), new j20(L, M, (byte) 12), false);
                        L.k();
                        L.b(2131232367, hi6.M0(2131744349, null), new pla(this, ab7Var, view, i, (byte) 4), false);
                        if (x0) {
                            int x1 = x1(getClosestTab());
                            String v = getStoriesController().v(x1, j);
                            L.b(2131232808, hi6.M0(2131744350, null), new toa(this, x1, (byte) 4), false);
                            storyItem = storyItem2;
                            L.b(2131232339, hi6.M0(2131744351, null), new pla(this, x1, storyItem, v, (byte) 5), false);
                        } else {
                            storyItem = storyItem2;
                            if (getClosestTab() == 8 && (yqaVar = this.f0) != null && (ufbVar = yqaVar.s) != null) {
                                if (ufbVar.m(storyItem.id)) {
                                    L.b(2131231007, hi6.M0(2131744347, null), new Runnable(this) {
                                        public final qsa b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            qsa qsaVar = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qsaVar.I1, qsaVar.getContext());
                                                    String M0 = hi6.M0(2131751446, null);
                                                    de deVar = alertDialog$Builder.a;
                                                    deVar.S = M0;
                                                    deVar.U = hi6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(hi6.M0(2131751557, null), new fpa(qsaVar, storyItem3));
                                                    alertDialog$Builder.g(hi6.M0(2131752564, null), new jja((byte) 6));
                                                    deVar.show();
                                                    deVar.i();
                                                    return;
                                                case 1:
                                                    qsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    qsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    qsaVar.G0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                } else {
                                    L.b(2131231003, hi6.M0(2131744352, null), new Runnable(this) {
                                        public final qsa b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            qsa qsaVar = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qsaVar.I1, qsaVar.getContext());
                                                    String M0 = hi6.M0(2131751446, null);
                                                    de deVar = alertDialog$Builder.a;
                                                    deVar.S = M0;
                                                    deVar.U = hi6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(hi6.M0(2131751557, null), new fpa(qsaVar, storyItem3));
                                                    alertDialog$Builder.g(hi6.M0(2131752564, null), new jja((byte) 6));
                                                    deVar.show();
                                                    deVar.i();
                                                    return;
                                                case 1:
                                                    qsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    qsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    qsaVar.G0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                }
                            }
                            L.b(2131232061, hi6.M0(2131744357, null), new Runnable(this) {
                                public final qsa b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stories.StoryItem storyItem3 = storyItem;
                                    qsa qsaVar = this.b;
                                    switch (b) {
                                        case 0:
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qsaVar.I1, qsaVar.getContext());
                                            String M0 = hi6.M0(2131751446, null);
                                            de deVar = alertDialog$Builder.a;
                                            deVar.S = M0;
                                            deVar.U = hi6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                            alertDialog$Builder.j(hi6.M0(2131751557, null), new fpa(qsaVar, storyItem3));
                                            alertDialog$Builder.g(hi6.M0(2131752564, null), new jja((byte) 6));
                                            deVar.show();
                                            deVar.i();
                                            return;
                                        case 1:
                                            qsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                            return;
                                        case 2:
                                            qsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                            return;
                                        default:
                                            qsaVar.G0(storyItem3);
                                            return;
                                    }
                                }
                            }, false);
                        }
                        L.b(2131232118, hi6.M0(2131751557, null), new Runnable(this) {
                            public final qsa b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r3;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                qsa qsaVar = this.b;
                                switch (b) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qsaVar.I1, qsaVar.getContext());
                                        String M0 = hi6.M0(2131751446, null);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.S = M0;
                                        deVar.U = hi6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(hi6.M0(2131751557, null), new fpa(qsaVar, storyItem3));
                                        alertDialog$Builder.g(hi6.M0(2131752564, null), new jja((byte) 6));
                                        deVar.show();
                                        deVar.i();
                                        return;
                                    case 1:
                                        qsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        return;
                                    case 2:
                                        qsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        return;
                                    default:
                                        qsaVar.G0(storyItem3);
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
                    if (ab7.B0(ab7Var.k) == j) {
                        c = 0;
                    } else {
                        c = 1;
                    }
                    SparseArray[] sparseArrayArr = this.c1;
                    sparseArrayArr[c].put(ab7Var.f1(), ab7Var);
                    if (!ab7Var.s(null, false)) {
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
                    if (view instanceof ioa) {
                        ((ioa) view).b(true, true);
                    } else if (view instanceof usa) {
                        ((usa) view).b(i, true, true);
                    } else if (view instanceof loa) {
                        ((loa) view).f(true, true);
                    } else if (view instanceof eoa) {
                        ((eoa) view).e(true, true);
                    } else if (view instanceof mz2) {
                        ((mz2) view).c(true, true);
                    } else if (view instanceof tsa) {
                        ((tsa) view).i(true, true);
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
        ufb ufbVar;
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
                    ab7 ab7Var = (ab7) sparseArrayArr[0].valueAt(i3);
                    yqa yqaVar = this.f0;
                    if (yqaVar != null && (ufbVar = yqaVar.s) != null && !ufbVar.m(ab7Var.f1())) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qsa.S1(boolean):void");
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
        kra kraVar;
        int i;
        int i2;
        kra kraVar2;
        int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        kra[] kraVarArr = this.n0;
        if (i3 != 0 || kraVarArr[1].getVisibility() == 0) {
            if (this.k1) {
                kraVarArr[0].setTranslationX((-f) * kraVar2.getMeasuredWidth());
                kraVarArr[1].setTranslationX(kraVarArr[0].getMeasuredWidth() - (kraVarArr[0].getMeasuredWidth() * f));
            } else {
                kraVarArr[0].setTranslationX(kraVar.getMeasuredWidth() * f);
                kraVarArr[1].setTranslationX((kraVarArr[0].getMeasuredWidth() * f) - kraVarArr[0].getMeasuredWidth());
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
                kra kraVar3 = kraVarArr[0];
                kraVarArr[0] = kraVarArr[1];
                kraVarArr[1] = kraVar3;
                kraVar3.setVisibility(8);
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
            kra[] kraVarArr = this.n0;
            boolean z = false;
            kra kraVar = kraVarArr[0];
            if (kraVar != null) {
                int i = kraVar.F;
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
                        goa.A(T);
                    } else if (Y(kraVarArr[0].F) >= 5 || x0(kraVarArr[0].F)) {
                        goa.E(T);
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
            kra[] kraVarArr = this.n0;
            boolean z = false;
            kra kraVar = kraVarArr[0];
            if (kraVar != null) {
                if (!this.n1 || !m0(kraVar.F)) {
                    int i = kraVarArr[0].F;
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
                            goa.A(T);
                        } else if (Y(kraVarArr[0].F) >= 5 || x0(kraVarArr[0].F)) {
                            goa.E(T);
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
        kra[] kraVarArr = this.n0;
        kra kraVar = kraVarArr[1];
        if (kraVar != null && h0(kraVar.F)) {
            f2 = 0.0f + f;
        }
        kra kraVar2 = kraVarArr[0];
        if (kraVar2 != null && h0(kraVar2.F)) {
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
        lsa lsaVar = this.h0.x;
        if (lsaVar != null) {
            if (z && getClosestTab() == 9) {
                z5 = true;
            } else {
                z5 = false;
            }
            lsaVar.b(z5);
        }
        lsa lsaVar2 = this.f0.x;
        if (lsaVar2 != null) {
            if (z && getClosestTab() == 8) {
                z4 = true;
            } else {
                z4 = false;
            }
            lsaVar2.b(z4);
        }
        for (psa psaVar : this.r2.values()) {
            osa osaVar = psaVar.c;
            if (osaVar.s != null) {
                lsa lsaVar3 = osaVar.x;
                if (z && getClosestTab() == psaVar.a) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                lsaVar3.b(z3);
            }
        }
        t7 t7Var = this.q0;
        if (t7Var != null) {
            iqa iqaVar = this.M0;
            if (iqaVar != null && iqaVar.a() && getSelectedTab() == 11) {
                i = 2131745508;
            } else {
                i = 2131745476;
            }
            t7Var.setSearchFieldHint(hi6.M0(i, null));
        }
        D();
        C(true, true);
    }

    public final float X(float f) {
        float f2 = 0.0f;
        if (n0()) {
            return 0.0f;
        }
        kra[] kraVarArr = this.n0;
        kra kraVar = kraVarArr[1];
        if (kraVar != null && t0(kraVar.F) && kraVarArr[1].F != 11) {
            f2 = 0.0f + f;
        }
        kra kraVar2 = kraVarArr[0];
        if (kraVar2 != null && t0(kraVar2.F) && kraVarArr[0].F != 11) {
            return (1.0f - f) + f2;
        }
        return f2;
    }

    public void X0(float f) {
        O0();
    }

    public final int Y(int i) {
        nsa A1;
        ufb ufbVar;
        if (m0(i) && (A1 = A1(i)) != null && (ufbVar = A1.s) != null) {
            return ufbVar.g();
        }
        return 0;
    }

    public final void Y0(int i, long j, e eVar) {
        new iba(eVar, j, this.p1[1], new qt7(this, j, i, (byte) 2)).show();
    }

    public final int Z(int i) {
        float f;
        ppa ppaVar = this.c0;
        if (ppaVar != null && (x0(i) || i == 8)) {
            f = ppaVar.getVisibilityFactor() * bm.M(40.0f);
        } else {
            f = 0.0f;
        }
        return (int) f;
    }

    public final void Z0(int i, long j, e eVar) {
        dk.s0(eVar, hi6.M0(2131751557, null), bm.V2(hi6.a0(null, null, 2131744355, getStoriesController().v(i, j))), hi6.M0(2131751557, null), true, new ld2(this, j, i, (byte) 5));
    }

    public final void a1(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        yxb resourceProvider = eVar.getResourceProvider();
        fg fgVar = new fg(this, j, i, (byte) 6);
        Pattern pattern = dk.a;
        dk.O(context, eVar, hi6.M0(2131744342, null), hi6.M0(2131744341, null), hi6.M0(2131744340, null), v, 12, hi6.M0(2131745920, null), resourceProvider, fgVar);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.ui));
        hashSet.add(Integer.valueOf(cyb.X5));
        hashSet.add(Integer.valueOf(cyb.si));
        hashSet.add(Integer.valueOf(cyb.ti));
        hashSet.add(Integer.valueOf(cyb.E6));
        hashSet.add(Integer.valueOf(cyb.D6));
        hashSet.add(Integer.valueOf(cyb.t6));
        hashSet.add(Integer.valueOf(cyb.kj));
        hashSet.add(Integer.valueOf(cyb.ri));
        hashSet.add(Integer.valueOf(cyb.u6));
        hashSet.add(Integer.valueOf(cyb.D7));
        hashSet.add(Integer.valueOf(cyb.T8));
        hashSet.add(Integer.valueOf(cyb.R8));
        hashSet.add(Integer.valueOf(cyb.s6));
        hashSet.add(Integer.valueOf(cyb.g6));
        hashSet.add(Integer.valueOf(cyb.di));
        hashSet.add(Integer.valueOf(cyb.Y6));
        hashSet.add(Integer.valueOf(cyb.Z6));
        hashSet.add(Integer.valueOf(cyb.X6));
        hashSet.add(Integer.valueOf(cyb.r7));
        hashSet.add(Integer.valueOf(cyb.n7));
        hashSet.add(Integer.valueOf(cyb.q7));
        hashSet.add(Integer.valueOf(cyb.Vd));
        hashSet.add(Integer.valueOf(cyb.hd));
    }

    public final void b1(int i, boolean z) {
        kra[] kraVarArr = this.n0;
        if (kraVarArr[0].F == i) {
            return;
        }
        kra kraVar = kraVarArr[1];
        kraVar.F = i;
        kraVar.setVisibility(0);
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
            kra[] kraVarArr = this.n0;
            if (i2 >= kraVarArr.length) {
                break;
            }
            kra kraVar = kraVarArr[i2];
            if (kraVar != null) {
                int i4 = kraVar.F;
                if ((z && i == 8 && x0(i4)) || i4 == i) {
                    i3++;
                    width = kraVarArr[i2].getTranslationX();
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
            kra[] kraVarArr = this.n0;
            if (i2 < kraVarArr.length) {
                kra kraVar = kraVarArr[i2];
                if (kraVar != null) {
                    int i3 = kraVar.F;
                    if ((z && i == 8 && x0(i3)) || i3 == i) {
                        f = (1.0f - Math.abs(kraVarArr[i2].getTranslationX() / getWidth())) + f;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qsa.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        lqa lqaVar = this.L0;
        if (lqaVar != null) {
            canvas.save();
            canvas.translate(lqaVar.getX(), lqaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        hqa hqaVar = this.U0;
        if (hqaVar != null) {
            int i = hqaVar.U;
            if ((i == 3 || i == 1) && this.S0 == null) {
                canvas.save();
                canvas.translate(hqaVar.getX(), hqaVar.getY());
                hqaVar.setDrawOverlay(true);
                hqaVar.draw(canvas);
                hqaVar.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.h2 && (view instanceof kra) && this.l2 < this.j2) {
            canvas.save();
            canvas.clipRect(0, -this.l2, getWidth(), getHeight() + this.k2);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        } else if (view == this.U0 && this.S0 == null) {
            canvas.save();
            kra[] kraVarArr = this.n0;
            float top = kraVarArr[0].getTop();
            ppa ppaVar = this.c0;
            if (ppaVar != null && ((i = kraVarArr[0].F) == 8 || x0(i))) {
                top -= ppaVar.getVisualHeight();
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
        yxb yxbVar = this.I1;
        if (yxbVar != null) {
            return yxbVar.i(i);
        }
        return cyb.v0(null, i, false);
    }

    public final void e1(ArrayList arrayList, boolean z) {
        boolean z3;
        boolean z4;
        yqa yqaVar = this.f0;
        if (yqaVar != null && yqaVar.s != null) {
            e eVar = this.y1;
            if (z && arrayList.size() > eVar.getMessagesController().n4.y2.f()) {
                o40.w(hi6.G(eVar.getMessagesController().n4.y2.f(), "StoriesPinLimit", new Object[0]), m41.b0(eVar), 2131623982, 36);
                return;
            }
            ufb ufbVar = yqaVar.s;
            int i = ufbVar.c;
            ArrayList arrayList2 = ufbVar.g;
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
            if (arrayList3.size() > lj7.s1(i).n4.y2.f()) {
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
                    ufbVar.d(true);
                    TL_stories.TL_togglePinnedToTop tL_togglePinnedToTop = new TL_stories.TL_togglePinnedToTop();
                    tL_togglePinnedToTop.id.addAll(arrayList2);
                    tL_togglePinnedToTop.peer = lj7.s1(i).j1(ufbVar.d);
                    ConnectionsManager.getInstance(i).sendRequest(tL_togglePinnedToTop, new eh2((byte) 11));
                }
                z5 = z3;
            }
            if (z5) {
                o40.w(hi6.G(eVar.getMessagesController().n4.y2.f(), "StoriesPinLimit", new Object[0]), m41.b0(eVar), 2131623982, 36);
            } else if (z) {
                m41.b0(eVar).I(2131624056, bm.V2(hi6.G(arrayList.size(), "StoriesPinned", new Object[0])), hi6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
            } else {
                o40.w(hi6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), m41.b0(eVar), 2131624062, 36);
            }
        }
    }

    public final void f(View view) {
        kra[] kraVarArr = this.n0;
        addView(view, Math.max(indexOfChild(kraVarArr[0]), indexOfChild(kraVarArr[1])) + 1, h3f.e(-1, 0, 48));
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
        kra kraVar;
        kpa kpaVar;
        int i2;
        int i3;
        int closestTab = getClosestTab();
        lqa lqaVar = this.L0;
        SparseIntArray sparseIntArray = lqaVar.P;
        int i4 = lqaVar.n;
        int i5 = -1;
        if (z) {
            i = 1;
        } else {
            i = -1;
        }
        int i6 = sparseIntArray.get(i4 + i, -1);
        ppa ppaVar = this.c0;
        if (ppaVar != null) {
            if (!x0(closestTab) && closestTab != 8) {
                if (x0(i6) || i6 == 8) {
                    i5 = ppaVar.getCurrentAlbumId();
                }
            } else {
                ctc ctcVar = ppaVar.b;
                SparseIntArray sparseIntArray2 = ctcVar.c0;
                int i7 = ctcVar.G;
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
                kra[] kraVarArr = this.n0;
                kra kraVar2 = kraVarArr[0];
                if (kraVar2 != null && kraVar2.F == 13 && (kpaVar = this.a0) != null) {
                    ds0 ds0Var = kpaVar.n;
                    if (!z) {
                    }
                }
                kra kraVar3 = kraVarArr[0];
                lpa lpaVar = this.b0;
                if (kraVar3 != null && kraVar3.F == 14 && lpaVar != null) {
                    ds0 ds0Var2 = lpaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.F1 || (kraVar = kraVarArr[0]) == null || kraVar.F != 13) && ((lpaVar == null || !lpaVar.h()) && (ppaVar == null || !ppaVar.f))) {
                    L1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    j0();
                    this.B1 = false;
                    this.A1 = true;
                    this.C1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    lqaVar.setEnabled(false);
                    kra kraVar4 = kraVarArr[1];
                    kraVar4.F = i6;
                    kraVar4.setVisibility(0);
                    this.k1 = z;
                    E1(true);
                    if (z) {
                        kraVarArr[1].setTranslationX(kraVarArr[0].getMeasuredWidth());
                    } else {
                        kraVarArr[1].setTranslationX(-kraVarArr[0].getMeasuredWidth());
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
                spannableStringBuilder.append((CharSequence) hi6.M0(2131746344, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.c2.setSpan(new ip2(2131231151, 0), 0, 1, 33);
                this.c2.append((CharSequence) "  ").append((CharSequence) hi6.M0(2131744369, null));
            }
        }
        return this.c2;
    }

    public final boolean g0() {
        SparseArray[] sparseArrayArr;
        ab7 ab7Var;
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
                if (num.intValue() > 0 && (ab7Var = (ab7) sparseArrayArr[i].get(num.intValue())) != null && (message = ab7Var.k) != null && message.noforwards) {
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

    public SparseArray<ab7> getActionModeSelected() {
        return this.c1[0];
    }

    public float getBottomButtonStoriesVisibility() {
        kra kraVar;
        kra kraVar2;
        boolean z;
        boolean z3;
        ufb ufbVar;
        ufb ufbVar2;
        float f = 1.0f;
        kra[] kraVarArr = this.n0;
        if (kraVarArr != null && (kraVar = kraVarArr[0]) != null && (kraVar2 = kraVarArr[1]) != null && kraVar.w != null && kraVar2.w != null) {
            int i = kraVar.F;
            int i2 = kraVar2.F;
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
                float visibilityFactor = 1.0f - kraVarArr[0].w.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - kraVarArr[1].w.getVisibilityFactor();
                nsa A1 = A1(kraVarArr[0].F);
                if (i == 8 || (A1 != null && (ufbVar2 = A1.s) != null && ufbVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                nsa A12 = A1(i2);
                if (i2 != 8 && (A12 == null || (ufbVar = A12.s) == null || ufbVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z3) {
                    f = visibilityFactor;
                }
                return bm.U1(visibilityFactor, f, Math.abs(kraVarArr[0].getTranslationX() / kraVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        kra[] kraVarArr = this.n0;
        kra kraVar = kraVarArr[1];
        if (kraVar != null && kraVar.getVisibility() == 0) {
            if (this.j1 && !this.l1) {
                return kraVarArr[1].F;
            }
            if (Math.abs(kraVarArr[1].getTranslationX()) < kraVarArr[1].getMeasuredWidth() / 2.0f) {
                return kraVarArr[1].F;
            }
        }
        return getSelectedTab();
    }

    public dg9 getCurrentListView() {
        wqa wqaVar;
        kra kraVar = this.n0[0];
        int i = kraVar.F;
        if (i == 13) {
            return this.a0.getCurrentListView();
        }
        if (i == 14) {
            return this.b0.getCurrentListView();
        }
        if (i == 12 && (wqaVar = this.W) != null) {
            return wqaVar.a.A0;
        }
        return kraVar.h;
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

    public gb9 getSearchOptionsItem() {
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
        ppa ppaVar = this.c0;
        if (ppaVar != null && currentTabId == 8) {
            int currentAlbumId = ppaVar.getCurrentAlbumId();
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
            kra[] kraVarArr = this.n0;
            if (i < kraVarArr.length) {
                kra kraVar = kraVarArr[i];
                if (kraVar != null) {
                    f = ((1.0f - Math.abs(kraVar.getTranslationX() / getWidth())) * kraVar.F) + f;
                }
                i++;
            } else {
                return f;
            }
        }
    }

    public ArrayList<gzb> getThemeDescriptions() {
        ArrayList<gzb> arrayList = new ArrayList<>();
        arrayList.add(new gzb(this.D0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.t6));
        int i = cyb.t8;
        arrayList.add(new gzb(this.o0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i));
        t7 t7Var = this.x0;
        if (t7Var != null) {
            arrayList.add(new gzb(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i));
        }
        t7 t7Var2 = this.w0;
        if (t7Var2 != null) {
            arrayList.add(new gzb(t7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i));
        }
        Drawable[] drawableArr = {this.G0};
        int i2 = cyb.s8;
        ImageView imageView = this.F0;
        arrayList.add(new gzb(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (fzb) null, i2));
        arrayList.add(new gzb(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i));
        arrayList.add(new gzb(this.E0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.X5));
        arrayList.add(new gzb(this.L0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (fzb) null, cyb.pi));
        lqa lqaVar = this.L0;
        arrayList.add(new gzb(lqaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.oi));
        arrayList.add(new gzb(lqaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.ni));
        arrayList.add(new gzb(lqaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.qi));
        hqa hqaVar = this.U0;
        if (hqaVar != null) {
            arrayList.add(new gzb(hqaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (fzb) null, cyb.p7));
            arrayList.add(new gzb(hqaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (fzb) null, cyb.o7));
            arrayList.add(new gzb(hqaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (fzb) null, cyb.s7));
            arrayList.add(new gzb(hqaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (fzb) null, cyb.u7));
        }
        final int i3 = 0;
        while (true) {
            kra[] kraVarArr = this.n0;
            if (i3 < kraVarArr.length) {
                fzb fzbVar = new fzb() {
                    @Override
                    public final void b() {
                        kra[] kraVarArr2 = qsa.this.n0;
                        int i4 = i3;
                        tpa tpaVar = kraVarArr2[i4].h;
                        if (tpaVar != null) {
                            int childCount = tpaVar.getChildCount();
                            for (int i5 = 0; i5 < childCount; i5++) {
                                View childAt = kraVarArr2[i4].h.getChildAt(i5);
                                if (childAt instanceof usa) {
                                    usa usaVar = (usa) childAt;
                                    for (int i6 = 0; i6 < 6; i6++) {
                                        usaVar.a[i6].e.invalidate();
                                    }
                                } else if (childAt instanceof g49) {
                                    ((g49) childAt).A(0);
                                } else if (childAt instanceof alc) {
                                    ((alc) childAt).i(0);
                                }
                            }
                        }
                    }

                    @Override
                    public final void a(float f) {
                    }
                };
                arrayList.add(new gzb(kraVarArr[i3].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.m8));
                arrayList.add(new gzb(kraVarArr[i3].h, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.c6));
                arrayList.add(new gzb(kraVarArr[i3].w, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.W6));
                int i4 = cyb.b6;
                arrayList.add(new gzb(kraVarArr[i3].h, 0, new Class[]{mh6.class}, new String[]{"progressBar"}, (Drawable[]) null, (fzb) null, i4));
                arrayList.add(new gzb(kraVarArr[i3].h, 0, new Class[]{alc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, fzbVar, cyb.h6));
                arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, fzbVar, cyb.I7));
                arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, fzbVar, cyb.J7));
                arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, fzbVar, cyb.K7));
                arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, fzbVar, cyb.L7));
                arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, fzbVar, cyb.M7));
                arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, fzbVar, cyb.N7));
                arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, fzbVar, cyb.O7));
                int i5 = cyb.c7;
                arrayList.add(new gzb(kraVarArr[i3].h, 8192, new Class[]{ioa.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, i5));
                int i6 = cyb.e7;
                arrayList.add(new gzb(kraVarArr[i3].h, 16384, new Class[]{ioa.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, i6));
                arrayList.add(new gzb(kraVarArr[i3].h, 8, new Class[]{ioa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (fzb) null, cyb.ij));
                arrayList.add(new gzb(kraVarArr[i3].h, 0, new Class[]{mh6.class}, new String[]{"progressBar"}, (Drawable[]) null, (fzb) null, i4));
                arrayList.add(new gzb(kraVarArr[i3].h, 8192, new Class[]{eoa.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, i5));
                arrayList.add(new gzb(kraVarArr[i3].h, 16384, new Class[]{eoa.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, i6));
                arrayList.add(new gzb(kraVarArr[i3].h, 8192, new Class[]{loa.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, i5));
                arrayList.add(new gzb(kraVarArr[i3].h, 16384, new Class[]{loa.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, i6));
                arrayList.add(new gzb(kraVarArr[i3].h, 8192, new Class[]{usa.class}, (Paint) null, (Drawable[]) null, fzbVar, i5));
                arrayList.add(new gzb(kraVarArr[i3].h, 16384, new Class[]{usa.class}, (Paint) null, (Drawable[]) null, fzbVar, i6));
                arrayList.add(new gzb(kraVarArr[i3].h, 0, new Class[]{mz2.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (fzb) null, cyb.ui));
                arrayList.add(new gzb(kraVarArr[i3].h, 8192, new Class[]{mz2.class}, (Paint) null, (Drawable[]) null, fzbVar, i5));
                arrayList.add(new gzb(kraVarArr[i3].h, 16384, new Class[]{mz2.class}, (Paint) null, (Drawable[]) null, fzbVar, i6));
                arrayList.add(new gzb(kraVarArr[i3].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.B0}, (fzb) null, cyb.V6));
                arrayList.add(new gzb(kraVarArr[i3].w.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.A6));
                arrayList.add(new gzb(kraVarArr[i3].w.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.s6));
                i3++;
            } else {
                return arrayList;
            }
        }
    }

    public int getTopPanelShift() {
        return this.u2;
    }

    public final void h(ora oraVar, e eVar, long j, int i) {
        String K;
        if (j > 0) {
            K = rlc.p(lj7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j)));
        } else {
            K = bf2.K(lj7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j)), false);
        }
        if (K == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        d37.u(sb, lj7.s1(eVar.getCurrentAccount()).P2, "/", K, "/a/");
        sb.append(i);
        String sb2 = sb.toString();
        oraVar.e2(2131231765, new eq9(this, sb2, eVar, (byte) 23), hi6.M0(2131744348, null), false, true);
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

    public final void h1(ig9 ig9Var) {
        if (ig9Var instanceof ksa) {
            ArrayList arrayList = this.H0;
            ArrayList arrayList2 = this.I0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
        } else if (ig9Var == this.P) {
            ArrayList arrayList3 = this.J0;
            ArrayList arrayList4 = this.K0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
        } else {
            zra zraVar = this.Q;
            if (ig9Var == zraVar) {
                zraVar.r = null;
            }
        }
    }

    public final void i(ora oraVar) {
        float f;
        final View[] viewArr = {oraVar.e2(2131232448, new Runnable(this) {
            public final qsa b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                qsa qsaVar = this.b;
                switch (b) {
                    case 0:
                        qsaVar.T1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        qsaVar.U1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, hi6.M0(2131748368, null), false, false), oraVar.e2(2131232449, new Runnable(this) {
            public final qsa b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                qsa qsaVar = this.b;
                switch (b) {
                    case 0:
                        qsaVar.T1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        qsaVar.U1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, hi6.M0(2131748367, null), false, false)};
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
        lpa lpaVar = this.b0;
        if (lpaVar != null && lpaVar.h()) {
            return lpaVar.g();
        }
        ppa ppaVar = this.c0;
        if (ppaVar != null && ppaVar.f) {
            if (!ppaVar.a()) {
                nsa reorderingAlbumAdapter = getReorderingAlbumAdapter();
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
            kra[] kraVarArr = this.n0;
            if (i2 < kraVarArr.length) {
                tpa tpaVar = kraVarArr[i2].h;
                if (tpaVar != null) {
                    int i3 = 0;
                    int i4 = 0;
                    for (int i5 = 0; i5 < tpaVar.getChildCount(); i5++) {
                        View childAt = tpaVar.getChildAt(i5);
                        if (childAt instanceof tsa) {
                            tsa tsaVar = (tsa) childAt;
                            int messageId = tsaVar.getMessageId();
                            i4 = tsaVar.getTop();
                            i3 = messageId;
                        }
                        if (childAt instanceof ioa) {
                            ioa ioaVar = (ioa) childAt;
                            int f1 = ioaVar.getMessage().f1();
                            i4 = ioaVar.getTop();
                            i3 = f1;
                        }
                        if (childAt instanceof eoa) {
                            eoa eoaVar = (eoa) childAt;
                            i3 = eoaVar.getMessage().f1();
                            i4 = eoaVar.getTop();
                        }
                        if (i3 != 0) {
                            break;
                        }
                    }
                    if (i3 != 0) {
                        int i6 = kraVarArr[i2].F;
                        int i7 = -1;
                        if (m0(i6)) {
                            nsa A1 = A1(i6);
                            if (A1 != null && A1.s != null) {
                                int i8 = 0;
                                while (true) {
                                    if (i8 >= A1.s.i.size()) {
                                        break;
                                    } else if (i3 == ((ab7) A1.s.i.get(i8)).f1()) {
                                        i7 = i8;
                                        break;
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                            i = i7;
                        } else if (i6 >= 0) {
                            fsa[] fsaVarArr = this.w1;
                            if (i6 < fsaVarArr.length) {
                                int i9 = 0;
                                while (true) {
                                    if (i9 >= fsaVarArr[i6].a.size()) {
                                        break;
                                    } else if (i3 == ((ab7) fsaVarArr[i6].a.get(i9)).f1()) {
                                        i7 = i9;
                                        break;
                                    } else {
                                        i9++;
                                    }
                                }
                                i = fsaVarArr[i6].m + i7;
                            }
                        }
                        if (i7 >= 0) {
                            ((nb6) tpaVar.getLayoutManager()).g1(i, (-kraVarArr[i2].h.getPaddingTop()) + i4);
                            if (this.r1) {
                                kra kraVar = kraVarArr[i2];
                                kraVar.r.g1(i, (-kraVar.h.getPaddingTop()) + i4);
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

    public final void j(tpa tpaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = tpaVar.getChildCount();
        qo4 qo4Var = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = tpaVar.getChildAt(i2);
            if (childAt instanceof qo4) {
                qo4Var = childAt;
            }
        }
        if (qo4Var != null) {
            tpaVar.removeView(qo4Var);
        }
        getViewTreeObserver().addOnPreDrawListener(new qqa(this, tpaVar, sparseBooleanArray, qo4Var, i));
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
        this.O0.addListener(new oqa(this, (byte) 0));
        this.O0.start();
    }

    public final void j1(int i) {
        lqa lqaVar;
        if (!this.R1 && (lqaVar = this.L0) != null) {
            lqaVar.h(null, i, lqaVar.Q.get(i));
        }
    }

    @Override
    public final void k(ki3 ki3Var) {
        int i;
        e eVar = this.y1;
        if (eVar != null && eVar.getMessagesController().O1().J(ki3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            nmb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
            Context context = eVar.getContext();
            long dialogId = ki3Var.getDialogId();
            jgb a = jgb.a((dg9) ki3Var.getParent());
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
        lqa lqaVar = this.L0;
        if (lqaVar != null) {
            if (x0(i)) {
                i2 = 8;
            } else {
                i2 = i;
            }
            lqaVar.j(f, i2);
        }
        ppa ppaVar = this.c0;
        if (ppaVar != null) {
            ctc ctcVar = ppaVar.b;
            if (x0(i)) {
                ctcVar.h(f, x1(i));
            } else if (i == 8) {
                ctcVar.h(f, 0);
            }
        }
    }

    @Override
    public final boolean l() {
        return false;
    }

    public boolean l0() {
        return !(this instanceof al5);
    }

    public final void l1(ArrayList arrayList, TLRPC.ChatFull chatFull) {
        int i = 0;
        while (true) {
            kra[] kraVarArr = this.n0;
            if (i < kraVarArr.length) {
                kra kraVar = kraVarArr[i];
                if (kraVar.F != 7 || kraVar.h.getAdapter() == null || kraVarArr[i].h.getAdapter().b() == 0 || this.y1.getMessagesController().O1().j.size() <= 0) {
                    i++;
                } else {
                    return;
                }
            } else {
                if (this.G == 0) {
                    cra craVar = this.d0;
                    craVar.d = chatFull;
                    craVar.e = arrayList;
                }
                S1(true);
                for (int i2 = 0; i2 < kraVarArr.length; i2++) {
                    kra kraVar2 = kraVarArr[i2];
                    if (kraVar2.F == 7 && kraVar2.h.getAdapter() != null) {
                        bm.s2(kraVarArr[i2].h);
                    }
                }
                return;
            }
        }
    }

    public final void m(boolean z) {
        int i;
        gb9 gb9Var = this.v0;
        if (gb9Var != null && this.b2 != z) {
            this.b2 = z;
            if (!z && gb9Var.getAnimatedDrawable().b0 < 20) {
                gb9Var.getAnimatedDrawable().L(0);
            } else {
                db9 animatedDrawable = gb9Var.getAnimatedDrawable();
                if (this.b2) {
                    i = 50;
                } else {
                    i = 100;
                }
                animatedDrawable.L(i);
            }
            gb9Var.getAnimatedDrawable().start();
        }
    }

    public final void m1(int i, int i2, int i3, int i4) {
        kra[] kraVarArr;
        boolean z;
        boolean z3;
        this.h2 = true;
        this.i2 = i;
        this.j2 = i2;
        this.k2 = i3;
        this.d2 = i4;
        p();
        lpa lpaVar = this.b0;
        if (lpaVar != null) {
            if (lpaVar.N != i2 || lpaVar.O != i3) {
                lpaVar.N = i2;
                lpaVar.O = i3;
                if (i2 == 0 && i3 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                lpaVar.setClipChildren(z);
                ds0 ds0Var = lpaVar.h;
                if (i2 == 0 && i3 == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ds0Var.setClipChildren(z3);
                lpaVar.q();
            }
            K1();
        }
        for (kra kraVar : this.n0) {
            if (kraVar != null) {
                kraVar.setClipChildren(false);
                M1(kraVar);
                setPageOverscan(kraVar.h);
                setPageOverscan(kraVar.n);
                int paddingTop = kraVar.h.getPaddingTop();
                tpa tpaVar = kraVar.h;
                int paddingLeft = tpaVar.getPaddingLeft();
                tpa tpaVar2 = kraVar.h;
                int V = V(kraVar.F);
                tpaVar2.i3 = V;
                int paddingRight = kraVar.h.getPaddingRight();
                tpa tpaVar3 = kraVar.h;
                int U = U(w0());
                tpaVar3.j3 = U;
                tpaVar.setPadding(paddingLeft, V, paddingRight, U);
                int paddingTop2 = paddingTop - kraVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    bm.K(kraVar.h, new soa(kraVar, paddingTop2, (byte) 1));
                }
                kraVar.w.setPadding(0, i, 0, i4);
                wqa wqaVar = this.W;
                if (wqaVar != null && wqaVar.getParent() == kraVar) {
                    o1(bm.M(56.0f) + i, wqaVar);
                }
                kpa kpaVar = this.a0;
                if (kpaVar != null && kpaVar.getParent() == kraVar) {
                    o1(i, kpaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    public final void n(int i) {
        int i2;
        kra R = R(this.s1);
        this.s = -1;
        if (R != null) {
            R.h.H0();
            this.t1 = i;
            R.n.setVisibility(0);
            boolean m0 = m0(this.s1);
            jra jraVar = R.n;
            if (m0) {
                jraVar.setAdapter(B1(this.s1));
            } else {
                jraVar.setAdapter(this.L);
            }
            jra jraVar2 = R.n;
            int paddingLeft = jraVar2.getPaddingLeft();
            jra jraVar3 = R.n;
            int V = V(R.F);
            jraVar3.i3 = V;
            int paddingRight = R.n.getPaddingRight();
            jra jraVar4 = R.n;
            int U = U(w0());
            jraVar4.j3 = U;
            jraVar2.setPadding(paddingLeft, V, paddingRight, U);
            R.r.x1(i);
            R.n.d0();
            int i3 = 0;
            while (true) {
                kra[] kraVarArr = this.n0;
                if (i3 >= kraVarArr.length) {
                    break;
                }
                kra kraVar = kraVarArr[i3];
                if (kraVar != null && ((i2 = kraVar.F) == 0 || m0(i2))) {
                    bm.Y3(kraVarArr[i3].h);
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
            ofFloat.addUpdateListener(new kqa(this, R, (byte) 1));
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
        bva bvaVar = this.I;
        if (bvaVar != null) {
            bvaVar.Y(i, z);
        }
    }

    public final boolean o0() {
        TLRPC.User X1;
        long j = this.m1;
        if (j > 0 && (X1 = lj7.s1(this.y1.getCurrentAccount()).X1(Long.valueOf(j))) != null && X1.bot) {
            return true;
        }
        return false;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i = 0;
        while (true) {
            kra[] kraVarArr = this.n0;
            if (i < kraVarArr.length) {
                tpa tpaVar = kraVarArr[i].h;
                if (tpaVar != null) {
                    tpaVar.getViewTreeObserver().addOnPreDrawListener(new rqa(this, i, (byte) 0));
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
        qsa qsaVar;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        era eraVar = this.G1;
        if (eraVar.d() != null) {
            i3 = eraVar.d().getHeight();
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
                if (childAt instanceof kra) {
                    qsaVar = this;
                    i4 = i;
                    qsaVar.measureChildWithMargins(childAt, i4, 0, View.MeasureSpec.makeMeasureSpec(i3, 1073741824), 0);
                    tpa tpaVar = ((kra) childAt).h;
                    tpaVar.setPadding(0, tpaVar.g3, 0, tpaVar.h3);
                } else {
                    qsaVar = this;
                    i4 = i;
                    i5 = i2;
                    qsaVar.measureChildWithMargins(childAt, i4, 0, i5, 0);
                    i6++;
                    this = qsaVar;
                    i = i4;
                    i2 = i5;
                }
            } else {
                qsaVar = this;
                i4 = i;
            }
            i5 = i2;
            i6++;
            this = qsaVar;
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
                    um5 um5Var = this.H1;
                    if (um5Var != null) {
                        um5Var.f(true);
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
                    kra[] kraVarArr = this.n0;
                    if (z4 && (!this.k1 ? x < 0 : x > 0)) {
                        if (x < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!f1(motionEvent, z)) {
                            this.B1 = true;
                            this.A1 = false;
                            kraVarArr[0].setTranslationX(0.0f);
                            kra kraVar = kraVarArr[1];
                            if (this.k1) {
                                i2 = kraVarArr[0].getMeasuredWidth();
                            } else {
                                i2 = -kraVarArr[0].getMeasuredWidth();
                            }
                            kraVar.setTranslationX(i2);
                            k1(0.0f, kraVarArr[1].F);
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
                        kraVarArr[0].setTranslationX(x);
                        if (this.k1) {
                            kraVarArr[1].setTranslationX(kraVarArr[0].getMeasuredWidth() + x);
                        } else {
                            kraVarArr[1].setTranslationX(x - kraVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / kraVarArr[0].getMeasuredWidth();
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
                        k1(abs2, kraVarArr[1].F);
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
            bva bvaVar = this.I;
            if (bvaVar != null) {
                if (z) {
                    R1();
                    bvaVar.f0();
                } else {
                    bvaVar.L();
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
            this.T1.addListener(new haa((byte) 2, this, z));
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
            TLRPC.User X1 = lj7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j));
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
            kra[] kraVarArr = this.n0;
            if (i >= kraVarArr.length) {
                return false;
            }
            kra kraVar = kraVarArr[i];
            if (kraVar != null) {
                tpa tpaVar = kraVar.h;
                if (tpaVar == null || !tpaVar.f0()) {
                    jra jraVar = kraVarArr[i].n;
                    if (jraVar != null && jraVar.f0()) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qsa.r1(int, boolean):void");
    }

    public boolean s() {
        return !(this instanceof al5);
    }

    public final boolean s0() {
        lpa lpaVar = this.b0;
        if (lpaVar == null || !lpaVar.h()) {
            ppa ppaVar = this.c0;
            if (ppaVar != null && ppaVar.f) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void s1(int i) {
        int x1 = x1(getClosestTab());
        ppa ppaVar = this.c0;
        if (x1 != i) {
            if (ppaVar != null) {
                ppaVar.b.f(i, ppaVar.d.i(i));
                return;
            }
            return;
        }
        ppaVar.setReorderingAlbums(true);
        psa y1 = y1(i);
        osa osaVar = y1.c;
        kra R = R(y1.a);
        if (R == null) {
            return;
        }
        tpa tpaVar = R.h;
        for (int i2 = 0; i2 < tpaVar.getChildCount(); i2++) {
            View childAt = tpaVar.getChildAt(i2);
            if (childAt instanceof tsa) {
                ((tsa) childAt).l(true, true);
            }
        }
        if (osaVar != null) {
            if (!osaVar.y) {
                osaVar.y = true;
            }
            this.N1 = osaVar.P();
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
                    fsa[] fsaVarArr = this.w1;
                    if (i2 >= fsaVarArr.length) {
                        break;
                    }
                    if (fsaVarArr[i2].b[1].size() == 0) {
                        fsa fsaVar = fsaVarArr[i2];
                        fsaVar.j[1] = this.g1.migrated_from_max_id;
                        fsaVar.i[1] = false;
                    }
                    i2++;
                }
            }
        }
        TLRPC.ChatFull chatFull3 = this.g1;
        if (chatFull3 != null && z != chatFull3.stories_pinned_available) {
            lqa lqaVar = this.L0;
            if (lqaVar != null) {
                if (n0()) {
                    i = 9;
                } else {
                    i = 8;
                }
                lqaVar.setInitialTabId(i);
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

    public void setForwardRestrictedHint(um5 um5Var) {
        this.H1 = um5Var;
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
            kra[] kraVarArr = this.n0;
            if (i6 >= kraVarArr.length) {
                break;
            }
            kraVarArr[i6].setTranslationY(this.Q1);
            i6++;
        }
        rm3 rm3Var = this.S0;
        if (rm3Var != null) {
            if (rm3Var != null) {
                rm3Var.setTranslationY(this.Q1);
            }
        } else {
            hqa hqaVar = this.U0;
            if (hqaVar != null) {
                hqaVar.setTranslationY(bm.M(48.0f) + i2);
            }
        }
        this.R0 = i2;
        lm1 lm1Var = this.N0;
        if (lm1Var.getTag() == null) {
            i5 = -bm.M(48.0f);
        }
        lm1Var.setTranslationY(i5 + this.R0);
    }

    public void setPagesBackground(pra praVar) {
        kra[] kraVarArr;
        this.e2 = praVar;
        for (kra kraVar : this.n0) {
            if (kraVar != null) {
                M1(kraVar);
                kraVar.invalidate();
            }
        }
    }

    public void setPagesGlassEngine(l45 l45Var) {
        kra[] kraVarArr;
        this.m2 = l45Var;
        lpa lpaVar = this.b0;
        if (lpaVar != null) {
            lpaVar.setGlassEngine(l45Var);
        }
        for (kra kraVar : this.n0) {
            if (kraVar != null) {
                kraVar.h.setCaptureSectionsDecoratorAllowed(true);
                l45Var.b(kraVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.d2 != i) {
            this.d2 = i;
            kra[] kraVarArr = this.n0;
            if (kraVarArr != null) {
                for (kra kraVar : kraVarArr) {
                    if (kraVar != null) {
                        tpa tpaVar = kraVar.h;
                        int paddingLeft = tpaVar.getPaddingLeft();
                        tpa tpaVar2 = kraVar.h;
                        int i2 = tpaVar2.g3;
                        int paddingRight = tpaVar2.getPaddingRight();
                        tpa tpaVar3 = kraVar.h;
                        int U = U(w0());
                        tpaVar3.j3 = U;
                        tpaVar.setPadding(paddingLeft, i2, paddingRight, U);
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
                kra[] kraVarArr = this.n0;
                if (i < kraVarArr.length) {
                    I1(kraVarArr[i], true);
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
            kra[] kraVarArr = this.n0;
            if (i3 >= kraVarArr.length) {
                break;
            }
            fqa fqaVar = kraVarArr[i3].w;
            int measuredHeight = getMeasuredHeight();
            kra kraVar = kraVarArr[i3];
            fqa fqaVar2 = kraVar.w;
            int i4 = kraVar.F;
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
            if (fqaVar2.a.getMeasuredHeight() > 0) {
                M = fqaVar2.a.getMeasuredHeight();
            } else {
                if (z) {
                    f = 160.0f;
                } else {
                    f = 96.0f;
                }
                M = bm.M(f);
            }
            float f2 = (-(measuredHeight - Math.max(i, bm.M(30.0f) + (((M3 << 1) + M) - (fqaVar2.getPaddingTop() - fqaVar2.getPaddingBottom()))))) / 2.0f;
            fqaVar.setTranslationY(f2);
            kraVarArr[i3].s.setTranslationY(-f2);
            i3++;
        }
        kpa kpaVar = this.a0;
        if (kpaVar != null) {
            kpaVar.setVisibleHeight(i);
        }
        lpa lpaVar = this.b0;
        if (lpaVar != null) {
            lpaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        kra kraVar;
        kra[] kraVarArr = this.n0;
        if (kraVarArr != null && (kraVar = kraVarArr[0]) != null) {
            boolean m0 = m0(kraVar.F);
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
        kra[] kraVarArr;
        kra kraVar;
        if (!this.r1) {
            int i = 0;
            while (true) {
                kraVarArr = this.n0;
                if (i < kraVarArr.length) {
                    int i2 = kraVarArr[i].F;
                    if (i2 == 0 || m0(i2)) {
                        break;
                    }
                    i++;
                } else {
                    kraVar = null;
                    break;
                }
            }
            kraVar = kraVarArr[i];
            if (kraVar != null) {
                int i3 = kraVar.F;
                this.s1 = i3;
                boolean m0 = m0(i3);
                int[] iArr = this.p1;
                int T = T(m0 ? 1 : 0, iArr[m0 ? 1 : 0], z);
                this.t1 = T;
                if (T != iArr[m0 ? 1 : 0]) {
                    if (!this.n1 || !m0(this.s1)) {
                        kraVar.n.setVisibility(0);
                        boolean m02 = m0(this.s1);
                        jra jraVar = kraVar.n;
                        if (m02) {
                            jraVar.setAdapter(B1(this.s1));
                        } else {
                            jraVar.setAdapter(this.L);
                        }
                        jra jraVar2 = kraVar.n;
                        jraVar2.setPadding(jraVar2.getPaddingLeft(), V(this.s1), kraVar.n.getPaddingRight(), U(w0()));
                        kraVar.r.x1(T);
                        kraVar.n.d0();
                        kraVar.r.O = new jqa(this, kraVar, (byte) 0);
                        bm.Y3(kraVar.h);
                        this.r1 = true;
                        if (this.s1 == 0) {
                            this.w1[0].g(true);
                        }
                        this.q1 = 0.0f;
                        if (this.s >= 0) {
                            for (kra kraVar2 : kraVarArr) {
                                if (kraVar2.F == this.s1) {
                                    kraVar2.r.g1(this.s, this.w - kraVar2.n.getPaddingTop());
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
        kra kraVar;
        kra[] kraVarArr = this.n0;
        if (kraVarArr != null && (kraVar = kraVarArr[0]) != null && (!this.n1 || !m0(kraVar.F))) {
            boolean m0 = m0(kraVarArr[0].F);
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
            kra[] kraVarArr = this.n0;
            if (i < kraVarArr.length) {
                int childCount = kraVarArr[i].h.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = kraVarArr[i].h.getChildAt(i2);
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
        kra[] kraVarArr;
        try {
            this.J1.a(e0(cyb.X5));
            pe0 pe0Var = this.G0;
            if (pe0Var != null) {
                pe0Var.a(e0(cyb.s8));
            }
            NumberTextView numberTextView = this.D0;
            if (numberTextView != null) {
                numberTextView.setTextColor(e0(cyb.s8));
            }
            G1();
            invalidate();
            for (kra kraVar : this.n0) {
                if (kraVar != null && kraVar.M) {
                    kraVar.invalidate();
                }
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    public boolean v0() {
        return false;
    }

    public final void v1(boolean z) {
        boolean z3;
        psa y1 = y1(x1(getClosestTab()));
        osa osaVar = y1.c;
        if (osaVar != null && osaVar.s != null) {
            ArrayList P = osaVar.P();
            ArrayList arrayList = this.N1;
            if (arrayList != null && !arrayList.equals(P)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z) {
                if (this.N1 == null || z3) {
                    osaVar.s.C(P, true);
                }
            } else if (z3) {
                osaVar.s.C(this.N1, false);
                osaVar.f();
            }
        }
        this.N1 = null;
        ppa ppaVar = this.c0;
        if (z) {
            ppaVar.setReorderingAlbums(false);
        } else {
            ppaVar.d(false, false);
        }
        kra R = R(y1.a);
        if (R != null) {
            tpa tpaVar = R.h;
            for (int i = 0; i < tpaVar.getChildCount(); i++) {
                View childAt = tpaVar.getChildAt(i);
                if (childAt instanceof tsa) {
                    ((tsa) childAt).l(false, true);
                }
            }
        }
        if (osaVar != null && osaVar.y) {
            osaVar.y = false;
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
        kra kraVar;
        kra kraVar2;
        int measuredWidth2;
        kra kraVar3;
        kra kraVar4;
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
                kra[] kraVarArr = this.n0;
                float x = kraVarArr[0].getX();
                this.i1 = new AnimatorSet();
                if (Math.abs(x) < kraVarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                this.l1 = z;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new daa(this, (byte) 8));
                boolean z4 = this.l1;
                Property property = View.TRANSLATION_X;
                if (z4) {
                    measuredWidth = Math.abs(x);
                    boolean z5 = this.k1;
                    AnimatorSet animatorSet = this.i1;
                    if (z5) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(kraVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(kraVarArr[1], property, kraVar4.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(kraVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(kraVarArr[1], property, -kraVar3.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = kraVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z6 = this.k1;
                    AnimatorSet animatorSet2 = this.i1;
                    if (z6) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(kraVarArr[0], property, -kraVar2.getMeasuredWidth()), ObjectAnimator.ofFloat(kraVarArr[1], property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(kraVarArr[0], property, kraVar.getMeasuredWidth()), ObjectAnimator.ofFloat(kraVarArr[1], property, 0.0f), ofFloat);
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
                this.i1.addListener(new oqa(this, (byte) 1));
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
        kra[] kraVarArr;
        dg9 dg9Var;
        kpa kpaVar;
        wqa wqaVar;
        lpa lpaVar;
        View[] viewPages;
        for (kra kraVar : this.n0) {
            if (kraVar != null && kraVar.getVisibility() == 0) {
                if (kraVar.P != null) {
                    RectF rectF2 = this.o2;
                    if (gtc.c(kraVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        kraVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (kraVar.F == 14 && (lpaVar = this.b0) != null && lpaVar.getParent() == kraVar) {
                    for (View view : lpaVar.h.getViewPages()) {
                        if ((view instanceof f39) && view.getVisibility() == 0) {
                            za zaVar = ((f39) view).f;
                            em0.a(zaVar, canvas, rectF, zaVar, viewGroup);
                        }
                    }
                } else {
                    if (kraVar.F == 12 && (wqaVar = this.W) != null && wqaVar.getParent() == kraVar) {
                        dg9Var = wqaVar.a.A0;
                    } else if (kraVar.F == 13 && (kpaVar = this.a0) != null && kpaVar.getParent() == kraVar) {
                        dg9Var = kpaVar.getCurrentListView();
                    } else {
                        dg9Var = kraVar.h;
                    }
                    if (dg9Var != null && dg9Var.getVisibility() == 0) {
                        em0.a(dg9Var, canvas, rectF, dg9Var, viewGroup);
                    }
                }
            }
        }
    }

    public final int x1(int i) {
        psa z1 = z1(i);
        if (z1 == null) {
            return -1;
        }
        return z1.b;
    }

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qsa.y():void");
    }

    public final boolean y0() {
        if (!q() || ((getClosestTab() != 8 && getClosestTab() != 13 && !x0(getClosestTab())) || !this.F1)) {
            lpa lpaVar = this.b0;
            if (lpaVar == null || !lpaVar.h()) {
                ppa ppaVar = this.c0;
                if ((ppaVar == null || !ppaVar.f) && !this.r1 && !this.j1) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final psa y1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.r2;
        psa psaVar = (psa) hashMap.get(valueOf);
        if (psaVar == null) {
            psa psaVar2 = new psa(this, getContext(), i);
            hashMap.put(Integer.valueOf(i), psaVar2);
            this.s2.put(Integer.valueOf(psaVar2.a), Integer.valueOf(i));
            return psaVar2;
        }
        return psaVar;
    }

    public final void z() {
        lqa lqaVar = this.L0;
        if (!lqaVar.e(lqaVar.getCurrentTabId())) {
            int firstTabId = lqaVar.getFirstTabId();
            lqaVar.setInitialTabId(firstTabId);
            this.n0[0].F = firstTabId;
            E1(false);
        }
    }

    public final void z0(int i, int i2, int i3, boolean z) {
        fsa[] fsaVarArr = this.w1;
        fsaVarArr[i].a.clear();
        fsaVarArr[i].b[0].clear();
        fsaVarArr[i].b[1].clear();
        fsa fsaVar = fsaVarArr[i];
        fsaVar.j[0] = i2;
        fsaVar.i[0] = false;
        fsaVar.l = false;
        fsaVar.m = i3;
        fsaVar.n = (fsaVar.e() - i3) - 1;
        fsa fsaVar2 = fsaVarArr[i];
        if (fsaVar2.n < 0) {
            fsaVar2.n = 0;
        }
        fsaVar2.k = i2;
        fsaVar2.o = true;
        fsaVar2.g = false;
        fsaVar2.p++;
        kra R = R(i);
        if (R != null && R.h.getAdapter() != null) {
            R.h.getAdapter().f();
        }
        if (z) {
            int i4 = 0;
            while (true) {
                kra[] kraVarArr = this.n0;
                if (i4 < kraVarArr.length) {
                    kra kraVar = kraVarArr[i4];
                    if (kraVar.F == i) {
                        kraVar.x.g1(Math.min(fsaVarArr[i].e() - 1, fsaVarArr[i].m), 0);
                    }
                    i4++;
                } else {
                    return;
                }
            }
        }
    }

    public final psa z1(int i) {
        Integer num = (Integer) this.s2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (psa) this.r2.get(num);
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
