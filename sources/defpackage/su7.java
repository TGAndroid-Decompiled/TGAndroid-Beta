package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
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
import java.lang.ref.WeakReference;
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
import org.telegram.tlgen.TLMethod_feed_getFeed;
import org.telegram.tlgen.TLMethod_feed_getForYou;
import org.telegram.tlgen.TLMethod_feed_getInterestCategories;
import org.telegram.tlgen.TLMethod_feed_getSettings;
import org.telegram.tlgen.TLMethod_feed_getSponsoredMessages;
import org.telegram.tlgen.TLMethod_feed_setInterestCategories;
import org.telegram.tlgen.TLMethod_messages_clickSponsoredMessage;
import org.telegram.tlgen.TLMethod_messages_reportSponsoredMessage;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class su7 extends e implements pq6, tw7, xfd {
    public static final ce4 G0 = new ce4(null, 0, null);
    public int A0;
    public in5 B0;
    public final HashMap C0;
    public final int[] D0;
    public am3 E;
    public wb E0;
    public float F;
    public sm0 F0;
    public ValueAnimator G;
    public int H;
    public y19 I;
    public l61 J;
    public Boolean K;
    public iu7 L;
    public kxa M;
    public boolean N;
    public boolean O;
    public int P;
    public int Q;
    public String R;
    public qt7 S;
    public jxa T;
    public boolean U;
    public final pu7 V;
    public final HashMap W;
    public final HashMap X;
    public final ku7[] Y;
    public final ae4[] Z;
    public u55 a;
    public final qt7 a0;
    public final ou7[] b;
    public final ke4 b0;
    public final ArrayList c;
    public String c0;
    public final HashSet d;
    public boolean d0;
    public final HashSet e;
    public int e0;
    public boolean f;
    public long f0;
    public boolean g0;
    public boolean h;
    public int h0;
    public boolean i0;
    public boolean j0;
    public byte k0;
    public final HashSet l0;
    public final HashSet m0;
    public boolean n;
    public int n0;
    public boolean o0;
    public HashSet p0;
    public final yv7 q0;
    public boolean r;
    public boolean r0;
    public boolean s;
    public boolean s0;
    public final HashSet t0;
    public final uu7[] u0;
    public cd9 v0;
    public int w;
    public cd9 w0;
    public ks1 x;
    public int x0;
    public gu7 y;
    public boolean y0;
    public boolean z0;

    public su7() {
        super(null);
        float f;
        this.b = new ou7[]{new ou7(), new ou7(), new ou7()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.w = hqa.T0;
        this.R = "";
        boolean z = pk7.e1().getBoolean("news_expanded", false);
        this.U = z;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.V = new pu7(this, f, f);
        this.W = new HashMap();
        this.X = new HashMap();
        this.Y = new ku7[3];
        this.Z = new ae4[3];
        this.a0 = new qt7(this, (byte) 12);
        this.b0 = new ke4(new xu3((byte) 22), new vd4(be4.i(this.currentAccount), (byte) 0));
        this.e0 = -1;
        this.l0 = new HashSet();
        this.m0 = new HashSet();
        this.n0 = 1;
        this.q0 = new yv7(this.currentAccount, new rt7(this, (byte) 5));
        this.t0 = new HashSet();
        this.u0 = new uu7[2];
        this.x0 = -1;
        this.A0 = -1;
        this.C0 = new HashMap();
        this.D0 = new int[]{-1, -1, -1};
    }

    public static String B1(int i, fc7 fc7Var) {
        return i + "_" + fc7.E0(fc7Var.k) + "_" + fc7Var.i1();
    }

    public static String F1(TLRPC.Message message) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(fc7.E0(message));
        sb.append(":");
        if (message.grouped_id != 0) {
            valueOf = "g" + message.grouped_id;
        } else {
            valueOf = Integer.valueOf(message.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static String G1(ou7 ou7Var, int i) {
        ArrayList arrayList = ou7Var.a;
        HashSet hashSet = ou7Var.b;
        fc7 fc7Var = (fc7) arrayList.remove(i);
        ArrayList arrayList2 = (ArrayList) ou7Var.c.remove(fc7Var);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                fc7 fc7Var2 = (fc7) obj;
                if (fc7Var2 != null && fc7Var2.k != null) {
                    hashSet.remove(fc7.E0(fc7Var2.k) + ":" + fc7Var2.k.id);
                }
            }
        } else {
            hashSet.remove(fc7.E0(fc7Var.k) + ":" + fc7Var.k.id);
        }
        String F1 = F1(fc7Var.k);
        ou7Var.d.remove(F1);
        ou7Var.e.remove(F1);
        return F1;
    }

    public static boolean P0(ou7 ou7Var) {
        ArrayList arrayList = ou7Var.a;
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

    public static boolean Q0(ou7 ou7Var) {
        ArrayList arrayList = ou7Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof fc7) {
                return true;
            }
        }
        return false;
    }

    public static float S0(View view, float f) {
        int height;
        if (view instanceof cd4) {
            cd4 cd4Var = (cd4) view;
            if (f < 0.0f) {
                f = cd4Var.getProgress();
            }
            height = bm.Y1(Math.max(0.0f, Math.min(1.0f, f)), cd4Var.h0, cd4Var.i0);
        } else if (view instanceof mc4) {
            mc4 mc4Var = (mc4) view;
            if (f < 0.0f) {
                f = mc4Var.getProgress();
            }
            int i = mc4Var.S.p;
            int i2 = mc4Var.T.p;
            return (1.0f - mc4Var.g0) * bm.Y1(Math.max(0.0f, Math.min(1.0f, f)), i, i2);
        } else {
            height = view.getHeight();
        }
        return height;
    }

    public static boolean W0(TL_feed.FeedPosition feedPosition, TL_feed.FeedPosition feedPosition2) {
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

    public static void Y1(ou7 ou7Var) {
        ArrayList arrayList = ou7Var.a;
        int i = 0;
        int i2 = 0;
        while (i < arrayList.size()) {
            if ((arrayList.get(i) instanceof fc7) && (i2 = i2 + 1) > 300) {
                G1(ou7Var, i);
                i--;
            }
            i++;
        }
    }

    public static k0c a0(su7 su7Var) {
        return su7Var.resourceProvider;
    }

    public static k0c b0(su7 su7Var) {
        return su7Var.resourceProvider;
    }

    public static void h0(qd4 qd4Var, int i, HashSet hashSet) {
        String lowerCase;
        ArrayList arrayList = qd4Var.i;
        String l = yv7.l(i);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(l);
        String l2 = yv7.l(i);
        ArrayList arrayList3 = new ArrayList();
        ArrayList o = aic.o(l2);
        int size = o.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = o.get(i3);
            i3++;
            String i4 = yv7.i(((shc) obj).a);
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
            String H0 = qgc.H0(str3);
            if (H0 == null) {
                H0 = str3;
            }
            arrayList.add(new od4(H0, str3, null));
            if (str3.equals(l) || hashSet.contains(str3)) {
                qd4Var.j.add(str3);
            }
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wi6.M0(2131747858, null).concat(" ￼"));
        gp2 gp2Var = new gp2(2131232463, 2);
        gp2Var.c(bm.M(12.0f));
        spannableStringBuilder.setSpan(gp2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        arrayList.add(new od4(spannableStringBuilder, "more", null));
    }

    public static void j0(ViewGroup viewGroup, boolean z) {
        float f;
        hb7 hb7Var;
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
        ViewPropertyAnimator interpolator = animate.alpha(f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(a73.h);
        if (z) {
            hb7Var = null;
        } else {
            hb7Var = new hb7(viewGroup, (byte) 14);
        }
        interpolator.withEndAction(hb7Var).start();
    }

    public static void p0(ou7 ou7Var, List list, ce4 ce4Var) {
        HashMap hashMap = ou7Var.d;
        if (ce4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(F1(message))) {
                    hashMap.put(F1(message), ce4Var);
                }
            }
        }
    }

    public final cj2 A0(Context context) {
        ?? imageView = new ImageView(context);
        imageView.f(2131624319, 130, 130, null);
        imageView.d();
        TextView textView = new TextView(context);
        textView.setText(wi6.M0(2131745390, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(bm.o());
        r1c.X(textView, p0c.A6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(wi6.M0(2131745397, null));
        textView2.setTextSize(14.0f);
        r1c.X(textView2, p0c.s6, getResourceProvider());
        textView2.setGravity(17);
        cj2 cj2Var = new cj2(context, textView, textView2, imageView);
        cj2Var.setOrientation(1);
        cj2Var.setGravity(17);
        cj2Var.setPadding(bm.M(24.0f), bm.M(12.0f), bm.M(24.0f), bm.M(12.0f));
        cj2Var.addView((View) imageView, n6f.t(130, 130, 1, 0, 0, 0, 16));
        cj2Var.addView(textView, n6f.o(-1, -2));
        cj2Var.addView(textView2, n6f.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return cj2Var;
    }

    public final void A1(int i) {
        nu7 nu7Var;
        int height;
        Iterator it;
        float size;
        tu7 tu7Var;
        int i2;
        tu7 tu7Var2;
        int indexOf;
        int i3;
        uu7 uu7Var;
        int i4;
        View view;
        Integer num;
        float f;
        uu7 g0 = g0(i);
        ou7 ou7Var = this.b[i];
        if (g0 != null) {
            ArrayList arrayList = g0.d;
            ArrayList arrayList2 = g0.c;
            if (!this.h) {
                nu7 nu7Var2 = ou7Var.h;
                HashMap hashMap = ou7Var.L;
                if (nu7Var2 != null && ou7Var.u) {
                    if ((!ou7Var.t || !ou7Var.y) && !ou7Var.w && !V0() && (height = (nu7Var = ou7Var.h).getHeight()) > 0) {
                        HashMap hashMap2 = new HashMap();
                        for (int i5 = 0; i5 < nu7Var.getChildCount(); i5++) {
                            View childAt = nu7Var.getChildAt(i5);
                            if (childAt instanceof cd4) {
                                cd4 cd4Var = (cd4) childAt;
                                if (cd4Var.getMessage() != null) {
                                    String F1 = F1(cd4Var.getMessage().k);
                                    hashMap2.put(F1, childAt);
                                    hashMap.put(F1, Integer.valueOf(childAt.getHeight()));
                                }
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = ou7Var.a;
                        int size2 = arrayList4.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            Object obj = arrayList4.get(i6);
                            i6++;
                            if (obj instanceof fc7) {
                                arrayList3.add(F1(((fc7) obj).k));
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
                                tu7Var = null;
                                if (arrayList2.isEmpty()) {
                                    break;
                                }
                                if (arrayList.isEmpty()) {
                                    tu7Var2 = null;
                                } else {
                                    tu7Var2 = (tu7) o40.h(i7, arrayList);
                                }
                                if (tu7Var2 == null) {
                                    indexOf = -1;
                                } else {
                                    indexOf = arrayList3.indexOf(tu7Var2.i);
                                }
                                if (tu7Var2 != null) {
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
                                int size4 = (tu7Var2 != null && ou7Var.v) ? arrayList3.size() - 1 : arrayList3.size();
                                int i11 = indexOf + 1;
                                float f3 = 0.0f;
                                while (true) {
                                    uu7Var = g0;
                                    if (i11 >= size4) {
                                        break;
                                    }
                                    View view2 = (View) hashMap2.get(arrayList3.get(i11));
                                    if (view2 == null && i11 > i8) {
                                        i4 = i2;
                                    } else {
                                        i4 = 0;
                                    }
                                    if (i4 != 0 && tu7Var2 != null) {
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
                                    if (i11 >= i10 && (tu7Var2 == null || f3 >= (height << 1))) {
                                        if (view != null) {
                                            if (view.getBottom() >= height) {
                                                break;
                                            }
                                        } else if (i4 != 0) {
                                            break;
                                        }
                                    }
                                    i11++;
                                    g0 = uu7Var;
                                }
                                i11 = -1;
                                if (i11 < 0 && tu7Var2 == null && ou7Var.v) {
                                    i11 = Math.min(i10, arrayList3.size() - 1);
                                }
                                if (i11 < 0) {
                                    break;
                                }
                                tu7 tu7Var3 = (tu7) arrayList2.remove(0);
                                tu7Var3.i = (String) arrayList3.get(i11);
                                arrayList.add(tu7Var3);
                                i7 = i2;
                                i9 = i7;
                                g0 = uu7Var;
                            }
                            i2 = i7;
                            if (i9 != 0) {
                                Z1(ou7Var);
                            }
                            if (!arrayList.isEmpty()) {
                                tu7Var = (tu7) o40.h(i2, arrayList);
                            }
                            tu7 tu7Var4 = tu7Var;
                            if (arrayList2.isEmpty()) {
                                if (tu7Var4 == null || (arrayList3.indexOf(tu7Var4.i) <= i8 && !ou7Var.v)) {
                                    I1(i);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Override
    public final y55 B() {
        return getBaseSimpleGlass().f();
    }

    public final nu7 B0(Context context, int i) {
        ou7 ou7Var = this.b[i];
        nu7 nu7Var = new nu7(this, context, i, new f(this, i, ou7Var, context, (byte) 7), new wf(this, i, ou7Var, (byte) 10), new qh(this, i, (byte) 14));
        nu7Var.setClipToPadding(false);
        nu7Var.setPadding(0, K0(), 0, L0(i));
        nu7Var.l(new ju7(this, i, nu7Var, ou7Var));
        this.glassEngine.b(nu7Var);
        return nu7Var;
    }

    public final void C0(Context context, int i) {
        ou7 ou7Var = this.b[i];
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        qu7 qu7Var = new qu7(context);
        sm0 sm0Var = this.F0;
        if (sm0Var == null) {
            u55 u55Var = new u55();
            this.a = u55Var;
            u55Var.a(getThemedColor(p0c.X5));
            sm0 sm0Var2 = new sm0(u55Var, u55Var, u55Var);
            this.F0 = sm0Var2;
            sm0Var = sm0Var2;
        }
        qm0 c = sm0Var.c(qu7Var, new jm0(p0c.X5, this.resourceProvider), false);
        c.r(bm.M(8.0f));
        c.s(bm.M(22.0f));
        qu7Var.setBackground(c);
        qu7Var.setPadding(bm.M(11.0f), bm.M(11.0f), bm.M(11.0f), bm.M(11.0f));
        bdf.b(qu7Var, 0.02f, 1.2f);
        int i2 = p0c.Bi;
        int themedColor = getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(bm.M(14.0f), 0, bm.M(16.0f), 0);
        linearLayout.setDuplicateParentStateEnabled(true);
        int M = bm.M(19.0f);
        int themedColor2 = getThemedColor(p0c.xi);
        int p1 = p0c.p1(0.18f, getThemedColor(i2));
        linearLayout.setBackground(p0c.h0(M, M, M, M, themedColor2, p1, p1));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232460);
        imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
        linearLayout.addView(imageView, n6f.r(16, 16, 16));
        TextView textView = new TextView(context);
        textView.setTextSize(14.0f);
        textView.setTypeface(bm.o());
        textView.setSingleLine(true);
        textView.setTextColor(themedColor);
        textView.setText(wi6.M0(2131747893, null));
        linearLayout.addView(textView, n6f.t(-2, -2, 16, 5, 0, 0, 0));
        qu7Var.addView(linearLayout, n6f.e(-2, -1, 17));
        qu7Var.setOnClickListener(new w0(this, i, (byte) 14));
        qu7Var.setVisibility(4);
        qu7Var.setAlpha(0.0f);
        frameLayout.addView(qu7Var, n6f.e(-2, -1, 17));
        ou7Var.k = frameLayout;
        ou7Var.l = qu7Var;
        ou7Var.m = linearLayout;
        ou7Var.n = imageView;
        ou7Var.o = textView;
        ou7Var.p = Boolean.FALSE;
    }

    public final void C1(int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.su7.C1(int):void");
    }

    public final void D0(String str) {
        int i;
        HashSet g = kv7.g(this.currentAccount);
        if (g == null) {
            g = new HashSet();
        }
        if (g.add(str)) {
            kv7.o(this.currentAccount, g);
            kv7.k(this.currentAccount, null);
        }
        n0();
        boolean[] zArr = new boolean[1];
        String G02 = qgc.G0(str, zArr, null);
        if (zArr[0]) {
            i = 2131754349;
        } else {
            i = 2131754348;
        }
        j41.b0(this).K(2131624106, qgc.A0(bm.W2(wi6.a0(null, null, i, G02))), wi6.M0(2131745079, null), new qt7(this, (byte) 13)).j();
    }

    public final void D1(zv1 zv1Var, int i, fc7 fc7Var) {
        ee4 F0 = F0(i, fc7Var, "open_post", null);
        ce4 ce4Var = F0.f;
        if (ce4Var != null) {
            zv1Var.Mb = new yz0(ce4Var, new int[]{F0.d}, fc7Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        zv1Var.Nb = F0;
    }

    public final String E0(int i, fc7 fc7Var) {
        String j;
        if (i == 0 && fc7Var != null && yv7.f(this.currentAccount)) {
            TLRPC.Message message = fc7Var.k;
            yv7 yv7Var = this.q0;
            if (yv7Var.k(message) != 0 && (j = yv7Var.j(fc7Var.k)) != null && !"?".equals(j) && qgc.G0(j, null, null) != null) {
                return j;
            }
        }
        return null;
    }

    public final c8 E1(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, boolean z2, int i, String str, Runnable runnable) {
        c8 c8Var = new c8(0, this.resourceProvider, getParentActivity(), z, z2);
        c8Var.k(str, i, null);
        c8Var.setMinimumWidth(160);
        c8Var.setOnClickListener(new sy5(this, runnable, (byte) 15));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        return c8Var;
    }

    @Override
    public final void F() {
        v0();
        ks1 ks1Var = this.x;
        if (ks1Var != null) {
            t1(ks1Var.getCurrentPosition());
        }
    }

    public final ee4 F0(int i, fc7 fc7Var, String str, String str2) {
        long j;
        int i1;
        String str3;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-fc7.E0(fc7Var.k)));
        long E0 = fc7.E0(fc7Var.k);
        if (M0 != null && !M0.min) {
            j = M0.access_hash;
        } else {
            j = 0;
        }
        ou7[] ou7VarArr = this.b;
        Integer num = (Integer) ou7VarArr[i].e.get(F1(fc7Var.k));
        if (num != null) {
            i1 = num.intValue();
        } else {
            i1 = fc7Var.i1();
        }
        if (i == 2) {
            str3 = "search";
        } else if (i == 1) {
            str3 = "added";
        } else {
            str3 = "feed";
        }
        return new ee4(E0, j, i1, str, str2, str3, (ce4) ou7VarArr[i].d.get(F1(fc7Var.k)), be4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final LinearLayout G0(int i, Runnable runnable, Runnable runnable2) {
        boolean z;
        int i2;
        int i3;
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(bm.M(220.0f));
        linearLayout.setMinimumHeight(bm.M(64.0f));
        int themedColor = getThemedColor(p0c.z8);
        int themedColor2 = getThemedColor(p0c.y8);
        int themedColor3 = getThemedColor(p0c.C5);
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
                i2 = 2131232336;
            } else {
                i2 = 2131232335;
            }
            imageView.setImageResource(i2);
            imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout2.addView(imageView, n6f.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            if (z) {
                i3 = 2131747898;
            } else {
                i3 = 2131747891;
            }
            textView.setText(wi6.M0(i3, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, n6f.t(-2, -2, 1, 0, 3, 0, 0));
            float M = bm.M(i);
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
            linearLayout2.setOnClickListener(new vy2(z, runnable, runnable2, (byte) 2));
            linearLayout.addView(linearLayout2, n6f.l(1.0f, 0, -1));
        }
        return linearLayout;
    }

    public final void H0() {
        boolean z;
        if (pk7.u1(this.currentAccount).a4.getBoolean("news_pinch_done", false)) {
            return;
        }
        pk7.u1(this.currentAccount).a4.edit().putBoolean("news_pinch_done", true).apply();
        this.y0 = true;
        if (this.V.b > 0.5f) {
            z = true;
        } else {
            z = false;
        }
        this.z0 = z;
        ou7[] ou7VarArr = this.b;
        Z1(ou7VarArr[0]);
        Z1(ou7VarArr[1]);
    }

    public final void H1(ee4 ee4Var) {
        this.b0.b();
        String i = be4.i(this.currentAccount);
        if (i != null) {
            be4.e.postRunnable(new ud4(i, ee4Var, (byte) 0));
        }
    }

    public final int I0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.su7.I0():int");
    }

    public final void I1(int i) {
        uu7 g0 = g0(i);
        if (g0 != null && !this.h) {
            int i2 = this.classGuid;
            pt7 pt7Var = new pt7(this, i, (byte) 1);
            if (!g0.g && !g0.h && g0.c.isEmpty()) {
                g0.g = true;
                TLMethod_feed_getSponsoredMessages tLMethod_feed_getSponsoredMessages = new TLMethod_feed_getSponsoredMessages();
                tLMethod_feed_getSponsoredMessages.for_you = g0.b;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(g0.a);
                int sendRequestTyped = connectionsManager.sendRequestTyped(tLMethod_feed_getSponsoredMessages, new tc((byte) 0), new ji7(g0, pt7Var, (byte) 2));
                if (i2 != 0) {
                    connectionsManager.bindRequestToGuid(sendRequestTyped, i2);
                }
            }
        }
    }

    public final void J0(int i, fc7 fc7Var, ArrayList arrayList) {
        String sb;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-fc7.E0(fc7Var.k)));
        if (TextUtils.isEmpty(bf2.K(M0, false))) {
            sb = null;
        } else {
            String K = bf2.K(getMessagesController().M0(Long.valueOf(-fc7.E0(fc7Var.k))), false);
            String l = o40.l(new StringBuilder("https://"), getMessagesController().P2, "/");
            if (!TextUtils.isEmpty(K)) {
                StringBuilder p = vu8.p(l, K, "/");
                p.append(fc7Var.i1());
                sb = p.toString();
            } else {
                StringBuilder m = o40.m(l, "c/");
                m.append(-fc7.E0(fc7Var.k));
                m.append("/");
                m.append(fc7Var.i1());
                sb = m.toString();
            }
        }
        tpa tpaVar = new tpa(getParentActivity(), arrayList, null, bf2.V(M0), sb, false, this.resourceProvider);
        tpaVar.j2 = new kq(this, i, fc7Var, (byte) 11);
        showDialog(tpaVar);
    }

    public final void J1(int i) {
        TLRPC.Message message;
        if (i != 0 && i != 1) {
            return;
        }
        ou7 ou7Var = this.b[i];
        en7 messagesStorage = getMessagesStorage();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = ou7Var.a;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            if (obj instanceof fc7) {
                i2++;
                if (i2 > 300) {
                    break;
                }
                fc7 fc7Var = (fc7) obj;
                ArrayList arrayList3 = (ArrayList) ou7Var.c.get(fc7Var);
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    int size2 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList3.get(i4);
                        i4++;
                        fc7 fc7Var2 = (fc7) obj2;
                        if (fc7Var2 != null && (message = fc7Var2.k) != null) {
                            arrayList.add(message);
                        }
                    }
                } else {
                    TLRPC.Message message2 = fc7Var.k;
                    if (message2 != null) {
                        arrayList.add(message2);
                    }
                }
            }
        }
        TL_feed.FeedPosition feedPosition = ou7Var.I;
        TL_feed.FeedPosition feedPosition2 = ou7Var.J;
        messagesStorage.getClass();
        messagesStorage.a.b(new ef7(messagesStorage, i, new ArrayList(arrayList), feedPosition, feedPosition2, (byte) 23));
    }

    public final int K0() {
        int i;
        dxa dxaVar = this.simpleActionBar;
        if (dxaVar == null) {
            return a.getCurrentActionBarHeight();
        }
        if (dxaVar.getOccupyStatusBar()) {
            i = bm.m;
        } else {
            i = 0;
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + i;
    }

    public final void K1() {
        int U;
        if (this.f0 == 0) {
            return;
        }
        int i = 0;
        nu7 nu7Var = this.b[0].h;
        String str = null;
        if (nu7Var != null && nu7Var.canScrollVertically(-1)) {
            int i2 = Integer.MAX_VALUE;
            String str2 = null;
            int i3 = 0;
            while (i < nu7Var.getChildCount()) {
                View childAt = nu7Var.getChildAt(i);
                if (childAt instanceof cd4) {
                    cd4 cd4Var = (cd4) childAt;
                    if (cd4Var.getMessage() != null && (U = RecyclerView.U(childAt)) >= 0 && U < i2 && childAt.getBottom() > nu7Var.getPaddingTop()) {
                        str2 = F1(cd4Var.getMessage().k);
                        i3 = childAt.getTop() - nu7Var.getPaddingTop();
                        i2 = U;
                    }
                }
                i++;
            }
            i = i3;
            str = str2;
        }
        pk7.u1(this.currentAccount).a4.edit().putLong("news_for_you_viewed", this.f0).putString("news_for_you_post", str).putInt("news_for_you_offset", i).apply();
    }

    public final int L0(int i) {
        int i2;
        int i3 = this.H;
        if (I0() != 0) {
            i2 = 60;
        } else {
            i2 = 0;
        }
        int M = bm.M(i2 + 72) + i3;
        if (i == 2) {
            return Math.max(M, this.P);
        }
        return M;
    }

    public final void L1(int i) {
        ou7 ou7Var;
        nu7 nu7Var;
        if (i >= 0) {
            ou7[] ou7VarArr = this.b;
            if (i < ou7VarArr.length && (nu7Var = (ou7Var = ou7VarArr[i]).h) != null) {
                if (nu7Var.f3.K0() < 2) {
                    ou7Var.h.E0(0);
                    return;
                }
                this.Y[i] = null;
                q37 q37Var = ou7Var.i;
                if (q37Var == null) {
                    nu7 nu7Var2 = ou7Var.h;
                    q37Var = new q37(nu7Var2, nu7Var2.f3);
                    ou7Var.i = q37Var;
                    q37Var.h = new nt7(this);
                    q37Var.i = new cz3(this, (byte) 1);
                }
                q37Var.e(1);
                ou7Var.i.d(0, 0, false, false);
            }
        }
    }

    public final float M0(int i) {
        float N1 = N1(i);
        int K0 = K0() - bm.M(9.0f);
        return Math.max(K0(), ((bm.M(48.0f) + K0) - bm.M(4.0f)) - N1);
    }

    public final void M1(String str) {
        boolean z;
        if (!str.equals(this.R)) {
            this.R = str;
            ou7[] ou7VarArr = this.b;
            ou7 ou7Var = ou7VarArr[2];
            qt7 qt7Var = this.S;
            if (qt7Var != null) {
                bm.r(qt7Var);
            }
            this.S = null;
            ou7Var.a.clear();
            ou7Var.b.clear();
            ou7Var.c.clear();
            ou7Var.d.clear();
            s0(2);
            ou7Var.e.clear();
            ou7Var.q = null;
            ou7Var.u = false;
            ou7Var.w = false;
            ou7Var.v = false;
            ou7Var.x = false;
            Z1(ou7Var);
            if (this.N && !TextUtils.isEmpty(this.R)) {
                z = true;
            } else {
                z = false;
            }
            if (this.O != z) {
                this.O = z;
                nu7 nu7Var = ou7VarArr[2].h;
                j0(this.x, !z);
                j0(nu7Var, z);
                if (z) {
                    nu7Var.B0(0);
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
                duration.addUpdateListener(new tt7(this, (byte) 1));
                duration.start();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            qt7 qt7Var2 = new qt7(this, (byte) 1);
            this.S = qt7Var2;
            bm.h3(qt7Var2, 500L);
        }
    }

    public final int N0() {
        int i;
        dxa dxaVar = this.simpleActionBar;
        if (dxaVar != null && dxaVar.getOccupyStatusBar()) {
            i = bm.m;
        } else {
            i = 0;
        }
        return ((a.getCurrentActionBarHeight() - bm.M(48.0f)) / 2) + i;
    }

    public final float N1(int i) {
        nu7 nu7Var;
        View m;
        int M = bm.M(48.0f);
        if (i < 0 || i >= 2 || (nu7Var = this.b[i].h) == null || nu7Var.getChildCount() == 0) {
            return 0.0f;
        }
        if (nu7Var.f3.K0() > 0 || (m = nu7Var.f3.m(0)) == null || (nu7Var.W1 && m.getTranslationY() == 0.0f)) {
            return M;
        }
        return Math.max(0.0f, Math.min(M, nu7Var.getPaddingTop() - m.getY()));
    }

    public final void O0() {
        try {
            View view = this.fragmentView;
            if (view != null) {
                view.performHapticFeedback(3, 2);
            }
        } catch (Exception unused) {
        }
    }

    public final void O1(int i, fc7 fc7Var, boolean z) {
        if (z) {
            H1(F0(i, fc7Var, "feed.likePost", null));
            xu2.u(null, 2131747897, j41.b0(this), 2131624111, 36);
            return;
        }
        im7 im7Var = new im7(new WeakReference(this), new int[]{2}, (byte) 13);
        this.b0.b();
        int i2 = this.currentAccount;
        ee4 F0 = F0(i, fc7Var, "feed.dislikePost", null);
        String i3 = be4.i(i2);
        if (i3 != null) {
            be4.e.postRunnable(new n13(F0, im7Var, i3));
        }
        kv7.m(this.currentAccount, -fc7.E0(fc7Var.k), new w85(this, im7Var, (byte) 15), true);
        ou7 ou7Var = this.b[i];
        if (ou7Var.a.remove(fc7Var)) {
            ou7Var.c.remove(fc7Var);
            Z1(ou7Var);
        }
        xu2.u(null, 2131747890, j41.b0(this), 2131624110, 36);
    }

    @Override
    public final void P() {
        int i = this.Q;
        if (this.P == i) {
            return;
        }
        this.P = i;
        a2(false);
    }

    public final void P1(boolean z, boolean z2) {
        ou7[] ou7VarArr;
        float f;
        if (this.U != z) {
            this.U = z;
            Arrays.fill(this.D0, -1);
            b2(true);
            pk7.e1().edit().putBoolean("news_expanded", z).apply();
            O0();
            int i = 0;
            while (true) {
                ou7VarArr = this.b;
                if (i >= ou7VarArr.length) {
                    break;
                }
                ku7[] ku7VarArr = this.Y;
                if (!z2) {
                    ku7VarArr[i] = t0(i);
                } else {
                    ku7 ku7Var = ku7VarArr[i];
                    if (ku7Var != null) {
                        ku7Var.d = false;
                    }
                }
                i++;
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            for (pu7 pu7Var : this.W.values()) {
                pu7Var.a(f);
            }
            this.V.a(f);
            if (!pk7.u1(this.currentAccount).a4.getBoolean("news_pinch_done", false) && !this.y0) {
                for (int i2 = 0; i2 < 2; i2++) {
                    Z1(ou7VarArr[i2]);
                }
            }
        }
    }

    public final void Q1(boolean z) {
        if (getParentLayout() != null) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof qq6) {
                    ((qq6) eVar).F.a(z, true);
                }
            }
        }
    }

    @Override
    public final View R() {
        return this.fragmentView;
    }

    public final vm0 R0(boolean z) {
        float f;
        float f2;
        vm0 vm0Var = new vm0(this.resourceProvider);
        vm0Var.e = new ut7((byte) 0);
        vm0Var.f(285212672, 117440511);
        vm0Var.e(536870912, 301989887);
        vm0Var.d(536870912, 83886079);
        if (z) {
            f = 1.75f;
        } else {
            f = 2.667f;
        }
        float O = bm.O(f);
        if (z) {
            f2 = 0.6f;
        } else {
            f2 = 0.85f;
        }
        float O2 = bm.O(f2);
        vm0Var.n = O;
        vm0Var.r = O2;
        float O3 = bm.O(0.4f);
        float O4 = bm.O(0.4f);
        vm0Var.f = O3;
        vm0Var.h = O4;
        return vm0Var;
    }

    public final void R1(boolean z) {
        float f;
        if (this.N == z) {
            return;
        }
        this.N = z;
        if (!z) {
            M1("");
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
        ofFloat.addUpdateListener(new tt7(this, (byte) 0));
        this.G.setDuration(350L);
        this.G.setInterpolator(a73.h);
        this.G.start();
        c2(0, true);
        c2(1, true);
        a2(true);
    }

    public final void S1(mc4 mc4Var) {
        int i;
        boolean z;
        final tu7 ad = mc4Var.getAd();
        if (ad != null) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = ad.b;
            String str = ad.f;
            if (this.fragmentView != null) {
                final g16 L = g16.L(this, mc4Var);
                g16 M = L.M();
                c8 c8Var = null;
                M.b(2131232071, wi6.M0(2131753742, null), new mo1(L, (byte) 0), false);
                M.k();
                if (!TextUtils.isEmpty(str)) {
                    String str2 = "";
                    if (str != null) {
                        try {
                            Uri parse = Uri.parse(str);
                            if (parse.getHost() != null) {
                                str = s11.x(parse, null, null, s11.a(parse.getHost()), null);
                            }
                        } catch (Exception unused) {
                        }
                        str2 = str.replaceFirst("(?i)^https?://", "");
                    }
                    M.b(2131232218, str2, new Runnable(this) {
                        public final su7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            tu7 tu7Var = ad;
                            g16 g16Var = L;
                            su7 su7Var = this.b;
                            switch (b) {
                                case 0:
                                    g16Var.v();
                                    su7Var.y1(tu7Var);
                                    return;
                                default:
                                    su7Var.l1(g16Var, tu7Var);
                                    return;
                            }
                        }
                    }, false);
                    View C = M.C();
                    if (C instanceof c8) {
                        c8 c8Var2 = (c8) C;
                        c8Var2.setMultiline(false);
                        an textView = c8Var2.getTextView();
                        textView.setMaxWidth(bm.M(260.0f));
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                    }
                    if (C != null) {
                        C.setOnLongClickListener(new v0(this, ad, (byte) 5));
                    }
                }
                String str3 = ad.g;
                if (str3 != null) {
                    M.b(2131232102, str3, new bu7(this, ad, (byte) 0), false);
                }
                String str4 = ad.h;
                if (str4 != null) {
                    M.b(2131232199, str4, new bu7(this, ad, (byte) 1), false);
                }
                L.b(2131232102, wi6.M0(2131744729, null), new j20(L, M, (byte) 6), false);
                L.k();
                L.b(2131232117, wi6.M0(2131751723, null), new bu7(this, ad, (byte) 2), false);
                L.b(2131232199, wi6.M0(2131754939, null), new qt7(this, (byte) 5), false);
                if (tL_sponsoredMessage.can_report) {
                    L.b(2131232082, wi6.M0(2131745820, null), new Runnable(this) {
                        public final su7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            tu7 tu7Var = ad;
                            g16 g16Var = L;
                            su7 su7Var = this.b;
                            switch (b) {
                                case 0:
                                    g16Var.v();
                                    su7Var.y1(tu7Var);
                                    return;
                                default:
                                    su7Var.l1(g16Var, tu7Var);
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
                int M2 = bm.M(48.0f);
                if (tL_sponsoredMessage.can_report) {
                    i = 4;
                } else {
                    i = 3;
                }
                int M3 = bm.M(16.0f) + bm.M(8.0f) + (M2 * i);
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                int K0 = K0() + iArr[1];
                int M4 = bm.M(72.0f) + ((this.fragmentView.getRootView().getHeight() - iArr[1]) - this.fragmentView.getHeight()) + this.H;
                int width = mc4Var.getWidth();
                float f = width;
                float d = j47.d((((this.fragmentView.getRootView().getHeight() - K0) - M4) - M3) - bm.M(16.0f), mc4Var.getHeight(), (width - bm.M(16.0f)) / f, 0.3f);
                float M5 = bm.M(22.0f) / d;
                O0();
                L.Z(new lu7(M5, d, getThemedColor(p0c.X5)));
                L.y = true;
                L.z = true;
                L.D = 0.5f;
                L.l = (int) M5;
                L.k = 0;
                L.u = true;
                L.v = true;
                L.S = true;
                L.b0 = d;
                L.a0 = true;
                L.W = K0;
                L.X = M4;
                L.o0 = true;
                L.g0 = true;
                L.T = (byte) 3;
                L.d0(((1.0f - d) * f) / 2.0f, 0.0f);
                L.c0();
            }
        }
    }

    public final void T0() {
        wb wbVar = this.E0;
        if (wbVar != null && wbVar.getVisibility() == 0) {
            this.E0.setVisibility(8);
            this.E0.setBackground(null);
            Q1(true);
        }
    }

    public final void T1() {
        dxa dxaVar;
        View backButton;
        int i;
        nu7 nu7Var;
        if (!this.h && (this.fragmentView instanceof FrameLayout) && (dxaVar = this.simpleActionBar) != null && (backButton = dxaVar.getBackButton()) != null && backButton.getVisibility() == 0 && backButton.isAttachedToWindow()) {
            in5 in5Var = this.B0;
            if (in5Var != null) {
                in5Var.f(true);
            }
            in5 in5Var2 = new in5(getParentActivity(), 1);
            in5Var2.q(true);
            in5Var2.d = 3500L;
            in5Var2.U = true;
            in5Var2.e = true;
            in5Var2.r(12.0f);
            in5Var2.n(11.0f, 7.15f, 11.0f, 6.85f);
            in5Var2.w(14.0f);
            in5Var2.g1 = bm.O(16.0f);
            in5Var2.E = bm.O(7.0f);
            in5Var2.F = bm.O(6.0f);
            in5Var2.h1 = bm.O(2.5f);
            in5Var2.i1 = bm.O(4.0f);
            this.B0 = in5Var2;
            in5Var2.setPadding(Math.round(this.simpleActionBar.getLeft() + backButton.getLeft()), 0, bm.M(8.0f), 0);
            ks1 ks1Var = this.x;
            if (ks1Var != null) {
                i = ks1Var.getCurrentPosition();
            } else {
                i = 0;
            }
            ou7 ou7Var = this.b[i];
            if (Build.VERSION.SDK_INT >= 31 && (nu7Var = ou7Var.h) != null) {
                in5Var2.V0 = nu7Var;
                in5Var2.invalidate();
            } else {
                in5Var2.l(getBaseSimpleGlass().c);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wi6.M0(2131747875, null));
            spannableStringBuilder.setSpan(new vkc(bm.o()), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append('\n').append((CharSequence) wi6.M0(2131747874, null));
            in5Var2.u(spannableStringBuilder);
            in5Var2.r0 = new im7(this, in5Var2, (byte) 11);
            ((FrameLayout) this.fragmentView).addView(in5Var2, n6f.e(-1, 150, 55));
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            backButton.getLocationInWindow(iArr);
            this.fragmentView.getLocationInWindow(iArr2);
            float scaleX = ((backButton.getScaleX() * backButton.getWidth()) / 2.0f) + (iArr[0] - iArr2[0]);
            float height = backButton.getHeight() + (iArr[1] - iArr2[1]);
            in5Var2.p(0.0f, scaleX - in5Var2.getPaddingLeft());
            in5Var2.setTranslationY((height - bm.O(1.67f)) + bm.M(4.0f));
            in5Var2.x();
        }
    }

    public final boolean U0(int i) {
        if (i != 2 || !TextUtils.isEmpty(this.R)) {
            ou7 ou7Var = this.b[i];
            if ((i == 2 || ou7Var.E) && ou7Var.a.isEmpty()) {
                if (i == 2 || !ou7Var.y) {
                    if (ou7Var.t || !ou7Var.u) {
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

    public final int U1() {
        byte b = this.k0;
        if (b != 0) {
            return b;
        }
        if (!pk7.u1(this.currentAccount).a4.getBoolean("news_src_archive_answered", false) && kv7.b(this.currentAccount) > 0) {
            return 1;
        }
        if (pk7.u1(this.currentAccount).a4.getBoolean("news_src_folders_answered", false) || kv7.d(this.currentAccount).isEmpty()) {
            return 0;
        }
        return 2;
    }

    public final boolean V0() {
        if (!this.V.b()) {
            for (pu7 pu7Var : this.W.values()) {
                if (pu7Var.b()) {
                    return true;
                }
            }
            for (pu7 pu7Var2 : this.X.values()) {
                if (pu7Var2.b()) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public final HashSet V1() {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList = this.b[1].a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof fc7) {
                long E0 = fc7.E0(((fc7) obj).k);
                if (hashSet2.add(Long.valueOf(E0)) && kv7.h(this.currentAccount, E0)) {
                    hashSet.add(Long.valueOf(E0));
                }
            }
        }
        return hashSet;
    }

    @Override
    public final boolean W(MotionEvent motionEvent, boolean z) {
        int[] iArr;
        if (!Y0(z)) {
            ou7[] ou7VarArr = this.b;
            int length = ou7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    nu7 nu7Var = ou7VarArr[i].h;
                    if (vu8.B(nu7Var) && nu7Var.u3) {
                        break;
                    }
                    i++;
                } else if (motionEvent.getPointerCount() <= 1) {
                    if (!this.O) {
                        ks1 ks1Var = this.x;
                        if (ks1Var != null && !ks1Var.s()) {
                            this.simpleActionBar.getLocationOnScreen(new int[2]);
                            if (motionEvent.getRawY() < this.simpleActionBar.getHeight() + iArr[1] || z || this.x.getCurrentPosition() <= 0) {
                            }
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final void W1(int i) {
        nu7 nu7Var;
        if (!this.h && !this.N && i == 1) {
            ks1 ks1Var = this.x;
            if (ks1Var == null || ks1Var.getCurrentPosition() == i) {
                ou7 ou7Var = this.b[i];
                HashSet hashSet = ou7Var.f;
                if (!hashSet.isEmpty() && (nu7Var = ou7Var.h) != null && nu7Var.getChildCount() != 0) {
                    nu7 nu7Var2 = ou7Var.h;
                    int round = Math.round(M0(i));
                    int height = nu7Var2.getHeight() - nu7Var2.getPaddingBottom();
                    View m = nu7Var2.f3.m(0);
                    if (m == null || m.getTop() < round - bm.M(1.0f)) {
                        int i2 = -1;
                        if (nu7Var2.canScrollVertically(-1)) {
                            for (int i3 = 0; i3 < nu7Var2.getChildCount(); i3++) {
                                View childAt = nu7Var2.getChildAt(i3);
                                int U = RecyclerView.U(childAt);
                                if (U >= 0 && childAt.getTop() >= round - bm.M(1.0f) && childAt.getBottom() <= bm.M(1.0f) + height && (i2 < 0 || U < i2)) {
                                    i2 = U;
                                }
                            }
                            if (i2 >= 0) {
                                HashSet hashSet2 = new HashSet();
                                for (int i4 = 0; i4 < i2; i4++) {
                                    ykc G = nu7Var2.g3.G(i4);
                                    if (G != null) {
                                        Object obj = G.H;
                                        if (obj instanceof fc7) {
                                            String F1 = F1(((fc7) obj).k);
                                            if (hashSet.contains(F1)) {
                                                hashSet2.add(F1);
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

    public final boolean X0(int i, fc7 fc7Var) {
        float f;
        pu7 pu7Var = (pu7) this.W.get(B1(i, fc7Var));
        if (pu7Var != null) {
            f = pu7Var.b;
        } else {
            f = this.V.b;
        }
        if (f > 0.5f) {
            return true;
        }
        return false;
    }

    public final void X1(int i) {
        ou7 ou7Var;
        nu7 nu7Var;
        yv7 yv7Var;
        if (i == 0 && yv7.f(this.currentAccount) && (nu7Var = (ou7Var = this.b[i]).h) != null && nu7Var.g3 != null) {
            int K0 = nu7Var.f3.K0();
            int M0 = ou7Var.h.f3.M0();
            if (K0 >= 0) {
                int size = ou7Var.h.g3.E.size();
                while (true) {
                    yv7Var = this.q0;
                    if (K0 > M0 || K0 >= size) {
                        break;
                    }
                    ykc G = ou7Var.h.g3.G(K0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof fc7) {
                            TLRPC.Message message = ((fc7) obj).k;
                            int i2 = yv7Var.a;
                            if (yv7.d(message) && yv7.f(i2) && !yv7Var.l) {
                                wv7.b(i2).c(new tv7(yv7Var, message, (byte) 1));
                            }
                        }
                    }
                    K0++;
                }
                int i3 = 0;
                for (int i4 = M0 + 1; i4 < size && i3 < 12; i4++) {
                    ykc G2 = ou7Var.h.g3.G(i4);
                    if (G2 != null) {
                        Object obj2 = G2.H;
                        if (obj2 instanceof fc7) {
                            TLRPC.Message message2 = ((fc7) obj2).k;
                            int i5 = yv7Var.a;
                            if (yv7.d(message2) && yv7.f(i5) && !yv7Var.l) {
                                String g = yv7.g(message2);
                                if (!yv7Var.c.containsKey(g) && !yv7Var.d.containsKey(g)) {
                                    wv7.b(i5).c(new tv7(yv7Var, message2, (byte) 0));
                                }
                            }
                            i3++;
                        }
                    }
                }
            }
        }
    }

    public final boolean Y0(boolean z) {
        nu7 nu7Var;
        ou7 ou7Var;
        if (wi6.a0 == z) {
            boolean z2 = this.O;
            ou7[] ou7VarArr = this.b;
            if (z2) {
                ou7Var = ou7VarArr[2];
            } else {
                ks1 ks1Var = this.x;
                if (ks1Var != null) {
                    ou7Var = ou7VarArr[ks1Var.getCurrentPosition()];
                } else {
                    nu7Var = null;
                    if (!vu8.B(nu7Var) && nu7Var.o3) {
                        return true;
                    }
                }
            }
            nu7Var = ou7Var.h;
            return !vu8.B(nu7Var) ? false : false;
        }
        return false;
    }

    public final void Z0(nu7 nu7Var) {
        this.p0 = null;
        if (this.b[1].h != nu7Var) {
            return;
        }
        nu7Var.g3.O(false);
        nu7Var.B0(0);
        nu7Var.setTranslationY(bm.M(12.0f));
        nu7Var.animate().alpha(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(a73.h).withEndAction(null).start();
        this.glassEngine.g();
    }

    public final void Z1(ou7 ou7Var) {
        nu7 nu7Var = ou7Var.h;
        if (nu7Var != null) {
            nu7Var.g3.O(true);
        }
        if (ou7Var.h != null && yv7.f(this.currentAccount)) {
            int i = 0;
            while (true) {
                ou7[] ou7VarArr = this.b;
                if (i < ou7VarArr.length) {
                    if (ou7VarArr[i] == ou7Var) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                ou7Var.h.post(new pt7(this, i, (byte) 0));
            }
        }
    }

    public final void a1(int r28, defpackage.ou7 r29, android.content.Context r30, java.util.ArrayList r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.su7.a1(int, ou7, android.content.Context, java.util.ArrayList):void");
    }

    public final void a2(boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.su7.a2(boolean):void");
    }

    public final void b1(int r29, defpackage.ou7 r30, defpackage.ykc r31, android.view.View r32, java.lang.Float r33, java.lang.Float r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.su7.b1(int, ou7, ykc, android.view.View, java.lang.Float, java.lang.Float):void");
    }

    public final void b2(boolean z) {
        int i;
        cd9 cd9Var;
        kxa kxaVar = this.M;
        if (kxaVar != null) {
            if (this.U) {
                i = 2131747904;
            } else {
                i = 2131747901;
            }
            kxaVar.setContentDescription(wi6.M0(i, null));
            fd9 iconView = this.M.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.v0 == null) {
                cd9 cd9Var2 = new cd9(2131624092, bm.M(24.0f), bm.M(24.0f));
                cd9Var2.N(iconView);
                cd9Var2.F(true);
                cd9Var2.h = true;
                cd9Var2.G(0);
                this.v0 = cd9Var2;
                cd9 cd9Var3 = new cd9(2131624089, bm.M(24.0f), bm.M(24.0f));
                cd9Var3.N(iconView);
                cd9Var3.F(true);
                cd9Var3.h = true;
                cd9Var3.G(0);
                this.w0 = cd9Var3;
            }
            if (this.U) {
                cd9Var = this.w0;
            } else {
                cd9Var = this.v0;
            }
            if (z && (Build.VERSION.SDK_INT < 26 || ValueAnimator.areAnimatorsEnabled())) {
                this.v0.I(0);
                this.w0.I(0);
                iconView.setImageDrawable(cd9Var);
                cd9Var.start();
                return;
            }
            cd9Var.stop();
            cd9Var.J(cd9Var.e[0] - 1, false, false);
            iconView.setImageDrawable(cd9Var);
        }
    }

    public final Boolean c1(final int i, ykc ykcVar, View view) {
        boolean z;
        final fc7 fc7Var;
        g16 g16Var;
        final int i2;
        int width;
        int i3;
        Bundle bundle;
        String str;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        int i4;
        boolean z2;
        int i5;
        su7 su7Var = this;
        if (view instanceof mc4) {
            su7Var.S1((mc4) view);
            return Boolean.TRUE;
        }
        Object obj = ykcVar.H;
        if ((obj instanceof fc7) && (view instanceof cd4)) {
            cd4 cd4Var = (cd4) view;
            final fc7 fc7Var2 = (fc7) obj;
            ArrayList arrayList = (ArrayList) ykcVar.I;
            pu7 pu7Var = (pu7) su7Var.W.get(B1(i, fc7Var2));
            if (pu7Var == null) {
                pu7Var = su7Var.V;
            }
            if (!pu7Var.b() && su7Var.fragmentView != null) {
                if (i != 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (arrayList == null || arrayList.isEmpty()) {
                    arrayList = new ArrayList(Collections.singletonList(fc7Var2));
                }
                final ArrayList arrayList2 = arrayList;
                if (!su7Var.X0(i, fc7Var2)) {
                    if (su7Var.getParentActivity() != null) {
                        Point point = bm.q;
                        if (point.x <= point.y) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", -fc7.E0(fc7Var2.k));
                            bundle2.putInt("message_id", fc7Var2.i1());
                            if (su7Var.getMessagesController().C(bundle2, su7Var, null, null)) {
                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232597, 2, su7Var.resourceProvider, su7Var.getParentActivity());
                                if (z) {
                                    actionBarPopupWindow$ActionBarPopupWindowLayout2.a(su7Var.G0(12, new Runnable(su7Var) {
                                        public final su7 b;

                                        {
                                            this.b = su7Var;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            fc7 fc7Var3 = fc7Var2;
                                            int i6 = i;
                                            su7 su7Var2 = this.b;
                                            switch (b) {
                                                case 0:
                                                    su7Var2.finishPreviewFragment();
                                                    su7Var2.O1(i6, fc7Var3, true);
                                                    return;
                                                default:
                                                    su7Var2.finishPreviewFragment();
                                                    su7Var2.O1(i6, fc7Var3, false);
                                                    return;
                                            }
                                        }
                                    }, new Runnable(su7Var) {
                                        public final su7 b;

                                        {
                                            this.b = su7Var;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            fc7 fc7Var3 = fc7Var2;
                                            int i6 = i;
                                            su7 su7Var2 = this.b;
                                            switch (b) {
                                                case 0:
                                                    su7Var2.finishPreviewFragment();
                                                    su7Var2.O1(i6, fc7Var3, true);
                                                    return;
                                                default:
                                                    su7Var2.finishPreviewFragment();
                                                    su7Var2.O1(i6, fc7Var3, false);
                                                    return;
                                            }
                                        }
                                    }), n6f.o(-1, 64));
                                    actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new l8(su7Var.getParentActivity(), su7Var.resourceProvider), n6f.o(-1, 8));
                                }
                                final String E0 = su7Var.E0(i, fc7Var2);
                                if (E0 != null) {
                                    boolean z3 = !z;
                                    boolean[] zArr = new boolean[1];
                                    String G02 = qgc.G0(E0, zArr, null);
                                    if (zArr[0]) {
                                        i5 = 2131751313;
                                    } else {
                                        i5 = 2131751312;
                                    }
                                    i4 = 2131745043;
                                    bundle = bundle2;
                                    str = null;
                                    c8 E1 = E1(actionBarPopupWindow$ActionBarPopupWindowLayout2, z3, false, 2131232082, wi6.a0(null, null, i5, G02), new Runnable(su7Var) {
                                        public final su7 b;

                                        {
                                            this.b = su7Var;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            String str2 = E0;
                                            su7 su7Var2 = this.b;
                                            switch (b) {
                                                case 0:
                                                    su7Var2.D0(str2);
                                                    return;
                                                default:
                                                    su7Var2.D0(str2);
                                                    return;
                                            }
                                        }
                                    });
                                    actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                    E1.setMultiline(false);
                                } else {
                                    bundle = bundle2;
                                    str = null;
                                    actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                    i4 = 2131745043;
                                }
                                if (!z && E0 == null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                                E1(actionBarPopupWindow$ActionBarPopupWindowLayout3, z2, true, 2131232377, wi6.M0(i4, str), new Runnable(this) {
                                    public final su7 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void run() {
                                        switch (r5) {
                                            case 0:
                                                this.b.J0(i, fc7Var2, arrayList2);
                                                return;
                                            default:
                                                this.b.J0(i, fc7Var2, arrayList2);
                                                return;
                                        }
                                    }
                                });
                                O0();
                                View view2 = this.fragmentView;
                                if (view2 != null && view2.getWidth() != 0) {
                                    if (this.E0 == null) {
                                        wb wbVar = new wb((byte) 22, getParentActivity(), this);
                                        this.E0 = wbVar;
                                        wbVar.setForeground(new ColorDrawable(fp2.p(getThemedColor(p0c.X5), 100)));
                                        this.E0.setImportantForAccessibility(2);
                                        this.E0.setOnClickListener(new ot7(this, (byte) 1));
                                        ((FrameLayout) this.fragmentView).addView(this.E0, n6f.c(-1.0f, -1));
                                    }
                                    int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
                                    int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
                                    Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                                    createBitmap.eraseColor(getThemedColor(p0c.X5));
                                    Canvas canvas = new Canvas(createBitmap);
                                    canvas.scale(0.11111111f, 0.11111111f);
                                    this.E0.setVisibility(8);
                                    this.fragmentView.draw(canvas);
                                    Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / 180));
                                    this.E0.setBackground(new BitmapDrawable(getParentActivity().getResources(), createBitmap));
                                    this.E0.setAlpha(0.0f);
                                    this.E0.setVisibility(0);
                                    this.E0.bringToFront();
                                    Q1(false);
                                }
                                u0(i, fc7Var2);
                                zv1 zv1Var = new zv1(bundle);
                                if (presentFragmentAsPreviewWithMenu(zv1Var, actionBarPopupWindow$ActionBarPopupWindowLayout3)) {
                                    zv1Var.na = true;
                                } else {
                                    T0();
                                }
                            }
                        }
                    }
                } else {
                    final g16 K = g16.K(su7Var, cd4Var);
                    if (z) {
                        Runnable runnable = new Runnable(su7Var) {
                            public final su7 b;

                            {
                                this.b = su7Var;
                            }

                            @Override
                            public final void run() {
                                byte b = r5;
                                fc7 fc7Var3 = fc7Var2;
                                int i6 = i;
                                g16 g16Var2 = K;
                                su7 su7Var2 = this.b;
                                su7Var2.getClass();
                                switch (b) {
                                    case 0:
                                        g16Var2.v();
                                        su7Var2.O1(i6, fc7Var3, true);
                                        return;
                                    default:
                                        g16Var2.B = true;
                                        g16Var2.v();
                                        su7Var2.O1(i6, fc7Var3, false);
                                        return;
                                }
                            }
                        };
                        su7Var = this;
                        Runnable runnable2 = new Runnable(su7Var) {
                            public final su7 b;

                            {
                                this.b = su7Var;
                            }

                            @Override
                            public final void run() {
                                byte b = r5;
                                fc7 fc7Var3 = fc7Var2;
                                int i6 = i;
                                g16 g16Var2 = K;
                                su7 su7Var2 = this.b;
                                su7Var2.getClass();
                                switch (b) {
                                    case 0:
                                        g16Var2.v();
                                        su7Var2.O1(i6, fc7Var3, true);
                                        return;
                                    default:
                                        g16Var2.B = true;
                                        g16Var2.v();
                                        su7Var2.O1(i6, fc7Var3, false);
                                        return;
                                }
                            }
                        };
                        g16Var = K;
                        i2 = i;
                        fc7Var = fc7Var2;
                        g16Var.q(su7Var.G0(22, runnable, runnable2));
                        g16Var.k();
                    } else {
                        fc7Var = fc7Var2;
                        g16Var = K;
                        i2 = i;
                    }
                    final String E02 = su7Var.E0(i2, fc7Var);
                    if (E02 != null) {
                        boolean[] zArr2 = new boolean[1];
                        String G03 = qgc.G0(E02, zArr2, null);
                        if (zArr2[0]) {
                            i3 = 2131751313;
                        } else {
                            i3 = 2131751312;
                        }
                        g16Var.b(2131232082, wi6.a0(null, null, i3, G03), new Runnable(su7Var) {
                            public final su7 b;

                            {
                                this.b = su7Var;
                            }

                            @Override
                            public final void run() {
                                byte b = r3;
                                String str2 = E02;
                                su7 su7Var2 = this.b;
                                switch (b) {
                                    case 0:
                                        su7Var2.D0(str2);
                                        return;
                                    default:
                                        su7Var2.D0(str2);
                                        return;
                                }
                            }
                        }, false);
                        g16Var.H();
                    }
                    g16Var.b(2131232377, wi6.M0(2131745043, null), new Runnable(su7Var) {
                        public final su7 b;

                        {
                            this.b = su7Var;
                        }

                        @Override
                        public final void run() {
                            switch (r5) {
                                case 0:
                                    this.b.J0(i2, fc7Var, arrayList2);
                                    return;
                                default:
                                    this.b.J0(i2, fc7Var, arrayList2);
                                    return;
                            }
                        }
                    }, false);
                    int[] iArr = new int[2];
                    su7Var.fragmentView.getLocationInWindow(iArr);
                    int K0 = su7Var.K0() + iArr[1];
                    int M = bm.M(72.0f) + ((su7Var.fragmentView.getRootView().getHeight() - iArr[1]) - su7Var.fragmentView.getHeight()) + su7Var.H;
                    float M2 = (width - bm.M(16.0f)) / cd4Var.getWidth();
                    float M3 = bm.M(22.0f) / M2;
                    g16Var.Z(new lu7(M3, M2, su7Var.getThemedColor(p0c.X5)));
                    g16Var.C = bm.M(22.0f);
                    g16Var.y = true;
                    g16Var.z = true;
                    g16Var.D = 0.5f;
                    g16Var.l = (int) M3;
                    g16Var.k = 0;
                    g16Var.u = true;
                    g16Var.v = true;
                    g16Var.S = true;
                    g16Var.b0 = M2;
                    g16Var.c0 = true;
                    g16Var.a0 = true;
                    g16Var.W = K0;
                    g16Var.X = M;
                    g16Var.o0 = true;
                    g16Var.g0 = true;
                    g16Var.c0();
                }
            }
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public final void c2(int r11, boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.su7.c2(int, boolean):void");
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new bz5(this, (byte) 11));
        jxa D = this.simpleActionBar.D();
        this.T = D;
        if (this.U) {
            i = 2131232464;
        } else {
            i = 2131232466;
        }
        this.M = D.a(1, i);
        b2(false);
        this.simpleActionBar.setBackButtonImage(2131232465);
        this.simpleActionBar.setBackButtonContentDescription(wi6.M0(2131747885, null));
        FrameLayout bm6Var = new bm6((byte) 4, context, this);
        nt7 nt7Var = new nt7(this);
        WeakHashMap weakHashMap = cvc.a;
        uuc.i(bm6Var, nt7Var);
        int i2 = p0c.X5;
        r1c.h(i2, getResourceProvider(), bm6Var);
        this.fragmentView = bm6Var;
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        ks1 ks1Var = new ks1((byte) 4, context, this);
        this.x = ks1Var;
        ks1Var.setAllowDisallowInterceptTouch(false);
        this.x.setAdapter(new io0((byte) 3, context, this));
        bm6Var.addView(this.x, n6f.e(-1, -1, 119));
        ou7[] ou7VarArr = this.b;
        ou7VarArr[2].h = B0(context, 2);
        ou7VarArr[2].h.setAlpha(0.0f);
        ou7VarArr[2].h.setVisibility(8);
        bm6Var.addView(ou7VarArr[2].h, n6f.c(-1.0f, -1));
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        ks1 ks1Var2 = this.x;
        dxa dxaVar = this.simpleActionBar;
        k0c k0cVar = this.resourceProvider;
        baseSimpleGlass.n = bm6Var;
        baseSimpleGlass.o = ks1Var2;
        baseSimpleGlass.a.c(ks1Var2);
        baseSimpleGlass.l(bm6Var, dxaVar, k0cVar);
        this.simpleActionBar.setButtonsGlassColorProvider(R0(false));
        getBaseSimpleGlass().p = new nh0(this, bm6Var, (byte) 7);
        getBaseSimpleGlass().o = null;
        iu7 iu7Var = new iu7(this, context);
        this.L = iu7Var;
        iu7Var.setImportantForAccessibility(2);
        bm6Var.addView(this.L, bm6Var.indexOfChild(this.simpleActionBar), n6f.e(-1, 0, 48));
        am3 am3Var = new am3(context, this.resourceProvider, (byte) 1);
        am3Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        am3Var.setPivotX(0.0f);
        am3Var.setPivotY(0.0f);
        String M0 = wi6.M0(2131745426, null);
        n7 n7Var = am3Var.r;
        n7Var.setHint(M0);
        n7Var.setContentDescription(wi6.M0(2131745426, null));
        qm0 c = getBaseSimpleGlass().c.c(am3Var, null, false);
        c.q(R0(false));
        am3Var.setupBlurredBackground(c);
        am3Var.setBlurredBackgroundVisibility(0.0f);
        n7Var.setOnFocusChangeListener(new yt0(this, (byte) 15));
        am3Var.setCloseButtonOnClickListener(new qt7(this, (byte) 0));
        am3Var.setCloseButtonHideDuration(80L);
        n7Var.addTextChangedListener(new fn6(this, (byte) 5));
        this.E = am3Var;
        bm6Var.addView(am3Var, bm6Var.indexOfChild(this.L), n6f.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        ?? ck4Var = new ck4(context, this.resourceProvider);
        qm0 c2 = getBaseSimpleGlass().c.c(ck4Var, null, false);
        c2.q(R0(true));
        c2.s(bm.M(18.0f));
        c2.r(bm.M(6.666f));
        ck4Var.setBlurredBackground(c2);
        ck4Var.setPadding(0, bm.M(7.0f), 0, bm.M(7.0f));
        ck4Var.setDelegate(new zd3(this));
        ck4Var.a(0, 0, wi6.M0(2131747900, null));
        ck4Var.a(1, 1, wi6.M0(2131754355, null));
        ck4Var.G.setItemAnimator(null);
        ck4Var.J.f();
        ck4Var.j(1.0f, 0);
        this.y = ck4Var;
        this.simpleActionBar.addView((View) ck4Var, n6f.e(-2, -2, 1));
        sm0 sm0Var = this.F0;
        if (sm0Var == null) {
            u55 u55Var = new u55();
            this.a = u55Var;
            u55Var.a(getThemedColor(i2));
            sm0 sm0Var2 = new sm0(u55Var, u55Var, u55Var);
            this.F0 = sm0Var2;
            sm0Var = sm0Var2;
        }
        y19 y19Var = new y19(context);
        this.I = y19Var;
        qm0 c3 = sm0Var.c(y19Var, new jm0(i2, this.resourceProvider), false);
        c3.r(bm.M(8.0f));
        c3.s(bm.M(22.0f));
        this.I.setBackground(c3);
        bdf.b(this.I, 0.02f, 1.2f);
        l61 l61Var = new l61(this.resourceProvider, context, true);
        this.J = l61Var;
        l61Var.setUseWrapContent(true);
        this.J.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        this.J.setRoundRadius(19);
        this.J.i(wi6.M0(2131747886, null), false, true);
        this.J.setShowZero(true);
        this.J.setStateListAnimator(null);
        this.I.addView(this.J, n6f.e(-2, -1, 17));
        this.I.setOnClickListener(new ot7(this, (byte) 0));
        bm6Var.addView(this.I, n6f.e(-2, 60, 81));
        this.K = null;
        a2(false);
        q1();
        setBulletinDelegate(new dz(this, (byte) 15));
        int currentPosition = this.x.getCurrentPosition();
        int i3 = this.h0;
        if (currentPosition != i3) {
            this.i0 = true;
            this.x.setPosition(i3);
            this.i0 = false;
        }
        return bm6Var;
    }

    public final void d1() {
        int I0 = I0();
        if (I0 == 2) {
            if (this.k0 == 0) {
                if (this.p0 == null) {
                    this.p0 = V1();
                }
                HashSet hashSet = new HashSet();
                ArrayList d = kv7.d(this.currentAccount);
                int size = d.size();
                int i = 0;
                while (i < size) {
                    Object obj = d.get(i);
                    i++;
                    hashSet.add(Integer.valueOf(((vj7) obj).a));
                }
                HashSet hashSet2 = new HashSet(this.l0);
                hashSet2.retainAll(hashSet);
                kv7.n(this.currentAccount, hashSet, hashSet2);
                this.k0 = (byte) 2;
                Z1(this.b[1]);
                a2(true);
                kv7.l(this.currentAccount, new rt7(this, (byte) 1));
            }
        } else if (I0 == 3) {
            l0(true);
        } else if (!this.f) {
            HashSet hashSet3 = this.d;
            if (!hashSet3.isEmpty() && !hashSet3.equals(this.e)) {
                this.f = true;
                a2(true);
                TLMethod_feed_setInterestCategories tLMethod_feed_setInterestCategories = new TLMethod_feed_setInterestCategories();
                tLMethod_feed_setInterestCategories.category_ids.addAll(hashSet3);
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_feed_setInterestCategories, new ze7(this, tLMethod_feed_setInterestCategories, (byte) 4)), this.classGuid);
            }
        }
    }

    public final void d2(int i) {
        FrameLayout frameLayout;
        if ((i != 0 && i != 1) || (frameLayout = this.b[i].k) == null) {
            return;
        }
        frameLayout.setTranslationY(M0(i) - bm.M(4.0f));
    }

    @Override
    public final void didReceivedNotification(int r12, int r13, java.lang.Object... r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.su7.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e1(org.telegram.tgnet.TLObject r18, defpackage.ou7 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.su7.e1(org.telegram.tgnet.TLObject, ou7):void");
    }

    public final void e2(int i) {
        ou7 ou7Var;
        int i1;
        String str;
        ou7 ou7Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        nu7 nu7Var = ou7Var2.h;
        int i2 = 0;
        while (nu7Var != null && i2 < nu7Var.getChildCount()) {
            View childAt = nu7Var.getChildAt(i2);
            if (childAt instanceof cd4) {
                cd4 cd4Var = (cd4) childAt;
                if (cd4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    fc7 message = cd4Var.getMessage();
                    float y = childAt.getY() + nu7Var.getTranslationY();
                    ce4 ce4Var = (ce4) ou7Var2.d.get(F1(message.k));
                    long E0 = fc7.E0(message.k);
                    Integer num = (Integer) ou7Var2.e.get(F1(message.k));
                    if (num != null) {
                        i1 = num.intValue();
                    } else {
                        i1 = message.i1();
                    }
                    int i3 = i1;
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = nu7Var.getPaddingTop();
                    ou7Var = ou7Var2;
                    float height2 = nu7Var.getHeight() - Math.max(nu7Var.getPaddingBottom(), this.P);
                    if (ce4Var == null) {
                        ce4Var = G0;
                    }
                    fc7 message2 = cd4Var.getMessage();
                    if (!X0(i, message2)) {
                        str = "card";
                    } else {
                        pu7 pu7Var = (pu7) this.X.get(B1(i, message2));
                        if (cd4Var.V && cd4Var.D0 > cd4Var.E0 && (pu7Var == null || pu7Var.b < 1.0f)) {
                            str = "cut";
                        } else {
                            str = "whole";
                        }
                    }
                    de4 a = pze.a(E0, i3, j, y, height, paddingTop, height2, new ce4(ce4Var.a, ce4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    ou7Var2 = ou7Var;
                }
            }
            ou7Var = ou7Var2;
            i2++;
            ou7Var2 = ou7Var;
        }
        this.Z[i].a.d(arrayList);
    }

    public final void f1(TLObject tLObject) {
        if (this.h) {
            return;
        }
        this.n = false;
        boolean z = tLObject instanceof TL_feed.TL_interestCategories;
        ou7[] ou7VarArr = this.b;
        if (!z) {
            this.r = true;
            Z1(ou7VarArr[0]);
            return;
        }
        TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
        int i = this.currentAccount;
        kv7 e = kv7.e(i);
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
        a2(false);
        Z1(ou7VarArr[0]);
    }

    public final void f2() {
        ks1 ks1Var;
        int i;
        int i2;
        float f;
        int i3;
        if (this.E != null && (ks1Var = this.x) != null) {
            int currentPosition = ks1Var.getCurrentPosition();
            float positionAnimated = this.x.getPositionAnimated();
            float f2 = currentPosition;
            float abs = Math.abs(positionAnimated - f2);
            if (positionAnimated > f2) {
                i = currentPosition + 1;
            } else {
                i = currentPosition - 1;
            }
            float V1 = bm.V1(N1(currentPosition), N1(i), abs);
            float K0 = (K0() - bm.M(9.0f)) - V1;
            float N0 = N0();
            this.E.setTranslationY(bm.V1(K0, N0, this.F));
            this.x.setTranslationY((N0 - K0) * this.F);
            float V12 = bm.V1(1.0f - (V1 / bm.M(48.0f)), 1.0f, this.F);
            this.E.setAlpha(V12);
            am3 am3Var = this.E;
            int i4 = 4;
            if (V12 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            am3Var.setVisibility(i2);
            this.E.setBlurredBackgroundVisibility(this.F);
            am3 am3Var2 = this.E;
            if (this.F > 0.0f) {
                f = bm.M(1.0f);
            } else {
                f = 0.0f;
            }
            am3Var2.setTranslationZ(f);
            float f3 = 1.0f - this.F;
            gu7 gu7Var = this.y;
            if (gu7Var != null) {
                gu7Var.setAlpha(f3);
            }
            jxa jxaVar = this.T;
            if (jxaVar != null) {
                jxaVar.setAlpha(f3);
                jxa jxaVar2 = this.T;
                if (f3 > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
                jxaVar2.setVisibility(i3);
                dxa dxaVar = this.simpleActionBar;
                if (dxaVar != null) {
                    dxaVar.setMenuPillAlpha(f3);
                }
            }
            View backButton = this.simpleActionBar.getBackButton();
            if (backButton != null) {
                backButton.setAlpha(f3);
                if (f3 > 0.0f) {
                    i4 = 0;
                }
                backButton.setVisibility(i4);
                this.simpleActionBar.invalidate();
            }
            d2(0);
            d2(1);
        }
    }

    public final uu7 g0(int i) {
        boolean z;
        if (i >= 0) {
            uu7[] uu7VarArr = this.u0;
            if (i < uu7VarArr.length) {
                if (uu7VarArr[i] == null) {
                    int i2 = this.currentAccount;
                    if (i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    uu7VarArr[i] = new uu7(i2, z);
                }
                return uu7VarArr[i];
            }
            return null;
        }
        return null;
    }

    public final void g1(org.telegram.tgnet.TLObject r18, defpackage.ou7 r19, int r20, boolean r21, java.lang.String r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.su7.g1(org.telegram.tgnet.TLObject, ou7, int, boolean, java.lang.String, boolean):void");
    }

    public final void h1(ou7 ou7Var, int i, zm7 zm7Var) {
        boolean z;
        if (!this.h) {
            ou7Var.D = false;
            ou7Var.E = true;
            if (zm7Var != null) {
                ArrayList arrayList = zm7Var.c;
                ArrayList arrayList2 = zm7Var.b;
                ArrayList arrayList3 = zm7Var.a;
                if (!arrayList2.isEmpty()) {
                    getMessagesController().m4(arrayList2, true);
                }
                if (!arrayList.isEmpty()) {
                    getMessagesController().f4(arrayList, true);
                }
                if (i == 0 && this.f0 == 0) {
                    this.f0 = zm7Var.f;
                }
                if (i == 0 && !arrayList3.isEmpty() && Math.max(0L, System.currentTimeMillis() - this.f0) >= 3600000) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && !ou7Var.u) {
                    ou7Var.A = true;
                }
                if (ou7Var.a.isEmpty() && !arrayList3.isEmpty() && !z) {
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList3.get(i2);
                        i2++;
                        i0(ou7Var, (TLRPC.Message) obj, -1);
                    }
                    ou7Var.I = zm7Var.d;
                    ou7Var.J = zm7Var.e;
                    ou7Var.u = true;
                    nu7 nu7Var = ou7Var.h;
                    if (nu7Var != null) {
                        nu7Var.g3.O(false);
                        if (i == 0) {
                            nu7 nu7Var2 = this.b[0].h;
                            String string = pk7.u1(this.currentAccount).a4.getString("news_for_you_post", null);
                            if (nu7Var2 != null) {
                                jmc jmcVar = nu7Var2.g3;
                                if (string != null) {
                                    int i3 = 0;
                                    while (true) {
                                        if (i3 >= jmcVar.E.size()) {
                                            break;
                                        }
                                        ykc G = jmcVar.G(i3);
                                        if (G != null) {
                                            Object obj2 = G.H;
                                            if ((obj2 instanceof fc7) && string.equals(F1(((fc7) obj2).k))) {
                                                nu7Var2.f3.g1(i3, pk7.u1(this.currentAccount).a4.getInt("news_for_you_offset", 0));
                                                break;
                                            }
                                        }
                                        i3++;
                                    }
                                }
                            }
                        }
                        ou7Var.h.post(new pt7(this, i, (byte) 4));
                    }
                    t1(i);
                    return;
                }
            }
            if (!ou7Var.u) {
                r1(i, false);
            } else if (ou7Var.G) {
                t1(i);
            }
        }
    }

    public final boolean i0(ou7 ou7Var, TLRPC.Message message, int i) {
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = fc7.E0(message) + ":" + message.id;
            HashSet hashSet = ou7Var.b;
            ArrayList arrayList = ou7Var.a;
            if (hashSet.add(str)) {
                fc7 fc7Var = new fc7(this.currentAccount, message, false, false);
                if (ou7Var == this.b[2]) {
                    fc7Var.W5(this.R, true);
                }
                HashMap hashMap = ou7Var.e;
                String F1 = F1(message);
                int i2 = message.id;
                Integer num = (Integer) hashMap.get(F1);
                if (num == null || i2 < num.intValue()) {
                    hashMap.put(F1, Integer.valueOf(i2));
                }
                if (message.grouped_id != 0) {
                    long E0 = fc7.E0(fc7Var.k);
                    long j = fc7Var.k.grouped_id;
                    int i3 = 0;
                    while (true) {
                        IdentityHashMap identityHashMap = ou7Var.c;
                        if (i3 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i3);
                        if (obj instanceof fc7) {
                            fc7 fc7Var2 = (fc7) obj;
                            TLRPC.Message message2 = fc7Var2.k;
                            if (message2.grouped_id == j && fc7.E0(message2) == E0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(fc7Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = ho4.t(fc7Var2);
                                }
                                arrayList2.add(fc7Var);
                                Collections.sort(arrayList2, new wt7((byte) 0));
                                if (TextUtils.isEmpty(fc7Var2.k.message) && !TextUtils.isEmpty(fc7Var.k.message)) {
                                    identityHashMap.remove(fc7Var2);
                                    arrayList.set(i3, fc7Var);
                                } else {
                                    fc7Var = fc7Var2;
                                }
                                identityHashMap.put(fc7Var, arrayList2);
                                return true;
                            }
                        }
                        i3++;
                    }
                }
                if (i < 0) {
                    arrayList.add(fc7Var);
                    return true;
                }
                arrayList.add(i, fc7Var);
                return true;
            }
        }
        return false;
    }

    public final dd4 i1(Context context, boolean z) {
        return new dd4(this.resourceProvider, context, !z);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final y55 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j1(TLObject tLObject, TLMethod_feed_setInterestCategories tLMethod_feed_setInterestCategories) {
        if (this.h) {
            return;
        }
        this.f = false;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            HashSet hashSet = this.e;
            hashSet.clear();
            hashSet.addAll(tLMethod_feed_setInterestCategories.category_ids);
            int i = this.currentAccount;
            ArrayList<Integer> arrayList = tLMethod_feed_setInterestCategories.category_ids;
            TL_feed.TL_interestCategories f = kv7.f(i);
            if (f != null) {
                f.selected = new ArrayList<>(arrayList);
                kv7.e(i).r(i);
            }
            this.s = true;
            ou7[] ou7VarArr = this.b;
            for (int size = ou7VarArr[0].a.size() - 1; size >= 0; size--) {
                if (ou7VarArr[0].a.get(size) instanceof TL_feed.TL_feedItemInterestCategories) {
                    ou7VarArr[0].a.remove(size);
                }
            }
            Z1(ou7VarArr[0]);
            b41 Q = j41.b0(this).Q(2131623990, 36, wi6.M0(2131747894, null));
            f31 f31Var = Q.e;
            Q.l = true;
            f31Var.pillStyle = true;
            f31Var.f();
            if (f31Var instanceof i31) {
                int themedColor = getThemedColor(p0c.qj);
                ((i31) f31Var).a.setColorFilter(new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, Color.red(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.green(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.blue(themedColor), 0.33333334f, 0.33333334f, 0.33333334f, 0.0f, 0.0f}));
            }
            Q.j();
        } else {
            m0c.x(null, 2131747895, j41.b0(this), null);
        }
        a2(true);
    }

    public final void k0(boolean z) {
        if (this.k0 != 0) {
            return;
        }
        if (this.p0 == null) {
            this.p0 = V1();
        }
        int i = this.currentAccount;
        if (!pk7.u1(i).a4.getBoolean("news_src_archive_answered", false)) {
            pk7.u1(i).a4.edit().putBoolean("news_src_archive_answered", true).apply();
        }
        kv7 e = kv7.e(i);
        e.a = z;
        e.q(i);
        if (U1() != 2) {
            this.k0 = (byte) 1;
        }
        this.o0 = false;
        Z1(this.b[1]);
        kv7.l(this.currentAccount, new rt7(this, (byte) 1));
    }

    public final void k1() {
        uk5.V0(getParentActivity(), this, this.resourceProvider, null);
    }

    public final void l0(boolean z) {
        if (this.s0) {
            return;
        }
        if (z) {
            kv7.o(this.currentAccount, this.t0);
        }
        int i = this.currentAccount;
        if (!pk7.u1(i).a4.getBoolean("news_tr_answered", false)) {
            pk7.u1(i).a4.edit().putBoolean("news_tr_answered", true).apply();
        }
        kv7 e = kv7.e(i);
        e.d = z;
        e.q(i);
        this.s0 = true;
        Z1(this.b[0]);
        a2(true);
        if (z) {
            kv7.k(this.currentAccount, new rt7(this, (byte) 0));
        } else {
            bm.h3(new qt7(this, (byte) 4), 420L);
        }
        n0();
    }

    public final void l1(g16 g16Var, tu7 tu7Var) {
        g16Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = tu7Var.b;
            j41 b0 = j41.b0(this);
            k0c k0cVar = this.resourceProvider;
            qt7 qt7Var = new qt7(this, (byte) 6);
            bu7 bu7Var = new bu7(this, tu7Var, (byte) 3);
            int i2 = mm9.r1;
            if (parentActivity == null) {
                return;
            }
            TLMethod_messages_reportSponsoredMessage tLMethod_messages_reportSponsoredMessage = new TLMethod_messages_reportSponsoredMessage();
            byte[] bArr = tL_sponsoredMessage.random_id;
            tLMethod_messages_reportSponsoredMessage.random_id = bArr;
            tLMethod_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_reportSponsoredMessage, new x75(parentActivity, k0cVar, 0L, bArr, bu7Var, b0, qt7Var, i));
        }
    }

    public final void m0(int i) {
        View m;
        float S0;
        float S02;
        float max;
        ku7 ku7Var = this.Y[i];
        nu7 nu7Var = this.b[i].h;
        if (ku7Var != null && nu7Var != null && (m = nu7Var.f3.m(ku7Var.e)) != null) {
            boolean z = ku7Var.h;
            pu7 pu7Var = this.V;
            if (z) {
                float S03 = S0(m, -1.0f);
                float f = ku7Var.i - (ku7Var.j * S03);
                float f2 = ku7Var.k;
                if (f2 >= 1.0f) {
                    max = 0.0f;
                } else {
                    max = Math.max(0.0f, Math.min(1.0f, (pu7Var.a - f2) / (1.0f - f2)));
                }
                float f3 = ku7Var.n;
                float f4 = 1.0f - max;
                S0 = f3 - (Math.max(0.0f, f3 - ku7Var.l) * f4);
                float f5 = ku7Var.o;
                float max2 = (Math.max(0.0f, ku7Var.m - f5) * f4) + f5;
                if (f + S03 > max2) {
                    f = max2 - S03;
                }
                if (f >= S0) {
                    S0 = f;
                }
            } else {
                if (!ku7Var.d) {
                    ku7Var.b = Math.round(S02) - ((ku7Var.f + ku7Var.g) - (S0(m, pu7Var.b) / 2.0f));
                    ku7Var.d = true;
                }
                S0 = ((ku7Var.f + ku7Var.g) - (S0(m, -1.0f) / 2.0f)) + ku7Var.b;
            }
            ku7Var.a = S0;
            ku7Var.c = true;
            nu7Var.f3.g1(ku7Var.e, Math.round(S0) - nu7Var.getPaddingTop());
        }
    }

    public final void m1() {
        if (this.s0) {
            return;
        }
        this.r0 = true;
        HashSet hashSet = this.t0;
        hashSet.clear();
        HashSet g = kv7.g(this.currentAccount);
        if (g == null) {
            g = kv7.c(this.currentAccount);
        }
        hashSet.addAll(g);
        hashSet.remove(yv7.l(this.currentAccount));
        Z1(this.b[0]);
        a2(true);
    }

    public final void n0() {
        ou7[] ou7VarArr;
        for (ou7 ou7Var : this.b) {
            if (ou7Var.h != null) {
                for (int i = 0; i < ou7Var.h.getChildCount(); i++) {
                    View childAt = ou7Var.h.getChildAt(i);
                    if (childAt instanceof cd4) {
                        ((cd4) childAt).D(true);
                    }
                }
            }
        }
        X1(0);
    }

    public final void n1(String str) {
        if (str.equals(yv7.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.t0;
        if (equals) {
            d9f.b(this, sd4.P, yv7.l(this.currentAccount), new HashSet(hashSet), null, new rt7(this, (byte) 6));
            return;
        }
        if (!hashSet.remove(str)) {
            hashSet.add(str);
        }
        Z1(this.b[0]);
        a2(true);
    }

    public final void o1() {
        this.glassEngine.g();
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.N) {
            if (z) {
                x0();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        tr5 tr5Var = this.parentLayout;
        if (tr5Var != null && ((ActionBarLayout) tr5Var).v()) {
            return;
        }
        T0();
    }

    @Override
    public final boolean onFragmentCreate() {
        String str;
        int i = 0;
        if (!super.onFragmentCreate()) {
            return false;
        }
        getNotificationCenter().b(this, xw7.Q);
        getNotificationCenter().b(this, 1);
        getNotificationCenter().b(this, xw7.R);
        getNotificationCenter().b(this, xw7.S);
        getNotificationCenter().b(this, xw7.r);
        p1();
        this.h0 = kv7.e(this.currentAccount).c ? 1 : 0;
        int i2 = this.currentAccount;
        ConnectionsManager.getInstance(i2).sendRequest(new TLMethod_feed_getSettings(), new jx0(i2, (byte) 3));
        this.f0 = pk7.u1(this.currentAccount).a4.getLong("news_for_you_viewed", 0L);
        while (true) {
            ae4[] ae4VarArr = this.Z;
            if (i >= ae4VarArr.length) {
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
            ae4VarArr[i] = new ae4(i3, str);
            i++;
        }
        bm.h3(this.a0, 100L);
        String i4 = be4.i(this.currentAccount);
        if (i4 != null) {
            be4.e.postRunnable(new fx2(i4, (byte) 1));
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        ae4[] ae4VarArr;
        ou7[] ou7VarArr;
        HashMap hashMap = this.C0;
        for (ru7 ru7Var : hashMap.values()) {
            getFileLoader().f(ru7Var.b);
        }
        hashMap.clear();
        T0();
        this.h = true;
        bm.r(this.a0);
        ke4 ke4Var = this.b0;
        ke4Var.e &= ke4Var.d;
        ke4Var.b();
        for (ae4 ae4Var : this.Z) {
            ae4Var.a.b(false);
            ae4Var.a();
        }
        l1b l1bVar = this.V.c;
        if (l1bVar != null) {
            l1bVar.d();
        }
        for (pu7 pu7Var : this.W.values()) {
            l1b l1bVar2 = pu7Var.c;
            if (l1bVar2 != null) {
                l1bVar2.d();
            }
        }
        for (pu7 pu7Var2 : this.X.values()) {
            l1b l1bVar3 = pu7Var2.c;
            if (l1bVar3 != null) {
                l1bVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (launchActivity != null) {
            launchActivity.g1.d.remove(this);
        }
        qt7 qt7Var = this.S;
        if (qt7Var != null) {
            bm.r(qt7Var);
        }
        getNotificationCenter().n(this, xw7.Q);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, xw7.R);
        getNotificationCenter().n(this, xw7.S);
        getNotificationCenter().n(this, xw7.r);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (ou7 ou7Var : this.b) {
            cu7 cu7Var = ou7Var.K;
            if (cu7Var != null) {
                bm.r(cu7Var);
                ou7Var.K.run();
            }
            ou7Var.h = null;
            ou7Var.i = null;
            ou7Var.j = null;
            ou7Var.k = null;
            ou7Var.l = null;
            ou7Var.m = null;
            ou7Var.n = null;
            ou7Var.o = null;
            ou7Var.p = null;
            ou7Var.q = null;
            ou7Var.r = null;
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        if (this.g0) {
            K1();
        }
    }

    @Override
    public final void onResume() {
        ks1 ks1Var;
        super.onResume();
        tr5 tr5Var = this.parentLayout;
        if (tr5Var == null || !((ActionBarLayout) tr5Var).v()) {
            T0();
        }
        v0();
        if (this.d0 && (ks1Var = this.x) != null) {
            t1(ks1Var.getCurrentPosition());
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            u55 u55Var = this.a;
            if (u55Var != null) {
                u55Var.a(getThemedColor(p0c.X5));
            }
            am3 am3Var = this.E;
            if (am3Var != null) {
                am3Var.updateColors();
            }
            getThemedColor(p0c.h6);
            for (int i = 0; i < 2; i++) {
                ou7 ou7Var = this.b[i];
                int i2 = p0c.Bi;
                int themedColor = getThemedColor(i2);
                TextView textView = ou7Var.o;
                if (textView != null) {
                    textView.setTextColor(themedColor);
                }
                ImageView imageView = ou7Var.n;
                if (imageView != null) {
                    imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                }
                LinearLayout linearLayout = ou7Var.m;
                if (linearLayout != null) {
                    int M = bm.M(19.0f);
                    int themedColor2 = getThemedColor(p0c.xi);
                    int p1 = p0c.p1(0.18f, getThemedColor(i2));
                    linearLayout.setBackground(p0c.h0(M, M, M, M, themedColor2, p1, p1));
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            T0();
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        wb wbVar = this.E0;
        if (wbVar != null && wbVar.getVisibility() == 0) {
            wb wbVar2 = this.E0;
            if (z) {
                f = 1.0f - f;
            }
            wbVar2.setAlpha(f);
        }
    }

    @Override
    public final void p(bhd bhdVar) {
        int i = bhdVar.a.f(8).d;
        if (this.P == i) {
            return;
        }
        this.P = i;
        a2(false);
    }

    public final void p1() {
        if (!this.h && !pk7.u1(this.currentAccount).a4.getBoolean("news_src_archive_answered", false)) {
            pk7 messagesController = getMessagesController();
            if (!messagesController.V1.get(1) && messagesController.W0(1).size() < 1000) {
                boolean z = messagesController.W1.get(1);
                boolean z2 = !z;
                if (!z || !messagesController.X1.get(1)) {
                    messagesController.f3(1, -1, 100, z2, null);
                }
            }
        }
    }

    public final void q0(ee4 ee4Var, boolean z, String str) {
        boolean z2;
        if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b0.a(ee4Var, z, z2);
        be4.c(this.currentAccount, ee4Var, str);
    }

    public final void q1() {
        if (!this.n && !this.h) {
            this.n = true;
            this.r = false;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new TLMethod_feed_getInterestCategories(), new vt7(this, (byte) 0)), this.classGuid);
        }
    }

    public final void r0(ArrayList arrayList, ArrayList arrayList2) {
        getMessagesController().m4(arrayList, false);
        getMessagesController().f4(arrayList2, false);
        getMessagesStorage().q1(arrayList, arrayList2, true, true);
    }

    public final void r1(int i, boolean z) {
        boolean z2;
        TLMethod_feed_getForYou tLMethod_feed_getForYou;
        TL_feed.FeedPosition feedPosition;
        hu7 hu7Var;
        ou7 ou7Var = this.b[i];
        if (!this.h) {
            if (ou7Var.t) {
                ou7Var.x |= z;
            } else if (z || !ou7Var.v) {
                if (i == 2) {
                    if (!TextUtils.isEmpty(this.R)) {
                        if (!z && (this.S != null || !ou7Var.u)) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                String str = this.R;
                ou7Var.y = z;
                ou7Var.z = z;
                if (z) {
                    ou7Var.f.clear();
                    ou7Var.H = false;
                    if (i == 0 || i == 1) {
                        c2(i, true);
                    }
                }
                if (z && (hu7Var = ou7Var.j) != null) {
                    hu7Var.setRefreshing(true);
                }
                ou7Var.t = true;
                ou7Var.B = false;
                ou7Var.w = false;
                Z1(ou7Var);
                if (z) {
                    I1(i);
                }
                if (i == 0 && ou7Var.A) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i != 0 && i != 2) {
                    TLMethod_feed_getFeed tLMethod_feed_getFeed = new TLMethod_feed_getFeed();
                    tLMethod_feed_getFeed.limit = 30;
                    if (z) {
                        feedPosition = null;
                    } else {
                        feedPosition = ou7Var.I;
                    }
                    tLMethod_feed_getFeed.offset_position = feedPosition;
                    tLMethod_feed_getForYou = tLMethod_feed_getFeed;
                } else {
                    TLMethod_feed_getForYou tLMethod_feed_getForYou2 = new TLMethod_feed_getForYou();
                    tLMethod_feed_getForYou2.limit = 30;
                    if (i == 2) {
                        tLMethod_feed_getForYou2.query = str;
                    }
                    tLMethod_feed_getForYou2.refresh = z2;
                    ou7Var.A = false;
                    tLMethod_feed_getForYou = tLMethod_feed_getForYou2;
                }
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_feed_getForYou, new uf1(this, ou7Var, i, z2, str, z)), this.classGuid);
            }
        }
    }

    public final void s0(int i) {
        this.D0[i] = -1;
        ou7 ou7Var = this.b[i];
        Iterator it = this.C0.entrySet().iterator();
        while (it.hasNext()) {
            ru7 ru7Var = (ru7) ((Map.Entry) it.next()).getValue();
            if (ru7Var.c == i) {
                ArrayList arrayList = ou7Var.a;
                fc7 fc7Var = ru7Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        if (arrayList.get(i2) == fc7Var) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(ru7Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void s1(ou7 ou7Var) {
        nu7 nu7Var;
        int i;
        int i2;
        if (!this.h && (nu7Var = ou7Var.h) != null) {
            int K0 = nu7Var.f3.K0();
            int M0 = ou7Var.h.f3.M0();
            if (K0 >= 0) {
                TLRPC.Message message = null;
                while (K0 <= M0) {
                    ykc G = ou7Var.h.g3.G(K0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof fc7) {
                            TLRPC.Message message2 = ((fc7) obj).k;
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
                    if (W0(feedPosition, ou7Var.J)) {
                        ou7Var.J = feedPosition;
                        en7 messagesStorage = getMessagesStorage();
                        messagesStorage.a.b(new ki7(messagesStorage, ou7Var.I, ou7Var.J, (byte) 8));
                        c2(1, true);
                        cu7 cu7Var = ou7Var.K;
                        if (cu7Var != null) {
                            bm.r(cu7Var);
                        }
                        cu7 cu7Var2 = new cu7(this, ou7Var, (byte) 1);
                        ou7Var.K = cu7Var2;
                        bm.h3(cu7Var2, 500L);
                    }
                }
            }
        }
    }

    public final ku7 t0(int i) {
        int U;
        nu7 nu7Var = this.b[i].h;
        if (nu7Var != null && nu7Var.getChildCount() != 0 && nu7Var.canScrollVertically(-1)) {
            float height = (nu7Var.getHeight() - nu7Var.getPaddingBottom()) / 2.0f;
            for (int i2 = 0; i2 < nu7Var.getChildCount(); i2++) {
                View childAt = nu7Var.getChildAt(i2);
                if (childAt.getTop() <= height && childAt.getBottom() >= height && (U = RecyclerView.U(childAt)) != -1) {
                    ?? obj = new Object();
                    obj.e = U;
                    obj.f = height;
                    obj.g = ((childAt.getBottom() + childAt.getTop()) / 2.0f) - height;
                    return obj;
                }
            }
            return null;
        }
        return null;
    }

    public final void t1(int i) {
        if (!this.h) {
            if (i != 0) {
                if (i == 1) {
                    ou7[] ou7VarArr = this.b;
                    ou7 ou7Var = ou7VarArr[1];
                    if (!ou7Var.E) {
                        ou7Var.G = true;
                        return;
                    }
                    ou7Var.G = false;
                    if (Q0(ou7Var) && !ou7Var.t && !ou7Var.F) {
                        ou7 ou7Var2 = ou7VarArr[1];
                        ou7Var2.F = true;
                        TLMethod_feed_getFeed tLMethod_feed_getFeed = new TLMethod_feed_getFeed();
                        tLMethod_feed_getFeed.limit = 30;
                        tLMethod_feed_getFeed.offset_position = null;
                        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_feed_getFeed, new ze7(this, ou7Var2, (byte) 3)), this.classGuid);
                        return;
                    }
                    return;
                }
                return;
            }
            z1();
        }
    }

    public final void u0(int i, fc7 fc7Var) {
        String j;
        String str;
        boolean z;
        int i2;
        TLRPC.Message message;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        yv7 yv7Var = this.q0;
        if (i == 0 && fc7Var != null && yv7Var.k(fc7Var.k) == 2 && (j = yv7Var.j(fc7Var.k)) != null && !"?".equals(j)) {
            aic aicVar = getMessagesController().l4;
            String l = yv7.l(this.currentAccount);
            aicVar.getClass();
            StringBuilder sb = new StringBuilder("opened ");
            String str2 = null;
            if (fc7Var == null) {
                str = null;
            } else {
                str = fc7.E0(fc7Var.k) + "_" + fc7Var.i1();
            }
            j47.u(sb, str, " ", j, ">");
            sb.append(l);
            sb.append(" text=");
            if (fc7Var != null && fc7Var.k.translatedText != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append(" tlang=");
            if (fc7Var != null) {
                str2 = fc7Var.k.translatedToLanguage;
            }
            sb.append(str2);
            sb.append(" edit=");
            if (fc7Var == null) {
                i2 = 0;
            } else {
                i2 = fc7Var.k.edit_date;
            }
            sb.append(i2);
            Log.d("NEWSTR", sb.toString());
            if (fc7Var != null && fc7Var.k != null && !TextUtils.isEmpty(j) && !TextUtils.isEmpty(l) && !j.equals(l) && (tL_textWithEntities = (message = fc7Var.k).translatedText) != null && !TextUtils.isEmpty(tL_textWithEntities.text) && l.equals(message.translatedToLanguage)) {
                long E0 = fc7.E0(fc7Var.k);
                ?? obj = new Object();
                obj.a = message.edit_date;
                obj.b = j;
                obj.c = l;
                obj.d = message.translatedText;
                synchronized (aicVar.w) {
                    aicVar.w.put(E0 + "_" + message.id, obj);
                }
                Log.d("NEWSTR", "premium=" + aicVar.getUserConfig().p() + " chatTr=" + aicVar.r() + " avail=" + aicVar.v(E0) + " hasSetting=" + aicVar.a.indexOfKey(E0) + " hidden=" + aicVar.z(E0) + " restricted=" + aicVar.w(j) + " chatTo=" + aicVar.m(E0));
                if (aicVar.getUserConfig().p() && aicVar.r() && aicVar.v(E0) && aicVar.a.indexOfKey(E0) < 0 && !aicVar.z(E0) && !aicVar.w(j)) {
                    synchronized (aicVar) {
                        aicVar.b.add(Long.valueOf(E0));
                        aicVar.e.put(Long.valueOf(E0), j);
                        if (!l.equals(aicVar.m(E0))) {
                            aicVar.d.put(Long.valueOf(E0), l);
                        }
                        aicVar.a.put(E0, Boolean.TRUE);
                    }
                    aicVar.I();
                    ArrayList arrayList = (ArrayList) aicVar.n.U.f(E0);
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj2 = arrayList.get(i3);
                            i3++;
                            fc7 fc7Var2 = (fc7) obj2;
                            if (fc7Var2 != null && aicVar.a(fc7Var2.k) && fc7Var2.s6(false)) {
                                xw7.f(aicVar.currentAccount).k(2, 0);
                            }
                        }
                    }
                    xw7.f(aicVar.currentAccount).k(134, Long.valueOf(E0), Boolean.TRUE);
                }
            }
        }
    }

    public final void u1() {
        int i = 0;
        ou7 ou7Var = this.b[0];
        while (true) {
            nu7 nu7Var = ou7Var.h;
            if (nu7Var != null && i < nu7Var.getChildCount()) {
                View childAt = ou7Var.h.getChildAt(i);
                if (childAt instanceof cd4) {
                    cd4 cd4Var = (cd4) childAt;
                    if (cd4Var.getMessage() != null) {
                        ou7Var.g.add(F1(cd4Var.getMessage().k));
                    }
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

    @Override
    public final void v() {
        int i;
        if (this.O) {
            i = 2;
        } else {
            ks1 ks1Var = this.x;
            if (ks1Var != null) {
                i = ks1Var.getCurrentPosition();
            } else {
                i = -1;
            }
        }
        if (i >= 0) {
            ou7[] ou7VarArr = this.b;
            if (ou7VarArr[i].h != null) {
                if (i == 1 && ou7VarArr[1].H) {
                    x1(1);
                } else {
                    L1(i);
                }
            }
        }
    }

    public final void v0() {
        ou7[] ou7VarArr;
        int i = this.w;
        int i2 = hqa.T0;
        if (i != i2) {
            this.w = i2;
            for (ou7 ou7Var : this.b) {
                nu7 nu7Var = ou7Var.h;
                if (nu7Var != null) {
                    nu7Var.getRecycledViewPool().a();
                    for (int i3 = 0; i3 < ou7Var.h.getChildCount(); i3++) {
                        View childAt = ou7Var.h.getChildAt(i3);
                        if (childAt instanceof cd4) {
                            cd4 cd4Var = (cd4) childAt;
                            if (cd4Var.G0 != hqa.T0) {
                                fc7 fc7Var = cd4Var.R;
                                if (fc7Var != null) {
                                    cd4Var.x(fc7Var, cd4Var.S);
                                } else {
                                    cd4Var.a();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void v1() {
        if (!this.h) {
            w1();
            pu7 pu7Var = this.V;
            if (!pu7Var.b()) {
                Iterator it = this.W.values().iterator();
                boolean z = false;
                while (it.hasNext()) {
                    pu7 pu7Var2 = (pu7) it.next();
                    if (pu7Var2.b()) {
                        z = true;
                    } else if (pu7Var2.b == pu7Var.b) {
                        it.remove();
                    }
                }
                for (pu7 pu7Var3 : this.X.values()) {
                    z |= pu7Var3.b();
                }
                if (!z) {
                    Arrays.fill(this.Y, (Object) null);
                    ou7[] ou7VarArr = this.b;
                    for (ou7 ou7Var : ou7VarArr) {
                        nu7 nu7Var = ou7Var.h;
                        if (vu8.B(nu7Var)) {
                            int i = nu7.D3;
                            nu7Var.T1();
                        }
                    }
                    for (int i2 = 0; i2 < ou7VarArr.length; i2++) {
                        C1(i2);
                        A1(i2);
                    }
                }
            }
        }
    }

    public final void w0(int i) {
        ou7 ou7Var = this.b[i];
        ou7Var.a.clear();
        ou7Var.b.clear();
        ou7Var.c.clear();
        ou7Var.d.clear();
        ou7Var.e.clear();
        ou7Var.g.clear();
        ou7Var.q = null;
        ou7Var.s = Utilities.b.nextInt(3);
        ou7Var.I = null;
        ou7Var.v = false;
        ou7Var.L.clear();
        uu7 g0 = g0(i);
        if (g0 != null) {
            g0.d.clear();
        }
    }

    public final void w1() {
        int i = 0;
        while (true) {
            ou7[] ou7VarArr = this.b;
            if (i < ou7VarArr.length) {
                nu7 nu7Var = ou7VarArr[i].h;
                if (nu7Var != null) {
                    for (int i2 = 0; i2 < nu7Var.getChildCount(); i2++) {
                        View childAt = nu7Var.getChildAt(i2);
                        if (childAt instanceof cd4) {
                            ((cd4) childAt).B();
                        } else if (childAt instanceof mc4) {
                            ((mc4) childAt).p();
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

    public final void x0() {
        am3 am3Var = this.E;
        if (am3Var != null && this.N) {
            am3Var.post(new hb7(am3Var, (byte) 16));
            this.E.r.getText().clear();
            bm.x1(this.E.r);
            this.E.r.clearFocus();
            this.E.setCloseButtonVisible(false);
            R1(false);
        }
    }

    public final void x1(int i) {
        boolean z;
        if (i != 0 && i != 1) {
            return;
        }
        ou7 ou7Var = this.b[i];
        if (ou7Var.H) {
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            ou7Var.A = z;
            ou7Var.C = true;
            ou7Var.H = false;
            c2(i, true);
            r1(i, true);
            return;
        }
        ou7Var.f.clear();
        c2(i, true);
        L1(i);
    }

    public final void y0(String str) {
        if (bm.g(str)) {
            j41.b0(this).i(wi6.M0(2131743671, null)).j();
        }
    }

    public final void y1(tu7 tu7Var) {
        uu7 uu7Var;
        if (!TextUtils.isEmpty(tu7Var.f) && getParentActivity() != null) {
            uu7[] uu7VarArr = this.u0;
            int length = uu7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    uu7Var = uu7VarArr[i];
                    if (uu7Var != null && (uu7Var.d.contains(tu7Var) || uu7Var.c.contains(tu7Var))) {
                        break;
                    }
                    i++;
                } else {
                    uu7Var = null;
                    break;
                }
            }
            if (uu7Var != null) {
                TLMethod_messages_clickSponsoredMessage tLMethod_messages_clickSponsoredMessage = new TLMethod_messages_clickSponsoredMessage();
                tLMethod_messages_clickSponsoredMessage.random_id = tu7Var.b.random_id;
                tLMethod_messages_clickSponsoredMessage.media = false;
                ConnectionsManager.getInstance(uu7Var.a).sendRequest(tLMethod_messages_clickSponsoredMessage, null);
            }
            s11.t(getParentActivity(), Uri.parse(tu7Var.f), true, false, false, null, null, false, getMessagesController().n4.P2.f, false, false);
        }
    }

    public final FrameLayout z0(Context context, int i) {
        int i2;
        int i3;
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(bm.M(24.0f), bm.M(24.0f), bm.M(24.0f), bm.M(24.0f));
        frameLayout.addView(linearLayout, n6f.e(-1, -2, 17));
        mf0 mf0Var = new mf0(context);
        linearLayout.addView(mf0Var, n6f.r(130, 130, 1));
        uz6.e0(this.currentAccount).g2(mf0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        if (i == 1) {
            i2 = 2131747906;
        } else if (i == 2) {
            i2 = 2131747907;
        } else {
            i2 = 2131747908;
        }
        textView.setText(wi6.M0(i2, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(bm.o());
        r1c.X(textView, p0c.A6, getResourceProvider());
        textView.setGravity(17);
        TextView j = nu9.j(linearLayout, textView, n6f.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        if (i == 1) {
            i3 = 2131747909;
        } else if (i == 2) {
            i3 = 2131747910;
        } else {
            i3 = 2131747911;
        }
        j.setText(wi6.M0(i3, null));
        j.setTextSize(14.0f);
        r1c.X(j, p0c.s6, getResourceProvider());
        j.setGravity(17);
        linearLayout.addView(j, n6f.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final void z1() {
        ou7 ou7Var = this.b[0];
        if (ou7Var.E && !ou7Var.y && Q0(ou7Var)) {
            long max = Math.max(0L, System.currentTimeMillis() - this.f0);
            if (max >= 600000) {
                if (max < 3600000) {
                    ou7Var.H = true;
                    c2(0, true);
                    return;
                }
                w0(0);
                ou7Var.u = false;
                ou7Var.w = false;
                ou7Var.H = false;
                ou7Var.A = true;
                ou7Var.B = ou7Var.t;
                this.Y[0] = null;
                nu7 nu7Var = ou7Var.h;
                if (nu7Var != null) {
                    nu7Var.I0();
                    ou7Var.h.g3.O(false);
                    ou7Var.h.B0(0);
                }
                f2();
                c2(0, false);
                a2(true);
                s0(0);
                I1(0);
                r1(0, false);
            }
        }
    }

    @Override
    public final void w() {
    }
}
