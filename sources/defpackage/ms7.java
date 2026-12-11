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
public final class ms7 extends e implements ap6, nu7, had {
    public static final od4 F0 = new od4(null, 0, null);
    public final HashMap A0;
    public final int[] B0;
    public vb C0;
    public final hl4[] D0;
    public nl3 E;
    public tm0 E0;
    public float F;
    public ValueAnimator G;
    public int H;
    public dz8 I;
    public l61 J;
    public Boolean K;
    public cs7 L;
    public xta M;
    public boolean N;
    public boolean O;
    public int P;
    public int Q;
    public String R;
    public mr7 S;
    public wta T;
    public boolean U;
    public final js7 V;
    public final HashMap W;
    public final HashMap X;
    public final es7[] Y;
    public final md4[] Z;
    public s45 a;
    public final mr7 a0;
    public final is7[] b;
    public final wd4 b0;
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
    public final tt7 o0;
    public boolean p0;
    public boolean q0;
    public boolean r;
    public final HashSet r0;
    public boolean s;
    public final os7[] s0;
    public z99 t0;
    public z99 u0;
    public int v0;
    public int w;
    public boolean w0;
    public rs1 x;
    public boolean x0;
    public as7 y;
    public int y0;
    public xl5 z0;

    public ms7() {
        super(null);
        float f;
        this.b = new is7[]{new is7(), new is7(), new is7()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.w = uma.R0;
        this.R = "";
        boolean z = li7.e1().getBoolean("news_expanded", false);
        this.U = z;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.V = new js7(this, f, f);
        this.W = new HashMap();
        this.X = new HashMap();
        this.Y = new es7[3];
        this.Z = new md4[3];
        this.a0 = new mr7(this, (byte) 9);
        this.b0 = new wd4(new fu3((byte) 23), new hd4(nd4.i(this.currentAccount), (byte) 0));
        this.e0 = -1;
        this.j0 = new HashSet();
        this.k0 = new HashSet();
        this.l0 = 1;
        this.o0 = new tt7(this.currentAccount, new nr7(this, (byte) 6));
        this.r0 = new HashSet();
        this.s0 = new os7[2];
        this.v0 = -1;
        this.y0 = -1;
        this.A0 = new HashMap();
        this.B0 = new int[]{-1, -1, -1};
        this.D0 = new hl4[2];
    }

    public static TLRPC.Message C1(ArrayList arrayList) {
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

    public static String E1(int i, ca7 ca7Var) {
        return i + "_" + ca7.B0(ca7Var.k) + "_" + ca7Var.f1();
    }

    public static String I1(TLRPC.Message message) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(ca7.B0(message));
        sb.append(":");
        if (message.grouped_id != 0) {
            valueOf = "g" + message.grouped_id;
        } else {
            valueOf = Integer.valueOf(message.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static void J0(int i, hl4 hl4Var, uk7 uk7Var, ArrayList arrayList) {
        if (uk7Var != null) {
            ArrayList arrayList2 = uk7Var.c;
            ArrayList arrayList3 = uk7Var.b;
            if (!arrayList3.isEmpty()) {
                li7.s1(i).k4(arrayList3, true);
            }
            if (!arrayList2.isEmpty()) {
                li7.s1(i).d4(arrayList2, true);
            }
        }
        hl4Var.b = uk7Var;
        hl4Var.c = arrayList;
        hl4Var.a = true;
        yb5 yb5Var = (yb5) hl4Var.d;
        hl4Var.d = null;
        if (yb5Var != null) {
            yb5Var.run();
        }
    }

    public static boolean S0(is7 is7Var) {
        ArrayList arrayList = is7Var.a;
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

    public static boolean T0(is7 is7Var) {
        ArrayList arrayList = is7Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof ca7) {
                return true;
            }
        }
        return false;
    }

    public static float V0(View view, float f) {
        int height;
        if (view instanceof oc4) {
            oc4 oc4Var = (oc4) view;
            if (f < 0.0f) {
                f = oc4Var.getProgress();
            }
            height = am.X1(Math.max(0.0f, Math.min(1.0f, f)), oc4Var.g0, oc4Var.h0);
        } else if (view instanceof yb4) {
            yb4 yb4Var = (yb4) view;
            if (f < 0.0f) {
                f = yb4Var.getProgress();
            }
            int i = yb4Var.S.p;
            int i2 = yb4Var.T.p;
            return (1.0f - yb4Var.g0) * am.X1(Math.max(0.0f, Math.min(1.0f, f)), i, i2);
        } else {
            height = view.getHeight();
        }
        return height;
    }

    public static boolean Z0(TL_feed.FeedPosition feedPosition, TL_feed.FeedPosition feedPosition2) {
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

    public static void Z1(is7 is7Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = is7Var.a;
            HashSet hashSet = is7Var.b;
            if (i < arrayList.size()) {
                if ((arrayList.get(i) instanceof ca7) && (i2 = i2 + 1) > 300) {
                    int i3 = i - 1;
                    ca7 ca7Var = (ca7) arrayList.remove(i);
                    ArrayList arrayList2 = (ArrayList) is7Var.c.remove(ca7Var);
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            ca7 ca7Var2 = (ca7) obj;
                            if (ca7Var2 != null && ca7Var2.k != null) {
                                hashSet.remove(ca7.B0(ca7Var2.k) + ":" + ca7Var2.k.id);
                            }
                        }
                    } else if (ca7Var.k != null) {
                        hashSet.remove(ca7.B0(ca7Var.k) + ":" + ca7Var.k.id);
                    }
                    i = i3;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public static ewb b0(ms7 ms7Var) {
        return ms7Var.resourceProvider;
    }

    public static ewb c0(ms7 ms7Var) {
        return ms7Var.resourceProvider;
    }

    public static void i0(cd4 cd4Var, int i, HashSet hashSet) {
        String lowerCase;
        ArrayList arrayList = cd4Var.i;
        String l = tt7.l(i);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(l);
        String l2 = tt7.l(i);
        ArrayList arrayList3 = new ArrayList();
        ArrayList o = hdc.o(l2);
        int size = o.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = o.get(i3);
            i3++;
            String i4 = tt7.i(((zcc) obj).a);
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
            String A0 = xbc.A0(xbc.F0(str3, null, null, true));
            if (A0 == null) {
                A0 = str3;
            }
            arrayList.add(new ad4(A0, str3, null));
            if (str3.equals(l) || hashSet.contains(str3)) {
                cd4Var.j.add(str3);
            }
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jh6.M0(2131747923, null).concat(" ￼"));
        wo2 wo2Var = new wo2(2131232459, 2);
        wo2Var.c(am.M(12.0f));
        spannableStringBuilder.setSpan(wo2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        arrayList.add(new ad4(spannableStringBuilder, "more", null));
    }

    public static void l0(ViewGroup viewGroup, boolean z) {
        float f;
        qa7 qa7Var;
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
        ViewPropertyAnimator interpolator = animate.alpha(f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(r63.h);
        if (z) {
            qa7Var = null;
        } else {
            qa7Var = new qa7(viewGroup, (byte) 13);
        }
        interpolator.withEndAction(qa7Var).start();
    }

    public static void r0(is7 is7Var, List list, od4 od4Var) {
        HashMap hashMap = is7Var.d;
        if (od4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(I1(message))) {
                    hashMap.put(I1(message), od4Var);
                }
            }
        }
    }

    public final FrameLayout A0(Context context, int i) {
        int i2;
        int i3;
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(am.M(24.0f), am.M(24.0f), am.M(24.0f), am.M(24.0f));
        frameLayout.addView(linearLayout, b1f.e(-1, -2, 17));
        lf0 lf0Var = new lf0(context);
        linearLayout.addView(lf0Var, b1f.r(130, 130, 1));
        rx6.d0(this.currentAccount).f2(lf0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        if (i == 1) {
            i2 = 2131747971;
        } else if (i == 2) {
            i2 = 2131747972;
        } else {
            i2 = 2131747973;
        }
        textView.setText(jh6.M0(i2, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(am.o());
        hxb.X(textView, jwb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView m = zr8.m(linearLayout, textView, b1f.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        if (i == 1) {
            i3 = 2131747974;
        } else if (i == 2) {
            i3 = 2131747975;
        } else {
            i3 = 2131747976;
        }
        m.setText(jh6.M0(i3, null));
        m.setTextSize(14.0f);
        hxb.X(m, jwb.y6, getResourceProvider());
        m.setGravity(17);
        linearLayout.addView(m, b1f.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final void A1(int i) {
        if (i != 0 && i != 1) {
            return;
        }
        is7 is7Var = this.b[i];
        if (i == 1 && is7Var.E) {
            is7Var.E = false;
            d2(1, true);
            u1(1, true);
            return;
        }
        is7Var.f.clear();
        d2(i, true);
        M1(i);
    }

    @Override
    public final v45 B() {
        return getBaseSimpleGlass().f();
    }

    public final qi2 B0(Context context) {
        ?? imageView = new ImageView(context);
        imageView.f(2131624318, 130, 130, null);
        imageView.d();
        TextView textView = new TextView(context);
        textView.setText(jh6.M0(2131745456, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(am.o());
        hxb.X(textView, jwb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(jh6.M0(2131745463, null));
        textView2.setTextSize(14.0f);
        hxb.X(textView2, jwb.y6, getResourceProvider());
        textView2.setGravity(17);
        qi2 qi2Var = new qi2(context, textView, textView2, imageView);
        qi2Var.setOrientation(1);
        qi2Var.setGravity(17);
        qi2Var.setPadding(am.M(24.0f), am.M(12.0f), am.M(24.0f), am.M(12.0f));
        qi2Var.addView((View) imageView, b1f.t(130, 130, 1, 0, 0, 0, 16));
        qi2Var.addView(textView, b1f.o(-1, -2));
        qi2Var.addView(textView2, b1f.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return qi2Var;
    }

    public final void B1(ns7 ns7Var) {
        os7 os7Var;
        if (!TextUtils.isEmpty(ns7Var.f) && getParentActivity() != null) {
            os7[] os7VarArr = this.s0;
            int length = os7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    os7Var = os7VarArr[i];
                    if (os7Var != null && (os7Var.d.contains(ns7Var) || os7Var.c.contains(ns7Var))) {
                        break;
                    }
                    i++;
                } else {
                    os7Var = null;
                    break;
                }
            }
            if (os7Var != null) {
                TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
                tL_messages_clickSponsoredMessage.random_id = ns7Var.b.random_id;
                tL_messages_clickSponsoredMessage.media = false;
                ConnectionsManager.getInstance(os7Var.a).sendRequest(tL_messages_clickSponsoredMessage, null);
            }
            v11.t(getParentActivity(), Uri.parse(ns7Var.f), true, false, false, null, null, false, getMessagesController().n4.K2.f, false, false);
        }
    }

    public final hs7 C0(Context context, int i) {
        is7 is7Var = this.b[i];
        hs7 hs7Var = new hs7(this, context, i, new f(this, i, is7Var, context, (byte) 7), new vf(this, i, is7Var, (byte) 10), new ph(this, i, (byte) 16));
        hs7Var.setClipToPadding(false);
        hs7Var.setPadding(0, N0(), 0, O0(i));
        hs7Var.j(new ds7(this, i, hs7Var, is7Var));
        this.glassEngine.b(hs7Var);
        return hs7Var;
    }

    public final void D0(Context context, int i) {
        is7 is7Var = this.b[i];
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        ks7 ks7Var = new ks7(context);
        tm0 tm0Var = this.E0;
        if (tm0Var == null) {
            s45 s45Var = new s45();
            this.a = s45Var;
            s45Var.a(getThemedColor(jwb.d6));
            tm0 tm0Var2 = new tm0(s45Var, s45Var, s45Var);
            this.E0 = tm0Var2;
            tm0Var = tm0Var2;
        }
        rm0 c = tm0Var.c(ks7Var, new km0(jwb.d6, this.resourceProvider), false);
        c.r(am.M(8.0f));
        c.s(am.M(22.0f));
        ks7Var.setBackground(c);
        ks7Var.setPadding(am.M(11.0f), am.M(11.0f), am.M(11.0f), am.M(11.0f));
        n7f.b(ks7Var, 0.02f, 1.2f);
        int i2 = jwb.Hi;
        int themedColor = getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(am.M(14.0f), 0, am.M(16.0f), 0);
        linearLayout.setDuplicateParentStateEnabled(true);
        int M = am.M(19.0f);
        int themedColor2 = getThemedColor(jwb.Di);
        int r1 = jwb.r1(0.18f, getThemedColor(i2));
        linearLayout.setBackground(jwb.i0(M, M, M, M, themedColor2, r1, r1));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232456);
        imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
        linearLayout.addView(imageView, b1f.r(16, 16, 16));
        TextView textView = new TextView(context);
        textView.setTextSize(14.0f);
        textView.setTypeface(am.o());
        textView.setSingleLine(true);
        textView.setTextColor(themedColor);
        textView.setText(jh6.M0(2131747958, null));
        linearLayout.addView(textView, b1f.t(-2, -2, 16, 5, 0, 0, 0));
        ks7Var.addView(linearLayout, b1f.e(-2, -1, 17));
        ks7Var.setOnClickListener(new w0(this, i, (byte) 14));
        ks7Var.setVisibility(4);
        ks7Var.setAlpha(0.0f);
        frameLayout.addView(ks7Var, b1f.e(-2, -1, 17));
        is7Var.j = frameLayout;
        is7Var.k = ks7Var;
        is7Var.l = linearLayout;
        is7Var.m = imageView;
        is7Var.n = textView;
        is7Var.o = Boolean.FALSE;
    }

    public final void D1(int i) {
        hs7 hs7Var;
        int height;
        Iterator it;
        float size;
        ns7 ns7Var;
        int i2;
        ns7 ns7Var2;
        int indexOf;
        int i3;
        os7 os7Var;
        int i4;
        View view;
        Integer num;
        float f;
        os7 h0 = h0(i);
        is7 is7Var = this.b[i];
        if (h0 != null) {
            ArrayList arrayList = h0.d;
            ArrayList arrayList2 = h0.c;
            if (!this.h) {
                hs7 hs7Var2 = is7Var.g;
                HashMap hashMap = is7Var.J;
                if (hs7Var2 != null && is7Var.t) {
                    if ((!is7Var.s || !is7Var.x) && !is7Var.v && !Y0() && (height = (hs7Var = is7Var.g).getHeight()) > 0) {
                        HashMap hashMap2 = new HashMap();
                        for (int i5 = 0; i5 < hs7Var.getChildCount(); i5++) {
                            View childAt = hs7Var.getChildAt(i5);
                            if (childAt instanceof oc4) {
                                oc4 oc4Var = (oc4) childAt;
                                if (oc4Var.getMessage() != null) {
                                    String I1 = I1(oc4Var.getMessage().k);
                                    hashMap2.put(I1, childAt);
                                    hashMap.put(I1, Integer.valueOf(childAt.getHeight()));
                                }
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = is7Var.a;
                        int size2 = arrayList4.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            Object obj = arrayList4.get(i6);
                            i6++;
                            if (obj instanceof ca7) {
                                arrayList3.add(I1(((ca7) obj).k));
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
                                ns7Var = null;
                                if (arrayList2.isEmpty()) {
                                    break;
                                }
                                if (arrayList.isEmpty()) {
                                    ns7Var2 = null;
                                } else {
                                    ns7Var2 = (ns7) j10.g(i7, arrayList);
                                }
                                if (ns7Var2 == null) {
                                    indexOf = -1;
                                } else {
                                    indexOf = arrayList3.indexOf(ns7Var2.i);
                                }
                                if (ns7Var2 != null) {
                                    if (indexOf < 0) {
                                        break;
                                    }
                                    i2 = i7;
                                    i3 = h0.f;
                                } else {
                                    i2 = i7;
                                    i3 = h0.e;
                                }
                                int i10 = i3 + indexOf;
                                int size4 = (ns7Var2 != null && is7Var.u) ? arrayList3.size() - 1 : arrayList3.size();
                                int i11 = indexOf + 1;
                                float f3 = 0.0f;
                                while (true) {
                                    os7Var = h0;
                                    if (i11 >= size4) {
                                        break;
                                    }
                                    View view2 = (View) hashMap2.get(arrayList3.get(i11));
                                    if (view2 == null && i11 > i8) {
                                        i4 = i2;
                                    } else {
                                        i4 = 0;
                                    }
                                    if (i4 != 0 && ns7Var2 != null) {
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
                                    if (i11 >= i10 && (ns7Var2 == null || f3 >= (height << 1))) {
                                        if (view != null) {
                                            if (view.getBottom() >= height) {
                                                break;
                                            }
                                        } else if (i4 != 0) {
                                            break;
                                        }
                                    }
                                    i11++;
                                    h0 = os7Var;
                                }
                                i11 = -1;
                                if (i11 < 0 && ns7Var2 == null && is7Var.u) {
                                    i11 = Math.min(i10, arrayList3.size() - 1);
                                }
                                if (i11 < 0) {
                                    break;
                                }
                                ns7 ns7Var3 = (ns7) arrayList2.remove(0);
                                ns7Var3.i = (String) arrayList3.get(i11);
                                arrayList.add(ns7Var3);
                                i7 = i2;
                                i9 = i7;
                                h0 = os7Var;
                            }
                            i2 = i7;
                            if (i9 != 0) {
                                a2(is7Var);
                            }
                            if (!arrayList.isEmpty()) {
                                ns7Var = (ns7) j10.g(i2, arrayList);
                            }
                            ns7 ns7Var4 = ns7Var;
                            if (arrayList2.isEmpty()) {
                                if (ns7Var4 == null || (arrayList3.indexOf(ns7Var4.i) <= i8 && !is7Var.u)) {
                                    K1(i);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void E0(String str) {
        int i;
        HashSet g = et7.g(this.currentAccount);
        if (g == null) {
            g = new HashSet();
        }
        if (g.add(str)) {
            et7.o(this.currentAccount, g);
            et7.k(this.currentAccount, null);
        }
        q0();
        boolean[] zArr = new boolean[1];
        String F02 = xbc.F0(str, zArr, null, true);
        if (zArr[0]) {
            i = 2131754349;
        } else {
            i = 2131754348;
        }
        m41.b0(this).K(2131624105, xbc.z0(am.V2(jh6.a0(null, null, i, F02))), jh6.M0(2131745145, null), new mr7(this, (byte) 14)).j();
    }

    public final String F0(int i, ca7 ca7Var) {
        String j;
        if (i == 0 && ca7Var != null && tt7.f(this.currentAccount)) {
            TLRPC.Message message = ca7Var.k;
            tt7 tt7Var = this.o0;
            if (tt7Var.k(message) != 0 && (j = tt7Var.j(ca7Var.k)) != null && !"?".equals(j) && xbc.F0(j, null, null, false) != null) {
                return j;
            }
        }
        return null;
    }

    public final void F1(int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ms7.F1(int):void");
    }

    @Override
    public final void G() {
        x0();
        rs1 rs1Var = this.x;
        if (rs1Var != null) {
            x1(rs1Var.getCurrentPosition());
        }
    }

    public final qd4 G0(int i, ca7 ca7Var, String str, String str2) {
        long j;
        int f1;
        String str3;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-ca7.B0(ca7Var.k)));
        long B0 = ca7.B0(ca7Var.k);
        if (M0 != null && !M0.min) {
            j = M0.access_hash;
        } else {
            j = 0;
        }
        is7[] is7VarArr = this.b;
        Integer num = (Integer) is7VarArr[i].e.get(I1(ca7Var.k));
        if (num != null) {
            f1 = num.intValue();
        } else {
            f1 = ca7Var.f1();
        }
        if (i == 2) {
            str3 = "search";
        } else if (i == 1) {
            str3 = "added";
        } else {
            str3 = "feed";
        }
        return new qd4(B0, j, f1, str, str2, str3, (od4) is7VarArr[i].d.get(I1(ca7Var.k)), nd4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final void G1(hw1 hw1Var, int i, ca7 ca7Var) {
        qd4 G0 = G0(i, ca7Var, "open_post", null);
        od4 od4Var = G0.f;
        if (od4Var != null) {
            hw1Var.Lb = new c01(od4Var, new int[]{G0.d}, ca7Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        hw1Var.Mb = G0;
    }

    public final LinearLayout H0(int i, Runnable runnable, Runnable runnable2) {
        boolean z;
        int i2;
        int i3;
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(am.M(220.0f));
        linearLayout.setMinimumHeight(am.M(64.0f));
        int themedColor = getThemedColor(jwb.F8);
        int themedColor2 = getThemedColor(jwb.E8);
        int themedColor3 = getThemedColor(jwb.I5);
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
                i2 = 2131232332;
            } else {
                i2 = 2131232331;
            }
            imageView.setImageResource(i2);
            imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout2.addView(imageView, b1f.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            if (z) {
                i3 = 2131747963;
            } else {
                i3 = 2131747956;
            }
            textView.setText(jh6.M0(i3, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, b1f.t(-2, -2, 1, 0, 3, 0, 0));
            float M = am.M(i);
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
            linearLayout2.setOnClickListener(new ly2(z, runnable, runnable2, (byte) 2));
            linearLayout.addView(linearLayout2, b1f.l(1.0f, 0, -1));
        }
        return linearLayout;
    }

    public final c8 H1(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, boolean z2, int i, String str, Runnable runnable) {
        c8 c8Var = new c8(0, this.resourceProvider, getParentActivity(), z, z2);
        c8Var.k(str, i, null);
        c8Var.setMinimumWidth(160);
        c8Var.setOnClickListener(new gx5(this, runnable, (byte) 15));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        return c8Var;
    }

    public final int I0(int i) {
        is7 is7Var = this.b[i];
        hs7 hs7Var = is7Var.g;
        int i2 = -1;
        if (hs7Var != null && hs7Var.getChildCount() != 0) {
            int round = Math.round(P0(i));
            for (int i3 = 0; i3 < is7Var.g.getChildCount(); i3++) {
                View childAt = is7Var.g.getChildAt(i3);
                is7Var.g.getClass();
                int S = RecyclerView.S(childAt);
                if (S >= 0 && childAt.getBottom() > am.M(1.0f) + round && (i2 < 0 || S < i2)) {
                    i2 = S;
                }
            }
        }
        return i2;
    }

    public final void J1(qd4 qd4Var) {
        this.b0.b();
        String i = nd4.i(this.currentAccount);
        if (i != null) {
            nd4.e.postRunnable(new gd4(i, qd4Var, (byte) 0));
        }
    }

    public final void K0() {
        boolean z;
        if (li7.s1(this.currentAccount).a4.getBoolean("news_pinch_done", false)) {
            return;
        }
        li7.s1(this.currentAccount).a4.edit().putBoolean("news_pinch_done", true).apply();
        this.w0 = true;
        if (this.V.b > 0.5f) {
            z = true;
        } else {
            z = false;
        }
        this.x0 = z;
        is7[] is7VarArr = this.b;
        a2(is7VarArr[0]);
        a2(is7VarArr[1]);
    }

    public final void K1(int i) {
        os7 h0 = h0(i);
        if (h0 != null && !this.h) {
            int i2 = this.classGuid;
            lr7 lr7Var = new lr7(this, i, (byte) 1);
            if (!h0.g && !h0.h && h0.c.isEmpty()) {
                h0.g = true;
                TL_feed.TL_feed_getSponsoredMessages tL_feed_getSponsoredMessages = new TL_feed.TL_feed_getSponsoredMessages();
                tL_feed_getSponsoredMessages.for_you = h0.b;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(h0.a);
                int sendRequestTyped = connectionsManager.sendRequestTyped(tL_feed_getSponsoredMessages, new sc((byte) 0), new yf7(h0, lr7Var, (byte) 3));
                if (i2 != 0) {
                    connectionsManager.bindRequestToGuid(sendRequestTyped, i2);
                }
            }
        }
    }

    public final int L0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ms7.L0():int");
    }

    public final void L1(int i) {
        TLRPC.Message message;
        if (i != 0 && i != 1) {
            return;
        }
        is7 is7Var = this.b[i];
        zk7 messagesStorage = getMessagesStorage();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = is7Var.a;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            if (obj instanceof ca7) {
                i2++;
                if (i2 > 300) {
                    break;
                }
                ca7 ca7Var = (ca7) obj;
                ArrayList arrayList3 = (ArrayList) is7Var.c.get(ca7Var);
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    int size2 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList3.get(i4);
                        i4++;
                        ca7 ca7Var2 = (ca7) obj2;
                        if (ca7Var2 != null && (message = ca7Var2.k) != null) {
                            arrayList.add(message);
                        }
                    }
                } else {
                    TLRPC.Message message2 = ca7Var.k;
                    if (message2 != null) {
                        arrayList.add(message2);
                    }
                }
            }
        }
        TL_feed.FeedPosition feedPosition = is7Var.G;
        TL_feed.FeedPosition feedPosition2 = is7Var.H;
        messagesStorage.getClass();
        messagesStorage.a.b(new ad7(messagesStorage, i, new ArrayList(arrayList), feedPosition, feedPosition2, (byte) 23));
    }

    public final void M0(int i, ca7 ca7Var, ArrayList arrayList) {
        String sb;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-ca7.B0(ca7Var.k)));
        if (TextUtils.isEmpty(ve2.K(M0, false))) {
            sb = null;
        } else {
            String K = ve2.K(getMessagesController().M0(Long.valueOf(-ca7.B0(ca7Var.k))), false);
            String k = j10.k(new StringBuilder("https://"), getMessagesController().P2, "/");
            if (!TextUtils.isEmpty(K)) {
                StringBuilder p = zr8.p(k, K, "/");
                p.append(ca7Var.f1());
                sb = p.toString();
            } else {
                StringBuilder l = j10.l(k, "c/");
                l.append(-ca7.B0(ca7Var.k));
                l.append("/");
                l.append(ca7Var.f1());
                sb = l.toString();
            }
        }
        gma gmaVar = new gma(getParentActivity(), arrayList, null, ve2.V(M0), sb, false, this.resourceProvider);
        gmaVar.j2 = new jq(this, i, ca7Var, (byte) 10);
        showDialog(gmaVar);
    }

    public final void M1(int i) {
        is7 is7Var;
        hs7 hs7Var;
        if (i >= 0) {
            is7[] is7VarArr = this.b;
            if (i < is7VarArr.length && (hs7Var = (is7Var = is7VarArr[i]).g) != null) {
                if (hs7Var.g3.K0() < 2) {
                    is7Var.g.C0(0);
                    return;
                }
                this.Y[i] = null;
                n17 n17Var = is7Var.h;
                if (n17Var == null) {
                    hs7 hs7Var2 = is7Var.g;
                    n17Var = new n17(hs7Var2, hs7Var2.g3);
                    is7Var.h = n17Var;
                    n17Var.h = new jr7(this);
                    n17Var.i = new ly3(this, (byte) 1);
                }
                n17Var.e(1);
                is7Var.h.d(0, 0, false, false);
            }
        }
    }

    public final int N0() {
        int i;
        qta qtaVar = this.simpleActionBar;
        if (qtaVar == null) {
            return a.getCurrentActionBarHeight();
        }
        if (qtaVar.getOccupyStatusBar()) {
            i = am.m;
        } else {
            i = 0;
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + i;
    }

    public final void N1(String str) {
        boolean z;
        if (!str.equals(this.R)) {
            this.R = str;
            is7[] is7VarArr = this.b;
            is7 is7Var = is7VarArr[2];
            mr7 mr7Var = this.S;
            if (mr7Var != null) {
                am.r(mr7Var);
            }
            this.S = null;
            is7Var.a.clear();
            is7Var.b.clear();
            is7Var.c.clear();
            is7Var.d.clear();
            u0(2);
            is7Var.e.clear();
            is7Var.p = null;
            is7Var.t = false;
            is7Var.v = false;
            is7Var.u = false;
            is7Var.w = false;
            a2(is7Var);
            if (this.N && !TextUtils.isEmpty(this.R)) {
                z = true;
            } else {
                z = false;
            }
            if (this.O != z) {
                this.O = z;
                hs7 hs7Var = is7VarArr[2].g;
                l0(this.x, !z);
                l0(hs7Var, z);
                if (z) {
                    hs7Var.z0(0);
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
                duration.addUpdateListener(new pr7(this, (byte) 1));
                duration.start();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            mr7 mr7Var2 = new mr7(this, (byte) 1);
            this.S = mr7Var2;
            am.g3(mr7Var2, 500L);
        }
    }

    public final int O0(int i) {
        int i2;
        int i3 = this.H;
        if (L0() != 0) {
            i2 = 60;
        } else {
            i2 = 0;
        }
        int M = am.M(i2 + 72) + i3;
        if (i == 2) {
            return Math.max(M, this.P);
        }
        return M;
    }

    public final float O1(int i) {
        hs7 hs7Var;
        View m;
        int M = am.M(48.0f);
        if (i < 0 || i >= 2 || (hs7Var = this.b[i].g) == null || hs7Var.getChildCount() == 0) {
            return 0.0f;
        }
        if (hs7Var.g3.K0() > 0 || (m = hs7Var.g3.m(0)) == null || (hs7Var.W1 && m.getTranslationY() == 0.0f)) {
            return M;
        }
        return Math.max(0.0f, Math.min(M, hs7Var.getPaddingTop() - m.getY()));
    }

    public final float P0(int i) {
        float O1 = O1(i);
        int N0 = N0() - am.M(9.0f);
        return Math.max(N0(), ((am.M(48.0f) + N0) - am.M(4.0f)) - O1);
    }

    public final void P1(int i, ca7 ca7Var, boolean z) {
        String str;
        if (z) {
            str = "feed.likePost";
        } else {
            str = "feed.dislikePost";
        }
        J1(G0(i, ca7Var, str, null));
        if (z) {
            ku2.u(null, 2131747962, m41.b0(this), 2131624110, 36);
            return;
        }
        et7.m(this.currentAccount, -ca7.B0(ca7Var.k), new nr7(this, (byte) 4), true);
        is7 is7Var = this.b[i];
        if (is7Var.a.remove(ca7Var)) {
            is7Var.c.remove(ca7Var);
            a2(is7Var);
        }
        ku2.u(null, 2131747955, m41.b0(this), 2131624109, 36);
    }

    @Override
    public final void Q() {
        int i = this.Q;
        if (this.P == i) {
            return;
        }
        this.P = i;
        b2(false);
    }

    public final int Q0() {
        int i;
        qta qtaVar = this.simpleActionBar;
        if (qtaVar != null && qtaVar.getOccupyStatusBar()) {
            i = am.m;
        } else {
            i = 0;
        }
        return ((a.getCurrentActionBarHeight() - am.M(48.0f)) / 2) + i;
    }

    public final void Q1(boolean z, boolean z2) {
        is7[] is7VarArr;
        float f;
        if (this.U != z) {
            this.U = z;
            Arrays.fill(this.B0, -1);
            c2(true);
            li7.e1().edit().putBoolean("news_expanded", z).apply();
            R0();
            int i = 0;
            while (true) {
                is7VarArr = this.b;
                if (i >= is7VarArr.length) {
                    break;
                }
                es7[] es7VarArr = this.Y;
                if (!z2) {
                    es7VarArr[i] = v0(i);
                } else {
                    es7 es7Var = es7VarArr[i];
                    if (es7Var != null) {
                        es7Var.d = false;
                    }
                }
                i++;
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            for (js7 js7Var : this.W.values()) {
                js7Var.a(f);
            }
            this.V.a(f);
            if (!li7.s1(this.currentAccount).a4.getBoolean("news_pinch_done", false) && !this.w0) {
                for (int i2 = 0; i2 < 2; i2++) {
                    a2(is7VarArr[i2]);
                }
            }
        }
    }

    public final void R0() {
        try {
            View view = this.fragmentView;
            if (view != null) {
                view.performHapticFeedback(3, 2);
            }
        } catch (Exception unused) {
        }
    }

    public final void R1(boolean z) {
        if (getParentLayout() != null) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof bp6) {
                    ((bp6) eVar).F.a(z, true);
                }
            }
        }
    }

    @Override
    public final View S() {
        return this.fragmentView;
    }

    public final void S1(boolean z) {
        float f;
        if (this.N == z) {
            return;
        }
        this.N = z;
        if (!z) {
            N1("");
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
        ofFloat.addUpdateListener(new pr7(this, (byte) 0));
        this.G.setDuration(350L);
        this.G.setInterpolator(r63.h);
        this.G.start();
        d2(0, true);
        d2(1, true);
        b2(true);
    }

    public final void T1(yb4 yb4Var) {
        boolean z;
        final ns7 ad = yb4Var.getAd();
        if (ad != null) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = ad.b;
            String str = ad.f;
            if (this.fragmentView != null) {
                final uz5 L = uz5.L(this, yb4Var);
                uz5 M = L.M();
                c8 c8Var = null;
                M.b(2131232067, jh6.M0(2131753742, null), new vo1(L, (byte) 0), false);
                M.k();
                if (!TextUtils.isEmpty(str)) {
                    String str2 = "";
                    if (str != null) {
                        try {
                            Uri parse = Uri.parse(str);
                            if (parse.getHost() != null) {
                                str = v11.x(parse, null, null, v11.a(parse.getHost()), null);
                            }
                        } catch (Exception unused) {
                        }
                        str2 = str.replaceFirst("(?i)^https?://", "");
                    }
                    M.b(2131232214, str2, new Runnable(this) {
                        public final ms7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            ns7 ns7Var = ad;
                            uz5 uz5Var = L;
                            ms7 ms7Var = this.b;
                            switch (b) {
                                case 0:
                                    uz5Var.v();
                                    ms7Var.B1(ns7Var);
                                    return;
                                default:
                                    ms7Var.o1(uz5Var, ns7Var);
                                    return;
                            }
                        }
                    }, false);
                    View C = M.C();
                    if (C instanceof c8) {
                        c8 c8Var2 = (c8) C;
                        c8Var2.setMultiline(false);
                        zm textView = c8Var2.getTextView();
                        textView.setMaxWidth(am.M(260.0f));
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                    }
                    if (C != null) {
                        C.setOnLongClickListener(new v0(this, ad, (byte) 5));
                    }
                }
                String str3 = ad.g;
                if (str3 != null) {
                    M.b(2131232098, str3, new wr7(this, ad, (byte) 0), false);
                }
                String str4 = ad.h;
                if (str4 != null) {
                    M.b(2131232195, str4, new wr7(this, ad, (byte) 1), false);
                }
                L.b(2131232098, jh6.M0(2131744824, null), new j20(L, M, (byte) 6), false);
                L.k();
                L.b(2131232113, jh6.M0(2131751726, null), new wr7(this, ad, (byte) 2), false);
                int i = 4;
                L.b(2131232195, jh6.M0(2131754939, null), new mr7(this, (byte) 4), false);
                if (tL_sponsoredMessage.can_report) {
                    L.b(2131232078, jh6.M0(2131745886, null), new Runnable(this) {
                        public final ms7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            ns7 ns7Var = ad;
                            uz5 uz5Var = L;
                            ms7 ms7Var = this.b;
                            switch (b) {
                                case 0:
                                    uz5Var.v();
                                    ms7Var.B1(ns7Var);
                                    return;
                                default:
                                    ms7Var.o1(uz5Var, ns7Var);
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
                int M2 = am.M(48.0f);
                if (!tL_sponsoredMessage.can_report) {
                    i = 3;
                }
                int M3 = am.M(16.0f) + am.M(8.0f) + (M2 * i);
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                int N0 = N0() + iArr[1];
                int M4 = am.M(72.0f) + ((this.fragmentView.getRootView().getHeight() - iArr[1]) - this.fragmentView.getHeight()) + this.H;
                int width = yb4Var.getWidth();
                float f = width;
                float w = xz6.w((((this.fragmentView.getRootView().getHeight() - N0) - M4) - M3) - am.M(16.0f), yb4Var.getHeight(), (width - am.M(16.0f)) / f, 0.3f);
                float M5 = am.M(22.0f) / w;
                R0();
                L.Z(new fs7(M5, w, getThemedColor(jwb.d6)));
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
                L.W = N0;
                L.X = M4;
                L.o0 = true;
                L.g0 = true;
                L.T = (byte) 3;
                L.d0(((1.0f - w) * f) / 2.0f, 0.0f);
                L.c0();
            }
        }
    }

    public final xm0 U0(boolean z) {
        float f;
        float f2;
        xm0 xm0Var = new xm0(this.resourceProvider);
        xm0Var.e = new k47((byte) 29);
        xm0Var.d(285212672, 117440511);
        xm0Var.c(536870912, 301989887);
        xm0Var.b(536870912, 83886079);
        if (z) {
            f = 1.75f;
        } else {
            f = 2.667f;
        }
        float O = am.O(f);
        if (z) {
            f2 = 0.6f;
        } else {
            f2 = 0.85f;
        }
        float O2 = am.O(f2);
        xm0Var.n = O;
        xm0Var.r = O2;
        float O3 = am.O(0.4f);
        float O4 = am.O(0.4f);
        xm0Var.f = O3;
        xm0Var.h = O4;
        return xm0Var;
    }

    public final void U1() {
        qta qtaVar;
        View backButton;
        int i;
        hs7 hs7Var;
        if (!this.h && (this.fragmentView instanceof FrameLayout) && (qtaVar = this.simpleActionBar) != null && (backButton = qtaVar.getBackButton()) != null && backButton.getVisibility() == 0 && backButton.isAttachedToWindow()) {
            xl5 xl5Var = this.z0;
            if (xl5Var != null) {
                xl5Var.f(true);
            }
            xl5 xl5Var2 = new xl5(getParentActivity(), 1);
            xl5Var2.q(true);
            xl5Var2.d = 3500L;
            xl5Var2.U = true;
            xl5Var2.e = true;
            xl5Var2.r(12.0f);
            xl5Var2.n(11.0f, 7.15f, 11.0f, 6.85f);
            xl5Var2.v(14.0f);
            xl5Var2.g1 = am.O(16.0f);
            xl5Var2.E = am.O(7.0f);
            xl5Var2.F = am.O(6.0f);
            xl5Var2.h1 = am.O(2.5f);
            xl5Var2.i1 = am.O(4.0f);
            this.z0 = xl5Var2;
            xl5Var2.setPadding(Math.round(this.simpleActionBar.getLeft() + backButton.getLeft()), 0, am.M(8.0f), 0);
            rs1 rs1Var = this.x;
            if (rs1Var != null) {
                i = rs1Var.getCurrentPosition();
            } else {
                i = 0;
            }
            is7 is7Var = this.b[i];
            if (Build.VERSION.SDK_INT >= 31 && (hs7Var = is7Var.g) != null) {
                xl5Var2.V0 = hs7Var;
                xl5Var2.invalidate();
            } else {
                xl5Var2.l(getBaseSimpleGlass().c);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jh6.M0(2131747940, null));
            spannableStringBuilder.setSpan(new dgc(am.o()), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append('\n').append((CharSequence) jh6.M0(2131747939, null));
            xl5Var2.u(spannableStringBuilder);
            xl5Var2.r0 = new fk7(this, xl5Var2, (byte) 9);
            ((FrameLayout) this.fragmentView).addView(xl5Var2, b1f.e(-1, 150, 55));
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            backButton.getLocationInWindow(iArr);
            this.fragmentView.getLocationInWindow(iArr2);
            float scaleX = ((backButton.getScaleX() * backButton.getWidth()) / 2.0f) + (iArr[0] - iArr2[0]);
            float height = backButton.getHeight() + (iArr[1] - iArr2[1]);
            xl5Var2.p(0.0f, scaleX - xl5Var2.getPaddingLeft());
            xl5Var2.setTranslationY((height - am.O(1.67f)) + am.M(4.0f));
            xl5Var2.w();
        }
    }

    public final int V1() {
        byte b = this.i0;
        if (b != 0) {
            return b;
        }
        if (!li7.s1(this.currentAccount).a4.getBoolean("news_src_archive_answered", false) && et7.b(this.currentAccount) > 0) {
            return 1;
        }
        if (li7.s1(this.currentAccount).a4.getBoolean("news_src_folders_answered", false) || et7.d(this.currentAccount).isEmpty()) {
            return 0;
        }
        return 2;
    }

    public final void W0() {
        vb vbVar = this.C0;
        if (vbVar != null && vbVar.getVisibility() == 0) {
            this.C0.setVisibility(8);
            this.C0.setBackground(null);
            R1(true);
        }
    }

    public final HashSet W1() {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList = this.b[1].a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof ca7) {
                long B0 = ca7.B0(((ca7) obj).k);
                if (hashSet2.add(Long.valueOf(B0)) && et7.h(this.currentAccount, B0)) {
                    hashSet.add(Long.valueOf(B0));
                }
            }
        }
        return hashSet;
    }

    @Override
    public final boolean X(MotionEvent motionEvent, boolean z) {
        if (!c1(z) && !a1() && motionEvent.getPointerCount() <= 1) {
            if (!this.O) {
                rs1 rs1Var = this.x;
                if (rs1Var != null && this.simpleActionBar != null && !rs1Var.p()) {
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

    public final boolean X0(int i) {
        if (i != 2 || !TextUtils.isEmpty(this.R)) {
            is7 is7Var = this.b[i];
            if ((i == 2 || is7Var.B) && is7Var.a.isEmpty()) {
                if (i == 2 || !is7Var.x) {
                    if (is7Var.s || !is7Var.t) {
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

    public final void X1(int i) {
        hs7 hs7Var;
        if (!this.h && !this.N) {
            if (i == 0 || i == 1) {
                rs1 rs1Var = this.x;
                if (rs1Var == null || rs1Var.getCurrentPosition() == i) {
                    is7 is7Var = this.b[i];
                    HashSet hashSet = is7Var.f;
                    if (!hashSet.isEmpty() && (hs7Var = is7Var.g) != null && hs7Var.getChildCount() != 0) {
                        hs7 hs7Var2 = is7Var.g;
                        int round = Math.round(P0(i));
                        int height = hs7Var2.getHeight() - hs7Var2.getPaddingBottom();
                        View m = hs7Var2.g3.m(0);
                        if (m == null || m.getTop() < round - am.M(1.0f)) {
                            int i2 = -1;
                            if (hs7Var2.canScrollVertically(-1)) {
                                for (int i3 = 0; i3 < hs7Var2.getChildCount(); i3++) {
                                    View childAt = hs7Var2.getChildAt(i3);
                                    int S = RecyclerView.S(childAt);
                                    if (S >= 0 && childAt.getTop() >= round - am.M(1.0f) && childAt.getBottom() <= am.M(1.0f) + height && (i2 < 0 || S < i2)) {
                                        i2 = S;
                                    }
                                }
                                if (i2 >= 0) {
                                    HashSet hashSet2 = new HashSet();
                                    for (int i4 = 0; i4 < i2; i4++) {
                                        ggc G = hs7Var2.h3.G(i4);
                                        if (G != null) {
                                            Object obj = G.H;
                                            if (obj instanceof ca7) {
                                                String I1 = I1(((ca7) obj).k);
                                                if (hashSet.contains(I1)) {
                                                    hashSet2.add(I1);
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

    public final boolean Y0() {
        if (!this.V.b()) {
            for (js7 js7Var : this.W.values()) {
                if (js7Var.b()) {
                    return true;
                }
            }
            for (js7 js7Var2 : this.X.values()) {
                if (js7Var2.b()) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public final void Y1(int i) {
        is7 is7Var;
        hs7 hs7Var;
        tt7 tt7Var;
        if (i == 0 && tt7.f(this.currentAccount) && (hs7Var = (is7Var = this.b[i]).g) != null && hs7Var.h3 != null) {
            int K0 = hs7Var.g3.K0();
            int M0 = is7Var.g.g3.M0();
            if (K0 >= 0) {
                int size = is7Var.g.h3.E.size();
                while (true) {
                    tt7Var = this.o0;
                    if (K0 > M0 || K0 >= size) {
                        break;
                    }
                    ggc G = is7Var.g.h3.G(K0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof ca7) {
                            TLRPC.Message message = ((ca7) obj).k;
                            int i2 = tt7Var.a;
                            if (tt7.d(message) && tt7.f(i2) && !tt7Var.l) {
                                rt7.b(i2).c(new ot7(tt7Var, message, (byte) 1));
                            }
                        }
                    }
                    K0++;
                }
                int i3 = 0;
                for (int i4 = M0 + 1; i4 < size && i3 < 12; i4++) {
                    ggc G2 = is7Var.g.h3.G(i4);
                    if (G2 != null) {
                        Object obj2 = G2.H;
                        if (obj2 instanceof ca7) {
                            TLRPC.Message message2 = ((ca7) obj2).k;
                            int i5 = tt7Var.a;
                            if (tt7.d(message2) && tt7.f(i5) && !tt7Var.l) {
                                String g = tt7.g(message2);
                                if (!tt7Var.c.containsKey(g) && !tt7Var.d.containsKey(g)) {
                                    rt7.b(i5).c(new ot7(tt7Var, message2, (byte) 0));
                                }
                            }
                            i3++;
                        }
                    }
                }
            }
        }
    }

    public final boolean a1() {
        for (is7 is7Var : this.b) {
            hs7 hs7Var = is7Var.g;
            if (hs7Var != null && hs7Var.v3) {
                return true;
            }
        }
        return false;
    }

    public final void a2(is7 is7Var) {
        hs7 hs7Var = is7Var.g;
        if (hs7Var != null) {
            hs7Var.h3.O(true);
        }
        if (is7Var.g != null && tt7.f(this.currentAccount)) {
            int i = 0;
            while (true) {
                is7[] is7VarArr = this.b;
                if (i < is7VarArr.length) {
                    if (is7VarArr[i] == is7Var) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                is7Var.g.post(new lr7(this, i, (byte) 0));
            }
        }
    }

    public final boolean b1(int i, ca7 ca7Var) {
        float f;
        js7 js7Var = (js7) this.W.get(E1(i, ca7Var));
        if (js7Var != null) {
            f = js7Var.b;
        } else {
            f = this.V.b;
        }
        if (f > 0.5f) {
            return true;
        }
        return false;
    }

    public final void b2(boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ms7.b2(boolean):void");
    }

    public final boolean c1(boolean z) {
        hs7 hs7Var;
        is7 is7Var;
        if (jh6.a0 == z) {
            boolean z2 = this.O;
            is7[] is7VarArr = this.b;
            if (z2) {
                is7Var = is7VarArr[2];
            } else {
                rs1 rs1Var = this.x;
                if (rs1Var != null) {
                    is7Var = is7VarArr[rs1Var.getCurrentPosition()];
                } else {
                    hs7Var = null;
                    if (!zr8.A(hs7Var) && hs7Var.p3) {
                        return true;
                    }
                }
            }
            hs7Var = is7Var.g;
            return !zr8.A(hs7Var) ? false : false;
        }
        return false;
    }

    public final void c2(boolean z) {
        int i;
        z99 z99Var;
        xta xtaVar = this.M;
        if (xtaVar != null) {
            if (this.U) {
                i = 2131747969;
            } else {
                i = 2131747966;
            }
            xtaVar.setContentDescription(jh6.M0(i, null));
            ca9 iconView = this.M.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.t0 == null) {
                z99 z99Var2 = new z99(2131624091, am.M(24.0f), am.M(24.0f));
                z99Var2.N(iconView);
                z99Var2.F(true);
                z99Var2.h = true;
                z99Var2.G(0);
                this.t0 = z99Var2;
                z99 z99Var3 = new z99(2131624088, am.M(24.0f), am.M(24.0f));
                z99Var3.N(iconView);
                z99Var3.F(true);
                z99Var3.h = true;
                z99Var3.G(0);
                this.u0 = z99Var3;
            }
            if (this.U) {
                z99Var = this.u0;
            } else {
                z99Var = this.t0;
            }
            if (z && (Build.VERSION.SDK_INT < 26 || ValueAnimator.areAnimatorsEnabled())) {
                this.t0.I(0);
                this.u0.I(0);
                iconView.setImageDrawable(z99Var);
                z99Var.start();
                return;
            }
            z99Var.stop();
            z99Var.J(z99Var.e[0] - 1, false, false);
            iconView.setImageDrawable(z99Var);
        }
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new px5(this, (byte) 11));
        wta D = this.simpleActionBar.D();
        this.T = D;
        if (this.U) {
            i = 2131232460;
        } else {
            i = 2131232462;
        }
        this.M = D.a(1, i);
        c2(false);
        this.simpleActionBar.setBackButtonImage(2131232461);
        this.simpleActionBar.setBackButtonContentDescription(jh6.M0(2131747950, null));
        FrameLayout u76Var = new u76((byte) 5, context, this);
        jr7 jr7Var = new jr7(this);
        WeakHashMap weakHashMap = qpc.a;
        ipc.i(u76Var, jr7Var);
        int i2 = jwb.d6;
        hxb.h(i2, getResourceProvider(), u76Var);
        this.fragmentView = u76Var;
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        rs1 rs1Var = new rs1((byte) 4, context, this);
        this.x = rs1Var;
        rs1Var.setAllowDisallowInterceptTouch(false);
        this.x.setAdapter(new ko0((byte) 3, context, this));
        u76Var.addView(this.x, b1f.e(-1, -1, 119));
        is7[] is7VarArr = this.b;
        is7VarArr[2].g = C0(context, 2);
        is7VarArr[2].g.setAlpha(0.0f);
        is7VarArr[2].g.setVisibility(8);
        u76Var.addView(is7VarArr[2].g, b1f.c(-1.0f, -1));
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        rs1 rs1Var2 = this.x;
        qta qtaVar = this.simpleActionBar;
        ewb ewbVar = this.resourceProvider;
        baseSimpleGlass.n = u76Var;
        baseSimpleGlass.o = rs1Var2;
        baseSimpleGlass.a.c(rs1Var2);
        baseSimpleGlass.l(u76Var, qtaVar, ewbVar);
        this.simpleActionBar.setButtonsGlassColorProvider(U0(false));
        getBaseSimpleGlass().p = new nh0(this, u76Var, (byte) 7);
        getBaseSimpleGlass().o = null;
        cs7 cs7Var = new cs7(this, context);
        this.L = cs7Var;
        cs7Var.setImportantForAccessibility(2);
        u76Var.addView(this.L, u76Var.indexOfChild(this.simpleActionBar), b1f.e(-1, 0, 48));
        nl3 nl3Var = new nl3(context, this.resourceProvider, (byte) 1);
        nl3Var.setPadding(am.M(4.0f), am.M(4.0f), am.M(4.0f), am.M(4.0f));
        nl3Var.setPivotX(0.0f);
        nl3Var.setPivotY(0.0f);
        String M0 = jh6.M0(2131745492, null);
        n7 n7Var = nl3Var.r;
        n7Var.setHint(M0);
        n7Var.setContentDescription(jh6.M0(2131745492, null));
        rm0 c = getBaseSimpleGlass().c.c(nl3Var, null, false);
        c.q(U0(false));
        nl3Var.setupBlurredBackground(c);
        nl3Var.setBlurredBackgroundVisibility(0.0f);
        n7Var.setOnFocusChangeListener(new cu0(this, (byte) 15));
        nl3Var.setCloseButtonOnClickListener(new mr7(this, (byte) 0));
        nl3Var.setCloseButtonHideDuration(80L);
        n7Var.addTextChangedListener(new rl6(this, (byte) 5));
        this.E = nl3Var;
        u76Var.addView(nl3Var, u76Var.indexOfChild(this.L), b1f.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        ?? rj4Var = new rj4(context, this.resourceProvider);
        rm0 c2 = getBaseSimpleGlass().c.c(rj4Var, null, false);
        c2.q(U0(true));
        c2.s(am.M(18.0f));
        c2.r(am.M(6.666f));
        rj4Var.setBlurredBackground(c2);
        rj4Var.setPadding(0, am.M(7.0f), 0, am.M(7.0f));
        rj4Var.setDelegate(new av4(this));
        rj4Var.a(0, 0, jh6.M0(2131747965, null));
        rj4Var.a(1, 1, jh6.M0(2131754355, null));
        rj4Var.G.setItemAnimator(null);
        rj4Var.J.f();
        rj4Var.j(1.0f, 0);
        this.y = rj4Var;
        this.simpleActionBar.addView((View) rj4Var, b1f.e(-2, -2, 1));
        tm0 tm0Var = this.E0;
        if (tm0Var == null) {
            s45 s45Var = new s45();
            this.a = s45Var;
            s45Var.a(getThemedColor(i2));
            tm0 tm0Var2 = new tm0(s45Var, s45Var, s45Var);
            this.E0 = tm0Var2;
            tm0Var = tm0Var2;
        }
        dz8 dz8Var = new dz8(context);
        this.I = dz8Var;
        rm0 c3 = tm0Var.c(dz8Var, new km0(i2, this.resourceProvider), false);
        c3.r(am.M(8.0f));
        c3.s(am.M(22.0f));
        this.I.setBackground(c3);
        n7f.b(this.I, 0.02f, 1.2f);
        l61 l61Var = new l61(this.resourceProvider, context, true);
        this.J = l61Var;
        l61Var.setUseWrapContent(true);
        this.J.setPadding(am.M(16.0f), 0, am.M(16.0f), 0);
        this.J.setRoundRadius(19);
        this.J.i(jh6.M0(2131747951, null), false, true);
        this.J.setShowZero(true);
        this.J.setStateListAnimator(null);
        this.I.addView(this.J, b1f.e(-2, -1, 17));
        this.I.setOnClickListener(new kr7(this, (byte) 0));
        u76Var.addView(this.I, b1f.e(-2, 60, 81));
        this.K = null;
        b2(false);
        t1();
        setBulletinDelegate(new cz(this, (byte) 14));
        int currentPosition = this.x.getCurrentPosition();
        int i3 = this.f0;
        if (currentPosition != i3) {
            this.g0 = true;
            this.x.setPosition(i3);
            this.g0 = false;
        }
        return u76Var;
    }

    public final void d1(hs7 hs7Var) {
        this.n0 = null;
        if (this.b[1].g != hs7Var) {
            return;
        }
        hs7Var.h3.O(false);
        hs7Var.z0(0);
        hs7Var.setTranslationY(am.M(12.0f));
        hs7Var.animate().alpha(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(r63.h).withEndAction(null).start();
        this.glassEngine.g();
    }

    public final void d2(int r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ms7.d2(int, boolean):void");
    }

    @Override
    public final void didReceivedNotification(int r12, int r13, java.lang.Object... r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ms7.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e1(int r29, defpackage.is7 r30, android.content.Context r31, java.util.ArrayList r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ms7.e1(int, is7, android.content.Context, java.util.ArrayList):void");
    }

    public final void e2(int i) {
        FrameLayout frameLayout;
        if ((i != 0 && i != 1) || (frameLayout = this.b[i].j) == null) {
            return;
        }
        frameLayout.setTranslationY(P0(i) - am.M(4.0f));
    }

    public final void f1(int r29, defpackage.is7 r30, defpackage.ggc r31, android.view.View r32, java.lang.Float r33, java.lang.Float r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ms7.f1(int, is7, ggc, android.view.View, java.lang.Float, java.lang.Float):void");
    }

    public final void f2(int i) {
        is7 is7Var;
        int f1;
        String str;
        is7 is7Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        hs7 hs7Var = is7Var2.g;
        int i2 = 0;
        while (hs7Var != null && i2 < hs7Var.getChildCount()) {
            View childAt = hs7Var.getChildAt(i2);
            if (childAt instanceof oc4) {
                oc4 oc4Var = (oc4) childAt;
                if (oc4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    ca7 message = oc4Var.getMessage();
                    float y = childAt.getY() + hs7Var.getTranslationY();
                    od4 od4Var = (od4) is7Var2.d.get(I1(message.k));
                    long B0 = ca7.B0(message.k);
                    Integer num = (Integer) is7Var2.e.get(I1(message.k));
                    if (num != null) {
                        f1 = num.intValue();
                    } else {
                        f1 = message.f1();
                    }
                    int i3 = f1;
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = hs7Var.getPaddingTop();
                    is7Var = is7Var2;
                    float height2 = hs7Var.getHeight() - Math.max(hs7Var.getPaddingBottom(), this.P);
                    if (od4Var == null) {
                        od4Var = F0;
                    }
                    ca7 message2 = oc4Var.getMessage();
                    if (!b1(i, message2)) {
                        str = "card";
                    } else {
                        js7 js7Var = (js7) this.X.get(E1(i, message2));
                        if (oc4Var.U && oc4Var.C0 > oc4Var.D0 && (js7Var == null || js7Var.b < 1.0f)) {
                            str = "cut";
                        } else {
                            str = "whole";
                        }
                    }
                    pd4 a = due.a(B0, i3, j, y, height, paddingTop, height2, new od4(od4Var.a, od4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    is7Var2 = is7Var;
                }
            }
            is7Var = is7Var2;
            i2++;
            is7Var2 = is7Var;
        }
        this.Z[i].a.d(arrayList);
    }

    public final java.lang.Boolean g1(final int r21, defpackage.ggc r22, android.view.View r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ms7.g1(int, ggc, android.view.View):java.lang.Boolean");
    }

    public final void g2() {
        rs1 rs1Var;
        int i;
        int i2;
        float f;
        View view;
        int i3;
        if (this.E != null && (rs1Var = this.x) != null) {
            int currentPosition = rs1Var.getCurrentPosition();
            float positionAnimated = this.x.getPositionAnimated();
            float f2 = currentPosition;
            float abs = Math.abs(positionAnimated - f2);
            if (positionAnimated > f2) {
                i = currentPosition + 1;
            } else {
                i = currentPosition - 1;
            }
            float U1 = am.U1(O1(currentPosition), O1(i), abs);
            float N0 = (N0() - am.M(9.0f)) - U1;
            float Q0 = Q0();
            this.E.setTranslationY(am.U1(N0, Q0, this.F));
            this.x.setTranslationY((Q0 - N0) * this.F);
            float U12 = am.U1(1.0f - (U1 / am.M(48.0f)), 1.0f, this.F);
            this.E.setAlpha(U12);
            nl3 nl3Var = this.E;
            int i4 = 4;
            if (U12 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            nl3Var.setVisibility(i2);
            this.E.setBlurredBackgroundVisibility(this.F);
            nl3 nl3Var2 = this.E;
            if (this.F > 0.0f) {
                f = am.M(1.0f);
            } else {
                f = 0.0f;
            }
            nl3Var2.setTranslationZ(f);
            float f3 = 1.0f - this.F;
            as7 as7Var = this.y;
            if (as7Var != null) {
                as7Var.setAlpha(f3);
            }
            wta wtaVar = this.T;
            if (wtaVar != null) {
                wtaVar.setAlpha(f3);
                wta wtaVar2 = this.T;
                if (f3 > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
                wtaVar2.setVisibility(i3);
                qta qtaVar = this.simpleActionBar;
                if (qtaVar != null) {
                    qtaVar.setMenuPillAlpha(f3);
                }
            }
            qta qtaVar2 = this.simpleActionBar;
            if (qtaVar2 != null) {
                view = qtaVar2.getBackButton();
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
            e2(0);
            e2(1);
        }
    }

    public final os7 h0(int i) {
        boolean z;
        if (i >= 0) {
            os7[] os7VarArr = this.s0;
            if (i < os7VarArr.length) {
                if (os7VarArr[i] == null) {
                    int i2 = this.currentAccount;
                    if (i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    os7VarArr[i] = new os7(i2, z);
                }
                return os7VarArr[i];
            }
            return null;
        }
        return null;
    }

    public final void h1() {
        int L0 = L0();
        if (L0 == 2) {
            if (this.i0 == 0) {
                if (this.n0 == null) {
                    this.n0 = W1();
                }
                HashSet hashSet = new HashSet();
                ArrayList d = et7.d(this.currentAccount);
                int size = d.size();
                int i = 0;
                while (i < size) {
                    Object obj = d.get(i);
                    i++;
                    hashSet.add(Integer.valueOf(((qh7) obj).a));
                }
                HashSet hashSet2 = new HashSet(this.j0);
                hashSet2.retainAll(hashSet);
                et7.n(this.currentAccount, hashSet, hashSet2);
                this.i0 = (byte) 2;
                a2(this.b[1]);
                b2(true);
                et7.l(this.currentAccount, new nr7(this, (byte) 1));
            }
        } else if (L0 == 3) {
            n0(true);
        } else if (!this.f) {
            HashSet hashSet3 = this.d;
            if (!hashSet3.isEmpty() && !hashSet3.equals(this.e)) {
                this.f = true;
                b2(true);
                TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = new TL_feed.TL_feed_setInterestCategories();
                tL_feed_setInterestCategories.category_ids.addAll(hashSet3);
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_setInterestCategories, new dr7(this, tL_feed_setInterestCategories, (byte) 1)), this.classGuid);
            }
        }
    }

    public final void i1(TLObject tLObject) {
        if (this.h) {
            return;
        }
        this.n = false;
        boolean z = tLObject instanceof TL_feed.TL_interestCategories;
        is7[] is7VarArr = this.b;
        if (!z) {
            this.r = true;
            a2(is7VarArr[0]);
            return;
        }
        TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
        int i = this.currentAccount;
        et7 e = et7.e(i);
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
        b2(false);
        a2(is7VarArr[0]);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final v45 j() {
        return getBaseSimpleGlass().e();
    }

    public final boolean j0(is7 is7Var, ca7 ca7Var, int i) {
        TLRPC.Message message = ca7Var.k;
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = ca7.B0(message) + ":" + message.id;
            HashSet hashSet = is7Var.b;
            ArrayList arrayList = is7Var.a;
            if (hashSet.add(str)) {
                if (is7Var == this.b[2]) {
                    ca7Var.M5(this.R, true);
                }
                HashMap hashMap = is7Var.e;
                String I1 = I1(message);
                int i2 = message.id;
                Integer num = (Integer) hashMap.get(I1);
                if (num == null || i2 < num.intValue()) {
                    hashMap.put(I1, Integer.valueOf(i2));
                }
                if (message.grouped_id != 0) {
                    long B0 = ca7.B0(ca7Var.k);
                    long j = ca7Var.k.grouped_id;
                    int i3 = 0;
                    while (true) {
                        IdentityHashMap identityHashMap = is7Var.c;
                        if (i3 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i3);
                        if (obj instanceof ca7) {
                            ca7 ca7Var2 = (ca7) obj;
                            TLRPC.Message message2 = ca7Var2.k;
                            if (message2.grouped_id == j && ca7.B0(message2) == B0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(ca7Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = ah4.t(ca7Var2);
                                }
                                arrayList2.add(ca7Var);
                                Collections.sort(arrayList2, new or7((byte) 0));
                                if (TextUtils.isEmpty(ca7Var2.k.message) && !TextUtils.isEmpty(ca7Var.k.message)) {
                                    identityHashMap.remove(ca7Var2);
                                    arrayList.set(i3, ca7Var);
                                } else {
                                    ca7Var = ca7Var2;
                                }
                                identityHashMap.put(ca7Var, arrayList2);
                                return true;
                            }
                        }
                        i3++;
                    }
                }
                if (i < 0) {
                    arrayList.add(ca7Var);
                    return true;
                }
                arrayList.add(i, ca7Var);
                return true;
            }
        }
        return false;
    }

    public final void j1(org.telegram.tgnet.TLObject r19, defpackage.is7 r20, int r21, java.lang.String r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ms7.j1(org.telegram.tgnet.TLObject, is7, int, java.lang.String, boolean):void");
    }

    public final boolean k0(is7 is7Var, TLRPC.Message message, int i) {
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            HashSet hashSet = is7Var.b;
            if (!hashSet.contains(ca7.B0(message) + ":" + message.id)) {
                return j0(is7Var, new ca7(this.currentAccount, message, false, false), i);
            }
        }
        return false;
    }

    public final void k1(TLObject tLObject, is7 is7Var, int i) {
        int i2;
        int i3;
        boolean z;
        ArrayList arrayList;
        hs7 hs7Var;
        View view;
        if (!this.h) {
            if (tLObject instanceof TL_feed.FeedMessages) {
                et7.a(this.currentAccount, et7.p((TL_feed.FeedMessages) tLObject));
            }
            is7Var.C = false;
            HashSet hashSet = is7Var.f;
            ArrayList arrayList2 = is7Var.a;
            if (!is7Var.s || !is7Var.x) {
                boolean T0 = T0(is7Var);
                Long l = null;
                if (T0 && (hs7Var = is7Var.g) != null) {
                    if (hs7Var.getChildCount() > 0) {
                        i2 = is7Var.g.g3.K0();
                        if (i2 >= 0) {
                            view = is7Var.g.g3.m(i2);
                        } else {
                            view = null;
                        }
                        if (view != null) {
                            i3 = view.getTop() - is7Var.g.getPaddingTop();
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
                        t0(forYouFeed.users, forYouFeed.chats);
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
                                r0(is7Var, Collections.singletonList(message), new od4(l, i5, "preview"));
                                int size2 = arrayList.size();
                                if (k0(is7Var, message, i4)) {
                                    if (arrayList.size() > size2) {
                                        i4++;
                                    }
                                    arrayList3.add(I1(message));
                                }
                            } else {
                                arrayList = arrayList2;
                                if (feedItem2 instanceof TL_feed.TL_feedItemMessageGroup) {
                                    ArrayList<TLRPC.Message> arrayList6 = ((TL_feed.TL_feedItemMessageGroup) feedItem2).messages;
                                    if (arrayList6 != null) {
                                        i5++;
                                        r0(is7Var, arrayList6, new od4(l, i5, "preview"));
                                    }
                                    TLRPC.Message C1 = C1(arrayList6);
                                    int size3 = arrayList.size();
                                    if (k0(is7Var, C1, i4)) {
                                        if (arrayList.size() > size3) {
                                            i4++;
                                        }
                                        if (C1 != null) {
                                            arrayList3.add(I1(C1));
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
                                            if (message3 != C1) {
                                                k0(is7Var, message3, i4);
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
                            if (T0) {
                                hashSet.addAll(arrayList3);
                            }
                            Z1(is7Var);
                            L1(0);
                            hs7 hs7Var2 = is7Var.g;
                            if (hs7Var2 != null) {
                                hs7Var2.h3.O(false);
                                if (T0 && i2 >= 0) {
                                    is7Var.g.g3.g1(i2 + i4, i3);
                                }
                                is7Var.g.post(new mr7(this, (byte) 5));
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i != 1 && (tLObject instanceof TL_feed.TL_feedMessages)) {
                        TL_feed.TL_feedMessages tL_feedMessages = (TL_feed.TL_feedMessages) tLObject;
                        t0(tL_feedMessages.users, tL_feedMessages.chats);
                        TL_feed.FeedPosition feedPosition = tL_feedMessages.read_max_position;
                        if (feedPosition != null && Z0(feedPosition, is7Var.H)) {
                            is7Var.H = tL_feedMessages.read_max_position;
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
                                    if (is7Var.b.contains(ca7.B0(message5) + ":" + message5.id)) {
                                        z = true;
                                        break;
                                    }
                                }
                            } else {
                                z = false;
                                break;
                            }
                        }
                        if (T0 && !z && tL_feedMessages.messages.size() >= 30) {
                            is7Var.E = true;
                            d2(1, true);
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
                            if (k0(is7Var, message7, i9)) {
                                if (arrayList2.size() > size7) {
                                    i9++;
                                }
                                arrayList9.add(I1(message7));
                            }
                        }
                        if (i9 > 0) {
                            if (T0 && is7Var.H == null) {
                                hashSet.addAll(arrayList9);
                            }
                            Z1(is7Var);
                            L1(1);
                            hs7 hs7Var3 = is7Var.g;
                            if (hs7Var3 != null) {
                                hs7Var3.h3.O(false);
                                if (T0 && i2 >= 0) {
                                    is7Var.g.g3.g1(i2 + i9, i3);
                                }
                                is7Var.g.post(new mr7(this, (byte) 6));
                                return;
                            }
                            return;
                        }
                        d2(1, true);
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

    public final pc4 l1(Context context, boolean z) {
        return new pc4(this.resourceProvider, context, !z);
    }

    public final void m0(boolean z) {
        if (this.i0 != 0) {
            return;
        }
        if (this.n0 == null) {
            this.n0 = W1();
        }
        int i = this.currentAccount;
        if (!li7.s1(i).a4.getBoolean("news_src_archive_answered", false)) {
            li7.s1(i).a4.edit().putBoolean("news_src_archive_answered", true).apply();
        }
        et7 e = et7.e(i);
        e.a = z;
        e.q(i);
        if (V1() != 2) {
            this.i0 = (byte) 1;
        }
        this.m0 = false;
        a2(this.b[1]);
        et7.l(this.currentAccount, new nr7(this, (byte) 1));
    }

    public final void m1(TLObject tLObject, TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories) {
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
            TL_feed.TL_interestCategories f = et7.f(i);
            if (f != null) {
                f.selected = new ArrayList<>(arrayList);
                et7.e(i).r(i);
            }
            this.s = true;
            is7[] is7VarArr = this.b;
            for (int size = is7VarArr[0].a.size() - 1; size >= 0; size--) {
                if (is7VarArr[0].a.get(size) instanceof TL_feed.TL_feedItemInterestCategories) {
                    is7VarArr[0].a.remove(size);
                }
            }
            a2(is7VarArr[0]);
            e41 Q = m41.b0(this).Q(2131623990, 36, jh6.M0(2131747959, null));
            i31 i31Var = Q.e;
            Q.l = true;
            i31Var.pillStyle = true;
            i31Var.f();
            if (i31Var instanceof l31) {
                int themedColor = getThemedColor(jwb.wj);
                ((l31) i31Var).a.setColorFilter(new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, Color.red(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.green(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.blue(themedColor), 0.33333334f, 0.33333334f, 0.33333334f, 0.0f, 0.0f}));
            }
            Q.j();
        } else {
            gwb.x(null, 2131747960, m41.b0(this), null);
        }
        b2(true);
    }

    public final void n0(boolean z) {
        if (this.q0) {
            return;
        }
        if (z) {
            et7.o(this.currentAccount, this.r0);
        }
        int i = this.currentAccount;
        if (!li7.s1(i).a4.getBoolean("news_tr_answered", false)) {
            li7.s1(i).a4.edit().putBoolean("news_tr_answered", true).apply();
        }
        et7 e = et7.e(i);
        e.d = z;
        e.q(i);
        this.q0 = true;
        a2(this.b[0]);
        b2(true);
        if (z) {
            et7.k(this.currentAccount, new nr7(this, (byte) 0));
        } else {
            am.g3(new mr7(this, (byte) 3), 420L);
        }
        q0();
    }

    public final void n1() {
        jj5.U0(getParentActivity(), this, this.resourceProvider, null);
    }

    public final void o0(int i) {
        View m;
        float V0;
        float V02;
        float max;
        es7 es7Var = this.Y[i];
        hs7 hs7Var = this.b[i].g;
        if (es7Var != null && hs7Var != null && (m = hs7Var.g3.m(es7Var.e)) != null) {
            boolean z = es7Var.h;
            js7 js7Var = this.V;
            if (z) {
                float V03 = V0(m, -1.0f);
                float f = es7Var.i - (es7Var.j * V03);
                float f2 = es7Var.k;
                if (f2 >= 1.0f) {
                    max = 0.0f;
                } else {
                    max = Math.max(0.0f, Math.min(1.0f, (js7Var.a - f2) / (1.0f - f2)));
                }
                float f3 = es7Var.n;
                float f4 = 1.0f - max;
                V0 = f3 - (Math.max(0.0f, f3 - es7Var.l) * f4);
                float f5 = es7Var.o;
                float max2 = (Math.max(0.0f, es7Var.m - f5) * f4) + f5;
                if (f + V03 > max2) {
                    f = max2 - V03;
                }
                if (f >= V0) {
                    V0 = f;
                }
            } else {
                if (!es7Var.d) {
                    es7Var.b = Math.round(V02) - ((es7Var.f + es7Var.g) - (V0(m, js7Var.b) / 2.0f));
                    es7Var.d = true;
                }
                V0 = ((es7Var.f + es7Var.g) - (V0(m, -1.0f) / 2.0f)) + es7Var.b;
            }
            es7Var.a = V0;
            es7Var.c = true;
            hs7Var.g3.g1(es7Var.e, Math.round(V0) - hs7Var.getPaddingTop());
        }
    }

    public final void o1(uz5 uz5Var, ns7 ns7Var) {
        uz5Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = ns7Var.b;
            m41 b0 = m41.b0(this);
            ewb ewbVar = this.resourceProvider;
            mr7 mr7Var = new mr7(this, (byte) 7);
            wr7 wr7Var = new wr7(this, ns7Var, (byte) 3);
            int i2 = kj9.r1;
            if (parentActivity == null) {
                return;
            }
            TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
            byte[] bArr = tL_sponsoredMessage.random_id;
            tL_messages_reportSponsoredMessage.random_id = bArr;
            tL_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_reportSponsoredMessage, new t65(parentActivity, ewbVar, 0L, bArr, wr7Var, b0, mr7Var, i));
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.N) {
            if (z) {
                y0();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        iq5 iq5Var = this.parentLayout;
        if (iq5Var != null && ((ActionBarLayout) iq5Var).v()) {
            return;
        }
        W0();
    }

    @Override
    public final boolean onFragmentCreate() {
        String str;
        int i = 0;
        if (!super.onFragmentCreate()) {
            return false;
        }
        getNotificationCenter().b(this, ru7.Q);
        getNotificationCenter().b(this, 1);
        getNotificationCenter().b(this, ru7.R);
        getNotificationCenter().b(this, ru7.S);
        getNotificationCenter().b(this, ru7.r);
        boolean z = et7.e(this.currentAccount).c;
        this.f0 = z ? 1 : 0;
        if (!z || z) {
            hl4[] hl4VarArr = this.D0;
            if (hl4VarArr[z ? 1 : 0] == null) {
                is7 is7Var = this.b[z ? 1 : 0];
                if (!is7Var.A && !is7Var.B) {
                    int i2 = this.currentAccount;
                    Object obj = new Object();
                    zk7 a0 = zk7.a0(i2);
                    a0.a.b(new yb5(a0, z ? 1 : 0, new sr0(i2, obj, (byte) 3), (byte) 15));
                    hl4VarArr[z ? 1 : 0] = obj;
                }
            }
        }
        if (tt7.f(this.currentAccount)) {
            Utilities.e.b(new po3((byte) 21));
        }
        s1();
        int i3 = this.currentAccount;
        ConnectionsManager.getInstance(i3).sendRequest(new TL_feed.TL_feed_getSettings(), new nx0(i3, (byte) 3));
        while (true) {
            md4[] md4VarArr = this.Z;
            if (i >= md4VarArr.length) {
                break;
            }
            int i4 = this.currentAccount;
            if (i == 2) {
                str = "search";
            } else if (i == 1) {
                str = "added";
            } else {
                str = "feed";
            }
            md4VarArr[i] = new md4(i4, str);
            i++;
        }
        am.g3(this.a0, 100L);
        String i5 = nd4.i(this.currentAccount);
        if (i5 != null) {
            nd4.e.postRunnable(new vw2(i5, (byte) 1));
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        md4[] md4VarArr;
        is7[] is7VarArr;
        HashMap hashMap = this.A0;
        for (ls7 ls7Var : hashMap.values()) {
            getFileLoader().f(ls7Var.b);
        }
        hashMap.clear();
        W0();
        this.h = true;
        am.r(this.a0);
        wd4 wd4Var = this.b0;
        wd4Var.e &= wd4Var.d;
        wd4Var.b();
        for (md4 md4Var : this.Z) {
            md4Var.a.b(false);
            md4Var.a();
        }
        zxa zxaVar = this.V.c;
        if (zxaVar != null) {
            zxaVar.d();
        }
        for (js7 js7Var : this.W.values()) {
            zxa zxaVar2 = js7Var.c;
            if (zxaVar2 != null) {
                zxaVar2.d();
            }
        }
        for (js7 js7Var2 : this.X.values()) {
            zxa zxaVar3 = js7Var2.c;
            if (zxaVar3 != null) {
                zxaVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity != null) {
            launchActivity.g1.d.remove(this);
        }
        mr7 mr7Var = this.S;
        if (mr7Var != null) {
            am.r(mr7Var);
        }
        getNotificationCenter().n(this, ru7.Q);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, ru7.R);
        getNotificationCenter().n(this, ru7.S);
        getNotificationCenter().n(this, ru7.r);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (is7 is7Var : this.b) {
            ur7 ur7Var = is7Var.I;
            if (ur7Var != null) {
                am.r(ur7Var);
                is7Var.I.run();
            }
            is7Var.g = null;
            is7Var.h = null;
            is7Var.i = null;
            is7Var.j = null;
            is7Var.k = null;
            is7Var.l = null;
            is7Var.m = null;
            is7Var.n = null;
            is7Var.o = null;
            is7Var.p = null;
            is7Var.q = null;
        }
    }

    @Override
    public final void onResume() {
        rs1 rs1Var;
        super.onResume();
        iq5 iq5Var = this.parentLayout;
        if (iq5Var == null || !((ActionBarLayout) iq5Var).v()) {
            W0();
        }
        x0();
        if (this.d0 && (rs1Var = this.x) != null) {
            x1(rs1Var.getCurrentPosition());
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            s45 s45Var = this.a;
            if (s45Var != null) {
                s45Var.a(getThemedColor(jwb.d6));
            }
            nl3 nl3Var = this.E;
            if (nl3Var != null) {
                nl3Var.updateColors();
            }
            getThemedColor(jwb.n6);
            for (int i = 0; i < 2; i++) {
                is7 is7Var = this.b[i];
                int i2 = jwb.Hi;
                int themedColor = getThemedColor(i2);
                TextView textView = is7Var.n;
                if (textView != null) {
                    textView.setTextColor(themedColor);
                }
                ImageView imageView = is7Var.m;
                if (imageView != null) {
                    imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                }
                LinearLayout linearLayout = is7Var.l;
                if (linearLayout != null) {
                    int M = am.M(19.0f);
                    int themedColor2 = getThemedColor(jwb.Di);
                    int r1 = jwb.r1(0.18f, getThemedColor(i2));
                    linearLayout.setBackground(jwb.i0(M, M, M, M, themedColor2, r1, r1));
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            W0();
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
    public final void p(kbd kbdVar) {
        int i = kbdVar.a.f(8).d;
        if (this.P == i) {
            return;
        }
        this.P = i;
        b2(false);
    }

    public final void p0(int i, hl4 hl4Var) {
        if (!this.h) {
            is7 is7Var = this.b[i];
            is7Var.A = false;
            is7Var.B = true;
            uk7 uk7Var = (uk7) hl4Var.b;
            if (uk7Var != null && ((ArrayList) hl4Var.c) != null && is7Var.a.isEmpty() && !((ArrayList) hl4Var.c).isEmpty()) {
                ArrayList arrayList = (ArrayList) hl4Var.c;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    j0(is7Var, (ca7) obj, -1);
                }
                is7Var.G = uk7Var.d;
                is7Var.H = uk7Var.e;
                is7Var.t = true;
                hs7 hs7Var = is7Var.g;
                if (hs7Var != null) {
                    hs7Var.h3.O(false);
                    is7Var.g.post(new lr7(this, i, (byte) 4));
                }
                x1(i);
            } else if (!is7Var.t) {
                u1(i, false);
            } else if (is7Var.D) {
                x1(i);
            }
        }
    }

    public final void p1() {
        if (this.q0) {
            return;
        }
        this.p0 = true;
        HashSet hashSet = this.r0;
        hashSet.clear();
        HashSet g = et7.g(this.currentAccount);
        if (g == null) {
            g = et7.c(this.currentAccount);
        }
        hashSet.addAll(g);
        hashSet.remove(tt7.l(this.currentAccount));
        a2(this.b[0]);
        b2(true);
    }

    public final void q0() {
        is7[] is7VarArr;
        for (is7 is7Var : this.b) {
            if (is7Var.g != null) {
                for (int i = 0; i < is7Var.g.getChildCount(); i++) {
                    View childAt = is7Var.g.getChildAt(i);
                    if (childAt instanceof oc4) {
                        ((oc4) childAt).D(true);
                    }
                }
            }
        }
        Y1(0);
    }

    public final void q1(String str) {
        if (str.equals(tt7.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.r0;
        if (equals) {
            p3f.b(this, ed4.P, tt7.l(this.currentAccount), new HashSet(hashSet), null, new nr7(this, (byte) 7));
            return;
        }
        if (!hashSet.remove(str)) {
            hashSet.add(str);
        }
        a2(this.b[0]);
        b2(true);
    }

    public final void r1() {
        this.glassEngine.g();
    }

    public final void s0(qd4 qd4Var, boolean z, String str) {
        boolean z2;
        if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b0.a(qd4Var, z, z2);
        nd4.c(this.currentAccount, qd4Var, str);
    }

    public final void s1() {
        if (!this.h && !li7.s1(this.currentAccount).a4.getBoolean("news_src_archive_answered", false)) {
            li7 messagesController = getMessagesController();
            if (!messagesController.V1.get(1) && messagesController.W0(1).size() < 1000) {
                boolean z = messagesController.W1.get(1);
                boolean z2 = !z;
                if (!z || !messagesController.X1.get(1)) {
                    messagesController.d3(1, -1, 100, z2, null);
                }
            }
        }
    }

    public final void t0(ArrayList arrayList, ArrayList arrayList2) {
        getMessagesController().k4(arrayList, false);
        getMessagesController().d4(arrayList2, false);
        getMessagesStorage().o1(arrayList, arrayList2, true, true);
    }

    public final void t1() {
        if (!this.n && !this.h) {
            this.n = true;
            this.r = false;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new TL_feed.TL_feed_getInterestCategories(), new qr7(this, (byte) 0)), this.classGuid);
        }
    }

    public final void u0(int i) {
        this.B0[i] = -1;
        is7 is7Var = this.b[i];
        Iterator it = this.A0.entrySet().iterator();
        while (it.hasNext()) {
            ls7 ls7Var = (ls7) ((Map.Entry) it.next()).getValue();
            if (ls7Var.c == i) {
                ArrayList arrayList = is7Var.a;
                ca7 ca7Var = ls7Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        if (arrayList.get(i2) == ca7Var) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(ls7Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void u1(int i, boolean z) {
        TL_feed.TL_feed_getForYou tL_feed_getForYou;
        TL_feed.FeedPosition feedPosition;
        bs7 bs7Var;
        is7 is7Var = this.b[i];
        if (!this.h) {
            if (is7Var.s) {
                is7Var.w |= z;
            } else if (z || !is7Var.u) {
                if (i == 2) {
                    if (!TextUtils.isEmpty(this.R)) {
                        if (!z && (this.S != null || !is7Var.t)) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                String str = this.R;
                is7Var.x = z;
                is7Var.y = z;
                boolean z2 = true;
                if (z) {
                    is7Var.f.clear();
                    is7Var.E = false;
                    if (i == 0 || i == 1) {
                        is7Var.F = System.currentTimeMillis();
                        d2(i, true);
                    }
                } else if (!is7Var.t && (i == 0 || i == 1)) {
                    is7Var.F = System.currentTimeMillis();
                }
                if (z && (bs7Var = is7Var.i) != null) {
                    bs7Var.setRefreshing(true);
                }
                is7Var.s = true;
                is7Var.v = false;
                a2(is7Var);
                if (z) {
                    K1(i);
                }
                if (i != 0 && i != 2) {
                    TL_feed.TL_feed_getFeed tL_feed_getFeed = new TL_feed.TL_feed_getFeed();
                    tL_feed_getFeed.limit = 30;
                    if (z) {
                        feedPosition = null;
                    } else {
                        feedPosition = is7Var.G;
                    }
                    tL_feed_getFeed.offset_position = feedPosition;
                    tL_feed_getForYou = tL_feed_getFeed;
                } else {
                    TL_feed.TL_feed_getForYou tL_feed_getForYou2 = new TL_feed.TL_feed_getForYou();
                    tL_feed_getForYou2.limit = 30;
                    if (i == 2) {
                        tL_feed_getForYou2.query = str;
                    }
                    if (i != 0 || !z || !is7Var.z) {
                        z2 = false;
                    }
                    tL_feed_getForYou2.refresh = z2;
                    is7Var.z = false;
                    tL_feed_getForYou = tL_feed_getForYou2;
                }
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getForYou, new bg7(this, is7Var, i, str, z)), this.classGuid);
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final es7 v0(int i) {
        int S;
        hs7 hs7Var = this.b[i].g;
        if (hs7Var != null && hs7Var.getChildCount() != 0 && hs7Var.canScrollVertically(-1)) {
            float height = (hs7Var.getHeight() - hs7Var.getPaddingBottom()) / 2.0f;
            for (int i2 = 0; i2 < hs7Var.getChildCount(); i2++) {
                View childAt = hs7Var.getChildAt(i2);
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

    public final void v1(int i) {
        if (i == 0 || i == 1) {
            is7 is7Var = this.b[i];
            if (!is7Var.A && !is7Var.B && !this.h) {
                is7Var.A = true;
                hl4[] hl4VarArr = this.D0;
                hl4 hl4Var = hl4VarArr[i];
                hl4VarArr[i] = null;
                hl4 hl4Var2 = hl4Var;
                if (hl4Var == null) {
                    int i2 = this.currentAccount;
                    Object obj = new Object();
                    zk7 a0 = zk7.a0(i2);
                    a0.a.b(new yb5(a0, i, new sr0(i2, obj, (byte) 3), (byte) 15));
                    hl4Var2 = obj;
                }
                if (hl4Var2.a) {
                    p0(i, hl4Var2);
                } else {
                    hl4Var2.d = new yb5(this, i, hl4Var2, (byte) 18);
                }
            }
        }
    }

    @Override
    public final void w() {
        int i;
        if (this.O) {
            i = 2;
        } else {
            rs1 rs1Var = this.x;
            if (rs1Var != null) {
                i = rs1Var.getCurrentPosition();
            } else {
                i = -1;
            }
        }
        if (i >= 0) {
            is7[] is7VarArr = this.b;
            if (is7VarArr[i].g != null) {
                if (i == 1 && is7VarArr[1].E) {
                    A1(1);
                } else {
                    M1(i);
                }
            }
        }
    }

    public final void w0(int i, ca7 ca7Var) {
        String j;
        String str;
        boolean z;
        int i2;
        TLRPC.Message message;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        tt7 tt7Var = this.o0;
        if (i == 0 && ca7Var != null && tt7Var.k(ca7Var.k) == 2 && (j = tt7Var.j(ca7Var.k)) != null && !"?".equals(j)) {
            hdc hdcVar = getMessagesController().l4;
            String l = tt7.l(this.currentAccount);
            hdcVar.getClass();
            StringBuilder sb = new StringBuilder("opened ");
            String str2 = null;
            if (ca7Var == null) {
                str = null;
            } else {
                str = ca7.B0(ca7Var.k) + "_" + ca7Var.f1();
            }
            xz6.u(sb, str, " ", j, ">");
            sb.append(l);
            sb.append(" text=");
            if (ca7Var != null && ca7Var.k.translatedText != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append(" tlang=");
            if (ca7Var != null) {
                str2 = ca7Var.k.translatedToLanguage;
            }
            sb.append(str2);
            sb.append(" edit=");
            if (ca7Var == null) {
                i2 = 0;
            } else {
                i2 = ca7Var.k.edit_date;
            }
            sb.append(i2);
            Log.d("NEWSTR", sb.toString());
            if (ca7Var != null && ca7Var.k != null && !TextUtils.isEmpty(j) && !TextUtils.isEmpty(l) && !j.equals(l) && (tL_textWithEntities = (message = ca7Var.k).translatedText) != null && !TextUtils.isEmpty(tL_textWithEntities.text) && l.equals(message.translatedToLanguage)) {
                long B0 = ca7.B0(ca7Var.k);
                ?? obj = new Object();
                obj.a = message.edit_date;
                obj.b = j;
                obj.c = l;
                obj.d = message.translatedText;
                synchronized (hdcVar.w) {
                    hdcVar.w.put(B0 + "_" + message.id, obj);
                }
                Log.d("NEWSTR", "premium=" + hdcVar.getUserConfig().p() + " chatTr=" + hdcVar.r() + " avail=" + hdcVar.v(B0) + " hasSetting=" + hdcVar.a.indexOfKey(B0) + " hidden=" + hdcVar.z(B0) + " restricted=" + hdcVar.w(j) + " chatTo=" + hdcVar.m(B0));
                if (hdcVar.getUserConfig().p() && hdcVar.r() && hdcVar.v(B0) && hdcVar.a.indexOfKey(B0) < 0 && !hdcVar.z(B0) && !hdcVar.w(j)) {
                    synchronized (hdcVar) {
                        hdcVar.b.add(Long.valueOf(B0));
                        hdcVar.e.put(Long.valueOf(B0), j);
                        if (!l.equals(hdcVar.m(B0))) {
                            hdcVar.d.put(Long.valueOf(B0), l);
                        }
                        hdcVar.a.put(B0, Boolean.TRUE);
                    }
                    hdcVar.I();
                    ArrayList arrayList = (ArrayList) hdcVar.n.U.f(B0);
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj2 = arrayList.get(i3);
                            i3++;
                            ca7 ca7Var2 = (ca7) obj2;
                            if (ca7Var2 != null && hdcVar.a(ca7Var2.k) && ca7Var2.i6(false)) {
                                ru7.f(hdcVar.currentAccount).k(2, 0);
                            }
                        }
                    }
                    ru7.f(hdcVar.currentAccount).k(134, Long.valueOf(B0), Boolean.TRUE);
                }
            }
        }
    }

    public final void w1(is7 is7Var) {
        hs7 hs7Var;
        int i;
        int i2;
        if (!this.h && (hs7Var = is7Var.g) != null) {
            int K0 = hs7Var.g3.K0();
            int M0 = is7Var.g.g3.M0();
            if (K0 >= 0) {
                TLRPC.Message message = null;
                while (K0 <= M0) {
                    ggc G = is7Var.g.h3.G(K0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof ca7) {
                            TLRPC.Message message2 = ((ca7) obj).k;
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
                    if (Z0(feedPosition, is7Var.H)) {
                        is7Var.H = feedPosition;
                        zk7 messagesStorage = getMessagesStorage();
                        messagesStorage.a.b(new fi7(messagesStorage, is7Var.G, is7Var.H, (byte) 5));
                        d2(1, true);
                        ur7 ur7Var = is7Var.I;
                        if (ur7Var != null) {
                            am.r(ur7Var);
                        }
                        ur7 ur7Var2 = new ur7(this, is7Var, (byte) 1);
                        is7Var.I = ur7Var2;
                        am.g3(ur7Var2, 500L);
                    }
                }
            }
        }
    }

    public final void x0() {
        is7[] is7VarArr;
        int i = this.w;
        int i2 = uma.R0;
        if (i != i2) {
            this.w = i2;
            for (is7 is7Var : this.b) {
                hs7 hs7Var = is7Var.g;
                if (hs7Var != null) {
                    hs7Var.getRecycledViewPool().a();
                    for (int i3 = 0; i3 < is7Var.g.getChildCount(); i3++) {
                        View childAt = is7Var.g.getChildAt(i3);
                        if (childAt instanceof oc4) {
                            oc4 oc4Var = (oc4) childAt;
                            if (oc4Var.F0 != uma.R0) {
                                ca7 ca7Var = oc4Var.Q;
                                if (ca7Var != null) {
                                    oc4Var.x(ca7Var, oc4Var.R);
                                } else {
                                    oc4Var.a();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void x1(int i) {
        TL_feed.TL_feed_getFeed tL_feed_getFeed;
        if (!this.h) {
            if (i == 0 || i == 1) {
                is7[] is7VarArr = this.b;
                is7 is7Var = is7VarArr[i];
                if (!is7Var.B) {
                    is7Var.D = true;
                } else if (!T0(is7Var)) {
                    is7Var.D = false;
                    is7Var.F = System.currentTimeMillis();
                } else if (!is7Var.s && !is7Var.C) {
                    long currentTimeMillis = System.currentTimeMillis();
                    if (i == 0) {
                        long j = is7Var.F;
                        if (j != 0 && currentTimeMillis >= j && currentTimeMillis - j < 600000) {
                            is7Var.D = false;
                            return;
                        }
                    }
                    is7Var.D = false;
                    is7Var.F = currentTimeMillis;
                    if (!this.h) {
                        if (i == 0 || i == 1) {
                            is7 is7Var2 = is7VarArr[i];
                            if (!is7Var2.C && !is7Var2.s) {
                                is7Var2.C = true;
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
                                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getFeed, new wg7(this, is7Var2, i)), this.classGuid);
                            }
                        }
                    }
                } else {
                    is7Var.D = false;
                }
            }
        }
    }

    public final void y0() {
        nl3 nl3Var = this.E;
        if (nl3Var != null && this.N) {
            nl3Var.post(new qa7(nl3Var, (byte) 15));
            this.E.r.getText().clear();
            am.w1(this.E.r);
            this.E.r.clearFocus();
            this.E.setCloseButtonVisible(false);
            S1(false);
        }
    }

    public final void y1() {
        if (!this.h) {
            z1();
            js7 js7Var = this.V;
            if (!js7Var.b()) {
                Iterator it = this.W.values().iterator();
                boolean z = false;
                while (it.hasNext()) {
                    js7 js7Var2 = (js7) it.next();
                    if (js7Var2.b()) {
                        z = true;
                    } else if (js7Var2.b == js7Var.b) {
                        it.remove();
                    }
                }
                for (js7 js7Var3 : this.X.values()) {
                    z |= js7Var3.b();
                }
                if (!z) {
                    Arrays.fill(this.Y, (Object) null);
                    is7[] is7VarArr = this.b;
                    for (is7 is7Var : is7VarArr) {
                        hs7 hs7Var = is7Var.g;
                        if (zr8.A(hs7Var)) {
                            int i = hs7.G3;
                            hs7Var.S1();
                        }
                    }
                    for (int i2 = 0; i2 < is7VarArr.length; i2++) {
                        F1(i2);
                        D1(i2);
                    }
                }
            }
        }
    }

    public final void z0(String str) {
        if (am.g(str)) {
            m41.b0(this).i(jh6.M0(2131743766, null)).j();
        }
    }

    public final void z1() {
        int i = 0;
        while (true) {
            is7[] is7VarArr = this.b;
            if (i < is7VarArr.length) {
                hs7 hs7Var = is7VarArr[i].g;
                if (hs7Var != null) {
                    for (int i2 = 0; i2 < hs7Var.getChildCount(); i2++) {
                        View childAt = hs7Var.getChildAt(i2);
                        if (childAt instanceof oc4) {
                            ((oc4) childAt).B();
                        } else if (childAt instanceof yb4) {
                            ((yb4) childAt).p();
                        }
                    }
                    o0(i);
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void x() {
    }
}
