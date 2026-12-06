package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class rr7 extends e implements vn6, ut7, w9d {
    public static final ld4 E0 = new ld4(null, 0, null);
    public final HashMap A0;
    public final int[] B0;
    public vb C0;
    public nm0 D0;
    public kl3 E;
    public float F;
    public ValueAnimator G;
    public int H;
    public gy8 I;
    public g61 J;
    public Boolean K;
    public gr7 L;
    public hta M;
    public boolean N;
    public boolean O;
    public int P;
    public int Q;
    public String R;
    public rq7 S;
    public gta T;
    public boolean U;
    public final or7 V;
    public final HashMap W;
    public final HashMap X;
    public final jr7[] Y;
    public final jd4[] Z;
    public n35 a;
    public final rq7 a0;
    public final nr7[] b;
    public final td4 b0;
    public final ArrayList c;
    public String c0;
    public final HashSet d;
    public boolean d0;
    public final HashSet e;
    public int e0;
    public boolean f;
    public int f0;
    public boolean g0;
    public boolean h;
    public boolean h0;
    public byte i0;
    public final HashSet j0;
    public final HashSet k0;
    public int l0;
    public boolean m0;
    public boolean n;
    public HashSet n0;
    public final at7 o0;
    public boolean p0;
    public boolean q0;
    public boolean r;
    public final HashSet r0;
    public boolean s;
    public final tr7[] s0;
    public d99 t0;
    public d99 u0;
    public int v0;
    public int w;
    public boolean w0;
    public os1 x;
    public boolean x0;
    public er7 y;
    public int y0;
    public uk5 z0;

    public rr7() {
        super(null);
        float f;
        this.b = new nr7[]{new nr7(), new nr7(), new nr7()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.w = fma.R0;
        this.R = "";
        boolean z = qh7.e1().getBoolean("news_expanded", false);
        this.U = z;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.V = new or7(this, f, f);
        this.W = new HashMap();
        this.X = new HashMap();
        this.Y = new jr7[3];
        this.Z = new jd4[3];
        this.a0 = new rq7(this, (byte) 12);
        this.b0 = new td4(new du3((byte) 23), new ed4(kd4.i(this.currentAccount), (byte) 0));
        this.e0 = -1;
        this.j0 = new HashSet();
        this.k0 = new HashSet();
        this.l0 = 1;
        this.o0 = new at7(this.currentAccount, new sq7(this, (byte) 6));
        this.r0 = new HashSet();
        this.s0 = new tr7[2];
        this.v0 = -1;
        this.y0 = -1;
        this.A0 = new HashMap();
        this.B0 = new int[]{-1, -1, -1};
    }

    public static String D1(TLRPC.Message message) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(k97.B0(message));
        sb.append(":");
        if (message.grouped_id != 0) {
            valueOf = "g" + message.grouped_id;
        } else {
            valueOf = Integer.valueOf(message.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static boolean O0(nr7 nr7Var) {
        ArrayList arrayList = nr7Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof TL_feed.TL_feedItemInterestCategories) {
                return true;
            }
        }
        return false;
    }

    public static boolean P0(nr7 nr7Var) {
        ArrayList arrayList = nr7Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof k97) {
                return true;
            }
        }
        return false;
    }

    public static float R0(View view, float f) {
        int height;
        if (view instanceof mc4) {
            mc4 mc4Var = (mc4) view;
            if (f < 0.0f) {
                f = mc4Var.getProgress();
            }
            height = ul.W1(Math.max(0.0f, Math.min(1.0f, f)), mc4Var.g0, mc4Var.h0);
        } else if (view instanceof vb4) {
            vb4 vb4Var = (vb4) view;
            if (f < 0.0f) {
                f = vb4Var.getProgress();
            }
            int i = vb4Var.S.p;
            int i2 = vb4Var.T.p;
            return (1.0f - vb4Var.g0) * ul.W1(Math.max(0.0f, Math.min(1.0f, f)), i, i2);
        } else {
            height = view.getHeight();
        }
        return height;
    }

    public static void U1(nr7 nr7Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = nr7Var.a;
            HashSet hashSet = nr7Var.b;
            if (i < arrayList.size()) {
                if ((arrayList.get(i) instanceof k97) && (i2 = i2 + 1) > 300) {
                    int i3 = i - 1;
                    k97 k97Var = (k97) arrayList.remove(i);
                    ArrayList arrayList2 = (ArrayList) nr7Var.c.remove(k97Var);
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            k97 k97Var2 = (k97) obj;
                            if (k97Var2 != null && k97Var2.k != null) {
                                hashSet.remove(k97.B0(k97Var2.k) + ":" + k97Var2.k.id);
                            }
                        }
                    } else if (k97Var.k != null) {
                        hashSet.remove(k97.B0(k97Var.k) + ":" + k97Var.k.id);
                    }
                    i = i3;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public static boolean V0(TL_feed.FeedPosition feedPosition, TL_feed.FeedPosition feedPosition2) {
        int i;
        int i2;
        if (feedPosition2 != null && (i = feedPosition.date) <= (i2 = feedPosition2.date)) {
            if (i != i2 || feedPosition.id <= feedPosition2.id) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static nvb a0(rr7 rr7Var) {
        return rr7Var.resourceProvider;
    }

    public static nvb b0(rr7 rr7Var) {
        return rr7Var.resourceProvider;
    }

    public static void h0(zc4 zc4Var, int i, HashSet hashSet) {
        String lowerCase;
        ArrayList arrayList = zc4Var.i;
        String l = at7.l(i);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(l);
        String l2 = at7.l(i);
        ArrayList arrayList3 = new ArrayList();
        ArrayList o = tcc.o(l2);
        int size = o.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = o.get(i3);
            i3++;
            String i4 = at7.i(((lcc) obj).a);
            if (!i4.isEmpty() && !i4.equals(l2) && !arrayList3.contains(i4)) {
                arrayList3.add(i4);
            }
        }
        String language = Locale.getDefault().getLanguage();
        if (TextUtils.isEmpty(language)) {
            lowerCase = "en";
        } else {
            lowerCase = language.toLowerCase();
        }
        if (!lowerCase.equals(l2) && !arrayList3.contains(lowerCase)) {
            arrayList3.add(0, lowerCase);
        }
        int size2 = arrayList3.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = arrayList3.get(i5);
            i5++;
            String str = (String) obj2;
            if (!arrayList2.contains(str)) {
                arrayList2.add(str);
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (!arrayList2.contains(str2)) {
                arrayList2.add(str2);
            }
        }
        int size3 = arrayList2.size();
        while (i2 < size3) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            String str3 = (String) obj3;
            String A0 = jbc.A0(jbc.F0(str3, null, null, true));
            if (A0 == null) {
                A0 = str3;
            }
            arrayList.add(new xc4(A0, str3, null));
            if (str3.equals(l) || hashSet.contains(str3)) {
                zc4Var.j.add(str3);
            }
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fg6.M0(2131747940, null).concat(" ￼"));
        ro2 ro2Var = new ro2(2131232457, 2);
        ro2Var.c(ul.M(12.0f));
        spannableStringBuilder.setSpan(ro2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        arrayList.add(new xc4(spannableStringBuilder, "more", null));
    }

    public static void j0(ViewGroup viewGroup, boolean z) {
        float f;
        ub7 ub7Var;
        viewGroup.animate().cancel();
        if (z) {
            viewGroup.setVisibility(0);
        }
        ViewPropertyAnimator animate = viewGroup.animate();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator interpolator = animate.alpha(f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(n63.h);
        if (z) {
            ub7Var = null;
        } else {
            ub7Var = new ub7(viewGroup, (byte) 11);
        }
        interpolator.withEndAction(ub7Var).start();
    }

    public static void o0(nr7 nr7Var, List list, ld4 ld4Var) {
        HashMap hashMap = nr7Var.d;
        if (ld4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(D1(message))) {
                    hashMap.put(D1(message), ld4Var);
                }
            }
        }
    }

    public static TLRPC.Message x1(ArrayList arrayList) {
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TLRPC.Message message = (TLRPC.Message) obj;
                if (message != null && !TextUtils.isEmpty(message.message)) {
                    return message;
                }
            }
            return (TLRPC.Message) arrayList.get(0);
        }
        return null;
    }

    public static String z1(int i, k97 k97Var) {
        return i + "_" + k97.B0(k97Var.k) + "_" + k97Var.f1();
    }

    public final void A0(Context context, int i) {
        nr7 nr7Var = this.b[i];
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        pr7 pr7Var = new pr7(context);
        nm0 nm0Var = this.D0;
        if (nm0Var == null) {
            n35 n35Var = new n35();
            this.a = n35Var;
            n35Var.a(getThemedColor(svb.d6));
            nm0 nm0Var2 = new nm0(n35Var, n35Var, n35Var);
            this.D0 = nm0Var2;
            nm0Var = nm0Var2;
        }
        lm0 c = nm0Var.c(pr7Var, new em0(svb.d6, this.resourceProvider), false);
        c.r(ul.M(8.0f));
        c.s(ul.M(22.0f));
        pr7Var.setBackground(c);
        pr7Var.setPadding(ul.M(11.0f), ul.M(11.0f), ul.M(11.0f), ul.M(11.0f));
        b7f.b(pr7Var, 0.02f, 1.2f);
        int i2 = svb.Hi;
        int themedColor = getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(ul.M(14.0f), 0, ul.M(16.0f), 0);
        linearLayout.setDuplicateParentStateEnabled(true);
        int M = ul.M(19.0f);
        int themedColor2 = getThemedColor(svb.Di);
        int r1 = svb.r1(0.18f, getThemedColor(i2));
        linearLayout.setBackground(svb.i0(M, M, M, M, themedColor2, r1, r1));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232454);
        imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
        linearLayout.addView(imageView, n0f.r(16, 16, 16));
        TextView textView = new TextView(context);
        textView.setTextSize(14.0f);
        textView.setTypeface(ul.o());
        textView.setSingleLine(true);
        textView.setTextColor(themedColor);
        textView.setText(fg6.M0(2131747975, null));
        linearLayout.addView(textView, n0f.t(-2, -2, 16, 5, 0, 0, 0));
        pr7Var.addView(linearLayout, n0f.e(-2, -1, 17));
        pr7Var.setOnClickListener(new w0(this, i, (byte) 14));
        pr7Var.setVisibility(4);
        pr7Var.setAlpha(0.0f);
        frameLayout.addView(pr7Var, n0f.e(-2, -1, 17));
        nr7Var.j = frameLayout;
        nr7Var.k = pr7Var;
        nr7Var.l = linearLayout;
        nr7Var.m = imageView;
        nr7Var.n = textView;
        nr7Var.o = Boolean.FALSE;
    }

    public final void A1(int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rr7.A1(int):void");
    }

    @Override
    public final q35 B() {
        return getBaseSimpleGlass().f();
    }

    public final void B0(String str) {
        int i;
        HashSet g = ks7.g(this.currentAccount);
        if (g == null) {
            g = new HashSet();
        }
        if (g.add(str)) {
            ks7.o(this.currentAccount, g);
            ks7.k(this.currentAccount, null);
        }
        n0();
        boolean[] zArr = new boolean[1];
        String F0 = jbc.F0(str, zArr, null, true);
        if (zArr[0]) {
            i = 2131754349;
        } else {
            i = 2131754348;
        }
        h41.b0(this).K(2131624105, jbc.z0(ul.U2(fg6.a0(null, null, i, F0))), fg6.M0(2131745168, null), new rq7(this, (byte) 14)).j();
    }

    public final void B1(gw1 gw1Var, int i, k97 k97Var) {
        nd4 D0 = D0(i, k97Var, "open_post", null);
        ld4 ld4Var = D0.f;
        if (ld4Var != null) {
            gw1Var.Hb = new xz0(ld4Var, new int[]{D0.d}, k97Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        gw1Var.Ib = D0;
    }

    public final String C0(int i, k97 k97Var) {
        String j;
        if (i == 0 && k97Var != null && at7.f(this.currentAccount)) {
            TLRPC.Message message = k97Var.k;
            at7 at7Var = this.o0;
            if (at7Var.k(message) != 0 && (j = at7Var.j(k97Var.k)) != null && !"?".equals(j) && jbc.F0(j, null, null, false) != null) {
                return j;
            }
        }
        return null;
    }

    public final c8 C1(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, boolean z2, int i, String str, Runnable runnable) {
        c8 c8Var = new c8(0, this.resourceProvider, getParentActivity(), z, z2);
        c8Var.k(str, i, null);
        c8Var.setMinimumWidth(160);
        c8Var.setOnClickListener(new hy5(this, runnable, (byte) 13));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        return c8Var;
    }

    public final nd4 D0(int i, k97 k97Var, String str, String str2) {
        long j;
        int f1;
        String str3;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-k97.B0(k97Var.k)));
        long B0 = k97.B0(k97Var.k);
        if (M0 != null && !M0.min) {
            j = M0.access_hash;
        } else {
            j = 0;
        }
        nr7[] nr7VarArr = this.b;
        Integer num = (Integer) nr7VarArr[i].e.get(D1(k97Var.k));
        if (num != null) {
            f1 = num.intValue();
        } else {
            f1 = k97Var.f1();
        }
        if (i == 2) {
            str3 = "search";
        } else if (i == 1) {
            str3 = "added";
        } else {
            str3 = "feed";
        }
        return new nd4(B0, j, f1, str, str2, str3, (ld4) nr7VarArr[i].d.get(D1(k97Var.k)), kd4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final LinearLayout E0(int i, Runnable runnable, Runnable runnable2) {
        boolean z;
        int i2;
        int i3;
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(ul.M(220.0f));
        linearLayout.setMinimumHeight(ul.M(64.0f));
        int themedColor = getThemedColor(svb.F8);
        int themedColor2 = getThemedColor(svb.E8);
        int themedColor3 = getThemedColor(svb.I5);
        for (int i4 = 0; i4 < 2; i4++) {
            if (i4 == 0) {
                z = true;
            } else {
                z = false;
            }
            LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
            linearLayout2.setOrientation(1);
            linearLayout2.setGravity(17);
            ImageView imageView = new ImageView(getParentActivity());
            if (z) {
                i2 = 2131232330;
            } else {
                i2 = 2131232329;
            }
            imageView.setImageResource(i2);
            imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout2.addView(imageView, n0f.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            if (z) {
                i3 = 2131747980;
            } else {
                i3 = 2131747973;
            }
            textView.setText(fg6.M0(i3, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, n0f.t(-2, -2, 1, 0, 3, 0, 0));
            float M = ul.M(i);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            float[] fArr = new float[8];
            if (z) {
                fArr[0] = M;
                fArr[1] = M;
                fArr[2] = 0.0f;
                fArr[3] = 0.0f;
                fArr[4] = 0.0f;
                fArr[5] = 0.0f;
                fArr[6] = 0.0f;
                fArr[7] = 0.0f;
            } else {
                fArr[0] = 0.0f;
                fArr[1] = 0.0f;
                fArr[2] = M;
                fArr[3] = M;
                fArr[4] = 0.0f;
                fArr[5] = 0.0f;
                fArr[6] = 0.0f;
                fArr[7] = 0.0f;
            }
            gradientDrawable.setCornerRadii(fArr);
            linearLayout2.setBackground(new RippleDrawable(ColorStateList.valueOf(themedColor3), null, gradientDrawable));
            linearLayout2.setOnClickListener(new jy2(z, runnable, runnable2, (byte) 2));
            linearLayout.addView(linearLayout2, n0f.l(1.0f, 0, -1));
        }
        return linearLayout;
    }

    public final void E1(nd4 nd4Var) {
        this.b0.b();
        String i = kd4.i(this.currentAccount);
        if (i != null) {
            kd4.e.postRunnable(new dd4(i, nd4Var, (byte) 0));
        }
    }

    public final int F0(int i) {
        nr7 nr7Var = this.b[i];
        mr7 mr7Var = nr7Var.g;
        int i2 = -1;
        if (mr7Var != null && mr7Var.getChildCount() != 0) {
            int round = Math.round(L0(i));
            for (int i3 = 0; i3 < nr7Var.g.getChildCount(); i3++) {
                View childAt = nr7Var.g.getChildAt(i3);
                nr7Var.g.getClass();
                int S = RecyclerView.S(childAt);
                if (S >= 0 && childAt.getBottom() > ul.M(1.0f) + round && (i2 < 0 || S < i2)) {
                    i2 = S;
                }
            }
        }
        return i2;
    }

    public final void F1(int i) {
        tr7 g0 = g0(i);
        if (g0 != null && !this.h) {
            int i2 = this.classGuid;
            qq7 qq7Var = new qq7(this, i, (byte) 1);
            if (!g0.g && !g0.h && g0.c.isEmpty()) {
                g0.g = true;
                TL_feed.TL_feed_getSponsoredMessages tL_feed_getSponsoredMessages = new TL_feed.TL_feed_getSponsoredMessages();
                tL_feed_getSponsoredMessages.for_you = g0.b;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(g0.a);
                int sendRequestTyped = connectionsManager.sendRequestTyped(tL_feed_getSponsoredMessages, new sc((byte) 0), new ff7(g0, qq7Var, (byte) 3));
                if (i2 != 0) {
                    connectionsManager.bindRequestToGuid(sendRequestTyped, i2);
                }
            }
        }
    }

    @Override
    public final void G() {
        u0();
        os1 os1Var = this.x;
        if (os1Var != null) {
            s1(os1Var.getCurrentPosition());
        }
    }

    public final void G0() {
        boolean z;
        if (qh7.s1(this.currentAccount).a4.getBoolean("news_pinch_done", false)) {
            return;
        }
        qh7.s1(this.currentAccount).a4.edit().putBoolean("news_pinch_done", true).apply();
        this.w0 = true;
        if (this.V.b > 0.5f) {
            z = true;
        } else {
            z = false;
        }
        this.x0 = z;
        nr7[] nr7VarArr = this.b;
        V1(nr7VarArr[0]);
        V1(nr7VarArr[1]);
    }

    public final void G1(int i) {
        TLRPC.Message message;
        if (i != 0 && i != 1) {
            return;
        }
        nr7 nr7Var = this.b[i];
        gk7 messagesStorage = getMessagesStorage();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = nr7Var.a;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            if (obj instanceof k97) {
                i2++;
                if (i2 > 300) {
                    break;
                }
                k97 k97Var = (k97) obj;
                ArrayList arrayList3 = (ArrayList) nr7Var.c.get(k97Var);
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    int size2 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList3.get(i4);
                        i4++;
                        k97 k97Var2 = (k97) obj2;
                        if (k97Var2 != null && (message = k97Var2.k) != null) {
                            arrayList.add(message);
                        }
                    }
                } else {
                    TLRPC.Message message2 = k97Var.k;
                    if (message2 != null) {
                        arrayList.add(message2);
                    }
                }
            }
        }
        TL_feed.FeedPosition feedPosition = nr7Var.G;
        TL_feed.FeedPosition feedPosition2 = nr7Var.H;
        messagesStorage.getClass();
        messagesStorage.a.b(new hc7(messagesStorage, i, new ArrayList(arrayList), feedPosition, feedPosition2, (byte) 23));
    }

    public final int H0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rr7.H0():int");
    }

    public final void H1(int i) {
        nr7 nr7Var;
        mr7 mr7Var;
        if (i >= 0) {
            nr7[] nr7VarArr = this.b;
            if (i < nr7VarArr.length && (mr7Var = (nr7Var = nr7VarArr[i]).g) != null) {
                if (mr7Var.g3.K0() < 2) {
                    nr7Var.g.C0(0);
                    return;
                }
                this.Y[i] = null;
                v07 v07Var = nr7Var.h;
                if (v07Var == null) {
                    mr7 mr7Var2 = nr7Var.g;
                    v07Var = new v07(mr7Var2, mr7Var2.g3);
                    nr7Var.h = v07Var;
                    v07Var.n = new oq7(this);
                    v07Var.r = new jy3(this, (byte) 1);
                }
                v07Var.p(1);
                nr7Var.h.o(0, 0, false, false);
            }
        }
    }

    public final void I0(int i, k97 k97Var, ArrayList arrayList) {
        String sb;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-k97.B0(k97Var.k)));
        if (TextUtils.isEmpty(se2.K(M0, false))) {
            sb = null;
        } else {
            String K = se2.K(getMessagesController().M0(Long.valueOf(-k97.B0(k97Var.k))), false);
            String k = f10.k(new StringBuilder("https://"), getMessagesController().P2, "/");
            if (!TextUtils.isEmpty(K)) {
                StringBuilder p = er8.p(k, K, "/");
                p.append(k97Var.f1());
                sb = p.toString();
            } else {
                StringBuilder l = f10.l(k, "c/");
                l.append(-k97.B0(k97Var.k));
                l.append("/");
                l.append(k97Var.f1());
                sb = l.toString();
            }
        }
        qla qlaVar = new qla(getParentActivity(), arrayList, null, se2.V(M0), sb, false, this.resourceProvider);
        qlaVar.j2 = new cq(this, i, k97Var, (byte) 10);
        showDialog(qlaVar);
    }

    public final void I1(String str) {
        boolean z;
        if (!str.equals(this.R)) {
            this.R = str;
            nr7[] nr7VarArr = this.b;
            nr7 nr7Var = nr7VarArr[2];
            rq7 rq7Var = this.S;
            if (rq7Var != null) {
                ul.r(rq7Var);
            }
            this.S = null;
            nr7Var.a.clear();
            nr7Var.b.clear();
            nr7Var.c.clear();
            nr7Var.d.clear();
            r0(2);
            nr7Var.e.clear();
            nr7Var.p = null;
            nr7Var.t = false;
            nr7Var.v = false;
            nr7Var.u = false;
            nr7Var.w = false;
            V1(nr7Var);
            if (this.N && !TextUtils.isEmpty(this.R)) {
                z = true;
            } else {
                z = false;
            }
            if (this.O != z) {
                this.O = z;
                mr7 mr7Var = nr7VarArr[2].g;
                j0(this.x, !z);
                j0(mr7Var, z);
                if (z) {
                    mr7Var.z0(0);
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
                duration.addUpdateListener(new tq7(this, (byte) 1));
                duration.start();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            rq7 rq7Var2 = new rq7(this, (byte) 1);
            this.S = rq7Var2;
            ul.f3(rq7Var2, 500L);
        }
    }

    public final int J0() {
        int i;
        ata ataVar = this.simpleActionBar;
        if (ataVar == null) {
            return a.getCurrentActionBarHeight();
        }
        if (ataVar.getOccupyStatusBar()) {
            i = ul.m;
        } else {
            i = 0;
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + i;
    }

    public final float J1(int i) {
        mr7 mr7Var;
        View m;
        int M = ul.M(48.0f);
        if (i < 0 || i >= 2 || (mr7Var = this.b[i].g) == null || mr7Var.getChildCount() == 0) {
            return 0.0f;
        }
        if (mr7Var.g3.K0() > 0 || (m = mr7Var.g3.m(0)) == null || (mr7Var.W1 && m.getTranslationY() == 0.0f)) {
            return M;
        }
        return Math.max(0.0f, Math.min(M, mr7Var.getPaddingTop() - m.getY()));
    }

    public final int K0(int i) {
        int i2;
        int i3 = this.H;
        if (H0() != 0) {
            i2 = 60;
        } else {
            i2 = 0;
        }
        int M = ul.M(i2 + 72) + i3;
        if (i == 2) {
            return Math.max(M, this.P);
        }
        return M;
    }

    public final void K1(int i, k97 k97Var, boolean z) {
        String str;
        if (z) {
            str = "feed.likePost";
        } else {
            str = "feed.dislikePost";
        }
        E1(D0(i, k97Var, str, null));
        if (z) {
            gu2.u(null, 2131747979, h41.b0(this), 2131624110, 36);
            return;
        }
        ks7.m(this.currentAccount, -k97.B0(k97Var.k), new sq7(this, (byte) 4), true);
        nr7 nr7Var = this.b[i];
        if (nr7Var.a.remove(k97Var)) {
            nr7Var.c.remove(k97Var);
            V1(nr7Var);
        }
        gu2.u(null, 2131747972, h41.b0(this), 2131624109, 36);
    }

    public final float L0(int i) {
        float J1 = J1(i);
        int J0 = J0() - ul.M(9.0f);
        return Math.max(J0(), ((ul.M(48.0f) + J0) - ul.M(4.0f)) - J1);
    }

    public final void L1(boolean z, boolean z2) {
        nr7[] nr7VarArr;
        float f;
        if (this.U != z) {
            this.U = z;
            Arrays.fill(this.B0, -1);
            X1(true);
            qh7.e1().edit().putBoolean("news_expanded", z).apply();
            N0();
            int i = 0;
            while (true) {
                nr7VarArr = this.b;
                if (i >= nr7VarArr.length) {
                    break;
                }
                jr7[] jr7VarArr = this.Y;
                if (!z2) {
                    jr7VarArr[i] = s0(i);
                } else {
                    jr7 jr7Var = jr7VarArr[i];
                    if (jr7Var != null) {
                        jr7Var.d = false;
                    }
                }
                i++;
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            for (or7 or7Var : this.W.values()) {
                or7Var.a(f);
            }
            this.V.a(f);
            if (!qh7.s1(this.currentAccount).a4.getBoolean("news_pinch_done", false) && !this.w0) {
                for (int i2 = 0; i2 < 2; i2++) {
                    V1(nr7VarArr[i2]);
                }
            }
        }
    }

    public final int M0() {
        int i;
        ata ataVar = this.simpleActionBar;
        if (ataVar != null && ataVar.getOccupyStatusBar()) {
            i = ul.m;
        } else {
            i = 0;
        }
        return ((a.getCurrentActionBarHeight() - ul.M(48.0f)) / 2) + i;
    }

    public final void M1(boolean z) {
        if (getParentLayout() != null) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof wn6) {
                    ((wn6) eVar).F.a(z, true);
                }
            }
        }
    }

    public final void N0() {
        try {
            View view = this.fragmentView;
            if (view != null) {
                view.performHapticFeedback(3, 2);
            }
        } catch (Exception unused) {
        }
    }

    public final void N1(boolean z) {
        float f;
        if (this.N == z) {
            return;
        }
        this.N = z;
        if (!z) {
            I1("");
        }
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.F;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.G = ofFloat;
        ofFloat.addUpdateListener(new tq7(this, (byte) 0));
        this.G.setDuration(350L);
        this.G.setInterpolator(n63.h);
        this.G.start();
        Y1(0, true);
        Y1(1, true);
        W1(true);
    }

    public final void O1(vb4 vb4Var) {
        int i;
        boolean z;
        final sr7 ad = vb4Var.getAd();
        if (ad != null) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = ad.b;
            String str = ad.f;
            if (this.fragmentView != null) {
                final sy5 L = sy5.L(this, vb4Var);
                sy5 M = L.M();
                c8 c8Var = null;
                M.b(2131232065, fg6.M0(2131753741, null), new uo1(L, (byte) 0), false);
                M.k();
                if (!TextUtils.isEmpty(str)) {
                    String str2 = "";
                    if (str != null) {
                        try {
                            Uri parse = Uri.parse(str);
                            if (parse.getHost() != null) {
                                str = q11.x(parse, null, null, q11.a(parse.getHost()), null);
                            }
                        } catch (Exception unused) {
                        }
                        str2 = str.replaceFirst("(?i)^https?://", "");
                    }
                    M.b(2131232212, str2, new Runnable(this) {
                        public final rr7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            sr7 sr7Var = ad;
                            sy5 sy5Var = L;
                            rr7 rr7Var = this.b;
                            switch (b) {
                                case 0:
                                    sy5Var.v();
                                    rr7Var.w1(sr7Var);
                                    return;
                                default:
                                    rr7Var.k1(sy5Var, sr7Var);
                                    return;
                            }
                        }
                    }, false);
                    View C = M.C();
                    if (C instanceof c8) {
                        c8 c8Var2 = (c8) C;
                        c8Var2.setMultiline(false);
                        tm textView = c8Var2.getTextView();
                        textView.setMaxWidth(ul.M(260.0f));
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                    }
                    if (C != null) {
                        C.setOnLongClickListener(new v0(this, ad, (byte) 3));
                    }
                }
                String str3 = ad.g;
                if (str3 != null) {
                    M.b(2131232096, str3, new ar7(this, ad, (byte) 0), false);
                }
                String str4 = ad.h;
                if (str4 != null) {
                    M.b(2131232193, str4, new ar7(this, ad, (byte) 1), false);
                }
                L.b(2131232096, fg6.M0(2131744847, null), new f20(L, M, (byte) 6), false);
                L.k();
                L.b(2131232111, fg6.M0(2131751725, null), new ar7(this, ad, (byte) 2), false);
                L.b(2131232193, fg6.M0(2131754939, null), new rq7(this, (byte) 6), false);
                if (tL_sponsoredMessage.can_report) {
                    L.b(2131232076, fg6.M0(2131745903, null), new Runnable(this) {
                        public final rr7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            sr7 sr7Var = ad;
                            sy5 sy5Var = L;
                            rr7 rr7Var = this.b;
                            switch (b) {
                                case 0:
                                    sy5Var.v();
                                    rr7Var.w1(sr7Var);
                                    return;
                                default:
                                    rr7Var.k1(sy5Var, sr7Var);
                                    return;
                            }
                        }
                    }, false);
                }
                LinearLayout linearLayout = M.I;
                if (linearLayout != null) {
                    c8 c8Var3 = null;
                    for (int i2 = 0; i2 < linearLayout.getChildCount(); i2++) {
                        if (linearLayout.getChildAt(i2) instanceof c8) {
                            if (c8Var == null) {
                                c8Var = (c8) linearLayout.getChildAt(i2);
                            }
                            c8Var3 = (c8) linearLayout.getChildAt(i2);
                        }
                    }
                    if (c8Var != null) {
                        if (c8Var == c8Var3) {
                            z = true;
                        } else {
                            z = false;
                        }
                        c8Var.n(12, true, z);
                    }
                    if (c8Var3 != null && c8Var3 != c8Var) {
                        c8Var3.n(12, false, true);
                    }
                }
                int M2 = ul.M(48.0f);
                if (tL_sponsoredMessage.can_report) {
                    i = 4;
                } else {
                    i = 3;
                }
                int M3 = ul.M(16.0f) + ul.M(8.0f) + (M2 * i);
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                int J0 = J0() + iArr[1];
                int M4 = ul.M(72.0f) + ((this.fragmentView.getRootView().getHeight() - iArr[1]) - this.fragmentView.getHeight()) + this.H;
                int width = vb4Var.getWidth();
                float f = width;
                float w = ez6.w((((this.fragmentView.getRootView().getHeight() - J0) - M4) - M3) - ul.M(16.0f), vb4Var.getHeight(), (width - ul.M(16.0f)) / f, 0.3f);
                float M5 = ul.M(22.0f) / w;
                N0();
                L.Z(new kr7(M5, w, getThemedColor(svb.d6)));
                L.y = true;
                L.z = true;
                L.D = 0.5f;
                L.l = (int) M5;
                L.k = 0;
                L.u = true;
                L.v = true;
                L.S = true;
                L.b0 = w;
                L.a0 = true;
                L.W = J0;
                L.X = M4;
                L.o0 = true;
                L.g0 = true;
                L.T = (byte) 3;
                L.d0(((1.0f - w) * f) / 2.0f, 0.0f);
                L.c0();
            }
        }
    }

    public final void P1() {
        ata ataVar;
        View backButton;
        int i;
        mr7 mr7Var;
        if (!this.h && (this.fragmentView instanceof FrameLayout) && (ataVar = this.simpleActionBar) != null && (backButton = ataVar.getBackButton()) != null && backButton.getVisibility() == 0 && backButton.isAttachedToWindow()) {
            uk5 uk5Var = this.z0;
            if (uk5Var != null) {
                uk5Var.f(true);
            }
            uk5 uk5Var2 = new uk5(getParentActivity(), 1);
            uk5Var2.q(true);
            uk5Var2.d = 3500L;
            uk5Var2.U = true;
            uk5Var2.e = true;
            uk5Var2.r(12.0f);
            uk5Var2.n(11.0f, 7.15f, 11.0f, 6.85f);
            uk5Var2.v(14.0f);
            uk5Var2.g1 = ul.O(16.0f);
            uk5Var2.E = ul.O(7.0f);
            uk5Var2.F = ul.O(6.0f);
            uk5Var2.h1 = ul.O(2.5f);
            uk5Var2.i1 = ul.O(4.0f);
            this.z0 = uk5Var2;
            uk5Var2.setPadding(Math.round(this.simpleActionBar.getLeft() + backButton.getLeft()), 0, ul.M(8.0f), 0);
            os1 os1Var = this.x;
            if (os1Var != null) {
                i = os1Var.getCurrentPosition();
            } else {
                i = 0;
            }
            nr7 nr7Var = this.b[i];
            if (Build.VERSION.SDK_INT >= 31 && (mr7Var = nr7Var.g) != null) {
                uk5Var2.V0 = mr7Var;
                uk5Var2.invalidate();
            } else {
                uk5Var2.l(getBaseSimpleGlass().c);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fg6.M0(2131747957, null));
            spannableStringBuilder.setSpan(new vfc(ul.o()), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append('\n').append((CharSequence) fg6.M0(2131747956, null));
            uk5Var2.u(spannableStringBuilder);
            uk5Var2.r0 = new sj7(this, uk5Var2, (byte) 6);
            ((FrameLayout) this.fragmentView).addView(uk5Var2, n0f.e(-1, 150, 55));
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            backButton.getLocationInWindow(iArr);
            this.fragmentView.getLocationInWindow(iArr2);
            float scaleX = ((backButton.getScaleX() * backButton.getWidth()) / 2.0f) + (iArr[0] - iArr2[0]);
            float height = backButton.getHeight() + (iArr[1] - iArr2[1]);
            uk5Var2.p(0.0f, scaleX - uk5Var2.getPaddingLeft());
            uk5Var2.setTranslationY((height - ul.O(1.67f)) + ul.M(4.0f));
            uk5Var2.w();
        }
    }

    @Override
    public final void Q() {
        int i = this.Q;
        if (this.P == i) {
            return;
        }
        this.P = i;
        W1(false);
    }

    public final rm0 Q0(boolean z) {
        float f;
        float f2;
        rm0 rm0Var = new rm0(this.resourceProvider);
        rm0Var.e = new s37((byte) 29);
        rm0Var.d(285212672, 117440511);
        rm0Var.c(536870912, 301989887);
        rm0Var.b(536870912, 83886079);
        if (z) {
            f = 1.75f;
        } else {
            f = 2.667f;
        }
        float O = ul.O(f);
        if (z) {
            f2 = 0.6f;
        } else {
            f2 = 0.85f;
        }
        float O2 = ul.O(f2);
        rm0Var.n = O;
        rm0Var.r = O2;
        float O3 = ul.O(0.4f);
        float O4 = ul.O(0.4f);
        rm0Var.f = O3;
        rm0Var.h = O4;
        return rm0Var;
    }

    public final int Q1() {
        byte b = this.i0;
        if (b != 0) {
            return b;
        }
        if (!qh7.s1(this.currentAccount).a4.getBoolean("news_src_archive_answered", false) && ks7.b(this.currentAccount) > 0) {
            return 1;
        }
        if (qh7.s1(this.currentAccount).a4.getBoolean("news_src_folders_answered", false) || ks7.d(this.currentAccount).isEmpty()) {
            return 0;
        }
        return 2;
    }

    public final HashSet R1() {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList = this.b[1].a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof k97) {
                long B0 = k97.B0(((k97) obj).k);
                if (hashSet2.add(Long.valueOf(B0)) && ks7.h(this.currentAccount, B0)) {
                    hashSet.add(Long.valueOf(B0));
                }
            }
        }
        return hashSet;
    }

    @Override
    public final View S() {
        return this.fragmentView;
    }

    public final void S0() {
        vb vbVar = this.C0;
        if (vbVar != null && vbVar.getVisibility() == 0) {
            this.C0.setVisibility(8);
            this.C0.setBackground(null);
            M1(true);
        }
    }

    public final void S1(int i) {
        mr7 mr7Var;
        if (!this.h && !this.N) {
            if (i == 0 || i == 1) {
                os1 os1Var = this.x;
                if (os1Var == null || os1Var.getCurrentPosition() == i) {
                    nr7 nr7Var = this.b[i];
                    HashSet hashSet = nr7Var.f;
                    if (!hashSet.isEmpty() && (mr7Var = nr7Var.g) != null && mr7Var.getChildCount() != 0) {
                        mr7 mr7Var2 = nr7Var.g;
                        int round = Math.round(L0(i));
                        int height = mr7Var2.getHeight() - mr7Var2.getPaddingBottom();
                        View m = mr7Var2.g3.m(0);
                        if (m == null || m.getTop() < round - ul.M(1.0f)) {
                            int i2 = -1;
                            if (mr7Var2.canScrollVertically(-1)) {
                                for (int i3 = 0; i3 < mr7Var2.getChildCount(); i3++) {
                                    View childAt = mr7Var2.getChildAt(i3);
                                    int S = RecyclerView.S(childAt);
                                    if (S >= 0 && childAt.getTop() >= round - ul.M(1.0f) && childAt.getBottom() <= ul.M(1.0f) + height && (i2 < 0 || S < i2)) {
                                        i2 = S;
                                    }
                                }
                                if (i2 >= 0) {
                                    HashSet hashSet2 = new HashSet();
                                    for (int i4 = 0; i4 < i2; i4++) {
                                        yfc G = mr7Var2.h3.G(i4);
                                        if (G != null) {
                                            Object obj = G.H;
                                            if (obj instanceof k97) {
                                                String D1 = D1(((k97) obj).k);
                                                if (hashSet.contains(D1)) {
                                                    hashSet2.add(D1);
                                                }
                                            }
                                        }
                                    }
                                    hashSet.retainAll(hashSet2);
                                    return;
                                }
                                return;
                            }
                        }
                        hashSet.clear();
                    }
                }
            }
        }
    }

    public final boolean T0(int i) {
        if (i != 2 || !TextUtils.isEmpty(this.R)) {
            nr7 nr7Var = this.b[i];
            if ((i == 2 || nr7Var.B) && nr7Var.a.isEmpty()) {
                if (i == 2 || !nr7Var.x) {
                    if (nr7Var.s || !nr7Var.t) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void T1(int i) {
        nr7 nr7Var;
        mr7 mr7Var;
        at7 at7Var;
        if (i == 0 && at7.f(this.currentAccount) && (mr7Var = (nr7Var = this.b[i]).g) != null && mr7Var.h3 != null) {
            int K0 = mr7Var.g3.K0();
            int M0 = nr7Var.g.g3.M0();
            if (K0 >= 0) {
                int size = nr7Var.g.h3.E.size();
                while (true) {
                    at7Var = this.o0;
                    if (K0 > M0 || K0 >= size) {
                        break;
                    }
                    yfc G = nr7Var.g.h3.G(K0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof k97) {
                            TLRPC.Message message = ((k97) obj).k;
                            int i2 = at7Var.a;
                            if (at7.d(message) && at7.f(i2) && !at7Var.l) {
                                ys7.b(i2).c(new vs7(at7Var, message, (byte) 1));
                            }
                        }
                    }
                    K0++;
                }
                int i3 = 0;
                for (int i4 = M0 + 1; i4 < size && i3 < 12; i4++) {
                    yfc G2 = nr7Var.g.h3.G(i4);
                    if (G2 != null) {
                        Object obj2 = G2.H;
                        if (obj2 instanceof k97) {
                            TLRPC.Message message2 = ((k97) obj2).k;
                            int i5 = at7Var.a;
                            if (at7.d(message2) && at7.f(i5) && !at7Var.l) {
                                String g = at7.g(message2);
                                if (!at7Var.c.containsKey(g) && !at7Var.d.containsKey(g)) {
                                    ys7.b(i5).c(new vs7(at7Var, message2, (byte) 0));
                                }
                            }
                            i3++;
                        }
                    }
                }
            }
        }
    }

    public final boolean U0() {
        if (!this.V.b()) {
            for (or7 or7Var : this.W.values()) {
                if (or7Var.b()) {
                    return true;
                }
            }
            for (or7 or7Var2 : this.X.values()) {
                if (or7Var2.b()) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public final void V1(nr7 nr7Var) {
        mr7 mr7Var = nr7Var.g;
        if (mr7Var != null) {
            mr7Var.h3.O(true);
        }
        if (nr7Var.g != null && at7.f(this.currentAccount)) {
            int i = 0;
            while (true) {
                nr7[] nr7VarArr = this.b;
                if (i < nr7VarArr.length) {
                    if (nr7VarArr[i] == nr7Var) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                nr7Var.g.post(new qq7(this, i, (byte) 0));
            }
        }
    }

    public final boolean W0() {
        for (nr7 nr7Var : this.b) {
            mr7 mr7Var = nr7Var.g;
            if (mr7Var != null && mr7Var.v3) {
                return true;
            }
        }
        return false;
    }

    public final void W1(boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rr7.W1(boolean):void");
    }

    @Override
    public final boolean X(MotionEvent motionEvent, boolean z) {
        if (!Y0(z) && !W0() && motionEvent.getPointerCount() <= 1) {
            if (!this.O) {
                os1 os1Var = this.x;
                if (os1Var != null && this.simpleActionBar != null && !os1Var.r()) {
                    int[] iArr = new int[2];
                    this.simpleActionBar.getLocationOnScreen(iArr);
                    if (motionEvent.getRawY() >= this.simpleActionBar.getHeight() + iArr[1] && !z && this.x.getCurrentPosition() > 0) {
                        return false;
                    }
                } else {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean X0(int i, k97 k97Var) {
        float f;
        or7 or7Var = (or7) this.W.get(z1(i, k97Var));
        if (or7Var != null) {
            f = or7Var.b;
        } else {
            f = this.V.b;
        }
        if (f > 0.5f) {
            return true;
        }
        return false;
    }

    public final void X1(boolean z) {
        int i;
        d99 d99Var;
        hta htaVar = this.M;
        if (htaVar != null) {
            if (this.U) {
                i = 2131747986;
            } else {
                i = 2131747983;
            }
            htaVar.setContentDescription(fg6.M0(i, null));
            g99 iconView = this.M.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.t0 == null) {
                d99 d99Var2 = new d99(2131624091, ul.M(24.0f), ul.M(24.0f));
                d99Var2.N(iconView);
                d99Var2.F(true);
                d99Var2.h = true;
                d99Var2.G(0);
                this.t0 = d99Var2;
                d99 d99Var3 = new d99(2131624088, ul.M(24.0f), ul.M(24.0f));
                d99Var3.N(iconView);
                d99Var3.F(true);
                d99Var3.h = true;
                d99Var3.G(0);
                this.u0 = d99Var3;
            }
            if (this.U) {
                d99Var = this.u0;
            } else {
                d99Var = this.t0;
            }
            if (z && (Build.VERSION.SDK_INT < 26 || ValueAnimator.areAnimatorsEnabled())) {
                this.t0.I(0);
                this.u0.I(0);
                iconView.setImageDrawable(d99Var);
                d99Var.start();
                return;
            }
            d99Var.stop();
            d99Var.J(d99Var.e[0] - 1, false, false);
            iconView.setImageDrawable(d99Var);
        }
    }

    public final boolean Y0(boolean z) {
        mr7 mr7Var;
        nr7 nr7Var;
        if (fg6.a0 == z) {
            boolean z2 = this.O;
            nr7[] nr7VarArr = this.b;
            if (z2) {
                nr7Var = nr7VarArr[2];
            } else {
                os1 os1Var = this.x;
                if (os1Var != null) {
                    nr7Var = nr7VarArr[os1Var.getCurrentPosition()];
                } else {
                    mr7Var = null;
                    if (!er8.A(mr7Var) && mr7Var.p3) {
                        return true;
                    }
                }
            }
            mr7Var = nr7Var.g;
            return !er8.A(mr7Var) ? false : false;
        }
        return false;
    }

    public final void Y1(int r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rr7.Y1(int, boolean):void");
    }

    public final void Z0(mr7 mr7Var) {
        this.n0 = null;
        if (this.b[1].g != mr7Var) {
            return;
        }
        mr7Var.h3.O(false);
        mr7Var.z0(0);
        mr7Var.setTranslationY(ul.M(12.0f));
        mr7Var.animate().alpha(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(n63.h).withEndAction(null).start();
        this.glassEngine.g();
    }

    public final void Z1(int i) {
        FrameLayout frameLayout;
        if ((i != 0 && i != 1) || (frameLayout = this.b[i].j) == null) {
            return;
        }
        frameLayout.setTranslationY(L0(i) - ul.M(4.0f));
    }

    public final void a1(int r29, defpackage.nr7 r30, android.content.Context r31, java.util.ArrayList r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rr7.a1(int, nr7, android.content.Context, java.util.ArrayList):void");
    }

    public final void a2(int i) {
        nr7 nr7Var;
        int f1;
        String str;
        nr7 nr7Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        mr7 mr7Var = nr7Var2.g;
        int i2 = 0;
        while (mr7Var != null && i2 < mr7Var.getChildCount()) {
            View childAt = mr7Var.getChildAt(i2);
            if (childAt instanceof mc4) {
                mc4 mc4Var = (mc4) childAt;
                if (mc4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    k97 message = mc4Var.getMessage();
                    float y = childAt.getY() + mr7Var.getTranslationY();
                    ld4 ld4Var = (ld4) nr7Var2.d.get(D1(message.k));
                    long B0 = k97.B0(message.k);
                    Integer num = (Integer) nr7Var2.e.get(D1(message.k));
                    if (num != null) {
                        f1 = num.intValue();
                    } else {
                        f1 = message.f1();
                    }
                    int i3 = f1;
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = mr7Var.getPaddingTop();
                    nr7Var = nr7Var2;
                    float height2 = mr7Var.getHeight() - Math.max(mr7Var.getPaddingBottom(), this.P);
                    if (ld4Var == null) {
                        ld4Var = E0;
                    }
                    k97 message2 = mc4Var.getMessage();
                    if (!X0(i, message2)) {
                        str = "card";
                    } else {
                        or7 or7Var = (or7) this.X.get(z1(i, message2));
                        if (mc4Var.U && mc4Var.C0 > mc4Var.D0 && (or7Var == null || or7Var.b < 1.0f)) {
                            str = "cut";
                        } else {
                            str = "whole";
                        }
                    }
                    md4 a = ste.a(B0, i3, j, y, height, paddingTop, height2, new ld4(ld4Var.a, ld4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    nr7Var2 = nr7Var;
                }
            }
            nr7Var = nr7Var2;
            i2++;
            nr7Var2 = nr7Var;
        }
        this.Z[i].a.d(arrayList);
    }

    public final void b1(int r29, defpackage.nr7 r30, defpackage.yfc r31, android.view.View r32, java.lang.Float r33, java.lang.Float r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rr7.b1(int, nr7, yfc, android.view.View, java.lang.Float, java.lang.Float):void");
    }

    public final void b2() {
        os1 os1Var;
        int i;
        int i2;
        float f;
        View view;
        int i3;
        if (this.E != null && (os1Var = this.x) != null) {
            int currentPosition = os1Var.getCurrentPosition();
            float positionAnimated = this.x.getPositionAnimated();
            float f2 = currentPosition;
            float abs = Math.abs(positionAnimated - f2);
            if (positionAnimated > f2) {
                i = currentPosition + 1;
            } else {
                i = currentPosition - 1;
            }
            float T1 = ul.T1(J1(currentPosition), J1(i), abs);
            float J0 = (J0() - ul.M(9.0f)) - T1;
            float M0 = M0();
            this.E.setTranslationY(ul.T1(J0, M0, this.F));
            this.x.setTranslationY((M0 - J0) * this.F);
            float T12 = ul.T1(1.0f - (T1 / ul.M(48.0f)), 1.0f, this.F);
            this.E.setAlpha(T12);
            kl3 kl3Var = this.E;
            int i4 = 4;
            if (T12 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            kl3Var.setVisibility(i2);
            this.E.setBlurredBackgroundVisibility(this.F);
            kl3 kl3Var2 = this.E;
            if (this.F > 0.0f) {
                f = ul.M(1.0f);
            } else {
                f = 0.0f;
            }
            kl3Var2.setTranslationZ(f);
            float f3 = 1.0f - this.F;
            er7 er7Var = this.y;
            if (er7Var != null) {
                er7Var.setAlpha(f3);
            }
            gta gtaVar = this.T;
            if (gtaVar != null) {
                gtaVar.setAlpha(f3);
                gta gtaVar2 = this.T;
                if (f3 > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
                gtaVar2.setVisibility(i3);
                ata ataVar = this.simpleActionBar;
                if (ataVar != null) {
                    ataVar.setMenuPillAlpha(f3);
                }
            }
            ata ataVar2 = this.simpleActionBar;
            if (ataVar2 != null) {
                view = ataVar2.getBackButton();
            } else {
                view = null;
            }
            if (view != null) {
                view.setAlpha(f3);
                if (f3 > 0.0f) {
                    i4 = 0;
                }
                view.setVisibility(i4);
                this.simpleActionBar.invalidate();
            }
            Z1(0);
            Z1(1);
        }
    }

    public final java.lang.Boolean c1(final int r21, defpackage.yfc r22, android.view.View r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rr7.c1(int, yfc, android.view.View):java.lang.Boolean");
    }

    @Override
    public final boolean clipsScrimUnderOccluders() {
        return true;
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.O = false;
        this.N = false;
        this.R = "";
        this.simpleActionBar.setActionBarMenuOnItemClick(new mw5(this, (byte) 11));
        gta D = this.simpleActionBar.D();
        this.T = D;
        if (this.U) {
            i = 2131232458;
        } else {
            i = 2131232460;
        }
        this.M = D.a(1, i);
        X1(false);
        this.simpleActionBar.setBackButtonImage(2131232459);
        this.simpleActionBar.setBackButtonContentDescription(fg6.M0(2131747967, null));
        FrameLayout p66Var = new p66((byte) 5, context, this);
        oq7 oq7Var = new oq7(this);
        WeakHashMap weakHashMap = gpc.a;
        yoc.i(p66Var, oq7Var);
        int i2 = svb.d6;
        qwb.h(i2, getResourceProvider(), p66Var);
        this.fragmentView = p66Var;
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        os1 os1Var = new os1((byte) 4, context, this);
        this.x = os1Var;
        os1Var.setAllowDisallowInterceptTouch(false);
        this.x.setAdapter(new eo0((byte) 3, context, this));
        p66Var.addView(this.x, n0f.e(-1, -1, 119));
        nr7[] nr7VarArr = this.b;
        nr7VarArr[2].g = z0(context, 2);
        nr7VarArr[2].g.setAlpha(0.0f);
        nr7VarArr[2].g.setVisibility(8);
        p66Var.addView(nr7VarArr[2].g, n0f.c(-1.0f, -1));
        hh0 baseSimpleGlass = getBaseSimpleGlass();
        os1 os1Var2 = this.x;
        ata ataVar = this.simpleActionBar;
        nvb nvbVar = this.resourceProvider;
        baseSimpleGlass.m = p66Var;
        baseSimpleGlass.n = os1Var2;
        baseSimpleGlass.a.c(os1Var2);
        baseSimpleGlass.l(p66Var, ataVar, nvbVar);
        this.simpleActionBar.setButtonsGlassColorProvider(Q0(false));
        getBaseSimpleGlass().o = new gh0(this, p66Var, (byte) 7);
        getBaseSimpleGlass().n = null;
        gr7 gr7Var = new gr7(this, context);
        this.L = gr7Var;
        gr7Var.setImportantForAccessibility(2);
        p66Var.addView(this.L, p66Var.indexOfChild(this.simpleActionBar), n0f.e(-1, 0, 48));
        kl3 kl3Var = new kl3(context, this.resourceProvider, (byte) 1);
        kl3Var.setPadding(ul.M(4.0f), ul.M(4.0f), ul.M(4.0f), ul.M(4.0f));
        kl3Var.setPivotX(0.0f);
        kl3Var.setPivotY(0.0f);
        String M0 = fg6.M0(2131745509, null);
        n7 n7Var = kl3Var.r;
        n7Var.setHint(M0);
        n7Var.setContentDescription(fg6.M0(2131745509, null));
        lm0 c = getBaseSimpleGlass().c.c(kl3Var, null, false);
        c.q(Q0(false));
        kl3Var.setupBlurredBackground(c);
        kl3Var.setBlurredBackgroundVisibility(0.0f);
        n7Var.setOnFocusChangeListener(new xt0(this, (byte) 15));
        kl3Var.setCloseButtonOnClickListener(new rq7(this, (byte) 0));
        kl3Var.setCloseButtonHideDuration(80L);
        n7Var.addTextChangedListener(new fm6(this, (byte) 3));
        this.E = kl3Var;
        p66Var.addView(kl3Var, p66Var.indexOfChild(this.L), n0f.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        ?? nj4Var = new nj4(context, this.resourceProvider);
        lm0 c2 = getBaseSimpleGlass().c.c(nj4Var, null, false);
        c2.q(Q0(true));
        c2.s(ul.M(18.0f));
        c2.r(ul.M(6.666f));
        nj4Var.setBlurredBackground(c2);
        nj4Var.setPadding(0, ul.M(7.0f), 0, ul.M(7.0f));
        nj4Var.setDelegate(new pm4(this));
        nj4Var.a(0, 0, fg6.M0(2131747982, null));
        nj4Var.a(1, 1, fg6.M0(2131754355, null));
        nj4Var.G.setItemAnimator(null);
        nj4Var.J.f();
        nj4Var.j(1.0f, 0);
        this.y = nj4Var;
        this.simpleActionBar.addView((View) nj4Var, n0f.e(-2, -2, 1));
        nm0 nm0Var = this.D0;
        if (nm0Var == null) {
            n35 n35Var = new n35();
            this.a = n35Var;
            n35Var.a(getThemedColor(i2));
            nm0 nm0Var2 = new nm0(n35Var, n35Var, n35Var);
            this.D0 = nm0Var2;
            nm0Var = nm0Var2;
        }
        gy8 gy8Var = new gy8(context);
        this.I = gy8Var;
        lm0 c3 = nm0Var.c(gy8Var, new em0(i2, this.resourceProvider), false);
        c3.r(ul.M(8.0f));
        c3.s(ul.M(22.0f));
        this.I.setBackground(c3);
        b7f.b(this.I, 0.02f, 1.2f);
        g61 g61Var = new g61(this.resourceProvider, context, true);
        this.J = g61Var;
        g61Var.setUseWrapContent(true);
        this.J.setPadding(ul.M(16.0f), 0, ul.M(16.0f), 0);
        this.J.setRoundRadius(19);
        this.J.i(fg6.M0(2131747968, null), false, true);
        this.J.setShowZero(true);
        this.J.setStateListAnimator(null);
        this.I.addView(this.J, n0f.e(-2, -1, 17));
        this.I.setOnClickListener(new pq7(this, (byte) 0));
        p66Var.addView(this.I, n0f.e(-2, 60, 81));
        this.K = null;
        W1(false);
        p1();
        setBulletinDelegate(new yy(this, (byte) 13));
        int currentPosition = this.x.getCurrentPosition();
        int i3 = this.f0;
        if (currentPosition != i3) {
            this.g0 = true;
            this.x.setPosition(i3);
            this.g0 = false;
        }
        return p66Var;
    }

    public final void d1() {
        int H0 = H0();
        if (H0 == 2) {
            if (this.i0 == 0) {
                if (this.n0 == null) {
                    this.n0 = R1();
                }
                HashSet hashSet = new HashSet();
                ArrayList d = ks7.d(this.currentAccount);
                int size = d.size();
                int i = 0;
                while (i < size) {
                    Object obj = d.get(i);
                    i++;
                    hashSet.add(Integer.valueOf(((wg7) obj).a));
                }
                HashSet hashSet2 = new HashSet(this.j0);
                hashSet2.retainAll(hashSet);
                ks7.n(this.currentAccount, hashSet, hashSet2);
                this.i0 = (byte) 2;
                V1(this.b[1]);
                W1(true);
                ks7.l(this.currentAccount, new sq7(this, (byte) 1));
            }
        } else if (H0 == 3) {
            l0(true);
        } else if (!this.f) {
            HashSet hashSet3 = this.d;
            if (!hashSet3.isEmpty() && !hashSet3.equals(this.e)) {
                this.f = true;
                W1(true);
                TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = new TL_feed.TL_feed_setInterestCategories();
                tL_feed_setInterestCategories.category_ids.addAll(hashSet3);
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_setInterestCategories, new iq7(this, tL_feed_setInterestCategories, (byte) 1)), this.classGuid);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int r12, int r13, java.lang.Object... r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rr7.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e1(TLObject tLObject) {
        if (this.h) {
            return;
        }
        this.n = false;
        boolean z = tLObject instanceof TL_feed.TL_interestCategories;
        nr7[] nr7VarArr = this.b;
        if (!z) {
            this.r = true;
            V1(nr7VarArr[0]);
            return;
        }
        TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
        int i = this.currentAccount;
        ks7 e = ks7.e(i);
        e.i = true;
        e.h = tL_interestCategories;
        e.r(i);
        ArrayList arrayList = this.c;
        arrayList.clear();
        arrayList.addAll(tL_interestCategories.categories);
        if (!this.f) {
            HashSet hashSet = this.d;
            HashSet hashSet2 = this.e;
            if (hashSet.equals(hashSet2)) {
                hashSet.clear();
                hashSet.addAll(tL_interestCategories.selected);
                hashSet2.clear();
                hashSet2.addAll(tL_interestCategories.selected);
            }
        }
        W1(false);
        V1(nr7VarArr[0]);
    }

    public final void f1(org.telegram.tgnet.TLObject r19, defpackage.nr7 r20, int r21, java.lang.String r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rr7.f1(org.telegram.tgnet.TLObject, nr7, int, java.lang.String, boolean):void");
    }

    public final tr7 g0(int i) {
        boolean z;
        if (i >= 0) {
            tr7[] tr7VarArr = this.s0;
            if (i < tr7VarArr.length) {
                if (tr7VarArr[i] == null) {
                    int i2 = this.currentAccount;
                    if (i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    tr7VarArr[i] = new tr7(i2, z);
                }
                return tr7VarArr[i];
            }
            return null;
        }
        return null;
    }

    public final void g1(TLObject tLObject, nr7 nr7Var, int i) {
        int i2;
        int i3;
        boolean z;
        ArrayList arrayList;
        mr7 mr7Var;
        View view;
        if (!this.h) {
            if (tLObject instanceof TL_feed.FeedMessages) {
                ks7.a(this.currentAccount, ks7.p((TL_feed.FeedMessages) tLObject));
            }
            nr7Var.C = false;
            HashSet hashSet = nr7Var.f;
            ArrayList arrayList2 = nr7Var.a;
            if (!nr7Var.s || !nr7Var.x) {
                boolean P0 = P0(nr7Var);
                Long l = null;
                if (P0 && (mr7Var = nr7Var.g) != null) {
                    if (mr7Var.getChildCount() > 0) {
                        i2 = nr7Var.g.g3.K0();
                        if (i2 >= 0) {
                            view = nr7Var.g.g3.m(i2);
                        } else {
                            view = null;
                        }
                        if (view != null) {
                            i3 = view.getTop() - nr7Var.g.getPaddingTop();
                        }
                    } else {
                        i2 = 0;
                        i3 = 0;
                    }
                    if (i != 0 && (tLObject instanceof TL_feed.ForYouFeed)) {
                        TL_feed.ForYouFeed forYouFeed = (TL_feed.ForYouFeed) tLObject;
                        if ((forYouFeed.flags & 1) != 0) {
                            l = Long.valueOf(forYouFeed.recommendation_id);
                        }
                        q0(forYouFeed.users, forYouFeed.chats);
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList<TL_feed.FeedItem> arrayList4 = forYouFeed.items;
                        int size = arrayList4.size();
                        int i4 = 0;
                        int i5 = 0;
                        int i6 = 0;
                        while (i6 < size) {
                            TL_feed.FeedItem feedItem = arrayList4.get(i6);
                            i6++;
                            TL_feed.FeedItem feedItem2 = feedItem;
                            ArrayList<TL_feed.FeedItem> arrayList5 = arrayList4;
                            if (feedItem2 instanceof TL_feed.TL_feedItemMessage) {
                                TLRPC.Message message = ((TL_feed.TL_feedItemMessage) feedItem2).message;
                                arrayList = arrayList2;
                                i5++;
                                o0(nr7Var, Collections.singletonList(message), new ld4(l, i5, "preview"));
                                int size2 = arrayList.size();
                                if (i0(nr7Var, message, i4)) {
                                    if (arrayList.size() > size2) {
                                        i4++;
                                    }
                                    arrayList3.add(D1(message));
                                }
                            } else {
                                arrayList = arrayList2;
                                if (feedItem2 instanceof TL_feed.TL_feedItemMessageGroup) {
                                    ArrayList<TLRPC.Message> arrayList6 = ((TL_feed.TL_feedItemMessageGroup) feedItem2).messages;
                                    if (arrayList6 != null) {
                                        i5++;
                                        o0(nr7Var, arrayList6, new ld4(l, i5, "preview"));
                                    }
                                    TLRPC.Message x1 = x1(arrayList6);
                                    int size3 = arrayList.size();
                                    if (i0(nr7Var, x1, i4)) {
                                        if (arrayList.size() > size3) {
                                            i4++;
                                        }
                                        if (x1 != null) {
                                            arrayList3.add(D1(x1));
                                        }
                                    }
                                    if (arrayList6 != null) {
                                        int size4 = arrayList6.size();
                                        int i7 = 0;
                                        while (i7 < size4) {
                                            TLRPC.Message message2 = arrayList6.get(i7);
                                            i7++;
                                            ArrayList<TLRPC.Message> arrayList7 = arrayList6;
                                            TLRPC.Message message3 = message2;
                                            if (message3 != x1) {
                                                i0(nr7Var, message3, i4);
                                            }
                                            arrayList6 = arrayList7;
                                        }
                                    }
                                }
                            }
                            arrayList4 = arrayList5;
                            arrayList2 = arrayList;
                        }
                        if (i4 > 0) {
                            if (P0) {
                                hashSet.addAll(arrayList3);
                            }
                            U1(nr7Var);
                            G1(0);
                            mr7 mr7Var2 = nr7Var.g;
                            if (mr7Var2 != null) {
                                mr7Var2.h3.O(false);
                                if (P0 && i2 >= 0) {
                                    nr7Var.g.g3.g1(i2 + i4, i3);
                                }
                                nr7Var.g.post(new rq7(this, (byte) 3));
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i != 1 && (tLObject instanceof TL_feed.TL_feedMessages)) {
                        TL_feed.TL_feedMessages tL_feedMessages = (TL_feed.TL_feedMessages) tLObject;
                        q0(tL_feedMessages.users, tL_feedMessages.chats);
                        TL_feed.FeedPosition feedPosition = tL_feedMessages.read_max_position;
                        if (feedPosition != null && V0(feedPosition, nr7Var.H)) {
                            nr7Var.H = tL_feedMessages.read_max_position;
                        }
                        ArrayList<TLRPC.Message> arrayList8 = tL_feedMessages.messages;
                        int size5 = arrayList8.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 < size5) {
                                TLRPC.Message message4 = arrayList8.get(i8);
                                i8++;
                                TLRPC.Message message5 = message4;
                                if (message5 != null && message5.peer_id != null) {
                                    if (nr7Var.b.contains(k97.B0(message5) + ":" + message5.id)) {
                                        z = true;
                                        break;
                                    }
                                }
                            } else {
                                z = false;
                                break;
                            }
                        }
                        if (P0 && !z && tL_feedMessages.messages.size() >= 30) {
                            nr7Var.E = true;
                            Y1(1, true);
                            return;
                        }
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList<TLRPC.Message> arrayList10 = tL_feedMessages.messages;
                        int size6 = arrayList10.size();
                        int i9 = 0;
                        int i10 = 0;
                        while (i10 < size6) {
                            TLRPC.Message message6 = arrayList10.get(i10);
                            i10++;
                            TLRPC.Message message7 = message6;
                            int size7 = arrayList2.size();
                            if (i0(nr7Var, message7, i9)) {
                                if (arrayList2.size() > size7) {
                                    i9++;
                                }
                                arrayList9.add(D1(message7));
                            }
                        }
                        if (i9 > 0) {
                            if (P0 && nr7Var.H == null) {
                                hashSet.addAll(arrayList9);
                            }
                            U1(nr7Var);
                            G1(1);
                            mr7 mr7Var3 = nr7Var.g;
                            if (mr7Var3 != null) {
                                mr7Var3.h3.O(false);
                                if (P0 && i2 >= 0) {
                                    nr7Var.g.g3.g1(i2 + i9, i3);
                                }
                                nr7Var.g.post(new rq7(this, (byte) 4));
                                return;
                            }
                            return;
                        }
                        Y1(1, true);
                        return;
                    }
                }
                i2 = -1;
                i3 = 0;
                if (i != 0) {
                }
                if (i != 1) {
                }
            }
        }
    }

    public final nc4 h1(Context context, boolean z) {
        return new nc4(this.resourceProvider, context, !z);
    }

    public final boolean i0(nr7 nr7Var, TLRPC.Message message, int i) {
        int i2 = 0;
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = k97.B0(message) + ":" + message.id;
            HashSet hashSet = nr7Var.b;
            ArrayList arrayList = nr7Var.a;
            if (hashSet.add(str)) {
                k97 k97Var = new k97(this.currentAccount, message, false, false);
                if (nr7Var == this.b[2]) {
                    k97Var.L5(this.R, true);
                }
                HashMap hashMap = nr7Var.e;
                String D1 = D1(message);
                int i3 = message.id;
                Integer num = (Integer) hashMap.get(D1);
                if (num == null || i3 < num.intValue()) {
                    hashMap.put(D1, Integer.valueOf(i3));
                }
                if (message.grouped_id != 0) {
                    long B0 = k97.B0(k97Var.k);
                    long j = k97Var.k.grouped_id;
                    while (true) {
                        IdentityHashMap identityHashMap = nr7Var.c;
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        if (obj instanceof k97) {
                            k97 k97Var2 = (k97) obj;
                            TLRPC.Message message2 = k97Var2.k;
                            if (message2.grouped_id == j && k97.B0(message2) == B0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(k97Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = xg4.t(k97Var2);
                                }
                                arrayList2.add(k97Var);
                                Collections.sort(arrayList2, new sd6((byte) 29));
                                if (TextUtils.isEmpty(k97Var2.k.message) && !TextUtils.isEmpty(k97Var.k.message)) {
                                    identityHashMap.remove(k97Var2);
                                    arrayList.set(i2, k97Var);
                                } else {
                                    k97Var = k97Var2;
                                }
                                identityHashMap.put(k97Var, arrayList2);
                                return true;
                            }
                        }
                        i2++;
                    }
                }
                if (i < 0) {
                    arrayList.add(k97Var);
                    return true;
                }
                arrayList.add(i, k97Var);
                return true;
            }
        }
        return false;
    }

    public final void i1(TLObject tLObject, TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories) {
        if (this.h) {
            return;
        }
        this.f = false;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            HashSet hashSet = this.e;
            hashSet.clear();
            hashSet.addAll(tL_feed_setInterestCategories.category_ids);
            int i = this.currentAccount;
            ArrayList<Integer> arrayList = tL_feed_setInterestCategories.category_ids;
            TL_feed.TL_interestCategories f = ks7.f(i);
            if (f != null) {
                f.selected = new ArrayList<>(arrayList);
                ks7.e(i).r(i);
            }
            this.s = true;
            nr7[] nr7VarArr = this.b;
            for (int size = nr7VarArr[0].a.size() - 1; size >= 0; size--) {
                if (nr7VarArr[0].a.get(size) instanceof TL_feed.TL_feedItemInterestCategories) {
                    nr7VarArr[0].a.remove(size);
                }
            }
            V1(nr7VarArr[0]);
            z31 Q = h41.b0(this).Q(2131623990, 36, fg6.M0(2131747976, null));
            d31 d31Var = Q.e;
            Q.l = true;
            d31Var.pillStyle = true;
            d31Var.f();
            if (d31Var instanceof g31) {
                int themedColor = getThemedColor(svb.wj);
                ((g31) d31Var).a.setColorFilter(new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, Color.red(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.green(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.blue(themedColor), 0.33333334f, 0.33333334f, 0.33333334f, 0.0f, 0.0f}));
            }
            Q.j();
        } else {
            pvb.x(null, 2131747977, h41.b0(this), null);
        }
        W1(true);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final q35 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j1() {
        gi5.U0(getParentActivity(), this, this.resourceProvider, null);
    }

    public final void k0(boolean z) {
        if (this.i0 != 0) {
            return;
        }
        if (this.n0 == null) {
            this.n0 = R1();
        }
        int i = this.currentAccount;
        if (!qh7.s1(i).a4.getBoolean("news_src_archive_answered", false)) {
            qh7.s1(i).a4.edit().putBoolean("news_src_archive_answered", true).apply();
        }
        ks7 e = ks7.e(i);
        e.a = z;
        e.q(i);
        if (Q1() != 2) {
            this.i0 = (byte) 1;
        }
        this.m0 = false;
        V1(this.b[1]);
        ks7.l(this.currentAccount, new sq7(this, (byte) 1));
    }

    public final void k1(sy5 sy5Var, sr7 sr7Var) {
        sy5Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = sr7Var.b;
            h41 b0 = h41.b0(this);
            nvb nvbVar = this.resourceProvider;
            rq7 rq7Var = new rq7(this, (byte) 7);
            ar7 ar7Var = new ar7(this, sr7Var, (byte) 3);
            int i2 = oi9.r1;
            if (parentActivity == null) {
                return;
            }
            TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
            byte[] bArr = tL_sponsoredMessage.random_id;
            tL_messages_reportSponsoredMessage.random_id = bArr;
            tL_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_reportSponsoredMessage, new p55(parentActivity, nvbVar, 0L, bArr, ar7Var, b0, rq7Var, i));
        }
    }

    public final void l0(boolean z) {
        if (this.q0) {
            return;
        }
        if (z) {
            ks7.o(this.currentAccount, this.r0);
        }
        int i = this.currentAccount;
        if (!qh7.s1(i).a4.getBoolean("news_tr_answered", false)) {
            qh7.s1(i).a4.edit().putBoolean("news_tr_answered", true).apply();
        }
        ks7 e = ks7.e(i);
        e.d = z;
        e.q(i);
        this.q0 = true;
        V1(this.b[0]);
        W1(true);
        if (z) {
            ks7.k(this.currentAccount, new sq7(this, (byte) 0));
        } else {
            ul.f3(new rq7(this, (byte) 5), 420L);
        }
        n0();
    }

    public final void l1() {
        if (this.q0) {
            return;
        }
        this.p0 = true;
        HashSet hashSet = this.r0;
        hashSet.clear();
        HashSet g = ks7.g(this.currentAccount);
        if (g == null) {
            g = ks7.c(this.currentAccount);
        }
        hashSet.addAll(g);
        hashSet.remove(at7.l(this.currentAccount));
        V1(this.b[0]);
        W1(true);
    }

    public final void m0(int i) {
        View m;
        float R0;
        float R02;
        float max;
        jr7 jr7Var = this.Y[i];
        mr7 mr7Var = this.b[i].g;
        if (jr7Var != null && mr7Var != null && (m = mr7Var.g3.m(jr7Var.e)) != null) {
            boolean z = jr7Var.h;
            or7 or7Var = this.V;
            if (z) {
                float R03 = R0(m, -1.0f);
                float f = jr7Var.i - (jr7Var.j * R03);
                float f2 = jr7Var.k;
                if (f2 >= 1.0f) {
                    max = 0.0f;
                } else {
                    max = Math.max(0.0f, Math.min(1.0f, (or7Var.a - f2) / (1.0f - f2)));
                }
                float f3 = jr7Var.n;
                float f4 = 1.0f - max;
                R0 = f3 - (Math.max(0.0f, f3 - jr7Var.l) * f4);
                float f5 = jr7Var.o;
                float max2 = (Math.max(0.0f, jr7Var.m - f5) * f4) + f5;
                if (f + R03 > max2) {
                    f = max2 - R03;
                }
                if (f >= R0) {
                    R0 = f;
                }
            } else {
                if (!jr7Var.d) {
                    jr7Var.b = Math.round(R02) - ((jr7Var.f + jr7Var.g) - (R0(m, or7Var.b) / 2.0f));
                    jr7Var.d = true;
                }
                R0 = ((jr7Var.f + jr7Var.g) - (R0(m, -1.0f) / 2.0f)) + jr7Var.b;
            }
            jr7Var.a = R0;
            jr7Var.c = true;
            mr7Var.g3.g1(jr7Var.e, Math.round(R0) - mr7Var.getPaddingTop());
        }
    }

    public final void m1(String str) {
        if (str.equals(at7.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.r0;
        if (equals) {
            d3f.b(this, bd4.P, at7.l(this.currentAccount), new HashSet(hashSet), null, new sq7(this, (byte) 7));
            return;
        }
        if (!hashSet.remove(str)) {
            hashSet.add(str);
        }
        V1(this.b[0]);
        W1(true);
    }

    public final void n0() {
        nr7[] nr7VarArr;
        for (nr7 nr7Var : this.b) {
            if (nr7Var.g != null) {
                for (int i = 0; i < nr7Var.g.getChildCount(); i++) {
                    View childAt = nr7Var.g.getChildAt(i);
                    if (childAt instanceof mc4) {
                        ((mc4) childAt).D(true);
                    }
                }
            }
        }
        T1(0);
    }

    public final void n1() {
        this.glassEngine.g();
    }

    public final void o1() {
        if (!this.h && !qh7.s1(this.currentAccount).a4.getBoolean("news_src_archive_answered", false)) {
            qh7 messagesController = getMessagesController();
            if (!messagesController.V1.get(1) && messagesController.W0(1).size() < 1000) {
                boolean z = messagesController.W1.get(1);
                boolean z2 = !z;
                if (!z || !messagesController.X1.get(1)) {
                    messagesController.d3(1, -1, 100, z2, null);
                }
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.N) {
            if (z) {
                v0();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        fp5 fp5Var = this.parentLayout;
        if (fp5Var != null && ((ActionBarLayout) fp5Var).w()) {
            return;
        }
        S0();
    }

    @Override
    public final boolean onFragmentCreate() {
        String str;
        int i = 0;
        if (!super.onFragmentCreate()) {
            return false;
        }
        getNotificationCenter().b(this, yt7.Q);
        getNotificationCenter().b(this, 1);
        getNotificationCenter().b(this, yt7.R);
        getNotificationCenter().b(this, yt7.S);
        getNotificationCenter().b(this, yt7.r);
        o1();
        this.f0 = ks7.e(this.currentAccount).c ? 1 : 0;
        int i2 = this.currentAccount;
        ConnectionsManager.getInstance(i2).sendRequest(new TL_feed.TL_feed_getSettings(), new ix0(i2, (byte) 3));
        while (true) {
            jd4[] jd4VarArr = this.Z;
            if (i >= jd4VarArr.length) {
                break;
            }
            int i3 = this.currentAccount;
            if (i == 2) {
                str = "search";
            } else if (i == 1) {
                str = "added";
            } else {
                str = "feed";
            }
            jd4VarArr[i] = new jd4(i3, str);
            i++;
        }
        ul.f3(this.a0, 100L);
        String i4 = kd4.i(this.currentAccount);
        if (i4 != null) {
            kd4.e.postRunnable(new sw2(i4, (byte) 1));
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        jd4[] jd4VarArr;
        nr7[] nr7VarArr;
        HashMap hashMap = this.A0;
        for (qr7 qr7Var : hashMap.values()) {
            getFileLoader().f(qr7Var.b);
        }
        hashMap.clear();
        S0();
        this.h = true;
        ul.r(this.a0);
        td4 td4Var = this.b0;
        td4Var.e &= td4Var.d;
        td4Var.b();
        for (jd4 jd4Var : this.Z) {
            jd4Var.a.b(false);
            jd4Var.a();
        }
        jxa jxaVar = this.V.c;
        if (jxaVar != null) {
            jxaVar.d();
        }
        for (or7 or7Var : this.W.values()) {
            jxa jxaVar2 = or7Var.c;
            if (jxaVar2 != null) {
                jxaVar2.d();
            }
        }
        for (or7 or7Var2 : this.X.values()) {
            jxa jxaVar3 = or7Var2.c;
            if (jxaVar3 != null) {
                jxaVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.remove(this);
        }
        rq7 rq7Var = this.S;
        if (rq7Var != null) {
            ul.r(rq7Var);
        }
        getNotificationCenter().n(this, yt7.Q);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, yt7.R);
        getNotificationCenter().n(this, yt7.S);
        getNotificationCenter().n(this, yt7.r);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (nr7 nr7Var : this.b) {
            yq7 yq7Var = nr7Var.I;
            if (yq7Var != null) {
                ul.r(yq7Var);
                nr7Var.I.run();
            }
            nr7Var.g = null;
            nr7Var.h = null;
            nr7Var.i = null;
            nr7Var.j = null;
            nr7Var.k = null;
            nr7Var.l = null;
            nr7Var.m = null;
            nr7Var.n = null;
            nr7Var.o = null;
            nr7Var.p = null;
            nr7Var.q = null;
        }
    }

    @Override
    public final void onResume() {
        os1 os1Var;
        super.onResume();
        fp5 fp5Var = this.parentLayout;
        if (fp5Var == null || !((ActionBarLayout) fp5Var).w()) {
            S0();
        }
        u0();
        if (this.d0 && (os1Var = this.x) != null) {
            s1(os1Var.getCurrentPosition());
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            n35 n35Var = this.a;
            if (n35Var != null) {
                n35Var.a(getThemedColor(svb.d6));
            }
            kl3 kl3Var = this.E;
            if (kl3Var != null) {
                kl3Var.updateColors();
            }
            getThemedColor(svb.n6);
            for (int i = 0; i < 2; i++) {
                nr7 nr7Var = this.b[i];
                int i2 = svb.Hi;
                int themedColor = getThemedColor(i2);
                TextView textView = nr7Var.n;
                if (textView != null) {
                    textView.setTextColor(themedColor);
                }
                ImageView imageView = nr7Var.m;
                if (imageView != null) {
                    imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                }
                LinearLayout linearLayout = nr7Var.l;
                if (linearLayout != null) {
                    int M = ul.M(19.0f);
                    int themedColor2 = getThemedColor(svb.Di);
                    int r1 = svb.r1(0.18f, getThemedColor(i2));
                    linearLayout.setBackground(svb.i0(M, M, M, M, themedColor2, r1, r1));
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            S0();
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        vb vbVar = this.C0;
        if (vbVar != null && vbVar.getVisibility() == 0) {
            vb vbVar2 = this.C0;
            if (z) {
                f = 1.0f - f;
            }
            vbVar2.setAlpha(f);
        }
    }

    @Override
    public final void p(zad zadVar) {
        int i = zadVar.a.f(8).d;
        if (this.P == i) {
            return;
        }
        this.P = i;
        W1(false);
    }

    public final void p0(nd4 nd4Var, boolean z, String str) {
        boolean z2;
        if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b0.a(nd4Var, z, z2);
        kd4.c(this.currentAccount, nd4Var, str);
    }

    public final void p1() {
        if (!this.n && !this.h) {
            this.n = true;
            this.r = false;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new TL_feed.TL_feed_getInterestCategories(), new uq7(this, (byte) 0)), this.classGuid);
        }
    }

    public final void q0(ArrayList arrayList, ArrayList arrayList2) {
        getMessagesController().k4(arrayList, false);
        getMessagesController().d4(arrayList2, false);
        getMessagesStorage().o1(arrayList, arrayList2, true, true);
    }

    public final void q1(int i, boolean z) {
        TL_feed.TL_feed_getForYou tL_feed_getForYou;
        TL_feed.FeedPosition feedPosition;
        fr7 fr7Var;
        nr7 nr7Var = this.b[i];
        if (!this.h) {
            if (nr7Var.s) {
                nr7Var.w |= z;
            } else if (z || !nr7Var.u) {
                if (i == 2) {
                    if (!TextUtils.isEmpty(this.R)) {
                        if (!z && (this.S != null || !nr7Var.t)) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                String str = this.R;
                nr7Var.x = z;
                nr7Var.y = z;
                boolean z2 = true;
                if (z) {
                    nr7Var.f.clear();
                    nr7Var.E = false;
                    if (i == 0 || i == 1) {
                        nr7Var.F = System.currentTimeMillis();
                        Y1(i, true);
                    }
                } else if (!nr7Var.t && (i == 0 || i == 1)) {
                    nr7Var.F = System.currentTimeMillis();
                }
                if (z && (fr7Var = nr7Var.i) != null) {
                    fr7Var.setRefreshing(true);
                }
                nr7Var.s = true;
                nr7Var.v = false;
                V1(nr7Var);
                if (z) {
                    F1(i);
                }
                if (i != 0 && i != 2) {
                    TL_feed.TL_feed_getFeed tL_feed_getFeed = new TL_feed.TL_feed_getFeed();
                    tL_feed_getFeed.limit = 30;
                    if (z) {
                        feedPosition = null;
                    } else {
                        feedPosition = nr7Var.G;
                    }
                    tL_feed_getFeed.offset_position = feedPosition;
                    tL_feed_getForYou = tL_feed_getFeed;
                } else {
                    TL_feed.TL_feed_getForYou tL_feed_getForYou2 = new TL_feed.TL_feed_getForYou();
                    tL_feed_getForYou2.limit = 30;
                    if (i == 2) {
                        tL_feed_getForYou2.query = str;
                    }
                    if (i != 0 || !z || !nr7Var.z) {
                        z2 = false;
                    }
                    tL_feed_getForYou2.refresh = z2;
                    nr7Var.z = false;
                    tL_feed_getForYou = tL_feed_getForYou2;
                }
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getForYou, new if7(this, nr7Var, i, str, z)), this.classGuid);
            }
        }
    }

    public final void r0(int i) {
        this.B0[i] = -1;
        nr7 nr7Var = this.b[i];
        Iterator it = this.A0.entrySet().iterator();
        while (it.hasNext()) {
            qr7 qr7Var = (qr7) ((Map.Entry) it.next()).getValue();
            if (qr7Var.c == i) {
                ArrayList arrayList = nr7Var.a;
                k97 k97Var = qr7Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        if (arrayList.get(i2) == k97Var) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(qr7Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void r1(nr7 nr7Var) {
        mr7 mr7Var;
        int i;
        int i2;
        if (!this.h && (mr7Var = nr7Var.g) != null) {
            int K0 = mr7Var.g3.K0();
            int M0 = nr7Var.g.g3.M0();
            if (K0 >= 0) {
                TLRPC.Message message = null;
                while (K0 <= M0) {
                    yfc G = nr7Var.g.h3.G(K0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof k97) {
                            TLRPC.Message message2 = ((k97) obj).k;
                            if (message == null || (i = message2.date) > (i2 = message.date) || (i == i2 && message2.id > message.id)) {
                                message = message2;
                            }
                        }
                    }
                    K0++;
                }
                if (message != null) {
                    TL_feed.FeedPosition feedPosition = new TL_feed.FeedPosition();
                    feedPosition.date = message.date;
                    feedPosition.peer = message.peer_id;
                    feedPosition.id = message.id;
                    if (V0(feedPosition, nr7Var.H)) {
                        nr7Var.H = feedPosition;
                        gk7 messagesStorage = getMessagesStorage();
                        messagesStorage.a.b(new ci7(messagesStorage, nr7Var.G, nr7Var.H, (byte) 4));
                        Y1(1, true);
                        yq7 yq7Var = nr7Var.I;
                        if (yq7Var != null) {
                            ul.r(yq7Var);
                        }
                        yq7 yq7Var2 = new yq7(this, nr7Var, (byte) 1);
                        nr7Var.I = yq7Var2;
                        ul.f3(yq7Var2, 500L);
                    }
                }
            }
        }
    }

    public final jr7 s0(int i) {
        int S;
        mr7 mr7Var = this.b[i].g;
        if (mr7Var != null && mr7Var.getChildCount() != 0 && mr7Var.canScrollVertically(-1)) {
            float height = (mr7Var.getHeight() - mr7Var.getPaddingBottom()) / 2.0f;
            for (int i2 = 0; i2 < mr7Var.getChildCount(); i2++) {
                View childAt = mr7Var.getChildAt(i2);
                if (childAt.getTop() <= height && childAt.getBottom() >= height && (S = RecyclerView.S(childAt)) != -1) {
                    ?? obj = new Object();
                    obj.e = S;
                    obj.f = height;
                    obj.g = ((childAt.getBottom() + childAt.getTop()) / 2.0f) - height;
                    return obj;
                }
            }
            return null;
        }
        return null;
    }

    public final void s1(int i) {
        TL_feed.TL_feed_getFeed tL_feed_getFeed;
        if (!this.h) {
            if (i == 0 || i == 1) {
                nr7[] nr7VarArr = this.b;
                nr7 nr7Var = nr7VarArr[i];
                if (!nr7Var.B) {
                    nr7Var.D = true;
                } else if (!P0(nr7Var)) {
                    nr7Var.D = false;
                    nr7Var.F = System.currentTimeMillis();
                } else if (!nr7Var.s && !nr7Var.C) {
                    long currentTimeMillis = System.currentTimeMillis();
                    if (i == 0) {
                        long j = nr7Var.F;
                        if (j != 0 && currentTimeMillis >= j && currentTimeMillis - j < 600000) {
                            nr7Var.D = false;
                            return;
                        }
                    }
                    nr7Var.D = false;
                    nr7Var.F = currentTimeMillis;
                    if (!this.h) {
                        if (i == 0 || i == 1) {
                            nr7 nr7Var2 = nr7VarArr[i];
                            if (!nr7Var2.C && !nr7Var2.s) {
                                nr7Var2.C = true;
                                if (i == 0) {
                                    TL_feed.TL_feed_getForYou tL_feed_getForYou = new TL_feed.TL_feed_getForYou();
                                    tL_feed_getForYou.limit = 30;
                                    tL_feed_getFeed = tL_feed_getForYou;
                                } else {
                                    TL_feed.TL_feed_getFeed tL_feed_getFeed2 = new TL_feed.TL_feed_getFeed();
                                    tL_feed_getFeed2.limit = 30;
                                    tL_feed_getFeed2.offset_position = null;
                                    tL_feed_getFeed = tL_feed_getFeed2;
                                }
                                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getFeed, new dg7(this, nr7Var2, i)), this.classGuid);
                            }
                        }
                    }
                } else {
                    nr7Var.D = false;
                }
            }
        }
    }

    public final void t0(int i, k97 k97Var) {
        String j;
        String str;
        boolean z;
        int i2;
        TLRPC.Message message;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        at7 at7Var = this.o0;
        if (i == 0 && k97Var != null && at7Var.k(k97Var.k) == 2 && (j = at7Var.j(k97Var.k)) != null && !"?".equals(j)) {
            tcc tccVar = getMessagesController().l4;
            String l = at7.l(this.currentAccount);
            tccVar.getClass();
            StringBuilder sb = new StringBuilder("opened ");
            String str2 = null;
            if (k97Var == null) {
                str = null;
            } else {
                str = k97.B0(k97Var.k) + "_" + k97Var.f1();
            }
            ez6.u(sb, str, " ", j, ">");
            sb.append(l);
            sb.append(" text=");
            if (k97Var != null && k97Var.k.translatedText != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append(" tlang=");
            if (k97Var != null) {
                str2 = k97Var.k.translatedToLanguage;
            }
            sb.append(str2);
            sb.append(" edit=");
            if (k97Var == null) {
                i2 = 0;
            } else {
                i2 = k97Var.k.edit_date;
            }
            sb.append(i2);
            Log.d("NEWSTR", sb.toString());
            if (k97Var != null && k97Var.k != null && !TextUtils.isEmpty(j) && !TextUtils.isEmpty(l) && !j.equals(l) && (tL_textWithEntities = (message = k97Var.k).translatedText) != null && !TextUtils.isEmpty(tL_textWithEntities.text) && l.equals(message.translatedToLanguage)) {
                long B0 = k97.B0(k97Var.k);
                ?? obj = new Object();
                obj.a = message.edit_date;
                obj.b = j;
                obj.c = l;
                obj.d = message.translatedText;
                synchronized (tccVar.w) {
                    tccVar.w.put(B0 + "_" + message.id, obj);
                }
                Log.d("NEWSTR", "premium=" + tccVar.getUserConfig().p() + " chatTr=" + tccVar.r() + " avail=" + tccVar.v(B0) + " hasSetting=" + tccVar.a.indexOfKey(B0) + " hidden=" + tccVar.z(B0) + " restricted=" + tccVar.w(j) + " chatTo=" + tccVar.m(B0));
                if (tccVar.getUserConfig().p() && tccVar.r() && tccVar.v(B0) && tccVar.a.indexOfKey(B0) < 0 && !tccVar.z(B0) && !tccVar.w(j)) {
                    synchronized (tccVar) {
                        tccVar.b.add(Long.valueOf(B0));
                        tccVar.e.put(Long.valueOf(B0), j);
                        if (!l.equals(tccVar.m(B0))) {
                            tccVar.d.put(Long.valueOf(B0), l);
                        }
                        tccVar.a.put(B0, Boolean.TRUE);
                    }
                    tccVar.I();
                    ArrayList arrayList = (ArrayList) tccVar.n.U.f(B0);
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj2 = arrayList.get(i3);
                            i3++;
                            k97 k97Var2 = (k97) obj2;
                            if (k97Var2 != null && tccVar.a(k97Var2.k) && k97Var2.h6(false)) {
                                yt7.f(tccVar.currentAccount).k(2, 0);
                            }
                        }
                    }
                    yt7.f(tccVar.currentAccount).k(134, Long.valueOf(B0), Boolean.TRUE);
                }
            }
        }
    }

    public final void t1() {
        if (!this.h) {
            u1();
            or7 or7Var = this.V;
            if (!or7Var.b()) {
                Iterator it = this.W.values().iterator();
                boolean z = false;
                while (it.hasNext()) {
                    or7 or7Var2 = (or7) it.next();
                    if (or7Var2.b()) {
                        z = true;
                    } else if (or7Var2.b == or7Var.b) {
                        it.remove();
                    }
                }
                for (or7 or7Var3 : this.X.values()) {
                    z |= or7Var3.b();
                }
                if (!z) {
                    Arrays.fill(this.Y, (Object) null);
                    nr7[] nr7VarArr = this.b;
                    for (nr7 nr7Var : nr7VarArr) {
                        mr7 mr7Var = nr7Var.g;
                        if (er8.A(mr7Var)) {
                            int i = mr7.G3;
                            mr7Var.S1();
                        }
                    }
                    for (int i2 = 0; i2 < nr7VarArr.length; i2++) {
                        A1(i2);
                        y1(i2);
                    }
                }
            }
        }
    }

    public final void u0() {
        nr7[] nr7VarArr;
        int i = this.w;
        int i2 = fma.R0;
        if (i != i2) {
            this.w = i2;
            for (nr7 nr7Var : this.b) {
                mr7 mr7Var = nr7Var.g;
                if (mr7Var != null) {
                    mr7Var.getRecycledViewPool().a();
                    for (int i3 = 0; i3 < nr7Var.g.getChildCount(); i3++) {
                        View childAt = nr7Var.g.getChildAt(i3);
                        if (childAt instanceof mc4) {
                            mc4 mc4Var = (mc4) childAt;
                            if (mc4Var.F0 != fma.R0) {
                                k97 k97Var = mc4Var.Q;
                                if (k97Var != null) {
                                    mc4Var.x(k97Var, mc4Var.R);
                                } else {
                                    mc4Var.a();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void u1() {
        int i = 0;
        while (true) {
            nr7[] nr7VarArr = this.b;
            if (i < nr7VarArr.length) {
                mr7 mr7Var = nr7VarArr[i].g;
                if (mr7Var != null) {
                    for (int i2 = 0; i2 < mr7Var.getChildCount(); i2++) {
                        View childAt = mr7Var.getChildAt(i2);
                        if (childAt instanceof mc4) {
                            ((mc4) childAt).B();
                        } else if (childAt instanceof vb4) {
                            ((vb4) childAt).p();
                        }
                    }
                    m0(i);
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        kl3 kl3Var = this.E;
        if (kl3Var != null && this.N) {
            kl3Var.post(new ub7(kl3Var, (byte) 13));
            this.E.r.getText().clear();
            ul.v1(this.E.r);
            this.E.r.clearFocus();
            this.E.setCloseButtonVisible(false);
            N1(false);
        }
    }

    public final void v1(int i) {
        if (i != 0 && i != 1) {
            return;
        }
        nr7 nr7Var = this.b[i];
        if (i == 1 && nr7Var.E) {
            nr7Var.E = false;
            Y1(1, true);
            q1(1, true);
            return;
        }
        nr7Var.f.clear();
        Y1(i, true);
        H1(i);
    }

    @Override
    public final void w() {
        int i;
        if (this.O) {
            i = 2;
        } else {
            os1 os1Var = this.x;
            if (os1Var != null) {
                i = os1Var.getCurrentPosition();
            } else {
                i = -1;
            }
        }
        if (i >= 0) {
            nr7[] nr7VarArr = this.b;
            if (nr7VarArr[i].g != null) {
                if (i == 1 && nr7VarArr[1].E) {
                    v1(1);
                } else {
                    H1(i);
                }
            }
        }
    }

    public final void w0(String str) {
        if (ul.g(str)) {
            h41.b0(this).i(fg6.M0(2131743789, null)).j();
        }
    }

    public final void w1(sr7 sr7Var) {
        tr7 tr7Var;
        if (!TextUtils.isEmpty(sr7Var.f) && getParentActivity() != null) {
            tr7[] tr7VarArr = this.s0;
            int length = tr7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    tr7Var = tr7VarArr[i];
                    if (tr7Var != null && (tr7Var.d.contains(sr7Var) || tr7Var.c.contains(sr7Var))) {
                        break;
                    }
                    i++;
                } else {
                    tr7Var = null;
                    break;
                }
            }
            if (tr7Var != null) {
                TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
                tL_messages_clickSponsoredMessage.random_id = sr7Var.b.random_id;
                tL_messages_clickSponsoredMessage.media = false;
                ConnectionsManager.getInstance(tr7Var.a).sendRequest(tL_messages_clickSponsoredMessage, null);
            }
            q11.t(getParentActivity(), Uri.parse(sr7Var.f), true, false, false, null, null, false, getMessagesController().n4.L2.f, false, false);
        }
    }

    public final FrameLayout x0(Context context, int i) {
        int i2;
        int i3;
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(ul.M(24.0f), ul.M(24.0f), ul.M(24.0f), ul.M(24.0f));
        frameLayout.addView(linearLayout, n0f.e(-1, -2, 17));
        gf0 gf0Var = new gf0(context);
        linearLayout.addView(gf0Var, n0f.r(130, 130, 1));
        yw6.d0(this.currentAccount).f2(gf0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        if (i == 1) {
            i2 = 2131747988;
        } else if (i == 2) {
            i2 = 2131747989;
        } else {
            i2 = 2131747990;
        }
        textView.setText(fg6.M0(i2, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(ul.o());
        qwb.X(textView, svb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView m = er8.m(linearLayout, textView, n0f.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        if (i == 1) {
            i3 = 2131747991;
        } else if (i == 2) {
            i3 = 2131747992;
        } else {
            i3 = 2131747993;
        }
        m.setText(fg6.M0(i3, null));
        m.setTextSize(14.0f);
        qwb.X(m, svb.y6, getResourceProvider());
        m.setGravity(17);
        linearLayout.addView(m, n0f.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final mi2 y0(Context context) {
        ?? imageView = new ImageView(context);
        imageView.f(2131624318, 130, 130, null);
        imageView.d();
        TextView textView = new TextView(context);
        textView.setText(fg6.M0(2131745473, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(ul.o());
        qwb.X(textView, svb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(fg6.M0(2131745480, null));
        textView2.setTextSize(14.0f);
        qwb.X(textView2, svb.y6, getResourceProvider());
        textView2.setGravity(17);
        mi2 mi2Var = new mi2(context, textView, textView2, imageView);
        mi2Var.setOrientation(1);
        mi2Var.setGravity(17);
        mi2Var.setPadding(ul.M(24.0f), ul.M(12.0f), ul.M(24.0f), ul.M(12.0f));
        mi2Var.addView((View) imageView, n0f.t(130, 130, 1, 0, 0, 0, 16));
        mi2Var.addView(textView, n0f.o(-1, -2));
        mi2Var.addView(textView2, n0f.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return mi2Var;
    }

    public final void y1(int i) {
        mr7 mr7Var;
        int height;
        Iterator it;
        float size;
        sr7 sr7Var;
        int i2;
        sr7 sr7Var2;
        int indexOf;
        int i3;
        tr7 tr7Var;
        int i4;
        View view;
        Integer num;
        float f;
        tr7 g0 = g0(i);
        nr7 nr7Var = this.b[i];
        if (g0 != null) {
            ArrayList arrayList = g0.d;
            ArrayList arrayList2 = g0.c;
            if (!this.h) {
                mr7 mr7Var2 = nr7Var.g;
                HashMap hashMap = nr7Var.J;
                if (mr7Var2 != null && nr7Var.t) {
                    if ((!nr7Var.s || !nr7Var.x) && !nr7Var.v && !U0() && (height = (mr7Var = nr7Var.g).getHeight()) > 0) {
                        HashMap hashMap2 = new HashMap();
                        for (int i5 = 0; i5 < mr7Var.getChildCount(); i5++) {
                            View childAt = mr7Var.getChildAt(i5);
                            if (childAt instanceof mc4) {
                                mc4 mc4Var = (mc4) childAt;
                                if (mc4Var.getMessage() != null) {
                                    String D1 = D1(mc4Var.getMessage().k);
                                    hashMap2.put(D1, childAt);
                                    hashMap.put(D1, Integer.valueOf(childAt.getHeight()));
                                }
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = nr7Var.a;
                        int size2 = arrayList4.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            Object obj = arrayList4.get(i6);
                            i6++;
                            if (obj instanceof k97) {
                                arrayList3.add(D1(((k97) obj).k));
                            }
                        }
                        if (!arrayList3.isEmpty()) {
                            int i7 = 1;
                            int i8 = -1;
                            for (int size3 = arrayList3.size() - 1; size3 >= 0 && i8 < 0; size3--) {
                                if (hashMap2.containsKey(arrayList3.get(size3))) {
                                    i8 = size3;
                                }
                            }
                            float f2 = 0.0f;
                            while (hashMap.values().iterator().hasNext()) {
                                f2 += ((Integer) it.next()).intValue();
                            }
                            if (hashMap.isEmpty()) {
                                size = height / 4.0f;
                            } else {
                                size = f2 / hashMap.size();
                            }
                            int i9 = 0;
                            while (true) {
                                sr7Var = null;
                                if (arrayList2.isEmpty()) {
                                    break;
                                }
                                if (arrayList.isEmpty()) {
                                    sr7Var2 = null;
                                } else {
                                    sr7Var2 = (sr7) f10.g(i7, arrayList);
                                }
                                if (sr7Var2 == null) {
                                    indexOf = -1;
                                } else {
                                    indexOf = arrayList3.indexOf(sr7Var2.i);
                                }
                                if (sr7Var2 != null) {
                                    if (indexOf < 0) {
                                        break;
                                    }
                                    i2 = i7;
                                    i3 = g0.f;
                                } else {
                                    i2 = i7;
                                    i3 = g0.e;
                                }
                                int i10 = i3 + indexOf;
                                int size4 = (sr7Var2 != null && nr7Var.u) ? arrayList3.size() - 1 : arrayList3.size();
                                int i11 = indexOf + 1;
                                float f3 = 0.0f;
                                while (true) {
                                    tr7Var = g0;
                                    if (i11 >= size4) {
                                        break;
                                    }
                                    View view2 = (View) hashMap2.get(arrayList3.get(i11));
                                    if (view2 == null && i11 > i8) {
                                        i4 = i2;
                                    } else {
                                        i4 = 0;
                                    }
                                    if (i4 != 0 && sr7Var2 != null) {
                                        break;
                                    }
                                    if (view2 != null) {
                                        view = view2;
                                        num = Integer.valueOf(view2.getHeight());
                                    } else {
                                        view = view2;
                                        num = (Integer) hashMap.get(arrayList3.get(i11));
                                    }
                                    if (num != null) {
                                        f = num.intValue();
                                    } else {
                                        f = size;
                                    }
                                    f3 += f;
                                    if (i11 >= i10 && (sr7Var2 == null || f3 >= (height << 1))) {
                                        if (view != null) {
                                            if (view.getBottom() >= height) {
                                                break;
                                            }
                                        } else if (i4 != 0) {
                                            break;
                                        }
                                    }
                                    i11++;
                                    g0 = tr7Var;
                                }
                                i11 = -1;
                                if (i11 < 0 && sr7Var2 == null && nr7Var.u) {
                                    i11 = Math.min(i10, arrayList3.size() - 1);
                                }
                                if (i11 < 0) {
                                    break;
                                }
                                sr7 sr7Var3 = (sr7) arrayList2.remove(0);
                                sr7Var3.i = (String) arrayList3.get(i11);
                                arrayList.add(sr7Var3);
                                i7 = i2;
                                i9 = i7;
                                g0 = tr7Var;
                            }
                            i2 = i7;
                            if (i9 != 0) {
                                V1(nr7Var);
                            }
                            if (!arrayList.isEmpty()) {
                                sr7Var = (sr7) f10.g(i2, arrayList);
                            }
                            sr7 sr7Var4 = sr7Var;
                            if (arrayList2.isEmpty()) {
                                if (sr7Var4 == null || (arrayList3.indexOf(sr7Var4.i) <= i8 && !nr7Var.u)) {
                                    F1(i);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final mr7 z0(Context context, int i) {
        nr7 nr7Var = this.b[i];
        mr7 mr7Var = new mr7(this, context, i, new f(this, i, nr7Var, context, (byte) 7), new qf(this, i, nr7Var, (byte) 10), new kh(this, i, (byte) 16));
        mr7Var.setClipToPadding(false);
        mr7Var.setPadding(0, J0(), 0, K0(i));
        mr7Var.j(new hr7(this, i, mr7Var, nr7Var));
        this.glassEngine.b(mr7Var);
        return mr7Var;
    }

    @Override
    public final void x() {
    }
}
