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
import org.telegram.tlgen.TLMethod_messages_getSearchResultsPositions;
import org.telegram.tlgen.TLMethod_stories_deleteAlbum;
import org.telegram.tlgen.TLMethod_stories_togglePinnedToTop;
import org.telegram.tlgen.TLMethod_stories_updateAlbum;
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
public abstract class kua extends FrameLayout implements h0c, tw7, ei3, vh9 {
    public static final int[] f2 = {0, 1, 2, 4};
    public static final si3 g2 = new si3((byte) 3);
    public static final int[] h2 = {2, 3, 4, 5, 6, 9};
    public static final int i2 = bm.M(7.0f);
    public static final int j2 = bm.M(7.0f) + bm.M(14.0f);
    public final qqa A0;
    public int A1;
    public final ArrayList B0;
    public AnimatorSet B1;
    public float C0;
    public final SparseArray C1;
    public final rm3 D0;
    public long D1;
    public final bta E;
    public final FrameLayout E0;
    public boolean E1;
    public final zsa F;
    public final esa F0;
    public int F1;
    public final xsa G;
    public final int G0;
    public final osa G1;
    public final vta H;
    public final Paint H0;
    public rhb H1;
    public final wta I;
    public boolean I0;
    public float I1;
    public final rsa J;
    public boolean J0;
    public boolean J1;
    public final lra K;
    public vf9 K0;
    public SpannableStringBuilder K1;
    public final mra L;
    public final int[] L0;
    public int L1;
    public final pra M;
    public int M0;
    public sm0 M1;
    public final ysa N;
    public int N0;
    public vm0 N1;
    public final m16 O;
    public boolean O0;
    public boolean O1;
    public final tsa P;
    public final SparseArray[] P0;
    public int P1;
    public final vsa Q;
    public int Q0;
    public int Q1;
    public final hta R;
    public boolean R0;
    public int R1;
    public final hta S;
    public long S0;
    public int S1;
    public final hta T;
    public TLRPC.ChatFull T0;
    public x45 T1;
    public final eta U;
    public TLRPC.UserFull U0;
    public float U1;
    public final gta[] V;
    public AnimatorSet V0;
    public final RectF V1;
    public final t7 W;
    public boolean W0;
    public Runnable W1;
    public boolean X0;
    public int X1;
    public boolean Y0;
    public final HashMap Y1;
    public final long Z0;
    public final HashMap Z1;
    public boolean a;
    public final t7 a0;
    public boolean a1;
    public int a2;
    public final po4 b;
    public final t7 b0;
    public boolean b1;
    public int b2;
    public final boolean c;
    public float c0;
    public final int[] c1;
    public boolean c2;
    public final long d;
    public float d0;
    public final wra d1;
    public int d2;
    public final a e;
    public final TextView e0;
    public float e1;
    public int e2;
    public final dxa f;
    public final ImageView f0;
    public final zta[] f1;
    public final fd9 g0;
    public final cua g1;
    public final kxa h;
    public final t7 h0;
    public final e h1;
    public final t7 i0;
    public int i1;
    public final t7 j0;
    public boolean j1;
    public final t7 k0;
    public boolean k1;
    public byte l0;
    public int l1;
    public final Drawable m0;
    public int m1;
    public final eua n;
    public boolean n0;
    public VelocityTracker n1;
    public final NumberTextView o0;
    public boolean o1;
    public final LinearLayout p0;
    public final ata p1;
    public final ImageView q0;
    public in5 q1;
    public final yta r;
    public final pe0 r0;
    public final k0c r1;
    public final xta s;
    public final ArrayList s0;
    public final u55 s1;
    public final ArrayList t0;
    public final xcd t1;
    public final ArrayList u0;
    public boolean u1;
    public final ArrayList v0;
    public ArrayList v1;
    public final xta w;
    public final hsa w0;
    public b29 w1;
    public final xta x;
    public final fsa x0;
    public final gxa x1;
    public final tta y;
    public final im1 y0;
    public int y1;
    public AnimatorSet z0;
    public boolean z1;

    public kua(android.content.Context r43, long r44, defpackage.cua r46, int r47, java.util.ArrayList r48, org.telegram.tgnet.TLRPC.ChatFull r49, org.telegram.tgnet.TLRPC.UserFull r50, int r51, int r52, org.telegram.ui.ActionBar.e r53, defpackage.ata r54, int r55, defpackage.k0c r56, defpackage.sm0 r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kua.<init>(android.content.Context, long, cua, int, java.util.ArrayList, org.telegram.tgnet.TLRPC$ChatFull, org.telegram.tgnet.TLRPC$UserFull, int, int, org.telegram.ui.ActionBar.e, ata, int, k0c, sm0):void");
    }

    public static wi G(int i, long j, k0c k0cVar, Context context) {
        wi wiVar = new wi(context, k0cVar);
        ImageView imageView = (ImageView) wiVar.d;
        TextView textView = (TextView) wiVar.c;
        if (i == 0) {
            if (qi3.B(j)) {
                textView.setText(wi6.M0(2131747793, null));
                return wiVar;
            }
            textView.setText(wi6.M0(2131747795, null));
            return wiVar;
        } else if (i == 1) {
            if (qi3.B(j)) {
                textView.setText(wi6.M0(2131747754, null));
                return wiVar;
            }
            textView.setText(wi6.M0(2131747755, null));
            return wiVar;
        } else if (i == 2) {
            if (qi3.B(j)) {
                textView.setText(wi6.M0(2131747749, null));
                return wiVar;
            }
            textView.setText(wi6.M0(2131747750, null));
            return wiVar;
        } else if (i == 3) {
            if (qi3.B(j)) {
                textView.setText(wi6.M0(2131747751, null));
                return wiVar;
            }
            textView.setText(wi6.M0(2131747752, null));
            return wiVar;
        } else if (i == 4) {
            if (qi3.B(j)) {
                textView.setText(wi6.M0(2131747756, null));
                return wiVar;
            }
            textView.setText(wi6.M0(2131747757, null));
            return wiVar;
        } else if (i == 5) {
            if (qi3.B(j)) {
                textView.setText(wi6.M0(2131747753, null));
                return wiVar;
            }
            textView.setText(wi6.M0(2131747805, null));
            return wiVar;
        } else if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(wi6.M0(2131747803, null));
            return wiVar;
        } else {
            if (i == 7) {
                imageView.setImageDrawable(null);
                textView.setText("");
            }
            return wiVar;
        }
    }

    public static void K1(qra qraVar, int i) {
        int i3;
        int i4;
        if (r0(qraVar) && i > 0) {
            rra rraVar = qraVar.s;
            q22 q22Var = qraVar.K;
            int i5 = rraVar.J;
            q22Var.b(i, e0(i5), i5, e0(i5));
            i3 = q22Var.d;
            i4 = q22Var.e;
        } else {
            i3 = 0;
            i4 = 0;
        }
        if (qraVar.h.getPaddingLeft() == i3 && qraVar.h.getPaddingRight() == i4) {
            return;
        }
        tra traVar = qraVar.h;
        traVar.setPadding(i3, traVar.getPaddingTop(), i4, qraVar.h.getPaddingBottom());
    }

    public static int R(View view) {
        if (view instanceof nua) {
            return ((nua) view).getMessageId();
        }
        if (view instanceof jqa) {
            return ((jqa) view).getMessage().i1();
        }
        if (view instanceof fqa) {
            return ((fqa) view).getMessage().i1();
        }
        return 0;
    }

    public static TLRPC.ProfileTab Z(int i, boolean z) {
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

    public static int a0(TLRPC.ProfileTab profileTab) {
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

    public static yhb b(kua kuaVar) {
        return kuaVar.getStoriesController();
    }

    public static int e0(int i) {
        float f;
        if (i >= 9) {
            f = 1.0f;
        } else {
            f = 2.0f;
        }
        return bm.M(f);
    }

    public long getPlaylistTopicId() {
        if (bf2.b0(this.h1.getCurrentAccount(), this.Z0)) {
            return this.d;
        }
        return 0L;
    }

    private hua getReorderingAlbumAdapter() {
        return z1(y1(getClosestTab())).c;
    }

    public yhb getStoriesController() {
        return pk7.u1(this.h1.getCurrentAccount()).Q1();
    }

    public static int k1(bi9 bi9Var) {
        int i = 0;
        if (bi9Var.getChildCount() == 0) {
            return 0;
        }
        View childAt = bi9Var.getChildAt(0);
        int measuredHeight = childAt.getMeasuredHeight();
        if (childAt instanceof nua) {
            bi9Var.getLayoutManager().getClass();
            i = ((oi9) childAt.getLayoutParams()).b.bottom;
        }
        return measuredHeight + i;
    }

    public static boolean m0(int i) {
        if (i != 8 && i != 9 && !z0(i)) {
            return false;
        }
        return true;
    }

    public static void q1(int i, View view) {
        if (view != null && (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            if (marginLayoutParams.topMargin != i) {
                marginLayoutParams.topMargin = i;
                view.setLayoutParams(marginLayoutParams);
            }
        }
    }

    public static boolean r0(gta gtaVar) {
        tra traVar;
        if (gtaVar != null && (traVar = gtaVar.h) != null && (traVar.getAdapter() instanceof eua)) {
            return true;
        }
        return false;
    }

    public static void s1(gta gtaVar, zta[] ztaVarArr, boolean z) {
        qma qmaVar;
        if (z) {
            if (hqa.s1 > 0 && gtaVar.E == null && !gtaVar.G && gtaVar.h.getFastScroll() != null && gtaVar.h.getFastScroll().b0 && gtaVar.h.getFastScroll().getVisibility() == 0 && ztaVarArr[0].c() >= 50) {
                int i = hqa.s1;
                int i3 = i - 1;
                if (i != i3) {
                    hqa.s1 = i3;
                    org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", hqa.s1).apply();
                }
                gtaVar.G = true;
                Context context = gtaVar.getContext();
                y19 y19Var = new y19(context, (byte) 6);
                TextView textView = new TextView(context);
                ho4.u(14.0f, 2131744992, 1, textView, null);
                textView.setMaxLines(3);
                int i4 = p0c.ag;
                r1c.X(textView, i4, null);
                int M = bm.M(6.0f);
                int i5 = p0c.bg;
                ShapeDrawable Z = p0c.Z(M, p0c.v0(null, i5, false));
                n1c M2 = r1c.M(i5);
                y19Var.setBackground(Z);
                r1c.j(y19Var, Z, M2, null, null);
                y19Var.addView(textView, o6f.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
                ?? view = new View(context);
                view.a = new Random();
                Paint paint = new Paint(1);
                view.b = paint;
                Paint paint2 = new Paint(1);
                view.c = paint2;
                view.f = 1.0f;
                view.h = 0.0f;
                paint.setColor(fp2.p(p0c.v0(null, i4, false), 76));
                paint2.setColor(p0c.v0(null, i4, false));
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
                y19Var.addView((View) view, o6f.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                gtaVar.E = y19Var;
                gtaVar.addView(y19Var, o6f.c(-2.0f, -2));
                gtaVar.E.setAlpha(0.0f);
                gtaVar.E.setScaleX(0.8f);
                gtaVar.E.setScaleY(0.8f);
                gtaVar.E.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                gtaVar.invalidate();
                qma qmaVar2 = new qma(gtaVar, y19Var, (byte) 2);
                gtaVar.F = qmaVar2;
                bm.h3(qmaVar2, 4000L);
            }
        } else if (gtaVar.E != null && (qmaVar = gtaVar.F) != null) {
            bm.r(qmaVar);
            gtaVar.F.run();
            gtaVar.F = null;
            gtaVar.E = null;
        }
    }

    public void setHeaderEnabled(boolean z) {
        dxa dxaVar = this.f;
        if (dxaVar != null) {
            dxaVar.setEnabled(z);
        } else {
            this.e.setEnabled(z);
        }
    }

    private void setPageOverscan(fta ftaVar) {
        if (this.O1 && ftaVar != null) {
            ftaVar.j3 = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ftaVar.getLayoutParams();
            if (marginLayoutParams != null) {
                int i = marginLayoutParams.topMargin;
                int i3 = -this.Q1;
                if (i != i3 || marginLayoutParams.bottomMargin != (-this.R1)) {
                    marginLayoutParams.topMargin = i3;
                    marginLayoutParams.bottomMargin = -this.R1;
                    ftaVar.setLayoutParams(marginLayoutParams);
                }
            }
        }
    }

    public void setReorderSaveShown(boolean z) {
        float f;
        float f3;
        gxa gxaVar = this.x1;
        if (gxaVar != null) {
            gxaVar.c(z, true);
            return;
        }
        TextView textView = this.e0;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
        ViewPropertyAnimator animate = textView.animate();
        float f4 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator alpha = animate.alpha(f);
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.4f;
        }
        ViewPropertyAnimator scaleX = alpha.scaleX(f3);
        if (!z) {
            f4 = 0.4f;
        }
        scaleX.scaleY(f4).withEndAction(new ara(this, z, (byte) 1)).start();
    }

    public void setSearchItemVisibility(int i) {
        t7 t7Var = this.b0;
        if (t7Var == null) {
            return;
        }
        if (this.f != null) {
            B(true, true);
        } else {
            t7Var.setVisibility(i);
        }
    }

    public static boolean z0(int i) {
        if ((i & (-65536)) == 65536) {
            return true;
        }
        return false;
    }

    public final void A(defpackage.gta r34, defpackage.bi9 r35, defpackage.cc6 r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kua.A(gta, bi9, cc6):void");
    }

    public final boolean A0() {
        if (!p() || ((getClosestTab() != 8 && getClosestTab() != 13 && !z0(getClosestTab())) || !this.o1)) {
            mra mraVar = this.L;
            if (mraVar == null || !mraVar.h()) {
                pra praVar = this.M;
                if ((praVar == null || !praVar.f) && !s0() && !this.W0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final jua A1(int i) {
        Integer num = (Integer) this.Z1.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (jua) this.Y1.get(num);
    }

    public final void B(boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        if (this.f != null) {
            int closestTab = getClosestTab();
            boolean z5 = false;
            if (this.c2 && !u0()) {
                z3 = true;
            } else {
                z3 = false;
            }
            t7 t7Var = this.b0;
            if (t7Var != null) {
                if (z3 && q() && (v0(closestTab) || (closestTab == 11 && k0()))) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                ((kxa) t7Var).Y(z4, z);
            }
            kxa kxaVar = this.h;
            if (kxaVar != null) {
                if (z3 && q() && !n0() && h0(closestTab)) {
                    z5 = true;
                }
                kxaVar.Y(z5, z2);
            }
        }
    }

    public final void B0(int i, int i3, int i4, boolean z) {
        w();
        zta[] ztaVarArr = this.f1;
        ztaVarArr[i].a.clear();
        ztaVarArr[i].b[0].clear();
        ztaVarArr[i].b[1].clear();
        zta ztaVar = ztaVarArr[i];
        ztaVar.j[0] = i3;
        ztaVar.i[0] = false;
        ztaVar.l = false;
        ztaVar.m = i4;
        ztaVar.n = (ztaVar.c() - i4) - 1;
        zta ztaVar2 = ztaVarArr[i];
        if (ztaVar2.n < 0) {
            ztaVar2.n = 0;
        }
        ztaVar2.k = i3;
        ztaVar2.o = true;
        ztaVar2.g = false;
        ztaVar2.p++;
        gta Q = Q(i);
        if (Q != null && Q.h.getAdapter() != null) {
            Q.h.getAdapter().f();
        }
        if (z) {
            w();
            int i5 = 0;
            while (true) {
                gta[] gtaVarArr = this.V;
                if (i5 < gtaVarArr.length) {
                    gta gtaVar = gtaVarArr[i5];
                    if (gtaVar.y == i) {
                        gtaVar.s.g1(Math.min(ztaVarArr[i].c() - 1, ztaVarArr[i].m), 0);
                    }
                    i5++;
                } else {
                    return;
                }
            }
        }
    }

    public final hua B1(int i) {
        jua A1;
        if (i == 8) {
            return this.P;
        }
        if (i == 9) {
            return this.Q;
        }
        if (z0(i) && (A1 = A1(i)) != null) {
            return A1.c;
        }
        return null;
    }

    public final void C() {
        char c;
        char c2;
        float abs;
        View childAt;
        int U;
        float f;
        float measuredWidth;
        gta[] gtaVarArr = this.V;
        gta gtaVar = gtaVarArr[0];
        if (gtaVar != null && gtaVarArr[1] != null) {
            float f3 = 0.0f;
            pra praVar = this.M;
            if (praVar != null) {
                if (m0(gtaVar.y) && gtaVarArr[0].y != 9) {
                    c = 1;
                } else {
                    c = 0;
                }
                if (gtaVarArr[1].getVisibility() == 0) {
                    if (m0(gtaVarArr[1].y) && gtaVarArr[1].y != 9) {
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
                        measuredWidth = gtaVarArr[0].getMeasuredWidth();
                        abs = 0.0f;
                    }
                    praVar.setTranslationX(measuredWidth);
                } else {
                    praVar.setTranslationX(gtaVarArr[c ^ 1].getTranslationX());
                    abs = 1.0f - (Math.abs(praVar.getTranslationX()) / praVar.getMeasuredWidth());
                }
                float f4 = 0.0f;
                for (int i = 0; i < gtaVarArr.length; i++) {
                    if (gtaVarArr[i].getVisibility() == 0) {
                        tra traVar = gtaVarArr[i].h;
                        if (traVar.getChildCount() == 0) {
                            childAt = null;
                        } else {
                            childAt = traVar.getChildAt(0);
                        }
                        if (childAt == null) {
                            U = -1;
                        } else {
                            U = RecyclerView.U(childAt);
                        }
                        if (gtaVarArr[i].e()) {
                            f = Math.max(-bm.M(48.0f), gtaVarArr[i].d() - traVar.getPaddingTop());
                        } else if (U == 0) {
                            f = childAt.getY() - traVar.getPaddingTop();
                        } else if (traVar.getChildCount() == 0) {
                            f = 0.0f;
                        } else {
                            f = -bm.M(48.0f);
                        }
                        f4 += Utilities.l(1.0f - (gtaVarArr[i].getTranslationX() / gtaVarArr[i].getMeasuredWidth())) * f;
                    }
                }
                float l = Utilities.l(1.0f - ((-f4) / bm.O(48.0f)));
                float V1 = bm.V1(0.9f, 1.0f, l);
                praVar.setAlpha(l);
                praVar.setScaleX(V1);
                praVar.setScaleY(V1);
                praVar.setTranslationY(this.y1 + f4);
                f3 = abs;
            }
            rm3 rm3Var = this.D0;
            if (rm3Var != null) {
                rm3Var.setTranslationY(this.y1);
            }
            if (this.I1 != f3) {
                this.I1 = f3;
                invalidate();
            }
        }
    }

    public final void C0(String str) {
        getStoriesController().q(this.Z0, str, new ira(this, (byte) 0));
    }

    public final int C1(gi9 gi9Var) {
        if (gi9Var == this.P) {
            return 8;
        }
        if (gi9Var == this.Q) {
            return 9;
        }
        for (jua juaVar : this.Y1.values()) {
            if (juaVar.c == gi9Var) {
                return juaVar.a;
            }
        }
        return -1;
    }

    public final boolean D() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kua.D():boolean");
    }

    public final void D0(TL_stories.StoryItem storyItem, shb shbVar) {
        getStoriesController().b(shbVar.a, this.Z0, storyItem);
        bm.h3(new qma(this, shbVar, (byte) 4), 100L);
    }

    public final void D1(boolean z) {
        gta[] gtaVarArr;
        gta[] gtaVarArr2;
        t7 t7Var;
        ui9 ui9Var;
        boolean z2;
        boolean z3;
        boolean z4;
        ui9 ui9Var2;
        int i;
        int i3;
        boolean z5;
        boolean z6;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z7;
        ui9 ui9Var3;
        int i9;
        int i10;
        boolean z8;
        int i11;
        boolean z9;
        int i12;
        boolean z10;
        boolean z11;
        int i13;
        ui9 ui9Var4;
        w();
        mra mraVar = this.L;
        if (mraVar != null) {
            mraVar.j();
        }
        int i14 = 0;
        while (true) {
            gtaVarArr = this.V;
            if (i14 >= gtaVarArr.length) {
                break;
            }
            gtaVarArr[i14].h.I0();
            i14++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gtaVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = bm.M(O0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        gi9 adapter = gtaVarArr[z ? 1 : 0].h.getAdapter();
        gi9 gi9Var = this.P;
        m16 m16Var = this.O;
        if (adapter == gi9Var) {
            m16Var.h(null);
        }
        boolean z12 = this.J0;
        dxa dxaVar = this.f;
        ata ataVar = this.p1;
        a aVar = this.e;
        String str = "";
        tta ttaVar = this.y;
        t7 t7Var2 = this.b0;
        int i15 = 100;
        if (z12 && this.I0) {
            gta gtaVar = gtaVarArr[z ? 1 : 0];
            if (gtaVar.f == null) {
                gtaVar.f = new ui9();
            }
            gta gtaVar2 = gtaVarArr[z ? 1 : 0];
            ui9 ui9Var5 = gtaVar2.f;
            wta wtaVar = this.I;
            eta etaVar = this.U;
            hta htaVar = this.S;
            hta htaVar2 = this.T;
            hta htaVar3 = this.R;
            if (z) {
                int i16 = gtaVar2.y;
                if (i16 != 0) {
                    ui9Var4 = ui9Var5;
                    if (i16 != 2 && i16 != 5 && i16 != 6 && (i16 != 7 || ataVar.X())) {
                        if (t7Var2 != null) {
                            str = t7Var2.getSearchField().getText().toString();
                        }
                        String str2 = str;
                        int i17 = gtaVarArr[z ? 1 : 0].y;
                        if (i17 == 1) {
                            if (htaVar3 != null) {
                                htaVar3.G(str2, false);
                                if (adapter != htaVar3) {
                                    j1(adapter);
                                    gtaVarArr[z ? 1 : 0].h.setAdapter(htaVar3);
                                }
                            }
                        } else if (i17 == 3) {
                            if (htaVar2 != null) {
                                htaVar2.G(str2, false);
                                if (adapter != htaVar2) {
                                    j1(adapter);
                                    gtaVarArr[z ? 1 : 0].h.setAdapter(htaVar2);
                                }
                            }
                        } else if (i17 == 4) {
                            if (htaVar != null) {
                                htaVar.G(str2, false);
                                if (adapter != htaVar) {
                                    j1(adapter);
                                    gtaVarArr[z ? 1 : 0].h.setAdapter(htaVar);
                                }
                            }
                        } else if (i17 == 7) {
                            if (etaVar != null) {
                                etaVar.F(str2, false);
                                if (adapter != etaVar) {
                                    j1(adapter);
                                    gtaVarArr[z ? 1 : 0].h.setAdapter(etaVar);
                                }
                            }
                        } else if (i17 == 11) {
                            if (wtaVar != null) {
                                wtaVar.E(this.K0, str2);
                                if (adapter != wtaVar) {
                                    j1(adapter);
                                    gtaVarArr[z ? 1 : 0].h.setAdapter(wtaVar);
                                }
                            }
                        } else if (i17 == 15 && ttaVar != null && adapter != ttaVar) {
                            j1(adapter);
                            tra traVar = gtaVarArr[z ? 1 : 0].h;
                            ttaVar.r = traVar;
                            traVar.setAdapter(ttaVar);
                        }
                    }
                }
                this.J0 = false;
                fsa fsaVar = this.x0;
                if (fsaVar != null) {
                    fsaVar.g(false);
                }
                this.I0 = false;
                D1(true);
                return;
            }
            ui9Var4 = ui9Var5;
            if (gtaVar2.h != null) {
                int i18 = gtaVar2.y;
                if (i18 == 1) {
                    if (adapter != htaVar3) {
                        j1(adapter);
                        gtaVarArr[z ? 1 : 0].h.setAdapter(htaVar3);
                    }
                    htaVar3.f();
                } else if (i18 == 3) {
                    if (adapter != htaVar2) {
                        j1(adapter);
                        gtaVarArr[z ? 1 : 0].h.setAdapter(htaVar2);
                    }
                    htaVar2.f();
                } else if (i18 == 4) {
                    if (adapter != htaVar) {
                        j1(adapter);
                        gtaVarArr[z ? 1 : 0].h.setAdapter(htaVar);
                    }
                    htaVar.f();
                } else if (i18 == 7) {
                    if (adapter != etaVar) {
                        j1(adapter);
                        gtaVarArr[z ? 1 : 0].h.setAdapter(etaVar);
                    }
                    etaVar.f();
                } else if (i18 == 11) {
                    if (adapter != wtaVar) {
                        j1(adapter);
                        gtaVarArr[z ? 1 : 0].h.setAdapter(wtaVar);
                    }
                    wtaVar.f();
                }
            }
            gtaVarArr2 = gtaVarArr;
            t7Var = t7Var2;
            ui9Var3 = ui9Var4;
            i4 = 4;
            z4 = false;
            z7 = false;
            i6 = 8;
        } else {
            gta gtaVar3 = gtaVarArr[z ? 1 : 0];
            if (gtaVar3.e == null) {
                gtaVar3.e = new ui9();
            }
            gta gtaVar4 = gtaVarArr[z ? 1 : 0];
            ui9 ui9Var6 = gtaVar4.e;
            gtaVar4.h.setPinnedHeaderShadowDrawable(null);
            int i19 = gtaVarArr[z ? 1 : 0].y;
            if (i19 == 8 || z0(i19)) {
                layoutParams.topMargin = bm.M(O0());
            }
            tra traVar2 = gtaVarArr[z ? 1 : 0].h;
            int paddingLeft = traVar2.getPaddingLeft();
            gta gtaVar5 = gtaVarArr[z ? 1 : 0];
            gtaVarArr2 = gtaVarArr;
            tra traVar3 = gtaVar5.h;
            int U = U(gtaVar5.y);
            traVar3.h3 = U;
            int paddingRight = gtaVarArr2[z ? 1 : 0].h.getPaddingRight();
            tra traVar4 = gtaVarArr2[z ? 1 : 0].h;
            int T = T(y0());
            traVar4.i3 = T;
            traVar2.setPadding(paddingLeft, U, paddingRight, T);
            int i20 = gtaVarArr2[z ? 1 : 0].y;
            int[] iArr = this.c1;
            gi9 gi9Var2 = this.s;
            zsa zsaVar = this.F;
            vta vtaVar = this.H;
            View view = this.K;
            rsa rsaVar = this.J;
            t7Var = t7Var2;
            zta[] ztaVarArr = this.f1;
            if (i20 == 0) {
                gi9 gi9Var3 = this.n;
                if (adapter != gi9Var3) {
                    j1(adapter);
                    gtaVarArr2[z ? 1 : 0].h.setAdapter(gi9Var3);
                }
                int i21 = -bm.M(1.0f);
                layoutParams.rightMargin = i21;
                layoutParams.leftMargin = i21;
                zta ztaVar = ztaVarArr[0];
                if (ztaVar.h && !ztaVar.e.isEmpty()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                i15 = iArr[0];
                gtaVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.m0);
                ui9Var = ztaVarArr[0].t;
                z4 = z10;
                z2 = false;
            } else {
                if (i20 == 1) {
                    zta ztaVar2 = ztaVarArr[1];
                    if (ztaVar2.h && !ztaVar2.e.isEmpty()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (adapter != gi9Var2) {
                        j1(adapter);
                        gtaVarArr2[z ? 1 : 0].h.setAdapter(gi9Var2);
                    }
                } else if (i20 == 2) {
                    zta ztaVar3 = ztaVarArr[2];
                    if (ztaVar3.h && !ztaVar3.e.isEmpty()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    gi9 gi9Var4 = this.w;
                    if (adapter != gi9Var4) {
                        j1(adapter);
                        gtaVarArr2[z ? 1 : 0].h.setAdapter(gi9Var4);
                    }
                } else {
                    if (i20 == 3) {
                        gi9 gi9Var5 = this.r;
                        if (adapter != gi9Var5) {
                            j1(adapter);
                            gtaVarArr2[z ? 1 : 0].h.setAdapter(gi9Var5);
                        }
                    } else if (i20 == 4) {
                        zta ztaVar4 = ztaVarArr[4];
                        if (ztaVar4.h && !ztaVar4.e.isEmpty()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        gi9 gi9Var6 = this.x;
                        if (adapter != gi9Var6) {
                            j1(adapter);
                            gtaVarArr2[z ? 1 : 0].h.setAdapter(gi9Var6);
                        }
                    } else {
                        if (i20 == 5) {
                            gi9 gi9Var7 = this.E;
                            if (adapter != gi9Var7) {
                                j1(adapter);
                                gtaVarArr2[z ? 1 : 0].h.setAdapter(gi9Var7);
                            }
                        } else if (i20 == 15) {
                            if (adapter != ttaVar) {
                                j1(adapter);
                                tra traVar5 = gtaVarArr2[z ? 1 : 0].h;
                                ttaVar.r = traVar5;
                                traVar5.setAdapter(ttaVar);
                            }
                        } else if (i20 == 6) {
                            if (adapter != zsaVar) {
                                j1(adapter);
                                gtaVarArr2[z ? 1 : 0].h.setAdapter(zsaVar);
                            }
                        } else if (i20 == 7) {
                            gi9 gi9Var8 = this.N;
                            if (adapter != gi9Var8) {
                                j1(adapter);
                                gtaVarArr2[z ? 1 : 0].h.setAdapter(gi9Var8);
                            }
                        } else if (m0(i20)) {
                            gi9 B1 = B1(gtaVarArr2[z ? 1 : 0].y);
                            if (adapter != B1) {
                                j1(adapter);
                                gtaVarArr2[z ? 1 : 0].h.setAdapter(B1);
                                gtaVarArr2[z ? 1 : 0].h.getClass();
                            }
                            gta gtaVar6 = gtaVarArr2[z ? 1 : 0];
                            if (gtaVar6.y != 9) {
                                m16Var.h(gtaVar6.h);
                            }
                            i15 = iArr[1];
                        } else {
                            int i22 = gtaVarArr2[z ? 1 : 0].y;
                            if (i22 == 10) {
                                gi9 gi9Var9 = this.G;
                                if (adapter != gi9Var9) {
                                    j1(adapter);
                                    gtaVarArr2[z ? 1 : 0].h.setAdapter(gi9Var9);
                                }
                            } else if (i22 == 11) {
                                if (adapter != vtaVar) {
                                    j1(adapter);
                                    gtaVarArr2[z ? 1 : 0].h.setAdapter(vtaVar);
                                    m16 m16Var2 = vtaVar.w;
                                    tra traVar6 = gtaVarArr2[z ? 1 : 0].h;
                                    vtaVar.s = traVar6;
                                    m16Var2.h(traVar6);
                                }
                                ui9Var = vtaVar.r;
                                z2 = true;
                                z4 = false;
                            } else if (i22 == 12) {
                                if (adapter != null) {
                                    j1(adapter);
                                    gtaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (rsaVar.getParent() != gtaVarArr2[z ? 1 : 0]) {
                                    bm.F2(rsaVar);
                                    gtaVarArr2[z ? 1 : 0].addView(rsaVar, o6f.d(-1, -1.0f, 119, 0.0f, 56.0f, 0.0f, 0.0f));
                                    q1(bm.M(56.0f) + this.P1, rsaVar);
                                }
                            } else if (i22 == 13) {
                                if (adapter != null) {
                                    j1(adapter);
                                    gtaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != gtaVarArr2[z ? 1 : 0]) {
                                    bm.F2(view);
                                    gtaVarArr2[z ? 1 : 0].addView(view);
                                    q1(this.P1, view);
                                }
                            } else if (i22 == 14) {
                                if (adapter != null) {
                                    j1(adapter);
                                    gtaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (mraVar != null && mraVar.getParent() != gtaVarArr2[z ? 1 : 0]) {
                                    bm.F2(mraVar);
                                    gtaVarArr2[z ? 1 : 0].addView(mraVar);
                                    gtaVarArr2[z ? 1 : 0].r.setVisibility(4);
                                }
                            }
                        }
                        ui9Var = ui9Var6;
                        z2 = false;
                        z4 = false;
                    }
                    ui9Var = ui9Var6;
                    z2 = true;
                    z4 = false;
                }
                z4 = z3;
                ui9Var = ui9Var6;
                z2 = true;
            }
            N1(gtaVarArr2[z ? 1 : 0]);
            if (z2) {
                gtaVarArr2[z ? 1 : 0].h.setSections(false);
                ui9Var2 = ui9Var;
            } else {
                tra traVar7 = gtaVarArr2[z ? 1 : 0].h;
                traVar7.getClass();
                ui9Var2 = ui9Var;
                r1c.l(traVar7, 20, p0c.c6, traVar7.o2);
                traVar7.U2 = false;
                traVar7.I2 = null;
                traVar7.J2 = null;
                traVar7.M2 = 0.0f;
                traVar7.N2 = null;
                traVar7.O2 = null;
                traVar7.K2 = null;
                nh9 nh9Var = traVar7.H2;
                if (nh9Var != null) {
                    traVar7.v0(nh9Var);
                    traVar7.H2 = null;
                }
                il0 il0Var = traVar7.S2;
                if (il0Var != null) {
                    traVar7.v0(il0Var);
                    traVar7.S2 = null;
                }
            }
            M1(gtaVarArr2[z ? 1 : 0]);
            gta gtaVar7 = gtaVarArr2[z ? 1 : 0];
            int i23 = gtaVar7.y;
            tra traVar8 = gtaVar7.h;
            if (i23 == 11) {
                traVar8.setItemAnimator(gtaVar7.d);
            } else {
                traVar8.setItemAnimator(null);
                if (vtaVar != null && gtaVarArr2[z ? 1 : 0].h == vtaVar.s) {
                    m16 m16Var3 = vtaVar.w;
                    vtaVar.s = null;
                    m16Var3.h(null);
                }
            }
            if (rsaVar != null && gtaVarArr2[z ? 1 : 0].y != 12 && rsaVar.getParent() == gtaVarArr2[z ? 1 : 0]) {
                rsaVar.a.onRemoveFromParent();
                gtaVarArr2[z ? 1 : 0].removeView(rsaVar);
            }
            if (view != null && gtaVarArr2[z ? 1 : 0].y != 13) {
                ViewParent parent = view.getParent();
                gta gtaVar8 = gtaVarArr2[z ? 1 : 0];
                if (parent == gtaVar8) {
                    gtaVar8.removeView(view);
                }
            }
            if (mraVar != null && gtaVarArr2[z ? 1 : 0].y != 14) {
                ViewParent parent2 = mraVar.getParent();
                gta gtaVar9 = gtaVarArr2[z ? 1 : 0];
                if (parent2 == gtaVar9) {
                    gtaVar9.removeView(mraVar);
                }
            }
            int i24 = gtaVarArr2[z ? 1 : 0].y;
            if (i24 != 0 && i24 != 11 && !m0(i24) && (i9 = gtaVarArr2[z ? 1 : 0].y) != 2 && i9 != 5 && i9 != 6 && ((i9 != 7 || ataVar.X()) && (i10 = gtaVarArr2[z ? 1 : 0].y) != 10 && i10 != 13 && i10 != 14)) {
                if (z) {
                    if (t7Var != null && t7Var.getVisibility() == 4) {
                        if (dxaVar != null) {
                            z9 = dxaVar.N;
                        } else {
                            z9 = aVar.o0;
                        }
                        if (!z9) {
                            if (q()) {
                                this.l0 = (byte) 1;
                                setSearchItemVisibility(0);
                            } else {
                                if (y0()) {
                                    i12 = 8;
                                } else {
                                    i12 = 4;
                                }
                                setSearchItemVisibility(i12);
                            }
                            float f = z ? 1.0f : 0.0f;
                            this.c0 = W(f);
                            P1(1.0f - f);
                            z8 = false;
                        }
                    }
                    z8 = false;
                    this.l0 = (byte) 0;
                    this.c0 = 1.0f;
                } else {
                    z8 = false;
                    if (t7Var != null && t7Var.getVisibility() == 4) {
                        if (q()) {
                            this.l0 = (byte) 0;
                            this.c0 = 1.0f;
                            setSearchItemVisibility(0);
                        } else {
                            if (y0()) {
                                i11 = 8;
                            } else {
                                i11 = 4;
                            }
                            setSearchItemVisibility(i11);
                            this.c0 = 0.0f;
                        }
                    }
                }
                L1(z8);
            } else if (z) {
                this.l0 = (byte) 2;
            } else {
                this.l0 = (byte) 0;
                if (t7Var != null) {
                    if (!y0() && !this.J0) {
                        i = 4;
                    } else {
                        i = 8;
                    }
                    setSearchItemVisibility(i);
                }
            }
            int i25 = gtaVarArr2[z ? 1 : 0].y;
            if (i25 == 6) {
                if (!zsaVar.e && !zsaVar.h && zsaVar.d.isEmpty()) {
                    zsaVar.E(0L);
                }
            } else if (i25 != 7) {
                if (m0(i25)) {
                    hua B12 = B1(gtaVarArr2[z ? 1 : 0].y);
                    if (B12 != null) {
                        rhb rhbVar = B12.s;
                        B12.Q();
                        dsa dsaVar = gtaVarArr2[z ? 1 : 0].r;
                        if (rhbVar != null && (rhbVar.k() || (f0() && rhbVar.g() > 0))) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        dsaVar.e(z5, z);
                        if (rhbVar != null && rhbVar.g() > 0 && !w0()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z4 = z6;
                    }
                } else {
                    int i26 = gtaVarArr2[z ? 1 : 0].y;
                    if (i26 != 10 && i26 != 11 && i26 != 12 && i26 != 13 && i26 != 14) {
                        if (i26 == 15) {
                            i26 = 8;
                        }
                        zta ztaVar5 = ztaVarArr[i26];
                        if (!ztaVar5.g && !ztaVar5.i[0] && ztaVar5.a.isEmpty()) {
                            ztaVarArr[i26].g = true;
                            gi9Var2.f();
                            if (i26 == 0) {
                                byte b = ztaVarArr[0].q;
                                if (b == 1) {
                                    i3 = 6;
                                } else if (b == 2) {
                                    i3 = 7;
                                }
                                e eVar = this.h1;
                                eVar.getMediaDataController().R0(this.Z0, 50, 0, 0, i3, this.d, 1, eVar.getClassGuid(), ztaVarArr[i3].p, null, null);
                            }
                            i3 = i26;
                            e eVar2 = this.h1;
                            eVar2.getMediaDataController().R0(this.Z0, 50, 0, 0, i3, this.d, 1, eVar2.getClassGuid(), ztaVarArr[i3].p, null, null);
                        }
                    }
                }
            }
            int i27 = gtaVarArr2[z ? 1 : 0].y;
            if (i27 != 8 && !z0(i27)) {
                gta gtaVar10 = gtaVarArr2[z ? 1 : 0];
                if (gtaVar10.y == 9) {
                    if (x0()) {
                        gtaVarArr2[z ? 1 : 0].r.b.setVisibility(8);
                        gtaVarArr2[z ? 1 : 0].r.f.setVisibility(8);
                    } else {
                        gtaVarArr2[z ? 1 : 0].r.b.setVisibility(0);
                        gtaVarArr2[z ? 1 : 0].r.setStickerType(11);
                        gtaVarArr2[z ? 1 : 0].r.f.setVisibility(0);
                        gtaVarArr2[z ? 1 : 0].r.f.h(g(), false);
                    }
                    gtaVarArr2[z ? 1 : 0].r.d.setText(wi6.M0(2131747843, null));
                    ud6 ud6Var = gtaVarArr2[z ? 1 : 0].r.e;
                    if (y0()) {
                        str = wi6.M0(2131747844, null);
                    }
                    ud6Var.setText(str);
                    i4 = 4;
                    gtaVarArr2[z ? 1 : 0].r.f.setOnClickListener(new pqa(this, (byte) 4));
                    i6 = 8;
                } else {
                    i4 = 4;
                    gtaVar10.r.b.setVisibility(0);
                    gtaVarArr2[z ? 1 : 0].r.setStickerType(1);
                    gtaVarArr2[z ? 1 : 0].r.d.setText(wi6.M0(2131747764, null));
                    gtaVarArr2[z ? 1 : 0].r.e.setText(wi6.M0(2131745397, null));
                    i6 = 8;
                    gtaVarArr2[z ? 1 : 0].r.f.setVisibility(8);
                }
            } else {
                i4 = 4;
                gta gtaVar11 = gtaVarArr2[z ? 1 : 0];
                dsa dsaVar2 = gtaVar11.r;
                boolean z0 = z0(gtaVar11.y);
                int y1 = y1(gtaVarArr2[z ? 1 : 0].y);
                mf0 mf0Var = dsaVar2.b;
                l61 l61Var = dsaVar2.f;
                if (!z0 && !x0() && !o0()) {
                    i5 = 0;
                } else {
                    i5 = 8;
                }
                mf0Var.setVisibility(i5);
                if (z0) {
                    l61Var.setVisibility(0);
                    l61Var.h(wi6.M0(2131744286, null), false);
                    i6 = 8;
                } else if (x0()) {
                    i6 = 8;
                    l61Var.setVisibility(8);
                } else {
                    i6 = 8;
                    dsaVar2.setStickerType(11);
                    if (!w0()) {
                        i7 = 0;
                    } else {
                        i7 = 8;
                    }
                    l61Var.setVisibility(i7);
                    l61Var.h(g(), false);
                }
                j1b j1bVar = dsaVar2.d;
                if (z0) {
                    j1bVar.setText(wi6.M0(2131744264, null));
                    dsaVar2.e.setText(wi6.M0(2131744265, null));
                } else {
                    if (!w0()) {
                        if (y0()) {
                            i8 = 2131747773;
                        } else {
                            i8 = 2131747744;
                        }
                    } else {
                        i8 = 2131747801;
                    }
                    j1bVar.setText(wi6.M0(i8, null));
                    ud6 ud6Var2 = dsaVar2.e;
                    if (y0()) {
                        str = wi6.M0(2131747745, null);
                    }
                    ud6Var2.setText(str);
                }
                l61Var.setOnClickListener(new i49(this, z0, y1, (byte) 1));
            }
            z7 = false;
            gtaVarArr2[z ? 1 : 0].h.setVisibility(0);
            ui9Var3 = ui9Var2;
        }
        int i28 = i15;
        gta gtaVar12 = gtaVarArr2[z ? 1 : 0];
        gtaVar12.b = z4;
        H1(gtaVar12, z7);
        gtaVarArr2[z ? 1 : 0].s.x1(i28);
        gtaVarArr2[z ? 1 : 0].h.e0();
        if (ui9Var3 != null) {
            gtaVarArr2[z ? 1 : 0].h.setRecycledViewPool(ui9Var3);
        }
        if (this.l0 == 2) {
            if (dxaVar != null) {
                z11 = dxaVar.N;
            } else {
                z11 = aVar.o0;
            }
            if (z11) {
                this.n0 = true;
                if (dxaVar != null) {
                    dxaVar.w(true);
                } else {
                    aVar.r(true);
                }
                this.l0 = (byte) 0;
                this.c0 = 0.0f;
                if (t7Var != null) {
                    if (y0()) {
                        i13 = i6;
                    } else {
                        i13 = i4;
                    }
                    setSearchItemVisibility(i13);
                }
                L1(false);
            }
        }
    }

    public final boolean E(boolean z) {
        SparseArray[] sparseArrayArr;
        if (!this.o1) {
            return false;
        }
        int i = 1;
        while (true) {
            sparseArrayArr = this.P0;
            if (i < 0) {
                break;
            }
            sparseArrayArr[i].clear();
            i--;
        }
        this.Q0 = 0;
        P0(sparseArrayArr[0]);
        lra lraVar = this.K;
        if (lraVar != null) {
            lraVar.h();
            lraVar.j();
        }
        r1(false);
        O1(z);
        vta vtaVar = this.H;
        if (vtaVar != null) {
            vtaVar.x.clear();
        }
        return true;
    }

    public final void E0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.Z0, str, new co9(this, storyItem, (byte) 11));
    }

    public final void E1(c8 c8Var, c8 c8Var2, Runnable runnable) {
        if (this.u1) {
            return;
        }
        if (!c8Var2.getCheckView().a.q && c8Var.getCheckView().a.q) {
            float f = -this.e1;
            this.e1 = f;
            bm.E3(f, c8Var, null);
            return;
        }
        c8Var.setChecked(!c8Var.getCheckView().a.q);
        runnable.run();
    }

    public final t7 F(Context context, int i, int i3, String str) {
        t7 t7Var;
        dxa dxaVar = this.f;
        if (dxaVar != null) {
            t7Var = dxaVar.A().a(i, i3);
        } else {
            int i4 = p0c.t8;
            int d0 = d0(i4);
            int i5 = p0c.s8;
            t7 t7Var2 = new t7(context, null, d0, d0(i5), false, null);
            t7Var2.setIcon(i3);
            t7Var2.setDuplicateParentStateEnabled(false);
            this.p0.addView(t7Var2, new LinearLayout.LayoutParams(bm.M(54.0f), -1));
            this.B0.add(t7Var2);
            fd9 iconView = t7Var2.getIconView();
            k0c k0cVar = this.r1;
            if (iconView != null) {
                r1c.s(t7Var2.getIconView(), i5, k0cVar, PorterDuff.Mode.SRC_IN);
            }
            if (t7Var2.getBackground() != null) {
                Drawable background = t7Var2.getBackground();
                n1c M = r1c.M(i4);
                t7Var2.setBackground(background);
                r1c.j(t7Var2, background, null, M, k0cVar);
            }
            t7Var = t7Var2;
        }
        t7Var.setContentDescription(str);
        t7Var.setOnClickListener(new lb(this, i, (byte) 7));
        return t7Var;
    }

    public final void F0(HashSet hashSet, TL_stories.StoryItem storyItem, g16 g16Var, shb shbVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(shbVar.a));
        long j = this.Z0;
        if (contains) {
            getStoriesController().b(shbVar.a, j, storyItem);
            a0 = wi6.a0(null, null, 2131744212, shbVar.b);
        } else {
            yhb storiesController = getStoriesController();
            int i = shbVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = wi6.a0(null, null, 2131743972, shbVar.b);
        }
        j41.b0(this.h1).Q(2131623990, 36, bm.W2(a0)).j();
        g16Var.v();
    }

    public final void F1() {
        if (this.f == null) {
            try {
                int d0 = d0(p0c.s8);
                int d02 = d0(p0c.t8);
                if (d0 != this.d2 || d02 != this.e2) {
                    this.d2 = d0;
                    this.e2 = d02;
                    t7[] t7VarArr = {this.i0, this.h0, this.j0, this.k0, this.W};
                    for (int i = 0; i < 5; i++) {
                        t7 t7Var = t7VarArr[i];
                        if (t7Var != null) {
                            t7Var.setIconColor(d0);
                            if (t7Var.getBackground() != null) {
                                p0c.F1(t7Var.getBackground(), d02, true);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    public final void G0(int i, TL_stories.StoryItem storyItem) {
        getStoriesController().b(i, this.Z0, storyItem);
    }

    public final void G1() {
        tra traVar;
        int i = 0;
        while (true) {
            gta[] gtaVarArr = this.V;
            if (i < gtaVarArr.length) {
                gta gtaVar = gtaVarArr[i];
                if (gtaVar != null && (traVar = gtaVar.h) != null && traVar.g0()) {
                    post(new qqa(this, (byte) 13));
                    return;
                }
                i++;
            } else {
                eua euaVar = this.n;
                if (euaVar != null) {
                    euaVar.f();
                }
                xta xtaVar = this.s;
                if (xtaVar != null) {
                    xtaVar.f();
                }
                xta xtaVar2 = this.w;
                if (xtaVar2 != null) {
                    xtaVar2.f();
                }
                yta ytaVar = this.r;
                if (ytaVar != null) {
                    ytaVar.X(false);
                }
                xta xtaVar3 = this.x;
                if (xtaVar3 != null) {
                    xtaVar3.f();
                }
                tta ttaVar = this.y;
                if (ttaVar != null) {
                    ttaVar.f();
                }
                bta btaVar = this.E;
                if (btaVar != null) {
                    btaVar.f();
                }
                tsa tsaVar = this.P;
                if (tsaVar != null) {
                    tsaVar.f();
                }
                for (jua juaVar : this.Y1.values()) {
                    juaVar.c.f();
                }
                return;
            }
        }
    }

    public final hsa H(Context context) {
        hsa hsaVar = new hsa(this, context, this.r1);
        int i = this.M0;
        if (i != -1) {
            hsaVar.setInitialTabId(i);
            this.M0 = -1;
        }
        hsaVar.c0 = (short) 320;
        int i3 = p0c.oi;
        int i4 = p0c.ni;
        hsaVar.M = i3;
        hsaVar.N = i4;
        hsaVar.updateColors();
        hsaVar.setUseMinimalWidth(true);
        hsaVar.setDelegate(new isa(this));
        return hsaVar;
    }

    public final void H0(int i, TL_stories.StoryItem storyItem, String str) {
        b29 b29Var = new b29(this, i, storyItem, (byte) 10);
        yhb storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.Z0, arrayList);
        j41.b0(this.h1).K(2131623980, bm.W2(wi6.G(1, "StoryRemovedFromAlbumTitle", str)), wi6.M0(2131743362, null), b29Var).j();
    }

    public final void H1(gta gtaVar, boolean z) {
        boolean z2;
        Integer num = 1;
        int i = 0;
        if (gtaVar.b && this.a && !gtaVar.e()) {
            z2 = true;
        } else {
            z2 = false;
        }
        ih9 fastScroll = gtaVar.h.getFastScroll();
        ObjectAnimator objectAnimator = gtaVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            gtaVar.c.cancel();
        }
        if (!z) {
            fastScroll.animate().setListener(null).cancel();
            if (!z2) {
                i = 8;
            }
            fastScroll.setVisibility(i);
            if (!z2) {
                num = null;
            }
            fastScroll.setTag(num);
            fastScroll.setAlpha(1.0f);
            fastScroll.setScaleX(1.0f);
            fastScroll.setScaleY(1.0f);
            return;
        }
        Property property = View.ALPHA;
        if (z2) {
            if (fastScroll.getTag() == null) {
                fastScroll.animate().setListener(null).cancel();
                if (fastScroll.getVisibility() != 0) {
                    fastScroll.setVisibility(0);
                    fastScroll.setAlpha(0.0f);
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, property, fastScroll.getAlpha(), 1.0f);
                gtaVar.c = ofFloat;
                ofFloat.setDuration(150L).start();
                fastScroll.setTag(num);
            }
        } else if (fastScroll.getTag() != null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, property, fastScroll.getAlpha(), 0.0f);
            ofFloat2.addListener(new xk4(fastScroll));
            gtaVar.c = ofFloat2;
            ofFloat2.setDuration(150L).start();
            fastScroll.animate().setListener(null).cancel();
            fastScroll.setTag(null);
        }
    }

    public boolean I() {
        return this instanceof ol5;
    }

    public final void I0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.Z0, new ArrayList(Collections.singletonList(storyItem)), false, null);
        j41.b0(this.h1).G(2131623980, 5000, wi6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void I1() {
        boolean z;
        float f;
        t7 t7Var = this.h0;
        if (t7Var != null) {
            if (!this.h1.getMessagesController().F2(this.Z0) && !g0()) {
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
                int i = p0c.t8;
                tx9 d0 = p0c.d0(d0(i), 5, -1);
                n1c M = r1c.M(i);
                t7Var.setBackground(d0);
                r1c.j(t7Var, d0, null, M, this.r1);
            }
        }
    }

    public final void J() {
        mra mraVar = this.L;
        if (mraVar != null && mraVar.h()) {
            x49 currentPage = mraVar.getCurrentPage();
            if (currentPage != null) {
                currentPage.b();
            }
            mraVar.m(false, false);
        }
        pra praVar = this.M;
        if (praVar != null && praVar.f) {
            w1(false);
        }
    }

    public final void J0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void J1() {
        int i;
        mra mraVar = this.L;
        if (mraVar != null) {
            int M = bm.M(48.0f) + this.P1;
            rm3 rm3Var = this.D0;
            if (rm3Var != null) {
                i = (int) rm3Var.c(bm.M(7.0f));
            } else {
                i = 0;
            }
            mraVar.setPaddingTop(M + i);
        }
    }

    public final boolean K(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        gta[] gtaVarArr = this.V;
        motionEvent.offsetLocation(x - gtaVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - gtaVarArr[0].getY()) - gtaVarArr[0].h.getFastScroll().getY());
        return gtaVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public final void K0(int i, long j) {
        nhb A = getStoriesController().A(j, true);
        int i3 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        TLMethod_stories_deleteAlbum tLMethod_stories_deleteAlbum = new TLMethod_stories_deleteAlbum();
        tLMethod_stories_deleteAlbum.peer = pk7.u1(i3).l1(A.b);
        tLMethod_stories_deleteAlbum.album_id = ((shb) A.h.remove(c)).a;
        ConnectionsManager.getInstance(i3).sendRequest(tLMethod_stories_deleteAlbum, null);
        A.g(true);
    }

    public final boolean L(int i) {
        zta[] ztaVarArr = this.g1.n;
        if (ztaVarArr == null) {
            return false;
        }
        zta[] ztaVarArr2 = this.f1;
        if (i == 0) {
            zta ztaVar = ztaVarArr2[i];
            if (!ztaVar.h) {
                int[] iArr = ztaVar.f;
                int[] iArr2 = ztaVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = ztaVarArr2[i].f;
            int[] iArr4 = ztaVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        ztaVarArr2[i].a.addAll(ztaVarArr[i].a);
        ztaVarArr2[i].c.addAll(ztaVarArr[i].c);
        for (Map.Entry entry : ztaVarArr[i].d.entrySet()) {
            ztaVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i3 = 0; i3 < 2; i3++) {
            ztaVarArr2[i].b[i3] = ztaVarArr[i].b[i3].clone();
            zta ztaVar2 = ztaVarArr2[i];
            int[] iArr5 = ztaVar2.j;
            zta ztaVar3 = ztaVarArr[i];
            iArr5[i3] = ztaVar3.j[i3];
            ztaVar2.i[i3] = ztaVar3.i[i3];
        }
        ztaVarArr2[i].e.addAll(ztaVarArr[i].e);
        return !ztaVarArr[i].a.isEmpty();
    }

    public final void L0(int i, String str, long j) {
        nhb A = getStoriesController().A(j, true);
        int i3 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((shb) A.h.get(c)).b = str;
        TLMethod_stories_updateAlbum tLMethod_stories_updateAlbum = new TLMethod_stories_updateAlbum();
        tLMethod_stories_updateAlbum.peer = pk7.u1(i3).l1(A.b);
        tLMethod_stories_updateAlbum.album_id = i;
        tLMethod_stories_updateAlbum.title = str;
        ConnectionsManager.getInstance(i3).sendRequest(tLMethod_stories_updateAlbum, null);
        A.g(true);
    }

    public final void L1(boolean z) {
        mra mraVar;
        pra praVar;
        boolean z2 = true;
        B(true, true);
        fd9 fd9Var = this.g0;
        if (fd9Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.J0 && (((mraVar = this.L) == null || !mraVar.h()) && ((praVar = this.M) == null || !praVar.f))) {
            f = Utilities.i(this.c0 + this.d0, 1.0f, 0.0f);
        }
        fd9Var.setAlpha(f);
        if (z) {
            if (V(1.0f) <= 0.5f) {
                z2 = false;
            }
            m(z2);
        } else if (this.l0 == 2) {
            if (this.d0 <= 0.1f) {
                z2 = false;
            }
            m(z2);
        } else {
            if (this.c0 >= 0.1f) {
                z2 = false;
            }
            m(z2);
        }
    }

    public final boolean M(int i, jta jtaVar) {
        final ?? r14;
        jta jtaVar2;
        jta jtaVar3;
        boolean z;
        boolean z2;
        rhb rhbVar;
        TLRPC.Chat M0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        lra lraVar;
        lra lraVar2;
        ?? r11;
        byte b;
        int i3;
        r8b r8bVar;
        boolean w;
        String str;
        c8 c8Var;
        boolean z3;
        jta jtaVar4;
        c8 c8Var2;
        c8 c8Var3;
        jua A1;
        boolean m0 = m0(i);
        e eVar = this.h1;
        int currentAccount = eVar.getCurrentAccount();
        pk7 u1 = pk7.u1(currentAccount);
        long j = this.Z0;
        TLRPC.User Z1 = u1.Z1(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        if (z0(i) && h && (A1 = A1(i)) != null) {
            int i4 = A1.b;
            jtaVar.m2(2131231775, new uqa(this, i4, (byte) 0), wi6.M0(2131744279, null), false, true);
            h(jtaVar, eVar, this.Z0, i4);
            jtaVar.m2(2131232812, new uqa(this, i4, (byte) 2), wi6.M0(2131744271, null), false, true);
            jtaVar.m2(2131232122, new uqa(this, i4, (byte) 3), wi6.M0(2131744277, null), true, true);
            jtaVar.I0();
            i(jtaVar);
            return true;
        }
        if (i == 14) {
            mra mraVar = this.L;
            if (mraVar != null) {
                x49 currentPage = mraVar.getCurrentPage();
                if (currentPage == null) {
                    r8bVar = null;
                } else {
                    r8bVar = currentPage.e;
                }
                if (r8bVar != null) {
                    long j3 = mraVar.c;
                    int i5 = mraVar.b;
                    if (j3 == znc.h(i5).e()) {
                        w = true;
                    } else if (j3 >= 0) {
                        w = false;
                    } else {
                        w = bf2.w(5, pk7.u1(i5).M0(Long.valueOf(-j3)));
                    }
                    Runnable[] runnableArr = new Runnable[1];
                    if (!r8bVar.c) {
                        str = 0;
                        c8Var = jtaVar.m2(2131231902, new qma(r8bVar, runnableArr, (byte) 3), wi6.M0(2131750109, null), false, false);
                        z3 = true;
                    } else {
                        str = 0;
                        c8Var = null;
                        z3 = false;
                    }
                    if (mraVar.b()) {
                        jtaVar.m2(2131231837, new qqa(this, (byte) 11), wi6.M0(2131750010, str), false, true);
                        z3 = true;
                    }
                    if (mraVar.e.h()) {
                        if (r8bVar.i().isEmpty() && !currentPage.d) {
                            jtaVar4 = jtaVar;
                        } else {
                            jtaVar.m2(2131232812, new qqa(this, (byte) 12), wi6.M0(2131749944, str), false, true);
                            jtaVar4 = jtaVar;
                        }
                        z3 = true;
                    } else {
                        jtaVar4 = jtaVar;
                    }
                    if (z3) {
                        jtaVar4.I0();
                    }
                    c8 M02 = jtaVar4.M0(wi6.M0(2131750107, str));
                    c8 M03 = jtaVar4.M0(wi6.M0(2131750111, str));
                    c8 M04 = jtaVar4.M0(wi6.M0(2131750106, str));
                    c8 M05 = jtaVar4.M0(wi6.M0(2131750108, str));
                    if (w) {
                        jtaVar4.I0();
                        c8 M06 = jtaVar4.M0(wi6.M0(2131750113, str));
                        c8Var3 = jtaVar4.M0(wi6.M0(2131750112, str));
                        c8Var2 = M06;
                    } else {
                        c8Var2 = str;
                        c8Var3 = c8Var2;
                    }
                    r8b r8bVar2 = r8bVar;
                    bda bdaVar = new bda(c8Var, r8bVar2, M02, M03, M04, M05, w, c8Var2, c8Var3);
                    c8 c8Var4 = c8Var2;
                    c8 c8Var5 = c8Var3;
                    runnableArr[0] = bdaVar;
                    bdaVar.run();
                    b59.l(M02, r8bVar2, runnableArr[0], 1);
                    b59.l(M03, r8bVar2, runnableArr[0], 2);
                    b59.l(M04, r8bVar2, runnableArr[0], 4);
                    b59.l(M05, r8bVar2, runnableArr[0], 8);
                    if (w) {
                        b59.l(c8Var4, r8bVar2, runnableArr[0], 256);
                        b59.l(c8Var5, r8bVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        } else if (i == 13 && Z1 != null && Z1.bot && Z1.bot_has_main_app && Z1.bot_can_edit && (lraVar = this.K) != null) {
            int itemsCount = lraVar.getItemsCount();
            if (itemsCount < eVar.getMessagesController().n4.H2.f()) {
                r11 = 0;
                lraVar2 = lraVar;
                b = 5;
                jtaVar.m2(2131232058, new qqa(this, (byte) 4), wi6.M0(2131746309, null), false, true);
            } else {
                lraVar2 = lraVar;
                r11 = 0;
                b = 5;
            }
            if (itemsCount > 1 && !lraVar2.d()) {
                jtaVar.m2(2131232812, new qqa(this, b), wi6.M0(2131746282, r11), false, true);
            }
            if (itemsCount > 0) {
                if (lraVar2.d()) {
                    i3 = 2131746280;
                } else {
                    i3 = 2131746281;
                }
                jtaVar.m2(2131232371, new qqa(this, (byte) 6), wi6.M0(i3, r11), false, true);
            }
            if (!TextUtils.isEmpty(lraVar2.getCurrentLang())) {
                jtaVar.m2(2131232122, new qqa(this, (byte) 7), wi6.a0(r11, r11, 2131746283, qgc.G0(lraVar2.getCurrentLang(), r11, r11)), true, true);
                return true;
            }
        } else if (i == 11) {
            jtaVar.m2(2131232127, new qqa(this, (byte) 8), wi6.M0(2131745454, null), false, true);
            jtaVar.I0();
            jtaVar.m2(2131232197, new qqa(this, (byte) 9), wi6.M0(2131754383, null), false, true);
            jtaVar.m2(2131232122, new qqa(this, (byte) 10), wi6.M0(2131751546, null), false, true);
            return true;
        } else {
            if ((i == 8 || z0(i)) && h) {
                r14 = 1;
                jtaVar2 = jtaVar;
                jtaVar2.m2(2131231777, new qqa(this, (byte) 2), wi6.M0(2131744288, null), false, true);
                jtaVar2.I0();
            } else {
                jtaVar2 = jtaVar;
                r14 = 1;
            }
            i(jtaVar2);
            if (!qi3.B(j)) {
                if (Z1 == null || !Z1.bot) {
                    jtaVar2.m2(2131232091, new uqa(this, i, r14), wi6.M0(2131752617, null), false, true);
                    if (this.T0 != null && !y0() && (M0 = pk7.u1(currentAccount).M0(Long.valueOf(this.T0.id))) != null && (tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.edit_stories) {
                        jtaVar3 = jtaVar;
                        jtaVar3.m2(2131232065, new qqa(this, (byte) 3), wi6.M0(2131747403, null), false, true);
                    } else {
                        jtaVar3 = jtaVar;
                    }
                    zta[] ztaVarArr = this.f1;
                    if (!m0) {
                        zta ztaVar = ztaVarArr[0];
                        if (!ztaVar.s || !ztaVar.r) {
                            boolean[] zArr = ztaVar.i;
                            if (zArr[0] && zArr[r14] && ztaVar.l) {
                                return r14;
                            }
                        }
                    }
                    jtaVar3.I0();
                    final c8 M07 = jtaVar3.M0(wi6.M0(2131748322, null));
                    final c8 M08 = jtaVar3.M0(wi6.M0(2131748321, null));
                    if (m0) {
                        final hua B1 = B1(i);
                        if (B1 != null && (rhbVar = B1.s) != null) {
                            M07.setChecked(rhbVar.n);
                            M08.setChecked(B1.s.o);
                        }
                        M07.setOnClickListener(new View.OnClickListener(this) {
                            public final kua b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b2 = r5;
                                final hua huaVar = B1;
                                final c8 c8Var6 = M08;
                                final c8 c8Var7 = M07;
                                kua kuaVar = this.b;
                                switch (b2) {
                                    case 0:
                                        kuaVar.E1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                rhb rhbVar2;
                                                rhb rhbVar3;
                                                byte b3 = r4;
                                                c8 c8Var8 = c8Var6;
                                                c8 c8Var9 = c8Var7;
                                                hua huaVar2 = huaVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (huaVar2 != null && (rhbVar2 = huaVar2.s) != null) {
                                                            boolean z4 = c8Var9.getCheckView().a.q;
                                                            boolean z5 = c8Var8.getCheckView().a.q;
                                                            rhbVar2.n = z4;
                                                            rhbVar2.o = z5;
                                                            rhbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (huaVar2 != null && (rhbVar3 = huaVar2.s) != null) {
                                                            boolean z6 = c8Var9.getCheckView().a.q;
                                                            boolean z7 = c8Var8.getCheckView().a.q;
                                                            rhbVar3.n = z6;
                                                            rhbVar3.o = z7;
                                                            rhbVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        kuaVar.E1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                rhb rhbVar2;
                                                rhb rhbVar3;
                                                byte b3 = r4;
                                                c8 c8Var8 = c8Var7;
                                                c8 c8Var9 = c8Var6;
                                                hua huaVar2 = huaVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (huaVar2 != null && (rhbVar2 = huaVar2.s) != null) {
                                                            boolean z4 = c8Var9.getCheckView().a.q;
                                                            boolean z5 = c8Var8.getCheckView().a.q;
                                                            rhbVar2.n = z4;
                                                            rhbVar2.o = z5;
                                                            rhbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (huaVar2 != null && (rhbVar3 = huaVar2.s) != null) {
                                                            boolean z6 = c8Var9.getCheckView().a.q;
                                                            boolean z7 = c8Var8.getCheckView().a.q;
                                                            rhbVar3.n = z6;
                                                            rhbVar3.o = z7;
                                                            rhbVar3.d(true);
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
                        M08.setOnClickListener(new View.OnClickListener(this) {
                            public final kua b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b2 = r5;
                                final hua huaVar = B1;
                                final c8 c8Var6 = M07;
                                final c8 c8Var7 = M08;
                                kua kuaVar = this.b;
                                switch (b2) {
                                    case 0:
                                        kuaVar.E1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                rhb rhbVar2;
                                                rhb rhbVar3;
                                                byte b3 = r4;
                                                c8 c8Var8 = c8Var6;
                                                c8 c8Var9 = c8Var7;
                                                hua huaVar2 = huaVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (huaVar2 != null && (rhbVar2 = huaVar2.s) != null) {
                                                            boolean z4 = c8Var9.getCheckView().a.q;
                                                            boolean z5 = c8Var8.getCheckView().a.q;
                                                            rhbVar2.n = z4;
                                                            rhbVar2.o = z5;
                                                            rhbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (huaVar2 != null && (rhbVar3 = huaVar2.s) != null) {
                                                            boolean z6 = c8Var9.getCheckView().a.q;
                                                            boolean z7 = c8Var8.getCheckView().a.q;
                                                            rhbVar3.n = z6;
                                                            rhbVar3.o = z7;
                                                            rhbVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        kuaVar.E1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                rhb rhbVar2;
                                                rhb rhbVar3;
                                                byte b3 = r4;
                                                c8 c8Var8 = c8Var7;
                                                c8 c8Var9 = c8Var6;
                                                hua huaVar2 = huaVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (huaVar2 != null && (rhbVar2 = huaVar2.s) != null) {
                                                            boolean z4 = c8Var9.getCheckView().a.q;
                                                            boolean z5 = c8Var8.getCheckView().a.q;
                                                            rhbVar2.n = z4;
                                                            rhbVar2.o = z5;
                                                            rhbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (huaVar2 != null && (rhbVar3 = huaVar2.s) != null) {
                                                            boolean z6 = c8Var9.getCheckView().a.q;
                                                            boolean z7 = c8Var8.getCheckView().a.q;
                                                            rhbVar3.n = z6;
                                                            rhbVar3.o = z7;
                                                            rhbVar3.d(true);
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
                    byte b2 = ztaVarArr[0].q;
                    if (b2 != 0 && b2 != r14) {
                        z = false;
                    } else {
                        z = r14;
                    }
                    M07.setChecked(z);
                    byte b3 = ztaVarArr[0].q;
                    if (b3 != 0 && b3 != 2) {
                        z2 = false;
                    } else {
                        z2 = r14;
                    }
                    M08.setChecked(z2);
                    M07.setOnClickListener(new View.OnClickListener(this) {
                        public final kua b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b4 = r4;
                            final c8 c8Var6 = M08;
                            final c8 c8Var7 = M07;
                            final kua kuaVar = this.b;
                            switch (b4) {
                                case 0:
                                    kuaVar.E1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            c8 c8Var8 = c8Var6;
                                            c8 c8Var9 = c8Var7;
                                            kua kuaVar2 = kuaVar;
                                            switch (b5) {
                                                case 0:
                                                    kuaVar2.f1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    kuaVar2.y();
                                                    return;
                                                default:
                                                    kuaVar2.f1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    kuaVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    kuaVar.E1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            c8 c8Var8 = c8Var7;
                                            c8 c8Var9 = c8Var6;
                                            kua kuaVar2 = kuaVar;
                                            switch (b5) {
                                                case 0:
                                                    kuaVar2.f1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    kuaVar2.y();
                                                    return;
                                                default:
                                                    kuaVar2.f1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    kuaVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                            }
                        }
                    });
                    M08.setOnClickListener(new View.OnClickListener(this) {
                        public final kua b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b4 = r14;
                            final c8 c8Var6 = M07;
                            final c8 c8Var7 = M08;
                            final kua kuaVar = this.b;
                            switch (b4) {
                                case 0:
                                    kuaVar.E1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            c8 c8Var8 = c8Var6;
                                            c8 c8Var9 = c8Var7;
                                            kua kuaVar2 = kuaVar;
                                            switch (b5) {
                                                case 0:
                                                    kuaVar2.f1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    kuaVar2.y();
                                                    return;
                                                default:
                                                    kuaVar2.f1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    kuaVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    kuaVar.E1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            c8 c8Var8 = c8Var7;
                                            c8 c8Var9 = c8Var6;
                                            kua kuaVar2 = kuaVar;
                                            switch (b5) {
                                                case 0:
                                                    kuaVar2.f1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    kuaVar2.y();
                                                    return;
                                                default:
                                                    kuaVar2.f1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    kuaVar2.y();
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

    public final void M0(boolean z) {
        long j = this.d;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0 && !w0()) {
            for (int i3 = 0; i3 < 4; i3++) {
                int i4 = f2[i3];
                zta[] ztaVarArr = this.f1;
                if (!ztaVarArr[i4].h || z) {
                    long j3 = this.Z0;
                    if (!qi3.B(j3)) {
                        ztaVarArr[i4].h = false;
                        TLMethod_messages_getSearchResultsPositions tLMethod_messages_getSearchResultsPositions = new TLMethod_messages_getSearchResultsPositions();
                        if (i4 == 0) {
                            byte b = ztaVarArr[i4].q;
                            if (b == 1) {
                                tLMethod_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterPhotos();
                            } else if (b == 2) {
                                tLMethod_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterVideo();
                            } else {
                                tLMethod_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterPhotoVideo();
                            }
                        } else if (i4 == 1) {
                            tLMethod_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterDocument();
                        } else if (i4 == 2) {
                            tLMethod_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterRoundVoice();
                        } else {
                            tLMethod_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterMusic();
                        }
                        tLMethod_messages_getSearchResultsPositions.limit = 100;
                        e eVar = this.h1;
                        tLMethod_messages_getSearchResultsPositions.peer = eVar.getMessagesController().l1(j3);
                        if (i != 0 && eVar.getUserConfig().e() == j3) {
                            tLMethod_messages_getSearchResultsPositions.saved_peer_id = eVar.getMessagesController().l1(j);
                        }
                        ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tLMethod_messages_getSearchResultsPositions, new dv6(this, ztaVarArr[i4].p, i4, (byte) 2)), eVar.getClassGuid());
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }
    }

    public final void M1(gta gtaVar) {
        boolean z;
        boolean h1 = gtaVar.h.h1();
        if (h1) {
            gtaVar.h.setSectionsDrawBackground(this.O1);
        }
        if (this.O1 && !h1 && gtaVar.y != 15) {
            z = true;
        } else {
            z = false;
        }
        gtaVar.setDrawPageBackground(z);
        if (gtaVar.y == 15) {
            Drawable drawable = gtaVar.P;
            if (drawable == null) {
                drawable = gtaVar.getBackground();
            }
            Drawable d = cx8.d(drawable, this.h1.getCurrentAccount(), this.Z0, p0c.I.o());
            if (!this.O1) {
                gtaVar.setWallpaper(null);
                gtaVar.setBackground(d);
                gtaVar.setOutlineProvider(new sj((byte) 17));
                gtaVar.setClipToOutline(true);
                return;
            }
            gtaVar.setBackground(null);
            gtaVar.setClipToOutline(false);
            gtaVar.setWallpaper(d);
            return;
        }
        gtaVar.setClipToOutline(false);
        gtaVar.setBackground(null);
        gtaVar.setWallpaper(null);
    }

    public final void N(int i, bi9 bi9Var, boolean z) {
        kta ktaVar;
        ArrayList arrayList = this.f1[i].e;
        int K0 = ((cc6) bi9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i3 = 0;
            while (true) {
                if (i3 < arrayList.size()) {
                    if (K0 <= ((kta) arrayList.get(i3)).b) {
                        ktaVar = (kta) arrayList.get(i3);
                        break;
                    }
                    i3++;
                } else {
                    ktaVar = null;
                    break;
                }
            }
            if (ktaVar == null) {
                ktaVar = (kta) o40.h(1, arrayList);
            }
            if (ktaVar != null) {
                B0(i, ktaVar.d, ktaVar.b + 1, z);
            }
        }
    }

    public final void N0(int i) {
        int i3;
        int i4 = 2;
        zta[] ztaVarArr = this.f1;
        if (i == 0) {
            byte b = ztaVarArr[0].q;
            if (b == 1) {
                i4 = 6;
            } else if (b == 2) {
                i4 = 7;
            } else {
                i3 = 0;
            }
            i3 = i4;
        } else if (i == 1) {
            i3 = 1;
        } else {
            if (i != 2) {
                i4 = 4;
                if (i != 4) {
                    i4 = 5;
                    if (i != 5) {
                        i4 = 3;
                    }
                }
            }
            i3 = i4;
        }
        ztaVarArr[i].g = true;
        e eVar = this.h1;
        eVar.getMediaDataController().R0(this.Z0, 50, 0, ztaVarArr[i].k, i3, this.d, 1, eVar.getClassGuid(), ztaVarArr[i].p, null, null);
    }

    public final void N1(gta gtaVar) {
        boolean z;
        float f;
        int i;
        float f3;
        int i3 = gtaVar.y;
        if (i3 != 0 && !m0(i3)) {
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
        float f4 = i + 48;
        if (z) {
            f3 = 0.0f;
        } else {
            f3 = 12.0f;
        }
        FrameLayout.LayoutParams d = o6f.d(-1, -1.0f, 119, f, f4, f3, f3);
        d.topMargin = Y(gtaVar.y) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = gtaVar.n.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        gtaVar.n.setLayoutParams(d);
    }

    public final void O(int i) {
        ((WindowManager) org.telegram.messenger.a.b.getSystemService("window")).getDefaultDisplay().getRotation();
        if (i == 0) {
            if (!bm.S1() && org.telegram.messenger.a.b.getResources().getConfiguration().orientation == 2) {
                this.o0.setTextSize(18);
            } else {
                this.o0.setTextSize(20);
            }
        }
        if (i == 0) {
            this.n.f();
        }
    }

    public int O0() {
        return 0;
    }

    public final void O1(boolean z) {
        int i = 0;
        while (true) {
            gta[] gtaVarArr = this.V;
            if (i < gtaVarArr.length) {
                int childCount = gtaVarArr[i].h.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = gtaVarArr[i].h.getChildAt(i3);
                    if (childAt instanceof jqa) {
                        ((jqa) childAt).b(false, z);
                    } else if (childAt instanceof nua) {
                        ((nua) childAt).j(false, z);
                    } else if (childAt instanceof mqa) {
                        ((mqa) childAt).f(false, z);
                    } else if (childAt instanceof fqa) {
                        ((fqa) childAt).e(false, z);
                    } else if (childAt instanceof jz2) {
                        ((jz2) childAt).c(false, z);
                    } else if (childAt instanceof ii3) {
                        ((ii3) childAt).b0(false, z);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final String P(boolean z) {
        int i;
        int i3;
        TLRPC.MessageMedia messageMedia;
        lra lraVar;
        if (!o0()) {
            return wi6.M0(2131752992, null);
        }
        if (z && (lraVar = this.K) != null) {
            return lraVar.getBotPreviewsSubtitle();
        }
        tsa tsaVar = this.P;
        if (tsaVar != null && tsaVar.s != null) {
            i = 0;
            i3 = 0;
            for (int i4 = 0; i4 < tsaVar.s.i.size(); i4++) {
                fc7 fc7Var = (fc7) tsaVar.s.i.get(i4);
                TL_stories.StoryItem storyItem = fc7Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (fc7.U4(messageMedia.document)) {
                        i3++;
                    } else if (fc7Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        } else {
            i = 0;
            i3 = 0;
        }
        if (i == 0 && i3 == 0) {
            return wi6.M0(2131752992, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(wi6.G(i, "Images", new Object[0]));
        }
        if (i3 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(wi6.G(i3, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public final void P1(float f) {
        t7 t7Var = this.a0;
        if (t7Var == null) {
            return;
        }
        gta[] gtaVarArr = this.V;
        gta gtaVar = gtaVarArr[1];
        float f3 = 0.0f;
        if (gtaVar != null && gtaVar.y == 11) {
            f3 = 0.0f + f;
        }
        int i = 0;
        gta gtaVar2 = gtaVarArr[0];
        if (gtaVar2 != null && gtaVar2.y == 11) {
            f3 += 1.0f - f;
        }
        t7Var.setAlpha(f3);
        float f4 = (0.15f * f3) + 0.85f;
        t7Var.setScaleX(f4);
        t7Var.setScaleY(f4);
        if (f3 <= 0.01f) {
            i = 8;
        }
        t7Var.setVisibility(i);
    }

    public final gta Q(int i) {
        int i3 = 0;
        while (true) {
            gta[] gtaVarArr = this.V;
            if (i3 < gtaVarArr.length) {
                gta gtaVar = gtaVarArr[i3];
                if (gtaVar != null && gtaVar.y == i) {
                    return gtaVar;
                }
                i3++;
            } else {
                return null;
            }
        }
    }

    public final void Q1() {
        float f;
        float f3;
        t7 t7Var = this.a0;
        if (t7Var == null) {
            return;
        }
        boolean z = true;
        gta gtaVar = this.V[1];
        if (gtaVar == null || gtaVar.y != 11) {
            z = false;
        }
        if (z) {
            t7Var.setVisibility(0);
        }
        ViewPropertyAnimator animate = t7Var.animate();
        float f4 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator alpha = animate.alpha(f);
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.85f;
        }
        ViewPropertyAnimator scaleX = alpha.scaleX(f3);
        if (!z) {
            f4 = 0.85f;
        }
        scaleX.scaleY(f4).withEndAction(new ara(this, z, (byte) 0)).setDuration(420L).setInterpolator(a73.h).start();
    }

    public final void R0() {
        rhb rhbVar;
        rhb rhbVar2;
        this.t1.a();
        tsa tsaVar = this.P;
        if (tsaVar != null && (rhbVar2 = tsaVar.s) != null && rhbVar2 != null) {
            rhbVar2.z(tsaVar.w);
        }
        vsa vsaVar = this.Q;
        if (vsaVar != null && (rhbVar = vsaVar.s) != null && rhbVar != null) {
            rhbVar.z(vsaVar.w);
        }
        for (jua juaVar : this.Y1.values()) {
            iua iuaVar = juaVar.c;
            rhb rhbVar3 = iuaVar.s;
            if (rhbVar3 != null && rhbVar3 != null) {
                rhbVar3.z(iuaVar.w);
            }
        }
    }

    public final void R1() {
        boolean z;
        int i;
        rhb rhbVar;
        boolean o0 = o0();
        t7 t7Var = this.k0;
        t7 t7Var2 = this.j0;
        int i3 = 8;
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
            int i4 = 0;
            while (true) {
                SparseArray[] sparseArrayArr = this.P0;
                if (i4 < sparseArrayArr[0].size()) {
                    fc7 fc7Var = (fc7) sparseArrayArr[0].valueAt(i4);
                    tsa tsaVar = this.P;
                    if (tsaVar != null && (rhbVar = tsaVar.s) != null && !rhbVar.m(fc7Var.i1())) {
                        z = true;
                        break;
                    }
                    i4++;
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
                    i3 = 0;
                }
                t7Var.setVisibility(i3);
            }
        } else if (z0(getClosestTab())) {
            if (t7Var2 != null) {
                t7Var2.setVisibility(8);
            }
            if (t7Var != null) {
                t7Var.setVisibility(8);
            }
        }
    }

    public final int S(int i, int i3, boolean z) {
        int i4;
        int i5 = 1;
        if (!z) {
            i4 = 1;
        } else {
            i4 = -1;
        }
        int i6 = i3 + i4;
        if (i6 > 6) {
            if (!z) {
                i6 = 9;
            } else {
                i6 = 6;
            }
        }
        return Utilities.j(i6, 9, (this.a1 && i == 1) ? 2 : 2);
    }

    public final void S0(int i, View view, fc7 fc7Var, int i3) {
        TLRPC.WebPage webPage;
        String str;
        char c;
        int i4;
        int i5;
        boolean z;
        if (fc7Var != null && !s0()) {
            pra praVar = this.M;
            if (praVar == null || !praVar.f) {
                int i6 = 0;
                boolean z2 = false;
                boolean z3 = false;
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                i6 = 0;
                String str2 = null;
                rhb rhbVar = null;
                if (this.o1) {
                    int i7 = 8;
                    if (i3 != 8 || p()) {
                        if (fc7.E0(fc7Var.k) == this.Z0) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        SparseArray[] sparseArrayArr = this.P0;
                        if (sparseArrayArr[c].indexOfKey(fc7Var.i1()) >= 0) {
                            sparseArrayArr[c].remove(fc7Var.i1());
                            if (!fc7Var.s(null, false)) {
                                this.Q0--;
                            }
                        } else {
                            if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                                sparseArrayArr[c].put(fc7Var.i1(), fc7Var);
                                if (!fc7Var.s(null, false)) {
                                    this.Q0++;
                                }
                            } else {
                                return;
                            }
                        }
                        P0(sparseArrayArr[0]);
                        if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                            r1(false);
                        } else {
                            p1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                            if (this.Q0 == 0) {
                                i4 = 0;
                            } else {
                                i4 = 8;
                            }
                            this.W.setVisibility(i4);
                            t7 t7Var = this.i0;
                            if (t7Var != null) {
                                if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14 && sparseArrayArr[0].size() == 1) {
                                    i5 = 0;
                                } else {
                                    i5 = 8;
                                }
                                t7Var.setVisibility(i5);
                            }
                            t7 t7Var2 = this.h0;
                            if (t7Var2 != null) {
                                if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                                    i7 = 0;
                                }
                                t7Var2.setVisibility(i7);
                            }
                            R1();
                        }
                        this.R0 = false;
                        if (view instanceof jqa) {
                            jqa jqaVar = (jqa) view;
                            if (sparseArrayArr[c].indexOfKey(fc7Var.i1()) >= 0) {
                                z2 = true;
                            }
                            jqaVar.b(z2, true);
                        } else if (view instanceof oua) {
                            oua ouaVar = (oua) view;
                            if (sparseArrayArr[c].indexOfKey(fc7Var.i1()) >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ouaVar.b(0, z, true);
                        } else if (view instanceof mqa) {
                            mqa mqaVar = (mqa) view;
                            if (sparseArrayArr[c].indexOfKey(fc7Var.i1()) >= 0) {
                                z3 = true;
                            }
                            mqaVar.f(z3, true);
                        } else if (view instanceof fqa) {
                            fqa fqaVar = (fqa) view;
                            if (sparseArrayArr[c].indexOfKey(fc7Var.i1()) >= 0) {
                                z4 = true;
                            }
                            fqaVar.e(z4, true);
                        } else if (view instanceof jz2) {
                            jz2 jz2Var = (jz2) view;
                            if (sparseArrayArr[c].indexOfKey(fc7Var.i1()) >= 0) {
                                z5 = true;
                            }
                            jz2Var.c(z5, true);
                        } else if (view instanceof nua) {
                            nua nuaVar = (nua) view;
                            if (sparseArrayArr[c].indexOfKey(fc7Var.i1()) >= 0) {
                                z6 = true;
                            }
                            nuaVar.j(z6, true);
                        }
                    } else {
                        return;
                    }
                } else {
                    wra wraVar = this.d1;
                    zta[] ztaVarArr = this.f1;
                    e eVar = this.h1;
                    if (i3 == 0) {
                        zta ztaVar = ztaVarArr[i3];
                        int i8 = i - ztaVar.m;
                        if (i8 >= 0 && i8 < ztaVar.a.size()) {
                            PhotoViewer.s0().U1(null, eVar, null);
                            PhotoViewer.s0().o1(ztaVarArr[i3].a, i8, this.Z0, this.S0, this.d, wraVar);
                        }
                    } else if (i3 != 2 && i3 != 4) {
                        if (i3 == 5) {
                            PhotoViewer.s0().U1(null, eVar, null);
                            int indexOf = ztaVarArr[i3].a.indexOf(fc7Var);
                            if (indexOf < 0) {
                                PhotoViewer.s0().o1(ho4.t(fc7Var), 0, 0L, 0L, 0L, wraVar);
                            } else {
                                PhotoViewer.s0().o1(ztaVarArr[i3].a, indexOf, this.Z0, this.S0, this.d, wraVar);
                            }
                        } else if (i3 == 1) {
                            if (view instanceof jqa) {
                                jqa jqaVar2 = (jqa) view;
                                TLRPC.Document I0 = fc7Var.I0();
                                if (jqaVar2.H) {
                                    if (fc7Var.x()) {
                                        PhotoViewer.s0().U1(null, eVar, null);
                                        int indexOf2 = ztaVarArr[i3].a.indexOf(fc7Var);
                                        if (indexOf2 < 0) {
                                            PhotoViewer.s0().o1(ho4.t(fc7Var), 0, 0L, 0L, 0L, wraVar);
                                            return;
                                        }
                                        PhotoViewer.s0().o1(ztaVarArr[i3].a, indexOf2, this.Z0, this.S0, this.d, wraVar);
                                        return;
                                    }
                                    bm.u2(fc7Var, eVar.getParentActivity(), eVar);
                                } else if (!jqaVar2.G) {
                                    fc7 message = jqaVar2.getMessage();
                                    message.P = true;
                                    eVar.getFileLoader().a0(I0, message, 0, 0);
                                    jqaVar2.f(true);
                                } else {
                                    eVar.getFileLoader().g(I0);
                                    jqaVar2.f(true);
                                }
                            }
                        } else if (i3 == 3) {
                            try {
                                if (fc7.r1(fc7Var.k) != null) {
                                    webPage = fc7.r1(fc7Var.k).webpage;
                                } else {
                                    webPage = null;
                                }
                                if (webPage != null && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                                    if (webPage.cached_page != null) {
                                        LaunchActivity launchActivity = LaunchActivity.L1;
                                        if (launchActivity == null || launchActivity.P() == null || LaunchActivity.L1.P().k(fc7Var) == null) {
                                            eVar.createArticleViewer(false).L(fc7Var, null, null, null);
                                            return;
                                        }
                                        return;
                                    }
                                    String str3 = webPage.embed_url;
                                    if (str3 != null && str3.length() != 0) {
                                        ly3.E0(eVar, fc7Var, this.d1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                        return;
                                    }
                                    str = webPage.url;
                                } else {
                                    str = null;
                                }
                                if (str == null) {
                                    ArrayList arrayList = ((mqa) view).F;
                                    if (arrayList.size() > 0) {
                                        str2 = ((CharSequence) arrayList.get(0)).toString();
                                    }
                                    str = str2;
                                }
                                if (str != null) {
                                    e1(str);
                                }
                            } catch (Exception e) {
                                zf4.g(e, true);
                            }
                        } else if (m0(i3)) {
                            hua B1 = B1(i3);
                            if (B1 != null) {
                                rhbVar = B1.s;
                            }
                            if (rhbVar != null) {
                                qob orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                                Context context = getContext();
                                int i1 = fc7Var.i1();
                                gib a = gib.a(this.V[0].h);
                                a.e = new eea(rhbVar, (byte) 2);
                                if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                                    i6 = bm.M(68.0f);
                                }
                                a.s += i6;
                                orCreateStoryViewer.G(context, i1, rhbVar, a);
                            } else {
                                return;
                            }
                        }
                    } else if (view instanceof fqa) {
                        ((fqa) view).a();
                    }
                }
                I1();
            }
        }
    }

    public void S1(boolean r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kua.S1(boolean):void");
    }

    public final int T(boolean z) {
        int i;
        int i3 = this.L1 + this.R1;
        if (z) {
            i = bm.M(52.0f);
        } else {
            i = 0;
        }
        return i3 + i;
    }

    public final boolean T0(fc7 fc7Var, View view, int i, boolean z) {
        pra praVar;
        char c;
        int i3;
        int i4;
        final TL_stories.StoryItem storyItem;
        tsa tsaVar;
        rhb rhbVar;
        if (!this.o1) {
            e eVar = this.h1;
            if (eVar.getParentActivity() != null && fc7Var != null && ((praVar = this.M) == null || !praVar.f)) {
                bm.x1(eVar.getParentActivity().getCurrentFocus());
                long j = this.Z0;
                int i5 = 8;
                if (z && ((z0(getClosestTab()) || getClosestTab() == 8) && !this.o1)) {
                    if (view instanceof nua) {
                        nua nuaVar = (nua) view;
                        nuaVar.k(nuaVar.r, nuaVar.n, true);
                    }
                    TL_stories.StoryItem storyItem2 = fc7Var.l;
                    if (storyItem2 != null) {
                        HashSet hashSet = new HashSet();
                        ArrayList<Integer> arrayList = storyItem2.albums;
                        if (arrayList != null) {
                            hashSet.addAll(arrayList);
                        }
                        boolean z0 = z0(getClosestTab());
                        g16 L = g16.L(eVar, view);
                        g16 M = L.M();
                        M.b(2131231248, wi6.M0(2131753742, null), new mo1(L, (byte) 0), false);
                        M.k();
                        g16.e(M, getStoriesController().A(j, true), hashSet, true, new dra(this, storyItem2, L, (byte) 0), new pv0(this, hashSet, storyItem2, L, (byte) 22));
                        L.b(2131231777, wi6.M0(2131744286, null), new j20(L, M, (byte) 12), false);
                        L.k();
                        L.b(2131232371, wi6.M0(2131744270, null), new aqa(this, fc7Var, view, i, (byte) 2), false);
                        if (z0) {
                            int y1 = y1(getClosestTab());
                            String v = getStoriesController().v(y1, j);
                            L.b(2131232812, wi6.M0(2131744271, null), new uqa(this, y1, (byte) 4), false);
                            storyItem = storyItem2;
                            L.b(2131232343, wi6.M0(2131744272, null), new aqa(this, y1, storyItem, v, (byte) 3), false);
                        } else {
                            storyItem = storyItem2;
                            if (getClosestTab() == 8 && (tsaVar = this.P) != null && (rhbVar = tsaVar.s) != null) {
                                if (rhbVar.m(storyItem.id)) {
                                    L.b(2131231007, wi6.M0(2131744268, null), new Runnable(this) {
                                        public final kua b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            kua kuaVar = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kuaVar.r1, kuaVar.getContext());
                                                    String M0 = wi6.M0(2131751443, null);
                                                    de deVar = alertDialog$Builder.a;
                                                    deVar.S = M0;
                                                    deVar.U = wi6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(wi6.M0(2131751554, null), new hra(kuaVar, storyItem3));
                                                    alertDialog$Builder.g(wi6.M0(2131752564, null), new ila((byte) 6));
                                                    deVar.show();
                                                    deVar.i();
                                                    return;
                                                case 1:
                                                    kuaVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    kuaVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    kuaVar.I0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                } else {
                                    L.b(2131231003, wi6.M0(2131744273, null), new Runnable(this) {
                                        public final kua b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            kua kuaVar = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kuaVar.r1, kuaVar.getContext());
                                                    String M0 = wi6.M0(2131751443, null);
                                                    de deVar = alertDialog$Builder.a;
                                                    deVar.S = M0;
                                                    deVar.U = wi6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(wi6.M0(2131751554, null), new hra(kuaVar, storyItem3));
                                                    alertDialog$Builder.g(wi6.M0(2131752564, null), new ila((byte) 6));
                                                    deVar.show();
                                                    deVar.i();
                                                    return;
                                                case 1:
                                                    kuaVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    kuaVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    kuaVar.I0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                }
                            }
                            L.b(2131232065, wi6.M0(2131744278, null), new Runnable(this) {
                                public final kua b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stories.StoryItem storyItem3 = storyItem;
                                    kua kuaVar = this.b;
                                    switch (b) {
                                        case 0:
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kuaVar.r1, kuaVar.getContext());
                                            String M0 = wi6.M0(2131751443, null);
                                            de deVar = alertDialog$Builder.a;
                                            deVar.S = M0;
                                            deVar.U = wi6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                            alertDialog$Builder.j(wi6.M0(2131751554, null), new hra(kuaVar, storyItem3));
                                            alertDialog$Builder.g(wi6.M0(2131752564, null), new ila((byte) 6));
                                            deVar.show();
                                            deVar.i();
                                            return;
                                        case 1:
                                            kuaVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                            return;
                                        case 2:
                                            kuaVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                            return;
                                        default:
                                            kuaVar.I0(storyItem3);
                                            return;
                                    }
                                }
                            }, false);
                        }
                        L.b(2131232122, wi6.M0(2131751554, null), new Runnable(this) {
                            public final kua b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r3;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                kua kuaVar = this.b;
                                switch (b) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kuaVar.r1, kuaVar.getContext());
                                        String M0 = wi6.M0(2131751443, null);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.S = M0;
                                        deVar.U = wi6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(wi6.M0(2131751554, null), new hra(kuaVar, storyItem3));
                                        alertDialog$Builder.g(wi6.M0(2131752564, null), new ila((byte) 6));
                                        deVar.show();
                                        deVar.i();
                                        return;
                                    case 1:
                                        kuaVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        return;
                                    case 2:
                                        kuaVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        return;
                                    default:
                                        kuaVar.I0(storyItem3);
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
                    if (fc7.E0(fc7Var.k) == j) {
                        c = 0;
                    } else {
                        c = 1;
                    }
                    SparseArray[] sparseArrayArr = this.P0;
                    sparseArrayArr[c].put(fc7Var.i1(), fc7Var);
                    if (!fc7Var.s(null, false)) {
                        this.Q0++;
                    }
                    if (this.Q0 == 0) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                    this.W.setVisibility(i3);
                    t7 t7Var = this.i0;
                    if (t7Var != null) {
                        if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                            i4 = 0;
                        } else {
                            i4 = 8;
                        }
                        t7Var.setVisibility(i4);
                    }
                    t7 t7Var2 = this.h0;
                    if (t7Var2 != null) {
                        if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                            i5 = 0;
                        }
                        t7Var2.setVisibility(i5);
                    }
                    p1(1, false);
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    int i6 = 0;
                    while (true) {
                        ArrayList arrayList3 = this.B0;
                        if (i6 >= arrayList3.size()) {
                            break;
                        }
                        View view2 = (View) arrayList3.get(i6);
                        bm.y(view2);
                        arrayList2.add(ObjectAnimator.ofFloat(view2, View.SCALE_Y, 0.1f, 1.0f));
                        i6++;
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    this.R0 = false;
                    if (view instanceof jqa) {
                        ((jqa) view).b(true, true);
                    } else if (view instanceof oua) {
                        ((oua) view).b(i, true, true);
                    } else if (view instanceof mqa) {
                        ((mqa) view).f(true, true);
                    } else if (view instanceof fqa) {
                        ((fqa) view).e(true, true);
                    } else if (view instanceof jz2) {
                        ((jz2) view).c(true, true);
                    } else if (view instanceof nua) {
                        ((nua) view).j(true, true);
                    }
                    if (!this.o1) {
                        r1(true);
                    }
                    P0(sparseArrayArr[0]);
                    I1();
                    return true;
                }
            }
        }
        return false;
    }

    public final void T1(int i, int i3) {
        float height;
        gta gtaVar = this.V[0];
        if (r0(gtaVar)) {
            pc5 pc5Var = gtaVar.L;
            oc5 oc5Var = pc5Var.b;
            bi9 bi9Var = pc5Var.a;
            if (pc5Var.e == 0 && pc5Var.c.g(i3) >= 0 && bi9Var.getWidth() > 0 && bi9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(bi9Var.getHeight(), oc5Var.T()));
                float height2 = bi9Var.getHeight() - bi9Var.getPaddingBottom();
                float width = bi9Var.getWidth() / 2.0f;
                if (height2 > max) {
                    height = (max + height2) / 2.0f;
                } else {
                    height = bi9Var.getHeight() / 2.0f;
                }
                if (oc5Var.B(height)) {
                    qc5 qc5Var = pc5Var.d;
                    if (qc5Var.e == 2) {
                        qc5Var.e = (byte) 3;
                        qc5Var.g = -1;
                        qc5Var.f = -1;
                    }
                    if (pc5Var.b(width, height)) {
                        pc5Var.l(i3);
                        return;
                    }
                }
            }
        }
        this.c1[i] = i3;
        if (r0(gtaVar)) {
            gtaVar.s.x1(i3);
            gtaVar.h.e0();
            bm.Z3(gtaVar.h);
        }
    }

    public final int U(int i) {
        int i3;
        int Y = Y(i) + bm.M(54.0f) + this.P1 + this.Q1 + this.b2;
        int i4 = 0;
        if (i == 9) {
            i3 = bm.M(64.0f);
        } else {
            i3 = 0;
        }
        int i5 = Y + i3;
        if (i == 0 || m0(i)) {
            i4 = bm.M(2.0f);
        }
        return i5 + i4;
    }

    public boolean U0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return false;
    }

    public final Boolean U1(View view, View view2) {
        if (!s0()) {
            gta[] gtaVarArr = this.V;
            boolean z = false;
            gta gtaVar = gtaVarArr[0];
            if (gtaVar != null) {
                boolean m0 = m0(gtaVar.y);
                int[] iArr = this.c1;
                int S = S(m0 ? 1 : 0, iArr[m0 ? 1 : 0], true);
                if (view != null && S == S(m0 ? 1 : 0, S, true)) {
                    view.setEnabled(false);
                    view.animate().alpha(0.5f).start();
                }
                if (iArr[m0 ? 1 : 0] != S) {
                    if (view2 != null && !view2.isEnabled()) {
                        view2.setEnabled(true);
                        view2.animate().alpha(1.0f).start();
                    }
                    if (!m0) {
                        hqa.C(S);
                    } else if (X(gtaVarArr[0].y) >= 5 || z0(gtaVarArr[0].y)) {
                        hqa.G(S);
                    }
                    T1(m0 ? 1 : 0, S);
                }
                if (S != S(m0 ? 1 : 0, S, true)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
            return null;
        }
        return null;
    }

    public final float V(float f) {
        float f3 = 0.0f;
        if (n0()) {
            return 0.0f;
        }
        gta[] gtaVarArr = this.V;
        gta gtaVar = gtaVarArr[1];
        if (gtaVar != null && h0(gtaVar.y)) {
            f3 = 0.0f + f;
        }
        gta gtaVar2 = gtaVarArr[0];
        if (gtaVar2 != null && h0(gtaVar2.y)) {
            return (1.0f - f) + f3;
        }
        return f3;
    }

    public final void V0(float f) {
        gta gtaVar;
        int i;
        int i3;
        gta gtaVar2;
        int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        gta[] gtaVarArr = this.V;
        if (i4 != 0 || gtaVarArr[1].getVisibility() == 0) {
            if (this.X0) {
                gtaVarArr[0].setTranslationX((-f) * gtaVar2.getMeasuredWidth());
                gtaVarArr[1].setTranslationX(gtaVarArr[0].getMeasuredWidth() - (gtaVarArr[0].getMeasuredWidth() * f));
            } else {
                gtaVarArr[0].setTranslationX(gtaVar.getMeasuredWidth() * f);
                gtaVarArr[1].setTranslationX((gtaVarArr[0].getMeasuredWidth() * f) - gtaVarArr[0].getMeasuredWidth());
            }
            Z0(getTabProgress());
            float V = V(f);
            this.d0 = V;
            int i5 = 4;
            if (V != 0.0f && q() && !n0()) {
                i = 0;
            } else {
                i = 4;
            }
            this.f0.setVisibility(i);
            t7 t7Var = this.b0;
            if (t7Var != null && !q()) {
                if (y0()) {
                    i3 = 8;
                } else {
                    i3 = 4;
                }
                setSearchItemVisibility(i3);
                this.c0 = 0.0f;
            } else {
                this.c0 = W(f);
                Q1();
            }
            L1(false);
            if (i4 == 0) {
                gta gtaVar3 = gtaVarArr[0];
                gtaVarArr[0] = gtaVarArr[1];
                gtaVarArr[1] = gtaVar3;
                gtaVar3.setVisibility(8);
                if (t7Var != null && this.l0 == 2) {
                    if (y0()) {
                        i5 = 8;
                    }
                    setSearchItemVisibility(i5);
                }
                this.l0 = (byte) 0;
                v1();
            }
        }
    }

    public final Boolean V1(View view, View view2) {
        if (!s0()) {
            gta[] gtaVarArr = this.V;
            boolean z = false;
            gta gtaVar = gtaVarArr[0];
            if (gtaVar != null) {
                if (!this.a1 || !m0(gtaVar.y)) {
                    boolean m0 = m0(gtaVarArr[0].y);
                    int[] iArr = this.c1;
                    int S = S(m0 ? 1 : 0, iArr[m0 ? 1 : 0], false);
                    if (view2 != null && S == S(m0 ? 1 : 0, S, false)) {
                        view2.setEnabled(false);
                        view2.animate().alpha(0.5f).start();
                    }
                    if (iArr[m0 ? 1 : 0] != S) {
                        if (view != null && !view.isEnabled()) {
                            view.setEnabled(true);
                            view.animate().alpha(1.0f).start();
                        }
                        if (!m0) {
                            hqa.C(S);
                        } else if (X(gtaVarArr[0].y) >= 5 || z0(gtaVarArr[0].y)) {
                            hqa.G(S);
                        }
                        T1(m0 ? 1 : 0, S);
                    }
                    if (S != S(m0 ? 1 : 0, S, false)) {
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

    public final float W(float f) {
        float f3 = 0.0f;
        if (n0()) {
            return 0.0f;
        }
        gta[] gtaVarArr = this.V;
        gta gtaVar = gtaVarArr[1];
        if (gtaVar != null && v0(gtaVar.y) && gtaVarArr[1].y != 11) {
            f3 = 0.0f + f;
        }
        gta gtaVar2 = gtaVarArr[0];
        if (gtaVar2 != null && v0(gtaVar2.y) && gtaVarArr[0].y != 11) {
            return (1.0f - f) + f3;
        }
        return f3;
    }

    public final int X(int i) {
        hua B1;
        rhb rhbVar;
        if (m0(i) && (B1 = B1(i)) != null && (rhbVar = B1.s) != null) {
            return rhbVar.g();
        }
        return 0;
    }

    public final int Y(int i) {
        float f;
        pra praVar = this.M;
        if (praVar != null && (z0(i) || i == 8)) {
            f = praVar.getVisibilityFactor() * bm.M(40.0f);
        } else {
            f = 0.0f;
        }
        return (int) f;
    }

    public void Y0() {
        boolean z;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        if (!y0() && !n0()) {
            z = false;
        } else {
            z = true;
        }
        fua fuaVar = this.Q.x;
        if (fuaVar != null) {
            if (z && getClosestTab() == 9) {
                z4 = true;
            } else {
                z4 = false;
            }
            fuaVar.b(z4);
        }
        fua fuaVar2 = this.P.x;
        if (fuaVar2 != null) {
            if (z && getClosestTab() == 8) {
                z3 = true;
            } else {
                z3 = false;
            }
            fuaVar2.b(z3);
        }
        for (jua juaVar : this.Y1.values()) {
            iua iuaVar = juaVar.c;
            if (iuaVar.s != null) {
                fua fuaVar3 = iuaVar.x;
                if (z && getClosestTab() == juaVar.a) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                fuaVar3.b(z2);
            }
        }
        t7 t7Var = this.b0;
        if (t7Var != null) {
            fsa fsaVar = this.x0;
            if (fsaVar != null && fsaVar.a() && getSelectedTab() == 11) {
                i = 2131745458;
            } else {
                i = 2131745426;
            }
            t7Var.setSearchFieldHint(wi6.M0(i, null));
        }
        C();
        B(true, true);
    }

    public void Z0(float f) {
        Q0();
    }

    public final void a1(int i, long j, e eVar) {
        new gda(eVar, j, this.c1[1], new wu7(this, j, i, (byte) 2)).show();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.ui));
        hashSet.add(Integer.valueOf(p0c.X5));
        hashSet.add(Integer.valueOf(p0c.si));
        hashSet.add(Integer.valueOf(p0c.ti));
        hashSet.add(Integer.valueOf(p0c.E6));
        hashSet.add(Integer.valueOf(p0c.D6));
        hashSet.add(Integer.valueOf(p0c.t6));
        hashSet.add(Integer.valueOf(p0c.kj));
        hashSet.add(Integer.valueOf(p0c.ri));
        hashSet.add(Integer.valueOf(p0c.u6));
        hashSet.add(Integer.valueOf(p0c.D7));
        hashSet.add(Integer.valueOf(p0c.T8));
        hashSet.add(Integer.valueOf(p0c.R8));
        hashSet.add(Integer.valueOf(p0c.s6));
        hashSet.add(Integer.valueOf(p0c.g6));
        hashSet.add(Integer.valueOf(p0c.di));
        hashSet.add(Integer.valueOf(p0c.Y6));
        hashSet.add(Integer.valueOf(p0c.Z6));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.r7));
        hashSet.add(Integer.valueOf(p0c.n7));
        hashSet.add(Integer.valueOf(p0c.q7));
        hashSet.add(Integer.valueOf(p0c.Vd));
        hashSet.add(Integer.valueOf(p0c.hd));
    }

    public final float b0(int i, boolean z) {
        float width = getWidth();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            gta[] gtaVarArr = this.V;
            if (i3 >= gtaVarArr.length) {
                break;
            }
            gta gtaVar = gtaVarArr[i3];
            if (gtaVar != null) {
                int i5 = gtaVar.y;
                if ((z && i == 8 && z0(i5)) || i5 == i) {
                    i4++;
                    width = gtaVarArr[i3].getTranslationX();
                }
            }
            i3++;
        }
        if (i4 == 2) {
            return 0.0f;
        }
        return width;
    }

    public final void b1(int i, long j, e eVar) {
        dk.s0(eVar, wi6.M0(2131751554, null), bm.W2(wi6.a0(null, null, 2131744276, getStoriesController().v(i, j))), wi6.M0(2131751554, null), true, new kd2(this, j, i, (byte) 5));
    }

    public final float c0(int i, boolean z) {
        float f = 0.0f;
        int i3 = 0;
        while (true) {
            gta[] gtaVarArr = this.V;
            if (i3 < gtaVarArr.length) {
                gta gtaVar = gtaVarArr[i3];
                if (gtaVar != null) {
                    int i4 = gtaVar.y;
                    if ((z && i == 8 && z0(i4)) || i4 == i) {
                        f = (1.0f - Math.abs(gtaVarArr[i3].getTranslationX() / getWidth())) + f;
                    }
                }
                i3++;
            } else {
                return f;
            }
        }
    }

    public final void c1(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        k0c resourceProvider = eVar.getResourceProvider();
        fg fgVar = new fg(this, j, i, (byte) 6);
        Pattern pattern = dk.a;
        dk.O(context, eVar, wi6.M0(2131744263, null), wi6.M0(2131744262, null), wi6.M0(2131744261, null), v, 12, wi6.M0(2131745870, null), resourceProvider, fgVar);
    }

    public final int d0(int i) {
        k0c k0cVar = this.r1;
        if (k0cVar != null) {
            return k0cVar.h(i);
        }
        return p0c.v0(null, i, false);
    }

    public final void d1(int i, boolean z) {
        gta[] gtaVarArr = this.V;
        if (gtaVarArr[0].y == i) {
            return;
        }
        gta gtaVar = gtaVarArr[1];
        gtaVar.y = i;
        gtaVar.setVisibility(0);
        j0();
        D1(true);
        this.X0 = z;
        Y0();
        m(!v0(i));
        L1(true);
    }

    @Override
    public final void didReceivedNotification(int r43, int r44, java.lang.Object... r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kua.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        hsa hsaVar = this.w0;
        if (hsaVar != null) {
            canvas.save();
            canvas.translate(hsaVar.getX(), hsaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        esa esaVar = this.F0;
        if (esaVar != null) {
            int i = esaVar.U;
            if ((i == 3 || i == 1) && this.D0 == null) {
                canvas.save();
                canvas.translate(esaVar.getX(), esaVar.getY());
                esaVar.setDrawOverlay(true);
                esaVar.draw(canvas);
                esaVar.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.O1 && (view instanceof gta) && this.S1 < this.Q1) {
            canvas.save();
            canvas.clipRect(0, -this.S1, getWidth(), getHeight() + this.R1);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        } else if (view == this.F0 && this.D0 == null) {
            canvas.save();
            gta[] gtaVarArr = this.V;
            float top = gtaVarArr[0].getTop();
            pra praVar = this.M;
            if (praVar != null && ((i = gtaVarArr[0].y) == 8 || z0(i))) {
                top -= praVar.getVisualHeight();
            }
            canvas.clipRect(0.0f, top, view.getMeasuredWidth(), view.getMeasuredHeight() + top + bm.M(12.0f));
            boolean drawChild2 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild2;
        } else {
            return super.drawChild(canvas, view, j);
        }
    }

    public final void e1(String str) {
        boolean H3 = bm.H3(str);
        e eVar = this.h1;
        if (H3) {
            dk.n0(eVar, str, true, true);
        } else {
            s11.u(eVar.getParentActivity(), str);
        }
    }

    public final void f(View view) {
        gta[] gtaVarArr = this.V;
        addView(view, Math.max(indexOfChild(gtaVarArr[0]), indexOfChild(gtaVarArr[1])) + 1, o6f.e(-1, 0, 48));
        view.getLayoutParams().height = 0;
    }

    public final boolean f0() {
        if (this.h1.getConnectionsManager().getConnectionState() == 3) {
            return true;
        }
        return false;
    }

    public int f1() {
        return -1;
    }

    public final SpannableStringBuilder g() {
        if (this.K1 == null) {
            this.K1 = new SpannableStringBuilder();
            boolean o0 = o0();
            SpannableStringBuilder spannableStringBuilder = this.K1;
            if (o0) {
                spannableStringBuilder.append((CharSequence) wi6.M0(2131746294, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.K1.setSpan(new gp2(2131231151, 0), 0, 1, 33);
                this.K1.append((CharSequence) "  ").append((CharSequence) wi6.M0(2131744290, null));
            }
        }
        return this.K1;
    }

    public final boolean g0() {
        SparseArray[] sparseArrayArr;
        fc7 fc7Var;
        TLRPC.Message message;
        boolean z = false;
        for (int i = 1; i >= 0; i--) {
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            while (true) {
                sparseArrayArr = this.P0;
                if (i3 >= sparseArrayArr[i].size()) {
                    break;
                }
                arrayList.add(Integer.valueOf(sparseArrayArr[i].keyAt(i3)));
                i3++;
            }
            int size = arrayList.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    break;
                }
                Object obj = arrayList.get(i4);
                i4++;
                Integer num = (Integer) obj;
                if (num.intValue() > 0 && (fc7Var = (fc7) sparseArrayArr[i].get(num.intValue())) != null && (message = fc7Var.k) != null && message.noforwards) {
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

    public final void g1(ArrayList arrayList, boolean z) {
        boolean z2;
        boolean z3;
        tsa tsaVar = this.P;
        if (tsaVar != null && tsaVar.s != null) {
            e eVar = this.h1;
            if (z && arrayList.size() > eVar.getMessagesController().n4.E2.f()) {
                o40.w(wi6.G(eVar.getMessagesController().n4.E2.f(), "StoriesPinLimit", new Object[0]), j41.b0(eVar), 2131623982, 36);
                return;
            }
            rhb rhbVar = tsaVar.s;
            int i = rhbVar.c;
            ArrayList arrayList2 = rhbVar.g;
            ArrayList arrayList3 = new ArrayList(arrayList2);
            boolean z4 = true;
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
            if (arrayList3.size() > pk7.u1(i).n4.E2.f()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                if (arrayList2.size() != arrayList3.size()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList2.size()) {
                            break;
                        } else if (arrayList2.get(i3) != arrayList3.get(i3)) {
                            z3 = true;
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
                if (z3) {
                    arrayList2.clear();
                    arrayList2.addAll(arrayList3);
                    rhbVar.d(true);
                    TLMethod_stories_togglePinnedToTop tLMethod_stories_togglePinnedToTop = new TLMethod_stories_togglePinnedToTop();
                    tLMethod_stories_togglePinnedToTop.id.addAll(arrayList2);
                    tLMethod_stories_togglePinnedToTop.peer = pk7.u1(i).l1(rhbVar.d);
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_stories_togglePinnedToTop, new eh2((byte) 11));
                }
                z4 = z2;
            }
            if (z4) {
                o40.w(wi6.G(eVar.getMessagesController().n4.E2.f(), "StoriesPinLimit", new Object[0]), j41.b0(eVar), 2131623982, 36);
            } else if (z) {
                j41.b0(eVar).I(2131624057, bm.W2(wi6.G(arrayList.size(), "StoriesPinned", new Object[0])), wi6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
            } else {
                o40.w(wi6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), j41.b0(eVar), 2131624063, 36);
            }
        }
    }

    public SparseArray<fc7> getActionModeSelected() {
        return this.P0[0];
    }

    public float getBottomButtonStoriesVisibility() {
        gta gtaVar;
        gta gtaVar2;
        boolean z;
        boolean z2;
        rhb rhbVar;
        rhb rhbVar2;
        float f = 1.0f;
        gta[] gtaVarArr = this.V;
        if (gtaVarArr != null && (gtaVar = gtaVarArr[0]) != null && (gtaVar2 = gtaVarArr[1]) != null && gtaVar.r != null && gtaVar2.r != null) {
            int i = gtaVar.y;
            int i3 = gtaVar2.y;
            if (!z0(i) && i != 8) {
                z = false;
            } else {
                z = true;
            }
            if (!z0(i3) && i3 != 8) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z || z2) {
                float visibilityFactor = 1.0f - gtaVarArr[0].r.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - gtaVarArr[1].r.getVisibilityFactor();
                hua B1 = B1(gtaVarArr[0].y);
                if (i == 8 || (B1 != null && (rhbVar2 = B1.s) != null && rhbVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                hua B12 = B1(i3);
                if (i3 != 8 && (B12 == null || (rhbVar = B12.s) == null || rhbVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z2) {
                    f = visibilityFactor;
                }
                return bm.V1(visibilityFactor, f, Math.abs(gtaVarArr[0].getTranslationX() / gtaVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        gta[] gtaVarArr = this.V;
        gta gtaVar = gtaVarArr[1];
        if (gtaVar != null && gtaVar.getVisibility() == 0) {
            if (this.W0 && !this.Y0) {
                return gtaVarArr[1].y;
            }
            if (Math.abs(gtaVarArr[1].getTranslationX()) < gtaVarArr[1].getMeasuredWidth() / 2.0f) {
                return gtaVarArr[1].y;
            }
        }
        return getSelectedTab();
    }

    public bi9 getCurrentListView() {
        rsa rsaVar;
        gta gtaVar = this.V[0];
        int i = gtaVar.y;
        if (i == 13) {
            return this.K.getCurrentListView();
        }
        if (i == 14) {
            return this.L.getCurrentListView();
        }
        if (i == 12 && (rsaVar = this.J) != null) {
            return rsaVar.a.B0;
        }
        return gtaVar.h;
    }

    public int getInitialTab() {
        return 0;
    }

    public int getPhotosVideosTypeFilter() {
        return this.f1[0].q;
    }

    public TextView getSaveItem() {
        return this.e0;
    }

    public t7 getSearchItem() {
        return this.b0;
    }

    public fd9 getSearchOptionsItem() {
        return this.g0;
    }

    public int getSectionContentAboveTop() {
        if (this.O1) {
            return Math.min(this.S1, this.Q1);
        }
        return 0;
    }

    public int getSelectedTab() {
        int currentTabId = this.w0.getCurrentTabId();
        pra praVar = this.M;
        if (praVar != null && currentTabId == 8) {
            int currentAlbumId = praVar.getCurrentAlbumId();
            if (currentAlbumId == 0) {
                return 8;
            }
            if (currentAlbumId > 0) {
                return z1(currentAlbumId).a;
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
            gta[] gtaVarArr = this.V;
            if (i < gtaVarArr.length) {
                gta gtaVar = gtaVarArr[i];
                if (gtaVar != null) {
                    f = ((1.0f - Math.abs(gtaVar.getTranslationX() / getWidth())) * gtaVar.y) + f;
                }
                i++;
            } else {
                return f;
            }
        }
    }

    public ArrayList<t1c> getThemeDescriptions() {
        ArrayList<t1c> arrayList = new ArrayList<>();
        arrayList.add(new t1c(this.o0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.t6));
        int i = p0c.t8;
        arrayList.add(new t1c(this.W, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        t7 t7Var = this.i0;
        if (t7Var != null) {
            arrayList.add(new t1c(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        }
        t7 t7Var2 = this.h0;
        if (t7Var2 != null) {
            arrayList.add(new t1c(t7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        }
        Drawable[] drawableArr = {this.r0};
        int i3 = p0c.s8;
        ImageView imageView = this.q0;
        arrayList.add(new t1c(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (s1c) null, i3));
        arrayList.add(new t1c(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.p0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.X5));
        arrayList.add(new t1c(this.w0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (s1c) null, p0c.pi));
        hsa hsaVar = this.w0;
        arrayList.add(new t1c(hsaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.oi));
        arrayList.add(new t1c(hsaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.ni));
        arrayList.add(new t1c(hsaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.qi));
        esa esaVar = this.F0;
        if (esaVar != null) {
            arrayList.add(new t1c(esaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (s1c) null, p0c.p7));
            arrayList.add(new t1c(esaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (s1c) null, p0c.o7));
            arrayList.add(new t1c(esaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (s1c) null, p0c.s7));
            arrayList.add(new t1c(esaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (s1c) null, p0c.u7));
        }
        final int i4 = 0;
        while (true) {
            gta[] gtaVarArr = this.V;
            if (i4 < gtaVarArr.length) {
                s1c s1cVar = new s1c() {
                    @Override
                    public final void b() {
                        gta[] gtaVarArr2 = kua.this.V;
                        int i5 = i4;
                        tra traVar = gtaVarArr2[i5].h;
                        if (traVar != null) {
                            int childCount = traVar.getChildCount();
                            for (int i6 = 0; i6 < childCount; i6++) {
                                View childAt = gtaVarArr2[i5].h.getChildAt(i6);
                                if (childAt instanceof oua) {
                                    oua ouaVar = (oua) childAt;
                                    for (int i7 = 0; i7 < 6; i7++) {
                                        ouaVar.a[i7].e.invalidate();
                                    }
                                } else if (childAt instanceof d69) {
                                    ((d69) childAt).z(0);
                                } else if (childAt instanceof wnc) {
                                    ((wnc) childAt).i(0);
                                }
                            }
                        }
                    }

                    @Override
                    public final void a(float f) {
                    }
                };
                arrayList.add(new t1c(gtaVarArr[i4].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.m8));
                arrayList.add(new t1c(gtaVarArr[i4].h, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.c6));
                arrayList.add(new t1c(gtaVarArr[i4].r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.W6));
                int i5 = p0c.b6;
                arrayList.add(new t1c(gtaVarArr[i4].h, 0, new Class[]{bi6.class}, new String[]{"progressBar"}, (Drawable[]) null, (s1c) null, i5));
                arrayList.add(new t1c(gtaVarArr[i4].h, 0, new Class[]{wnc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, s1cVar, p0c.h6));
                arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s1cVar, p0c.I7));
                arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s1cVar, p0c.J7));
                arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s1cVar, p0c.K7));
                arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s1cVar, p0c.L7));
                arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s1cVar, p0c.M7));
                arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s1cVar, p0c.N7));
                arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s1cVar, p0c.O7));
                int i6 = p0c.c7;
                arrayList.add(new t1c(gtaVarArr[i4].h, 8192, new Class[]{jqa.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i6));
                int i7 = p0c.e7;
                arrayList.add(new t1c(gtaVarArr[i4].h, 16384, new Class[]{jqa.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i7));
                arrayList.add(new t1c(gtaVarArr[i4].h, 8, new Class[]{jqa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (s1c) null, p0c.ij));
                arrayList.add(new t1c(gtaVarArr[i4].h, 0, new Class[]{bi6.class}, new String[]{"progressBar"}, (Drawable[]) null, (s1c) null, i5));
                arrayList.add(new t1c(gtaVarArr[i4].h, 8192, new Class[]{fqa.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i6));
                arrayList.add(new t1c(gtaVarArr[i4].h, 16384, new Class[]{fqa.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i7));
                arrayList.add(new t1c(gtaVarArr[i4].h, 8192, new Class[]{mqa.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i6));
                arrayList.add(new t1c(gtaVarArr[i4].h, 16384, new Class[]{mqa.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i7));
                arrayList.add(new t1c(gtaVarArr[i4].h, 8192, new Class[]{oua.class}, (Paint) null, (Drawable[]) null, s1cVar, i6));
                arrayList.add(new t1c(gtaVarArr[i4].h, 16384, new Class[]{oua.class}, (Paint) null, (Drawable[]) null, s1cVar, i7));
                arrayList.add(new t1c(gtaVarArr[i4].h, 0, new Class[]{jz2.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (s1c) null, p0c.ui));
                arrayList.add(new t1c(gtaVarArr[i4].h, 8192, new Class[]{jz2.class}, (Paint) null, (Drawable[]) null, s1cVar, i6));
                arrayList.add(new t1c(gtaVarArr[i4].h, 16384, new Class[]{jz2.class}, (Paint) null, (Drawable[]) null, s1cVar, i7));
                arrayList.add(new t1c(gtaVarArr[i4].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.m0}, (s1c) null, p0c.V6));
                arrayList.add(new t1c(gtaVarArr[i4].r.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.A6));
                arrayList.add(new t1c(gtaVarArr[i4].r.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.s6));
                i4++;
            } else {
                return arrayList;
            }
        }
    }

    public int getTopPanelShift() {
        return this.b2;
    }

    public final void h(jta jtaVar, e eVar, long j, int i) {
        String K;
        if (j > 0) {
            K = moc.p(pk7.u1(eVar.getCurrentAccount()).Z1(Long.valueOf(j)));
        } else {
            K = bf2.K(pk7.u1(eVar.getCurrentAccount()).M0(Long.valueOf(-j)), false);
        }
        if (K == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        j47.u(sb, pk7.u1(eVar.getCurrentAccount()).P2, "/", K, "/a/");
        sb.append(i);
        String sb2 = sb.toString();
        jtaVar.m2(2131231769, new za9(this, sb2, eVar, (byte) 29), wi6.M0(2131744269, null), false, true);
    }

    public final boolean h0(int i) {
        if (i != 0) {
            if (((i != 8 && !z0(i)) || !TextUtils.isEmpty(getStoriesHashtag())) && i != 9 && i != 11 && i != 13) {
                if (i != 14 || this.L == null) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final boolean h1(MotionEvent motionEvent, boolean z) {
        int i;
        gta gtaVar;
        lra lraVar;
        int i3;
        int i4;
        int closestTab = getClosestTab();
        hsa hsaVar = this.w0;
        SparseIntArray sparseIntArray = hsaVar.P;
        int i5 = hsaVar.n;
        int i6 = -1;
        if (z) {
            i = 1;
        } else {
            i = -1;
        }
        int i7 = sparseIntArray.get(i5 + i, -1);
        pra praVar = this.M;
        if (praVar != null) {
            if (!z0(closestTab) && closestTab != 8) {
                if (z0(i7) || i7 == 8) {
                    i6 = praVar.getCurrentAlbumId();
                }
            } else {
                nwc nwcVar = praVar.b;
                SparseIntArray sparseIntArray2 = nwcVar.c0;
                int i8 = nwcVar.G;
                if (z) {
                    i4 = 1;
                } else {
                    i4 = -1;
                }
                i6 = sparseIntArray2.get(i8 + i4, -1);
            }
            if (i6 == 0) {
                i7 = 8;
            } else if (i6 > 0) {
                i7 = z1(i6).a;
            }
        }
        if (i7 >= 0) {
            if (this.b0 != null && !q()) {
                if (y0()) {
                    i3 = 8;
                } else {
                    i3 = 4;
                }
                setSearchItemVisibility(i3);
                this.c0 = 0.0f;
            } else {
                this.c0 = W(0.0f);
                P1(0.0f);
            }
            if ((!this.J0 || getSelectedTab() != 11) && (!p() || !this.o1 || (getClosestTab() != 8 && !z0(getClosestTab())))) {
                gta[] gtaVarArr = this.V;
                gta gtaVar2 = gtaVarArr[0];
                if (gtaVar2 != null && gtaVar2.y == 13 && (lraVar = this.K) != null) {
                    bs0 bs0Var = lraVar.n;
                    if (!z) {
                    }
                }
                gta gtaVar3 = gtaVarArr[0];
                mra mraVar = this.L;
                if (gtaVar3 != null && gtaVar3.y == 14 && mraVar != null) {
                    bs0 bs0Var2 = mraVar.h;
                    if (!z) {
                    }
                }
                if ((!this.o1 || (gtaVar = gtaVarArr[0]) == null || gtaVar.y != 13) && ((mraVar == null || !mraVar.h()) && (praVar == null || !praVar.f))) {
                    L1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    j0();
                    this.k1 = false;
                    this.j1 = true;
                    this.l1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    hsaVar.setEnabled(false);
                    gta gtaVar4 = gtaVarArr[1];
                    gtaVar4.y = i7;
                    gtaVar4.setVisibility(0);
                    this.X0 = z;
                    D1(true);
                    if (z) {
                        gtaVarArr[1].setTranslationX(gtaVarArr[0].getMeasuredWidth());
                    } else {
                        gtaVarArr[1].setTranslationX(-gtaVarArr[0].getMeasuredWidth());
                    }
                    Z0(getTabProgress());
                    return true;
                }
            }
        }
        return false;
    }

    public final void i(jta jtaVar) {
        float f;
        final View[] viewArr = {jtaVar.m2(2131232452, new Runnable(this) {
            public final kua b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                kua kuaVar = this.b;
                switch (b) {
                    case 0:
                        kuaVar.U1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        kuaVar.V1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, wi6.M0(2131748319, null), false, false), jtaVar.m2(2131232453, new Runnable(this) {
            public final kua b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                kua kuaVar = this.b;
                switch (b) {
                    case 0:
                        kuaVar.U1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        kuaVar.V1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, wi6.M0(2131748318, null), false, false)};
        View view = viewArr[0];
        float f3 = 0.5f;
        if (view != null) {
            view.setEnabled(s());
            View view2 = viewArr[0];
            if (s()) {
                f = 1.0f;
            } else {
                f = 0.5f;
            }
            view2.setAlpha(f);
        }
        View view3 = viewArr[1];
        if (view3 != null) {
            view3.setEnabled(t());
            View view4 = viewArr[1];
            if (t()) {
                f3 = 1.0f;
            }
            view4.setAlpha(f3);
        }
    }

    public final boolean i0() {
        ArrayList arrayList;
        mra mraVar = this.L;
        if (mraVar != null && mraVar.h()) {
            return mraVar.g();
        }
        pra praVar = this.M;
        if (praVar != null && praVar.f) {
            if (!praVar.a()) {
                hua reorderingAlbumAdapter = getReorderingAlbumAdapter();
                if (reorderingAlbumAdapter != null && (arrayList = this.v1) != null && !arrayList.equals(reorderingAlbumAdapter.P())) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void j(tra traVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = traVar.getChildCount();
        po4 po4Var = null;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = traVar.getChildAt(i3);
            if (childAt instanceof po4) {
                po4Var = childAt;
            }
        }
        if (po4Var != null) {
            traVar.removeView(po4Var);
        }
        getViewTreeObserver().addOnPreDrawListener(new lsa(this, traVar, sparseBooleanArray, po4Var, i));
    }

    public final void j0() {
        bm.r(this.A0);
        im1 im1Var = this.y0;
        if (im1Var.getTag() == null) {
            return;
        }
        im1Var.setTag(null);
        AnimatorSet animatorSet = this.z0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.z0 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.z0 = animatorSet2;
        animatorSet2.setDuration(180L);
        this.z0.playTogether(ObjectAnimator.ofFloat(im1Var, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(im1Var, View.TRANSLATION_Y, (-bm.M(48.0f)) + this.C0));
        this.z0.setInterpolator(a73.g);
        this.z0.addListener(new jsa(this, (byte) 0));
        this.z0.start();
    }

    public final void j1(gi9 gi9Var) {
        if (gi9Var instanceof eua) {
            ArrayList arrayList = this.s0;
            ArrayList arrayList2 = this.t0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
        } else if (gi9Var == this.x) {
            ArrayList arrayList3 = this.u0;
            ArrayList arrayList4 = this.v0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
        } else {
            tta ttaVar = this.y;
            if (gi9Var == ttaVar) {
                ttaVar.r = null;
            }
        }
    }

    @Override
    public final void k(ii3 ii3Var) {
        int i;
        e eVar = this.h1;
        if (eVar != null && eVar.getMessagesController().Q1().J(ii3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            qob orCreateStoryViewer = eVar.getOrCreateStoryViewer();
            Context context = eVar.getContext();
            long dialogId = ii3Var.getDialogId();
            gib a = gib.a((bi9) ii3Var.getParent());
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

    @Override
    public final boolean l() {
        return false;
    }

    public boolean l0() {
        return !(this instanceof ol5);
    }

    public final void l1(int i) {
        hsa hsaVar;
        if (!this.z1 && (hsaVar = this.w0) != null) {
            this.O0 = true;
            hsaVar.h(null, i, hsaVar.Q.get(i));
        }
    }

    public final void m(boolean z) {
        int i;
        fd9 fd9Var = this.g0;
        if (fd9Var != null && this.J1 != z) {
            this.J1 = z;
            if (!z && fd9Var.getAnimatedDrawable().b0 < 20) {
                fd9Var.getAnimatedDrawable().L(0);
            } else {
                cd9 animatedDrawable = fd9Var.getAnimatedDrawable();
                if (this.J1) {
                    i = 50;
                } else {
                    i = 100;
                }
                animatedDrawable.L(i);
            }
            fd9Var.getAnimatedDrawable().start();
        }
    }

    public final void m1(float f, int i) {
        int i3;
        hsa hsaVar = this.w0;
        if (hsaVar != null) {
            if (z0(i)) {
                i3 = 8;
            } else {
                i3 = i;
            }
            hsaVar.j(f, i3);
        }
        pra praVar = this.M;
        if (praVar != null) {
            nwc nwcVar = praVar.b;
            if (z0(i)) {
                nwcVar.h(f, y1(i));
            } else if (i == 8) {
                nwcVar.h(f, 0);
            }
        }
    }

    public final void n() {
        int i = this.P1;
        int i3 = this.b2;
        q1((bm.M(6.666f) + i) - j2, this.D0);
        int i4 = i + i3;
        q1(i4, this.w0);
        q1(i4, this.p0);
        q1(bm.M(52.0f) + i + i3, this.y0);
        q1(bm.M(4.0f) + i + i3, this.x0);
        q1(bm.M(48.0f) + i + i3, this.M);
        if (this.X1 != i3) {
            this.X1 = i3;
            Runnable runnable = this.W1;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public boolean n0() {
        return false;
    }

    public final void n1(ArrayList arrayList, TLRPC.ChatFull chatFull) {
        int i = 0;
        while (true) {
            gta[] gtaVarArr = this.V;
            if (i < gtaVarArr.length) {
                gta gtaVar = gtaVarArr[i];
                if (gtaVar.y != 7 || gtaVar.h.getAdapter() == null || gtaVarArr[i].h.getAdapter().b() == 0 || this.h1.getMessagesController().Q1().j.size() <= 0) {
                    i++;
                } else {
                    return;
                }
            } else {
                if (this.d == 0) {
                    ysa ysaVar = this.N;
                    ysaVar.d = chatFull;
                    ysaVar.e = arrayList;
                }
                S1(true);
                for (int i3 = 0; i3 < gtaVarArr.length; i3++) {
                    gta gtaVar2 = gtaVarArr[i3];
                    if (gtaVar2.y == 7 && gtaVar2.h.getAdapter() != null) {
                        bm.t2(gtaVarArr[i3].h);
                    }
                }
                return;
            }
        }
    }

    public final boolean o0() {
        TLRPC.User Z1;
        long j = this.Z0;
        if (j > 0 && (Z1 = pk7.u1(this.h1.getCurrentAccount()).Z1(Long.valueOf(j))) != null && Z1.bot) {
            return true;
        }
        return false;
    }

    public final void o1(int i, int i3, int i4, int i5) {
        gta[] gtaVarArr;
        boolean z;
        boolean z2;
        this.O1 = true;
        this.P1 = i;
        this.Q1 = i3;
        this.R1 = i4;
        this.L1 = i5;
        n();
        mra mraVar = this.L;
        if (mraVar != null) {
            if (mraVar.N != i3 || mraVar.O != i4) {
                mraVar.N = i3;
                mraVar.O = i4;
                if (i3 == 0 && i4 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                mraVar.setClipChildren(z);
                bs0 bs0Var = mraVar.h;
                if (i3 == 0 && i4 == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                bs0Var.setClipChildren(z2);
                mraVar.q();
            }
            J1();
        }
        for (gta gtaVar : this.V) {
            if (gtaVar != null) {
                gtaVar.setClipChildren(false);
                M1(gtaVar);
                setPageOverscan(gtaVar.h);
                int paddingTop = gtaVar.h.getPaddingTop();
                tra traVar = gtaVar.h;
                int paddingLeft = traVar.getPaddingLeft();
                tra traVar2 = gtaVar.h;
                int U = U(gtaVar.y);
                traVar2.h3 = U;
                int paddingRight = gtaVar.h.getPaddingRight();
                tra traVar3 = gtaVar.h;
                int T = T(y0());
                traVar3.i3 = T;
                traVar.setPadding(paddingLeft, U, paddingRight, T);
                int paddingTop2 = paddingTop - gtaVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    bm.K(gtaVar.h, new tqa(gtaVar, paddingTop2, (byte) 1));
                }
                gtaVar.r.setPadding(0, i, 0, i5);
                rsa rsaVar = this.J;
                if (rsaVar != null && rsaVar.getParent() == gtaVar) {
                    q1(bm.M(56.0f) + i, rsaVar);
                }
                lra lraVar = this.K;
                if (lraVar != null && lraVar.getParent() == gtaVar) {
                    q1(i, lraVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i = 0;
        while (true) {
            gta[] gtaVarArr = this.V;
            if (i < gtaVarArr.length) {
                tra traVar = gtaVarArr[i].h;
                if (traVar != null) {
                    traVar.getViewTreeObserver().addOnPreDrawListener(new msa(this, i, (byte) 0));
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!D() && !this.w0.I && !onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void onMeasure(int i, int i3) {
        int i4;
        kua kuaVar;
        int i5;
        int i6;
        int size = View.MeasureSpec.getSize(i);
        ata ataVar = this.p1;
        int i7 = 0;
        if (ataVar.e() != null) {
            i4 = ataVar.e().getHeight();
        } else {
            i4 = 0;
        }
        if (i4 == 0) {
            i4 = View.MeasureSpec.getSize(i3);
        }
        setMeasuredDimension(size, i4);
        int childCount = getChildCount();
        while (i7 < childCount) {
            View childAt = this.getChildAt(i7);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (childAt instanceof gta) {
                    kuaVar = this;
                    i5 = i;
                    kuaVar.measureChildWithMargins(childAt, i5, 0, View.MeasureSpec.makeMeasureSpec(i4, 1073741824), 0);
                    tra traVar = ((gta) childAt).h;
                    traVar.setPadding(traVar.getPaddingLeft(), traVar.f3, traVar.getPaddingRight(), traVar.g3);
                } else {
                    kuaVar = this;
                    i5 = i;
                    i6 = i3;
                    kuaVar.measureChildWithMargins(childAt, i5, 0, i6, 0);
                    i7++;
                    this = kuaVar;
                    i = i5;
                    i3 = i6;
                }
            } else {
                kuaVar = this;
                i5 = i;
            }
            i6 = i3;
            i7++;
            this = kuaVar;
            i = i5;
            i3 = i6;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        boolean z;
        int i3;
        boolean z2 = false;
        if (!this.z1) {
            e eVar = this.h1;
            if (eVar.getParentLayout() != null && !((ActionBarLayout) eVar.getParentLayout()).h() && !D() && !s0()) {
                if (motionEvent != null) {
                    VelocityTracker velocityTracker = this.n1;
                    if (velocityTracker == null) {
                        velocityTracker = VelocityTracker.obtain();
                        this.n1 = velocityTracker;
                    }
                    velocityTracker.addMovement(motionEvent);
                    in5 in5Var = this.q1;
                    if (in5Var != null) {
                        in5Var.f(true);
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 0 && !this.j1 && !this.k1) {
                    if (motionEvent.getY() >= bm.M(90.0f) + this.P1) {
                        this.i1 = motionEvent.getPointerId(0);
                        this.k1 = true;
                        this.l1 = (int) motionEvent.getX();
                        this.m1 = (int) motionEvent.getY();
                        this.n1.clear();
                        return this.j1;
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.i1) {
                    int x = (int) (motionEvent.getX() - this.l1);
                    int abs = Math.abs(((int) motionEvent.getY()) - this.m1);
                    boolean z3 = this.j1;
                    gta[] gtaVarArr = this.V;
                    if (z3 && (!this.X0 ? x < 0 : x > 0)) {
                        if (x < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!h1(motionEvent, z)) {
                            this.k1 = true;
                            this.j1 = false;
                            gtaVarArr[0].setTranslationX(0.0f);
                            gta gtaVar = gtaVarArr[1];
                            if (this.X0) {
                                i3 = gtaVarArr[0].getMeasuredWidth();
                            } else {
                                i3 = -gtaVarArr[0].getMeasuredWidth();
                            }
                            gtaVar.setTranslationX(i3);
                            m1(0.0f, gtaVarArr[1].y);
                            Z0(getTabProgress());
                        }
                    }
                    if (this.k1 && !this.j1) {
                        if (Math.abs(x) >= bm.d1(true, 0.3f) && Math.abs(x) > abs) {
                            if (x < 0) {
                                z2 = true;
                            }
                            h1(motionEvent, z2);
                        }
                    } else if (this.j1) {
                        gtaVarArr[0].setTranslationX(x);
                        if (this.X0) {
                            gtaVarArr[1].setTranslationX(gtaVarArr[0].getMeasuredWidth() + x);
                        } else {
                            gtaVarArr[1].setTranslationX(x - gtaVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / gtaVarArr[0].getMeasuredWidth();
                        if (!q()) {
                            this.c0 = 0.0f;
                        } else {
                            this.c0 = W(abs2);
                            P1(abs2);
                            float V = V(abs2);
                            this.d0 = V;
                            if (V != 0.0f && q() && !n0()) {
                                i = 0;
                            } else {
                                i = 4;
                            }
                            this.f0.setVisibility(i);
                        }
                        L1(false);
                        m1(abs2, gtaVarArr[1].y);
                        Z0(getTabProgress());
                        Y0();
                    }
                } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.i1 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                    x1(motionEvent);
                }
                return this.j1;
            }
        }
        return false;
    }

    public final boolean p() {
        boolean o0 = o0();
        long j = this.Z0;
        e eVar = this.h1;
        if (o0) {
            TLRPC.User Z1 = pk7.u1(eVar.getCurrentAccount()).Z1(Long.valueOf(j));
            if (Z1 == null || !Z1.bot || !Z1.bot_can_edit) {
                return false;
            }
            return true;
        } else if (!y0()) {
            if (eVar == null || !eVar.getMessagesController().Q1().g(j)) {
                return false;
            }
            return true;
        } else {
            return true;
        }
    }

    public final boolean p0() {
        e eVar;
        if (this.T0 != null && (eVar = this.h1) != null) {
            return bf2.V(eVar.getMessagesController().M0(Long.valueOf(this.T0.id)));
        }
        return false;
    }

    public final void p1(int i, boolean z) {
        this.o0.a(i, z);
        dxa dxaVar = this.f;
        if (dxaVar != null) {
            dxaVar.X(i, z);
        }
    }

    public boolean q() {
        return !(this instanceof ol5);
    }

    public final boolean q0() {
        if (!u0()) {
            int closestTab = getClosestTab();
            if (p() && this.o1) {
                if (closestTab == 8 || closestTab == 13 || z0(closestTab)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public void r1(boolean z) {
        float f;
        if (this.o1 != z) {
            this.o1 = z;
            W0();
            dxa dxaVar = this.f;
            if (dxaVar != null) {
                if (z) {
                    R1();
                    dxaVar.e0();
                } else {
                    dxaVar.K();
                }
                B(true, true);
                return;
            }
            AnimatorSet animatorSet = this.B1;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            LinearLayout linearLayout = this.p0;
            if (z) {
                linearLayout.setVisibility(0);
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.B1 = animatorSet2;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet2.playTogether(ObjectAnimator.ofFloat(linearLayout, View.ALPHA, f));
            this.B1.setDuration(180L);
            this.B1.addListener(new uma((byte) 1, this, z));
            this.B1.start();
            if (z) {
                R1();
            }
        }
    }

    public final boolean s() {
        gta gtaVar;
        gta[] gtaVarArr = this.V;
        if (gtaVarArr != null && (gtaVar = gtaVarArr[0]) != null) {
            boolean m0 = m0(gtaVar.y);
            int i = this.c1[m0 ? 1 : 0];
            if (i != S(m0 ? 1 : 0, i, true)) {
                return true;
            }
        }
        return false;
    }

    public final boolean s0() {
        gta[] gtaVarArr = this.V;
        if (gtaVarArr == null) {
            return false;
        }
        for (gta gtaVar : gtaVarArr) {
            if (gtaVar != null && gtaVar.e()) {
                return true;
            }
        }
        return false;
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        boolean z;
        int i;
        TLRPC.ChatFull chatFull2 = this.T0;
        if (chatFull2 != null && chatFull2.stories_pinned_available) {
            z = true;
        } else {
            z = false;
        }
        this.T0 = chatFull;
        if (chatFull != null) {
            long j = chatFull.migrated_from_chat_id;
            if (j != 0 && this.S0 == 0) {
                this.S0 = -j;
                int i3 = 0;
                while (true) {
                    zta[] ztaVarArr = this.f1;
                    if (i3 >= ztaVarArr.length) {
                        break;
                    }
                    if (ztaVarArr[i3].b[1].size() == 0) {
                        zta ztaVar = ztaVarArr[i3];
                        ztaVar.j[1] = this.T0.migrated_from_max_id;
                        ztaVar.i[1] = false;
                    }
                    i3++;
                }
            }
        }
        TLRPC.ChatFull chatFull3 = this.T0;
        if (chatFull3 != null && z != chatFull3.stories_pinned_available) {
            hsa hsaVar = this.w0;
            if (hsaVar != null) {
                if (n0()) {
                    i = 9;
                } else {
                    i = 8;
                }
                hsaVar.setInitialTabId(i);
            }
            S1(true);
            D1(false);
        }
    }

    public void setCommonGroupsCount(int i) {
        if (this.d == 0) {
            this.L0[6] = i;
        }
        S1(true);
        z();
    }

    public void setForwardRestrictedHint(in5 in5Var) {
        this.q1 = in5Var;
    }

    public void setMergeDialogId(long j) {
        this.S0 = j;
    }

    public void setNewMediaCounts(int[] iArr) {
        int[] iArr2;
        int i = 0;
        while (true) {
            iArr2 = this.L0;
            if (i > 6 || iArr2[i] >= 0) {
                break;
            }
            i++;
        }
        System.arraycopy(iArr, 0, iArr2, 0, 6);
        S1(true);
        z();
        if (this.N0 != -1) {
            int[] iArr3 = this.g1.a;
            if (iArr3[0] >= 0 && iArr3[1] >= 0) {
                hsa hsaVar = this.w0;
                int currentTabId = hsaVar.getCurrentTabId();
                if (currentTabId == this.N0 && !this.O0 && p0() && currentTabId != hsaVar.getFirstTabId()) {
                    int firstTabId = hsaVar.getFirstTabId();
                    hsaVar.setInitialTabId(firstTabId);
                    this.V[0].y = firstTabId;
                    D1(false);
                }
                this.N0 = -1;
            }
        }
        if (iArr2[0] >= 0) {
            M0(false);
        }
    }

    public void setOnTopPanelShiftChanged(Runnable runnable) {
        this.W1 = runnable;
    }

    @Override
    public final void setPadding(int i, int i3, int i4, int i5) {
        this.y1 = i3;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            gta[] gtaVarArr = this.V;
            if (i7 >= gtaVarArr.length) {
                break;
            }
            gtaVarArr[i7].setTranslationY(this.y1);
            i7++;
        }
        rm3 rm3Var = this.D0;
        if (rm3Var != null) {
            if (rm3Var != null) {
                rm3Var.setTranslationY(this.y1);
            }
        } else {
            esa esaVar = this.F0;
            if (esaVar != null) {
                esaVar.setTranslationY(bm.M(48.0f) + i3);
            }
        }
        this.C0 = i3;
        im1 im1Var = this.y0;
        if (im1Var.getTag() == null) {
            i6 = -bm.M(48.0f);
        }
        im1Var.setTranslationY(i6 + this.C0);
    }

    public void setPagesGlassEngine(x45 x45Var) {
        gta[] gtaVarArr;
        this.T1 = x45Var;
        mra mraVar = this.L;
        if (mraVar != null) {
            mraVar.setGlassEngine(x45Var);
        }
        for (gta gtaVar : this.V) {
            if (gtaVar != null) {
                gtaVar.h.setCaptureSectionsDecoratorAllowed(true);
                x45Var.b(gtaVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.L1 != i) {
            this.L1 = i;
            gta[] gtaVarArr = this.V;
            if (gtaVarArr != null) {
                for (gta gtaVar : gtaVarArr) {
                    if (gtaVar != null) {
                        tra traVar = gtaVar.h;
                        int paddingLeft = traVar.getPaddingLeft();
                        tra traVar2 = gtaVar.h;
                        int i3 = traVar2.f3;
                        int paddingRight = traVar2.getPaddingRight();
                        tra traVar3 = gtaVar.h;
                        int T = T(y0());
                        traVar3.i3 = T;
                        traVar.setPadding(paddingLeft, i3, paddingRight, T);
                    }
                }
            }
        }
    }

    public void setPagesVisibleOverscanTop(int i) {
        if (this.S1 != i) {
            this.S1 = i;
            invalidate();
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
        }
    }

    public void setPinnedToTop(boolean z) {
        if (this.a != z) {
            w();
            this.a = z;
            int i = 0;
            while (true) {
                gta[] gtaVarArr = this.V;
                if (i < gtaVarArr.length) {
                    H1(gtaVarArr[i], true);
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public void setUserInfo(TLRPC.UserFull userFull) {
        boolean z;
        TLRPC.UserFull userFull2 = this.U0;
        if (userFull2 != null && userFull2.stories_pinned_available) {
            z = true;
        } else {
            z = false;
        }
        this.U0 = userFull;
        S1(true);
        if (userFull != null && z != userFull.stories_pinned_available) {
            l1(8);
        }
    }

    public void setVisibleHeight(int i) {
        boolean z;
        int i3;
        float f;
        int M;
        this.A1 = i;
        int i4 = 0;
        while (true) {
            gta[] gtaVarArr = this.V;
            if (i4 >= gtaVarArr.length) {
                break;
            }
            dsa dsaVar = gtaVarArr[i4].r;
            int measuredHeight = getMeasuredHeight();
            gta gtaVar = gtaVarArr[i4];
            dsa dsaVar2 = gtaVar.r;
            int i5 = gtaVar.y;
            if (i5 != 8 && !z0(i5)) {
                z = false;
            } else {
                z = true;
            }
            int M2 = bm.M(48.0f) + this.P1;
            if (z) {
                i3 = bm.M(42.0f);
            } else {
                i3 = 0;
            }
            int M3 = bm.M(12.0f) + M2 + i3;
            if (dsaVar2.a.getMeasuredHeight() > 0) {
                M = dsaVar2.a.getMeasuredHeight();
            } else {
                if (z) {
                    f = 160.0f;
                } else {
                    f = 96.0f;
                }
                M = bm.M(f);
            }
            float f3 = (-(measuredHeight - Math.max(i, bm.M(30.0f) + (((M3 << 1) + M) - (dsaVar2.getPaddingTop() - dsaVar2.getPaddingBottom()))))) / 2.0f;
            dsaVar.setTranslationY(f3);
            gtaVarArr[i4].n.setTranslationY(-f3);
            i4++;
        }
        lra lraVar = this.K;
        if (lraVar != null) {
            lraVar.setVisibleHeight(i);
        }
        mra mraVar = this.L;
        if (mraVar != null) {
            mraVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        gta gtaVar;
        gta[] gtaVarArr = this.V;
        if (gtaVarArr != null && (gtaVar = gtaVarArr[0]) != null && (!this.a1 || !m0(gtaVar.y))) {
            boolean m0 = m0(gtaVarArr[0].y);
            int i = this.c1[m0 ? 1 : 0];
            if (i != S(m0 ? 1 : 0, i, false)) {
                return true;
            }
        }
        return false;
    }

    public final boolean t0() {
        gta[] gtaVarArr = this.V;
        gta gtaVar = gtaVarArr[0];
        if (gtaVar == null || gtaVar.h.getFastScroll() == null || !gtaVarArr[0].h.getFastScroll().n) {
            return false;
        }
        return true;
    }

    public final void t1(int r8, boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kua.t1(int, boolean):void");
    }

    public final boolean u0() {
        mra mraVar = this.L;
        if (mraVar == null || !mraVar.h()) {
            pra praVar = this.M;
            if (praVar != null && praVar.f) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void u1(int i) {
        int y1 = y1(getClosestTab());
        pra praVar = this.M;
        if (y1 != i) {
            if (praVar != null) {
                praVar.b.f(i, praVar.d.i(i));
                return;
            }
            return;
        }
        praVar.setReorderingAlbums(true);
        jua z1 = z1(i);
        iua iuaVar = z1.c;
        gta Q = Q(z1.a);
        if (Q == null) {
            return;
        }
        tra traVar = Q.h;
        for (int i3 = 0; i3 < traVar.getChildCount(); i3++) {
            View childAt = traVar.getChildAt(i3);
            if (childAt instanceof nua) {
                ((nua) childAt).l(true, true);
            }
        }
        if (iuaVar != null) {
            if (!iuaVar.y) {
                iuaVar.y = true;
            }
            this.v1 = iuaVar.P();
        }
        L1(true);
    }

    @Override
    public final void updateColors() {
        gta[] gtaVarArr;
        try {
            this.s1.a(d0(p0c.X5));
            pe0 pe0Var = this.r0;
            if (pe0Var != null) {
                pe0Var.a(d0(p0c.s8));
            }
            NumberTextView numberTextView = this.o0;
            if (numberTextView != null) {
                numberTextView.setTextColor(d0(p0c.s8));
            }
            F1();
            invalidate();
            for (gta gtaVar : this.V) {
                if (gtaVar != null && gtaVar.M) {
                    gtaVar.invalidate();
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final boolean v0(int i) {
        if (i == 7) {
            return this.p1.X();
        }
        if (!w0() && i != 0 && !m0(i) && i != 2 && i != 5 && i != 6 && i != 11 && i != 10 && i != 13 && i != 14 && i != 15) {
            return true;
        }
        return false;
    }

    public final void v1() {
        int i = 0;
        while (true) {
            gta[] gtaVarArr = this.V;
            if (i < gtaVarArr.length) {
                int childCount = gtaVarArr[i].h.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = gtaVarArr[i].h.getChildAt(i3);
                    if (childAt instanceof jz2) {
                        ImageReceiver photoImage = ((jz2) childAt).getPhotoImage();
                        if (i == 0) {
                            photoImage.u0 = true;
                            photoImage.u0(false);
                        } else {
                            photoImage.u0 = false;
                            photoImage.v0();
                        }
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void w() {
        pc5 pc5Var;
        View[] viewPages;
        lra lraVar = this.K;
        if (lraVar != null && (viewPages = lraVar.n.getViewPages()) != null) {
            for (View view : viewPages) {
                if (view instanceof ls0) {
                    ((ls0) view).h.c();
                }
            }
        }
        gta[] gtaVarArr = this.V;
        if (gtaVarArr != null) {
            for (gta gtaVar : gtaVarArr) {
                if (gtaVar != null && (pc5Var = gtaVar.L) != null) {
                    pc5Var.c();
                }
            }
        }
    }

    public boolean w0() {
        if (TextUtils.isEmpty(getStoriesHashtag()) && getStoriesArea() == null) {
            return false;
        }
        return true;
    }

    public final void w1(boolean z) {
        boolean z2;
        jua z1 = z1(y1(getClosestTab()));
        iua iuaVar = z1.c;
        if (iuaVar != null && iuaVar.s != null) {
            ArrayList P = iuaVar.P();
            ArrayList arrayList = this.v1;
            if (arrayList != null && !arrayList.equals(P)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                if (this.v1 == null || z2) {
                    iuaVar.s.C(P, true);
                }
            } else if (z2) {
                iuaVar.s.C(this.v1, false);
                iuaVar.f();
            }
        }
        this.v1 = null;
        pra praVar = this.M;
        if (z) {
            praVar.setReorderingAlbums(false);
        } else {
            praVar.d(false, false);
        }
        gta Q = Q(z1.a);
        if (Q != null) {
            tra traVar = Q.h;
            for (int i = 0; i < traVar.getChildCount(); i++) {
                View childAt = traVar.getChildAt(i);
                if (childAt instanceof nua) {
                    ((nua) childAt).l(false, true);
                }
            }
        }
        if (iuaVar != null && iuaVar.y) {
            iuaVar.y = false;
        }
    }

    public final void x(Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        gta[] gtaVarArr;
        bi9 bi9Var;
        lra lraVar;
        rsa rsaVar;
        mra mraVar;
        View[] viewPages;
        for (gta gtaVar : this.V) {
            if (gtaVar != null && gtaVar.getVisibility() == 0) {
                if (gtaVar.P != null) {
                    RectF rectF2 = this.V1;
                    if (rwc.c(gtaVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        gtaVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (gtaVar.y == 14 && (mraVar = this.L) != null && mraVar.getParent() == gtaVar) {
                    for (View view : mraVar.h.getViewPages()) {
                        if ((view instanceof x49) && view.getVisibility() == 0) {
                            za zaVar = ((x49) view).f;
                            dm0.a(zaVar, canvas, rectF, zaVar, viewGroup);
                        }
                    }
                } else {
                    if (gtaVar.y == 12 && (rsaVar = this.J) != null && rsaVar.getParent() == gtaVar) {
                        bi9Var = rsaVar.a.B0;
                    } else if (gtaVar.y == 13 && (lraVar = this.K) != null && lraVar.getParent() == gtaVar) {
                        bi9Var = lraVar.getCurrentListView();
                    } else {
                        bi9Var = gtaVar.h;
                    }
                    if (bi9Var != null && bi9Var.getVisibility() == 0) {
                        dm0.a(bi9Var, canvas, rectF, bi9Var, viewGroup);
                    }
                }
            }
        }
    }

    public boolean x0() {
        return false;
    }

    public final void x1(MotionEvent motionEvent) {
        float f;
        float f3;
        boolean z;
        float measuredWidth;
        gta gtaVar;
        gta gtaVar2;
        int measuredWidth2;
        gta gtaVar3;
        gta gtaVar4;
        boolean z2;
        VelocityTracker velocityTracker = this.n1;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000, this.G0);
            if (motionEvent != null && motionEvent.getAction() != 3) {
                f = this.n1.getXVelocity();
                f3 = this.n1.getYVelocity();
                if (!this.j1 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f3)) {
                    if (f < 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    h1(motionEvent, z2);
                }
            } else {
                f = 0.0f;
                f3 = 0.0f;
            }
            if (this.j1) {
                gta[] gtaVarArr = this.V;
                float x = gtaVarArr[0].getX();
                this.V0 = new AnimatorSet();
                if (Math.abs(x) < gtaVarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f3))) {
                    z = true;
                } else {
                    z = false;
                }
                this.Y0 = z;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new bca(this, (byte) 8));
                boolean z3 = this.Y0;
                Property property = View.TRANSLATION_X;
                if (z3) {
                    measuredWidth = Math.abs(x);
                    boolean z4 = this.X0;
                    AnimatorSet animatorSet = this.V0;
                    if (z4) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(gtaVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(gtaVarArr[1], property, gtaVar4.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(gtaVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(gtaVarArr[1], property, -gtaVar3.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = gtaVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z5 = this.X0;
                    AnimatorSet animatorSet2 = this.V0;
                    if (z5) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(gtaVarArr[0], property, -gtaVar2.getMeasuredWidth()), ObjectAnimator.ofFloat(gtaVarArr[1], property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(gtaVarArr[0], property, gtaVar.getMeasuredWidth()), ObjectAnimator.ofFloat(gtaVarArr[1], property, 0.0f), ofFloat);
                    }
                }
                this.V0.setInterpolator(g2);
                int measuredWidth3 = getMeasuredWidth();
                float f4 = measuredWidth3 / 2;
                float J = (bm.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth3)) * f4) + f4;
                float abs = Math.abs(f);
                if (abs > 0.0f) {
                    measuredWidth2 = Math.round(Math.abs(J / abs) * 1000.0f) << 2;
                } else {
                    measuredWidth2 = (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f);
                }
                this.V0.setDuration(Math.max(150, Math.min(measuredWidth2, 600)));
                this.V0.addListener(new jsa(this, (byte) 1));
                this.V0.start();
                this.W0 = true;
                this.j1 = false;
                Y0();
            } else {
                this.k1 = false;
                setHeaderEnabled(true);
                this.w0.setEnabled(true);
            }
            VelocityTracker velocityTracker2 = this.n1;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.n1 = null;
            }
        }
    }

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kua.y():void");
    }

    public boolean y0() {
        return false;
    }

    public final int y1(int i) {
        jua A1 = A1(i);
        if (A1 == null) {
            return -1;
        }
        return A1.b;
    }

    public final void z() {
        int currentTabId;
        hsa hsaVar = this.w0;
        if (!hsaVar.e(hsaVar.getCurrentTabId())) {
            int firstTabId = hsaVar.getFirstTabId();
            hsaVar.setInitialTabId(firstTabId);
            this.V[0].y = firstTabId;
            D1(false);
            int[] iArr = this.g1.a;
            if (iArr[0] >= 0 && iArr[1] >= 0) {
                currentTabId = -1;
            } else {
                currentTabId = hsaVar.getCurrentTabId();
            }
            this.N0 = currentTabId;
        }
    }

    public final jua z1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.Y1;
        jua juaVar = (jua) hashMap.get(valueOf);
        if (juaVar == null) {
            jua juaVar2 = new jua(this, getContext(), i);
            hashMap.put(Integer.valueOf(i), juaVar2);
            this.Z1.put(Integer.valueOf(juaVar2.a), Integer.valueOf(i));
            return juaVar2;
        }
        return juaVar;
    }

    public void Q0() {
    }

    public void W0() {
    }

    @Override
    public final void r() {
    }

    public void P0(SparseArray sparseArray) {
    }

    public void X0(boolean z) {
    }

    public int i1(int i) {
        return i;
    }

    @Override
    public final void o(ii3 ii3Var) {
    }

    @Override
    public final void u(ii3 ii3Var) {
    }

    @Override
    public final void v(ii3 ii3Var) {
    }
}
