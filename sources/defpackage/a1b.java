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
public abstract class a1b extends FrameLayout implements w6c, r28, wl3, on9 {
    public static final int[] i2 = {0, 1, 2, 4};
    public static final km3 j2 = new km3((byte) 3);
    public static final int[] k2 = {2, 3, 4, 5, 6, 9};
    public static final int l2 = cn.M(7.0f);
    public static final int m2 = cn.M(7.0f) + cn.M(14.0f);
    public final wya A0;
    public final y3b A1;
    public final do1 B0;
    public int B1;
    public AnimatorSet C0;
    public boolean C1;
    public final gxa D0;
    public int D1;
    public final ArrayList E0;
    public AnimatorSet E1;
    public float F0;
    public final SparseArray F1;
    public final hq3 G0;
    public long G1;
    public final rza H;
    public final FrameLayout H0;
    public boolean H1;
    public final pza I;
    public final vya I0;
    public int I1;
    public final nza J;
    public final int J0;
    public final fza J1;
    public final l0b K;
    public final Paint K0;
    public nob K1;
    public final m0b L;
    public boolean L0;
    public float L1;
    public final iza M;
    public boolean M0;
    public boolean M1;
    public final cya N;
    public pl9 N0;
    public SpannableStringBuilder N1;
    public final dya O;
    public final int[] O0;
    public int O1;
    public final gya P;
    public int P0;
    public jo0 P1;
    public final oza Q;
    public int Q0;
    public mo0 Q1;
    public final j76 R;
    public boolean R0;
    public boolean R1;
    public final kza S;
    public final SparseArray[] S0;
    public int S1;
    public final mza T;
    public int T0;
    public int T1;
    public final xza U;
    public boolean U0;
    public int U1;
    public final xza V;
    public long V0;
    public int V1;
    public final xza W;
    public TLRPC.ChatFull W0;
    public ia5 W1;
    public TLRPC.UserFull X0;
    public float X1;
    public AnimatorSet Y0;
    public final RectF Y1;
    public boolean Z0;
    public Runnable Z1;
    public boolean a;
    public final uza a0;
    public boolean a1;
    public int a2;
    public final nt4 b;
    public final wza[] b0;
    public boolean b1;
    public final HashMap b2;
    public final boolean c;
    public final t7 c0;
    public final long c1;
    public final HashMap c2;
    public final long d;
    public final t7 d0;
    public boolean d1;
    public int d2;
    public final a e;
    public final t7 e0;
    public boolean e1;
    public int e2;
    public final v3b f;
    public float f0;
    public final int[] f1;
    public boolean f2;
    public float g0;
    public final nya g1;
    public int g2;
    public final c4b h;
    public final TextView h0;
    public float h1;
    public int h2;
    public final ImageView i0;
    public final p0b[] i1;
    public final yi9 j0;
    public final s0b j1;
    public final t7 k0;
    public final e k1;
    public final t7 l0;
    public int l1;
    public final t7 m0;
    public boolean m1;
    public final u0b n;
    public final t7 n0;
    public boolean n1;
    public byte o0;
    public int o1;
    public final Drawable p0;
    public int p1;
    public boolean q0;
    public VelocityTracker q1;
    public final o0b r;
    public final NumberTextView r0;
    public boolean r1;
    public final n0b s;
    public final LinearLayout s0;
    public final qza s1;
    public final ImageView t0;
    public ss5 t1;
    public final ag0 u0;
    public final z6c u1;
    public final ArrayList v0;
    public final fb5 v1;
    public final n0b w;
    public final ArrayList w0;
    public final qqa w1;
    public final n0b x;
    public final ArrayList x0;
    public boolean x1;
    public final j0b y;
    public final ArrayList y0;
    public ArrayList y1;
    public final yya z0;
    public v79 z1;

    public a1b(android.content.Context r43, long r44, defpackage.s0b r46, int r47, java.util.ArrayList r48, org.telegram.tgnet.TLRPC.ChatFull r49, org.telegram.tgnet.TLRPC.UserFull r50, int r51, int r52, org.telegram.ui.ActionBar.e r53, defpackage.qza r54, int r55, defpackage.z6c r56, defpackage.jo0 r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a1b.<init>(android.content.Context, long, s0b, int, java.util.ArrayList, org.telegram.tgnet.TLRPC$ChatFull, org.telegram.tgnet.TLRPC$UserFull, int, int, org.telegram.ui.ActionBar.e, qza, int, z6c, jo0):void");
    }

    public static xj G(int i, long j, z6c z6cVar, Context context) {
        xj xjVar = new xj(context, z6cVar);
        ImageView imageView = (ImageView) xjVar.d;
        TextView textView = (TextView) xjVar.c;
        if (i == 0) {
            if (im3.B(j)) {
                textView.setText(uo6.M0(2131747765, null));
                return xjVar;
            }
            textView.setText(uo6.M0(2131747767, null));
            return xjVar;
        } else if (i == 1) {
            if (im3.B(j)) {
                textView.setText(uo6.M0(2131747726, null));
                return xjVar;
            }
            textView.setText(uo6.M0(2131747727, null));
            return xjVar;
        } else if (i == 2) {
            if (im3.B(j)) {
                textView.setText(uo6.M0(2131747721, null));
                return xjVar;
            }
            textView.setText(uo6.M0(2131747722, null));
            return xjVar;
        } else if (i == 3) {
            if (im3.B(j)) {
                textView.setText(uo6.M0(2131747723, null));
                return xjVar;
            }
            textView.setText(uo6.M0(2131747724, null));
            return xjVar;
        } else if (i == 4) {
            if (im3.B(j)) {
                textView.setText(uo6.M0(2131747728, null));
                return xjVar;
            }
            textView.setText(uo6.M0(2131747729, null));
            return xjVar;
        } else if (i == 5) {
            if (im3.B(j)) {
                textView.setText(uo6.M0(2131747725, null));
                return xjVar;
            }
            textView.setText(uo6.M0(2131747777, null));
            return xjVar;
        } else if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(uo6.M0(2131747775, null));
            return xjVar;
        } else {
            if (i == 7) {
                imageView.setImageDrawable(null);
                textView.setText("");
            }
            return xjVar;
        }
    }

    public static void K1(hya hyaVar, int i) {
        int i3;
        int i4;
        if (r0(hyaVar) && i > 0) {
            iya iyaVar = hyaVar.s;
            u42 u42Var = hyaVar.N;
            int i5 = iyaVar.J;
            u42Var.b(i, e0(i5), i5, e0(i5));
            i3 = u42Var.d;
            i4 = u42Var.e;
        } else {
            i3 = 0;
            i4 = 0;
        }
        if (hyaVar.h.getPaddingLeft() == i3 && hyaVar.h.getPaddingRight() == i4) {
            return;
        }
        kya kyaVar = hyaVar.h;
        kyaVar.setPadding(i3, kyaVar.getPaddingTop(), i4, hyaVar.h.getPaddingBottom());
    }

    public static int R(View view) {
        if (view instanceof d1b) {
            return ((d1b) view).getMessageId();
        }
        if (view instanceof zwa) {
            return ((zwa) view).getMessage().i1();
        }
        if (view instanceof vwa) {
            return ((vwa) view).getMessage().i1();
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

    public static uob b(a1b a1bVar) {
        return a1bVar.getStoriesController();
    }

    public static int e0(int i) {
        float f;
        if (i >= 9) {
            f = 1.0f;
        } else {
            f = 2.0f;
        }
        return cn.M(f);
    }

    public long getPlaylistTopicId() {
        if (fh2.b0(this.k1.getCurrentAccount(), this.c1)) {
            return this.d;
        }
        return 0L;
    }

    private x0b getReorderingAlbumAdapter() {
        return z1(y1(getClosestTab())).c;
    }

    public uob getStoriesController() {
        return cq7.w1(this.k1.getCurrentAccount()).S1();
    }

    public static int k1(un9 un9Var) {
        int i = 0;
        if (un9Var.getChildCount() == 0) {
            return 0;
        }
        View childAt = un9Var.getChildAt(0);
        int measuredHeight = childAt.getMeasuredHeight();
        if (childAt instanceof d1b) {
            un9Var.getLayoutManager().getClass();
            i = ((ho9) childAt.getLayoutParams()).b.bottom;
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

    public static boolean r0(wza wzaVar) {
        kya kyaVar;
        if (wzaVar != null && (kyaVar = wzaVar.h) != null && (kyaVar.getAdapter() instanceof u0b)) {
            return true;
        }
        return false;
    }

    public static void s1(wza wzaVar, p0b[] p0bVarArr, boolean z) {
        yka ykaVar;
        if (z) {
            if (xwa.r1 > 0 && wzaVar.H == null && !wzaVar.J && wzaVar.h.getFastScroll() != null && wzaVar.h.getFastScroll().e0 && wzaVar.h.getFastScroll().getVisibility() == 0 && p0bVarArr[0].c() >= 50) {
                int i = xwa.r1;
                int i3 = i - 1;
                if (i != i3) {
                    xwa.r1 = i3;
                    org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", xwa.r1).apply();
                }
                wzaVar.J = true;
                Context context = wzaVar.getContext();
                s79 s79Var = new s79(context, (byte) 6);
                TextView textView = new TextView(context);
                pl4.u(14.0f, 2131744964, 1, textView, null);
                textView.setMaxLines(3);
                int i4 = d7c.ag;
                f8c.X(textView, i4, null);
                int M = cn.M(6.0f);
                int i5 = d7c.bg;
                ShapeDrawable Z = d7c.Z(M, d7c.v0(null, i5, false));
                b8c M2 = f8c.M(i5);
                s79Var.setBackground(Z);
                f8c.j(s79Var, Z, M2, null, null);
                s79Var.addView(textView, eff.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
                ?? view = new View(context);
                view.a = new Random();
                Paint paint = new Paint(1);
                view.b = paint;
                Paint paint2 = new Paint(1);
                view.c = paint2;
                view.f = 1.0f;
                view.h = 0.0f;
                paint.setColor(mr2.p(d7c.v0(null, i4, false), 76));
                paint2.setColor(d7c.v0(null, i4, false));
                Paint paint3 = new Paint();
                view.d = paint3;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint3.setShader(new LinearGradient(0.0f, cn.M(4.0f), 0.0f, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
                PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
                paint3.setXfermode(new PorterDuffXfermode(mode));
                Paint paint4 = new Paint();
                view.e = paint4;
                paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, cn.M(4.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
                paint4.setXfermode(new PorterDuffXfermode(mode));
                s79Var.addView((View) view, eff.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                wzaVar.H = s79Var;
                wzaVar.addView(s79Var, eff.c(-2.0f, -2));
                wzaVar.H.setAlpha(0.0f);
                wzaVar.H.setScaleX(0.8f);
                wzaVar.H.setScaleY(0.8f);
                wzaVar.H.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                wzaVar.invalidate();
                yka ykaVar2 = new yka(wzaVar, s79Var, (byte) 11);
                wzaVar.I = ykaVar2;
                cn.h3(ykaVar2, 4000L);
            }
        } else if (wzaVar.H != null && (ykaVar = wzaVar.I) != null) {
            cn.r(ykaVar);
            wzaVar.I.run();
            wzaVar.I = null;
            wzaVar.H = null;
        }
    }

    public void setHeaderEnabled(boolean z) {
        v3b v3bVar = this.f;
        if (v3bVar != null) {
            v3bVar.setEnabled(z);
        } else {
            this.e.setEnabled(z);
        }
    }

    private void setPageOverscan(vza vzaVar) {
        if (this.R1 && vzaVar != null) {
            vzaVar.m3 = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vzaVar.getLayoutParams();
            if (marginLayoutParams != null) {
                int i = marginLayoutParams.topMargin;
                int i3 = -this.T1;
                if (i != i3 || marginLayoutParams.bottomMargin != (-this.U1)) {
                    marginLayoutParams.topMargin = i3;
                    marginLayoutParams.bottomMargin = -this.U1;
                    vzaVar.setLayoutParams(marginLayoutParams);
                }
            }
        }
    }

    public void setReorderSaveShown(boolean z) {
        float f;
        float f2;
        y3b y3bVar = this.A1;
        if (y3bVar != null) {
            y3bVar.c(z, true);
            return;
        }
        TextView textView = this.h0;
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
        scaleX.scaleY(f3).withEndAction(new rxa(this, z, (byte) 1)).start();
    }

    public void setSearchItemVisibility(int i) {
        t7 t7Var = this.e0;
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

    public final void A(defpackage.wza r34, defpackage.un9 r35, defpackage.bi6 r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a1b.A(wza, un9, bi6):void");
    }

    public final boolean A0() {
        if (!p() || ((getClosestTab() != 8 && getClosestTab() != 13 && !z0(getClosestTab())) || !this.r1)) {
            dya dyaVar = this.O;
            if (dyaVar == null || !dyaVar.h()) {
                gya gyaVar = this.P;
                if ((gyaVar == null || !gyaVar.f) && !s0() && !this.Z0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final z0b A1(int i) {
        Integer num = (Integer) this.c2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (z0b) this.b2.get(num);
    }

    public final void B(boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        if (this.f != null) {
            int closestTab = getClosestTab();
            boolean z5 = false;
            if (this.f2 && !u0()) {
                z3 = true;
            } else {
                z3 = false;
            }
            t7 t7Var = this.e0;
            if (t7Var != null) {
                if (z3 && q() && (v0(closestTab) || (closestTab == 11 && k0()))) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                ((c4b) t7Var).Y(z4, z);
            }
            c4b c4bVar = this.h;
            if (c4bVar != null) {
                if (z3 && q() && !n0() && h0(closestTab)) {
                    z5 = true;
                }
                c4bVar.Y(z5, z2);
            }
        }
    }

    public final void B0(int i, int i3, int i4, boolean z) {
        w();
        p0b[] p0bVarArr = this.i1;
        p0bVarArr[i].a.clear();
        p0bVarArr[i].b[0].clear();
        p0bVarArr[i].b[1].clear();
        p0b p0bVar = p0bVarArr[i];
        p0bVar.j[0] = i3;
        p0bVar.i[0] = false;
        p0bVar.l = false;
        p0bVar.m = i4;
        p0bVar.n = (p0bVar.c() - i4) - 1;
        p0b p0bVar2 = p0bVarArr[i];
        if (p0bVar2.n < 0) {
            p0bVar2.n = 0;
        }
        p0bVar2.k = i3;
        p0bVar2.o = true;
        p0bVar2.g = false;
        p0bVar2.p++;
        wza Q = Q(i);
        if (Q != null && Q.h.getAdapter() != null) {
            Q.h.getAdapter().f();
        }
        if (z) {
            w();
            int i5 = 0;
            while (true) {
                wza[] wzaVarArr = this.b0;
                if (i5 < wzaVarArr.length) {
                    wza wzaVar = wzaVarArr[i5];
                    if (wzaVar.y == i) {
                        wzaVar.s.g1(Math.min(p0bVarArr[i].c() - 1, p0bVarArr[i].m), 0);
                    }
                    i5++;
                } else {
                    return;
                }
            }
        }
    }

    public final x0b B1(int i) {
        z0b A1;
        if (i == 8) {
            return this.S;
        }
        if (i == 9) {
            return this.T;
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
        wza[] wzaVarArr = this.b0;
        wza wzaVar = wzaVarArr[0];
        if (wzaVar != null && wzaVarArr[1] != null) {
            float f2 = 0.0f;
            gya gyaVar = this.P;
            if (gyaVar != null) {
                if (m0(wzaVar.y) && wzaVarArr[0].y != 9) {
                    c = 1;
                } else {
                    c = 0;
                }
                if (wzaVarArr[1].getVisibility() == 0) {
                    if (m0(wzaVarArr[1].y) && wzaVarArr[1].y != 9) {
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
                        measuredWidth = wzaVarArr[0].getMeasuredWidth();
                        abs = 0.0f;
                    }
                    gyaVar.setTranslationX(measuredWidth);
                } else {
                    gyaVar.setTranslationX(wzaVarArr[c ^ 1].getTranslationX());
                    abs = 1.0f - (Math.abs(gyaVar.getTranslationX()) / gyaVar.getMeasuredWidth());
                }
                float f3 = 0.0f;
                for (int i = 0; i < wzaVarArr.length; i++) {
                    if (wzaVarArr[i].getVisibility() == 0) {
                        kya kyaVar = wzaVarArr[i].h;
                        if (kyaVar.getChildCount() == 0) {
                            childAt = null;
                        } else {
                            childAt = kyaVar.getChildAt(0);
                        }
                        if (childAt == null) {
                            U = -1;
                        } else {
                            U = RecyclerView.U(childAt);
                        }
                        if (wzaVarArr[i].e()) {
                            f = Math.max(-cn.M(48.0f), wzaVarArr[i].d() - kyaVar.getPaddingTop());
                        } else if (U == 0) {
                            f = childAt.getY() - kyaVar.getPaddingTop();
                        } else if (kyaVar.getChildCount() == 0) {
                            f = 0.0f;
                        } else {
                            f = -cn.M(48.0f);
                        }
                        f3 += Utilities.l(1.0f - (wzaVarArr[i].getTranslationX() / wzaVarArr[i].getMeasuredWidth())) * f;
                    }
                }
                float l = Utilities.l(1.0f - ((-f3) / cn.O(48.0f)));
                float V1 = cn.V1(0.9f, 1.0f, l);
                gyaVar.setAlpha(l);
                gyaVar.setScaleX(V1);
                gyaVar.setScaleY(V1);
                gyaVar.setTranslationY(this.B1 + f3);
                f2 = abs;
            }
            hq3 hq3Var = this.G0;
            if (hq3Var != null) {
                hq3Var.setTranslationY(this.B1);
            }
            if (this.L1 != f2) {
                this.L1 = f2;
                invalidate();
            }
        }
    }

    public final void C0(String str) {
        getStoriesController().q(this.c1, str, new zxa(this, (byte) 0));
    }

    public final int C1(zn9 zn9Var) {
        if (zn9Var == this.S) {
            return 8;
        }
        if (zn9Var == this.T) {
            return 9;
        }
        for (z0b z0bVar : this.b2.values()) {
            if (z0bVar.c == zn9Var) {
                return z0bVar.a;
            }
        }
        return -1;
    }

    public final boolean D() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a1b.D():boolean");
    }

    public final void D0(TL_stories.StoryItem storyItem, oob oobVar) {
        getStoriesController().b(oobVar.a, this.c1, storyItem);
        cn.h3(new yka(this, oobVar, (byte) 13), 100L);
    }

    public final void D1(boolean z) {
        wza[] wzaVarArr;
        wza[] wzaVarArr2;
        t7 t7Var;
        no9 no9Var;
        boolean z2;
        boolean z3;
        boolean z4;
        no9 no9Var2;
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
        no9 no9Var3;
        int i9;
        int i10;
        boolean z8;
        int i11;
        boolean z9;
        int i12;
        boolean z10;
        boolean z11;
        int i13;
        no9 no9Var4;
        w();
        dya dyaVar = this.O;
        if (dyaVar != null) {
            dyaVar.j();
        }
        int i14 = 0;
        while (true) {
            wzaVarArr = this.b0;
            if (i14 >= wzaVarArr.length) {
                break;
            }
            wzaVarArr[i14].h.I0();
            i14++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) wzaVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = cn.M(O0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        zn9 adapter = wzaVarArr[z ? 1 : 0].h.getAdapter();
        zn9 zn9Var = this.S;
        j76 j76Var = this.R;
        if (adapter == zn9Var) {
            j76Var.h(null);
        }
        boolean z12 = this.M0;
        v3b v3bVar = this.f;
        qza qzaVar = this.s1;
        a aVar = this.e;
        String str = "";
        j0b j0bVar = this.y;
        t7 t7Var2 = this.e0;
        int i15 = 100;
        if (z12 && this.L0) {
            wza wzaVar = wzaVarArr[z ? 1 : 0];
            if (wzaVar.f == null) {
                wzaVar.f = new no9();
            }
            wza wzaVar2 = wzaVarArr[z ? 1 : 0];
            no9 no9Var5 = wzaVar2.f;
            m0b m0bVar = this.L;
            uza uzaVar = this.a0;
            xza xzaVar = this.V;
            xza xzaVar2 = this.W;
            xza xzaVar3 = this.U;
            if (z) {
                int i16 = wzaVar2.y;
                if (i16 != 0) {
                    no9Var4 = no9Var5;
                    if (i16 != 2 && i16 != 5 && i16 != 6 && (i16 != 7 || qzaVar.e0())) {
                        if (t7Var2 != null) {
                            str = t7Var2.getSearchField().getText().toString();
                        }
                        String str2 = str;
                        int i17 = wzaVarArr[z ? 1 : 0].y;
                        if (i17 == 1) {
                            if (xzaVar3 != null) {
                                xzaVar3.G(str2, false);
                                if (adapter != xzaVar3) {
                                    j1(adapter);
                                    wzaVarArr[z ? 1 : 0].h.setAdapter(xzaVar3);
                                }
                            }
                        } else if (i17 == 3) {
                            if (xzaVar2 != null) {
                                xzaVar2.G(str2, false);
                                if (adapter != xzaVar2) {
                                    j1(adapter);
                                    wzaVarArr[z ? 1 : 0].h.setAdapter(xzaVar2);
                                }
                            }
                        } else if (i17 == 4) {
                            if (xzaVar != null) {
                                xzaVar.G(str2, false);
                                if (adapter != xzaVar) {
                                    j1(adapter);
                                    wzaVarArr[z ? 1 : 0].h.setAdapter(xzaVar);
                                }
                            }
                        } else if (i17 == 7) {
                            if (uzaVar != null) {
                                uzaVar.F(str2, false);
                                if (adapter != uzaVar) {
                                    j1(adapter);
                                    wzaVarArr[z ? 1 : 0].h.setAdapter(uzaVar);
                                }
                            }
                        } else if (i17 == 11) {
                            if (m0bVar != null) {
                                m0bVar.E(this.N0, str2);
                                if (adapter != m0bVar) {
                                    j1(adapter);
                                    wzaVarArr[z ? 1 : 0].h.setAdapter(m0bVar);
                                }
                            }
                        } else if (i17 == 15 && j0bVar != null && adapter != j0bVar) {
                            j1(adapter);
                            kya kyaVar = wzaVarArr[z ? 1 : 0].h;
                            j0bVar.r = kyaVar;
                            kyaVar.setAdapter(j0bVar);
                        }
                    }
                }
                this.M0 = false;
                wya wyaVar = this.A0;
                if (wyaVar != null) {
                    wyaVar.g(false);
                }
                this.L0 = false;
                D1(true);
                return;
            }
            no9Var4 = no9Var5;
            if (wzaVar2.h != null) {
                int i18 = wzaVar2.y;
                if (i18 == 1) {
                    if (adapter != xzaVar3) {
                        j1(adapter);
                        wzaVarArr[z ? 1 : 0].h.setAdapter(xzaVar3);
                    }
                    xzaVar3.f();
                } else if (i18 == 3) {
                    if (adapter != xzaVar2) {
                        j1(adapter);
                        wzaVarArr[z ? 1 : 0].h.setAdapter(xzaVar2);
                    }
                    xzaVar2.f();
                } else if (i18 == 4) {
                    if (adapter != xzaVar) {
                        j1(adapter);
                        wzaVarArr[z ? 1 : 0].h.setAdapter(xzaVar);
                    }
                    xzaVar.f();
                } else if (i18 == 7) {
                    if (adapter != uzaVar) {
                        j1(adapter);
                        wzaVarArr[z ? 1 : 0].h.setAdapter(uzaVar);
                    }
                    uzaVar.f();
                } else if (i18 == 11) {
                    if (adapter != m0bVar) {
                        j1(adapter);
                        wzaVarArr[z ? 1 : 0].h.setAdapter(m0bVar);
                    }
                    m0bVar.f();
                }
            }
            wzaVarArr2 = wzaVarArr;
            t7Var = t7Var2;
            no9Var3 = no9Var4;
            i4 = 4;
            z4 = false;
            z7 = false;
            i6 = 8;
        } else {
            wza wzaVar3 = wzaVarArr[z ? 1 : 0];
            if (wzaVar3.e == null) {
                wzaVar3.e = new no9();
            }
            wza wzaVar4 = wzaVarArr[z ? 1 : 0];
            no9 no9Var6 = wzaVar4.e;
            wzaVar4.h.setPinnedHeaderShadowDrawable(null);
            int i19 = wzaVarArr[z ? 1 : 0].y;
            if (i19 == 8 || z0(i19)) {
                layoutParams.topMargin = cn.M(O0());
            }
            kya kyaVar2 = wzaVarArr[z ? 1 : 0].h;
            int paddingLeft = kyaVar2.getPaddingLeft();
            wza wzaVar5 = wzaVarArr[z ? 1 : 0];
            wzaVarArr2 = wzaVarArr;
            kya kyaVar3 = wzaVar5.h;
            int U = U(wzaVar5.y);
            kyaVar3.k3 = U;
            int paddingRight = wzaVarArr2[z ? 1 : 0].h.getPaddingRight();
            kya kyaVar4 = wzaVarArr2[z ? 1 : 0].h;
            int T = T(y0());
            kyaVar4.l3 = T;
            kyaVar2.setPadding(paddingLeft, U, paddingRight, T);
            int i20 = wzaVarArr2[z ? 1 : 0].y;
            int[] iArr = this.f1;
            zn9 zn9Var2 = this.s;
            pza pzaVar = this.I;
            l0b l0bVar = this.K;
            View view = this.N;
            iza izaVar = this.M;
            t7Var = t7Var2;
            p0b[] p0bVarArr = this.i1;
            if (i20 == 0) {
                zn9 zn9Var3 = this.n;
                if (adapter != zn9Var3) {
                    j1(adapter);
                    wzaVarArr2[z ? 1 : 0].h.setAdapter(zn9Var3);
                }
                int i21 = -cn.M(1.0f);
                layoutParams.rightMargin = i21;
                layoutParams.leftMargin = i21;
                p0b p0bVar = p0bVarArr[0];
                if (p0bVar.h && !p0bVar.e.isEmpty()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                i15 = iArr[0];
                wzaVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.p0);
                no9Var = p0bVarArr[0].t;
                z4 = z10;
                z2 = false;
            } else {
                if (i20 == 1) {
                    p0b p0bVar2 = p0bVarArr[1];
                    if (p0bVar2.h && !p0bVar2.e.isEmpty()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (adapter != zn9Var2) {
                        j1(adapter);
                        wzaVarArr2[z ? 1 : 0].h.setAdapter(zn9Var2);
                    }
                } else if (i20 == 2) {
                    p0b p0bVar3 = p0bVarArr[2];
                    if (p0bVar3.h && !p0bVar3.e.isEmpty()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zn9 zn9Var4 = this.w;
                    if (adapter != zn9Var4) {
                        j1(adapter);
                        wzaVarArr2[z ? 1 : 0].h.setAdapter(zn9Var4);
                    }
                } else {
                    if (i20 == 3) {
                        zn9 zn9Var5 = this.r;
                        if (adapter != zn9Var5) {
                            j1(adapter);
                            wzaVarArr2[z ? 1 : 0].h.setAdapter(zn9Var5);
                        }
                    } else if (i20 == 4) {
                        p0b p0bVar4 = p0bVarArr[4];
                        if (p0bVar4.h && !p0bVar4.e.isEmpty()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        zn9 zn9Var6 = this.x;
                        if (adapter != zn9Var6) {
                            j1(adapter);
                            wzaVarArr2[z ? 1 : 0].h.setAdapter(zn9Var6);
                        }
                    } else {
                        if (i20 == 5) {
                            zn9 zn9Var7 = this.H;
                            if (adapter != zn9Var7) {
                                j1(adapter);
                                wzaVarArr2[z ? 1 : 0].h.setAdapter(zn9Var7);
                            }
                        } else if (i20 == 15) {
                            if (adapter != j0bVar) {
                                j1(adapter);
                                kya kyaVar5 = wzaVarArr2[z ? 1 : 0].h;
                                j0bVar.r = kyaVar5;
                                kyaVar5.setAdapter(j0bVar);
                            }
                        } else if (i20 == 6) {
                            if (adapter != pzaVar) {
                                j1(adapter);
                                wzaVarArr2[z ? 1 : 0].h.setAdapter(pzaVar);
                            }
                        } else if (i20 == 7) {
                            zn9 zn9Var8 = this.Q;
                            if (adapter != zn9Var8) {
                                j1(adapter);
                                wzaVarArr2[z ? 1 : 0].h.setAdapter(zn9Var8);
                            }
                        } else if (m0(i20)) {
                            zn9 B1 = B1(wzaVarArr2[z ? 1 : 0].y);
                            if (adapter != B1) {
                                j1(adapter);
                                wzaVarArr2[z ? 1 : 0].h.setAdapter(B1);
                                wzaVarArr2[z ? 1 : 0].h.getClass();
                            }
                            wza wzaVar6 = wzaVarArr2[z ? 1 : 0];
                            if (wzaVar6.y != 9) {
                                j76Var.h(wzaVar6.h);
                            }
                            i15 = iArr[1];
                        } else {
                            int i22 = wzaVarArr2[z ? 1 : 0].y;
                            if (i22 == 10) {
                                zn9 zn9Var9 = this.J;
                                if (adapter != zn9Var9) {
                                    j1(adapter);
                                    wzaVarArr2[z ? 1 : 0].h.setAdapter(zn9Var9);
                                }
                            } else if (i22 == 11) {
                                if (adapter != l0bVar) {
                                    j1(adapter);
                                    wzaVarArr2[z ? 1 : 0].h.setAdapter(l0bVar);
                                    j76 j76Var2 = l0bVar.w;
                                    kya kyaVar6 = wzaVarArr2[z ? 1 : 0].h;
                                    l0bVar.s = kyaVar6;
                                    j76Var2.h(kyaVar6);
                                }
                                no9Var = l0bVar.r;
                                z2 = true;
                                z4 = false;
                            } else if (i22 == 12) {
                                if (adapter != null) {
                                    j1(adapter);
                                    wzaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (izaVar.getParent() != wzaVarArr2[z ? 1 : 0]) {
                                    cn.F2(izaVar);
                                    wzaVarArr2[z ? 1 : 0].addView(izaVar, eff.d(-1, -1.0f, 119, 0.0f, 56.0f, 0.0f, 0.0f));
                                    q1(cn.M(56.0f) + this.S1, izaVar);
                                }
                            } else if (i22 == 13) {
                                if (adapter != null) {
                                    j1(adapter);
                                    wzaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != wzaVarArr2[z ? 1 : 0]) {
                                    cn.F2(view);
                                    wzaVarArr2[z ? 1 : 0].addView(view);
                                    q1(this.S1, view);
                                }
                            } else if (i22 == 14) {
                                if (adapter != null) {
                                    j1(adapter);
                                    wzaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (dyaVar != null && dyaVar.getParent() != wzaVarArr2[z ? 1 : 0]) {
                                    cn.F2(dyaVar);
                                    wzaVarArr2[z ? 1 : 0].addView(dyaVar);
                                    wzaVarArr2[z ? 1 : 0].r.setVisibility(4);
                                }
                            }
                        }
                        no9Var = no9Var6;
                        z2 = false;
                        z4 = false;
                    }
                    no9Var = no9Var6;
                    z2 = true;
                    z4 = false;
                }
                z4 = z3;
                no9Var = no9Var6;
                z2 = true;
            }
            N1(wzaVarArr2[z ? 1 : 0]);
            if (z2) {
                wzaVarArr2[z ? 1 : 0].h.setSections(false);
                no9Var2 = no9Var;
            } else {
                kya kyaVar7 = wzaVarArr2[z ? 1 : 0].h;
                kyaVar7.getClass();
                no9Var2 = no9Var;
                f8c.l(kyaVar7, 20, d7c.c6, kyaVar7.r2);
                kyaVar7.X2 = false;
                kyaVar7.L2 = null;
                kyaVar7.M2 = null;
                kyaVar7.P2 = 0.0f;
                kyaVar7.Q2 = null;
                kyaVar7.R2 = null;
                kyaVar7.N2 = null;
                gn9 gn9Var = kyaVar7.K2;
                if (gn9Var != null) {
                    kyaVar7.v0(gn9Var);
                    kyaVar7.K2 = null;
                }
                um0 um0Var = kyaVar7.V2;
                if (um0Var != null) {
                    kyaVar7.v0(um0Var);
                    kyaVar7.V2 = null;
                }
            }
            M1(wzaVarArr2[z ? 1 : 0]);
            wza wzaVar7 = wzaVarArr2[z ? 1 : 0];
            int i23 = wzaVar7.y;
            kya kyaVar8 = wzaVar7.h;
            if (i23 == 11) {
                kyaVar8.setItemAnimator(wzaVar7.d);
            } else {
                kyaVar8.setItemAnimator(null);
                if (l0bVar != null && wzaVarArr2[z ? 1 : 0].h == l0bVar.s) {
                    j76 j76Var3 = l0bVar.w;
                    l0bVar.s = null;
                    j76Var3.h(null);
                }
            }
            if (izaVar != null && wzaVarArr2[z ? 1 : 0].y != 12 && izaVar.getParent() == wzaVarArr2[z ? 1 : 0]) {
                izaVar.a.onRemoveFromParent();
                wzaVarArr2[z ? 1 : 0].removeView(izaVar);
            }
            if (view != null && wzaVarArr2[z ? 1 : 0].y != 13) {
                ViewParent parent = view.getParent();
                wza wzaVar8 = wzaVarArr2[z ? 1 : 0];
                if (parent == wzaVar8) {
                    wzaVar8.removeView(view);
                }
            }
            if (dyaVar != null && wzaVarArr2[z ? 1 : 0].y != 14) {
                ViewParent parent2 = dyaVar.getParent();
                wza wzaVar9 = wzaVarArr2[z ? 1 : 0];
                if (parent2 == wzaVar9) {
                    wzaVar9.removeView(dyaVar);
                }
            }
            int i24 = wzaVarArr2[z ? 1 : 0].y;
            if (i24 != 0 && i24 != 11 && !m0(i24) && (i9 = wzaVarArr2[z ? 1 : 0].y) != 2 && i9 != 5 && i9 != 6 && ((i9 != 7 || qzaVar.e0()) && (i10 = wzaVarArr2[z ? 1 : 0].y) != 10 && i10 != 13 && i10 != 14)) {
                if (z) {
                    if (t7Var != null && t7Var.getVisibility() == 4) {
                        if (v3bVar != null) {
                            z9 = v3bVar.Q;
                        } else {
                            z9 = aVar.r0;
                        }
                        if (!z9) {
                            if (q()) {
                                this.o0 = (byte) 1;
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
                            this.f0 = W(f);
                            P1(1.0f - f);
                            z8 = false;
                        }
                    }
                    z8 = false;
                    this.o0 = (byte) 0;
                    this.f0 = 1.0f;
                } else {
                    z8 = false;
                    if (t7Var != null && t7Var.getVisibility() == 4) {
                        if (q()) {
                            this.o0 = (byte) 0;
                            this.f0 = 1.0f;
                            setSearchItemVisibility(0);
                        } else {
                            if (y0()) {
                                i11 = 8;
                            } else {
                                i11 = 4;
                            }
                            setSearchItemVisibility(i11);
                            this.f0 = 0.0f;
                        }
                    }
                }
                L1(z8);
            } else if (z) {
                this.o0 = (byte) 2;
            } else {
                this.o0 = (byte) 0;
                if (t7Var != null) {
                    if (!y0() && !this.M0) {
                        i = 4;
                    } else {
                        i = 8;
                    }
                    setSearchItemVisibility(i);
                }
            }
            int i25 = wzaVarArr2[z ? 1 : 0].y;
            if (i25 == 6) {
                if (!pzaVar.e && !pzaVar.h && pzaVar.d.isEmpty()) {
                    pzaVar.E(0L);
                }
            } else if (i25 != 7) {
                if (m0(i25)) {
                    x0b B12 = B1(wzaVarArr2[z ? 1 : 0].y);
                    if (B12 != null) {
                        nob nobVar = B12.s;
                        B12.Q();
                        uya uyaVar = wzaVarArr2[z ? 1 : 0].r;
                        if (nobVar != null && (nobVar.k() || (f0() && nobVar.g() > 0))) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        uyaVar.e(z5, z);
                        if (nobVar != null && nobVar.g() > 0 && !w0()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z4 = z6;
                    }
                } else {
                    int i26 = wzaVarArr2[z ? 1 : 0].y;
                    if (i26 != 10 && i26 != 11 && i26 != 12 && i26 != 13 && i26 != 14) {
                        if (i26 == 15) {
                            i26 = 8;
                        }
                        p0b p0bVar5 = p0bVarArr[i26];
                        if (!p0bVar5.g && !p0bVar5.i[0] && p0bVar5.a.isEmpty()) {
                            p0bVarArr[i26].g = true;
                            zn9Var2.f();
                            if (i26 == 0) {
                                byte b = p0bVarArr[0].q;
                                if (b == 1) {
                                    i3 = 6;
                                } else if (b == 2) {
                                    i3 = 7;
                                }
                                e eVar = this.k1;
                                eVar.getMediaDataController().R0(this.c1, 50, 0, 0, i3, this.d, 1, eVar.getClassGuid(), p0bVarArr[i3].p, null, null);
                            }
                            i3 = i26;
                            e eVar2 = this.k1;
                            eVar2.getMediaDataController().R0(this.c1, 50, 0, 0, i3, this.d, 1, eVar2.getClassGuid(), p0bVarArr[i3].p, null, null);
                        }
                    }
                }
            }
            int i27 = wzaVarArr2[z ? 1 : 0].y;
            if (i27 != 8 && !z0(i27)) {
                wza wzaVar10 = wzaVarArr2[z ? 1 : 0];
                if (wzaVar10.y == 9) {
                    if (x0()) {
                        wzaVarArr2[z ? 1 : 0].r.b.setVisibility(8);
                        wzaVarArr2[z ? 1 : 0].r.f.setVisibility(8);
                    } else {
                        wzaVarArr2[z ? 1 : 0].r.b.setVisibility(0);
                        wzaVarArr2[z ? 1 : 0].r.setStickerType(11);
                        wzaVarArr2[z ? 1 : 0].r.f.setVisibility(0);
                        wzaVarArr2[z ? 1 : 0].r.f.h(g(), false);
                    }
                    wzaVarArr2[z ? 1 : 0].r.d.setText(uo6.M0(2131747815, null));
                    tj6 tj6Var = wzaVarArr2[z ? 1 : 0].r.e;
                    if (y0()) {
                        str = uo6.M0(2131747816, null);
                    }
                    tj6Var.setText(str);
                    i4 = 4;
                    wzaVarArr2[z ? 1 : 0].r.f.setOnClickListener(new fxa(this, (byte) 4));
                    i6 = 8;
                } else {
                    i4 = 4;
                    wzaVar10.r.b.setVisibility(0);
                    wzaVarArr2[z ? 1 : 0].r.setStickerType(1);
                    wzaVarArr2[z ? 1 : 0].r.d.setText(uo6.M0(2131747736, null));
                    wzaVarArr2[z ? 1 : 0].r.e.setText(uo6.M0(2131745369, null));
                    i6 = 8;
                    wzaVarArr2[z ? 1 : 0].r.f.setVisibility(8);
                }
            } else {
                i4 = 4;
                wza wzaVar11 = wzaVarArr2[z ? 1 : 0];
                uya uyaVar2 = wzaVar11.r;
                boolean z0 = z0(wzaVar11.y);
                int y1 = y1(wzaVarArr2[z ? 1 : 0].y);
                yg0 yg0Var = uyaVar2.b;
                d81 d81Var = uyaVar2.f;
                if (!z0 && !x0() && !o0()) {
                    i5 = 0;
                } else {
                    i5 = 8;
                }
                yg0Var.setVisibility(i5);
                if (z0) {
                    d81Var.setVisibility(0);
                    d81Var.h(uo6.M0(2131744258, null), false);
                    i6 = 8;
                } else if (x0()) {
                    i6 = 8;
                    d81Var.setVisibility(8);
                } else {
                    i6 = 8;
                    uyaVar2.setStickerType(11);
                    if (!w0()) {
                        i7 = 0;
                    } else {
                        i7 = 8;
                    }
                    d81Var.setVisibility(i7);
                    d81Var.h(g(), false);
                }
                f8b f8bVar = uyaVar2.d;
                if (z0) {
                    f8bVar.setText(uo6.M0(2131744236, null));
                    uyaVar2.e.setText(uo6.M0(2131744237, null));
                } else {
                    if (!w0()) {
                        if (y0()) {
                            i8 = 2131747745;
                        } else {
                            i8 = 2131747716;
                        }
                    } else {
                        i8 = 2131747773;
                    }
                    f8bVar.setText(uo6.M0(i8, null));
                    tj6 tj6Var2 = uyaVar2.e;
                    if (y0()) {
                        str = uo6.M0(2131747717, null);
                    }
                    tj6Var2.setText(str);
                }
                d81Var.setOnClickListener(new aa9(this, z0, y1, (byte) 1));
            }
            z7 = false;
            wzaVarArr2[z ? 1 : 0].h.setVisibility(0);
            no9Var3 = no9Var2;
        }
        int i28 = i15;
        wza wzaVar12 = wzaVarArr2[z ? 1 : 0];
        wzaVar12.b = z4;
        H1(wzaVar12, z7);
        wzaVarArr2[z ? 1 : 0].s.x1(i28);
        wzaVarArr2[z ? 1 : 0].h.e0();
        if (no9Var3 != null) {
            wzaVarArr2[z ? 1 : 0].h.setRecycledViewPool(no9Var3);
        }
        if (this.o0 == 2) {
            if (v3bVar != null) {
                z11 = v3bVar.Q;
            } else {
                z11 = aVar.r0;
            }
            if (z11) {
                this.q0 = true;
                if (v3bVar != null) {
                    v3bVar.z(true);
                } else {
                    aVar.t(true);
                }
                this.o0 = (byte) 0;
                this.f0 = 0.0f;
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
        if (!this.r1) {
            return false;
        }
        int i = 1;
        while (true) {
            sparseArrayArr = this.S0;
            if (i < 0) {
                break;
            }
            sparseArrayArr[i].clear();
            i--;
        }
        this.T0 = 0;
        P0(sparseArrayArr[0]);
        cya cyaVar = this.N;
        if (cyaVar != null) {
            cyaVar.h();
            cyaVar.j();
        }
        r1(false);
        O1(z);
        l0b l0bVar = this.K;
        if (l0bVar != null) {
            l0bVar.x.clear();
        }
        return true;
    }

    public final void E0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.c1, str, new ut9(this, storyItem, (byte) 11));
    }

    public final void E1(c8 c8Var, c8 c8Var2, Runnable runnable) {
        if (this.x1) {
            return;
        }
        if (!c8Var2.getCheckView().a.q && c8Var.getCheckView().a.q) {
            float f = -this.h1;
            this.h1 = f;
            cn.E3(f, c8Var, null);
            return;
        }
        c8Var.setChecked(!c8Var.getCheckView().a.q);
        runnable.run();
    }

    public final t7 F(Context context, int i, int i3, String str) {
        t7 t7Var;
        v3b v3bVar = this.f;
        if (v3bVar != null) {
            t7Var = v3bVar.C().a(i, i3);
        } else {
            int i4 = d7c.t8;
            int d0 = d0(i4);
            int i5 = d7c.s8;
            t7 t7Var2 = new t7(context, null, d0, d0(i5), false, null);
            t7Var2.setIcon(i3);
            t7Var2.setDuplicateParentStateEnabled(false);
            this.s0.addView(t7Var2, new LinearLayout.LayoutParams(cn.M(54.0f), -1));
            this.E0.add(t7Var2);
            yi9 iconView = t7Var2.getIconView();
            z6c z6cVar = this.u1;
            if (iconView != null) {
                f8c.s(t7Var2.getIconView(), i5, z6cVar, PorterDuff.Mode.SRC_IN);
            }
            if (t7Var2.getBackground() != null) {
                Drawable background = t7Var2.getBackground();
                b8c M = f8c.M(i4);
                t7Var2.setBackground(background);
                f8c.j(t7Var2, background, null, M, z6cVar);
            }
            t7Var = t7Var2;
        }
        t7Var.setContentDescription(str);
        t7Var.setOnClickListener(new lb(this, i, (byte) 7));
        return t7Var;
    }

    public final void F0(HashSet hashSet, TL_stories.StoryItem storyItem, d76 d76Var, oob oobVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(oobVar.a));
        long j = this.c1;
        if (contains) {
            getStoriesController().b(oobVar.a, j, storyItem);
            a0 = uo6.a0(null, null, 2131744184, oobVar.b);
        } else {
            uob storiesController = getStoriesController();
            int i = oobVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = uo6.a0(null, null, 2131743944, oobVar.b);
        }
        b61.b0(this.k1).Q(2131623990, 36, cn.W2(a0)).j();
        d76Var.v();
    }

    public final void F1() {
        if (this.f == null) {
            try {
                int d0 = d0(d7c.s8);
                int d02 = d0(d7c.t8);
                if (d0 != this.g2 || d02 != this.h2) {
                    this.g2 = d0;
                    this.h2 = d02;
                    t7[] t7VarArr = {this.l0, this.k0, this.m0, this.n0, this.c0};
                    for (int i = 0; i < 5; i++) {
                        t7 t7Var = t7VarArr[i];
                        if (t7Var != null) {
                            t7Var.setIconColor(d0);
                            if (t7Var.getBackground() != null) {
                                d7c.G1(t7Var.getBackground(), d02, true);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    public final void G0(int i, TL_stories.StoryItem storyItem) {
        getStoriesController().b(i, this.c1, storyItem);
    }

    public final void G1() {
        kya kyaVar;
        int i = 0;
        while (true) {
            wza[] wzaVarArr = this.b0;
            if (i < wzaVarArr.length) {
                wza wzaVar = wzaVarArr[i];
                if (wzaVar != null && (kyaVar = wzaVar.h) != null && kyaVar.g0()) {
                    post(new gxa(this, (byte) 13));
                    return;
                }
                i++;
            } else {
                u0b u0bVar = this.n;
                if (u0bVar != null) {
                    u0bVar.f();
                }
                n0b n0bVar = this.s;
                if (n0bVar != null) {
                    n0bVar.f();
                }
                n0b n0bVar2 = this.w;
                if (n0bVar2 != null) {
                    n0bVar2.f();
                }
                o0b o0bVar = this.r;
                if (o0bVar != null) {
                    o0bVar.X(false);
                }
                n0b n0bVar3 = this.x;
                if (n0bVar3 != null) {
                    n0bVar3.f();
                }
                j0b j0bVar = this.y;
                if (j0bVar != null) {
                    j0bVar.f();
                }
                rza rzaVar = this.H;
                if (rzaVar != null) {
                    rzaVar.f();
                }
                kza kzaVar = this.S;
                if (kzaVar != null) {
                    kzaVar.f();
                }
                for (z0b z0bVar : this.b2.values()) {
                    z0bVar.c.f();
                }
                return;
            }
        }
    }

    public final yya H(Context context) {
        yya yyaVar = new yya(this, context, this.u1);
        int i = this.P0;
        if (i != -1) {
            yyaVar.setInitialTabId(i);
            this.P0 = -1;
        }
        yyaVar.f0 = (short) 320;
        int i3 = d7c.oi;
        int i4 = d7c.ni;
        yyaVar.P = i3;
        yyaVar.Q = i4;
        yyaVar.updateColors();
        yyaVar.setUseMinimalWidth(true);
        yyaVar.setDelegate(new zya(this));
        return yyaVar;
    }

    public final void H0(int i, TL_stories.StoryItem storyItem, String str) {
        v79 v79Var = new v79(this, i, storyItem, (byte) 10);
        uob storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.c1, arrayList);
        b61.b0(this.k1).K(2131623980, cn.W2(uo6.G(1, "StoryRemovedFromAlbumTitle", str)), uo6.M0(2131743334, null), v79Var).j();
    }

    public final void H1(wza wzaVar, boolean z) {
        boolean z2;
        Integer num = 1;
        int i = 0;
        if (wzaVar.b && this.a && !wzaVar.e()) {
            z2 = true;
        } else {
            z2 = false;
        }
        bn9 fastScroll = wzaVar.h.getFastScroll();
        ObjectAnimator objectAnimator = wzaVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            wzaVar.c.cancel();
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
                wzaVar.c = ofFloat;
                ofFloat.setDuration(150L).start();
                fastScroll.setTag(num);
            }
        } else if (fastScroll.getTag() != null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, property, fastScroll.getAlpha(), 0.0f);
            ofFloat2.addListener(new wp4(fastScroll));
            wzaVar.c = ofFloat2;
            ofFloat2.setDuration(150L).start();
            fastScroll.animate().setListener(null).cancel();
            fastScroll.setTag(null);
        }
    }

    public boolean I() {
        return this instanceof yq5;
    }

    public final void I0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.c1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        b61.b0(this.k1).G(2131623980, 5000, uo6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void I1() {
        boolean z;
        float f;
        t7 t7Var = this.k0;
        if (t7Var != null) {
            if (!this.k1.getMessagesController().I2(this.c1) && !g0()) {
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
                int i = d7c.t8;
                k3a d0 = d7c.d0(d0(i), 5, -1);
                b8c M = f8c.M(i);
                t7Var.setBackground(d0);
                f8c.j(t7Var, d0, null, M, this.u1);
            }
        }
    }

    public final void J() {
        dya dyaVar = this.O;
        if (dyaVar != null && dyaVar.h()) {
            pa9 currentPage = dyaVar.getCurrentPage();
            if (currentPage != null) {
                currentPage.b();
            }
            dyaVar.m(false, false);
        }
        gya gyaVar = this.P;
        if (gyaVar != null && gyaVar.f) {
            w1(false);
        }
    }

    public final void J0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void J1() {
        int i;
        dya dyaVar = this.O;
        if (dyaVar != null) {
            int M = cn.M(48.0f) + this.S1;
            hq3 hq3Var = this.G0;
            if (hq3Var != null) {
                i = (int) hq3Var.c(cn.M(7.0f));
            } else {
                i = 0;
            }
            dyaVar.setPaddingTop(M + i);
        }
    }

    public final boolean K(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        wza[] wzaVarArr = this.b0;
        motionEvent.offsetLocation(x - wzaVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - wzaVarArr[0].getY()) - wzaVarArr[0].h.getFastScroll().getY());
        return wzaVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public final void K0(int i, long j) {
        job A = getStoriesController().A(j, true);
        int i3 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        TLMethod_stories_deleteAlbum tLMethod_stories_deleteAlbum = new TLMethod_stories_deleteAlbum();
        tLMethod_stories_deleteAlbum.peer = cq7.w1(i3).n1(A.b);
        tLMethod_stories_deleteAlbum.album_id = ((oob) A.h.remove(c)).a;
        ConnectionsManager.getInstance(i3).sendRequest(tLMethod_stories_deleteAlbum, null);
        A.g(true);
    }

    public final boolean L(int i) {
        p0b[] p0bVarArr = this.j1.n;
        if (p0bVarArr == null) {
            return false;
        }
        p0b[] p0bVarArr2 = this.i1;
        if (i == 0) {
            p0b p0bVar = p0bVarArr2[i];
            if (!p0bVar.h) {
                int[] iArr = p0bVar.f;
                int[] iArr2 = p0bVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = p0bVarArr2[i].f;
            int[] iArr4 = p0bVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        p0bVarArr2[i].a.addAll(p0bVarArr[i].a);
        p0bVarArr2[i].c.addAll(p0bVarArr[i].c);
        for (Map.Entry entry : p0bVarArr[i].d.entrySet()) {
            p0bVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i3 = 0; i3 < 2; i3++) {
            p0bVarArr2[i].b[i3] = p0bVarArr[i].b[i3].clone();
            p0b p0bVar2 = p0bVarArr2[i];
            int[] iArr5 = p0bVar2.j;
            p0b p0bVar3 = p0bVarArr[i];
            iArr5[i3] = p0bVar3.j[i3];
            p0bVar2.i[i3] = p0bVar3.i[i3];
        }
        p0bVarArr2[i].e.addAll(p0bVarArr[i].e);
        return !p0bVarArr[i].a.isEmpty();
    }

    public final void L0(int i, String str, long j) {
        job A = getStoriesController().A(j, true);
        int i3 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((oob) A.h.get(c)).b = str;
        TLMethod_stories_updateAlbum tLMethod_stories_updateAlbum = new TLMethod_stories_updateAlbum();
        tLMethod_stories_updateAlbum.peer = cq7.w1(i3).n1(A.b);
        tLMethod_stories_updateAlbum.album_id = i;
        tLMethod_stories_updateAlbum.title = str;
        ConnectionsManager.getInstance(i3).sendRequest(tLMethod_stories_updateAlbum, null);
        A.g(true);
    }

    public final void L1(boolean z) {
        dya dyaVar;
        gya gyaVar;
        boolean z2 = true;
        B(true, true);
        yi9 yi9Var = this.j0;
        if (yi9Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.M0 && (((dyaVar = this.O) == null || !dyaVar.h()) && ((gyaVar = this.P) == null || !gyaVar.f))) {
            f = Utilities.i(this.f0 + this.g0, 1.0f, 0.0f);
        }
        yi9Var.setAlpha(f);
        if (z) {
            if (V(1.0f) <= 0.5f) {
                z2 = false;
            }
            m(z2);
        } else if (this.o0 == 2) {
            if (this.g0 <= 0.1f) {
                z2 = false;
            }
            m(z2);
        } else {
            if (this.f0 >= 0.1f) {
                z2 = false;
            }
            m(z2);
        }
    }

    public final boolean M(int i, zza zzaVar) {
        final ?? r13;
        zza zzaVar2;
        zza zzaVar3;
        boolean z;
        boolean z2;
        nob nobVar;
        TLRPC.Chat O0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        cya cyaVar;
        byte b;
        cya cyaVar2;
        int i3;
        qfb qfbVar;
        boolean w;
        String str;
        c8 c8Var;
        boolean z3;
        zza zzaVar4;
        c8 c8Var2;
        c8 c8Var3;
        z0b A1;
        boolean m0 = m0(i);
        e eVar = this.k1;
        int currentAccount = eVar.getCurrentAccount();
        cq7 w1 = cq7.w1(currentAccount);
        long j = this.c1;
        TLRPC.User b2 = w1.b2(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        if (z0(i) && h && (A1 = A1(i)) != null) {
            int i4 = A1.b;
            zzaVar.X1(2131231776, new kxa(this, i4, (byte) 0), uo6.M0(2131744251, null), false, true);
            h(zzaVar, eVar, this.c1, i4);
            zzaVar.X1(2131232813, new kxa(this, i4, (byte) 2), uo6.M0(2131744243, null), false, true);
            zzaVar.X1(2131232123, new kxa(this, i4, (byte) 3), uo6.M0(2131744249, null), true, true);
            zzaVar.y0();
            i(zzaVar);
            return true;
        }
        if (i == 14) {
            dya dyaVar = this.O;
            if (dyaVar != null) {
                pa9 currentPage = dyaVar.getCurrentPage();
                if (currentPage == null) {
                    qfbVar = null;
                } else {
                    qfbVar = currentPage.e;
                }
                if (qfbVar != null) {
                    long j3 = dyaVar.c;
                    int i5 = dyaVar.b;
                    if (j3 == yuc.h(i5).e()) {
                        w = true;
                    } else if (j3 >= 0) {
                        w = false;
                    } else {
                        w = fh2.w(5, cq7.w1(i5).O0(Long.valueOf(-j3)));
                    }
                    Runnable[] runnableArr = new Runnable[1];
                    if (!qfbVar.c) {
                        str = 0;
                        c8Var = zzaVar.X1(2131231903, new yka(qfbVar, runnableArr, (byte) 12), uo6.M0(2131750075, null), false, false);
                        z3 = true;
                    } else {
                        str = 0;
                        c8Var = null;
                        z3 = false;
                    }
                    if (dyaVar.b()) {
                        zzaVar.X1(2131231838, new gxa(this, (byte) 11), uo6.M0(2131749976, str), false, true);
                        z3 = true;
                    }
                    if (dyaVar.e.h()) {
                        if (qfbVar.i().isEmpty() && !currentPage.d) {
                            zzaVar4 = zzaVar;
                        } else {
                            zzaVar.X1(2131232813, new gxa(this, (byte) 12), uo6.M0(2131749910, str), false, true);
                            zzaVar4 = zzaVar;
                        }
                        z3 = true;
                    } else {
                        zzaVar4 = zzaVar;
                    }
                    if (z3) {
                        zzaVar4.y0();
                    }
                    c8 C0 = zzaVar4.C0(uo6.M0(2131750073, str));
                    c8 C02 = zzaVar4.C0(uo6.M0(2131750077, str));
                    c8 C03 = zzaVar4.C0(uo6.M0(2131750072, str));
                    c8 C04 = zzaVar4.C0(uo6.M0(2131750074, str));
                    if (w) {
                        zzaVar4.y0();
                        c8 C05 = zzaVar4.C0(uo6.M0(2131750079, str));
                        c8Var3 = zzaVar4.C0(uo6.M0(2131750078, str));
                        c8Var2 = C05;
                    } else {
                        c8Var2 = str;
                        c8Var3 = c8Var2;
                    }
                    qfb qfbVar2 = qfbVar;
                    qja qjaVar = new qja(c8Var, qfbVar2, C0, C02, C03, C04, w, c8Var2, c8Var3);
                    c8 c8Var4 = c8Var2;
                    c8 c8Var5 = c8Var3;
                    runnableArr[0] = qjaVar;
                    qjaVar.run();
                    ta9.l(C0, qfbVar2, runnableArr[0], 1);
                    ta9.l(C02, qfbVar2, runnableArr[0], 2);
                    ta9.l(C03, qfbVar2, runnableArr[0], 4);
                    ta9.l(C04, qfbVar2, runnableArr[0], 8);
                    if (w) {
                        ta9.l(c8Var4, qfbVar2, runnableArr[0], 256);
                        ta9.l(c8Var5, qfbVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        } else if (i == 13 && b2 != null && b2.bot && b2.bot_has_main_app && b2.bot_can_edit && (cyaVar = this.N) != null) {
            int itemsCount = cyaVar.getItemsCount();
            if (itemsCount < eVar.getMessagesController().r4.H2.f()) {
                b = 5;
                cyaVar2 = cyaVar;
                zzaVar.X1(2131232059, new gxa(this, (byte) 4), uo6.M0(2131746281, null), false, true);
            } else {
                b = 5;
                cyaVar2 = cyaVar;
            }
            if (itemsCount > 1 && !cyaVar2.d()) {
                zzaVar.X1(2131232813, new gxa(this, b), uo6.M0(2131746254, null), false, true);
            }
            if (itemsCount > 0) {
                if (cyaVar2.d()) {
                    i3 = 2131746252;
                } else {
                    i3 = 2131746253;
                }
                zzaVar.X1(2131232372, new gxa(this, (byte) 6), uo6.M0(i3, null), false, true);
            }
            if (!TextUtils.isEmpty(cyaVar2.getCurrentLang())) {
                zzaVar.X1(2131232123, new gxa(this, (byte) 7), uo6.a0(null, null, 2131746255, onc.G0(cyaVar2.getCurrentLang(), null, null)), true, true);
                return true;
            }
        } else if (i == 11) {
            zzaVar.X1(2131232128, new gxa(this, (byte) 8), uo6.M0(2131745426, null), false, true);
            zzaVar.y0();
            zzaVar.X1(2131232198, new gxa(this, (byte) 9), uo6.M0(2131754383, null), false, true);
            zzaVar.X1(2131232123, new gxa(this, (byte) 10), uo6.M0(2131751513, null), false, true);
            return true;
        } else {
            if ((i == 8 || z0(i)) && h) {
                r13 = 1;
                zzaVar2 = zzaVar;
                zzaVar2.X1(2131231778, new gxa(this, (byte) 2), uo6.M0(2131744260, null), false, true);
                zzaVar2.y0();
            } else {
                zzaVar2 = zzaVar;
                r13 = 1;
            }
            i(zzaVar2);
            if (!im3.B(j)) {
                if (b2 == null || !b2.bot) {
                    zzaVar2.X1(2131232092, new kxa(this, i, r13), uo6.M0(2131752585, null), false, true);
                    if (this.W0 != null && !y0() && (O0 = cq7.w1(currentAccount).O0(Long.valueOf(this.W0.id))) != null && (tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.edit_stories) {
                        zzaVar3 = zzaVar;
                        zzaVar3.X1(2131232066, new gxa(this, (byte) 3), uo6.M0(2131747375, null), false, true);
                    } else {
                        zzaVar3 = zzaVar;
                    }
                    p0b[] p0bVarArr = this.i1;
                    if (!m0) {
                        p0b p0bVar = p0bVarArr[0];
                        if (!p0bVar.s || !p0bVar.r) {
                            boolean[] zArr = p0bVar.i;
                            if (zArr[0] && zArr[r13] && p0bVar.l) {
                                return r13;
                            }
                        }
                    }
                    zzaVar3.y0();
                    final c8 C06 = zzaVar3.C0(uo6.M0(2131748292, null));
                    final c8 C07 = zzaVar3.C0(uo6.M0(2131748291, null));
                    if (m0) {
                        final x0b B1 = B1(i);
                        if (B1 != null && (nobVar = B1.s) != null) {
                            C06.setChecked(nobVar.n);
                            C07.setChecked(B1.s.o);
                        }
                        C06.setOnClickListener(new View.OnClickListener(this) {
                            public final a1b b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b3 = r5;
                                final x0b x0bVar = B1;
                                final c8 c8Var6 = C07;
                                final c8 c8Var7 = C06;
                                a1b a1bVar = this.b;
                                switch (b3) {
                                    case 0:
                                        a1bVar.E1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                nob nobVar2;
                                                nob nobVar3;
                                                byte b4 = r4;
                                                c8 c8Var8 = c8Var6;
                                                c8 c8Var9 = c8Var7;
                                                x0b x0bVar2 = x0bVar;
                                                switch (b4) {
                                                    case 0:
                                                        if (x0bVar2 != null && (nobVar2 = x0bVar2.s) != null) {
                                                            boolean z4 = c8Var9.getCheckView().a.q;
                                                            boolean z5 = c8Var8.getCheckView().a.q;
                                                            nobVar2.n = z4;
                                                            nobVar2.o = z5;
                                                            nobVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (x0bVar2 != null && (nobVar3 = x0bVar2.s) != null) {
                                                            boolean z6 = c8Var9.getCheckView().a.q;
                                                            boolean z7 = c8Var8.getCheckView().a.q;
                                                            nobVar3.n = z6;
                                                            nobVar3.o = z7;
                                                            nobVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        a1bVar.E1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                nob nobVar2;
                                                nob nobVar3;
                                                byte b4 = r4;
                                                c8 c8Var8 = c8Var7;
                                                c8 c8Var9 = c8Var6;
                                                x0b x0bVar2 = x0bVar;
                                                switch (b4) {
                                                    case 0:
                                                        if (x0bVar2 != null && (nobVar2 = x0bVar2.s) != null) {
                                                            boolean z4 = c8Var9.getCheckView().a.q;
                                                            boolean z5 = c8Var8.getCheckView().a.q;
                                                            nobVar2.n = z4;
                                                            nobVar2.o = z5;
                                                            nobVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (x0bVar2 != null && (nobVar3 = x0bVar2.s) != null) {
                                                            boolean z6 = c8Var9.getCheckView().a.q;
                                                            boolean z7 = c8Var8.getCheckView().a.q;
                                                            nobVar3.n = z6;
                                                            nobVar3.o = z7;
                                                            nobVar3.d(true);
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
                        C07.setOnClickListener(new View.OnClickListener(this) {
                            public final a1b b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b3 = r5;
                                final x0b x0bVar = B1;
                                final c8 c8Var6 = C06;
                                final c8 c8Var7 = C07;
                                a1b a1bVar = this.b;
                                switch (b3) {
                                    case 0:
                                        a1bVar.E1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                nob nobVar2;
                                                nob nobVar3;
                                                byte b4 = r4;
                                                c8 c8Var8 = c8Var6;
                                                c8 c8Var9 = c8Var7;
                                                x0b x0bVar2 = x0bVar;
                                                switch (b4) {
                                                    case 0:
                                                        if (x0bVar2 != null && (nobVar2 = x0bVar2.s) != null) {
                                                            boolean z4 = c8Var9.getCheckView().a.q;
                                                            boolean z5 = c8Var8.getCheckView().a.q;
                                                            nobVar2.n = z4;
                                                            nobVar2.o = z5;
                                                            nobVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (x0bVar2 != null && (nobVar3 = x0bVar2.s) != null) {
                                                            boolean z6 = c8Var9.getCheckView().a.q;
                                                            boolean z7 = c8Var8.getCheckView().a.q;
                                                            nobVar3.n = z6;
                                                            nobVar3.o = z7;
                                                            nobVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        a1bVar.E1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                nob nobVar2;
                                                nob nobVar3;
                                                byte b4 = r4;
                                                c8 c8Var8 = c8Var7;
                                                c8 c8Var9 = c8Var6;
                                                x0b x0bVar2 = x0bVar;
                                                switch (b4) {
                                                    case 0:
                                                        if (x0bVar2 != null && (nobVar2 = x0bVar2.s) != null) {
                                                            boolean z4 = c8Var9.getCheckView().a.q;
                                                            boolean z5 = c8Var8.getCheckView().a.q;
                                                            nobVar2.n = z4;
                                                            nobVar2.o = z5;
                                                            nobVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (x0bVar2 != null && (nobVar3 = x0bVar2.s) != null) {
                                                            boolean z6 = c8Var9.getCheckView().a.q;
                                                            boolean z7 = c8Var8.getCheckView().a.q;
                                                            nobVar3.n = z6;
                                                            nobVar3.o = z7;
                                                            nobVar3.d(true);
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
                        return r13;
                    }
                    byte b3 = p0bVarArr[0].q;
                    if (b3 != 0 && b3 != r13) {
                        z = false;
                    } else {
                        z = r13;
                    }
                    C06.setChecked(z);
                    byte b4 = p0bVarArr[0].q;
                    if (b4 != 0 && b4 != 2) {
                        z2 = false;
                    } else {
                        z2 = r13;
                    }
                    C07.setChecked(z2);
                    C06.setOnClickListener(new View.OnClickListener(this) {
                        public final a1b b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b5 = r4;
                            final c8 c8Var6 = C07;
                            final c8 c8Var7 = C06;
                            final a1b a1bVar = this.b;
                            switch (b5) {
                                case 0:
                                    a1bVar.E1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b6 = r4;
                                            byte b7 = 0;
                                            c8 c8Var8 = c8Var6;
                                            c8 c8Var9 = c8Var7;
                                            a1b a1bVar2 = a1bVar;
                                            switch (b6) {
                                                case 0:
                                                    a1bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    a1bVar2.y();
                                                    return;
                                                default:
                                                    a1bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    a1bVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    a1bVar.E1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b6 = r4;
                                            byte b7 = 0;
                                            c8 c8Var8 = c8Var7;
                                            c8 c8Var9 = c8Var6;
                                            a1b a1bVar2 = a1bVar;
                                            switch (b6) {
                                                case 0:
                                                    a1bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    a1bVar2.y();
                                                    return;
                                                default:
                                                    a1bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    a1bVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                            }
                        }
                    });
                    C07.setOnClickListener(new View.OnClickListener(this) {
                        public final a1b b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b5 = r13;
                            final c8 c8Var6 = C06;
                            final c8 c8Var7 = C07;
                            final a1b a1bVar = this.b;
                            switch (b5) {
                                case 0:
                                    a1bVar.E1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b6 = r4;
                                            byte b7 = 0;
                                            c8 c8Var8 = c8Var6;
                                            c8 c8Var9 = c8Var7;
                                            a1b a1bVar2 = a1bVar;
                                            switch (b6) {
                                                case 0:
                                                    a1bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    a1bVar2.y();
                                                    return;
                                                default:
                                                    a1bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    a1bVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    a1bVar.E1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b6 = r4;
                                            byte b7 = 0;
                                            c8 c8Var8 = c8Var7;
                                            c8 c8Var9 = c8Var6;
                                            a1b a1bVar2 = a1bVar;
                                            switch (b6) {
                                                case 0:
                                                    a1bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    a1bVar2.y();
                                                    return;
                                                default:
                                                    a1bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    a1bVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                            }
                        }
                    });
                    return r13;
                }
                return r13;
            }
            return r13;
        }
        return true;
    }

    public final void M0(boolean z) {
        long j = this.d;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0 && !w0()) {
            for (int i3 = 0; i3 < 4; i3++) {
                int i4 = i2[i3];
                p0b[] p0bVarArr = this.i1;
                if (!p0bVarArr[i4].h || z) {
                    long j3 = this.c1;
                    if (!im3.B(j3)) {
                        p0bVarArr[i4].h = false;
                        TLMethod_messages_getSearchResultsPositions tLMethod_messages_getSearchResultsPositions = new TLMethod_messages_getSearchResultsPositions();
                        if (i4 == 0) {
                            byte b = p0bVarArr[i4].q;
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
                        e eVar = this.k1;
                        tLMethod_messages_getSearchResultsPositions.peer = eVar.getMessagesController().n1(j3);
                        if (i != 0 && eVar.getUserConfig().e() == j3) {
                            tLMethod_messages_getSearchResultsPositions.saved_peer_id = eVar.getMessagesController().n1(j);
                        }
                        ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tLMethod_messages_getSearchResultsPositions, new t07(this, p0bVarArr[i4].p, i4, (byte) 2)), eVar.getClassGuid());
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }
    }

    public final void M1(wza wzaVar) {
        boolean z;
        boolean h1 = wzaVar.h.h1();
        if (h1) {
            wzaVar.h.setSectionsDrawBackground(this.R1);
        }
        if (this.R1 && !h1 && wzaVar.y != 15) {
            z = true;
        } else {
            z = false;
        }
        wzaVar.setDrawPageBackground(z);
        if (wzaVar.y == 15) {
            Drawable drawable = wzaVar.S;
            if (drawable == null) {
                drawable = wzaVar.getBackground();
            }
            Drawable d = s29.d(drawable, this.k1.getCurrentAccount(), this.c1, d7c.I.o());
            if (!this.R1) {
                wzaVar.setWallpaper(null);
                wzaVar.setBackground(d);
                wzaVar.setOutlineProvider(new tk((byte) 15));
                wzaVar.setClipToOutline(true);
                return;
            }
            wzaVar.setBackground(null);
            wzaVar.setClipToOutline(false);
            wzaVar.setWallpaper(d);
            return;
        }
        wzaVar.setClipToOutline(false);
        wzaVar.setBackground(null);
        wzaVar.setWallpaper(null);
    }

    public final void N(int i, un9 un9Var, boolean z) {
        a0b a0bVar;
        ArrayList arrayList = this.i1[i].e;
        int K0 = ((bi6) un9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i3 = 0;
            while (true) {
                if (i3 < arrayList.size()) {
                    if (K0 <= ((a0b) arrayList.get(i3)).b) {
                        a0bVar = (a0b) arrayList.get(i3);
                        break;
                    }
                    i3++;
                } else {
                    a0bVar = null;
                    break;
                }
            }
            if (a0bVar == null) {
                a0bVar = (a0b) y50.g(1, arrayList);
            }
            if (a0bVar != null) {
                B0(i, a0bVar.d, a0bVar.b + 1, z);
            }
        }
    }

    public final void N0(int i) {
        int i3;
        int i4 = 2;
        p0b[] p0bVarArr = this.i1;
        if (i == 0) {
            byte b = p0bVarArr[0].q;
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
        p0bVarArr[i].g = true;
        e eVar = this.k1;
        eVar.getMediaDataController().R0(this.c1, 50, 0, p0bVarArr[i].k, i3, this.d, 1, eVar.getClassGuid(), p0bVarArr[i].p, null, null);
    }

    public final void N1(wza wzaVar) {
        boolean z;
        float f;
        int i;
        float f2;
        int i3 = wzaVar.y;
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
        float f3 = i + 48;
        if (z) {
            f2 = 0.0f;
        } else {
            f2 = 12.0f;
        }
        FrameLayout.LayoutParams d = eff.d(-1, -1.0f, 119, f, f3, f2, f2);
        d.topMargin = Y(wzaVar.y) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = wzaVar.n.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        wzaVar.n.setLayoutParams(d);
    }

    public final void O(int i) {
        ((WindowManager) org.telegram.messenger.a.b.getSystemService("window")).getDefaultDisplay().getRotation();
        if (i == 0) {
            if (!cn.S1() && org.telegram.messenger.a.b.getResources().getConfiguration().orientation == 2) {
                this.r0.setTextSize(18);
            } else {
                this.r0.setTextSize(20);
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
            wza[] wzaVarArr = this.b0;
            if (i < wzaVarArr.length) {
                int childCount = wzaVarArr[i].h.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = wzaVarArr[i].h.getChildAt(i3);
                    if (childAt instanceof zwa) {
                        ((zwa) childAt).b(false, z);
                    } else if (childAt instanceof d1b) {
                        ((d1b) childAt).j(false, z);
                    } else if (childAt instanceof cxa) {
                        ((cxa) childAt).f(false, z);
                    } else if (childAt instanceof vwa) {
                        ((vwa) childAt).e(false, z);
                    } else if (childAt instanceof r13) {
                        ((r13) childAt).c(false, z);
                    } else if (childAt instanceof am3) {
                        ((am3) childAt).a0(false, z);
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
        cya cyaVar;
        if (!o0()) {
            return uo6.M0(2131752960, null);
        }
        if (z && (cyaVar = this.N) != null) {
            return cyaVar.getBotPreviewsSubtitle();
        }
        kza kzaVar = this.S;
        if (kzaVar != null && kzaVar.s != null) {
            i = 0;
            i3 = 0;
            for (int i4 = 0; i4 < kzaVar.s.i.size(); i4++) {
                qh7 qh7Var = (qh7) kzaVar.s.i.get(i4);
                TL_stories.StoryItem storyItem = qh7Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (qh7.W4(messageMedia.document)) {
                        i3++;
                    } else if (qh7Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        } else {
            i = 0;
            i3 = 0;
        }
        if (i == 0 && i3 == 0) {
            return uo6.M0(2131752960, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(uo6.G(i, "Images", new Object[0]));
        }
        if (i3 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(uo6.G(i3, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public final void P1(float f) {
        t7 t7Var = this.d0;
        if (t7Var == null) {
            return;
        }
        wza[] wzaVarArr = this.b0;
        wza wzaVar = wzaVarArr[1];
        float f2 = 0.0f;
        if (wzaVar != null && wzaVar.y == 11) {
            f2 = 0.0f + f;
        }
        int i = 0;
        wza wzaVar2 = wzaVarArr[0];
        if (wzaVar2 != null && wzaVar2.y == 11) {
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

    public final wza Q(int i) {
        int i3 = 0;
        while (true) {
            wza[] wzaVarArr = this.b0;
            if (i3 < wzaVarArr.length) {
                wza wzaVar = wzaVarArr[i3];
                if (wzaVar != null && wzaVar.y == i) {
                    return wzaVar;
                }
                i3++;
            } else {
                return null;
            }
        }
    }

    public final void Q1() {
        float f;
        float f2;
        t7 t7Var = this.d0;
        if (t7Var == null) {
            return;
        }
        boolean z = true;
        wza wzaVar = this.b0[1];
        if (wzaVar == null || wzaVar.y != 11) {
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
        scaleX.scaleY(f3).withEndAction(new rxa(this, z, (byte) 0)).setDuration(420L).setInterpolator(k93.h).start();
    }

    public final void R0() {
        nob nobVar;
        nob nobVar2;
        this.w1.a();
        kza kzaVar = this.S;
        if (kzaVar != null && (nobVar2 = kzaVar.s) != null && nobVar2 != null) {
            nobVar2.z(kzaVar.w);
        }
        mza mzaVar = this.T;
        if (mzaVar != null && (nobVar = mzaVar.s) != null && nobVar != null) {
            nobVar.z(mzaVar.w);
        }
        for (z0b z0bVar : this.b2.values()) {
            y0b y0bVar = z0bVar.c;
            nob nobVar3 = y0bVar.s;
            if (nobVar3 != null && nobVar3 != null) {
                nobVar3.z(y0bVar.w);
            }
        }
    }

    public final void R1() {
        boolean z;
        int i;
        nob nobVar;
        boolean o0 = o0();
        t7 t7Var = this.n0;
        t7 t7Var2 = this.m0;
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
                SparseArray[] sparseArrayArr = this.S0;
                if (i4 < sparseArrayArr[0].size()) {
                    qh7 qh7Var = (qh7) sparseArrayArr[0].valueAt(i4);
                    kza kzaVar = this.S;
                    if (kzaVar != null && (nobVar = kzaVar.s) != null && !nobVar.m(qh7Var.i1())) {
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
        return Utilities.j(i6, 9, (this.d1 && i == 1) ? 2 : 2);
    }

    public final void S0(int i, View view, qh7 qh7Var, int i3) {
        TLRPC.WebPage webPage;
        String str;
        char c;
        int i4;
        int i5;
        boolean z;
        if (qh7Var != null && !s0()) {
            gya gyaVar = this.P;
            if (gyaVar == null || !gyaVar.f) {
                int i6 = 0;
                boolean z2 = false;
                boolean z3 = false;
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                i6 = 0;
                String str2 = null;
                nob nobVar = null;
                if (this.r1) {
                    int i7 = 8;
                    if (i3 != 8 || p()) {
                        if (qh7.E0(qh7Var.k) == this.c1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        SparseArray[] sparseArrayArr = this.S0;
                        if (sparseArrayArr[c].indexOfKey(qh7Var.i1()) >= 0) {
                            sparseArrayArr[c].remove(qh7Var.i1());
                            if (!qh7Var.s(null, false)) {
                                this.T0--;
                            }
                        } else {
                            if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                                sparseArrayArr[c].put(qh7Var.i1(), qh7Var);
                                if (!qh7Var.s(null, false)) {
                                    this.T0++;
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
                            if (this.T0 == 0) {
                                i4 = 0;
                            } else {
                                i4 = 8;
                            }
                            this.c0.setVisibility(i4);
                            t7 t7Var = this.l0;
                            if (t7Var != null) {
                                if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14 && sparseArrayArr[0].size() == 1) {
                                    i5 = 0;
                                } else {
                                    i5 = 8;
                                }
                                t7Var.setVisibility(i5);
                            }
                            t7 t7Var2 = this.k0;
                            if (t7Var2 != null) {
                                if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                                    i7 = 0;
                                }
                                t7Var2.setVisibility(i7);
                            }
                            R1();
                        }
                        this.U0 = false;
                        if (view instanceof zwa) {
                            zwa zwaVar = (zwa) view;
                            if (sparseArrayArr[c].indexOfKey(qh7Var.i1()) >= 0) {
                                z2 = true;
                            }
                            zwaVar.b(z2, true);
                        } else if (view instanceof e1b) {
                            e1b e1bVar = (e1b) view;
                            if (sparseArrayArr[c].indexOfKey(qh7Var.i1()) >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            e1bVar.b(0, z, true);
                        } else if (view instanceof cxa) {
                            cxa cxaVar = (cxa) view;
                            if (sparseArrayArr[c].indexOfKey(qh7Var.i1()) >= 0) {
                                z3 = true;
                            }
                            cxaVar.f(z3, true);
                        } else if (view instanceof vwa) {
                            vwa vwaVar = (vwa) view;
                            if (sparseArrayArr[c].indexOfKey(qh7Var.i1()) >= 0) {
                                z4 = true;
                            }
                            vwaVar.e(z4, true);
                        } else if (view instanceof r13) {
                            r13 r13Var = (r13) view;
                            if (sparseArrayArr[c].indexOfKey(qh7Var.i1()) >= 0) {
                                z5 = true;
                            }
                            r13Var.c(z5, true);
                        } else if (view instanceof d1b) {
                            d1b d1bVar = (d1b) view;
                            if (sparseArrayArr[c].indexOfKey(qh7Var.i1()) >= 0) {
                                z6 = true;
                            }
                            d1bVar.j(z6, true);
                        }
                    } else {
                        return;
                    }
                } else {
                    nya nyaVar = this.g1;
                    p0b[] p0bVarArr = this.i1;
                    e eVar = this.k1;
                    if (i3 == 0) {
                        p0b p0bVar = p0bVarArr[i3];
                        int i8 = i - p0bVar.m;
                        if (i8 >= 0 && i8 < p0bVar.a.size()) {
                            PhotoViewer.r0().U1(null, eVar, null);
                            PhotoViewer.r0().o1(p0bVarArr[i3].a, i8, this.c1, this.V0, this.d, nyaVar);
                        }
                    } else if (i3 != 2 && i3 != 4) {
                        if (i3 == 5) {
                            PhotoViewer.r0().U1(null, eVar, null);
                            int indexOf = p0bVarArr[i3].a.indexOf(qh7Var);
                            if (indexOf < 0) {
                                PhotoViewer.r0().o1(jz6.s(qh7Var), 0, 0L, 0L, 0L, nyaVar);
                            } else {
                                PhotoViewer.r0().o1(p0bVarArr[i3].a, indexOf, this.c1, this.V0, this.d, nyaVar);
                            }
                        } else if (i3 == 1) {
                            if (view instanceof zwa) {
                                zwa zwaVar2 = (zwa) view;
                                TLRPC.Document I0 = qh7Var.I0();
                                if (zwaVar2.K) {
                                    if (qh7Var.x()) {
                                        PhotoViewer.r0().U1(null, eVar, null);
                                        int indexOf2 = p0bVarArr[i3].a.indexOf(qh7Var);
                                        if (indexOf2 < 0) {
                                            PhotoViewer.r0().o1(jz6.s(qh7Var), 0, 0L, 0L, 0L, nyaVar);
                                            return;
                                        }
                                        PhotoViewer.r0().o1(p0bVarArr[i3].a, indexOf2, this.c1, this.V0, this.d, nyaVar);
                                        return;
                                    }
                                    cn.u2(qh7Var, eVar.getParentActivity(), eVar);
                                } else if (!zwaVar2.J) {
                                    qh7 message = zwaVar2.getMessage();
                                    message.P = true;
                                    eVar.getFileLoader().a0(I0, message, 0, 0);
                                    zwaVar2.f(true);
                                } else {
                                    eVar.getFileLoader().g(I0);
                                    zwaVar2.f(true);
                                }
                            }
                        } else if (i3 == 3) {
                            try {
                                if (qh7.r1(qh7Var.k) != null) {
                                    webPage = qh7.r1(qh7Var.k).webpage;
                                } else {
                                    webPage = null;
                                }
                                if (webPage != null && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                                    if (webPage.cached_page != null) {
                                        LaunchActivity launchActivity = LaunchActivity.N1;
                                        if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(qh7Var) == null) {
                                            eVar.createArticleViewer(false).L(qh7Var, null, null, null);
                                            return;
                                        }
                                        return;
                                    }
                                    String str3 = webPage.embed_url;
                                    if (str3 != null && str3.length() != 0) {
                                        l24.E0(eVar, qh7Var, this.g1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                        return;
                                    }
                                    str = webPage.url;
                                } else {
                                    str = null;
                                }
                                if (str == null) {
                                    ArrayList arrayList = ((cxa) view).I;
                                    if (arrayList.size() > 0) {
                                        str2 = ((CharSequence) arrayList.get(0)).toString();
                                    }
                                    str = str2;
                                }
                                if (str != null) {
                                    e1(str);
                                }
                            } catch (Exception e) {
                                rk4.g(e, true);
                            }
                        } else if (m0(i3)) {
                            x0b B1 = B1(i3);
                            if (B1 != null) {
                                nobVar = B1.s;
                            }
                            if (nobVar != null) {
                                nvb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                                Context context = getContext();
                                int i1 = qh7Var.i1();
                                cpb a = cpb.a(this.b0[0].h);
                                a.e = new cka(nobVar, (byte) 3);
                                if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) {
                                    i6 = cn.M(68.0f);
                                }
                                a.s += i6;
                                orCreateStoryViewer.G(context, i1, nobVar, a);
                            } else {
                                return;
                            }
                        }
                    } else if (view instanceof vwa) {
                        ((vwa) view).a();
                    }
                }
                I1();
            }
        }
    }

    public void S1(boolean r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a1b.S1(boolean):void");
    }

    public final int T(boolean z) {
        int i;
        int i3 = this.O1 + this.U1;
        if (z) {
            i = cn.M(52.0f);
        } else {
            i = 0;
        }
        return i3 + i;
    }

    public final boolean T0(qh7 qh7Var, View view, int i, boolean z) {
        gya gyaVar;
        char c;
        int i3;
        int i4;
        final TL_stories.StoryItem storyItem;
        kza kzaVar;
        nob nobVar;
        if (!this.r1) {
            e eVar = this.k1;
            if (eVar.getParentActivity() != null && qh7Var != null && ((gyaVar = this.P) == null || !gyaVar.f)) {
                cn.x1(eVar.getParentActivity().getCurrentFocus());
                long j = this.c1;
                int i5 = 8;
                if (z && ((z0(getClosestTab()) || getClosestTab() == 8) && !this.r1)) {
                    if (view instanceof d1b) {
                        d1b d1bVar = (d1b) view;
                        d1bVar.k(d1bVar.r, d1bVar.n, true);
                    }
                    TL_stories.StoryItem storyItem2 = qh7Var.l;
                    if (storyItem2 != null) {
                        HashSet hashSet = new HashSet();
                        ArrayList<Integer> arrayList = storyItem2.albums;
                        if (arrayList != null) {
                            hashSet.addAll(arrayList);
                        }
                        boolean z0 = z0(getClosestTab());
                        d76 L = d76.L(eVar, view);
                        d76 M = L.M();
                        M.b(2131231249, uo6.M0(2131753710, null), new wq1(L, (byte) 0), false);
                        M.k();
                        d76.e(M, getStoriesController().A(j, true), hashSet, true, new pxa(this, storyItem2, L, (byte) 1), new fx0(this, hashSet, storyItem2, L, (byte) 22));
                        L.b(2131231778, uo6.M0(2131744258, null), new u30(L, M, (byte) 12), false);
                        L.k();
                        L.b(2131232372, uo6.M0(2131744242, null), new qwa(this, qh7Var, view, i, (byte) 2), false);
                        if (z0) {
                            int y1 = y1(getClosestTab());
                            String v = getStoriesController().v(y1, j);
                            L.b(2131232813, uo6.M0(2131744243, null), new kxa(this, y1, (byte) 4), false);
                            storyItem = storyItem2;
                            L.b(2131232344, uo6.M0(2131744244, null), new qwa(this, y1, storyItem, v, (byte) 3), false);
                        } else {
                            storyItem = storyItem2;
                            if (getClosestTab() == 8 && (kzaVar = this.S) != null && (nobVar = kzaVar.s) != null) {
                                if (nobVar.m(storyItem.id)) {
                                    L.b(2131231008, uo6.M0(2131744240, null), new Runnable(this) {
                                        public final a1b b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            a1b a1bVar = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, a1bVar.u1, a1bVar.getContext());
                                                    String M0 = uo6.M0(2131751410, null);
                                                    ef efVar = alertDialog$Builder.a;
                                                    efVar.V = M0;
                                                    efVar.X = uo6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(uo6.M0(2131751521, null), new yxa(a1bVar, storyItem3));
                                                    alertDialog$Builder.g(uo6.M0(2131752532, null), new wfa((byte) 11));
                                                    efVar.show();
                                                    efVar.i();
                                                    return;
                                                case 1:
                                                    a1bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    a1bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    a1bVar.I0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                } else {
                                    L.b(2131231004, uo6.M0(2131744245, null), new Runnable(this) {
                                        public final a1b b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            a1b a1bVar = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, a1bVar.u1, a1bVar.getContext());
                                                    String M0 = uo6.M0(2131751410, null);
                                                    ef efVar = alertDialog$Builder.a;
                                                    efVar.V = M0;
                                                    efVar.X = uo6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(uo6.M0(2131751521, null), new yxa(a1bVar, storyItem3));
                                                    alertDialog$Builder.g(uo6.M0(2131752532, null), new wfa((byte) 11));
                                                    efVar.show();
                                                    efVar.i();
                                                    return;
                                                case 1:
                                                    a1bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    a1bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    a1bVar.I0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                }
                            }
                            L.b(2131232066, uo6.M0(2131744250, null), new Runnable(this) {
                                public final a1b b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stories.StoryItem storyItem3 = storyItem;
                                    a1b a1bVar = this.b;
                                    switch (b) {
                                        case 0:
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, a1bVar.u1, a1bVar.getContext());
                                            String M0 = uo6.M0(2131751410, null);
                                            ef efVar = alertDialog$Builder.a;
                                            efVar.V = M0;
                                            efVar.X = uo6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                            alertDialog$Builder.j(uo6.M0(2131751521, null), new yxa(a1bVar, storyItem3));
                                            alertDialog$Builder.g(uo6.M0(2131752532, null), new wfa((byte) 11));
                                            efVar.show();
                                            efVar.i();
                                            return;
                                        case 1:
                                            a1bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                            return;
                                        case 2:
                                            a1bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                            return;
                                        default:
                                            a1bVar.I0(storyItem3);
                                            return;
                                    }
                                }
                            }, false);
                        }
                        L.b(2131232123, uo6.M0(2131751521, null), new Runnable(this) {
                            public final a1b b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r3;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                a1b a1bVar = this.b;
                                switch (b) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, a1bVar.u1, a1bVar.getContext());
                                        String M0 = uo6.M0(2131751410, null);
                                        ef efVar = alertDialog$Builder.a;
                                        efVar.V = M0;
                                        efVar.X = uo6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(uo6.M0(2131751521, null), new yxa(a1bVar, storyItem3));
                                        alertDialog$Builder.g(uo6.M0(2131752532, null), new wfa((byte) 11));
                                        efVar.show();
                                        efVar.i();
                                        return;
                                    case 1:
                                        a1bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        return;
                                    case 2:
                                        a1bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        return;
                                    default:
                                        a1bVar.I0(storyItem3);
                                        return;
                                }
                            }
                        }, true);
                        L.i = (byte) 3;
                        L.u = true;
                        L.v = true;
                        L.S = true;
                        L.T = (byte) 3;
                        Point point = cn.q;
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
                    if (qh7.E0(qh7Var.k) == j) {
                        c = 0;
                    } else {
                        c = 1;
                    }
                    SparseArray[] sparseArrayArr = this.S0;
                    sparseArrayArr[c].put(qh7Var.i1(), qh7Var);
                    if (!qh7Var.s(null, false)) {
                        this.T0++;
                    }
                    if (this.T0 == 0) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                    this.c0.setVisibility(i3);
                    t7 t7Var = this.l0;
                    if (t7Var != null) {
                        if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                            i4 = 0;
                        } else {
                            i4 = 8;
                        }
                        t7Var.setVisibility(i4);
                    }
                    t7 t7Var2 = this.k0;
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
                        ArrayList arrayList3 = this.E0;
                        if (i6 >= arrayList3.size()) {
                            break;
                        }
                        View view2 = (View) arrayList3.get(i6);
                        cn.y(view2);
                        arrayList2.add(ObjectAnimator.ofFloat(view2, View.SCALE_Y, 0.1f, 1.0f));
                        i6++;
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    this.U0 = false;
                    if (view instanceof zwa) {
                        ((zwa) view).b(true, true);
                    } else if (view instanceof e1b) {
                        ((e1b) view).b(i, true, true);
                    } else if (view instanceof cxa) {
                        ((cxa) view).f(true, true);
                    } else if (view instanceof vwa) {
                        ((vwa) view).e(true, true);
                    } else if (view instanceof r13) {
                        ((r13) view).c(true, true);
                    } else if (view instanceof d1b) {
                        ((d1b) view).j(true, true);
                    }
                    if (!this.r1) {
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
        wza wzaVar = this.b0[0];
        if (r0(wzaVar)) {
            ci5 ci5Var = wzaVar.O;
            bi5 bi5Var = ci5Var.b;
            un9 un9Var = ci5Var.a;
            if (ci5Var.e == 0 && ci5Var.c.g(i3) >= 0 && un9Var.getWidth() > 0 && un9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(un9Var.getHeight(), bi5Var.M()));
                float height2 = un9Var.getHeight() - un9Var.getPaddingBottom();
                float width = un9Var.getWidth() / 2.0f;
                if (height2 > max) {
                    height = (max + height2) / 2.0f;
                } else {
                    height = un9Var.getHeight() / 2.0f;
                }
                if (bi5Var.x(height)) {
                    di5 di5Var = ci5Var.d;
                    if (di5Var.e == 2) {
                        di5Var.e = (byte) 3;
                        di5Var.g = -1;
                        di5Var.f = -1;
                    }
                    if (ci5Var.b(width, height)) {
                        ci5Var.l(i3);
                        return;
                    }
                }
            }
        }
        this.f1[i] = i3;
        if (r0(wzaVar)) {
            wzaVar.s.x1(i3);
            wzaVar.h.e0();
            cn.Z3(wzaVar.h);
        }
    }

    public final int U(int i) {
        int i3;
        int Y = Y(i) + cn.M(54.0f) + this.S1 + this.T1 + this.e2;
        int i4 = 0;
        if (i == 9) {
            i3 = cn.M(64.0f);
        } else {
            i3 = 0;
        }
        int i5 = Y + i3;
        if (i == 0 || m0(i)) {
            i4 = cn.M(2.0f);
        }
        return i5 + i4;
    }

    public boolean U0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return false;
    }

    public final Boolean U1(View view, View view2) {
        if (!s0()) {
            wza[] wzaVarArr = this.b0;
            boolean z = false;
            wza wzaVar = wzaVarArr[0];
            if (wzaVar != null) {
                boolean m0 = m0(wzaVar.y);
                int[] iArr = this.f1;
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
                        xwa.C(S);
                    } else if (X(wzaVarArr[0].y) >= 5 || z0(wzaVarArr[0].y)) {
                        xwa.G(S);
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
        float f2 = 0.0f;
        if (n0()) {
            return 0.0f;
        }
        wza[] wzaVarArr = this.b0;
        wza wzaVar = wzaVarArr[1];
        if (wzaVar != null && h0(wzaVar.y)) {
            f2 = 0.0f + f;
        }
        wza wzaVar2 = wzaVarArr[0];
        if (wzaVar2 != null && h0(wzaVar2.y)) {
            return (1.0f - f) + f2;
        }
        return f2;
    }

    public final void V0(float f) {
        wza wzaVar;
        int i;
        int i3;
        wza wzaVar2;
        int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        wza[] wzaVarArr = this.b0;
        if (i4 != 0 || wzaVarArr[1].getVisibility() == 0) {
            if (this.a1) {
                wzaVarArr[0].setTranslationX((-f) * wzaVar2.getMeasuredWidth());
                wzaVarArr[1].setTranslationX(wzaVarArr[0].getMeasuredWidth() - (wzaVarArr[0].getMeasuredWidth() * f));
            } else {
                wzaVarArr[0].setTranslationX(wzaVar.getMeasuredWidth() * f);
                wzaVarArr[1].setTranslationX((wzaVarArr[0].getMeasuredWidth() * f) - wzaVarArr[0].getMeasuredWidth());
            }
            Z0(getTabProgress());
            float V = V(f);
            this.g0 = V;
            int i5 = 4;
            if (V != 0.0f && q() && !n0()) {
                i = 0;
            } else {
                i = 4;
            }
            this.i0.setVisibility(i);
            t7 t7Var = this.e0;
            if (t7Var != null && !q()) {
                if (y0()) {
                    i3 = 8;
                } else {
                    i3 = 4;
                }
                setSearchItemVisibility(i3);
                this.f0 = 0.0f;
            } else {
                this.f0 = W(f);
                Q1();
            }
            L1(false);
            if (i4 == 0) {
                wza wzaVar3 = wzaVarArr[0];
                wzaVarArr[0] = wzaVarArr[1];
                wzaVarArr[1] = wzaVar3;
                wzaVar3.setVisibility(8);
                if (t7Var != null && this.o0 == 2) {
                    if (y0()) {
                        i5 = 8;
                    }
                    setSearchItemVisibility(i5);
                }
                this.o0 = (byte) 0;
                v1();
            }
        }
    }

    public final Boolean V1(View view, View view2) {
        if (!s0()) {
            wza[] wzaVarArr = this.b0;
            boolean z = false;
            wza wzaVar = wzaVarArr[0];
            if (wzaVar != null) {
                if (!this.d1 || !m0(wzaVar.y)) {
                    boolean m0 = m0(wzaVarArr[0].y);
                    int[] iArr = this.f1;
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
                            xwa.C(S);
                        } else if (X(wzaVarArr[0].y) >= 5 || z0(wzaVarArr[0].y)) {
                            xwa.G(S);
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
        float f2 = 0.0f;
        if (n0()) {
            return 0.0f;
        }
        wza[] wzaVarArr = this.b0;
        wza wzaVar = wzaVarArr[1];
        if (wzaVar != null && v0(wzaVar.y) && wzaVarArr[1].y != 11) {
            f2 = 0.0f + f;
        }
        wza wzaVar2 = wzaVarArr[0];
        if (wzaVar2 != null && v0(wzaVar2.y) && wzaVarArr[0].y != 11) {
            return (1.0f - f) + f2;
        }
        return f2;
    }

    public final int X(int i) {
        x0b B1;
        nob nobVar;
        if (m0(i) && (B1 = B1(i)) != null && (nobVar = B1.s) != null) {
            return nobVar.g();
        }
        return 0;
    }

    public final int Y(int i) {
        float f;
        gya gyaVar = this.P;
        if (gyaVar != null && (z0(i) || i == 8)) {
            f = gyaVar.getVisibilityFactor() * cn.M(40.0f);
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
        v0b v0bVar = this.T.x;
        if (v0bVar != null) {
            if (z && getClosestTab() == 9) {
                z4 = true;
            } else {
                z4 = false;
            }
            v0bVar.b(z4);
        }
        v0b v0bVar2 = this.S.x;
        if (v0bVar2 != null) {
            if (z && getClosestTab() == 8) {
                z3 = true;
            } else {
                z3 = false;
            }
            v0bVar2.b(z3);
        }
        for (z0b z0bVar : this.b2.values()) {
            y0b y0bVar = z0bVar.c;
            if (y0bVar.s != null) {
                v0b v0bVar3 = y0bVar.x;
                if (z && getClosestTab() == z0bVar.a) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                v0bVar3.b(z2);
            }
        }
        t7 t7Var = this.e0;
        if (t7Var != null) {
            wya wyaVar = this.A0;
            if (wyaVar != null && wyaVar.a() && getSelectedTab() == 11) {
                i = 2131745430;
            } else {
                i = 2131745398;
            }
            t7Var.setSearchFieldHint(uo6.M0(i, null));
        }
        C();
        B(true, true);
    }

    public void Z0(float f) {
        Q0();
    }

    public final void a1(int i, long j, e eVar) {
        new vja(eVar, j, this.f1[1], new s08(this, j, i, (byte) 2)).show();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.ui));
        hashSet.add(Integer.valueOf(d7c.X5));
        hashSet.add(Integer.valueOf(d7c.si));
        hashSet.add(Integer.valueOf(d7c.ti));
        hashSet.add(Integer.valueOf(d7c.E6));
        hashSet.add(Integer.valueOf(d7c.D6));
        hashSet.add(Integer.valueOf(d7c.t6));
        hashSet.add(Integer.valueOf(d7c.kj));
        hashSet.add(Integer.valueOf(d7c.ri));
        hashSet.add(Integer.valueOf(d7c.u6));
        hashSet.add(Integer.valueOf(d7c.D7));
        hashSet.add(Integer.valueOf(d7c.T8));
        hashSet.add(Integer.valueOf(d7c.R8));
        hashSet.add(Integer.valueOf(d7c.s6));
        hashSet.add(Integer.valueOf(d7c.g6));
        hashSet.add(Integer.valueOf(d7c.di));
        hashSet.add(Integer.valueOf(d7c.Y6));
        hashSet.add(Integer.valueOf(d7c.Z6));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.r7));
        hashSet.add(Integer.valueOf(d7c.n7));
        hashSet.add(Integer.valueOf(d7c.q7));
        hashSet.add(Integer.valueOf(d7c.Vd));
        hashSet.add(Integer.valueOf(d7c.hd));
    }

    public final float b0(int i, boolean z) {
        float width = getWidth();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            wza[] wzaVarArr = this.b0;
            if (i3 >= wzaVarArr.length) {
                break;
            }
            wza wzaVar = wzaVarArr[i3];
            if (wzaVar != null) {
                int i5 = wzaVar.y;
                if ((z && i == 8 && z0(i5)) || i5 == i) {
                    i4++;
                    width = wzaVarArr[i3].getTranslationX();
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
        el.s0(eVar, uo6.M0(2131751521, null), cn.W2(uo6.a0(null, null, 2131744248, getStoriesController().v(i, j))), uo6.M0(2131751521, null), true, new g12(this, j, i, (byte) 6));
    }

    public final float c0(int i, boolean z) {
        float f = 0.0f;
        int i3 = 0;
        while (true) {
            wza[] wzaVarArr = this.b0;
            if (i3 < wzaVarArr.length) {
                wza wzaVar = wzaVarArr[i3];
                if (wzaVar != null) {
                    int i4 = wzaVar.y;
                    if ((z && i == 8 && z0(i4)) || i4 == i) {
                        f = (1.0f - Math.abs(wzaVarArr[i3].getTranslationX() / getWidth())) + f;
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
        z6c resourceProvider = eVar.getResourceProvider();
        gh ghVar = new gh(this, j, i, (byte) 6);
        Pattern pattern = el.a;
        el.O(context, eVar, uo6.M0(2131744235, null), uo6.M0(2131744234, null), uo6.M0(2131744233, null), v, 12, uo6.M0(2131745842, null), resourceProvider, ghVar);
    }

    public final int d0(int i) {
        z6c z6cVar = this.u1;
        if (z6cVar != null) {
            return z6cVar.h(i);
        }
        return d7c.v0(null, i, false);
    }

    public final void d1(int i, boolean z) {
        wza[] wzaVarArr = this.b0;
        if (wzaVarArr[0].y == i) {
            return;
        }
        wza wzaVar = wzaVarArr[1];
        wzaVar.y = i;
        wzaVar.setVisibility(0);
        j0();
        D1(true);
        this.a1 = z;
        Y0();
        m(!v0(i));
        L1(true);
    }

    @Override
    public final void didReceivedNotification(int r43, int r44, java.lang.Object... r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a1b.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        yya yyaVar = this.z0;
        if (yyaVar != null) {
            canvas.save();
            canvas.translate(yyaVar.getX(), yyaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        vya vyaVar = this.I0;
        if (vyaVar != null) {
            int i = vyaVar.a0;
            if ((i == 3 || i == 1) && this.G0 == null) {
                canvas.save();
                canvas.translate(vyaVar.getX(), vyaVar.getY());
                vyaVar.setDrawOverlay(true);
                vyaVar.draw(canvas);
                vyaVar.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.R1 && (view instanceof wza) && this.V1 < this.T1) {
            canvas.save();
            canvas.clipRect(0, -this.V1, getWidth(), getHeight() + this.U1);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        } else if (view == this.I0 && this.G0 == null) {
            canvas.save();
            wza[] wzaVarArr = this.b0;
            float top = wzaVarArr[0].getTop();
            gya gyaVar = this.P;
            if (gyaVar != null && ((i = wzaVarArr[0].y) == 8 || z0(i))) {
                top -= gyaVar.getVisualHeight();
            }
            canvas.clipRect(0.0f, top, view.getMeasuredWidth(), view.getMeasuredHeight() + top + cn.M(12.0f));
            boolean drawChild2 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild2;
        } else {
            return super.drawChild(canvas, view, j);
        }
    }

    public final void e1(String str) {
        boolean H3 = cn.H3(str);
        e eVar = this.k1;
        if (H3) {
            el.n0(eVar, str, true, true);
        } else {
            k31.u(eVar.getParentActivity(), str);
        }
    }

    public final void f(View view) {
        wza[] wzaVarArr = this.b0;
        addView(view, Math.max(indexOfChild(wzaVarArr[0]), indexOfChild(wzaVarArr[1])) + 1, eff.e(-1, 0, 48));
        view.getLayoutParams().height = 0;
    }

    public final boolean f0() {
        if (this.k1.getConnectionsManager().getConnectionState() == 3) {
            return true;
        }
        return false;
    }

    public int f1() {
        return -1;
    }

    public final SpannableStringBuilder g() {
        if (this.N1 == null) {
            this.N1 = new SpannableStringBuilder();
            boolean o0 = o0();
            SpannableStringBuilder spannableStringBuilder = this.N1;
            if (o0) {
                spannableStringBuilder.append((CharSequence) uo6.M0(2131746266, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.N1.setSpan(new nr2(2131231152, 0), 0, 1, 33);
                this.N1.append((CharSequence) "  ").append((CharSequence) uo6.M0(2131744262, null));
            }
        }
        return this.N1;
    }

    public final boolean g0() {
        SparseArray[] sparseArrayArr;
        qh7 qh7Var;
        TLRPC.Message message;
        boolean z = false;
        for (int i = 1; i >= 0; i--) {
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            while (true) {
                sparseArrayArr = this.S0;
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
                if (num.intValue() > 0 && (qh7Var = (qh7) sparseArrayArr[i].get(num.intValue())) != null && (message = qh7Var.k) != null && message.noforwards) {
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
        kza kzaVar = this.S;
        if (kzaVar != null && kzaVar.s != null) {
            e eVar = this.k1;
            if (z && arrayList.size() > eVar.getMessagesController().r4.E2.f()) {
                y50.w(uo6.G(eVar.getMessagesController().r4.E2.f(), "StoriesPinLimit", new Object[0]), b61.b0(eVar), 2131623982, 36);
                return;
            }
            nob nobVar = kzaVar.s;
            int i = nobVar.c;
            ArrayList arrayList2 = nobVar.g;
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
            if (arrayList3.size() > cq7.w1(i).r4.E2.f()) {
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
                    nobVar.d(true);
                    TLMethod_stories_togglePinnedToTop tLMethod_stories_togglePinnedToTop = new TLMethod_stories_togglePinnedToTop();
                    tLMethod_stories_togglePinnedToTop.id.addAll(arrayList2);
                    tLMethod_stories_togglePinnedToTop.peer = cq7.w1(i).n1(nobVar.d);
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_stories_togglePinnedToTop, new jj2((byte) 11));
                }
                z4 = z2;
            }
            if (z4) {
                y50.w(uo6.G(eVar.getMessagesController().r4.E2.f(), "StoriesPinLimit", new Object[0]), b61.b0(eVar), 2131623982, 36);
            } else if (z) {
                b61.b0(eVar).I(2131624071, cn.W2(uo6.G(arrayList.size(), "StoriesPinned", new Object[0])), uo6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
            } else {
                y50.w(uo6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), b61.b0(eVar), 2131624077, 36);
            }
        }
    }

    public SparseArray<qh7> getActionModeSelected() {
        return this.S0[0];
    }

    public float getBottomButtonStoriesVisibility() {
        wza wzaVar;
        wza wzaVar2;
        boolean z;
        boolean z2;
        nob nobVar;
        nob nobVar2;
        float f = 1.0f;
        wza[] wzaVarArr = this.b0;
        if (wzaVarArr != null && (wzaVar = wzaVarArr[0]) != null && (wzaVar2 = wzaVarArr[1]) != null && wzaVar.r != null && wzaVar2.r != null) {
            int i = wzaVar.y;
            int i3 = wzaVar2.y;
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
                float visibilityFactor = 1.0f - wzaVarArr[0].r.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - wzaVarArr[1].r.getVisibilityFactor();
                x0b B1 = B1(wzaVarArr[0].y);
                if (i == 8 || (B1 != null && (nobVar2 = B1.s) != null && nobVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                x0b B12 = B1(i3);
                if (i3 != 8 && (B12 == null || (nobVar = B12.s) == null || nobVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z2) {
                    f = visibilityFactor;
                }
                return cn.V1(visibilityFactor, f, Math.abs(wzaVarArr[0].getTranslationX() / wzaVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        wza[] wzaVarArr = this.b0;
        wza wzaVar = wzaVarArr[1];
        if (wzaVar != null && wzaVar.getVisibility() == 0) {
            if (this.Z0 && !this.b1) {
                return wzaVarArr[1].y;
            }
            if (Math.abs(wzaVarArr[1].getTranslationX()) < wzaVarArr[1].getMeasuredWidth() / 2.0f) {
                return wzaVarArr[1].y;
            }
        }
        return getSelectedTab();
    }

    public un9 getCurrentListView() {
        iza izaVar;
        wza wzaVar = this.b0[0];
        int i = wzaVar.y;
        if (i == 13) {
            return this.N.getCurrentListView();
        }
        if (i == 14) {
            return this.O.getCurrentListView();
        }
        if (i == 12 && (izaVar = this.M) != null) {
            return izaVar.a.E0;
        }
        return wzaVar.h;
    }

    public int getInitialTab() {
        return 0;
    }

    public int getPhotosVideosTypeFilter() {
        return this.i1[0].q;
    }

    public TextView getSaveItem() {
        return this.h0;
    }

    public t7 getSearchItem() {
        return this.e0;
    }

    public yi9 getSearchOptionsItem() {
        return this.j0;
    }

    public int getSectionContentAboveTop() {
        if (this.R1) {
            return Math.min(this.V1, this.T1);
        }
        return 0;
    }

    public int getSelectedTab() {
        int currentTabId = this.z0.getCurrentTabId();
        gya gyaVar = this.P;
        if (gyaVar != null && currentTabId == 8) {
            int currentAlbumId = gyaVar.getCurrentAlbumId();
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
            wza[] wzaVarArr = this.b0;
            if (i < wzaVarArr.length) {
                wza wzaVar = wzaVarArr[i];
                if (wzaVar != null) {
                    f = ((1.0f - Math.abs(wzaVar.getTranslationX() / getWidth())) * wzaVar.y) + f;
                }
                i++;
            } else {
                return f;
            }
        }
    }

    public ArrayList<h8c> getThemeDescriptions() {
        ArrayList<h8c> arrayList = new ArrayList<>();
        arrayList.add(new h8c(this.r0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.t6));
        int i = d7c.t8;
        arrayList.add(new h8c(this.c0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        t7 t7Var = this.l0;
        if (t7Var != null) {
            arrayList.add(new h8c(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        }
        t7 t7Var2 = this.k0;
        if (t7Var2 != null) {
            arrayList.add(new h8c(t7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        }
        Drawable[] drawableArr = {this.u0};
        int i3 = d7c.s8;
        ImageView imageView = this.t0;
        arrayList.add(new h8c(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (g8c) null, i3));
        arrayList.add(new h8c(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.s0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.X5));
        arrayList.add(new h8c(this.z0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (g8c) null, d7c.pi));
        yya yyaVar = this.z0;
        arrayList.add(new h8c(yyaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.oi));
        arrayList.add(new h8c(yyaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.ni));
        arrayList.add(new h8c(yyaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.qi));
        vya vyaVar = this.I0;
        if (vyaVar != null) {
            arrayList.add(new h8c(vyaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (g8c) null, d7c.p7));
            arrayList.add(new h8c(vyaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (g8c) null, d7c.o7));
            arrayList.add(new h8c(vyaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (g8c) null, d7c.s7));
            arrayList.add(new h8c(vyaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (g8c) null, d7c.u7));
        }
        final int i4 = 0;
        while (true) {
            wza[] wzaVarArr = this.b0;
            if (i4 < wzaVarArr.length) {
                g8c g8cVar = new g8c() {
                    @Override
                    public final void b() {
                        wza[] wzaVarArr2 = a1b.this.b0;
                        int i5 = i4;
                        kya kyaVar = wzaVarArr2[i5].h;
                        if (kyaVar != null) {
                            int childCount = kyaVar.getChildCount();
                            for (int i6 = 0; i6 < childCount; i6++) {
                                View childAt = wzaVarArr2[i5].h.getChildAt(i6);
                                if (childAt instanceof e1b) {
                                    e1b e1bVar = (e1b) childAt;
                                    for (int i7 = 0; i7 < 6; i7++) {
                                        e1bVar.a[i7].e.invalidate();
                                    }
                                } else if (childAt instanceof ub9) {
                                    ((ub9) childAt).x(0);
                                } else if (childAt instanceof vuc) {
                                    ((vuc) childAt).i(0);
                                }
                            }
                        }
                    }

                    @Override
                    public final void a(float f) {
                    }
                };
                arrayList.add(new h8c(wzaVarArr[i4].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.m8));
                arrayList.add(new h8c(wzaVarArr[i4].h, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.c6));
                arrayList.add(new h8c(wzaVarArr[i4].r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.W6));
                int i5 = d7c.b6;
                arrayList.add(new h8c(wzaVarArr[i4].h, 0, new Class[]{zn6.class}, new String[]{"progressBar"}, (Drawable[]) null, (g8c) null, i5));
                arrayList.add(new h8c(wzaVarArr[i4].h, 0, new Class[]{vuc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, g8cVar, d7c.h6));
                arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, g8cVar, d7c.I7));
                arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, g8cVar, d7c.J7));
                arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, g8cVar, d7c.K7));
                arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, g8cVar, d7c.L7));
                arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, g8cVar, d7c.M7));
                arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, g8cVar, d7c.N7));
                arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, g8cVar, d7c.O7));
                int i6 = d7c.c7;
                arrayList.add(new h8c(wzaVarArr[i4].h, 8192, new Class[]{zwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i6));
                int i7 = d7c.e7;
                arrayList.add(new h8c(wzaVarArr[i4].h, 16384, new Class[]{zwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i7));
                arrayList.add(new h8c(wzaVarArr[i4].h, 8, new Class[]{zwa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (g8c) null, d7c.ij));
                arrayList.add(new h8c(wzaVarArr[i4].h, 0, new Class[]{zn6.class}, new String[]{"progressBar"}, (Drawable[]) null, (g8c) null, i5));
                arrayList.add(new h8c(wzaVarArr[i4].h, 8192, new Class[]{vwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i6));
                arrayList.add(new h8c(wzaVarArr[i4].h, 16384, new Class[]{vwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i7));
                arrayList.add(new h8c(wzaVarArr[i4].h, 8192, new Class[]{cxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i6));
                arrayList.add(new h8c(wzaVarArr[i4].h, 16384, new Class[]{cxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i7));
                arrayList.add(new h8c(wzaVarArr[i4].h, 8192, new Class[]{e1b.class}, (Paint) null, (Drawable[]) null, g8cVar, i6));
                arrayList.add(new h8c(wzaVarArr[i4].h, 16384, new Class[]{e1b.class}, (Paint) null, (Drawable[]) null, g8cVar, i7));
                arrayList.add(new h8c(wzaVarArr[i4].h, 0, new Class[]{r13.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (g8c) null, d7c.ui));
                arrayList.add(new h8c(wzaVarArr[i4].h, 8192, new Class[]{r13.class}, (Paint) null, (Drawable[]) null, g8cVar, i6));
                arrayList.add(new h8c(wzaVarArr[i4].h, 16384, new Class[]{r13.class}, (Paint) null, (Drawable[]) null, g8cVar, i7));
                arrayList.add(new h8c(wzaVarArr[i4].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.p0}, (g8c) null, d7c.V6));
                arrayList.add(new h8c(wzaVarArr[i4].r.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.A6));
                arrayList.add(new h8c(wzaVarArr[i4].r.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.s6));
                i4++;
            } else {
                return arrayList;
            }
        }
    }

    public int getTopPanelShift() {
        return this.e2;
    }

    public final void h(zza zzaVar, e eVar, long j, int i) {
        String K;
        if (j > 0) {
            K = lvc.p(cq7.w1(eVar.getCurrentAccount()).b2(Long.valueOf(j)));
        } else {
            K = fh2.K(cq7.w1(eVar.getCurrentAccount()).O0(Long.valueOf(-j)), false);
        }
        if (K == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        jz6.w(sb, cq7.w1(eVar.getCurrentAccount()).S2, "/", K, "/a/");
        sb.append(i);
        String sb2 = sb.toString();
        zzaVar.X1(2131231770, new pxa(this, sb2, eVar, (byte) 0), uo6.M0(2131744241, null), false, true);
    }

    public final boolean h0(int i) {
        if (i != 0) {
            if (((i != 8 && !z0(i)) || !TextUtils.isEmpty(getStoriesHashtag())) && i != 9 && i != 11 && i != 13) {
                if (i != 14 || this.O == null) {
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
        wza wzaVar;
        cya cyaVar;
        int i3;
        int i4;
        int closestTab = getClosestTab();
        yya yyaVar = this.z0;
        SparseIntArray sparseIntArray = yyaVar.S;
        int i5 = yyaVar.n;
        int i6 = -1;
        if (z) {
            i = 1;
        } else {
            i = -1;
        }
        int i7 = sparseIntArray.get(i5 + i, -1);
        gya gyaVar = this.P;
        if (gyaVar != null) {
            if (!z0(closestTab) && closestTab != 8) {
                if (z0(i7) || i7 == 8) {
                    i6 = gyaVar.getCurrentAlbumId();
                }
            } else {
                n4d n4dVar = gyaVar.b;
                SparseIntArray sparseIntArray2 = n4dVar.f0;
                int i8 = n4dVar.J;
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
            if (this.e0 != null && !q()) {
                if (y0()) {
                    i3 = 8;
                } else {
                    i3 = 4;
                }
                setSearchItemVisibility(i3);
                this.f0 = 0.0f;
            } else {
                this.f0 = W(0.0f);
                P1(0.0f);
            }
            if ((!this.M0 || getSelectedTab() != 11) && (!p() || !this.r1 || (getClosestTab() != 8 && !z0(getClosestTab())))) {
                wza[] wzaVarArr = this.b0;
                wza wzaVar2 = wzaVarArr[0];
                if (wzaVar2 != null && wzaVar2.y == 13 && (cyaVar = this.N) != null) {
                    st0 st0Var = cyaVar.n;
                    if (!z) {
                    }
                }
                wza wzaVar3 = wzaVarArr[0];
                dya dyaVar = this.O;
                if (wzaVar3 != null && wzaVar3.y == 14 && dyaVar != null) {
                    st0 st0Var2 = dyaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.r1 || (wzaVar = wzaVarArr[0]) == null || wzaVar.y != 13) && ((dyaVar == null || !dyaVar.h()) && (gyaVar == null || !gyaVar.f))) {
                    L1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    j0();
                    this.n1 = false;
                    this.m1 = true;
                    this.o1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    yyaVar.setEnabled(false);
                    wza wzaVar4 = wzaVarArr[1];
                    wzaVar4.y = i7;
                    wzaVar4.setVisibility(0);
                    this.a1 = z;
                    D1(true);
                    if (z) {
                        wzaVarArr[1].setTranslationX(wzaVarArr[0].getMeasuredWidth());
                    } else {
                        wzaVarArr[1].setTranslationX(-wzaVarArr[0].getMeasuredWidth());
                    }
                    Z0(getTabProgress());
                    return true;
                }
            }
        }
        return false;
    }

    public final void i(zza zzaVar) {
        float f;
        final View[] viewArr = {zzaVar.X1(2131232453, new Runnable(this) {
            public final a1b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                a1b a1bVar = this.b;
                switch (b) {
                    case 0:
                        a1bVar.U1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        a1bVar.V1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, uo6.M0(2131748289, null), false, false), zzaVar.X1(2131232454, new Runnable(this) {
            public final a1b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                a1b a1bVar = this.b;
                switch (b) {
                    case 0:
                        a1bVar.U1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        a1bVar.V1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, uo6.M0(2131748288, null), false, false)};
        View view = viewArr[0];
        float f2 = 0.5f;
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
                f2 = 1.0f;
            }
            view4.setAlpha(f2);
        }
    }

    public final boolean i0() {
        ArrayList arrayList;
        dya dyaVar = this.O;
        if (dyaVar != null && dyaVar.h()) {
            return dyaVar.g();
        }
        gya gyaVar = this.P;
        if (gyaVar != null && gyaVar.f) {
            if (!gyaVar.a()) {
                x0b reorderingAlbumAdapter = getReorderingAlbumAdapter();
                if (reorderingAlbumAdapter != null && (arrayList = this.y1) != null && !arrayList.equals(reorderingAlbumAdapter.P())) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void j(kya kyaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = kyaVar.getChildCount();
        nt4 nt4Var = null;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = kyaVar.getChildAt(i3);
            if (childAt instanceof nt4) {
                nt4Var = childAt;
            }
        }
        if (nt4Var != null) {
            kyaVar.removeView(nt4Var);
        }
        getViewTreeObserver().addOnPreDrawListener(new cza(this, kyaVar, sparseBooleanArray, nt4Var, i));
    }

    public final void j0() {
        cn.r(this.D0);
        do1 do1Var = this.B0;
        if (do1Var.getTag() == null) {
            return;
        }
        do1Var.setTag(null);
        AnimatorSet animatorSet = this.C0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.C0 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.C0 = animatorSet2;
        animatorSet2.setDuration(180L);
        this.C0.playTogether(ObjectAnimator.ofFloat(do1Var, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(do1Var, View.TRANSLATION_Y, (-cn.M(48.0f)) + this.F0));
        this.C0.setInterpolator(k93.g);
        this.C0.addListener(new aza(this, (byte) 0));
        this.C0.start();
    }

    public final void j1(zn9 zn9Var) {
        if (zn9Var instanceof u0b) {
            ArrayList arrayList = this.v0;
            ArrayList arrayList2 = this.w0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
        } else if (zn9Var == this.x) {
            ArrayList arrayList3 = this.x0;
            ArrayList arrayList4 = this.y0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
        } else {
            j0b j0bVar = this.y;
            if (zn9Var == j0bVar) {
                j0bVar.r = null;
            }
        }
    }

    @Override
    public final void k(am3 am3Var) {
        int i;
        e eVar = this.k1;
        if (eVar != null && eVar.getMessagesController().S1().J(am3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            nvb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
            Context context = eVar.getContext();
            long dialogId = am3Var.getDialogId();
            cpb a = cpb.a((un9) am3Var.getParent());
            if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) {
                i = cn.M(68.0f);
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
        return !(this instanceof yq5);
    }

    public final void l1(int i) {
        yya yyaVar;
        if (!this.C1 && (yyaVar = this.z0) != null) {
            this.R0 = true;
            yyaVar.h(null, i, yyaVar.T.get(i));
        }
    }

    public final void m(boolean z) {
        int i;
        yi9 yi9Var = this.j0;
        if (yi9Var != null && this.M1 != z) {
            this.M1 = z;
            if (!z && yi9Var.getAnimatedDrawable().e0 < 20) {
                yi9Var.getAnimatedDrawable().L(0);
            } else {
                vi9 animatedDrawable = yi9Var.getAnimatedDrawable();
                if (this.M1) {
                    i = 50;
                } else {
                    i = 100;
                }
                animatedDrawable.L(i);
            }
            yi9Var.getAnimatedDrawable().start();
        }
    }

    public final void m1(float f, int i) {
        int i3;
        yya yyaVar = this.z0;
        if (yyaVar != null) {
            if (z0(i)) {
                i3 = 8;
            } else {
                i3 = i;
            }
            yyaVar.j(f, i3);
        }
        gya gyaVar = this.P;
        if (gyaVar != null) {
            n4d n4dVar = gyaVar.b;
            if (z0(i)) {
                n4dVar.h(f, y1(i));
            } else if (i == 8) {
                n4dVar.h(f, 0);
            }
        }
    }

    public final void n() {
        int i = this.S1;
        int i3 = this.e2;
        q1((cn.M(6.666f) + i) - m2, this.G0);
        int i4 = i + i3;
        q1(i4, this.z0);
        q1(i4, this.s0);
        q1(cn.M(52.0f) + i + i3, this.B0);
        q1(cn.M(4.0f) + i + i3, this.A0);
        q1(cn.M(48.0f) + i + i3, this.P);
        if (this.a2 != i3) {
            this.a2 = i3;
            Runnable runnable = this.Z1;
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
            wza[] wzaVarArr = this.b0;
            if (i < wzaVarArr.length) {
                wza wzaVar = wzaVarArr[i];
                if (wzaVar.y != 7 || wzaVar.h.getAdapter() == null || wzaVarArr[i].h.getAdapter().b() == 0 || this.k1.getMessagesController().S1().j.size() <= 0) {
                    i++;
                } else {
                    return;
                }
            } else {
                if (this.d == 0) {
                    oza ozaVar = this.Q;
                    ozaVar.d = chatFull;
                    ozaVar.e = arrayList;
                }
                S1(true);
                for (int i3 = 0; i3 < wzaVarArr.length; i3++) {
                    wza wzaVar2 = wzaVarArr[i3];
                    if (wzaVar2.y == 7 && wzaVar2.h.getAdapter() != null) {
                        cn.t2(wzaVarArr[i3].h);
                    }
                }
                return;
            }
        }
    }

    public final boolean o0() {
        TLRPC.User b2;
        long j = this.c1;
        if (j > 0 && (b2 = cq7.w1(this.k1.getCurrentAccount()).b2(Long.valueOf(j))) != null && b2.bot) {
            return true;
        }
        return false;
    }

    public final void o1(int i, int i3, int i4, int i5) {
        wza[] wzaVarArr;
        boolean z;
        boolean z2;
        this.R1 = true;
        this.S1 = i;
        this.T1 = i3;
        this.U1 = i4;
        this.O1 = i5;
        n();
        dya dyaVar = this.O;
        if (dyaVar != null) {
            if (dyaVar.Q != i3 || dyaVar.R != i4) {
                dyaVar.Q = i3;
                dyaVar.R = i4;
                if (i3 == 0 && i4 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                dyaVar.setClipChildren(z);
                st0 st0Var = dyaVar.h;
                if (i3 == 0 && i4 == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                st0Var.setClipChildren(z2);
                dyaVar.q();
            }
            J1();
        }
        for (wza wzaVar : this.b0) {
            if (wzaVar != null) {
                wzaVar.setClipChildren(false);
                M1(wzaVar);
                setPageOverscan(wzaVar.h);
                int paddingTop = wzaVar.h.getPaddingTop();
                kya kyaVar = wzaVar.h;
                int paddingLeft = kyaVar.getPaddingLeft();
                kya kyaVar2 = wzaVar.h;
                int U = U(wzaVar.y);
                kyaVar2.k3 = U;
                int paddingRight = wzaVar.h.getPaddingRight();
                kya kyaVar3 = wzaVar.h;
                int T = T(y0());
                kyaVar3.l3 = T;
                kyaVar.setPadding(paddingLeft, U, paddingRight, T);
                int paddingTop2 = paddingTop - wzaVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    cn.K(wzaVar.h, new jxa(wzaVar, paddingTop2, (byte) 1));
                }
                wzaVar.r.setPadding(0, i, 0, i5);
                iza izaVar = this.M;
                if (izaVar != null && izaVar.getParent() == wzaVar) {
                    q1(cn.M(56.0f) + i, izaVar);
                }
                cya cyaVar = this.N;
                if (cyaVar != null && cyaVar.getParent() == wzaVar) {
                    q1(i, cyaVar);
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
            wza[] wzaVarArr = this.b0;
            if (i < wzaVarArr.length) {
                kya kyaVar = wzaVarArr[i].h;
                if (kyaVar != null) {
                    kyaVar.getViewTreeObserver().addOnPreDrawListener(new dza(this, i, (byte) 0));
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!D() && !this.z0.L && !onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void onMeasure(int i, int i3) {
        int i4;
        a1b a1bVar;
        int i5;
        int i6;
        int size = View.MeasureSpec.getSize(i);
        qza qzaVar = this.s1;
        int i7 = 0;
        if (qzaVar.d() != null) {
            i4 = qzaVar.d().getHeight();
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
                if (childAt instanceof wza) {
                    a1bVar = this;
                    i5 = i;
                    a1bVar.measureChildWithMargins(childAt, i5, 0, View.MeasureSpec.makeMeasureSpec(i4, 1073741824), 0);
                    kya kyaVar = ((wza) childAt).h;
                    kyaVar.setPadding(kyaVar.getPaddingLeft(), kyaVar.i3, kyaVar.getPaddingRight(), kyaVar.j3);
                } else {
                    a1bVar = this;
                    i5 = i;
                    i6 = i3;
                    a1bVar.measureChildWithMargins(childAt, i5, 0, i6, 0);
                    i7++;
                    this = a1bVar;
                    i = i5;
                    i3 = i6;
                }
            } else {
                a1bVar = this;
                i5 = i;
            }
            i6 = i3;
            i7++;
            this = a1bVar;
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
        if (!this.C1) {
            e eVar = this.k1;
            if (eVar.getParentLayout() != null && !((ActionBarLayout) eVar.getParentLayout()).i() && !D() && !s0()) {
                if (motionEvent != null) {
                    VelocityTracker velocityTracker = this.q1;
                    if (velocityTracker == null) {
                        velocityTracker = VelocityTracker.obtain();
                        this.q1 = velocityTracker;
                    }
                    velocityTracker.addMovement(motionEvent);
                    ss5 ss5Var = this.t1;
                    if (ss5Var != null) {
                        ss5Var.f(true);
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 0 && !this.m1 && !this.n1) {
                    if (motionEvent.getY() >= cn.M(90.0f) + this.S1) {
                        this.l1 = motionEvent.getPointerId(0);
                        this.n1 = true;
                        this.o1 = (int) motionEvent.getX();
                        this.p1 = (int) motionEvent.getY();
                        this.q1.clear();
                        return this.m1;
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.l1) {
                    int x = (int) (motionEvent.getX() - this.o1);
                    int abs = Math.abs(((int) motionEvent.getY()) - this.p1);
                    boolean z3 = this.m1;
                    wza[] wzaVarArr = this.b0;
                    if (z3 && (!this.a1 ? x < 0 : x > 0)) {
                        if (x < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!h1(motionEvent, z)) {
                            this.n1 = true;
                            this.m1 = false;
                            wzaVarArr[0].setTranslationX(0.0f);
                            wza wzaVar = wzaVarArr[1];
                            if (this.a1) {
                                i3 = wzaVarArr[0].getMeasuredWidth();
                            } else {
                                i3 = -wzaVarArr[0].getMeasuredWidth();
                            }
                            wzaVar.setTranslationX(i3);
                            m1(0.0f, wzaVarArr[1].y);
                            Z0(getTabProgress());
                        }
                    }
                    if (this.n1 && !this.m1) {
                        if (Math.abs(x) >= cn.d1(true, 0.3f) && Math.abs(x) > abs) {
                            if (x < 0) {
                                z2 = true;
                            }
                            h1(motionEvent, z2);
                        }
                    } else if (this.m1) {
                        wzaVarArr[0].setTranslationX(x);
                        if (this.a1) {
                            wzaVarArr[1].setTranslationX(wzaVarArr[0].getMeasuredWidth() + x);
                        } else {
                            wzaVarArr[1].setTranslationX(x - wzaVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / wzaVarArr[0].getMeasuredWidth();
                        if (!q()) {
                            this.f0 = 0.0f;
                        } else {
                            this.f0 = W(abs2);
                            P1(abs2);
                            float V = V(abs2);
                            this.g0 = V;
                            if (V != 0.0f && q() && !n0()) {
                                i = 0;
                            } else {
                                i = 4;
                            }
                            this.i0.setVisibility(i);
                        }
                        L1(false);
                        m1(abs2, wzaVarArr[1].y);
                        Z0(getTabProgress());
                        Y0();
                    }
                } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.l1 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                    x1(motionEvent);
                }
                return this.m1;
            }
        }
        return false;
    }

    public final boolean p() {
        boolean o0 = o0();
        long j = this.c1;
        e eVar = this.k1;
        if (o0) {
            TLRPC.User b2 = cq7.w1(eVar.getCurrentAccount()).b2(Long.valueOf(j));
            if (b2 == null || !b2.bot || !b2.bot_can_edit) {
                return false;
            }
            return true;
        } else if (!y0()) {
            if (eVar == null || !eVar.getMessagesController().S1().g(j)) {
                return false;
            }
            return true;
        } else {
            return true;
        }
    }

    public final boolean p0() {
        e eVar;
        if (this.W0 != null && (eVar = this.k1) != null) {
            return fh2.V(eVar.getMessagesController().O0(Long.valueOf(this.W0.id)));
        }
        return false;
    }

    public final void p1(int i, boolean z) {
        this.r0.a(i, z);
        v3b v3bVar = this.f;
        if (v3bVar != null) {
            v3bVar.Z(i, z);
        }
    }

    public boolean q() {
        return !(this instanceof yq5);
    }

    public final boolean q0() {
        if (!u0()) {
            int closestTab = getClosestTab();
            if (p() && this.r1) {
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
        if (this.r1 != z) {
            this.r1 = z;
            W0();
            v3b v3bVar = this.f;
            if (v3bVar != null) {
                if (z) {
                    R1();
                    v3bVar.g0();
                } else {
                    v3bVar.M();
                }
                B(true, true);
                return;
            }
            AnimatorSet animatorSet = this.E1;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            LinearLayout linearLayout = this.s0;
            if (z) {
                linearLayout.setVisibility(0);
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.E1 = animatorSet2;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet2.playTogether(ObjectAnimator.ofFloat(linearLayout, View.ALPHA, f));
            this.E1.setDuration(180L);
            this.E1.addListener(new kta((byte) 1, this, z));
            this.E1.start();
            if (z) {
                R1();
            }
        }
    }

    public final boolean s() {
        wza wzaVar;
        wza[] wzaVarArr = this.b0;
        if (wzaVarArr != null && (wzaVar = wzaVarArr[0]) != null) {
            boolean m0 = m0(wzaVar.y);
            int i = this.f1[m0 ? 1 : 0];
            if (i != S(m0 ? 1 : 0, i, true)) {
                return true;
            }
        }
        return false;
    }

    public final boolean s0() {
        wza[] wzaVarArr = this.b0;
        if (wzaVarArr == null) {
            return false;
        }
        for (wza wzaVar : wzaVarArr) {
            if (wzaVar != null && wzaVar.e()) {
                return true;
            }
        }
        return false;
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        boolean z;
        int i;
        TLRPC.ChatFull chatFull2 = this.W0;
        if (chatFull2 != null && chatFull2.stories_pinned_available) {
            z = true;
        } else {
            z = false;
        }
        this.W0 = chatFull;
        if (chatFull != null) {
            long j = chatFull.migrated_from_chat_id;
            if (j != 0 && this.V0 == 0) {
                this.V0 = -j;
                int i3 = 0;
                while (true) {
                    p0b[] p0bVarArr = this.i1;
                    if (i3 >= p0bVarArr.length) {
                        break;
                    }
                    if (p0bVarArr[i3].b[1].size() == 0) {
                        p0b p0bVar = p0bVarArr[i3];
                        p0bVar.j[1] = this.W0.migrated_from_max_id;
                        p0bVar.i[1] = false;
                    }
                    i3++;
                }
            }
        }
        TLRPC.ChatFull chatFull3 = this.W0;
        if (chatFull3 != null && z != chatFull3.stories_pinned_available) {
            yya yyaVar = this.z0;
            if (yyaVar != null) {
                if (n0()) {
                    i = 9;
                } else {
                    i = 8;
                }
                yyaVar.setInitialTabId(i);
            }
            S1(true);
            D1(false);
        }
    }

    public void setCommonGroupsCount(int i) {
        if (this.d == 0) {
            this.O0[6] = i;
        }
        S1(true);
        z();
    }

    public void setForwardRestrictedHint(ss5 ss5Var) {
        this.t1 = ss5Var;
    }

    public void setMergeDialogId(long j) {
        this.V0 = j;
    }

    public void setNewMediaCounts(int[] iArr) {
        int[] iArr2;
        int i = 0;
        while (true) {
            iArr2 = this.O0;
            if (i > 6 || iArr2[i] >= 0) {
                break;
            }
            i++;
        }
        System.arraycopy(iArr, 0, iArr2, 0, 6);
        S1(true);
        z();
        if (this.Q0 != -1) {
            int[] iArr3 = this.j1.a;
            if (iArr3[0] >= 0 && iArr3[1] >= 0) {
                yya yyaVar = this.z0;
                int currentTabId = yyaVar.getCurrentTabId();
                if (currentTabId == this.Q0 && !this.R0 && p0() && currentTabId != yyaVar.getFirstTabId()) {
                    int firstTabId = yyaVar.getFirstTabId();
                    yyaVar.setInitialTabId(firstTabId);
                    this.b0[0].y = firstTabId;
                    D1(false);
                }
                this.Q0 = -1;
            }
        }
        if (iArr2[0] >= 0) {
            M0(false);
        }
    }

    public void setOnTopPanelShiftChanged(Runnable runnable) {
        this.Z1 = runnable;
    }

    @Override
    public final void setPadding(int i, int i3, int i4, int i5) {
        this.B1 = i3;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            wza[] wzaVarArr = this.b0;
            if (i7 >= wzaVarArr.length) {
                break;
            }
            wzaVarArr[i7].setTranslationY(this.B1);
            i7++;
        }
        hq3 hq3Var = this.G0;
        if (hq3Var != null) {
            if (hq3Var != null) {
                hq3Var.setTranslationY(this.B1);
            }
        } else {
            vya vyaVar = this.I0;
            if (vyaVar != null) {
                vyaVar.setTranslationY(cn.M(48.0f) + i3);
            }
        }
        this.F0 = i3;
        do1 do1Var = this.B0;
        if (do1Var.getTag() == null) {
            i6 = -cn.M(48.0f);
        }
        do1Var.setTranslationY(i6 + this.F0);
    }

    public void setPagesGlassEngine(ia5 ia5Var) {
        wza[] wzaVarArr;
        this.W1 = ia5Var;
        dya dyaVar = this.O;
        if (dyaVar != null) {
            dyaVar.setGlassEngine(ia5Var);
        }
        for (wza wzaVar : this.b0) {
            if (wzaVar != null) {
                wzaVar.h.setCaptureSectionsDecoratorAllowed(true);
                ia5Var.b(wzaVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.O1 != i) {
            this.O1 = i;
            wza[] wzaVarArr = this.b0;
            if (wzaVarArr != null) {
                for (wza wzaVar : wzaVarArr) {
                    if (wzaVar != null) {
                        kya kyaVar = wzaVar.h;
                        int paddingLeft = kyaVar.getPaddingLeft();
                        kya kyaVar2 = wzaVar.h;
                        int i3 = kyaVar2.i3;
                        int paddingRight = kyaVar2.getPaddingRight();
                        kya kyaVar3 = wzaVar.h;
                        int T = T(y0());
                        kyaVar3.l3 = T;
                        kyaVar.setPadding(paddingLeft, i3, paddingRight, T);
                    }
                }
            }
        }
    }

    public void setPagesVisibleOverscanTop(int i) {
        if (this.V1 != i) {
            this.V1 = i;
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
                wza[] wzaVarArr = this.b0;
                if (i < wzaVarArr.length) {
                    H1(wzaVarArr[i], true);
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public void setUserInfo(TLRPC.UserFull userFull) {
        boolean z;
        TLRPC.UserFull userFull2 = this.X0;
        if (userFull2 != null && userFull2.stories_pinned_available) {
            z = true;
        } else {
            z = false;
        }
        this.X0 = userFull;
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
        this.D1 = i;
        int i4 = 0;
        while (true) {
            wza[] wzaVarArr = this.b0;
            if (i4 >= wzaVarArr.length) {
                break;
            }
            uya uyaVar = wzaVarArr[i4].r;
            int measuredHeight = getMeasuredHeight();
            wza wzaVar = wzaVarArr[i4];
            uya uyaVar2 = wzaVar.r;
            int i5 = wzaVar.y;
            if (i5 != 8 && !z0(i5)) {
                z = false;
            } else {
                z = true;
            }
            int M2 = cn.M(48.0f) + this.S1;
            if (z) {
                i3 = cn.M(42.0f);
            } else {
                i3 = 0;
            }
            int M3 = cn.M(12.0f) + M2 + i3;
            if (uyaVar2.a.getMeasuredHeight() > 0) {
                M = uyaVar2.a.getMeasuredHeight();
            } else {
                if (z) {
                    f = 160.0f;
                } else {
                    f = 96.0f;
                }
                M = cn.M(f);
            }
            float f2 = (-(measuredHeight - Math.max(i, cn.M(30.0f) + (((M3 << 1) + M) - (uyaVar2.getPaddingTop() - uyaVar2.getPaddingBottom()))))) / 2.0f;
            uyaVar.setTranslationY(f2);
            wzaVarArr[i4].n.setTranslationY(-f2);
            i4++;
        }
        cya cyaVar = this.N;
        if (cyaVar != null) {
            cyaVar.setVisibleHeight(i);
        }
        dya dyaVar = this.O;
        if (dyaVar != null) {
            dyaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        wza wzaVar;
        wza[] wzaVarArr = this.b0;
        if (wzaVarArr != null && (wzaVar = wzaVarArr[0]) != null && (!this.d1 || !m0(wzaVar.y))) {
            boolean m0 = m0(wzaVarArr[0].y);
            int i = this.f1[m0 ? 1 : 0];
            if (i != S(m0 ? 1 : 0, i, false)) {
                return true;
            }
        }
        return false;
    }

    public final boolean t0() {
        wza[] wzaVarArr = this.b0;
        wza wzaVar = wzaVarArr[0];
        if (wzaVar == null || wzaVar.h.getFastScroll() == null || !wzaVarArr[0].h.getFastScroll().n) {
            return false;
        }
        return true;
    }

    public final void t1(int r8, boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a1b.t1(int, boolean):void");
    }

    public final boolean u0() {
        dya dyaVar = this.O;
        if (dyaVar == null || !dyaVar.h()) {
            gya gyaVar = this.P;
            if (gyaVar != null && gyaVar.f) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void u1(int i) {
        int y1 = y1(getClosestTab());
        gya gyaVar = this.P;
        if (y1 != i) {
            if (gyaVar != null) {
                gyaVar.b.f(i, gyaVar.d.i(i));
                return;
            }
            return;
        }
        gyaVar.setReorderingAlbums(true);
        z0b z1 = z1(i);
        y0b y0bVar = z1.c;
        wza Q = Q(z1.a);
        if (Q == null) {
            return;
        }
        kya kyaVar = Q.h;
        for (int i3 = 0; i3 < kyaVar.getChildCount(); i3++) {
            View childAt = kyaVar.getChildAt(i3);
            if (childAt instanceof d1b) {
                ((d1b) childAt).l(true, true);
            }
        }
        if (y0bVar != null) {
            if (!y0bVar.y) {
                y0bVar.y = true;
            }
            this.y1 = y0bVar.P();
        }
        L1(true);
    }

    @Override
    public final void updateColors() {
        wza[] wzaVarArr;
        try {
            this.v1.a(d0(d7c.X5));
            ag0 ag0Var = this.u0;
            if (ag0Var != null) {
                ag0Var.a(d0(d7c.s8));
            }
            NumberTextView numberTextView = this.r0;
            if (numberTextView != null) {
                numberTextView.setTextColor(d0(d7c.s8));
            }
            F1();
            invalidate();
            for (wza wzaVar : this.b0) {
                if (wzaVar != null && wzaVar.P) {
                    wzaVar.invalidate();
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final boolean v0(int i) {
        if (i == 7) {
            return this.s1.e0();
        }
        if (!w0() && i != 0 && !m0(i) && i != 2 && i != 5 && i != 6 && i != 11 && i != 10 && i != 13 && i != 14 && i != 15) {
            return true;
        }
        return false;
    }

    public final void v1() {
        int i = 0;
        while (true) {
            wza[] wzaVarArr = this.b0;
            if (i < wzaVarArr.length) {
                int childCount = wzaVarArr[i].h.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = wzaVarArr[i].h.getChildAt(i3);
                    if (childAt instanceof r13) {
                        ImageReceiver photoImage = ((r13) childAt).getPhotoImage();
                        if (i == 0) {
                            photoImage.x0 = true;
                            photoImage.v0(false);
                        } else {
                            photoImage.x0 = false;
                            photoImage.w0();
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
        ci5 ci5Var;
        View[] viewPages;
        cya cyaVar = this.N;
        if (cyaVar != null && (viewPages = cyaVar.n.getViewPages()) != null) {
            for (View view : viewPages) {
                if (view instanceof cu0) {
                    ((cu0) view).h.c();
                }
            }
        }
        wza[] wzaVarArr = this.b0;
        if (wzaVarArr != null) {
            for (wza wzaVar : wzaVarArr) {
                if (wzaVar != null && (ci5Var = wzaVar.O) != null) {
                    ci5Var.c();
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
        z0b z1 = z1(y1(getClosestTab()));
        y0b y0bVar = z1.c;
        if (y0bVar != null && y0bVar.s != null) {
            ArrayList P = y0bVar.P();
            ArrayList arrayList = this.y1;
            if (arrayList != null && !arrayList.equals(P)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                if (this.y1 == null || z2) {
                    y0bVar.s.C(P, true);
                }
            } else if (z2) {
                y0bVar.s.C(this.y1, false);
                y0bVar.f();
            }
        }
        this.y1 = null;
        gya gyaVar = this.P;
        if (z) {
            gyaVar.setReorderingAlbums(false);
        } else {
            gyaVar.d(false, false);
        }
        wza Q = Q(z1.a);
        if (Q != null) {
            kya kyaVar = Q.h;
            for (int i = 0; i < kyaVar.getChildCount(); i++) {
                View childAt = kyaVar.getChildAt(i);
                if (childAt instanceof d1b) {
                    ((d1b) childAt).l(false, true);
                }
            }
        }
        if (y0bVar != null && y0bVar.y) {
            y0bVar.y = false;
        }
    }

    public final void x(Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        wza[] wzaVarArr;
        un9 un9Var;
        cya cyaVar;
        iza izaVar;
        dya dyaVar;
        View[] viewPages;
        for (wza wzaVar : this.b0) {
            if (wzaVar != null && wzaVar.getVisibility() == 0) {
                if (wzaVar.S != null) {
                    RectF rectF2 = this.Y1;
                    if (r4d.c(wzaVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        wzaVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (wzaVar.y == 14 && (dyaVar = this.O) != null && dyaVar.getParent() == wzaVar) {
                    for (View view : dyaVar.h.getViewPages()) {
                        if ((view instanceof pa9) && view.getVisibility() == 0) {
                            za zaVar = ((pa9) view).f;
                            un0.a(zaVar, canvas, rectF, zaVar, viewGroup);
                        }
                    }
                } else {
                    if (wzaVar.y == 12 && (izaVar = this.M) != null && izaVar.getParent() == wzaVar) {
                        un9Var = izaVar.a.E0;
                    } else if (wzaVar.y == 13 && (cyaVar = this.N) != null && cyaVar.getParent() == wzaVar) {
                        un9Var = cyaVar.getCurrentListView();
                    } else {
                        un9Var = wzaVar.h;
                    }
                    if (un9Var != null && un9Var.getVisibility() == 0) {
                        un0.a(un9Var, canvas, rectF, un9Var, viewGroup);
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
        float f2;
        boolean z;
        float measuredWidth;
        wza wzaVar;
        wza wzaVar2;
        int measuredWidth2;
        wza wzaVar3;
        wza wzaVar4;
        boolean z2;
        VelocityTracker velocityTracker = this.q1;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000, this.J0);
            if (motionEvent != null && motionEvent.getAction() != 3) {
                f = this.q1.getXVelocity();
                f2 = this.q1.getYVelocity();
                if (!this.m1 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                    if (f < 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    h1(motionEvent, z2);
                }
            } else {
                f = 0.0f;
                f2 = 0.0f;
            }
            if (this.m1) {
                wza[] wzaVarArr = this.b0;
                float x = wzaVarArr[0].getX();
                this.Y0 = new AnimatorSet();
                if (Math.abs(x) < wzaVarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                this.b1 = z;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new nfa(this, (byte) 11));
                boolean z3 = this.b1;
                Property property = View.TRANSLATION_X;
                if (z3) {
                    measuredWidth = Math.abs(x);
                    boolean z4 = this.a1;
                    AnimatorSet animatorSet = this.Y0;
                    if (z4) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(wzaVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(wzaVarArr[1], property, wzaVar4.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(wzaVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(wzaVarArr[1], property, -wzaVar3.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = wzaVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z5 = this.a1;
                    AnimatorSet animatorSet2 = this.Y0;
                    if (z5) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(wzaVarArr[0], property, -wzaVar2.getMeasuredWidth()), ObjectAnimator.ofFloat(wzaVarArr[1], property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(wzaVarArr[0], property, wzaVar.getMeasuredWidth()), ObjectAnimator.ofFloat(wzaVarArr[1], property, 0.0f), ofFloat);
                    }
                }
                this.Y0.setInterpolator(j2);
                int measuredWidth3 = getMeasuredWidth();
                float f3 = measuredWidth3 / 2;
                float J = (cn.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth3)) * f3) + f3;
                float abs = Math.abs(f);
                if (abs > 0.0f) {
                    measuredWidth2 = Math.round(Math.abs(J / abs) * 1000.0f) << 2;
                } else {
                    measuredWidth2 = (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f);
                }
                this.Y0.setDuration(Math.max(150, Math.min(measuredWidth2, 600)));
                this.Y0.addListener(new aza(this, (byte) 1));
                this.Y0.start();
                this.Z0 = true;
                this.m1 = false;
                Y0();
            } else {
                this.n1 = false;
                setHeaderEnabled(true);
                this.z0.setEnabled(true);
            }
            VelocityTracker velocityTracker2 = this.q1;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.q1 = null;
            }
        }
    }

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a1b.y():void");
    }

    public boolean y0() {
        return false;
    }

    public final int y1(int i) {
        z0b A1 = A1(i);
        if (A1 == null) {
            return -1;
        }
        return A1.b;
    }

    public final void z() {
        int currentTabId;
        yya yyaVar = this.z0;
        if (!yyaVar.e(yyaVar.getCurrentTabId())) {
            int firstTabId = yyaVar.getFirstTabId();
            yyaVar.setInitialTabId(firstTabId);
            this.b0[0].y = firstTabId;
            D1(false);
            int[] iArr = this.j1.a;
            if (iArr[0] >= 0 && iArr[1] >= 0) {
                currentTabId = -1;
            } else {
                currentTabId = yyaVar.getCurrentTabId();
            }
            this.Q0 = currentTabId;
        }
    }

    public final z0b z1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.b2;
        z0b z0bVar = (z0b) hashMap.get(valueOf);
        if (z0bVar == null) {
            z0b z0bVar2 = new z0b(this, getContext(), i);
            hashMap.put(Integer.valueOf(i), z0bVar2);
            this.c2.put(Integer.valueOf(z0bVar2.a), Integer.valueOf(i));
            return z0bVar2;
        }
        return z0bVar;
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
    public final void o(am3 am3Var) {
    }

    @Override
    public final void u(am3 am3Var) {
    }

    @Override
    public final void v(am3 am3Var) {
    }
}
