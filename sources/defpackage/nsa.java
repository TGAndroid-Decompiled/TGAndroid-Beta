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
public abstract class nsa extends FrameLayout implements oxb, kv7, fi3, uf9 {
    public byte A0;
    public boolean A1;
    public final Drawable B0;
    public boolean B1;
    public boolean C0;
    public int C1;
    public final NumberTextView D0;
    public int D1;
    public final oo4 E;
    public final LinearLayout E0;
    public VelocityTracker E1;
    public final boolean F;
    public final ImageView F0;
    public boolean F1;
    public final long G;
    public final pe0 G0;
    public final ara G1;
    public final a H;
    public final ArrayList H0;
    public sm5 H1;
    public final yua I;
    public final ArrayList I0;
    public final rxb I1;
    public final fva J;
    public final ArrayList J0;
    public final g55 J1;
    public final sqa K;
    public final ArrayList K0;
    public final f9d K1;
    public final hsa L;
    public final iqa L0;
    public boolean L1;
    public final bsa M;
    public final fqa M0;
    public final qo M1;
    public final asa N;
    public final lm1 N0;
    public ArrayList N1;
    public final asa O;
    public AnimatorSet O0;
    public i09 O1;
    public final asa P;
    public final loa P0;
    public final bva P1;
    public final wra Q;
    public final ArrayList Q0;
    public int Q1;
    public final bra R;
    public float R0;
    public boolean R1;
    public final zqa S;
    public final qm3 S0;
    public int S1;
    public final xqa T;
    public final FrameLayout T0;
    public AnimatorSet T1;
    public final yra U;
    public final eqa U0;
    public final SparseArray U1;
    public final zra V;
    public final int V0;
    public long V1;
    public final tqa W;
    public final Paint W0;
    public boolean W1;
    public boolean X0;
    public int X1;
    public boolean Y0;
    public final pqa Y1;
    public ud9 Z0;
    public rfb Z1;
    public boolean a;
    public final hpa a0;
    public final int[] a1;
    public float a2;
    public boolean b;
    public final ipa b0;
    public int b1;
    public boolean b2;
    public boolean c;
    public final mpa c0;
    public final SparseArray[] c1;
    public SpannableStringBuilder c2;
    public boolean d;
    public final yqa d0;
    public int d1;
    public int d2;
    public int e;
    public final w06 e0;
    public boolean e1;
    public mra e2;
    public int f;
    public final vqa f0;
    public long f1;
    public tm0 f2;
    public final ksa g0;
    public TLRPC.ChatFull g1;
    public mz8 g2;
    public float h;
    public final gpa h0;
    public TLRPC.UserFull h1;
    public boolean h2;
    public final ksa i0;
    public AnimatorSet i1;
    public int i2;
    public final ira j0;
    public boolean j1;
    public int j2;
    public final ira k0;
    public boolean k1;
    public int k2;
    public final ira l0;
    public boolean l1;
    public int l2;
    public final era m0;
    public final long m1;
    public j45 m2;
    public float n;
    public final gra[] n0;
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
    public final spa u1;
    public int u2;
    public final db9 v0;
    public float v1;
    public boolean v2;
    public int w;
    public final t7 w0;
    public final csa[] w1;
    public int w2;
    public int x;
    public final t7 x0;
    public final fsa x1;
    public int x2;
    public final Rect y;
    public final t7 y0;
    public final e y1;
    public final t7 z0;
    public int z1;
    public static final int[] y2 = {0, 1, 2, 4};
    public static final ti3 z2 = new ti3((byte) 3);
    public static final int A2 = bm.M(7.0f);
    public static final int B2 = bm.M(7.0f) + bm.M(14.0f);

    public nsa(android.content.Context r40, long r41, defpackage.fsa r43, int r44, java.util.ArrayList r45, org.telegram.tgnet.TLRPC.ChatFull r46, org.telegram.tgnet.TLRPC.UserFull r47, int r48, int r49, org.telegram.ui.ActionBar.e r50, defpackage.ara r51, int r52, defpackage.rxb r53, defpackage.tm0 r54) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nsa.<init>(android.content.Context, long, fsa, int, java.util.ArrayList, org.telegram.tgnet.TLRPC$ChatFull, org.telegram.tgnet.TLRPC$UserFull, int, int, org.telegram.ui.ActionBar.e, ara, int, rxb, tm0):void");
    }

    public static wi H(int i, long j, rxb rxbVar, Context context) {
        wi wiVar = new wi(context, rxbVar);
        ImageView imageView = (ImageView) wiVar.d;
        TextView textView = (TextView) wiVar.c;
        if (i == 0) {
            if (ri3.B(j)) {
                textView.setText(fi6.M0(2131747842, null));
                return wiVar;
            }
            textView.setText(fi6.M0(2131747844, null));
            return wiVar;
        } else if (i == 1) {
            if (ri3.B(j)) {
                textView.setText(fi6.M0(2131747803, null));
                return wiVar;
            }
            textView.setText(fi6.M0(2131747804, null));
            return wiVar;
        } else if (i == 2) {
            if (ri3.B(j)) {
                textView.setText(fi6.M0(2131747798, null));
                return wiVar;
            }
            textView.setText(fi6.M0(2131747799, null));
            return wiVar;
        } else if (i == 3) {
            if (ri3.B(j)) {
                textView.setText(fi6.M0(2131747800, null));
                return wiVar;
            }
            textView.setText(fi6.M0(2131747801, null));
            return wiVar;
        } else if (i == 4) {
            if (ri3.B(j)) {
                textView.setText(fi6.M0(2131747805, null));
                return wiVar;
            }
            textView.setText(fi6.M0(2131747806, null));
            return wiVar;
        } else if (i == 5) {
            if (ri3.B(j)) {
                textView.setText(fi6.M0(2131747802, null));
                return wiVar;
            }
            textView.setText(fi6.M0(2131747854, null));
            return wiVar;
        } else if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(fi6.M0(2131747852, null));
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
        if (view instanceof qsa) {
            return ((qsa) view).getMessageId();
        }
        if (view instanceof foa) {
            return ((foa) view).getMessage().f1();
        }
        if (view instanceof boa) {
            return ((boa) view).getMessage().f1();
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

    public static yfb b(nsa nsaVar) {
        return nsaVar.getStoriesController();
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

    private ksa getReorderingAlbumAdapter() {
        return y1(x1(getClosestTab())).c;
    }

    public yfb getStoriesController() {
        return ij7.s1(this.y1.getCurrentAccount()).O1();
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

    public static void q1(gra graVar, csa[] csaVarArr, boolean z) {
        ty9 ty9Var;
        if (z) {
            if (doa.r1 > 0 && graVar.G == null && !graVar.I && graVar.h.getFastScroll() != null && graVar.h.getFastScroll().b0 && graVar.h.getFastScroll().getVisibility() == 0 && csaVarArr[0].e() >= 50) {
                int i = doa.r1;
                int i2 = i - 1;
                if (i != i2) {
                    doa.r1 = i2;
                    org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", doa.r1).apply();
                }
                graVar.I = true;
                Context context = graVar.getContext();
                e09 e09Var = new e09(context, (byte) 7);
                TextView textView = new TextView(context);
                go4.u(14.0f, 2131745042, 1, textView, null);
                textView.setMaxLines(3);
                int i3 = vxb.ag;
                xyb.X(textView, i3, null);
                int M = bm.M(6.0f);
                int i4 = vxb.bg;
                ShapeDrawable Y = vxb.Y(M, vxb.v0(null, i4, false));
                tyb M2 = xyb.M(i4);
                e09Var.setBackground(Y);
                xyb.j(e09Var, Y, M2, null, null);
                e09Var.addView(textView, x2f.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
                ?? view = new View(context);
                view.a = new Random();
                Paint paint = new Paint(1);
                view.b = paint;
                Paint paint2 = new Paint(1);
                view.c = paint2;
                view.f = 1.0f;
                view.h = 0.0f;
                paint.setColor(hp2.o(vxb.v0(null, i3, false), 76));
                paint2.setColor(vxb.v0(null, i3, false));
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
                e09Var.addView((View) view, x2f.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                graVar.G = e09Var;
                graVar.addView(e09Var, x2f.c(-2.0f, -2));
                graVar.G.setAlpha(0.0f);
                graVar.G.setScaleX(0.8f);
                graVar.G.setScaleY(0.8f);
                graVar.G.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                graVar.invalidate();
                ty9 ty9Var2 = new ty9(graVar, e09Var, (byte) 26);
                graVar.H = ty9Var2;
                bm.g3(ty9Var2, 4000L);
            }
        } else if (graVar.G != null && (ty9Var = graVar.H) != null) {
            bm.r(ty9Var);
            graVar.H.run();
            graVar.H = null;
            graVar.G = null;
        }
    }

    public void setHeaderEnabled(boolean z) {
        yua yuaVar = this.I;
        if (yuaVar != null) {
            yuaVar.setEnabled(z);
        } else {
            this.H.setEnabled(z);
        }
    }

    private void setPageOverscan(fra fraVar) {
        if (this.h2 && fraVar != null) {
            fraVar.k3 = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) fraVar.getLayoutParams();
            if (marginLayoutParams != null) {
                int i = marginLayoutParams.topMargin;
                int i2 = -this.j2;
                if (i != i2 || marginLayoutParams.bottomMargin != (-this.k2)) {
                    marginLayoutParams.topMargin = i2;
                    marginLayoutParams.bottomMargin = -this.k2;
                    fraVar.setLayoutParams(marginLayoutParams);
                }
            }
        }
    }

    public void setReorderSaveShown(boolean z) {
        float f;
        float f2;
        bva bvaVar = this.P1;
        if (bvaVar != null) {
            bvaVar.c(z, true);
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
        scaleX.scaleY(f3).withEndAction(new woa(this, z, (byte) 1)).start();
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

    public final void A(defpackage.gra r34, defpackage.ag9 r35, defpackage.lb6 r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nsa.A(gra, ag9, lb6):void");
    }

    public final void A0(String str) {
        getStoriesController().q(this.m1, str, new epa(this, (byte) 0));
    }

    public final ksa A1(int i) {
        msa z1;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nsa.B(android.view.MotionEvent):boolean");
    }

    public final void B0(TL_stories.StoryItem storyItem, sfb sfbVar) {
        getStoriesController().b(sfbVar.a, this.m1, storyItem);
        bm.g3(new ty9(this, sfbVar, (byte) 28), 100L);
    }

    public final ksa B1(int i) {
        msa z1;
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
                ((fva) t7Var).Y(z5, z);
            }
            fva fvaVar = this.J;
            if (fvaVar != null) {
                if (z4 && s() && !n0() && h0(closestTab)) {
                    z6 = true;
                }
                fvaVar.Y(z6, z3);
            }
        }
    }

    public final void C0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.m1, str, new qo9(this, storyItem, (byte) 9));
    }

    public final int C1(fg9 fg9Var) {
        if (fg9Var == this.f0) {
            return 8;
        }
        if (fg9Var == this.h0) {
            return 9;
        }
        for (msa msaVar : this.r2.values()) {
            if (msaVar.c == fg9Var) {
                return msaVar.a;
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
        gra[] graVarArr = this.n0;
        gra graVar = graVarArr[0];
        if (graVar != null && graVarArr[1] != null) {
            float f2 = 0.0f;
            mpa mpaVar = this.c0;
            if (mpaVar != null) {
                if (m0(graVar.F) && graVarArr[0].F != 9) {
                    c = 1;
                } else {
                    c = 0;
                }
                if (graVarArr[1].getVisibility() == 0) {
                    if (m0(graVarArr[1].F) && graVarArr[1].F != 9) {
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
                        measuredWidth = graVarArr[0].getMeasuredWidth();
                        abs = 0.0f;
                    }
                    mpaVar.setTranslationX(measuredWidth);
                } else {
                    mpaVar.setTranslationX(graVarArr[c ^ 1].getTranslationX());
                    abs = 1.0f - (Math.abs(mpaVar.getTranslationX()) / mpaVar.getMeasuredWidth());
                }
                float f3 = 0.0f;
                for (int i = 0; i < graVarArr.length; i++) {
                    if (graVarArr[i].getVisibility() == 0) {
                        qpa qpaVar = graVarArr[i].h;
                        if (qpaVar.getChildCount() == 0) {
                            childAt = null;
                        } else {
                            childAt = qpaVar.getChildAt(0);
                        }
                        if (childAt == null) {
                            T = -1;
                        } else {
                            T = RecyclerView.T(childAt);
                        }
                        if (T == 0) {
                            f = childAt.getY() - qpaVar.getPaddingTop();
                        } else if (qpaVar.getChildCount() == 0) {
                            f = 0.0f;
                        } else {
                            f = -bm.M(48.0f);
                        }
                        f3 += Utilities.l(1.0f - (graVarArr[i].getTranslationX() / graVarArr[i].getMeasuredWidth())) * f;
                    }
                }
                float l = Utilities.l(1.0f - ((-f3) / bm.O(48.0f)));
                float U1 = bm.U1(0.9f, 1.0f, l);
                mpaVar.setAlpha(l);
                mpaVar.setScaleX(U1);
                mpaVar.setScaleY(U1);
                mpaVar.setTranslationY(this.Q1 + f3);
                f2 = abs;
            }
            qm3 qm3Var = this.S0;
            if (qm3Var != null) {
                qm3Var.setTranslationY(this.Q1);
            }
            if (this.a2 != f2) {
                this.a2 = f2;
                invalidate();
            }
        }
    }

    public final void D0(HashSet hashSet, TL_stories.StoryItem storyItem, q06 q06Var, sfb sfbVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(sfbVar.a));
        long j = this.m1;
        if (contains) {
            getStoriesController().b(sfbVar.a, j, storyItem);
            a0 = fi6.a0(null, null, 2131744291, sfbVar.b);
        } else {
            yfb storiesController = getStoriesController();
            int i = sfbVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = fi6.a0(null, null, 2131744051, sfbVar.b);
        }
        m41.b0(this.y1).Q(2131623990, 36, bm.V2(a0)).j();
        q06Var.v();
    }

    public final int D1(fg9 fg9Var) {
        if (fg9Var == this.g0) {
            return 8;
        }
        if (fg9Var == this.i0) {
            return 9;
        }
        for (msa msaVar : this.r2.values()) {
            if (msaVar.d == fg9Var) {
                return msaVar.a;
            }
        }
        return -1;
    }

    public final boolean E() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nsa.E():boolean");
    }

    public final void E0(int i, TL_stories.StoryItem storyItem) {
        getStoriesController().b(i, this.m1, storyItem);
    }

    public final void E1(boolean z) {
        gra[] graVarArr;
        gra[] graVarArr2;
        t7 t7Var;
        tg9 tg9Var;
        boolean z3;
        boolean z4;
        boolean z5;
        tg9 tg9Var2;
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
        tg9 tg9Var3;
        int i8;
        int i9;
        boolean z9;
        int i10;
        boolean z10;
        int i11;
        boolean z11;
        boolean z12;
        int i12;
        tg9 tg9Var4;
        ipa ipaVar = this.b0;
        if (ipaVar != null) {
            ipaVar.j();
        }
        int i13 = 0;
        while (true) {
            graVarArr = this.n0;
            if (i13 >= graVarArr.length) {
                break;
            }
            graVarArr[i13].h.H0();
            i13++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) graVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = bm.M(M0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        fg9 adapter = graVarArr[z ? 1 : 0].h.getAdapter();
        fg9 fg9Var = this.f0;
        w06 w06Var = this.e0;
        if (adapter == fg9Var) {
            w06Var.h(null);
        }
        boolean z13 = this.Y0;
        yua yuaVar = this.I;
        ara araVar = this.G1;
        a aVar = this.H;
        String str = "";
        wra wraVar = this.Q;
        t7 t7Var2 = this.q0;
        int i14 = 100;
        if (z13 && this.X0) {
            gra graVar = graVarArr[z ? 1 : 0];
            if (graVar.f == null) {
                graVar.f = new tg9();
            }
            gra graVar2 = graVarArr[z ? 1 : 0];
            tg9 tg9Var5 = graVar2.f;
            zra zraVar = this.V;
            era eraVar = this.m0;
            ira iraVar = this.k0;
            ira iraVar2 = this.l0;
            ira iraVar3 = this.j0;
            if (z) {
                int i15 = graVar2.F;
                if (i15 != 0) {
                    tg9Var4 = tg9Var5;
                    if (i15 != 2 && i15 != 5 && i15 != 6 && (i15 != 7 || araVar.Y())) {
                        if (t7Var2 != null) {
                            str = t7Var2.getSearchField().getText().toString();
                        }
                        String str2 = str;
                        int i16 = graVarArr[z ? 1 : 0].F;
                        if (i16 == 1) {
                            if (iraVar3 != null) {
                                iraVar3.G(str2, false);
                                if (adapter != iraVar3) {
                                    h1(adapter);
                                    graVarArr[z ? 1 : 0].h.setAdapter(iraVar3);
                                }
                            }
                        } else if (i16 == 3) {
                            if (iraVar2 != null) {
                                iraVar2.G(str2, false);
                                if (adapter != iraVar2) {
                                    h1(adapter);
                                    graVarArr[z ? 1 : 0].h.setAdapter(iraVar2);
                                }
                            }
                        } else if (i16 == 4) {
                            if (iraVar != null) {
                                iraVar.G(str2, false);
                                if (adapter != iraVar) {
                                    h1(adapter);
                                    graVarArr[z ? 1 : 0].h.setAdapter(iraVar);
                                }
                            }
                        } else if (i16 == 7) {
                            if (eraVar != null) {
                                eraVar.F(str2, false);
                                if (adapter != eraVar) {
                                    h1(adapter);
                                    graVarArr[z ? 1 : 0].h.setAdapter(eraVar);
                                }
                            }
                        } else if (i16 == 11) {
                            if (zraVar != null) {
                                zraVar.E(this.Z0, str2);
                                if (adapter != zraVar) {
                                    h1(adapter);
                                    graVarArr[z ? 1 : 0].h.setAdapter(zraVar);
                                }
                            }
                        } else if (i16 == 15 && wraVar != null && adapter != wraVar) {
                            h1(adapter);
                            qpa qpaVar = graVarArr[z ? 1 : 0].h;
                            wraVar.r = qpaVar;
                            qpaVar.setAdapter(wraVar);
                        }
                    }
                }
                this.Y0 = false;
                fqa fqaVar = this.M0;
                if (fqaVar != null) {
                    fqaVar.g(false);
                }
                this.X0 = false;
                E1(true);
                return;
            }
            tg9Var4 = tg9Var5;
            if (graVar2.h != null) {
                int i17 = graVar2.F;
                if (i17 == 1) {
                    if (adapter != iraVar3) {
                        h1(adapter);
                        graVarArr[z ? 1 : 0].h.setAdapter(iraVar3);
                    }
                    iraVar3.f();
                } else if (i17 == 3) {
                    if (adapter != iraVar2) {
                        h1(adapter);
                        graVarArr[z ? 1 : 0].h.setAdapter(iraVar2);
                    }
                    iraVar2.f();
                } else if (i17 == 4) {
                    if (adapter != iraVar) {
                        h1(adapter);
                        graVarArr[z ? 1 : 0].h.setAdapter(iraVar);
                    }
                    iraVar.f();
                } else if (i17 == 7) {
                    if (adapter != eraVar) {
                        h1(adapter);
                        graVarArr[z ? 1 : 0].h.setAdapter(eraVar);
                    }
                    eraVar.f();
                } else if (i17 == 11) {
                    if (adapter != zraVar) {
                        h1(adapter);
                        graVarArr[z ? 1 : 0].h.setAdapter(zraVar);
                    }
                    zraVar.f();
                }
            }
            graVarArr2 = graVarArr;
            t7Var = t7Var2;
            tg9Var3 = tg9Var4;
            i3 = 4;
            z5 = false;
            z8 = false;
            i5 = 8;
        } else {
            gra graVar3 = graVarArr[z ? 1 : 0];
            if (graVar3.e == null) {
                graVar3.e = new tg9();
            }
            gra graVar4 = graVarArr[z ? 1 : 0];
            tg9 tg9Var6 = graVar4.e;
            graVar4.h.setPinnedHeaderShadowDrawable(null);
            int i18 = graVarArr[z ? 1 : 0].F;
            if (i18 == 8 || x0(i18)) {
                layoutParams.topMargin = bm.M(M0());
            }
            qpa qpaVar2 = graVarArr[z ? 1 : 0].h;
            int paddingLeft = qpaVar2.getPaddingLeft();
            gra graVar5 = graVarArr[z ? 1 : 0];
            graVarArr2 = graVarArr;
            qpa qpaVar3 = graVar5.h;
            int V = V(graVar5.F);
            qpaVar3.i3 = V;
            int paddingRight = graVarArr2[z ? 1 : 0].h.getPaddingRight();
            qpa qpaVar4 = graVarArr2[z ? 1 : 0].h;
            int U = U(w0());
            qpaVar4.j3 = U;
            qpaVar2.setPadding(paddingLeft, V, paddingRight, U);
            int i19 = graVarArr2[z ? 1 : 0].F;
            int[] iArr = this.p1;
            fg9 fg9Var2 = this.N;
            zqa zqaVar = this.S;
            yra yraVar = this.U;
            View view = this.a0;
            tqa tqaVar = this.W;
            t7Var = t7Var2;
            csa[] csaVarArr = this.w1;
            if (i19 == 0) {
                fg9 fg9Var3 = this.K;
                if (adapter != fg9Var3) {
                    h1(adapter);
                    graVarArr2[z ? 1 : 0].h.setAdapter(fg9Var3);
                }
                int i20 = -bm.M(1.0f);
                layoutParams.rightMargin = i20;
                layoutParams.leftMargin = i20;
                csa csaVar = csaVarArr[0];
                if (csaVar.h && !csaVar.e.isEmpty()) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                i14 = iArr[0];
                graVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.B0);
                tg9Var = csaVarArr[0].x;
                z5 = z11;
                z3 = false;
            } else {
                if (i19 == 1) {
                    csa csaVar2 = csaVarArr[1];
                    if (csaVar2.h && !csaVar2.e.isEmpty()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (adapter != fg9Var2) {
                        h1(adapter);
                        graVarArr2[z ? 1 : 0].h.setAdapter(fg9Var2);
                    }
                } else if (i19 == 2) {
                    csa csaVar3 = csaVarArr[2];
                    if (csaVar3.h && !csaVar3.e.isEmpty()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    fg9 fg9Var4 = this.O;
                    if (adapter != fg9Var4) {
                        h1(adapter);
                        graVarArr2[z ? 1 : 0].h.setAdapter(fg9Var4);
                    }
                } else {
                    if (i19 == 3) {
                        fg9 fg9Var5 = this.M;
                        if (adapter != fg9Var5) {
                            h1(adapter);
                            graVarArr2[z ? 1 : 0].h.setAdapter(fg9Var5);
                        }
                    } else if (i19 == 4) {
                        csa csaVar4 = csaVarArr[4];
                        if (csaVar4.h && !csaVar4.e.isEmpty()) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        fg9 fg9Var6 = this.P;
                        if (adapter != fg9Var6) {
                            h1(adapter);
                            graVarArr2[z ? 1 : 0].h.setAdapter(fg9Var6);
                        }
                    } else {
                        if (i19 == 5) {
                            fg9 fg9Var7 = this.R;
                            if (adapter != fg9Var7) {
                                h1(adapter);
                                graVarArr2[z ? 1 : 0].h.setAdapter(fg9Var7);
                            }
                        } else if (i19 == 15) {
                            if (adapter != wraVar) {
                                h1(adapter);
                                qpa qpaVar5 = graVarArr2[z ? 1 : 0].h;
                                wraVar.r = qpaVar5;
                                qpaVar5.setAdapter(wraVar);
                            }
                        } else if (i19 == 6) {
                            if (adapter != zqaVar) {
                                h1(adapter);
                                graVarArr2[z ? 1 : 0].h.setAdapter(zqaVar);
                            }
                        } else if (i19 == 7) {
                            fg9 fg9Var8 = this.d0;
                            if (adapter != fg9Var8) {
                                h1(adapter);
                                graVarArr2[z ? 1 : 0].h.setAdapter(fg9Var8);
                            }
                        } else if (m0(i19)) {
                            fg9 A1 = A1(graVarArr2[z ? 1 : 0].F);
                            if (adapter != A1) {
                                h1(adapter);
                                graVarArr2[z ? 1 : 0].h.setAdapter(A1);
                                graVarArr2[z ? 1 : 0].h.getClass();
                            }
                            gra graVar6 = graVarArr2[z ? 1 : 0];
                            if (graVar6.F != 9) {
                                w06Var.h(graVar6.h);
                            }
                            i14 = iArr[1];
                        } else {
                            int i21 = graVarArr2[z ? 1 : 0].F;
                            if (i21 == 10) {
                                fg9 fg9Var9 = this.T;
                                if (adapter != fg9Var9) {
                                    h1(adapter);
                                    graVarArr2[z ? 1 : 0].h.setAdapter(fg9Var9);
                                }
                            } else if (i21 == 11) {
                                if (adapter != yraVar) {
                                    h1(adapter);
                                    graVarArr2[z ? 1 : 0].h.setAdapter(yraVar);
                                    w06 w06Var2 = yraVar.w;
                                    qpa qpaVar6 = graVarArr2[z ? 1 : 0].h;
                                    yraVar.s = qpaVar6;
                                    w06Var2.h(qpaVar6);
                                }
                                tg9Var = yraVar.r;
                                z3 = true;
                                z5 = false;
                            } else if (i21 == 12) {
                                if (adapter != null) {
                                    h1(adapter);
                                    graVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (tqaVar.getParent() != graVarArr2[z ? 1 : 0]) {
                                    bm.E2(tqaVar);
                                    graVarArr2[z ? 1 : 0].addView(tqaVar, x2f.d(-1, -1.0f, 119, 0.0f, 56.0f, 0.0f, 0.0f));
                                    o1(bm.M(56.0f) + this.i2, tqaVar);
                                }
                            } else if (i21 == 13) {
                                if (adapter != null) {
                                    h1(adapter);
                                    graVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != graVarArr2[z ? 1 : 0]) {
                                    bm.E2(view);
                                    graVarArr2[z ? 1 : 0].addView(view);
                                    o1(this.i2, view);
                                }
                            } else if (i21 == 14) {
                                if (adapter != null) {
                                    h1(adapter);
                                    graVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (ipaVar != null && ipaVar.getParent() != graVarArr2[z ? 1 : 0]) {
                                    bm.E2(ipaVar);
                                    graVarArr2[z ? 1 : 0].addView(ipaVar);
                                    graVarArr2[z ? 1 : 0].w.setVisibility(4);
                                }
                            }
                        }
                        tg9Var = tg9Var6;
                        z3 = false;
                        z5 = false;
                    }
                    tg9Var = tg9Var6;
                    z3 = true;
                    z5 = false;
                }
                z5 = z4;
                tg9Var = tg9Var6;
                z3 = true;
            }
            N1(graVarArr2[z ? 1 : 0]);
            if (z3) {
                graVarArr2[z ? 1 : 0].h.setSections(false);
                tg9Var2 = tg9Var;
            } else {
                qpa qpaVar7 = graVarArr2[z ? 1 : 0].h;
                qpaVar7.getClass();
                tg9Var2 = tg9Var;
                xyb.l(qpaVar7, 20, vxb.c6, qpaVar7.o2);
                qpaVar7.U2 = false;
                qpaVar7.I2 = null;
                qpaVar7.J2 = null;
                qpaVar7.M2 = 0.0f;
                qpaVar7.N2 = null;
                qpaVar7.O2 = null;
                qpaVar7.K2 = null;
                mf9 mf9Var = qpaVar7.H2;
                if (mf9Var != null) {
                    qpaVar7.u0(mf9Var);
                    qpaVar7.H2 = null;
                }
                jl0 jl0Var = qpaVar7.S2;
                if (jl0Var != null) {
                    qpaVar7.u0(jl0Var);
                    qpaVar7.S2 = null;
                }
            }
            M1(graVarArr2[z ? 1 : 0]);
            gra graVar7 = graVarArr2[z ? 1 : 0];
            int i22 = graVar7.F;
            qpa qpaVar8 = graVar7.h;
            if (i22 == 11) {
                qpaVar8.setItemAnimator(graVar7.d);
            } else {
                qpaVar8.setItemAnimator(null);
                if (yraVar != null && graVarArr2[z ? 1 : 0].h == yraVar.s) {
                    w06 w06Var3 = yraVar.w;
                    yraVar.s = null;
                    w06Var3.h(null);
                }
            }
            if (tqaVar != null && graVarArr2[z ? 1 : 0].F != 12 && tqaVar.getParent() == graVarArr2[z ? 1 : 0]) {
                tqaVar.a.onRemoveFromParent();
                graVarArr2[z ? 1 : 0].removeView(tqaVar);
            }
            if (view != null && graVarArr2[z ? 1 : 0].F != 13) {
                ViewParent parent = view.getParent();
                gra graVar8 = graVarArr2[z ? 1 : 0];
                if (parent == graVar8) {
                    graVar8.removeView(view);
                }
            }
            if (ipaVar != null && graVarArr2[z ? 1 : 0].F != 14) {
                ViewParent parent2 = ipaVar.getParent();
                gra graVar9 = graVarArr2[z ? 1 : 0];
                if (parent2 == graVar9) {
                    graVar9.removeView(ipaVar);
                }
            }
            int i23 = graVarArr2[z ? 1 : 0].F;
            if (i23 != 0 && i23 != 11 && !m0(i23) && (i8 = graVarArr2[z ? 1 : 0].F) != 2 && i8 != 5 && i8 != 6 && ((i8 != 7 || araVar.Y()) && (i9 = graVarArr2[z ? 1 : 0].F) != 10 && i9 != 13 && i9 != 14)) {
                if (z) {
                    if (t7Var != null && t7Var.getVisibility() == 4) {
                        if (yuaVar != null) {
                            z10 = yuaVar.N;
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
            int i24 = graVarArr2[z ? 1 : 0].F;
            if (i24 == 6) {
                if (!zqaVar.e && !zqaVar.h && zqaVar.d.isEmpty()) {
                    zqaVar.E(0L);
                }
            } else if (i24 != 7) {
                if (m0(i24)) {
                    ksa A12 = A1(graVarArr2[z ? 1 : 0].F);
                    if (A12 != null) {
                        rfb rfbVar = A12.s;
                        A12.Q();
                        cqa cqaVar = graVarArr2[z ? 1 : 0].w;
                        if (rfbVar != null && (rfbVar.k() || (f0() && rfbVar.g() > 0))) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        cqaVar.e(z6, z);
                        if (rfbVar != null && rfbVar.g() > 0 && !u0()) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        z5 = z7;
                    }
                } else {
                    int i25 = graVarArr2[z ? 1 : 0].F;
                    if (i25 != 10 && i25 != 11 && i25 != 12 && i25 != 13 && i25 != 14) {
                        if (i25 == 15) {
                            i25 = 8;
                        }
                        csa csaVar5 = csaVarArr[i25];
                        if (!csaVar5.g && !csaVar5.i[0] && csaVar5.a.isEmpty()) {
                            csaVarArr[i25].g = true;
                            fg9Var2.f();
                            if (i25 == 0) {
                                byte b = csaVarArr[0].q;
                                if (b == 1) {
                                    i2 = 6;
                                } else if (b == 2) {
                                    i2 = 7;
                                }
                                e eVar = this.y1;
                                eVar.getMediaDataController().Q0(this.m1, 50, 0, 0, i2, this.G, 1, eVar.getClassGuid(), csaVarArr[i2].p, null, null);
                            }
                            i2 = i25;
                            e eVar2 = this.y1;
                            eVar2.getMediaDataController().Q0(this.m1, 50, 0, 0, i2, this.G, 1, eVar2.getClassGuid(), csaVarArr[i2].p, null, null);
                        }
                    }
                }
            }
            int i26 = graVarArr2[z ? 1 : 0].F;
            if (i26 != 8 && !x0(i26)) {
                gra graVar10 = graVarArr2[z ? 1 : 0];
                if (graVar10.F == 9) {
                    if (v0()) {
                        graVarArr2[z ? 1 : 0].w.b.setVisibility(8);
                        graVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                    } else {
                        graVarArr2[z ? 1 : 0].w.b.setVisibility(0);
                        graVarArr2[z ? 1 : 0].w.setStickerType(11);
                        graVarArr2[z ? 1 : 0].w.f.setVisibility(0);
                        graVarArr2[z ? 1 : 0].w.f.h(g(), false);
                    }
                    graVarArr2[z ? 1 : 0].w.d.setText(fi6.M0(2131747892, null));
                    dd6 dd6Var = graVarArr2[z ? 1 : 0].w.e;
                    if (w0()) {
                        str = fi6.M0(2131747893, null);
                    }
                    dd6Var.setText(str);
                    i3 = 4;
                    graVarArr2[z ? 1 : 0].w.f.setOnClickListener(new moa(this, (byte) 4));
                    i5 = 8;
                } else {
                    i3 = 4;
                    graVar10.w.b.setVisibility(0);
                    graVarArr2[z ? 1 : 0].w.setStickerType(1);
                    graVarArr2[z ? 1 : 0].w.d.setText(fi6.M0(2131747813, null));
                    graVarArr2[z ? 1 : 0].w.e.setText(fi6.M0(2131745447, null));
                    i5 = 8;
                    graVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                }
            } else {
                i3 = 4;
                gra graVar11 = graVarArr2[z ? 1 : 0];
                cqa cqaVar2 = graVar11.w;
                boolean x0 = x0(graVar11.F);
                int x1 = x1(graVarArr2[z ? 1 : 0].F);
                mf0 mf0Var = cqaVar2.b;
                o61 o61Var = cqaVar2.f;
                if (!x0 && !v0() && !o0()) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                mf0Var.setVisibility(i4);
                if (x0) {
                    o61Var.setVisibility(0);
                    o61Var.h(fi6.M0(2131744365, null), false);
                    i5 = 8;
                } else if (v0()) {
                    i5 = 8;
                    o61Var.setVisibility(8);
                } else {
                    i5 = 8;
                    cqaVar2.setStickerType(11);
                    if (!u0()) {
                        i6 = 0;
                    } else {
                        i6 = 8;
                    }
                    o61Var.setVisibility(i6);
                    o61Var.h(g(), false);
                }
                hza hzaVar = cqaVar2.d;
                if (x0) {
                    hzaVar.setText(fi6.M0(2131744343, null));
                    cqaVar2.e.setText(fi6.M0(2131744344, null));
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
                    hzaVar.setText(fi6.M0(i7, null));
                    dd6 dd6Var2 = cqaVar2.e;
                    if (w0()) {
                        str = fi6.M0(2131747794, null);
                    }
                    dd6Var2.setText(str);
                }
                o61Var.setOnClickListener(new n29(this, x0, x1, (byte) 1));
            }
            z8 = false;
            graVarArr2[z ? 1 : 0].h.setVisibility(0);
            tg9Var3 = tg9Var2;
        }
        int i27 = i14;
        gra graVar12 = graVarArr2[z ? 1 : 0];
        graVar12.b = z5;
        I1(graVar12, z8);
        graVarArr2[z ? 1 : 0].x.x1(i27);
        graVarArr2[z ? 1 : 0].h.d0();
        if (tg9Var3 != null) {
            graVarArr2[z ? 1 : 0].h.setRecycledViewPool(tg9Var3);
            graVarArr2[z ? 1 : 0].n.setRecycledViewPool(tg9Var3);
        }
        if (this.A0 == 2) {
            if (yuaVar != null) {
                z12 = yuaVar.N;
            } else {
                z12 = aVar.o0;
            }
            if (z12) {
                this.C0 = true;
                if (yuaVar != null) {
                    yuaVar.x(true);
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
        hpa hpaVar = this.a0;
        if (hpaVar != null) {
            hpaVar.h();
            hpaVar.j();
        }
        p1(false);
        O1(z);
        yra yraVar = this.U;
        if (yraVar != null) {
            yraVar.x.clear();
        }
        return true;
    }

    public final void F0(int i, TL_stories.StoryItem storyItem, String str) {
        i09 i09Var = new i09(this, i, storyItem, (byte) 10);
        yfb storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.m1, arrayList);
        m41.b0(this.y1).K(2131623980, bm.V2(fi6.G(1, "StoryRemovedFromAlbumTitle", str)), fi6.M0(2131743443, null), i09Var).j();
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
        yua yuaVar = this.I;
        if (yuaVar != null) {
            t7Var = yuaVar.A().a(i, i2);
        } else {
            int i3 = vxb.t8;
            int e0 = e0(i3);
            int i4 = vxb.s8;
            t7 t7Var2 = new t7(context, null, e0, e0(i4), false, null);
            t7Var2.setIcon(i2);
            t7Var2.setDuplicateParentStateEnabled(false);
            this.E0.addView(t7Var2, new LinearLayout.LayoutParams(bm.M(54.0f), -1));
            this.Q0.add(t7Var2);
            db9 iconView = t7Var2.getIconView();
            rxb rxbVar = this.I1;
            if (iconView != null) {
                xyb.s(t7Var2.getIconView(), i4, rxbVar, PorterDuff.Mode.SRC_IN);
            }
            if (t7Var2.getBackground() != null) {
                Drawable background = t7Var2.getBackground();
                tyb M = xyb.M(i3);
                t7Var2.setBackground(background);
                xyb.j(t7Var2, background, null, M, rxbVar);
            }
            t7Var = t7Var2;
        }
        t7Var.setContentDescription(str);
        t7Var.setOnClickListener(new lb(this, i, (byte) 7));
        return t7Var;
    }

    public final void G0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.m1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        m41.b0(this.y1).G(2131623980, 5000, fi6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void G1() {
        if (this.I == null) {
            try {
                int e0 = e0(vxb.s8);
                int e02 = e0(vxb.t8);
                if (e0 != this.w2 || e02 != this.x2) {
                    this.w2 = e0;
                    this.x2 = e02;
                    t7[] t7VarArr = {this.x0, this.w0, this.y0, this.z0, this.o0};
                    for (int i = 0; i < 5; i++) {
                        t7 t7Var = t7VarArr[i];
                        if (t7Var != null) {
                            t7Var.setIconColor(e0);
                            if (t7Var.getBackground() != null) {
                                vxb.F1(t7Var.getBackground(), e02, true);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    public final void H0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void H1() {
        if (q0()) {
            post(new loa(this, (byte) 14));
            return;
        }
        sqa sqaVar = this.K;
        if (sqaVar != null) {
            sqaVar.f();
        }
        asa asaVar = this.N;
        if (asaVar != null) {
            asaVar.f();
        }
        asa asaVar2 = this.O;
        if (asaVar2 != null) {
            asaVar2.f();
        }
        bsa bsaVar = this.M;
        if (bsaVar != null) {
            bsaVar.X(false);
        }
        asa asaVar3 = this.P;
        if (asaVar3 != null) {
            asaVar3.f();
        }
        wra wraVar = this.Q;
        if (wraVar != null) {
            wraVar.f();
        }
        bra braVar = this.R;
        if (braVar != null) {
            braVar.f();
        }
        vqa vqaVar = this.f0;
        if (vqaVar != null) {
            vqaVar.f();
        }
        for (msa msaVar : this.r2.values()) {
            msaVar.c.f();
        }
    }

    public boolean I() {
        return this instanceof yk5;
    }

    public final void I0(int i, long j) {
        nfb A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        TL_stories.TL_deleteAlbum tL_deleteAlbum = new TL_stories.TL_deleteAlbum();
        tL_deleteAlbum.peer = ij7.s1(i2).j1(A.b);
        tL_deleteAlbum.album_id = ((sfb) A.h.remove(c)).a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_deleteAlbum, null);
        A.g(true);
    }

    public final void I1(gra graVar, boolean z) {
        boolean z3;
        Integer num = 1;
        int i = 0;
        if (graVar.b && this.d) {
            z3 = true;
        } else {
            z3 = false;
        }
        hf9 fastScroll = graVar.h.getFastScroll();
        ObjectAnimator objectAnimator = graVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            graVar.c.cancel();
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
                graVar.c = ofFloat;
                ofFloat.setDuration(150L).start();
                fastScroll.setTag(num);
            }
        } else if (fastScroll.getTag() != null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, property, fastScroll.getAlpha(), 0.0f);
            ofFloat2.addListener(new dj4(fastScroll));
            graVar.c = ofFloat2;
            ofFloat2.setDuration(150L).start();
            fastScroll.animate().setListener(null).cancel();
            fastScroll.setTag(null);
        }
    }

    public final void J() {
        ipa ipaVar = this.b0;
        if (ipaVar != null && ipaVar.h()) {
            c39 currentPage = ipaVar.getCurrentPage();
            if (currentPage != null) {
                currentPage.b();
            }
            ipaVar.m(false, false);
        }
        mpa mpaVar = this.c0;
        if (mpaVar != null && mpaVar.f) {
            v1(false);
        }
    }

    public final void J0(int i, String str, long j) {
        nfb A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((sfb) A.h.get(c)).b = str;
        TL_stories.TL_updateAlbum tL_updateAlbum = new TL_stories.TL_updateAlbum();
        tL_updateAlbum.peer = ij7.s1(i2).j1(A.b);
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
                int i = vxb.t8;
                tv9 c0 = vxb.c0(e0(i), 5, -1);
                tyb M = xyb.M(i);
                t7Var.setBackground(c0);
                xyb.j(t7Var, c0, null, M, this.I1);
            }
        }
    }

    public final boolean K(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        gra[] graVarArr = this.n0;
        motionEvent.offsetLocation(x - graVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - graVarArr[0].getY()) - graVarArr[0].h.getFastScroll().getY());
        return graVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public final void K0(boolean z) {
        long j = this.G;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0 && !u0()) {
            for (int i2 = 0; i2 < 4; i2++) {
                int i3 = y2[i2];
                csa[] csaVarArr = this.w1;
                if (!csaVarArr[i3].h || z) {
                    long j2 = this.m1;
                    if (!ri3.B(j2)) {
                        csaVarArr[i3].h = false;
                        TLRPC.TL_messages_getSearchResultsPositions tL_messages_getSearchResultsPositions = new TLRPC.TL_messages_getSearchResultsPositions();
                        if (i3 == 0) {
                            byte b = csaVarArr[i3].q;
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
                        ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tL_messages_getSearchResultsPositions, new vt6(this, csaVarArr[i3].p, i3, (byte) 2)), eVar.getClassGuid());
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
        ipa ipaVar = this.b0;
        if (ipaVar != null) {
            int M = bm.M(48.0f) + this.i2;
            qm3 qm3Var = this.S0;
            if (qm3Var != null) {
                i = (int) qm3Var.c(bm.M(7.0f));
            } else {
                i = 0;
            }
            ipaVar.setPaddingTop(M + i);
        }
    }

    public final boolean L(int i) {
        csa[] csaVarArr = this.x1.n;
        if (csaVarArr == null) {
            return false;
        }
        csa[] csaVarArr2 = this.w1;
        if (i == 0) {
            csa csaVar = csaVarArr2[i];
            if (!csaVar.h) {
                int[] iArr = csaVar.f;
                int[] iArr2 = csaVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = csaVarArr2[i].f;
            int[] iArr4 = csaVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        csaVarArr2[i].a.addAll(csaVarArr[i].a);
        csaVarArr2[i].c.addAll(csaVarArr[i].c);
        for (Map.Entry entry : csaVarArr[i].d.entrySet()) {
            csaVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i2 = 0; i2 < 2; i2++) {
            csaVarArr2[i].b[i2] = csaVarArr[i].b[i2].clone();
            csa csaVar2 = csaVarArr2[i];
            int[] iArr5 = csaVar2.j;
            csa csaVar3 = csaVarArr[i];
            iArr5[i2] = csaVar3.j[i2];
            csaVar2.i[i2] = csaVar3.i[i2];
        }
        csaVarArr2[i].e.addAll(csaVarArr[i].e);
        return !csaVarArr[i].a.isEmpty();
    }

    public final void L0(int i) {
        int i2;
        int i3 = 2;
        csa[] csaVarArr = this.w1;
        if (i == 0) {
            byte b = csaVarArr[0].q;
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
        csaVarArr[i].g = true;
        e eVar = this.y1;
        eVar.getMediaDataController().Q0(this.m1, 50, 0, csaVarArr[i].k, i2, this.G, 1, eVar.getClassGuid(), csaVarArr[i].p, null, null);
    }

    public final void L1(boolean z) {
        ipa ipaVar;
        mpa mpaVar;
        boolean z3 = true;
        C(true, true);
        db9 db9Var = this.v0;
        if (db9Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.Y0 && (((ipaVar = this.b0) == null || !ipaVar.h()) && ((mpaVar = this.c0) == null || !mpaVar.f))) {
            f = Utilities.i(this.r0 + this.s0, 1.0f, 0.0f);
        }
        db9Var.setAlpha(f);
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

    public final boolean M(int i, lra lraVar) {
        final ?? r14;
        lra lraVar2;
        lra lraVar3;
        boolean z;
        boolean z3;
        rfb rfbVar;
        TLRPC.Chat M0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        hpa hpaVar;
        ?? r13;
        int i2;
        r6b r6bVar;
        boolean w;
        String str;
        c8 c8Var;
        boolean z4;
        lra lraVar4;
        c8 c8Var2;
        c8 c8Var3;
        msa z1;
        boolean m0 = m0(i);
        e eVar = this.y1;
        int currentAccount = eVar.getCurrentAccount();
        ij7 s1 = ij7.s1(currentAccount);
        long j = this.m1;
        TLRPC.User X1 = s1.X1(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        if (x0(i) && h && (z1 = z1(i)) != null) {
            int i3 = z1.b;
            lraVar.e2(2131231771, new qoa(this, i3, (byte) 0), fi6.M0(2131744358, null), false, true);
            h(lraVar, eVar, this.m1, i3);
            lraVar.e2(2131232808, new qoa(this, i3, (byte) 2), fi6.M0(2131744350, null), false, true);
            lraVar.e2(2131232118, new qoa(this, i3, (byte) 3), fi6.M0(2131744356, null), true, true);
            lraVar.w0();
            i(lraVar);
            return true;
        }
        if (i == 14) {
            ipa ipaVar = this.b0;
            if (ipaVar != null) {
                c39 currentPage = ipaVar.getCurrentPage();
                if (currentPage == null) {
                    r6bVar = null;
                } else {
                    r6bVar = currentPage.e;
                }
                if (r6bVar != null) {
                    long j2 = ipaVar.c;
                    int i4 = ipaVar.b;
                    if (j2 == wkc.h(i4).e()) {
                        w = true;
                    } else if (j2 >= 0) {
                        w = false;
                    } else {
                        w = bf2.w(5, ij7.s1(i4).M0(Long.valueOf(-j2)));
                    }
                    Runnable[] runnableArr = new Runnable[1];
                    if (!r6bVar.c) {
                        str = 0;
                        c8Var = lraVar.e2(2131231898, new ty9(r6bVar, runnableArr, (byte) 27), fi6.M0(2131750146, null), false, false);
                        z4 = true;
                    } else {
                        str = 0;
                        c8Var = null;
                        z4 = false;
                    }
                    if (ipaVar.b()) {
                        lraVar.e2(2131231833, new loa(this, (byte) 12), fi6.M0(2131750047, str), false, true);
                        z4 = true;
                    }
                    if (ipaVar.e.h()) {
                        if (r6bVar.i().isEmpty() && !currentPage.d) {
                            lraVar4 = lraVar;
                        } else {
                            lraVar.e2(2131232808, new loa(this, (byte) 13), fi6.M0(2131749981, str), false, true);
                            lraVar4 = lraVar;
                        }
                        z4 = true;
                    } else {
                        lraVar4 = lraVar;
                    }
                    if (z4) {
                        lraVar4.w0();
                    }
                    c8 B0 = lraVar4.B0(fi6.M0(2131750144, str));
                    c8 B02 = lraVar4.B0(fi6.M0(2131750148, str));
                    c8 B03 = lraVar4.B0(fi6.M0(2131750143, str));
                    c8 B04 = lraVar4.B0(fi6.M0(2131750145, str));
                    if (w) {
                        lraVar4.w0();
                        c8 B05 = lraVar4.B0(fi6.M0(2131750150, str));
                        c8Var3 = lraVar4.B0(fi6.M0(2131750149, str));
                        c8Var2 = B05;
                    } else {
                        c8Var2 = str;
                        c8Var3 = c8Var2;
                    }
                    r6b r6bVar2 = r6bVar;
                    aba abaVar = new aba(c8Var, r6bVar2, B0, B02, B03, B04, w, c8Var2, c8Var3);
                    c8 c8Var4 = c8Var2;
                    c8 c8Var5 = c8Var3;
                    runnableArr[0] = abaVar;
                    abaVar.run();
                    g39.l(B0, r6bVar2, runnableArr[0], 1);
                    g39.l(B02, r6bVar2, runnableArr[0], 2);
                    g39.l(B03, r6bVar2, runnableArr[0], 4);
                    g39.l(B04, r6bVar2, runnableArr[0], 8);
                    if (w) {
                        g39.l(c8Var4, r6bVar2, runnableArr[0], 256);
                        g39.l(c8Var5, r6bVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        } else if (i == 13 && X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit && (hpaVar = this.a0) != null) {
            int itemsCount = hpaVar.getItemsCount();
            if (itemsCount < eVar.getMessagesController().n4.B2.f()) {
                r13 = 0;
                lraVar.e2(2131232054, new loa(this, (byte) 5), fi6.M0(2131746359, null), false, true);
            } else {
                r13 = 0;
            }
            if (itemsCount > 1 && !hpaVar.d()) {
                lraVar.e2(2131232808, new loa(this, (byte) 6), fi6.M0(2131746332, r13), false, true);
            }
            if (itemsCount > 0) {
                if (hpaVar.d()) {
                    i2 = 2131746330;
                } else {
                    i2 = 2131746331;
                }
                lraVar.e2(2131232367, new loa(this, (byte) 7), fi6.M0(i2, r13), false, true);
            }
            if (!TextUtils.isEmpty(hpaVar.getCurrentLang())) {
                lraVar.e2(2131232118, new loa(this, (byte) 8), fi6.a0(r13, r13, 2131746333, qdc.F0(hpaVar.getCurrentLang(), r13, r13, false)), true, true);
                return true;
            }
        } else if (i == 11) {
            lraVar.e2(2131232123, new loa(this, (byte) 9), fi6.M0(2131745504, null), false, true);
            lraVar.w0();
            lraVar.e2(2131232193, new loa(this, (byte) 10), fi6.M0(2131754383, null), false, true);
            lraVar.e2(2131232118, new loa(this, (byte) 11), fi6.M0(2131751549, null), false, true);
            return true;
        } else {
            if ((i == 8 || x0(i)) && h) {
                r14 = 1;
                lraVar2 = lraVar;
                lraVar2.e2(2131231773, new loa(this, (byte) 3), fi6.M0(2131744367, null), false, true);
                lraVar2.w0();
            } else {
                lraVar2 = lraVar;
                r14 = 1;
            }
            i(lraVar2);
            if (!ri3.B(j)) {
                if (X1 == null || !X1.bot) {
                    lraVar2.e2(2131232087, new qoa(this, i, r14), fi6.M0(2131752617, null), false, true);
                    if (this.g1 != null && !w0() && (M0 = ij7.s1(currentAccount).M0(Long.valueOf(this.g1.id))) != null && (tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.edit_stories) {
                        lraVar3 = lraVar;
                        lraVar3.e2(2131232061, new loa(this, (byte) 4), fi6.M0(2131747452, null), false, true);
                    } else {
                        lraVar3 = lraVar;
                    }
                    csa[] csaVarArr = this.w1;
                    if (!m0) {
                        csa csaVar = csaVarArr[0];
                        if (!csaVar.w || !csaVar.v) {
                            boolean[] zArr = csaVar.i;
                            if (zArr[0] && zArr[r14] && csaVar.l) {
                                return r14;
                            }
                        }
                    }
                    lraVar3.w0();
                    final c8 B06 = lraVar3.B0(fi6.M0(2131748371, null));
                    final c8 B07 = lraVar3.B0(fi6.M0(2131748370, null));
                    if (m0) {
                        final ksa A1 = A1(i);
                        if (A1 != null && (rfbVar = A1.s) != null) {
                            B06.setChecked(rfbVar.n);
                            B07.setChecked(A1.s.o);
                        }
                        B06.setOnClickListener(new View.OnClickListener(this) {
                            public final nsa b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b = r5;
                                final ksa ksaVar = A1;
                                final c8 c8Var6 = B07;
                                final c8 c8Var7 = B06;
                                nsa nsaVar = this.b;
                                switch (b) {
                                    case 0:
                                        nsaVar.F1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                rfb rfbVar2;
                                                rfb rfbVar3;
                                                byte b2 = r4;
                                                c8 c8Var8 = c8Var6;
                                                c8 c8Var9 = c8Var7;
                                                ksa ksaVar2 = ksaVar;
                                                switch (b2) {
                                                    case 0:
                                                        if (ksaVar2 != null && (rfbVar2 = ksaVar2.s) != null) {
                                                            boolean z5 = c8Var9.getCheckView().a.q;
                                                            boolean z6 = c8Var8.getCheckView().a.q;
                                                            rfbVar2.n = z5;
                                                            rfbVar2.o = z6;
                                                            rfbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (ksaVar2 != null && (rfbVar3 = ksaVar2.s) != null) {
                                                            boolean z7 = c8Var9.getCheckView().a.q;
                                                            boolean z8 = c8Var8.getCheckView().a.q;
                                                            rfbVar3.n = z7;
                                                            rfbVar3.o = z8;
                                                            rfbVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        nsaVar.F1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                rfb rfbVar2;
                                                rfb rfbVar3;
                                                byte b2 = r4;
                                                c8 c8Var8 = c8Var7;
                                                c8 c8Var9 = c8Var6;
                                                ksa ksaVar2 = ksaVar;
                                                switch (b2) {
                                                    case 0:
                                                        if (ksaVar2 != null && (rfbVar2 = ksaVar2.s) != null) {
                                                            boolean z5 = c8Var9.getCheckView().a.q;
                                                            boolean z6 = c8Var8.getCheckView().a.q;
                                                            rfbVar2.n = z5;
                                                            rfbVar2.o = z6;
                                                            rfbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (ksaVar2 != null && (rfbVar3 = ksaVar2.s) != null) {
                                                            boolean z7 = c8Var9.getCheckView().a.q;
                                                            boolean z8 = c8Var8.getCheckView().a.q;
                                                            rfbVar3.n = z7;
                                                            rfbVar3.o = z8;
                                                            rfbVar3.d(true);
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
                            public final nsa b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b = r5;
                                final ksa ksaVar = A1;
                                final c8 c8Var6 = B06;
                                final c8 c8Var7 = B07;
                                nsa nsaVar = this.b;
                                switch (b) {
                                    case 0:
                                        nsaVar.F1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                rfb rfbVar2;
                                                rfb rfbVar3;
                                                byte b2 = r4;
                                                c8 c8Var8 = c8Var6;
                                                c8 c8Var9 = c8Var7;
                                                ksa ksaVar2 = ksaVar;
                                                switch (b2) {
                                                    case 0:
                                                        if (ksaVar2 != null && (rfbVar2 = ksaVar2.s) != null) {
                                                            boolean z5 = c8Var9.getCheckView().a.q;
                                                            boolean z6 = c8Var8.getCheckView().a.q;
                                                            rfbVar2.n = z5;
                                                            rfbVar2.o = z6;
                                                            rfbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (ksaVar2 != null && (rfbVar3 = ksaVar2.s) != null) {
                                                            boolean z7 = c8Var9.getCheckView().a.q;
                                                            boolean z8 = c8Var8.getCheckView().a.q;
                                                            rfbVar3.n = z7;
                                                            rfbVar3.o = z8;
                                                            rfbVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        nsaVar.F1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                rfb rfbVar2;
                                                rfb rfbVar3;
                                                byte b2 = r4;
                                                c8 c8Var8 = c8Var7;
                                                c8 c8Var9 = c8Var6;
                                                ksa ksaVar2 = ksaVar;
                                                switch (b2) {
                                                    case 0:
                                                        if (ksaVar2 != null && (rfbVar2 = ksaVar2.s) != null) {
                                                            boolean z5 = c8Var9.getCheckView().a.q;
                                                            boolean z6 = c8Var8.getCheckView().a.q;
                                                            rfbVar2.n = z5;
                                                            rfbVar2.o = z6;
                                                            rfbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (ksaVar2 != null && (rfbVar3 = ksaVar2.s) != null) {
                                                            boolean z7 = c8Var9.getCheckView().a.q;
                                                            boolean z8 = c8Var8.getCheckView().a.q;
                                                            rfbVar3.n = z7;
                                                            rfbVar3.o = z8;
                                                            rfbVar3.d(true);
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
                    byte b = csaVarArr[0].q;
                    if (b != 0 && b != r14) {
                        z = false;
                    } else {
                        z = r14;
                    }
                    B06.setChecked(z);
                    byte b2 = csaVarArr[0].q;
                    if (b2 != 0 && b2 != 2) {
                        z3 = false;
                    } else {
                        z3 = r14;
                    }
                    B07.setChecked(z3);
                    B06.setOnClickListener(new View.OnClickListener(this) {
                        public final nsa b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b3 = r4;
                            final c8 c8Var6 = B07;
                            final c8 c8Var7 = B06;
                            final nsa nsaVar = this.b;
                            switch (b3) {
                                case 0:
                                    nsaVar.F1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = r4;
                                            byte b5 = 0;
                                            c8 c8Var8 = c8Var6;
                                            c8 c8Var9 = c8Var7;
                                            nsa nsaVar2 = nsaVar;
                                            switch (b4) {
                                                case 0:
                                                    nsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    nsaVar2.y();
                                                    return;
                                                default:
                                                    nsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    nsaVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    nsaVar.F1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = r4;
                                            byte b5 = 0;
                                            c8 c8Var8 = c8Var7;
                                            c8 c8Var9 = c8Var6;
                                            nsa nsaVar2 = nsaVar;
                                            switch (b4) {
                                                case 0:
                                                    nsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    nsaVar2.y();
                                                    return;
                                                default:
                                                    nsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    nsaVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                            }
                        }
                    });
                    B07.setOnClickListener(new View.OnClickListener(this) {
                        public final nsa b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b3 = r14;
                            final c8 c8Var6 = B06;
                            final c8 c8Var7 = B07;
                            final nsa nsaVar = this.b;
                            switch (b3) {
                                case 0:
                                    nsaVar.F1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = r4;
                                            byte b5 = 0;
                                            c8 c8Var8 = c8Var6;
                                            c8 c8Var9 = c8Var7;
                                            nsa nsaVar2 = nsaVar;
                                            switch (b4) {
                                                case 0:
                                                    nsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    nsaVar2.y();
                                                    return;
                                                default:
                                                    nsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    nsaVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    nsaVar.F1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = r4;
                                            byte b5 = 0;
                                            c8 c8Var8 = c8Var7;
                                            c8 c8Var9 = c8Var6;
                                            nsa nsaVar2 = nsaVar;
                                            switch (b4) {
                                                case 0:
                                                    nsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    nsaVar2.y();
                                                    return;
                                                default:
                                                    nsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    nsaVar2.y();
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

    public final void M1(gra graVar) {
        boolean z;
        boolean g1 = graVar.h.g1();
        if (this.e2 != null) {
            if (g1) {
                graVar.h.setSectionsDrawBackground(false);
                qpa qpaVar = graVar.h;
                qpaVar.setSectionsBackgroundDrawer(new u0a(this, qpaVar, (byte) 6));
            }
            graVar.setDrawPageBackground(false);
        } else {
            if (g1) {
                graVar.h.setSectionsDrawBackground(this.h2);
            }
            if (this.h2 && !g1 && graVar.F != 15) {
                z = true;
            } else {
                z = false;
            }
            graVar.setDrawPageBackground(z);
        }
        if (graVar.F == 15) {
            Drawable drawable = graVar.P;
            if (drawable == null) {
                drawable = graVar.getBackground();
            }
            Drawable d = gv8.d(drawable, this.y1.getCurrentAccount(), this.m1, vxb.I.o());
            if (!this.h2) {
                graVar.setWallpaper(null);
                graVar.setBackground(d);
                graVar.setOutlineProvider(new sj((byte) 17));
                graVar.setClipToOutline(true);
                return;
            }
            graVar.setBackground(null);
            graVar.setClipToOutline(false);
            graVar.setWallpaper(d);
            return;
        }
        graVar.setClipToOutline(false);
        graVar.setBackground(null);
        graVar.setWallpaper(null);
    }

    public final void N(int i, ag9 ag9Var, boolean z) {
        nra nraVar;
        ArrayList arrayList = this.w1[i].e;
        int K0 = ((lb6) ag9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    if (K0 <= ((nra) arrayList.get(i2)).b) {
                        nraVar = (nra) arrayList.get(i2);
                        break;
                    }
                    i2++;
                } else {
                    nraVar = null;
                    break;
                }
            }
            if (nraVar == null) {
                nraVar = (nra) o40.h(1, arrayList);
            }
            if (nraVar != null) {
                z0(i, nraVar.d, nraVar.b + 1, z);
            }
        }
    }

    public final void N1(gra graVar) {
        boolean z;
        float f;
        int i;
        float f2;
        int i2 = graVar.F;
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
        FrameLayout.LayoutParams d = x2f.d(-1, -1.0f, 119, f, f3, f2, f2);
        d.topMargin = Z(graVar.F) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = graVar.s.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        graVar.s.setLayoutParams(d);
    }

    public final void O() {
        gra[] graVarArr;
        gra graVar;
        boolean z;
        int i;
        fg9 adapter;
        if (this.r1) {
            int i2 = 0;
            while (true) {
                graVarArr = this.n0;
                if (i2 < graVarArr.length) {
                    graVar = graVarArr[i2];
                    if (graVar.F == this.s1) {
                        break;
                    }
                    i2++;
                } else {
                    graVar = null;
                    break;
                }
            }
            if (graVar != null) {
                boolean m0 = m0(graVar.F);
                float f = this.q1;
                float f2 = 1.0f;
                int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                csa[] csaVarArr = this.w1;
                if (i3 == 0) {
                    this.r1 = false;
                    int i4 = this.t1;
                    int[] iArr = this.p1;
                    iArr[m0 ? 1 : 0] = i4;
                    if (!m0) {
                        doa.A(i4);
                    } else if (Y(graVar.F) >= 5) {
                        doa.E(this.t1);
                    }
                    for (int i5 = 0; i5 < graVarArr.length; i5++) {
                        gra graVar2 = graVarArr[i5];
                        if (graVar2 != null && graVar2.h != null && (((i = graVar2.F) == 0 || m0(i)) && (adapter = graVarArr[i5].h.getAdapter()) != null)) {
                            int b = adapter.b();
                            if (i5 == 0) {
                                csaVarArr[0].g(false);
                            }
                            graVarArr[i5].n.setVisibility(8);
                            graVarArr[i5].x.x1(iArr[m0 ? 1 : 0]);
                            graVarArr[i5].h.d0();
                            graVarArr[i5].h.invalidate();
                            if (adapter.b() == b) {
                                bm.Y3(graVarArr[i5].h);
                            } else {
                                adapter.f();
                            }
                        }
                    }
                    if (this.s >= 0) {
                        for (int i6 = 0; i6 < graVarArr.length; i6++) {
                            gra graVar3 = graVarArr[i6];
                            if (graVar3.F == this.s1) {
                                View m = graVar3.r.m(this.s);
                                if (m != null) {
                                    this.w = m.getTop();
                                }
                                gra graVar4 = graVarArr[i6];
                                graVar4.x.g1(this.s, (-graVar4.h.getPaddingTop()) + this.w);
                            }
                        }
                        return;
                    }
                    i1();
                } else if (f == 0.0f) {
                    this.r1 = false;
                    if (this.s1 == 0) {
                        csaVarArr[0].g(false);
                    }
                    graVar.n.setVisibility(8);
                    graVar.h.invalidate();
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
                    ofFloat.addUpdateListener(new hqa(this, graVar, (byte) 0));
                    ofFloat.addListener(new nr1(this, z, m0 ? 1 : 0, graVar));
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
            gra[] graVarArr = this.n0;
            if (i < graVarArr.length) {
                int childCount = graVarArr[i].h.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = graVarArr[i].h.getChildAt(i2);
                    if (childAt instanceof foa) {
                        ((foa) childAt).b(false, z);
                    } else if (childAt instanceof qsa) {
                        ((qsa) childAt).i(false, z);
                    } else if (childAt instanceof ioa) {
                        ((ioa) childAt).f(false, z);
                    } else if (childAt instanceof boa) {
                        ((boa) childAt).e(false, z);
                    } else if (childAt instanceof mz2) {
                        ((mz2) childAt).c(false, z);
                    } else if (childAt instanceof ji3) {
                        ((ji3) childAt).c0(false, z);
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
        rfb rfbVar;
        rfb rfbVar2;
        this.K1.a();
        vqa vqaVar = this.f0;
        if (vqaVar != null && (rfbVar2 = vqaVar.s) != null && rfbVar2 != null) {
            rfbVar2.z(vqaVar.w);
        }
        gpa gpaVar = this.h0;
        if (gpaVar != null && (rfbVar = gpaVar.s) != null && rfbVar != null) {
            rfbVar.z(gpaVar.w);
        }
        for (msa msaVar : this.r2.values()) {
            lsa lsaVar = msaVar.c;
            rfb rfbVar3 = lsaVar.s;
            if (rfbVar3 != null && rfbVar3 != null) {
                rfbVar3.z(lsaVar.w);
            }
        }
    }

    public final void P1(float f) {
        t7 t7Var = this.p0;
        if (t7Var == null) {
            return;
        }
        gra[] graVarArr = this.n0;
        gra graVar = graVarArr[1];
        float f2 = 0.0f;
        if (graVar != null && graVar.F == 11) {
            f2 = 0.0f + f;
        }
        int i = 0;
        gra graVar2 = graVarArr[0];
        if (graVar2 != null && graVar2.F == 11) {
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
        hpa hpaVar;
        if (!o0()) {
            return fi6.M0(2131752992, null);
        }
        if (z && (hpaVar = this.a0) != null) {
            return hpaVar.getBotPreviewsSubtitle();
        }
        vqa vqaVar = this.f0;
        if (vqaVar != null && vqaVar.s != null) {
            i = 0;
            i2 = 0;
            for (int i3 = 0; i3 < vqaVar.s.i.size(); i3++) {
                xa7 xa7Var = (xa7) vqaVar.s.i.get(i3);
                TL_stories.StoryItem storyItem = xa7Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (xa7.M4(messageMedia.document)) {
                        i2++;
                    } else if (xa7Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        } else {
            i = 0;
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return fi6.M0(2131752992, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(fi6.G(i, "Images", new Object[0]));
        }
        if (i2 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(fi6.G(i2, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public final void Q0(int i, View view, xa7 xa7Var, int i2) {
        TLRPC.WebPage webPage;
        String str;
        char c;
        int i3;
        int i4;
        boolean z;
        if (xa7Var != null && !this.r1) {
            mpa mpaVar = this.c0;
            if (mpaVar == null || !mpaVar.f) {
                int i5 = 0;
                boolean z3 = false;
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                boolean z7 = false;
                i5 = 0;
                String str2 = null;
                rfb rfbVar = null;
                if (this.F1) {
                    int i6 = 8;
                    if (i2 != 8 || q()) {
                        if (xa7.B0(xa7Var.k) == this.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        SparseArray[] sparseArrayArr = this.c1;
                        if (sparseArrayArr[c].indexOfKey(xa7Var.f1()) >= 0) {
                            sparseArrayArr[c].remove(xa7Var.f1());
                            if (!xa7Var.s(null, false)) {
                                this.d1--;
                            }
                        } else {
                            if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                                sparseArrayArr[c].put(xa7Var.f1(), xa7Var);
                                if (!xa7Var.s(null, false)) {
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
                        if (view instanceof foa) {
                            foa foaVar = (foa) view;
                            if (sparseArrayArr[c].indexOfKey(xa7Var.f1()) >= 0) {
                                z3 = true;
                            }
                            foaVar.b(z3, true);
                        } else if (view instanceof rsa) {
                            rsa rsaVar = (rsa) view;
                            if (sparseArrayArr[c].indexOfKey(xa7Var.f1()) >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            rsaVar.b(0, z, true);
                        } else if (view instanceof ioa) {
                            ioa ioaVar = (ioa) view;
                            if (sparseArrayArr[c].indexOfKey(xa7Var.f1()) >= 0) {
                                z4 = true;
                            }
                            ioaVar.f(z4, true);
                        } else if (view instanceof boa) {
                            boa boaVar = (boa) view;
                            if (sparseArrayArr[c].indexOfKey(xa7Var.f1()) >= 0) {
                                z5 = true;
                            }
                            boaVar.e(z5, true);
                        } else if (view instanceof mz2) {
                            mz2 mz2Var = (mz2) view;
                            if (sparseArrayArr[c].indexOfKey(xa7Var.f1()) >= 0) {
                                z6 = true;
                            }
                            mz2Var.c(z6, true);
                        } else if (view instanceof qsa) {
                            qsa qsaVar = (qsa) view;
                            if (sparseArrayArr[c].indexOfKey(xa7Var.f1()) >= 0) {
                                z7 = true;
                            }
                            qsaVar.i(z7, true);
                        }
                    } else {
                        return;
                    }
                } else {
                    spa spaVar = this.u1;
                    csa[] csaVarArr = this.w1;
                    e eVar = this.y1;
                    if (i2 == 0) {
                        csa csaVar = csaVarArr[i2];
                        int i7 = i - csaVar.m;
                        if (i7 >= 0 && i7 < csaVar.a.size()) {
                            PhotoViewer.r0().T1(null, eVar, null);
                            PhotoViewer.r0().n1(csaVarArr[i2].a, i7, this.m1, this.f1, this.G, spaVar);
                        }
                    } else if (i2 != 2 && i2 != 4) {
                        if (i2 == 5) {
                            PhotoViewer.r0().T1(null, eVar, null);
                            int indexOf = csaVarArr[i2].a.indexOf(xa7Var);
                            if (indexOf < 0) {
                                PhotoViewer.r0().n1(go4.t(xa7Var), 0, 0L, 0L, 0L, spaVar);
                            } else {
                                PhotoViewer.r0().n1(csaVarArr[i2].a, indexOf, this.m1, this.f1, this.G, spaVar);
                            }
                        } else if (i2 == 1) {
                            if (view instanceof foa) {
                                foa foaVar2 = (foa) view;
                                TLRPC.Document F0 = xa7Var.F0();
                                if (foaVar2.H) {
                                    if (xa7Var.x()) {
                                        PhotoViewer.r0().T1(null, eVar, null);
                                        int indexOf2 = csaVarArr[i2].a.indexOf(xa7Var);
                                        if (indexOf2 < 0) {
                                            PhotoViewer.r0().n1(go4.t(xa7Var), 0, 0L, 0L, 0L, spaVar);
                                            return;
                                        }
                                        PhotoViewer.r0().n1(csaVarArr[i2].a, indexOf2, this.m1, this.f1, this.G, spaVar);
                                        return;
                                    }
                                    bm.t2(xa7Var, eVar.getParentActivity(), eVar);
                                } else if (!foaVar2.G) {
                                    xa7 message = foaVar2.getMessage();
                                    message.P = true;
                                    eVar.getFileLoader().Z(F0, message, 0, 0);
                                    foaVar2.f(true);
                                } else {
                                    eVar.getFileLoader().g(F0);
                                    foaVar2.f(true);
                                }
                            }
                        } else if (i2 == 3) {
                            try {
                                if (xa7.o1(xa7Var.k) != null) {
                                    webPage = xa7.o1(xa7Var.k).webpage;
                                } else {
                                    webPage = null;
                                }
                                if (webPage != null && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                                    if (webPage.cached_page != null) {
                                        LaunchActivity launchActivity = LaunchActivity.I1;
                                        if (launchActivity == null || launchActivity.O() == null || LaunchActivity.I1.O().k(xa7Var) == null) {
                                            eVar.createArticleViewer(false).L(xa7Var, null, null, null);
                                            return;
                                        }
                                        return;
                                    }
                                    String str3 = webPage.embed_url;
                                    if (str3 != null && str3.length() != 0) {
                                        hy3.D0(eVar, xa7Var, this.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                        return;
                                    }
                                    str = webPage.url;
                                } else {
                                    str = null;
                                }
                                if (str == null) {
                                    ArrayList arrayList = ((ioa) view).F;
                                    if (arrayList.size() > 0) {
                                        str2 = ((CharSequence) arrayList.get(0)).toString();
                                    }
                                    str = str2;
                                }
                                if (str != null) {
                                    c1(str);
                                }
                            } catch (Exception e) {
                                zf4.g(e, true);
                            }
                        } else if (m0(i2)) {
                            ksa A1 = A1(i2);
                            if (A1 != null) {
                                rfbVar = A1.s;
                            }
                            if (rfbVar != null) {
                                gmb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                                Context context = getContext();
                                int f1 = xa7Var.f1();
                                ggb a = ggb.a(this.n0[0].h);
                                a.e = new qn9(rfbVar, (byte) 29);
                                if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                                    i5 = bm.M(68.0f);
                                }
                                a.s += i5;
                                orCreateStoryViewer.G(context, f1, rfbVar, a);
                            } else {
                                return;
                            }
                        }
                    } else if (view instanceof boa) {
                        ((boa) view).a();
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
        gra graVar = this.n0[1];
        if (graVar == null || graVar.F != 11) {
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
        scaleX.scaleY(f3).withEndAction(new woa(this, z, (byte) 0)).setDuration(420L).setInterpolator(f73.h).start();
    }

    public final gra R(int i) {
        int i2 = 0;
        while (true) {
            gra[] graVarArr = this.n0;
            if (i2 < graVarArr.length) {
                gra graVar = graVarArr[i2];
                if (graVar != null && graVar.F == i) {
                    return graVar;
                }
                i2++;
            } else {
                return null;
            }
        }
    }

    public final boolean R0(xa7 xa7Var, View view, int i, boolean z) {
        mpa mpaVar;
        char c;
        int i2;
        int i3;
        final TL_stories.StoryItem storyItem;
        vqa vqaVar;
        rfb rfbVar;
        if (!this.F1) {
            e eVar = this.y1;
            if (eVar.getParentActivity() != null && xa7Var != null && ((mpaVar = this.c0) == null || !mpaVar.f)) {
                bm.w1(eVar.getParentActivity().getCurrentFocus());
                long j = this.m1;
                int i4 = 8;
                if (z && ((x0(getClosestTab()) || getClosestTab() == 8) && !this.F1)) {
                    if (view instanceof qsa) {
                        qsa qsaVar = (qsa) view;
                        qsaVar.k(qsaVar.r, qsaVar.n, true);
                    }
                    TL_stories.StoryItem storyItem2 = xa7Var.l;
                    if (storyItem2 != null) {
                        HashSet hashSet = new HashSet();
                        ArrayList<Integer> arrayList = storyItem2.albums;
                        if (arrayList != null) {
                            hashSet.addAll(arrayList);
                        }
                        boolean x0 = x0(getClosestTab());
                        q06 L = q06.L(eVar, view);
                        q06 M = L.M();
                        M.b(2131231246, fi6.M0(2131753742, null), new uo1(L, (byte) 0), false);
                        M.k();
                        q06.e(M, getStoriesController().A(j, true), hashSet, true, new aq9((Object) this, (Object) storyItem2, L, (byte) 24), new tv0(this, hashSet, storyItem2, L, (byte) 22));
                        L.b(2131231773, fi6.M0(2131744365, null), new j20(L, M, (byte) 12), false);
                        L.k();
                        L.b(2131232367, fi6.M0(2131744349, null), new mla(this, xa7Var, view, i, (byte) 4), false);
                        if (x0) {
                            int x1 = x1(getClosestTab());
                            String v = getStoriesController().v(x1, j);
                            L.b(2131232808, fi6.M0(2131744350, null), new qoa(this, x1, (byte) 4), false);
                            storyItem = storyItem2;
                            L.b(2131232339, fi6.M0(2131744351, null), new mla(this, x1, storyItem, v, (byte) 5), false);
                        } else {
                            storyItem = storyItem2;
                            if (getClosestTab() == 8 && (vqaVar = this.f0) != null && (rfbVar = vqaVar.s) != null) {
                                if (rfbVar.m(storyItem.id)) {
                                    L.b(2131231007, fi6.M0(2131744347, null), new Runnable(this) {
                                        public final nsa b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            nsa nsaVar = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nsaVar.I1, nsaVar.getContext());
                                                    String M0 = fi6.M0(2131751446, null);
                                                    de deVar = alertDialog$Builder.a;
                                                    deVar.S = M0;
                                                    deVar.U = fi6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(fi6.M0(2131751557, null), new cpa(nsaVar, storyItem3));
                                                    alertDialog$Builder.g(fi6.M0(2131752564, null), new gja((byte) 6));
                                                    deVar.show();
                                                    deVar.i();
                                                    return;
                                                case 1:
                                                    nsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    nsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    nsaVar.G0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                } else {
                                    L.b(2131231003, fi6.M0(2131744352, null), new Runnable(this) {
                                        public final nsa b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            nsa nsaVar = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nsaVar.I1, nsaVar.getContext());
                                                    String M0 = fi6.M0(2131751446, null);
                                                    de deVar = alertDialog$Builder.a;
                                                    deVar.S = M0;
                                                    deVar.U = fi6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(fi6.M0(2131751557, null), new cpa(nsaVar, storyItem3));
                                                    alertDialog$Builder.g(fi6.M0(2131752564, null), new gja((byte) 6));
                                                    deVar.show();
                                                    deVar.i();
                                                    return;
                                                case 1:
                                                    nsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    nsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    nsaVar.G0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                }
                            }
                            L.b(2131232061, fi6.M0(2131744357, null), new Runnable(this) {
                                public final nsa b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stories.StoryItem storyItem3 = storyItem;
                                    nsa nsaVar = this.b;
                                    switch (b) {
                                        case 0:
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nsaVar.I1, nsaVar.getContext());
                                            String M0 = fi6.M0(2131751446, null);
                                            de deVar = alertDialog$Builder.a;
                                            deVar.S = M0;
                                            deVar.U = fi6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                            alertDialog$Builder.j(fi6.M0(2131751557, null), new cpa(nsaVar, storyItem3));
                                            alertDialog$Builder.g(fi6.M0(2131752564, null), new gja((byte) 6));
                                            deVar.show();
                                            deVar.i();
                                            return;
                                        case 1:
                                            nsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                            return;
                                        case 2:
                                            nsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                            return;
                                        default:
                                            nsaVar.G0(storyItem3);
                                            return;
                                    }
                                }
                            }, false);
                        }
                        L.b(2131232118, fi6.M0(2131751557, null), new Runnable(this) {
                            public final nsa b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r3;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                nsa nsaVar = this.b;
                                switch (b) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nsaVar.I1, nsaVar.getContext());
                                        String M0 = fi6.M0(2131751446, null);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.S = M0;
                                        deVar.U = fi6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(fi6.M0(2131751557, null), new cpa(nsaVar, storyItem3));
                                        alertDialog$Builder.g(fi6.M0(2131752564, null), new gja((byte) 6));
                                        deVar.show();
                                        deVar.i();
                                        return;
                                    case 1:
                                        nsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        return;
                                    case 2:
                                        nsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        return;
                                    default:
                                        nsaVar.G0(storyItem3);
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
                    if (xa7.B0(xa7Var.k) == j) {
                        c = 0;
                    } else {
                        c = 1;
                    }
                    SparseArray[] sparseArrayArr = this.c1;
                    sparseArrayArr[c].put(xa7Var.f1(), xa7Var);
                    if (!xa7Var.s(null, false)) {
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
                    if (view instanceof foa) {
                        ((foa) view).b(true, true);
                    } else if (view instanceof rsa) {
                        ((rsa) view).b(i, true, true);
                    } else if (view instanceof ioa) {
                        ((ioa) view).f(true, true);
                    } else if (view instanceof boa) {
                        ((boa) view).e(true, true);
                    } else if (view instanceof mz2) {
                        ((mz2) view).c(true, true);
                    } else if (view instanceof qsa) {
                        ((qsa) view).i(true, true);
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
        rfb rfbVar;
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
                    xa7 xa7Var = (xa7) sparseArrayArr[0].valueAt(i3);
                    vqa vqaVar = this.f0;
                    if (vqaVar != null && (rfbVar = vqaVar.s) != null && !rfbVar.m(xa7Var.f1())) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nsa.S1(boolean):void");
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
        gra graVar;
        int i;
        int i2;
        gra graVar2;
        int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        gra[] graVarArr = this.n0;
        if (i3 != 0 || graVarArr[1].getVisibility() == 0) {
            if (this.k1) {
                graVarArr[0].setTranslationX((-f) * graVar2.getMeasuredWidth());
                graVarArr[1].setTranslationX(graVarArr[0].getMeasuredWidth() - (graVarArr[0].getMeasuredWidth() * f));
            } else {
                graVarArr[0].setTranslationX(graVar.getMeasuredWidth() * f);
                graVarArr[1].setTranslationX((graVarArr[0].getMeasuredWidth() * f) - graVarArr[0].getMeasuredWidth());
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
                gra graVar3 = graVarArr[0];
                graVarArr[0] = graVarArr[1];
                graVarArr[1] = graVar3;
                graVar3.setVisibility(8);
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
            gra[] graVarArr = this.n0;
            boolean z = false;
            gra graVar = graVarArr[0];
            if (graVar != null) {
                int i = graVar.F;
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
                        doa.A(T);
                    } else if (Y(graVarArr[0].F) >= 5 || x0(graVarArr[0].F)) {
                        doa.E(T);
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
            gra[] graVarArr = this.n0;
            boolean z = false;
            gra graVar = graVarArr[0];
            if (graVar != null) {
                if (!this.n1 || !m0(graVar.F)) {
                    int i = graVarArr[0].F;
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
                            doa.A(T);
                        } else if (Y(graVarArr[0].F) >= 5 || x0(graVarArr[0].F)) {
                            doa.E(T);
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
        gra[] graVarArr = this.n0;
        gra graVar = graVarArr[1];
        if (graVar != null && h0(graVar.F)) {
            f2 = 0.0f + f;
        }
        gra graVar2 = graVarArr[0];
        if (graVar2 != null && h0(graVar2.F)) {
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
        isa isaVar = this.h0.x;
        if (isaVar != null) {
            if (z && getClosestTab() == 9) {
                z5 = true;
            } else {
                z5 = false;
            }
            isaVar.b(z5);
        }
        isa isaVar2 = this.f0.x;
        if (isaVar2 != null) {
            if (z && getClosestTab() == 8) {
                z4 = true;
            } else {
                z4 = false;
            }
            isaVar2.b(z4);
        }
        for (msa msaVar : this.r2.values()) {
            lsa lsaVar = msaVar.c;
            if (lsaVar.s != null) {
                isa isaVar3 = lsaVar.x;
                if (z && getClosestTab() == msaVar.a) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                isaVar3.b(z3);
            }
        }
        t7 t7Var = this.q0;
        if (t7Var != null) {
            fqa fqaVar = this.M0;
            if (fqaVar != null && fqaVar.a() && getSelectedTab() == 11) {
                i = 2131745508;
            } else {
                i = 2131745476;
            }
            t7Var.setSearchFieldHint(fi6.M0(i, null));
        }
        D();
        C(true, true);
    }

    public final float X(float f) {
        float f2 = 0.0f;
        if (n0()) {
            return 0.0f;
        }
        gra[] graVarArr = this.n0;
        gra graVar = graVarArr[1];
        if (graVar != null && t0(graVar.F) && graVarArr[1].F != 11) {
            f2 = 0.0f + f;
        }
        gra graVar2 = graVarArr[0];
        if (graVar2 != null && t0(graVar2.F) && graVarArr[0].F != 11) {
            return (1.0f - f) + f2;
        }
        return f2;
    }

    public void X0(float f) {
        O0();
    }

    public final int Y(int i) {
        ksa A1;
        rfb rfbVar;
        if (m0(i) && (A1 = A1(i)) != null && (rfbVar = A1.s) != null) {
            return rfbVar.g();
        }
        return 0;
    }

    public final void Y0(int i, long j, e eVar) {
        new fba(eVar, j, this.p1[1], new nt7(this, j, i, (byte) 2)).show();
    }

    public final int Z(int i) {
        float f;
        mpa mpaVar = this.c0;
        if (mpaVar != null && (x0(i) || i == 8)) {
            f = mpaVar.getVisibilityFactor() * bm.M(40.0f);
        } else {
            f = 0.0f;
        }
        return (int) f;
    }

    public final void Z0(int i, long j, e eVar) {
        dk.s0(eVar, fi6.M0(2131751557, null), bm.V2(fi6.a0(null, null, 2131744355, getStoriesController().v(i, j))), fi6.M0(2131751557, null), true, new ld2(this, j, i, (byte) 5));
    }

    public final void a1(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        rxb resourceProvider = eVar.getResourceProvider();
        fg fgVar = new fg(this, j, i, (byte) 6);
        Pattern pattern = dk.a;
        dk.O(context, eVar, fi6.M0(2131744342, null), fi6.M0(2131744341, null), fi6.M0(2131744340, null), v, 12, fi6.M0(2131745920, null), resourceProvider, fgVar);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.ui));
        hashSet.add(Integer.valueOf(vxb.X5));
        hashSet.add(Integer.valueOf(vxb.si));
        hashSet.add(Integer.valueOf(vxb.ti));
        hashSet.add(Integer.valueOf(vxb.E6));
        hashSet.add(Integer.valueOf(vxb.D6));
        hashSet.add(Integer.valueOf(vxb.t6));
        hashSet.add(Integer.valueOf(vxb.kj));
        hashSet.add(Integer.valueOf(vxb.ri));
        hashSet.add(Integer.valueOf(vxb.u6));
        hashSet.add(Integer.valueOf(vxb.D7));
        hashSet.add(Integer.valueOf(vxb.T8));
        hashSet.add(Integer.valueOf(vxb.R8));
        hashSet.add(Integer.valueOf(vxb.s6));
        hashSet.add(Integer.valueOf(vxb.g6));
        hashSet.add(Integer.valueOf(vxb.di));
        hashSet.add(Integer.valueOf(vxb.Y6));
        hashSet.add(Integer.valueOf(vxb.Z6));
        hashSet.add(Integer.valueOf(vxb.X6));
        hashSet.add(Integer.valueOf(vxb.r7));
        hashSet.add(Integer.valueOf(vxb.n7));
        hashSet.add(Integer.valueOf(vxb.q7));
        hashSet.add(Integer.valueOf(vxb.Vd));
        hashSet.add(Integer.valueOf(vxb.hd));
    }

    public final void b1(int i, boolean z) {
        gra[] graVarArr = this.n0;
        if (graVarArr[0].F == i) {
            return;
        }
        gra graVar = graVarArr[1];
        graVar.F = i;
        graVar.setVisibility(0);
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
            gra[] graVarArr = this.n0;
            if (i2 >= graVarArr.length) {
                break;
            }
            gra graVar = graVarArr[i2];
            if (graVar != null) {
                int i4 = graVar.F;
                if ((z && i == 8 && x0(i4)) || i4 == i) {
                    i3++;
                    width = graVarArr[i2].getTranslationX();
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
            gra[] graVarArr = this.n0;
            if (i2 < graVarArr.length) {
                gra graVar = graVarArr[i2];
                if (graVar != null) {
                    int i3 = graVar.F;
                    if ((z && i == 8 && x0(i3)) || i3 == i) {
                        f = (1.0f - Math.abs(graVarArr[i2].getTranslationX() / getWidth())) + f;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nsa.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        iqa iqaVar = this.L0;
        if (iqaVar != null) {
            canvas.save();
            canvas.translate(iqaVar.getX(), iqaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        eqa eqaVar = this.U0;
        if (eqaVar != null) {
            int i = eqaVar.U;
            if ((i == 3 || i == 1) && this.S0 == null) {
                canvas.save();
                canvas.translate(eqaVar.getX(), eqaVar.getY());
                eqaVar.setDrawOverlay(true);
                eqaVar.draw(canvas);
                eqaVar.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.h2 && (view instanceof gra) && this.l2 < this.j2) {
            canvas.save();
            canvas.clipRect(0, -this.l2, getWidth(), getHeight() + this.k2);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        } else if (view == this.U0 && this.S0 == null) {
            canvas.save();
            gra[] graVarArr = this.n0;
            float top = graVarArr[0].getTop();
            mpa mpaVar = this.c0;
            if (mpaVar != null && ((i = graVarArr[0].F) == 8 || x0(i))) {
                top -= mpaVar.getVisualHeight();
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
        rxb rxbVar = this.I1;
        if (rxbVar != null) {
            return rxbVar.i(i);
        }
        return vxb.v0(null, i, false);
    }

    public final void e1(ArrayList arrayList, boolean z) {
        boolean z3;
        boolean z4;
        vqa vqaVar = this.f0;
        if (vqaVar != null && vqaVar.s != null) {
            e eVar = this.y1;
            if (z && arrayList.size() > eVar.getMessagesController().n4.y2.f()) {
                o40.w(fi6.G(eVar.getMessagesController().n4.y2.f(), "StoriesPinLimit", new Object[0]), m41.b0(eVar), 2131623982, 36);
                return;
            }
            rfb rfbVar = vqaVar.s;
            int i = rfbVar.c;
            ArrayList arrayList2 = rfbVar.g;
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
            if (arrayList3.size() > ij7.s1(i).n4.y2.f()) {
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
                    rfbVar.d(true);
                    TL_stories.TL_togglePinnedToTop tL_togglePinnedToTop = new TL_stories.TL_togglePinnedToTop();
                    tL_togglePinnedToTop.id.addAll(arrayList2);
                    tL_togglePinnedToTop.peer = ij7.s1(i).j1(rfbVar.d);
                    ConnectionsManager.getInstance(i).sendRequest(tL_togglePinnedToTop, new eh2((byte) 11));
                }
                z5 = z3;
            }
            if (z5) {
                o40.w(fi6.G(eVar.getMessagesController().n4.y2.f(), "StoriesPinLimit", new Object[0]), m41.b0(eVar), 2131623982, 36);
            } else if (z) {
                m41.b0(eVar).I(2131624056, bm.V2(fi6.G(arrayList.size(), "StoriesPinned", new Object[0])), fi6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
            } else {
                o40.w(fi6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), m41.b0(eVar), 2131624062, 36);
            }
        }
    }

    public final void f(View view) {
        gra[] graVarArr = this.n0;
        addView(view, Math.max(indexOfChild(graVarArr[0]), indexOfChild(graVarArr[1])) + 1, x2f.e(-1, 0, 48));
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
        gra graVar;
        hpa hpaVar;
        int i2;
        int i3;
        int closestTab = getClosestTab();
        iqa iqaVar = this.L0;
        SparseIntArray sparseIntArray = iqaVar.P;
        int i4 = iqaVar.n;
        int i5 = -1;
        if (z) {
            i = 1;
        } else {
            i = -1;
        }
        int i6 = sparseIntArray.get(i4 + i, -1);
        mpa mpaVar = this.c0;
        if (mpaVar != null) {
            if (!x0(closestTab) && closestTab != 8) {
                if (x0(i6) || i6 == 8) {
                    i5 = mpaVar.getCurrentAlbumId();
                }
            } else {
                usc uscVar = mpaVar.b;
                SparseIntArray sparseIntArray2 = uscVar.c0;
                int i7 = uscVar.G;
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
                gra[] graVarArr = this.n0;
                gra graVar2 = graVarArr[0];
                if (graVar2 != null && graVar2.F == 13 && (hpaVar = this.a0) != null) {
                    ds0 ds0Var = hpaVar.n;
                    if (!z) {
                    }
                }
                gra graVar3 = graVarArr[0];
                ipa ipaVar = this.b0;
                if (graVar3 != null && graVar3.F == 14 && ipaVar != null) {
                    ds0 ds0Var2 = ipaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.F1 || (graVar = graVarArr[0]) == null || graVar.F != 13) && ((ipaVar == null || !ipaVar.h()) && (mpaVar == null || !mpaVar.f))) {
                    L1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    j0();
                    this.B1 = false;
                    this.A1 = true;
                    this.C1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    iqaVar.setEnabled(false);
                    gra graVar4 = graVarArr[1];
                    graVar4.F = i6;
                    graVar4.setVisibility(0);
                    this.k1 = z;
                    E1(true);
                    if (z) {
                        graVarArr[1].setTranslationX(graVarArr[0].getMeasuredWidth());
                    } else {
                        graVarArr[1].setTranslationX(-graVarArr[0].getMeasuredWidth());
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
                spannableStringBuilder.append((CharSequence) fi6.M0(2131746344, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.c2.setSpan(new ip2(2131231151, 0), 0, 1, 33);
                this.c2.append((CharSequence) "  ").append((CharSequence) fi6.M0(2131744369, null));
            }
        }
        return this.c2;
    }

    public final boolean g0() {
        SparseArray[] sparseArrayArr;
        xa7 xa7Var;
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
                if (num.intValue() > 0 && (xa7Var = (xa7) sparseArrayArr[i].get(num.intValue())) != null && (message = xa7Var.k) != null && message.noforwards) {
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

    public SparseArray<xa7> getActionModeSelected() {
        return this.c1[0];
    }

    public float getBottomButtonStoriesVisibility() {
        gra graVar;
        gra graVar2;
        boolean z;
        boolean z3;
        rfb rfbVar;
        rfb rfbVar2;
        float f = 1.0f;
        gra[] graVarArr = this.n0;
        if (graVarArr != null && (graVar = graVarArr[0]) != null && (graVar2 = graVarArr[1]) != null && graVar.w != null && graVar2.w != null) {
            int i = graVar.F;
            int i2 = graVar2.F;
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
                float visibilityFactor = 1.0f - graVarArr[0].w.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - graVarArr[1].w.getVisibilityFactor();
                ksa A1 = A1(graVarArr[0].F);
                if (i == 8 || (A1 != null && (rfbVar2 = A1.s) != null && rfbVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                ksa A12 = A1(i2);
                if (i2 != 8 && (A12 == null || (rfbVar = A12.s) == null || rfbVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z3) {
                    f = visibilityFactor;
                }
                return bm.U1(visibilityFactor, f, Math.abs(graVarArr[0].getTranslationX() / graVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        gra[] graVarArr = this.n0;
        gra graVar = graVarArr[1];
        if (graVar != null && graVar.getVisibility() == 0) {
            if (this.j1 && !this.l1) {
                return graVarArr[1].F;
            }
            if (Math.abs(graVarArr[1].getTranslationX()) < graVarArr[1].getMeasuredWidth() / 2.0f) {
                return graVarArr[1].F;
            }
        }
        return getSelectedTab();
    }

    public ag9 getCurrentListView() {
        tqa tqaVar;
        gra graVar = this.n0[0];
        int i = graVar.F;
        if (i == 13) {
            return this.a0.getCurrentListView();
        }
        if (i == 14) {
            return this.b0.getCurrentListView();
        }
        if (i == 12 && (tqaVar = this.W) != null) {
            return tqaVar.a.A0;
        }
        return graVar.h;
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

    public db9 getSearchOptionsItem() {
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
        mpa mpaVar = this.c0;
        if (mpaVar != null && currentTabId == 8) {
            int currentAlbumId = mpaVar.getCurrentAlbumId();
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
            gra[] graVarArr = this.n0;
            if (i < graVarArr.length) {
                gra graVar = graVarArr[i];
                if (graVar != null) {
                    f = ((1.0f - Math.abs(graVar.getTranslationX() / getWidth())) * graVar.F) + f;
                }
                i++;
            } else {
                return f;
            }
        }
    }

    public ArrayList<zyb> getThemeDescriptions() {
        ArrayList<zyb> arrayList = new ArrayList<>();
        arrayList.add(new zyb(this.D0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.t6));
        int i = vxb.t8;
        arrayList.add(new zyb(this.o0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        t7 t7Var = this.x0;
        if (t7Var != null) {
            arrayList.add(new zyb(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        }
        t7 t7Var2 = this.w0;
        if (t7Var2 != null) {
            arrayList.add(new zyb(t7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        }
        Drawable[] drawableArr = {this.G0};
        int i2 = vxb.s8;
        ImageView imageView = this.F0;
        arrayList.add(new zyb(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (yyb) null, i2));
        arrayList.add(new zyb(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        arrayList.add(new zyb(this.E0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.X5));
        arrayList.add(new zyb(this.L0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (yyb) null, vxb.pi));
        iqa iqaVar = this.L0;
        arrayList.add(new zyb(iqaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (yyb) null, vxb.oi));
        arrayList.add(new zyb(iqaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (yyb) null, vxb.ni));
        arrayList.add(new zyb(iqaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (yyb) null, vxb.qi));
        eqa eqaVar = this.U0;
        if (eqaVar != null) {
            arrayList.add(new zyb(eqaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (yyb) null, vxb.p7));
            arrayList.add(new zyb(eqaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (yyb) null, vxb.o7));
            arrayList.add(new zyb(eqaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (yyb) null, vxb.s7));
            arrayList.add(new zyb(eqaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (yyb) null, vxb.u7));
        }
        final int i3 = 0;
        while (true) {
            gra[] graVarArr = this.n0;
            if (i3 < graVarArr.length) {
                yyb yybVar = new yyb() {
                    @Override
                    public final void b() {
                        gra[] graVarArr2 = nsa.this.n0;
                        int i4 = i3;
                        qpa qpaVar = graVarArr2[i4].h;
                        if (qpaVar != null) {
                            int childCount = qpaVar.getChildCount();
                            for (int i5 = 0; i5 < childCount; i5++) {
                                View childAt = graVarArr2[i4].h.getChildAt(i5);
                                if (childAt instanceof rsa) {
                                    rsa rsaVar = (rsa) childAt;
                                    for (int i6 = 0; i6 < 6; i6++) {
                                        rsaVar.a[i6].e.invalidate();
                                    }
                                } else if (childAt instanceof d49) {
                                    ((d49) childAt).A(0);
                                } else if (childAt instanceof tkc) {
                                    ((tkc) childAt).i(0);
                                }
                            }
                        }
                    }

                    @Override
                    public final void a(float f) {
                    }
                };
                arrayList.add(new zyb(graVarArr[i3].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.m8));
                arrayList.add(new zyb(graVarArr[i3].h, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.c6));
                arrayList.add(new zyb(graVarArr[i3].w, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.W6));
                int i4 = vxb.b6;
                arrayList.add(new zyb(graVarArr[i3].h, 0, new Class[]{kh6.class}, new String[]{"progressBar"}, (Drawable[]) null, (yyb) null, i4));
                arrayList.add(new zyb(graVarArr[i3].h, 0, new Class[]{tkc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, yybVar, vxb.h6));
                arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, yybVar, vxb.I7));
                arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, yybVar, vxb.J7));
                arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, yybVar, vxb.K7));
                arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, yybVar, vxb.L7));
                arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, yybVar, vxb.M7));
                arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, yybVar, vxb.N7));
                arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, yybVar, vxb.O7));
                int i5 = vxb.c7;
                arrayList.add(new zyb(graVarArr[i3].h, 8192, new Class[]{foa.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, i5));
                int i6 = vxb.e7;
                arrayList.add(new zyb(graVarArr[i3].h, 16384, new Class[]{foa.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, i6));
                arrayList.add(new zyb(graVarArr[i3].h, 8, new Class[]{foa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (yyb) null, vxb.ij));
                arrayList.add(new zyb(graVarArr[i3].h, 0, new Class[]{kh6.class}, new String[]{"progressBar"}, (Drawable[]) null, (yyb) null, i4));
                arrayList.add(new zyb(graVarArr[i3].h, 8192, new Class[]{boa.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, i5));
                arrayList.add(new zyb(graVarArr[i3].h, 16384, new Class[]{boa.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, i6));
                arrayList.add(new zyb(graVarArr[i3].h, 8192, new Class[]{ioa.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, i5));
                arrayList.add(new zyb(graVarArr[i3].h, 16384, new Class[]{ioa.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, i6));
                arrayList.add(new zyb(graVarArr[i3].h, 8192, new Class[]{rsa.class}, (Paint) null, (Drawable[]) null, yybVar, i5));
                arrayList.add(new zyb(graVarArr[i3].h, 16384, new Class[]{rsa.class}, (Paint) null, (Drawable[]) null, yybVar, i6));
                arrayList.add(new zyb(graVarArr[i3].h, 0, new Class[]{mz2.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (yyb) null, vxb.ui));
                arrayList.add(new zyb(graVarArr[i3].h, 8192, new Class[]{mz2.class}, (Paint) null, (Drawable[]) null, yybVar, i5));
                arrayList.add(new zyb(graVarArr[i3].h, 16384, new Class[]{mz2.class}, (Paint) null, (Drawable[]) null, yybVar, i6));
                arrayList.add(new zyb(graVarArr[i3].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.B0}, (yyb) null, vxb.V6));
                arrayList.add(new zyb(graVarArr[i3].w.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.A6));
                arrayList.add(new zyb(graVarArr[i3].w.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.s6));
                i3++;
            } else {
                return arrayList;
            }
        }
    }

    public int getTopPanelShift() {
        return this.u2;
    }

    public final void h(lra lraVar, e eVar, long j, int i) {
        String K;
        if (j > 0) {
            K = klc.p(ij7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j)));
        } else {
            K = bf2.K(ij7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j)), false);
        }
        if (K == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        a37.u(sb, ij7.s1(eVar.getCurrentAccount()).P2, "/", K, "/a/");
        sb.append(i);
        String sb2 = sb.toString();
        lraVar.e2(2131231765, new aq9(this, sb2, eVar, (byte) 23), fi6.M0(2131744348, null), false, true);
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

    public final void h1(fg9 fg9Var) {
        if (fg9Var instanceof hsa) {
            ArrayList arrayList = this.H0;
            ArrayList arrayList2 = this.I0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
        } else if (fg9Var == this.P) {
            ArrayList arrayList3 = this.J0;
            ArrayList arrayList4 = this.K0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
        } else {
            wra wraVar = this.Q;
            if (fg9Var == wraVar) {
                wraVar.r = null;
            }
        }
    }

    public final void i(lra lraVar) {
        float f;
        final View[] viewArr = {lraVar.e2(2131232448, new Runnable(this) {
            public final nsa b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                nsa nsaVar = this.b;
                switch (b) {
                    case 0:
                        nsaVar.T1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        nsaVar.U1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, fi6.M0(2131748368, null), false, false), lraVar.e2(2131232449, new Runnable(this) {
            public final nsa b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                nsa nsaVar = this.b;
                switch (b) {
                    case 0:
                        nsaVar.T1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        nsaVar.U1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, fi6.M0(2131748367, null), false, false)};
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
            view3.setEnabled(w());
            View view4 = viewArr[1];
            if (w()) {
                f2 = 1.0f;
            }
            view4.setAlpha(f2);
        }
    }

    public final boolean i0() {
        ArrayList arrayList;
        ipa ipaVar = this.b0;
        if (ipaVar != null && ipaVar.h()) {
            return ipaVar.g();
        }
        mpa mpaVar = this.c0;
        if (mpaVar != null && mpaVar.f) {
            if (!mpaVar.a()) {
                ksa reorderingAlbumAdapter = getReorderingAlbumAdapter();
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
            gra[] graVarArr = this.n0;
            if (i2 < graVarArr.length) {
                qpa qpaVar = graVarArr[i2].h;
                if (qpaVar != null) {
                    int i3 = 0;
                    int i4 = 0;
                    for (int i5 = 0; i5 < qpaVar.getChildCount(); i5++) {
                        View childAt = qpaVar.getChildAt(i5);
                        if (childAt instanceof qsa) {
                            qsa qsaVar = (qsa) childAt;
                            int messageId = qsaVar.getMessageId();
                            i4 = qsaVar.getTop();
                            i3 = messageId;
                        }
                        if (childAt instanceof foa) {
                            foa foaVar = (foa) childAt;
                            int f1 = foaVar.getMessage().f1();
                            i4 = foaVar.getTop();
                            i3 = f1;
                        }
                        if (childAt instanceof boa) {
                            boa boaVar = (boa) childAt;
                            i3 = boaVar.getMessage().f1();
                            i4 = boaVar.getTop();
                        }
                        if (i3 != 0) {
                            break;
                        }
                    }
                    if (i3 != 0) {
                        int i6 = graVarArr[i2].F;
                        int i7 = -1;
                        if (m0(i6)) {
                            ksa A1 = A1(i6);
                            if (A1 != null && A1.s != null) {
                                int i8 = 0;
                                while (true) {
                                    if (i8 >= A1.s.i.size()) {
                                        break;
                                    } else if (i3 == ((xa7) A1.s.i.get(i8)).f1()) {
                                        i7 = i8;
                                        break;
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                            i = i7;
                        } else if (i6 >= 0) {
                            csa[] csaVarArr = this.w1;
                            if (i6 < csaVarArr.length) {
                                int i9 = 0;
                                while (true) {
                                    if (i9 >= csaVarArr[i6].a.size()) {
                                        break;
                                    } else if (i3 == ((xa7) csaVarArr[i6].a.get(i9)).f1()) {
                                        i7 = i9;
                                        break;
                                    } else {
                                        i9++;
                                    }
                                }
                                i = csaVarArr[i6].m + i7;
                            }
                        }
                        if (i7 >= 0) {
                            ((lb6) qpaVar.getLayoutManager()).g1(i, (-graVarArr[i2].h.getPaddingTop()) + i4);
                            if (this.r1) {
                                gra graVar = graVarArr[i2];
                                graVar.r.g1(i, (-graVar.h.getPaddingTop()) + i4);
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

    public final void j(qpa qpaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = qpaVar.getChildCount();
        oo4 oo4Var = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = qpaVar.getChildAt(i2);
            if (childAt instanceof oo4) {
                oo4Var = childAt;
            }
        }
        if (oo4Var != null) {
            qpaVar.removeView(oo4Var);
        }
        getViewTreeObserver().addOnPreDrawListener(new nqa(this, qpaVar, sparseBooleanArray, oo4Var, i));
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
        this.O0.addListener(new lqa(this, (byte) 0));
        this.O0.start();
    }

    public final void j1(int i) {
        iqa iqaVar;
        if (!this.R1 && (iqaVar = this.L0) != null) {
            iqaVar.h(null, i, iqaVar.Q.get(i));
        }
    }

    @Override
    public final void k(ji3 ji3Var) {
        int i;
        e eVar = this.y1;
        if (eVar != null && eVar.getMessagesController().O1().J(ji3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            gmb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
            Context context = eVar.getContext();
            long dialogId = ji3Var.getDialogId();
            ggb a = ggb.a((ag9) ji3Var.getParent());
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
        iqa iqaVar = this.L0;
        if (iqaVar != null) {
            if (x0(i)) {
                i2 = 8;
            } else {
                i2 = i;
            }
            iqaVar.j(f, i2);
        }
        mpa mpaVar = this.c0;
        if (mpaVar != null) {
            usc uscVar = mpaVar.b;
            if (x0(i)) {
                uscVar.h(f, x1(i));
            } else if (i == 8) {
                uscVar.h(f, 0);
            }
        }
    }

    @Override
    public final boolean l() {
        return false;
    }

    public boolean l0() {
        return !(this instanceof yk5);
    }

    public final void l1(ArrayList arrayList, TLRPC.ChatFull chatFull) {
        int i = 0;
        while (true) {
            gra[] graVarArr = this.n0;
            if (i < graVarArr.length) {
                gra graVar = graVarArr[i];
                if (graVar.F != 7 || graVar.h.getAdapter() == null || graVarArr[i].h.getAdapter().b() == 0 || this.y1.getMessagesController().O1().j.size() <= 0) {
                    i++;
                } else {
                    return;
                }
            } else {
                if (this.G == 0) {
                    yqa yqaVar = this.d0;
                    yqaVar.d = chatFull;
                    yqaVar.e = arrayList;
                }
                S1(true);
                for (int i2 = 0; i2 < graVarArr.length; i2++) {
                    gra graVar2 = graVarArr[i2];
                    if (graVar2.F == 7 && graVar2.h.getAdapter() != null) {
                        bm.s2(graVarArr[i2].h);
                    }
                }
                return;
            }
        }
    }

    public final void m(boolean z) {
        int i;
        db9 db9Var = this.v0;
        if (db9Var != null && this.b2 != z) {
            this.b2 = z;
            if (!z && db9Var.getAnimatedDrawable().b0 < 20) {
                db9Var.getAnimatedDrawable().L(0);
            } else {
                ab9 animatedDrawable = db9Var.getAnimatedDrawable();
                if (this.b2) {
                    i = 50;
                } else {
                    i = 100;
                }
                animatedDrawable.L(i);
            }
            db9Var.getAnimatedDrawable().start();
        }
    }

    public final void m1(int i, int i2, int i3, int i4) {
        gra[] graVarArr;
        boolean z;
        boolean z3;
        this.h2 = true;
        this.i2 = i;
        this.j2 = i2;
        this.k2 = i3;
        this.d2 = i4;
        p();
        ipa ipaVar = this.b0;
        if (ipaVar != null) {
            if (ipaVar.N != i2 || ipaVar.O != i3) {
                ipaVar.N = i2;
                ipaVar.O = i3;
                if (i2 == 0 && i3 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                ipaVar.setClipChildren(z);
                ds0 ds0Var = ipaVar.h;
                if (i2 == 0 && i3 == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ds0Var.setClipChildren(z3);
                ipaVar.q();
            }
            K1();
        }
        for (gra graVar : this.n0) {
            if (graVar != null) {
                graVar.setClipChildren(false);
                M1(graVar);
                setPageOverscan(graVar.h);
                setPageOverscan(graVar.n);
                int paddingTop = graVar.h.getPaddingTop();
                qpa qpaVar = graVar.h;
                int paddingLeft = qpaVar.getPaddingLeft();
                qpa qpaVar2 = graVar.h;
                int V = V(graVar.F);
                qpaVar2.i3 = V;
                int paddingRight = graVar.h.getPaddingRight();
                qpa qpaVar3 = graVar.h;
                int U = U(w0());
                qpaVar3.j3 = U;
                qpaVar.setPadding(paddingLeft, V, paddingRight, U);
                int paddingTop2 = paddingTop - graVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    bm.K(graVar.h, new poa(graVar, paddingTop2, (byte) 1));
                }
                graVar.w.setPadding(0, i, 0, i4);
                tqa tqaVar = this.W;
                if (tqaVar != null && tqaVar.getParent() == graVar) {
                    o1(bm.M(56.0f) + i, tqaVar);
                }
                hpa hpaVar = this.a0;
                if (hpaVar != null && hpaVar.getParent() == graVar) {
                    o1(i, hpaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    public final void n(int i) {
        int i2;
        gra R = R(this.s1);
        this.s = -1;
        if (R != null) {
            R.h.H0();
            this.t1 = i;
            R.n.setVisibility(0);
            boolean m0 = m0(this.s1);
            fra fraVar = R.n;
            if (m0) {
                fraVar.setAdapter(B1(this.s1));
            } else {
                fraVar.setAdapter(this.L);
            }
            fra fraVar2 = R.n;
            int paddingLeft = fraVar2.getPaddingLeft();
            fra fraVar3 = R.n;
            int V = V(R.F);
            fraVar3.i3 = V;
            int paddingRight = R.n.getPaddingRight();
            fra fraVar4 = R.n;
            int U = U(w0());
            fraVar4.j3 = U;
            fraVar2.setPadding(paddingLeft, V, paddingRight, U);
            R.r.x1(i);
            R.n.d0();
            int i3 = 0;
            while (true) {
                gra[] graVarArr = this.n0;
                if (i3 >= graVarArr.length) {
                    break;
                }
                gra graVar = graVarArr[i3];
                if (graVar != null && ((i2 = graVar.F) == 0 || m0(i2))) {
                    bm.Y3(graVarArr[i3].h);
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
            ofFloat.addUpdateListener(new hqa(this, R, (byte) 1));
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
        yua yuaVar = this.I;
        if (yuaVar != null) {
            yuaVar.Y(i, z);
        }
    }

    public final boolean o0() {
        TLRPC.User X1;
        long j = this.m1;
        if (j > 0 && (X1 = ij7.s1(this.y1.getCurrentAccount()).X1(Long.valueOf(j))) != null && X1.bot) {
            return true;
        }
        return false;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i = 0;
        while (true) {
            gra[] graVarArr = this.n0;
            if (i < graVarArr.length) {
                qpa qpaVar = graVarArr[i].h;
                if (qpaVar != null) {
                    qpaVar.getViewTreeObserver().addOnPreDrawListener(new oqa(this, i, (byte) 0));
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
        nsa nsaVar;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        ara araVar = this.G1;
        if (araVar.d() != null) {
            i3 = araVar.d().getHeight();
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
                if (childAt instanceof gra) {
                    nsaVar = this;
                    i4 = i;
                    nsaVar.measureChildWithMargins(childAt, i4, 0, View.MeasureSpec.makeMeasureSpec(i3, 1073741824), 0);
                    qpa qpaVar = ((gra) childAt).h;
                    qpaVar.setPadding(0, qpaVar.g3, 0, qpaVar.h3);
                } else {
                    nsaVar = this;
                    i4 = i;
                    i5 = i2;
                    nsaVar.measureChildWithMargins(childAt, i4, 0, i5, 0);
                    i6++;
                    this = nsaVar;
                    i = i4;
                    i2 = i5;
                }
            } else {
                nsaVar = this;
                i4 = i;
            }
            i5 = i2;
            i6++;
            this = nsaVar;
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
                    sm5 sm5Var = this.H1;
                    if (sm5Var != null) {
                        sm5Var.f(true);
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
                    gra[] graVarArr = this.n0;
                    if (z4 && (!this.k1 ? x < 0 : x > 0)) {
                        if (x < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!f1(motionEvent, z)) {
                            this.B1 = true;
                            this.A1 = false;
                            graVarArr[0].setTranslationX(0.0f);
                            gra graVar = graVarArr[1];
                            if (this.k1) {
                                i2 = graVarArr[0].getMeasuredWidth();
                            } else {
                                i2 = -graVarArr[0].getMeasuredWidth();
                            }
                            graVar.setTranslationX(i2);
                            k1(0.0f, graVarArr[1].F);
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
                        graVarArr[0].setTranslationX(x);
                        if (this.k1) {
                            graVarArr[1].setTranslationX(graVarArr[0].getMeasuredWidth() + x);
                        } else {
                            graVarArr[1].setTranslationX(x - graVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / graVarArr[0].getMeasuredWidth();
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
                        k1(abs2, graVarArr[1].F);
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
            yua yuaVar = this.I;
            if (yuaVar != null) {
                if (z) {
                    R1();
                    yuaVar.f0();
                } else {
                    yuaVar.L();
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
            this.T1.addListener(new eaa((byte) 2, this, z));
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
            TLRPC.User X1 = ij7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j));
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
            gra[] graVarArr = this.n0;
            if (i >= graVarArr.length) {
                return false;
            }
            gra graVar = graVarArr[i];
            if (graVar != null) {
                qpa qpaVar = graVar.h;
                if (qpaVar == null || !qpaVar.f0()) {
                    fra fraVar = graVarArr[i].n;
                    if (fraVar != null && fraVar.f0()) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nsa.r1(int, boolean):void");
    }

    public boolean s() {
        return !(this instanceof yk5);
    }

    public final boolean s0() {
        ipa ipaVar = this.b0;
        if (ipaVar == null || !ipaVar.h()) {
            mpa mpaVar = this.c0;
            if (mpaVar != null && mpaVar.f) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void s1(int i) {
        int x1 = x1(getClosestTab());
        mpa mpaVar = this.c0;
        if (x1 != i) {
            if (mpaVar != null) {
                mpaVar.b.f(i, mpaVar.d.i(i));
                return;
            }
            return;
        }
        mpaVar.setReorderingAlbums(true);
        msa y1 = y1(i);
        lsa lsaVar = y1.c;
        gra R = R(y1.a);
        if (R == null) {
            return;
        }
        qpa qpaVar = R.h;
        for (int i2 = 0; i2 < qpaVar.getChildCount(); i2++) {
            View childAt = qpaVar.getChildAt(i2);
            if (childAt instanceof qsa) {
                ((qsa) childAt).l(true, true);
            }
        }
        if (lsaVar != null) {
            if (!lsaVar.y) {
                lsaVar.y = true;
            }
            this.N1 = lsaVar.P();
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
                    csa[] csaVarArr = this.w1;
                    if (i2 >= csaVarArr.length) {
                        break;
                    }
                    if (csaVarArr[i2].b[1].size() == 0) {
                        csa csaVar = csaVarArr[i2];
                        csaVar.j[1] = this.g1.migrated_from_max_id;
                        csaVar.i[1] = false;
                    }
                    i2++;
                }
            }
        }
        TLRPC.ChatFull chatFull3 = this.g1;
        if (chatFull3 != null && z != chatFull3.stories_pinned_available) {
            iqa iqaVar = this.L0;
            if (iqaVar != null) {
                if (n0()) {
                    i = 9;
                } else {
                    i = 8;
                }
                iqaVar.setInitialTabId(i);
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

    public void setForwardRestrictedHint(sm5 sm5Var) {
        this.H1 = sm5Var;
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
            gra[] graVarArr = this.n0;
            if (i6 >= graVarArr.length) {
                break;
            }
            graVarArr[i6].setTranslationY(this.Q1);
            i6++;
        }
        qm3 qm3Var = this.S0;
        if (qm3Var != null) {
            if (qm3Var != null) {
                qm3Var.setTranslationY(this.Q1);
            }
        } else {
            eqa eqaVar = this.U0;
            if (eqaVar != null) {
                eqaVar.setTranslationY(bm.M(48.0f) + i2);
            }
        }
        this.R0 = i2;
        lm1 lm1Var = this.N0;
        if (lm1Var.getTag() == null) {
            i5 = -bm.M(48.0f);
        }
        lm1Var.setTranslationY(i5 + this.R0);
    }

    public void setPagesBackground(mra mraVar) {
        gra[] graVarArr;
        this.e2 = mraVar;
        for (gra graVar : this.n0) {
            if (graVar != null) {
                M1(graVar);
                graVar.invalidate();
            }
        }
    }

    public void setPagesGlassEngine(j45 j45Var) {
        gra[] graVarArr;
        this.m2 = j45Var;
        ipa ipaVar = this.b0;
        if (ipaVar != null) {
            ipaVar.setGlassEngine(j45Var);
        }
        for (gra graVar : this.n0) {
            if (graVar != null) {
                graVar.h.setCaptureSectionsDecoratorAllowed(true);
                j45Var.b(graVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.d2 != i) {
            this.d2 = i;
            gra[] graVarArr = this.n0;
            if (graVarArr != null) {
                for (gra graVar : graVarArr) {
                    if (graVar != null) {
                        qpa qpaVar = graVar.h;
                        int paddingLeft = qpaVar.getPaddingLeft();
                        qpa qpaVar2 = graVar.h;
                        int i2 = qpaVar2.g3;
                        int paddingRight = qpaVar2.getPaddingRight();
                        qpa qpaVar3 = graVar.h;
                        int U = U(w0());
                        qpaVar3.j3 = U;
                        qpaVar.setPadding(paddingLeft, i2, paddingRight, U);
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
                gra[] graVarArr = this.n0;
                if (i < graVarArr.length) {
                    I1(graVarArr[i], true);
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
            gra[] graVarArr = this.n0;
            if (i3 >= graVarArr.length) {
                break;
            }
            cqa cqaVar = graVarArr[i3].w;
            int measuredHeight = getMeasuredHeight();
            gra graVar = graVarArr[i3];
            cqa cqaVar2 = graVar.w;
            int i4 = graVar.F;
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
            if (cqaVar2.a.getMeasuredHeight() > 0) {
                M = cqaVar2.a.getMeasuredHeight();
            } else {
                if (z) {
                    f = 160.0f;
                } else {
                    f = 96.0f;
                }
                M = bm.M(f);
            }
            float f2 = (-(measuredHeight - Math.max(i, bm.M(30.0f) + (((M3 << 1) + M) - (cqaVar2.getPaddingTop() - cqaVar2.getPaddingBottom()))))) / 2.0f;
            cqaVar.setTranslationY(f2);
            graVarArr[i3].s.setTranslationY(-f2);
            i3++;
        }
        hpa hpaVar = this.a0;
        if (hpaVar != null) {
            hpaVar.setVisibleHeight(i);
        }
        ipa ipaVar = this.b0;
        if (ipaVar != null) {
            ipaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        gra graVar;
        gra[] graVarArr = this.n0;
        if (graVarArr != null && (graVar = graVarArr[0]) != null) {
            boolean m0 = m0(graVar.F);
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
        gra[] graVarArr;
        gra graVar;
        if (!this.r1) {
            int i = 0;
            while (true) {
                graVarArr = this.n0;
                if (i < graVarArr.length) {
                    int i2 = graVarArr[i].F;
                    if (i2 == 0 || m0(i2)) {
                        break;
                    }
                    i++;
                } else {
                    graVar = null;
                    break;
                }
            }
            graVar = graVarArr[i];
            if (graVar != null) {
                int i3 = graVar.F;
                this.s1 = i3;
                boolean m0 = m0(i3);
                int[] iArr = this.p1;
                int T = T(m0 ? 1 : 0, iArr[m0 ? 1 : 0], z);
                this.t1 = T;
                if (T != iArr[m0 ? 1 : 0]) {
                    if (!this.n1 || !m0(this.s1)) {
                        graVar.n.setVisibility(0);
                        boolean m02 = m0(this.s1);
                        fra fraVar = graVar.n;
                        if (m02) {
                            fraVar.setAdapter(B1(this.s1));
                        } else {
                            fraVar.setAdapter(this.L);
                        }
                        fra fraVar2 = graVar.n;
                        fraVar2.setPadding(fraVar2.getPaddingLeft(), V(this.s1), graVar.n.getPaddingRight(), U(w0()));
                        graVar.r.x1(T);
                        graVar.n.d0();
                        graVar.r.O = new gqa(this, graVar, (byte) 0);
                        bm.Y3(graVar.h);
                        this.r1 = true;
                        if (this.s1 == 0) {
                            this.w1[0].g(true);
                        }
                        this.q1 = 0.0f;
                        if (this.s >= 0) {
                            for (gra graVar2 : graVarArr) {
                                if (graVar2.F == this.s1) {
                                    graVar2.r.g1(this.s, this.w - graVar2.n.getPaddingTop());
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

    public boolean u0() {
        if (TextUtils.isEmpty(getStoriesHashtag()) && getStoriesArea() == null) {
            return false;
        }
        return true;
    }

    public final void u1() {
        int i = 0;
        while (true) {
            gra[] graVarArr = this.n0;
            if (i < graVarArr.length) {
                int childCount = graVarArr[i].h.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = graVarArr[i].h.getChildAt(i2);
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
        gra[] graVarArr;
        try {
            this.J1.a(e0(vxb.X5));
            pe0 pe0Var = this.G0;
            if (pe0Var != null) {
                pe0Var.a(e0(vxb.s8));
            }
            NumberTextView numberTextView = this.D0;
            if (numberTextView != null) {
                numberTextView.setTextColor(e0(vxb.s8));
            }
            G1();
            invalidate();
            for (gra graVar : this.n0) {
                if (graVar != null && graVar.M) {
                    graVar.invalidate();
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public boolean v0() {
        return false;
    }

    public final void v1(boolean z) {
        boolean z3;
        msa y1 = y1(x1(getClosestTab()));
        lsa lsaVar = y1.c;
        if (lsaVar != null && lsaVar.s != null) {
            ArrayList P = lsaVar.P();
            ArrayList arrayList = this.N1;
            if (arrayList != null && !arrayList.equals(P)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z) {
                if (this.N1 == null || z3) {
                    lsaVar.s.C(P, true);
                }
            } else if (z3) {
                lsaVar.s.C(this.N1, false);
                lsaVar.f();
            }
        }
        this.N1 = null;
        mpa mpaVar = this.c0;
        if (z) {
            mpaVar.setReorderingAlbums(false);
        } else {
            mpaVar.d(false, false);
        }
        gra R = R(y1.a);
        if (R != null) {
            qpa qpaVar = R.h;
            for (int i = 0; i < qpaVar.getChildCount(); i++) {
                View childAt = qpaVar.getChildAt(i);
                if (childAt instanceof qsa) {
                    ((qsa) childAt).l(false, true);
                }
            }
        }
        if (lsaVar != null && lsaVar.y) {
            lsaVar.y = false;
        }
    }

    public final boolean w() {
        gra graVar;
        gra[] graVarArr = this.n0;
        if (graVarArr != null && (graVar = graVarArr[0]) != null && (!this.n1 || !m0(graVar.F))) {
            boolean m0 = m0(graVarArr[0].F);
            int i = this.p1[m0 ? 1 : 0];
            if (i != T(m0 ? 1 : 0, i, false)) {
                return true;
            }
        }
        return false;
    }

    public boolean w0() {
        return false;
    }

    public final void w1(MotionEvent motionEvent) {
        float f;
        float f2;
        boolean z;
        float measuredWidth;
        gra graVar;
        gra graVar2;
        int measuredWidth2;
        gra graVar3;
        gra graVar4;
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
                gra[] graVarArr = this.n0;
                float x = graVarArr[0].getX();
                this.i1 = new AnimatorSet();
                if (Math.abs(x) < graVarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                this.l1 = z;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new aaa(this, (byte) 8));
                boolean z4 = this.l1;
                Property property = View.TRANSLATION_X;
                if (z4) {
                    measuredWidth = Math.abs(x);
                    boolean z5 = this.k1;
                    AnimatorSet animatorSet = this.i1;
                    if (z5) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(graVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(graVarArr[1], property, graVar4.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(graVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(graVarArr[1], property, -graVar3.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = graVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z6 = this.k1;
                    AnimatorSet animatorSet2 = this.i1;
                    if (z6) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(graVarArr[0], property, -graVar2.getMeasuredWidth()), ObjectAnimator.ofFloat(graVarArr[1], property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(graVarArr[0], property, graVar.getMeasuredWidth()), ObjectAnimator.ofFloat(graVarArr[1], property, 0.0f), ofFloat);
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
                this.i1.addListener(new lqa(this, (byte) 1));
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
        gra[] graVarArr;
        ag9 ag9Var;
        hpa hpaVar;
        tqa tqaVar;
        ipa ipaVar;
        View[] viewPages;
        for (gra graVar : this.n0) {
            if (graVar != null && graVar.getVisibility() == 0) {
                if (graVar.P != null) {
                    RectF rectF2 = this.o2;
                    if (ysc.c(graVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        graVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (graVar.F == 14 && (ipaVar = this.b0) != null && ipaVar.getParent() == graVar) {
                    for (View view : ipaVar.h.getViewPages()) {
                        if ((view instanceof c39) && view.getVisibility() == 0) {
                            za zaVar = ((c39) view).f;
                            em0.a(zaVar, canvas, rectF, zaVar, viewGroup);
                        }
                    }
                } else {
                    if (graVar.F == 12 && (tqaVar = this.W) != null && tqaVar.getParent() == graVar) {
                        ag9Var = tqaVar.a.A0;
                    } else if (graVar.F == 13 && (hpaVar = this.a0) != null && hpaVar.getParent() == graVar) {
                        ag9Var = hpaVar.getCurrentListView();
                    } else {
                        ag9Var = graVar.h;
                    }
                    if (ag9Var != null && ag9Var.getVisibility() == 0) {
                        em0.a(ag9Var, canvas, rectF, ag9Var, viewGroup);
                    }
                }
            }
        }
    }

    public final int x1(int i) {
        msa z1 = z1(i);
        if (z1 == null) {
            return -1;
        }
        return z1.b;
    }

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nsa.y():void");
    }

    public final boolean y0() {
        if (!q() || ((getClosestTab() != 8 && getClosestTab() != 13 && !x0(getClosestTab())) || !this.F1)) {
            ipa ipaVar = this.b0;
            if (ipaVar == null || !ipaVar.h()) {
                mpa mpaVar = this.c0;
                if ((mpaVar == null || !mpaVar.f) && !this.r1 && !this.j1) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final msa y1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.r2;
        msa msaVar = (msa) hashMap.get(valueOf);
        if (msaVar == null) {
            msa msaVar2 = new msa(this, getContext(), i);
            hashMap.put(Integer.valueOf(i), msaVar2);
            this.s2.put(Integer.valueOf(msaVar2.a), Integer.valueOf(i));
            return msaVar2;
        }
        return msaVar;
    }

    public final void z() {
        iqa iqaVar = this.L0;
        if (!iqaVar.e(iqaVar.getCurrentTabId())) {
            int firstTabId = iqaVar.getFirstTabId();
            iqaVar.setInitialTabId(firstTabId);
            this.n0[0].F = firstTabId;
            E1(false);
        }
    }

    public final void z0(int i, int i2, int i3, boolean z) {
        csa[] csaVarArr = this.w1;
        csaVarArr[i].a.clear();
        csaVarArr[i].b[0].clear();
        csaVarArr[i].b[1].clear();
        csa csaVar = csaVarArr[i];
        csaVar.j[0] = i2;
        csaVar.i[0] = false;
        csaVar.l = false;
        csaVar.m = i3;
        csaVar.n = (csaVar.e() - i3) - 1;
        csa csaVar2 = csaVarArr[i];
        if (csaVar2.n < 0) {
            csaVar2.n = 0;
        }
        csaVar2.k = i2;
        csaVar2.o = true;
        csaVar2.g = false;
        csaVar2.p++;
        gra R = R(i);
        if (R != null && R.h.getAdapter() != null) {
            R.h.getAdapter().f();
        }
        if (z) {
            int i4 = 0;
            while (true) {
                gra[] graVarArr = this.n0;
                if (i4 < graVarArr.length) {
                    gra graVar = graVarArr[i4];
                    if (graVar.F == i) {
                        graVar.x.g1(Math.min(csaVarArr[i].e() - 1, csaVarArr[i].m), 0);
                    }
                    i4++;
                } else {
                    return;
                }
            }
        }
    }

    public final msa z1(int i) {
        Integer num = (Integer) this.s2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (msa) this.r2.get(num);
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
    public final void o(ji3 ji3Var) {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void u(ji3 ji3Var) {
    }

    @Override
    public final void v(ji3 ji3Var) {
    }
}
