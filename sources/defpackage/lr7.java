package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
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
public final class lr7 extends e implements pn6, nt7, q9d {
    public static final hd4 E0 = new hd4(null, 0, null);
    public final HashMap A0;
    public final int[] B0;
    public tb C0;
    public jm0 D0;
    public el3 E;
    public float F;
    public ValueAnimator G;
    public int H;
    public yx8 I;
    public b61 J;
    public Boolean K;
    public ar7 L;
    public usa M;
    public boolean N;
    public boolean O;
    public int P;
    public int Q;
    public String R;
    public lq7 S;
    public tsa T;
    public boolean U;
    public final ir7 V;
    public final HashMap W;
    public final HashMap X;
    public final dr7[] Y;
    public final fd4[] Z;
    public h35 a;
    public final lq7 a0;
    public final hr7[] b;
    public final pd4 b0;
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
    public final ts7 o0;
    public boolean p0;
    public boolean q0;
    public boolean r;
    public final HashSet r0;
    public boolean s;
    public final nr7[] s0;
    public u89 t0;
    public u89 u0;
    public int v0;
    public int w;
    public boolean w0;
    public is1 x;
    public boolean x0;
    public yq7 y;
    public int y0;
    public ok5 z0;

    public lr7() {
        super(null);
        float f;
        this.b = new hr7[]{new hr7(), new hr7(), new hr7()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.w = tla.R0;
        this.R = "";
        boolean z = kh7.e1().getBoolean("news_expanded", false);
        this.U = z;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.V = new ir7(this, f, f);
        this.W = new HashMap();
        this.X = new HashMap();
        this.Y = new dr7[3];
        this.Z = new fd4[3];
        this.a0 = new lq7(this, (byte) 7);
        this.b0 = new pd4(new zt3((byte) 23), new ad4(gd4.i(this.currentAccount), (byte) 0));
        this.e0 = -1;
        this.j0 = new HashSet();
        this.k0 = new HashSet();
        this.l0 = 1;
        this.o0 = new ts7(this.currentAccount, new mq7(this, (byte) 4));
        this.r0 = new HashSet();
        this.s0 = new nr7[2];
        this.v0 = -1;
        this.y0 = -1;
        this.A0 = new HashMap();
        this.B0 = new int[]{-1, -1, -1};
    }

    public static String A1(TLRPC.Message message) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(e97.B0(message));
        sb.append(":");
        if (message.grouped_id != 0) {
            valueOf = "g" + message.grouped_id;
        } else {
            valueOf = Integer.valueOf(message.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static boolean O0(hr7 hr7Var) {
        ArrayList arrayList = hr7Var.a;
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

    public static boolean P0(hr7 hr7Var) {
        ArrayList arrayList = hr7Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof e97) {
                return true;
            }
        }
        return false;
    }

    public static ArrayList Q1(int i) {
        String lowerCase;
        String l = ts7.l(i);
        ArrayList arrayList = new ArrayList();
        ArrayList o = ncc.o(l);
        int size = o.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = o.get(i2);
            i2++;
            String i3 = ts7.i(((fcc) obj).a);
            if (!i3.isEmpty() && !i3.equals(l) && !arrayList.contains(i3)) {
                arrayList.add(i3);
            }
        }
        String language = Locale.getDefault().getLanguage();
        if (TextUtils.isEmpty(language)) {
            lowerCase = "en";
        } else {
            lowerCase = language.toLowerCase();
        }
        if (!lowerCase.equals(l) && !arrayList.contains(lowerCase)) {
            arrayList.add(0, lowerCase);
        }
        return arrayList;
    }

    public static float R0(View view, float f) {
        int height;
        if (view instanceof ic4) {
            ic4 ic4Var = (ic4) view;
            if (f < 0.0f) {
                f = ic4Var.getProgress();
            }
            height = pl.W1(Math.max(0.0f, Math.min(1.0f, f)), ic4Var.g0, ic4Var.h0);
        } else if (view instanceof rb4) {
            rb4 rb4Var = (rb4) view;
            if (f < 0.0f) {
                f = rb4Var.getProgress();
            }
            int i = rb4Var.S.p;
            int i2 = rb4Var.T.p;
            return (1.0f - rb4Var.g0) * pl.W1(Math.max(0.0f, Math.min(1.0f, f)), i, i2);
        } else {
            height = view.getHeight();
        }
        return height;
    }

    public static void S1(hr7 hr7Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = hr7Var.a;
            HashSet hashSet = hr7Var.b;
            if (i < arrayList.size()) {
                if ((arrayList.get(i) instanceof e97) && (i2 = i2 + 1) > 300) {
                    int i3 = i - 1;
                    e97 e97Var = (e97) arrayList.remove(i);
                    ArrayList arrayList2 = (ArrayList) hr7Var.c.remove(e97Var);
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            e97 e97Var2 = (e97) obj;
                            if (e97Var2 != null && e97Var2.k != null) {
                                hashSet.remove(e97.B0(e97Var2.k) + ":" + e97Var2.k.id);
                            }
                        }
                    } else if (e97Var.k != null) {
                        hashSet.remove(e97.B0(e97Var.k) + ":" + e97Var.k.id);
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

    public static hvb a0(lr7 lr7Var) {
        return lr7Var.resourceProvider;
    }

    public static hvb b0(lr7 lr7Var) {
        return lr7Var.resourceProvider;
    }

    public static void h0(vc4 vc4Var, int i, HashSet hashSet) {
        ArrayList arrayList = vc4Var.i;
        String l = ts7.l(i);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(l);
        ArrayList Q1 = Q1(i);
        int size = Q1.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = Q1.get(i3);
            i3++;
            String str = (String) obj;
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
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            String str3 = (String) obj2;
            String G0 = dbc.G0(str3);
            if (G0 == null) {
                G0 = str3;
            }
            arrayList.add(new tc4(G0, str3, null));
            if (str3.equals(l) || hashSet.contains(str3)) {
                vc4Var.j.add(str3);
            }
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ag6.M0(2131747939, null).concat(" ￼"));
        no2 no2Var = new no2(2131232457, 2);
        no2Var.c(pl.M(12.0f));
        spannableStringBuilder.setSpan(no2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        arrayList.add(new tc4(spannableStringBuilder, "more", null));
    }

    public static void j0(ViewGroup viewGroup, boolean z) {
        float f;
        ob7 ob7Var;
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
        ViewPropertyAnimator interpolator = animate.alpha(f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(j63.h);
        if (z) {
            ob7Var = null;
        } else {
            ob7Var = new ob7(viewGroup, (byte) 11);
        }
        interpolator.withEndAction(ob7Var).start();
    }

    public static void o0(hr7 hr7Var, List list, hd4 hd4Var) {
        HashMap hashMap = hr7Var.d;
        if (hd4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(A1(message))) {
                    hashMap.put(A1(message), hd4Var);
                }
            }
        }
    }

    public static TLRPC.Message u1(ArrayList arrayList) {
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

    public static String w1(int i, e97 e97Var) {
        return i + "_" + e97.B0(e97Var.k) + "_" + e97Var.f1();
    }

    public final void A0(Context context, int i) {
        hr7 hr7Var = this.b[i];
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        jr7 jr7Var = new jr7(context);
        jm0 jm0Var = this.D0;
        if (jm0Var == null) {
            h35 h35Var = new h35();
            this.a = h35Var;
            h35Var.a(getThemedColor(lvb.d6));
            jm0 jm0Var2 = new jm0(h35Var, h35Var, h35Var);
            this.D0 = jm0Var2;
            jm0Var = jm0Var2;
        }
        hm0 c = jm0Var.c(jr7Var, new am0(lvb.d6, this.resourceProvider), false);
        c.r(pl.M(8.0f));
        c.s(pl.M(22.0f));
        jr7Var.setBackground(c);
        jr7Var.setPadding(pl.M(11.0f), pl.M(11.0f), pl.M(11.0f), pl.M(11.0f));
        x6f.b(jr7Var, 0.02f, 1.2f);
        int i2 = lvb.Ji;
        int themedColor = getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(pl.M(14.0f), 0, pl.M(16.0f), 0);
        linearLayout.setDuplicateParentStateEnabled(true);
        int M = pl.M(19.0f);
        int themedColor2 = getThemedColor(lvb.Fi);
        int p1 = lvb.p1(0.18f, getThemedColor(i2));
        linearLayout.setBackground(lvb.i0(M, M, M, M, themedColor2, p1, p1));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232454);
        imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
        linearLayout.addView(imageView, j0f.r(16, 16, 16));
        TextView textView = new TextView(context);
        textView.setTextSize(14.0f);
        textView.setTypeface(pl.o());
        textView.setSingleLine(true);
        textView.setTextColor(themedColor);
        textView.setText(ag6.M0(2131747974, null));
        linearLayout.addView(textView, j0f.t(-2, -2, 16, 5, 0, 0, 0));
        jr7Var.addView(linearLayout, j0f.e(-2, -1, 17));
        jr7Var.setOnClickListener(new w0(this, i, (byte) 14));
        jr7Var.setVisibility(8);
        jr7Var.setAlpha(0.0f);
        frameLayout.addView(jr7Var, j0f.e(-2, -1, 17));
        hr7Var.j = frameLayout;
        hr7Var.k = jr7Var;
        hr7Var.l = linearLayout;
        hr7Var.m = imageView;
        hr7Var.n = textView;
        hr7Var.o = Boolean.FALSE;
    }

    @Override
    public final k35 B() {
        return getBaseSimpleGlass().f();
    }

    public final void B0(String str) {
        int i;
        HashSet f = es7.f(this.currentAccount);
        if (f == null) {
            f = new HashSet();
        }
        if (f.add(str)) {
            es7.m(this.currentAccount, f);
            es7.i(this.currentAccount, null);
        }
        n0();
        boolean[] zArr = new boolean[1];
        String F0 = dbc.F0(str, zArr, null);
        if (zArr[0]) {
            i = 2131754349;
        } else {
            i = 2131754348;
        }
        c41.b0(this).K(2131624104, dbc.z0(pl.U2(ag6.a0(null, null, i, F0))), ag6.M0(2131745167, null), new lq7(this, (byte) 14)).j();
    }

    public final void B1(jd4 jd4Var) {
        this.b0.b();
        String i = gd4.i(this.currentAccount);
        if (i != null) {
            gd4.e.postRunnable(new zc4(i, jd4Var, (byte) 0));
        }
    }

    public final String C0(int i, e97 e97Var) {
        String j;
        if (i == 0 && e97Var != null && ts7.f(this.currentAccount)) {
            TLRPC.Message message = e97Var.k;
            ts7 ts7Var = this.o0;
            if (ts7Var.k(message) != 0 && (j = ts7Var.j(e97Var.k)) != null && !"?".equals(j) && dbc.F0(j, null, null) != null) {
                return j;
            }
        }
        return null;
    }

    public final void C1(int i) {
        nr7 g0 = g0(i);
        if (g0 != null && !this.h) {
            int i2 = this.classGuid;
            kq7 kq7Var = new kq7(this, i, (byte) 1);
            if (!g0.g && !g0.h && g0.c.isEmpty()) {
                g0.g = true;
                TL_feed.TL_feed_getSponsoredMessages tL_feed_getSponsoredMessages = new TL_feed.TL_feed_getSponsoredMessages();
                tL_feed_getSponsoredMessages.for_you = g0.b;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(g0.a);
                int sendRequestTyped = connectionsManager.sendRequestTyped(tL_feed_getSponsoredMessages, new qc((byte) 0), new xe7(g0, kq7Var, (byte) 3));
                if (i2 != 0) {
                    connectionsManager.bindRequestToGuid(sendRequestTyped, i2);
                }
            }
        }
    }

    public final jd4 D0(int i, e97 e97Var, String str, String str2) {
        long j;
        int f1;
        String str3;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-e97.B0(e97Var.k)));
        long B0 = e97.B0(e97Var.k);
        if (M0 != null && !M0.min) {
            j = M0.access_hash;
        } else {
            j = 0;
        }
        hr7[] hr7VarArr = this.b;
        Integer num = (Integer) hr7VarArr[i].e.get(A1(e97Var.k));
        if (num != null) {
            f1 = num.intValue();
        } else {
            f1 = e97Var.f1();
        }
        if (i == 2) {
            str3 = "search";
        } else if (i == 1) {
            str3 = "added";
        } else {
            str3 = "feed";
        }
        return new jd4(B0, j, f1, str, str2, str3, (hd4) hr7VarArr[i].d.get(A1(e97Var.k)), gd4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final void D1(int i) {
        TLRPC.Message message;
        if (i != 0 && i != 1) {
            return;
        }
        hr7 hr7Var = this.b[i];
        ak7 messagesStorage = getMessagesStorage();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = hr7Var.a;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            if (obj instanceof e97) {
                i2++;
                if (i2 > 300) {
                    break;
                }
                e97 e97Var = (e97) obj;
                ArrayList arrayList3 = (ArrayList) hr7Var.c.get(e97Var);
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    int size2 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList3.get(i4);
                        i4++;
                        e97 e97Var2 = (e97) obj2;
                        if (e97Var2 != null && (message = e97Var2.k) != null) {
                            arrayList.add(message);
                        }
                    }
                } else {
                    TLRPC.Message message2 = e97Var.k;
                    if (message2 != null) {
                        arrayList.add(message2);
                    }
                }
            }
        }
        TL_feed.FeedPosition feedPosition = hr7Var.G;
        TL_feed.FeedPosition feedPosition2 = hr7Var.H;
        messagesStorage.getClass();
        messagesStorage.a.b(new zb7(messagesStorage, i, new ArrayList(arrayList), feedPosition, feedPosition2, (byte) 23));
    }

    public final LinearLayout E0(int i, Runnable runnable, Runnable runnable2) {
        boolean z;
        int i2;
        int i3;
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(pl.M(220.0f));
        linearLayout.setMinimumHeight(pl.M(64.0f));
        int themedColor = getThemedColor(lvb.F8);
        int themedColor2 = getThemedColor(lvb.E8);
        int themedColor3 = getThemedColor(lvb.I5);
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
            linearLayout2.addView(imageView, j0f.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            if (z) {
                i3 = 2131747979;
            } else {
                i3 = 2131747972;
            }
            textView.setText(ag6.M0(i3, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, j0f.t(-2, -2, 1, 0, 3, 0, 0));
            float M = pl.M(i);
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
            linearLayout2.setOnClickListener(new ey2(z, runnable, runnable2, (byte) 2));
            linearLayout.addView(linearLayout2, j0f.l(1.0f, 0, -1));
        }
        return linearLayout;
    }

    public final void E1(int i) {
        hr7 hr7Var;
        gr7 gr7Var;
        if (i >= 0) {
            hr7[] hr7VarArr = this.b;
            if (i < hr7VarArr.length && (gr7Var = (hr7Var = hr7VarArr[i]).g) != null) {
                if (gr7Var.f3.K0() < 2) {
                    hr7Var.g.C0(0);
                    return;
                }
                this.Y[i] = null;
                p07 p07Var = hr7Var.h;
                if (p07Var == null) {
                    gr7 gr7Var2 = hr7Var.g;
                    p07Var = new p07(gr7Var2, gr7Var2.f3);
                    hr7Var.h = p07Var;
                    p07Var.n = new iq7(this);
                    p07Var.r = new fy3(this, (byte) 1);
                }
                p07Var.o(1);
                hr7Var.h.n(0, 0, false, false);
            }
        }
    }

    public final int F0(int i) {
        hr7 hr7Var = this.b[i];
        gr7 gr7Var = hr7Var.g;
        int i2 = -1;
        if (gr7Var != null && gr7Var.getChildCount() != 0) {
            int round = Math.round(L0(i));
            for (int i3 = 0; i3 < hr7Var.g.getChildCount(); i3++) {
                View childAt = hr7Var.g.getChildAt(i3);
                hr7Var.g.getClass();
                int S = RecyclerView.S(childAt);
                if (S >= 0 && childAt.getBottom() > pl.M(1.0f) + round && (i2 < 0 || S < i2)) {
                    i2 = S;
                }
            }
        }
        return i2;
    }

    public final void F1(String str) {
        boolean z;
        if (!str.equals(this.R)) {
            this.R = str;
            hr7[] hr7VarArr = this.b;
            hr7 hr7Var = hr7VarArr[2];
            lq7 lq7Var = this.S;
            if (lq7Var != null) {
                pl.r(lq7Var);
            }
            this.S = null;
            hr7Var.a.clear();
            hr7Var.b.clear();
            hr7Var.c.clear();
            hr7Var.d.clear();
            r0(2);
            hr7Var.e.clear();
            hr7Var.p = null;
            hr7Var.t = false;
            hr7Var.v = false;
            hr7Var.u = false;
            hr7Var.w = false;
            T1(hr7Var);
            if (this.N && !TextUtils.isEmpty(this.R)) {
                z = true;
            } else {
                z = false;
            }
            if (this.O != z) {
                this.O = z;
                gr7 gr7Var = hr7VarArr[2].g;
                j0(this.x, !z);
                j0(gr7Var, z);
                if (z) {
                    gr7Var.z0(0);
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
                duration.addUpdateListener(new nq7(this, (byte) 1));
                duration.start();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            lq7 lq7Var2 = new lq7(this, (byte) 1);
            this.S = lq7Var2;
            pl.f3(lq7Var2, 500L);
        }
    }

    @Override
    public final void G() {
        u0();
        is1 is1Var = this.x;
        if (is1Var != null) {
            p1(is1Var.getCurrentPosition());
        }
    }

    public final void G0() {
        boolean z;
        if (kh7.s1(this.currentAccount).a4.getBoolean("news_pinch_done", false)) {
            return;
        }
        kh7.s1(this.currentAccount).a4.edit().putBoolean("news_pinch_done", true).apply();
        this.w0 = true;
        if (this.V.b > 0.5f) {
            z = true;
        } else {
            z = false;
        }
        this.x0 = z;
        hr7[] hr7VarArr = this.b;
        T1(hr7VarArr[0]);
        T1(hr7VarArr[1]);
    }

    public final float G1(int i) {
        gr7 gr7Var;
        View m;
        int M = pl.M(48.0f);
        if (i < 0 || i >= 2 || (gr7Var = this.b[i].g) == null || gr7Var.getChildCount() == 0) {
            return 0.0f;
        }
        if (gr7Var.f3.K0() > 0 || (m = gr7Var.f3.m(0)) == null || (gr7Var.W1 && m.getTranslationY() == 0.0f)) {
            return M;
        }
        return Math.max(0.0f, Math.min(M, gr7Var.getPaddingTop() - m.getY()));
    }

    public final int H0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lr7.H0():int");
    }

    public final void H1(int i, e97 e97Var, boolean z) {
        String str;
        if (z) {
            str = "feed.likePost";
        } else {
            str = "feed.dislikePost";
        }
        B1(D0(i, e97Var, str, null));
        if (z) {
            zt2.u(null, 2131747978, c41.b0(this), 2131624109, 36);
            return;
        }
        es7.k(this.currentAccount, -e97.B0(e97Var.k), new mq7(this, (byte) 5), true);
        hr7 hr7Var = this.b[i];
        if (hr7Var.a.remove(e97Var)) {
            hr7Var.c.remove(e97Var);
            T1(hr7Var);
        }
        zt2.u(null, 2131747971, c41.b0(this), 2131624108, 36);
    }

    public final void I0(int i, e97 e97Var, ArrayList arrayList) {
        String sb;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-e97.B0(e97Var.k)));
        if (TextUtils.isEmpty(ne2.K(M0, false))) {
            sb = null;
        } else {
            String K = ne2.K(getMessagesController().M0(Long.valueOf(-e97.B0(e97Var.k))), false);
            String k = a10.k(new StringBuilder("https://"), getMessagesController().P2, "/");
            if (!TextUtils.isEmpty(K)) {
                StringBuilder p = xq8.p(k, K, "/");
                p.append(e97Var.f1());
                sb = p.toString();
            } else {
                StringBuilder l = a10.l(k, "c/");
                l.append(-e97.B0(e97Var.k));
                l.append("/");
                l.append(e97Var.f1());
                sb = l.toString();
            }
        }
        fla flaVar = new fla(getParentActivity(), arrayList, null, ne2.V(M0), sb, false, this.resourceProvider);
        flaVar.j2 = new xp(this, i, e97Var, (byte) 10);
        showDialog(flaVar);
    }

    public final void I1(boolean z, boolean z2) {
        hr7[] hr7VarArr;
        float f;
        if (this.U != z) {
            this.U = z;
            Arrays.fill(this.B0, -1);
            V1(true);
            kh7.e1().edit().putBoolean("news_expanded", z).apply();
            N0();
            int i = 0;
            while (true) {
                hr7VarArr = this.b;
                if (i >= hr7VarArr.length) {
                    break;
                }
                dr7[] dr7VarArr = this.Y;
                if (!z2) {
                    dr7VarArr[i] = s0(i);
                } else {
                    dr7 dr7Var = dr7VarArr[i];
                    if (dr7Var != null) {
                        dr7Var.d = false;
                    }
                }
                i++;
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            for (ir7 ir7Var : this.W.values()) {
                ir7Var.a(f);
            }
            this.V.a(f);
            if (!kh7.s1(this.currentAccount).a4.getBoolean("news_pinch_done", false) && !this.w0) {
                for (int i2 = 0; i2 < 2; i2++) {
                    T1(hr7VarArr[i2]);
                }
            }
        }
    }

    public final int J0() {
        int i;
        nsa nsaVar = this.simpleActionBar;
        if (nsaVar == null) {
            return a.getCurrentActionBarHeight();
        }
        if (nsaVar.getOccupyStatusBar()) {
            i = pl.m;
        } else {
            i = 0;
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + i;
    }

    public final void J1(boolean z) {
        if (getParentLayout() != null) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof qn6) {
                    ((qn6) eVar).F.a(z, true);
                }
            }
        }
    }

    public final int K0(int i) {
        int i2;
        int i3 = this.H;
        if (H0() != 0) {
            i2 = 60;
        } else {
            i2 = 0;
        }
        int M = pl.M(i2 + 72) + i3;
        if (i == 2) {
            return Math.max(M, this.P);
        }
        return M;
    }

    public final void K1(boolean z) {
        float f;
        if (this.N == z) {
            return;
        }
        this.N = z;
        if (!z) {
            F1("");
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
        ofFloat.addUpdateListener(new nq7(this, (byte) 0));
        this.G.setDuration(350L);
        this.G.setInterpolator(j63.h);
        this.G.start();
        W1(0, true);
        W1(1, true);
        U1(true);
    }

    public final float L0(int i) {
        float G1 = G1(i);
        int J0 = J0() - pl.M(9.0f);
        return Math.max(J0(), ((pl.M(48.0f) + J0) - pl.M(4.0f)) - G1);
    }

    public final void L1(rb4 rb4Var) {
        int i;
        boolean z;
        final mr7 ad = rb4Var.getAd();
        if (ad != null) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = ad.b;
            String str = ad.f;
            if (this.fragmentView != null) {
                final ny5 L = ny5.L(this, rb4Var);
                ny5 M = L.M();
                b8 b8Var = null;
                M.b(2131232065, ag6.M0(2131753741, null), new oo1(L, (byte) 0), false);
                M.k();
                if (!TextUtils.isEmpty(str)) {
                    String str2 = "";
                    if (str != null) {
                        try {
                            Uri parse = Uri.parse(str);
                            if (parse.getHost() != null) {
                                str = l11.x(parse, null, null, l11.a(parse.getHost()), null);
                            }
                        } catch (Exception unused) {
                        }
                        str2 = str.replaceFirst("(?i)^https?://", "");
                    }
                    M.b(2131232212, str2, new Runnable(this) {
                        public final lr7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            mr7 mr7Var = ad;
                            ny5 ny5Var = L;
                            lr7 lr7Var = this.b;
                            switch (b) {
                                case 0:
                                    ny5Var.v();
                                    lr7Var.t1(mr7Var);
                                    return;
                                default:
                                    lr7Var.h1(ny5Var, mr7Var);
                                    return;
                            }
                        }
                    }, false);
                    View C = M.C();
                    if (C instanceof b8) {
                        b8 b8Var2 = (b8) C;
                        b8Var2.setMultiline(false);
                        om textView = b8Var2.getTextView();
                        textView.setMaxWidth(pl.M(260.0f));
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                    }
                    if (C != null) {
                        C.setOnLongClickListener(new v0(this, ad, (byte) 3));
                    }
                }
                String str3 = ad.g;
                if (str3 != null) {
                    M.b(2131232096, str3, new uq7(this, ad, (byte) 0), false);
                }
                String str4 = ad.h;
                if (str4 != null) {
                    M.b(2131232193, str4, new uq7(this, ad, (byte) 1), false);
                }
                L.b(2131232096, ag6.M0(2131744846, null), new a20(L, M, (byte) 6), false);
                L.k();
                L.b(2131232111, ag6.M0(2131751724, null), new uq7(this, ad, (byte) 2), false);
                L.b(2131232193, ag6.M0(2131754939, null), new lq7(this, (byte) 6), false);
                if (tL_sponsoredMessage.can_report) {
                    L.b(2131232076, ag6.M0(2131745902, null), new Runnable(this) {
                        public final lr7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            mr7 mr7Var = ad;
                            ny5 ny5Var = L;
                            lr7 lr7Var = this.b;
                            switch (b) {
                                case 0:
                                    ny5Var.v();
                                    lr7Var.t1(mr7Var);
                                    return;
                                default:
                                    lr7Var.h1(ny5Var, mr7Var);
                                    return;
                            }
                        }
                    }, false);
                }
                LinearLayout linearLayout = M.H;
                if (linearLayout != null) {
                    b8 b8Var3 = null;
                    for (int i2 = 0; i2 < linearLayout.getChildCount(); i2++) {
                        if (linearLayout.getChildAt(i2) instanceof b8) {
                            if (b8Var == null) {
                                b8Var = (b8) linearLayout.getChildAt(i2);
                            }
                            b8Var3 = (b8) linearLayout.getChildAt(i2);
                        }
                    }
                    if (b8Var != null) {
                        if (b8Var == b8Var3) {
                            z = true;
                        } else {
                            z = false;
                        }
                        b8Var.m(12, true, z);
                    }
                    if (b8Var3 != null && b8Var3 != b8Var) {
                        b8Var3.m(12, false, true);
                    }
                }
                int M2 = pl.M(48.0f);
                if (tL_sponsoredMessage.can_report) {
                    i = 4;
                } else {
                    i = 3;
                }
                int M3 = pl.M(16.0f) + pl.M(8.0f) + (M2 * i);
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                int J0 = J0() + iArr[1];
                int M4 = pl.M(72.0f) + ((this.fragmentView.getRootView().getHeight() - iArr[1]) - this.fragmentView.getHeight()) + this.H;
                int width = rb4Var.getWidth();
                float f = width;
                float x = wx6.x((((this.fragmentView.getRootView().getHeight() - J0) - M4) - M3) - pl.M(16.0f), rb4Var.getHeight(), (width - pl.M(16.0f)) / f, 0.3f);
                float M5 = pl.M(22.0f) / x;
                N0();
                L.Z(new er7(M5, x, getThemedColor(lvb.d6)));
                L.x = true;
                L.y = true;
                L.C = 0.5f;
                L.l = (int) M5;
                L.k = 0;
                L.u = true;
                L.v = true;
                L.R = true;
                L.a0 = x;
                L.Z = true;
                L.V = J0;
                L.W = M4;
                L.n0 = true;
                L.f0 = true;
                L.S = (byte) 3;
                L.d0(((1.0f - x) * f) / 2.0f, 0.0f);
                L.c0();
            }
        }
    }

    public final int M0() {
        int i;
        nsa nsaVar = this.simpleActionBar;
        if (nsaVar != null && nsaVar.getOccupyStatusBar()) {
            i = pl.m;
        } else {
            i = 0;
        }
        return ((a.getCurrentActionBarHeight() - pl.M(48.0f)) / 2) + i;
    }

    public final void M1() {
        nsa nsaVar;
        View backButton;
        int i;
        gr7 gr7Var;
        if (!this.h && (this.fragmentView instanceof FrameLayout) && (nsaVar = this.simpleActionBar) != null && (backButton = nsaVar.getBackButton()) != null && backButton.getVisibility() == 0 && backButton.isAttachedToWindow()) {
            ok5 ok5Var = this.z0;
            if (ok5Var != null) {
                ok5Var.f(true);
            }
            ok5 ok5Var2 = new ok5(getParentActivity(), 1);
            ok5Var2.q(true);
            ok5Var2.d = 3500L;
            ok5Var2.U = true;
            ok5Var2.e = true;
            ok5Var2.r(12.0f);
            ok5Var2.n(11.0f, 7.15f, 11.0f, 6.85f);
            ok5Var2.v(14.0f);
            ok5Var2.g1 = pl.O(16.0f);
            ok5Var2.E = pl.O(7.0f);
            ok5Var2.F = pl.O(6.0f);
            ok5Var2.h1 = pl.O(2.5f);
            ok5Var2.i1 = pl.O(4.0f);
            this.z0 = ok5Var2;
            ok5Var2.setPadding(Math.round(this.simpleActionBar.getLeft() + backButton.getLeft()), 0, pl.M(8.0f), 0);
            is1 is1Var = this.x;
            if (is1Var != null) {
                i = is1Var.getCurrentPosition();
            } else {
                i = 0;
            }
            hr7 hr7Var = this.b[i];
            if (Build.VERSION.SDK_INT >= 31 && (gr7Var = hr7Var.g) != null) {
                ok5Var2.V0 = gr7Var;
                ok5Var2.invalidate();
            } else {
                ok5Var2.l(getBaseSimpleGlass().c);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ag6.M0(2131747956, null));
            spannableStringBuilder.setSpan(new ofc(pl.o()), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append('\n').append((CharSequence) ag6.M0(2131747955, null));
            ok5Var2.u(spannableStringBuilder);
            ok5Var2.r0 = new mj7(this, ok5Var2, (byte) 6);
            ((FrameLayout) this.fragmentView).addView(ok5Var2, j0f.e(-1, 150, 55));
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            backButton.getLocationInWindow(iArr);
            this.fragmentView.getLocationInWindow(iArr2);
            float scaleX = ((backButton.getScaleX() * backButton.getWidth()) / 2.0f) + (iArr[0] - iArr2[0]);
            float height = backButton.getHeight() + (iArr[1] - iArr2[1]);
            ok5Var2.p(0.0f, scaleX - ok5Var2.getPaddingLeft());
            ok5Var2.setTranslationY((height - pl.O(1.67f)) + pl.M(4.0f));
            ok5Var2.w();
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

    public final int N1() {
        byte b = this.i0;
        if (b != 0) {
            return b;
        }
        if (!kh7.s1(this.currentAccount).a4.getBoolean("news_src_archive_answered", false) && es7.b(this.currentAccount) > 0) {
            return 1;
        }
        if (kh7.s1(this.currentAccount).a4.getBoolean("news_src_folders_answered", false) || es7.d(this.currentAccount).isEmpty()) {
            return 0;
        }
        return 2;
    }

    public final HashSet O1() {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList = this.b[1].a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof e97) {
                long B0 = e97.B0(((e97) obj).k);
                if (hashSet2.add(Long.valueOf(B0)) && es7.g(this.currentAccount, B0)) {
                    hashSet.add(Long.valueOf(B0));
                }
            }
        }
        return hashSet;
    }

    public final void P1(int i) {
        gr7 gr7Var;
        if (!this.h && !this.N) {
            if (i == 0 || i == 1) {
                is1 is1Var = this.x;
                if (is1Var == null || is1Var.getCurrentPosition() == i) {
                    hr7 hr7Var = this.b[i];
                    HashSet hashSet = hr7Var.f;
                    if (!hashSet.isEmpty() && (gr7Var = hr7Var.g) != null && gr7Var.getChildCount() != 0) {
                        gr7 gr7Var2 = hr7Var.g;
                        int round = Math.round(L0(i));
                        int height = gr7Var2.getHeight() - gr7Var2.getPaddingBottom();
                        View m = gr7Var2.f3.m(0);
                        if (m == null || m.getTop() < round - pl.M(1.0f)) {
                            int i2 = -1;
                            if (gr7Var2.canScrollVertically(-1)) {
                                for (int i3 = 0; i3 < gr7Var2.getChildCount(); i3++) {
                                    View childAt = gr7Var2.getChildAt(i3);
                                    int S = RecyclerView.S(childAt);
                                    if (S >= 0 && childAt.getTop() >= round - pl.M(1.0f) && childAt.getBottom() <= pl.M(1.0f) + height && (i2 < 0 || S < i2)) {
                                        i2 = S;
                                    }
                                }
                                if (i2 >= 0) {
                                    HashSet hashSet2 = new HashSet();
                                    for (int i4 = 0; i4 < i2; i4++) {
                                        rfc G = gr7Var2.g3.G(i4);
                                        if (G != null) {
                                            Object obj = G.H;
                                            if (obj instanceof e97) {
                                                String A1 = A1(((e97) obj).k);
                                                if (hashSet.contains(A1)) {
                                                    hashSet2.add(A1);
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

    @Override
    public final void Q() {
        int i = this.Q;
        if (this.P == i) {
            return;
        }
        this.P = i;
        U1(false);
    }

    public final mm0 Q0(boolean z) {
        float f;
        float f2;
        mm0 mm0Var = new mm0(this.resourceProvider);
        mm0Var.e = new m37((byte) 29);
        mm0Var.f(285212672, 117440511);
        mm0Var.e(536870912, 301989887);
        mm0Var.d(536870912, 83886079);
        if (z) {
            f = 1.75f;
        } else {
            f = 2.667f;
        }
        float O = pl.O(f);
        if (z) {
            f2 = 0.6f;
        } else {
            f2 = 0.85f;
        }
        float O2 = pl.O(f2);
        mm0Var.n = O;
        mm0Var.r = O2;
        float O3 = pl.O(0.4f);
        float O4 = pl.O(0.4f);
        mm0Var.f = O3;
        mm0Var.h = O4;
        return mm0Var;
    }

    public final void R1(int i) {
        hr7 hr7Var;
        gr7 gr7Var;
        ts7 ts7Var;
        if (i == 0 && ts7.f(this.currentAccount) && (gr7Var = (hr7Var = this.b[i]).g) != null && gr7Var.g3 != null) {
            int K0 = gr7Var.f3.K0();
            int M0 = hr7Var.g.f3.M0();
            if (K0 >= 0) {
                int size = hr7Var.g.g3.E.size();
                while (true) {
                    ts7Var = this.o0;
                    if (K0 > M0 || K0 >= size) {
                        break;
                    }
                    rfc G = hr7Var.g.g3.G(K0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof e97) {
                            TLRPC.Message message = ((e97) obj).k;
                            int i2 = ts7Var.a;
                            if (ts7.d(message) && ts7.f(i2) && !ts7Var.l) {
                                rs7.b(i2).c(new os7(ts7Var, message, (byte) 1));
                            }
                        }
                    }
                    K0++;
                }
                int i3 = 0;
                for (int i4 = M0 + 1; i4 < size && i3 < 12; i4++) {
                    rfc G2 = hr7Var.g.g3.G(i4);
                    if (G2 != null) {
                        Object obj2 = G2.H;
                        if (obj2 instanceof e97) {
                            TLRPC.Message message2 = ((e97) obj2).k;
                            int i5 = ts7Var.a;
                            if (ts7.d(message2) && ts7.f(i5) && !ts7Var.l) {
                                String g = ts7.g(message2);
                                if (!ts7Var.c.containsKey(g) && !ts7Var.d.containsKey(g)) {
                                    rs7.b(i5).c(new os7(ts7Var, message2, (byte) 0));
                                }
                            }
                            i3++;
                        }
                    }
                }
            }
        }
    }

    @Override
    public final View S() {
        return this.fragmentView;
    }

    public final void S0() {
        tb tbVar = this.C0;
        if (tbVar != null && tbVar.getVisibility() == 0) {
            this.C0.setVisibility(8);
            this.C0.setBackground(null);
            J1(true);
        }
    }

    public final boolean T0(int i) {
        if (i != 2 || !TextUtils.isEmpty(this.R)) {
            hr7 hr7Var = this.b[i];
            if ((i == 2 || hr7Var.B) && hr7Var.a.isEmpty()) {
                if (i == 2 || !hr7Var.x) {
                    if (hr7Var.s || !hr7Var.t) {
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

    public final void T1(hr7 hr7Var) {
        gr7 gr7Var = hr7Var.g;
        if (gr7Var != null) {
            gr7Var.g3.O(true);
        }
        if (hr7Var.g != null && ts7.f(this.currentAccount)) {
            int i = 0;
            while (true) {
                hr7[] hr7VarArr = this.b;
                if (i < hr7VarArr.length) {
                    if (hr7VarArr[i] == hr7Var) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                hr7Var.g.post(new kq7(this, i, (byte) 0));
            }
        }
    }

    public final boolean U0() {
        if (!this.V.b()) {
            for (ir7 ir7Var : this.W.values()) {
                if (ir7Var.b()) {
                    return true;
                }
            }
            for (ir7 ir7Var2 : this.X.values()) {
                if (ir7Var2.b()) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public final void U1(boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lr7.U1(boolean):void");
    }

    public final void V1(boolean z) {
        int i;
        u89 u89Var;
        usa usaVar = this.M;
        if (usaVar != null) {
            if (this.U) {
                i = 2131747985;
            } else {
                i = 2131747982;
            }
            usaVar.setContentDescription(ag6.M0(i, null));
            x89 iconView = this.M.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.t0 == null) {
                u89 u89Var2 = new u89(2131624090, pl.M(24.0f), pl.M(24.0f));
                u89Var2.N(iconView);
                u89Var2.F(true);
                u89Var2.h = true;
                u89Var2.G(0);
                this.t0 = u89Var2;
                u89 u89Var3 = new u89(2131624087, pl.M(24.0f), pl.M(24.0f));
                u89Var3.N(iconView);
                u89Var3.F(true);
                u89Var3.h = true;
                u89Var3.G(0);
                this.u0 = u89Var3;
            }
            if (this.U) {
                u89Var = this.u0;
            } else {
                u89Var = this.t0;
            }
            if (z && (Build.VERSION.SDK_INT < 26 || ValueAnimator.areAnimatorsEnabled())) {
                this.t0.I(0);
                this.u0.I(0);
                iconView.setImageDrawable(u89Var);
                u89Var.start();
                return;
            }
            u89Var.stop();
            u89Var.J(u89Var.e[0] - 1, false, false);
            iconView.setImageDrawable(u89Var);
        }
    }

    public final boolean W0(int i, e97 e97Var) {
        float f;
        ir7 ir7Var = (ir7) this.W.get(w1(i, e97Var));
        if (ir7Var != null) {
            f = ir7Var.b;
        } else {
            f = this.V.b;
        }
        if (f > 0.5f) {
            return true;
        }
        return false;
    }

    public final void W1(int r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lr7.W1(int, boolean):void");
    }

    @Override
    public final boolean X(MotionEvent motionEvent, boolean z) {
        int[] iArr;
        if (!X0(z)) {
            hr7[] hr7VarArr = this.b;
            int length = hr7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    gr7 gr7Var = hr7VarArr[i].g;
                    if (xq8.A(gr7Var) && gr7Var.u3) {
                        break;
                    }
                    i++;
                } else if (motionEvent.getPointerCount() <= 1) {
                    if (!this.O) {
                        is1 is1Var = this.x;
                        if (is1Var != null && this.simpleActionBar != null && !is1Var.r()) {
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

    public final boolean X0(boolean z) {
        gr7 gr7Var;
        hr7 hr7Var;
        if (ag6.a0 == z) {
            boolean z2 = this.O;
            hr7[] hr7VarArr = this.b;
            if (z2) {
                hr7Var = hr7VarArr[2];
            } else {
                is1 is1Var = this.x;
                if (is1Var != null) {
                    hr7Var = hr7VarArr[is1Var.getCurrentPosition()];
                } else {
                    gr7Var = null;
                    if (!xq8.A(gr7Var) && gr7Var.o3) {
                        return true;
                    }
                }
            }
            gr7Var = hr7Var.g;
            return !xq8.A(gr7Var) ? false : false;
        }
        return false;
    }

    public final void X1(int i) {
        FrameLayout frameLayout;
        if ((i != 0 && i != 1) || (frameLayout = this.b[i].j) == null) {
            return;
        }
        frameLayout.setTranslationY(L0(i) - pl.M(4.0f));
    }

    public final void Y0(gr7 gr7Var) {
        this.n0 = null;
        if (this.b[1].g != gr7Var) {
            return;
        }
        gr7Var.g3.O(false);
        gr7Var.z0(0);
        gr7Var.setTranslationY(pl.M(12.0f));
        gr7Var.animate().alpha(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(j63.h).withEndAction(null).start();
        this.glassEngine.g();
    }

    public final void Y1(int i) {
        hr7 hr7Var;
        int f1;
        String str;
        hr7 hr7Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        gr7 gr7Var = hr7Var2.g;
        int i2 = 0;
        while (gr7Var != null && i2 < gr7Var.getChildCount()) {
            View childAt = gr7Var.getChildAt(i2);
            if (childAt instanceof ic4) {
                ic4 ic4Var = (ic4) childAt;
                if (ic4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    e97 message = ic4Var.getMessage();
                    float y = childAt.getY() + gr7Var.getTranslationY();
                    hd4 hd4Var = (hd4) hr7Var2.d.get(A1(message.k));
                    long B0 = e97.B0(message.k);
                    Integer num = (Integer) hr7Var2.e.get(A1(message.k));
                    if (num != null) {
                        f1 = num.intValue();
                    } else {
                        f1 = message.f1();
                    }
                    int i3 = f1;
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = gr7Var.getPaddingTop();
                    hr7Var = hr7Var2;
                    float height2 = gr7Var.getHeight() - Math.max(gr7Var.getPaddingBottom(), this.P);
                    if (hd4Var == null) {
                        hd4Var = E0;
                    }
                    e97 message2 = ic4Var.getMessage();
                    if (!W0(i, message2)) {
                        str = "card";
                    } else {
                        ir7 ir7Var = (ir7) this.X.get(w1(i, message2));
                        if (ic4Var.U && ic4Var.C0 > ic4Var.D0 && (ir7Var == null || ir7Var.b < 1.0f)) {
                            str = "cut";
                        } else {
                            str = "whole";
                        }
                    }
                    id4 a = nte.a(B0, i3, j, y, height, paddingTop, height2, new hd4(hd4Var.a, hd4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    hr7Var2 = hr7Var;
                }
            }
            hr7Var = hr7Var2;
            i2++;
            hr7Var2 = hr7Var;
        }
        this.Z[i].a.d(arrayList);
    }

    public final void Z0(int r29, defpackage.hr7 r30, android.content.Context r31, java.util.ArrayList r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lr7.Z0(int, hr7, android.content.Context, java.util.ArrayList):void");
    }

    public final void Z1() {
        is1 is1Var;
        int i;
        int i2;
        float f;
        if (this.E != null && (is1Var = this.x) != null) {
            int currentPosition = is1Var.getCurrentPosition();
            float positionAnimated = this.x.getPositionAnimated();
            float f2 = currentPosition;
            float abs = Math.abs(positionAnimated - f2);
            if (positionAnimated > f2) {
                i = currentPosition + 1;
            } else {
                i = currentPosition - 1;
            }
            float T1 = pl.T1(G1(currentPosition), G1(i), abs);
            float J0 = (J0() - pl.M(9.0f)) - T1;
            float M0 = M0();
            this.E.setTranslationY(pl.T1(J0, M0, this.F));
            this.x.setTranslationY((M0 - J0) * this.F);
            float T12 = pl.T1(1.0f - (T1 / pl.M(48.0f)), 1.0f, this.F);
            this.E.setAlpha(T12);
            el3 el3Var = this.E;
            int i3 = 4;
            if (T12 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            el3Var.setVisibility(i2);
            this.E.setBlurredBackgroundVisibility(this.F);
            el3 el3Var2 = this.E;
            if (this.F > 0.0f) {
                f = pl.M(1.0f);
            } else {
                f = 0.0f;
            }
            el3Var2.setTranslationZ(f);
            float f3 = 1.0f - this.F;
            yq7 yq7Var = this.y;
            if (yq7Var != null) {
                yq7Var.setAlpha(f3);
            }
            tsa tsaVar = this.T;
            if (tsaVar != null) {
                tsaVar.setAlpha(f3);
                tsa tsaVar2 = this.T;
                if (f3 > 0.0f) {
                    i3 = 0;
                }
                tsaVar2.setVisibility(i3);
                nsa nsaVar = this.simpleActionBar;
                if (nsaVar != null) {
                    nsaVar.setMenuPillAlpha(f3);
                }
            }
            X1(0);
            X1(1);
        }
    }

    public final void a1(int r29, defpackage.hr7 r30, defpackage.rfc r31, android.view.View r32, java.lang.Float r33, java.lang.Float r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lr7.a1(int, hr7, rfc, android.view.View, java.lang.Float, java.lang.Float):void");
    }

    public final java.lang.Boolean b1(final int r21, defpackage.rfc r22, android.view.View r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lr7.b1(int, rfc, android.view.View):java.lang.Boolean");
    }

    public final void c1() {
        int H0 = H0();
        if (H0 == 2) {
            if (this.i0 == 0) {
                if (this.n0 == null) {
                    this.n0 = O1();
                }
                HashSet hashSet = new HashSet();
                ArrayList d = es7.d(this.currentAccount);
                int size = d.size();
                int i = 0;
                while (i < size) {
                    Object obj = d.get(i);
                    i++;
                    hashSet.add(Integer.valueOf(((qg7) obj).a));
                }
                HashSet hashSet2 = new HashSet(this.j0);
                hashSet2.retainAll(hashSet);
                es7.l(this.currentAccount, hashSet, hashSet2);
                this.i0 = (byte) 2;
                T1(this.b[1]);
                U1(true);
                es7.j(this.currentAccount, new mq7(this, (byte) 1));
            }
        } else if (H0 == 3) {
            l0(true);
        } else if (!this.f) {
            HashSet hashSet3 = this.d;
            if (!hashSet3.isEmpty() && !hashSet3.equals(this.e)) {
                this.f = true;
                U1(true);
                TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = new TL_feed.TL_feed_setInterestCategories();
                tL_feed_setInterestCategories.category_ids.addAll(hashSet3);
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_setInterestCategories, new cq7(this, tL_feed_setInterestCategories, (byte) 1)), this.classGuid);
            }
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new hw5(this, (byte) 11));
        tsa D = this.simpleActionBar.D();
        this.T = D;
        if (this.U) {
            i = 2131232458;
        } else {
            i = 2131232460;
        }
        this.M = D.a(1, i);
        V1(false);
        this.simpleActionBar.setBackButtonImage(2131232459);
        this.simpleActionBar.setBackButtonContentDescription(ag6.M0(2131747966, null));
        FrameLayout k66Var = new k66((byte) 5, context, this);
        iq7 iq7Var = new iq7(this);
        WeakHashMap weakHashMap = zoc.a;
        roc.i(k66Var, iq7Var);
        int i2 = lvb.d6;
        jwb.h(i2, getResourceProvider(), k66Var);
        this.fragmentView = k66Var;
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        is1 is1Var = new is1((byte) 4, context, this);
        this.x = is1Var;
        is1Var.setAllowDisallowInterceptTouch(false);
        this.x.setAdapter(new zn0((byte) 3, context, this));
        k66Var.addView(this.x, j0f.e(-1, -1, 119));
        hr7[] hr7VarArr = this.b;
        hr7VarArr[2].g = z0(context, 2);
        hr7VarArr[2].g.setAlpha(0.0f);
        hr7VarArr[2].g.setVisibility(8);
        k66Var.addView(hr7VarArr[2].g, j0f.c(-1.0f, -1));
        dh0 baseSimpleGlass = getBaseSimpleGlass();
        is1 is1Var2 = this.x;
        nsa nsaVar = this.simpleActionBar;
        hvb hvbVar = this.resourceProvider;
        baseSimpleGlass.m = k66Var;
        baseSimpleGlass.n = is1Var2;
        baseSimpleGlass.a.c(is1Var2);
        baseSimpleGlass.l(k66Var, nsaVar, hvbVar);
        this.simpleActionBar.setButtonsGlassColorProvider(Q0(false));
        getBaseSimpleGlass().o = new ch0(this, k66Var, (byte) 7);
        getBaseSimpleGlass().n = null;
        ar7 ar7Var = new ar7(this, context);
        this.L = ar7Var;
        ar7Var.setImportantForAccessibility(2);
        k66Var.addView(this.L, k66Var.indexOfChild(this.simpleActionBar), j0f.e(-1, 0, 48));
        el3 el3Var = new el3(context, this.resourceProvider, (byte) 1);
        el3Var.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
        el3Var.setPivotX(0.0f);
        el3Var.setPivotY(0.0f);
        String M0 = ag6.M0(2131745508, null);
        m7 m7Var = el3Var.r;
        m7Var.setHint(M0);
        m7Var.setContentDescription(ag6.M0(2131745508, null));
        hm0 c = getBaseSimpleGlass().c.c(el3Var, null, false);
        c.q(Q0(false));
        el3Var.setupBlurredBackground(c);
        el3Var.setBlurredBackgroundVisibility(0.0f);
        m7Var.setOnFocusChangeListener(new st0(this, (byte) 15));
        el3Var.setCloseButtonOnClickListener(new lq7(this, (byte) 0));
        el3Var.setCloseButtonHideDuration(80L);
        m7Var.addTextChangedListener(new am6(this, (byte) 3));
        this.E = el3Var;
        k66Var.addView(el3Var, k66Var.indexOfChild(this.L), j0f.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        ?? kj4Var = new kj4(context, this.resourceProvider);
        hm0 c2 = getBaseSimpleGlass().c.c(kj4Var, null, false);
        c2.q(Q0(true));
        c2.s(pl.M(18.0f));
        c2.r(pl.M(6.666f));
        kj4Var.setBlurredBackground(c2);
        kj4Var.setPadding(0, pl.M(7.0f), 0, pl.M(7.0f));
        kj4Var.setDelegate(new ap3(this));
        kj4Var.a(0, 0, ag6.M0(2131747981, null));
        kj4Var.a(1, 1, ag6.M0(2131754355, null));
        kj4Var.G.setItemAnimator(null);
        kj4Var.J.f();
        kj4Var.j(1.0f, 0);
        this.y = kj4Var;
        this.simpleActionBar.addView((View) kj4Var, j0f.e(-2, -2, 1));
        jm0 jm0Var = this.D0;
        if (jm0Var == null) {
            h35 h35Var = new h35();
            this.a = h35Var;
            h35Var.a(getThemedColor(i2));
            jm0 jm0Var2 = new jm0(h35Var, h35Var, h35Var);
            this.D0 = jm0Var2;
            jm0Var = jm0Var2;
        }
        yx8 yx8Var = new yx8(context);
        this.I = yx8Var;
        hm0 c3 = jm0Var.c(yx8Var, new am0(i2, this.resourceProvider), false);
        c3.r(pl.M(8.0f));
        c3.s(pl.M(22.0f));
        this.I.setBackground(c3);
        x6f.b(this.I, 0.02f, 1.2f);
        b61 b61Var = new b61(this.resourceProvider, context, true);
        this.J = b61Var;
        b61Var.setUseWrapContent(true);
        this.J.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
        this.J.setRoundRadius(19);
        this.J.i(ag6.M0(2131747967, null), false, true);
        this.J.setShowZero(true);
        this.J.setStateListAnimator(null);
        this.I.addView(this.J, j0f.e(-2, -1, 17));
        this.I.setOnClickListener(new jq7(this, (byte) 0));
        k66Var.addView(this.I, j0f.e(-2, 60, 81));
        this.K = null;
        U1(false);
        m1();
        setBulletinDelegate(new ty(this, (byte) 13));
        int currentPosition = this.x.getCurrentPosition();
        int i3 = this.f0;
        if (currentPosition != i3) {
            this.g0 = true;
            this.x.setPosition(i3);
            this.g0 = false;
        }
        return k66Var;
    }

    public final void d1(org.telegram.tgnet.TLObject r19, defpackage.hr7 r20, int r21, java.lang.String r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lr7.d1(org.telegram.tgnet.TLObject, hr7, int, java.lang.String, boolean):void");
    }

    @Override
    public final void didReceivedNotification(int r12, int r13, java.lang.Object... r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lr7.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e1(TLObject tLObject, hr7 hr7Var, int i) {
        int i2;
        int i3;
        boolean z;
        ArrayList arrayList;
        gr7 gr7Var;
        View view;
        if (!this.h) {
            if (tLObject instanceof TL_feed.FeedMessages) {
                es7.a(this.currentAccount, es7.n((TL_feed.FeedMessages) tLObject));
            }
            hr7Var.C = false;
            HashSet hashSet = hr7Var.f;
            ArrayList arrayList2 = hr7Var.a;
            if (!hr7Var.s || !hr7Var.x) {
                boolean P0 = P0(hr7Var);
                Long l = null;
                if (P0 && (gr7Var = hr7Var.g) != null) {
                    if (gr7Var.getChildCount() > 0) {
                        i2 = hr7Var.g.f3.K0();
                        if (i2 >= 0) {
                            view = hr7Var.g.f3.m(i2);
                        } else {
                            view = null;
                        }
                        if (view != null) {
                            i3 = view.getTop() - hr7Var.g.getPaddingTop();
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
                                o0(hr7Var, Collections.singletonList(message), new hd4(l, i5, "preview"));
                                int size2 = arrayList.size();
                                if (i0(hr7Var, message, i4)) {
                                    if (arrayList.size() > size2) {
                                        i4++;
                                    }
                                    arrayList3.add(A1(message));
                                }
                            } else {
                                arrayList = arrayList2;
                                if (feedItem2 instanceof TL_feed.TL_feedItemMessageGroup) {
                                    ArrayList<TLRPC.Message> arrayList6 = ((TL_feed.TL_feedItemMessageGroup) feedItem2).messages;
                                    if (arrayList6 != null) {
                                        i5++;
                                        o0(hr7Var, arrayList6, new hd4(l, i5, "preview"));
                                    }
                                    TLRPC.Message u1 = u1(arrayList6);
                                    int size3 = arrayList.size();
                                    if (i0(hr7Var, u1, i4)) {
                                        if (arrayList.size() > size3) {
                                            i4++;
                                        }
                                        if (u1 != null) {
                                            arrayList3.add(A1(u1));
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
                                            if (message3 != u1) {
                                                i0(hr7Var, message3, i4);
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
                            S1(hr7Var);
                            D1(0);
                            gr7 gr7Var2 = hr7Var.g;
                            if (gr7Var2 != null) {
                                gr7Var2.g3.O(false);
                                if (P0 && i2 >= 0) {
                                    hr7Var.g.f3.g1(i2 + i4, i3);
                                }
                                hr7Var.g.post(new lq7(this, (byte) 3));
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i != 1 && (tLObject instanceof TL_feed.TL_feedMessages)) {
                        TL_feed.TL_feedMessages tL_feedMessages = (TL_feed.TL_feedMessages) tLObject;
                        q0(tL_feedMessages.users, tL_feedMessages.chats);
                        TL_feed.FeedPosition feedPosition = tL_feedMessages.read_max_position;
                        if (feedPosition != null && V0(feedPosition, hr7Var.H)) {
                            hr7Var.H = tL_feedMessages.read_max_position;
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
                                    if (hr7Var.b.contains(e97.B0(message5) + ":" + message5.id)) {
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
                            hr7Var.E = true;
                            W1(1, true);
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
                            if (i0(hr7Var, message7, i9)) {
                                if (arrayList2.size() > size7) {
                                    i9++;
                                }
                                arrayList9.add(A1(message7));
                            }
                        }
                        if (i9 > 0) {
                            if (P0 && hr7Var.H == null) {
                                hashSet.addAll(arrayList9);
                            }
                            S1(hr7Var);
                            D1(1);
                            gr7 gr7Var3 = hr7Var.g;
                            if (gr7Var3 != null) {
                                gr7Var3.g3.O(false);
                                if (P0 && i2 >= 0) {
                                    hr7Var.g.f3.g1(i2 + i9, i3);
                                }
                                hr7Var.g.post(new lq7(this, (byte) 4));
                                return;
                            }
                            return;
                        }
                        W1(1, true);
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

    public final jc4 f1(Context context, boolean z) {
        return new jc4(this.resourceProvider, context, !z);
    }

    public final nr7 g0(int i) {
        boolean z;
        if (i >= 0) {
            nr7[] nr7VarArr = this.s0;
            if (i < nr7VarArr.length) {
                if (nr7VarArr[i] == null) {
                    int i2 = this.currentAccount;
                    if (i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    nr7VarArr[i] = new nr7(i2, z);
                }
                return nr7VarArr[i];
            }
            return null;
        }
        return null;
    }

    public final void g1() {
        ai5.U0(getParentActivity(), this, this.resourceProvider, null);
    }

    public final void h1(ny5 ny5Var, mr7 mr7Var) {
        ny5Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = mr7Var.b;
            c41 b0 = c41.b0(this);
            hvb hvbVar = this.resourceProvider;
            lq7 lq7Var = new lq7(this, (byte) 8);
            uq7 uq7Var = new uq7(this, mr7Var, (byte) 3);
            int i2 = di9.r1;
            if (parentActivity == null) {
                return;
            }
            TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
            byte[] bArr = tL_sponsoredMessage.random_id;
            tL_messages_reportSponsoredMessage.random_id = bArr;
            tL_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_reportSponsoredMessage, new j55(parentActivity, hvbVar, 0L, bArr, uq7Var, b0, lq7Var, i));
        }
    }

    public final boolean i0(hr7 hr7Var, TLRPC.Message message, int i) {
        int i2 = 0;
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = e97.B0(message) + ":" + message.id;
            HashSet hashSet = hr7Var.b;
            ArrayList arrayList = hr7Var.a;
            if (hashSet.add(str)) {
                e97 e97Var = new e97(this.currentAccount, message, false, false);
                if (hr7Var == this.b[2]) {
                    e97Var.L5(this.R, true);
                }
                HashMap hashMap = hr7Var.e;
                String A1 = A1(message);
                int i3 = message.id;
                Integer num = (Integer) hashMap.get(A1);
                if (num == null || i3 < num.intValue()) {
                    hashMap.put(A1, Integer.valueOf(i3));
                }
                if (message.grouped_id != 0) {
                    long B0 = e97.B0(e97Var.k);
                    long j = e97Var.k.grouped_id;
                    while (true) {
                        IdentityHashMap identityHashMap = hr7Var.c;
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        if (obj instanceof e97) {
                            e97 e97Var2 = (e97) obj;
                            TLRPC.Message message2 = e97Var2.k;
                            if (message2.grouped_id == j && e97.B0(message2) == B0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(e97Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = tg4.u(e97Var2);
                                }
                                arrayList2.add(e97Var);
                                Collections.sort(arrayList2, new nd6((byte) 29));
                                if (TextUtils.isEmpty(e97Var2.k.message) && !TextUtils.isEmpty(e97Var.k.message)) {
                                    identityHashMap.remove(e97Var2);
                                    arrayList.set(i2, e97Var);
                                } else {
                                    e97Var = e97Var2;
                                }
                                identityHashMap.put(e97Var, arrayList2);
                                return true;
                            }
                        }
                        i2++;
                    }
                }
                if (i < 0) {
                    arrayList.add(e97Var);
                    return true;
                }
                arrayList.add(i, e97Var);
                return true;
            }
        }
        return false;
    }

    public final void i1() {
        if (this.q0) {
            return;
        }
        this.p0 = true;
        HashSet hashSet = this.r0;
        hashSet.clear();
        HashSet f = es7.f(this.currentAccount);
        if (f == null) {
            f = es7.c(this.currentAccount);
        }
        hashSet.addAll(f);
        hashSet.remove(ts7.l(this.currentAccount));
        T1(this.b[0]);
        U1(true);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final k35 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j1(String str) {
        if (str.equals(ts7.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.r0;
        if (equals) {
            z2f.b(this, xc4.P, ts7.l(this.currentAccount), new HashSet(hashSet), null, new mq7(this, (byte) 7));
            return;
        }
        if (!hashSet.remove(str)) {
            hashSet.add(str);
        }
        T1(this.b[0]);
        U1(true);
    }

    public final void k0(boolean z) {
        if (this.i0 != 0) {
            return;
        }
        if (this.n0 == null) {
            this.n0 = O1();
        }
        int i = this.currentAccount;
        if (!kh7.s1(i).a4.getBoolean("news_src_archive_answered", false)) {
            kh7.s1(i).a4.edit().putBoolean("news_src_archive_answered", true).apply();
        }
        es7 e = es7.e(i);
        e.a = z;
        e.o(i);
        if (N1() != 2) {
            this.i0 = (byte) 1;
        }
        this.m0 = false;
        T1(this.b[1]);
        es7.j(this.currentAccount, new mq7(this, (byte) 1));
    }

    public final void k1() {
        this.glassEngine.g();
    }

    public final void l0(boolean z) {
        if (this.q0) {
            return;
        }
        if (z) {
            es7.m(this.currentAccount, this.r0);
        }
        int i = this.currentAccount;
        if (!kh7.s1(i).a4.getBoolean("news_tr_answered", false)) {
            kh7.s1(i).a4.edit().putBoolean("news_tr_answered", true).apply();
        }
        es7 e = es7.e(i);
        e.d = z;
        e.o(i);
        this.q0 = true;
        T1(this.b[0]);
        U1(true);
        if (z) {
            es7.i(this.currentAccount, new mq7(this, (byte) 0));
        } else {
            pl.f3(new lq7(this, (byte) 5), 420L);
        }
        n0();
    }

    public final void l1() {
        if (!this.h && !kh7.s1(this.currentAccount).a4.getBoolean("news_src_archive_answered", false)) {
            kh7 messagesController = getMessagesController();
            if (!messagesController.V1.get(1) && messagesController.W0(1).size() < 1000) {
                boolean z = messagesController.W1.get(1);
                boolean z2 = !z;
                if (!z || !messagesController.X1.get(1)) {
                    messagesController.d3(1, -1, 100, z2, null);
                }
            }
        }
    }

    public final void m0(int i) {
        View m;
        float R0;
        float R02;
        float max;
        dr7 dr7Var = this.Y[i];
        gr7 gr7Var = this.b[i].g;
        if (dr7Var != null && gr7Var != null && (m = gr7Var.f3.m(dr7Var.e)) != null) {
            boolean z = dr7Var.h;
            ir7 ir7Var = this.V;
            if (z) {
                float R03 = R0(m, -1.0f);
                float f = dr7Var.i - (dr7Var.j * R03);
                float f2 = dr7Var.k;
                if (f2 >= 1.0f) {
                    max = 0.0f;
                } else {
                    max = Math.max(0.0f, Math.min(1.0f, (ir7Var.a - f2) / (1.0f - f2)));
                }
                float f3 = dr7Var.n;
                float f4 = 1.0f - max;
                R0 = f3 - (Math.max(0.0f, f3 - dr7Var.l) * f4);
                float f5 = dr7Var.o;
                float max2 = (Math.max(0.0f, dr7Var.m - f5) * f4) + f5;
                if (f + R03 > max2) {
                    f = max2 - R03;
                }
                if (f >= R0) {
                    R0 = f;
                }
            } else {
                if (!dr7Var.d) {
                    dr7Var.b = Math.round(R02) - ((dr7Var.f + dr7Var.g) - (R0(m, ir7Var.b) / 2.0f));
                    dr7Var.d = true;
                }
                R0 = ((dr7Var.f + dr7Var.g) - (R0(m, -1.0f) / 2.0f)) + dr7Var.b;
            }
            dr7Var.a = R0;
            dr7Var.c = true;
            gr7Var.f3.g1(dr7Var.e, Math.round(R0) - gr7Var.getPaddingTop());
        }
    }

    public final void m1() {
        if (!this.n && !this.h) {
            this.n = true;
            this.r = false;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new TL_feed.TL_feed_getInterestCategories(), new oq7(this, (byte) 0)), this.classGuid);
        }
    }

    public final void n0() {
        hr7[] hr7VarArr;
        for (hr7 hr7Var : this.b) {
            if (hr7Var.g != null) {
                for (int i = 0; i < hr7Var.g.getChildCount(); i++) {
                    View childAt = hr7Var.g.getChildAt(i);
                    if (childAt instanceof ic4) {
                        ((ic4) childAt).D(true);
                    }
                }
            }
        }
        R1(0);
    }

    public final void n1(int i, boolean z) {
        TL_feed.TL_feed_getForYou tL_feed_getForYou;
        TL_feed.FeedPosition feedPosition;
        zq7 zq7Var;
        hr7 hr7Var = this.b[i];
        if (!this.h) {
            if (hr7Var.s) {
                hr7Var.w |= z;
            } else if (z || !hr7Var.u) {
                if (i == 2) {
                    if (!TextUtils.isEmpty(this.R)) {
                        if (!z && (this.S != null || !hr7Var.t)) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                String str = this.R;
                hr7Var.x = z;
                hr7Var.y = z;
                boolean z2 = true;
                if (z) {
                    hr7Var.f.clear();
                    hr7Var.E = false;
                    if (i == 0 || i == 1) {
                        hr7Var.F = System.currentTimeMillis();
                        W1(i, true);
                    }
                } else if (!hr7Var.t && (i == 0 || i == 1)) {
                    hr7Var.F = System.currentTimeMillis();
                }
                if (z && (zq7Var = hr7Var.i) != null) {
                    zq7Var.setRefreshing(true);
                }
                hr7Var.s = true;
                hr7Var.v = false;
                T1(hr7Var);
                if (z) {
                    C1(i);
                }
                if (i != 0 && i != 2) {
                    TL_feed.TL_feed_getFeed tL_feed_getFeed = new TL_feed.TL_feed_getFeed();
                    tL_feed_getFeed.limit = 30;
                    if (z) {
                        feedPosition = null;
                    } else {
                        feedPosition = hr7Var.G;
                    }
                    tL_feed_getFeed.offset_position = feedPosition;
                    tL_feed_getForYou = tL_feed_getFeed;
                } else {
                    TL_feed.TL_feed_getForYou tL_feed_getForYou2 = new TL_feed.TL_feed_getForYou();
                    tL_feed_getForYou2.limit = 30;
                    if (i == 2) {
                        tL_feed_getForYou2.query = str;
                    }
                    if (i != 0 || !z || !hr7Var.z) {
                        z2 = false;
                    }
                    tL_feed_getForYou2.refresh = z2;
                    hr7Var.z = false;
                    tL_feed_getForYou = tL_feed_getForYou2;
                }
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getForYou, new ff7(this, hr7Var, i, str, z)), this.classGuid);
            }
        }
    }

    public final void o1(hr7 hr7Var) {
        gr7 gr7Var;
        int i;
        int i2;
        if (!this.h && (gr7Var = hr7Var.g) != null) {
            int K0 = gr7Var.f3.K0();
            int M0 = hr7Var.g.f3.M0();
            if (K0 >= 0) {
                TLRPC.Message message = null;
                while (K0 <= M0) {
                    rfc G = hr7Var.g.g3.G(K0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof e97) {
                            TLRPC.Message message2 = ((e97) obj).k;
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
                    if (V0(feedPosition, hr7Var.H)) {
                        hr7Var.H = feedPosition;
                        ak7 messagesStorage = getMessagesStorage();
                        messagesStorage.a.b(new wh7(messagesStorage, hr7Var.G, hr7Var.H, (byte) 4));
                        W1(1, true);
                        sq7 sq7Var = hr7Var.I;
                        if (sq7Var != null) {
                            pl.r(sq7Var);
                        }
                        sq7 sq7Var2 = new sq7(this, hr7Var, (byte) 1);
                        hr7Var.I = sq7Var2;
                        pl.f3(sq7Var2, 500L);
                    }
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
        zo5 zo5Var = this.parentLayout;
        if (zo5Var != null && ((ActionBarLayout) zo5Var).w()) {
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
        getNotificationCenter().b(this, rt7.Q);
        getNotificationCenter().b(this, 1);
        getNotificationCenter().b(this, rt7.R);
        getNotificationCenter().b(this, rt7.S);
        getNotificationCenter().b(this, rt7.r);
        l1();
        this.f0 = es7.e(this.currentAccount).c ? 1 : 0;
        int i2 = this.currentAccount;
        ConnectionsManager.getInstance(i2).sendRequest(new TL_feed.TL_feed_getSettings(), new dx0(i2, (byte) 3));
        while (true) {
            fd4[] fd4VarArr = this.Z;
            if (i >= fd4VarArr.length) {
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
            fd4VarArr[i] = new fd4(i3, str);
            i++;
        }
        pl.f3(this.a0, 100L);
        String i4 = gd4.i(this.currentAccount);
        if (i4 != null) {
            gd4.e.postRunnable(new nw2(i4, (byte) 1));
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        fd4[] fd4VarArr;
        hr7[] hr7VarArr;
        HashMap hashMap = this.A0;
        for (kr7 kr7Var : hashMap.values()) {
            getFileLoader().f(kr7Var.b);
        }
        hashMap.clear();
        S0();
        this.h = true;
        pl.r(this.a0);
        pd4 pd4Var = this.b0;
        pd4Var.e &= pd4Var.d;
        pd4Var.b();
        for (fd4 fd4Var : this.Z) {
            fd4Var.a.b(false);
            fd4Var.a();
        }
        axa axaVar = this.V.c;
        if (axaVar != null) {
            axaVar.d();
        }
        for (ir7 ir7Var : this.W.values()) {
            axa axaVar2 = ir7Var.c;
            if (axaVar2 != null) {
                axaVar2.d();
            }
        }
        for (ir7 ir7Var2 : this.X.values()) {
            axa axaVar3 = ir7Var2.c;
            if (axaVar3 != null) {
                axaVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.remove(this);
        }
        lq7 lq7Var = this.S;
        if (lq7Var != null) {
            pl.r(lq7Var);
        }
        getNotificationCenter().n(this, rt7.Q);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, rt7.R);
        getNotificationCenter().n(this, rt7.S);
        getNotificationCenter().n(this, rt7.r);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (hr7 hr7Var : this.b) {
            sq7 sq7Var = hr7Var.I;
            if (sq7Var != null) {
                pl.r(sq7Var);
                hr7Var.I.run();
            }
            hr7Var.g = null;
            hr7Var.h = null;
            hr7Var.i = null;
            hr7Var.j = null;
            hr7Var.k = null;
            hr7Var.l = null;
            hr7Var.m = null;
            hr7Var.n = null;
            hr7Var.o = null;
            hr7Var.p = null;
            hr7Var.q = null;
        }
    }

    @Override
    public final void onResume() {
        is1 is1Var;
        super.onResume();
        zo5 zo5Var = this.parentLayout;
        if (zo5Var == null || !((ActionBarLayout) zo5Var).w()) {
            S0();
        }
        u0();
        if (this.d0 && (is1Var = this.x) != null) {
            p1(is1Var.getCurrentPosition());
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            h35 h35Var = this.a;
            if (h35Var != null) {
                h35Var.a(getThemedColor(lvb.d6));
            }
            el3 el3Var = this.E;
            if (el3Var != null) {
                el3Var.updateColors();
            }
            getThemedColor(lvb.n6);
            for (int i = 0; i < 2; i++) {
                hr7 hr7Var = this.b[i];
                int i2 = lvb.Ji;
                int themedColor = getThemedColor(i2);
                TextView textView = hr7Var.n;
                if (textView != null) {
                    textView.setTextColor(themedColor);
                }
                ImageView imageView = hr7Var.m;
                if (imageView != null) {
                    imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                }
                LinearLayout linearLayout = hr7Var.l;
                if (linearLayout != null) {
                    int M = pl.M(19.0f);
                    int themedColor2 = getThemedColor(lvb.Fi);
                    int p1 = lvb.p1(0.18f, getThemedColor(i2));
                    linearLayout.setBackground(lvb.i0(M, M, M, M, themedColor2, p1, p1));
                }
            }
        } catch (Exception e) {
            ef4.g(e, true);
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
        tb tbVar = this.C0;
        if (tbVar != null && tbVar.getVisibility() == 0) {
            tb tbVar2 = this.C0;
            if (z) {
                f = 1.0f - f;
            }
            tbVar2.setAlpha(f);
        }
    }

    @Override
    public final void p(tad tadVar) {
        int i = tadVar.a.f(8).d;
        if (this.P == i) {
            return;
        }
        this.P = i;
        U1(false);
    }

    public final void p0(jd4 jd4Var, boolean z, String str) {
        boolean z2;
        if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b0.a(jd4Var, z, z2);
        gd4.c(this.currentAccount, jd4Var, str);
    }

    public final void p1(int i) {
        TL_feed.TL_feed_getFeed tL_feed_getFeed;
        if (!this.h) {
            if (i == 0 || i == 1) {
                hr7[] hr7VarArr = this.b;
                hr7 hr7Var = hr7VarArr[i];
                if (!hr7Var.B) {
                    hr7Var.D = true;
                } else if (!P0(hr7Var)) {
                    hr7Var.D = false;
                    hr7Var.F = System.currentTimeMillis();
                } else if (!hr7Var.s && !hr7Var.C) {
                    long currentTimeMillis = System.currentTimeMillis();
                    if (i == 0) {
                        long j = hr7Var.F;
                        if (j != 0 && currentTimeMillis >= j && currentTimeMillis - j < 600000) {
                            hr7Var.D = false;
                            return;
                        }
                    }
                    hr7Var.D = false;
                    hr7Var.F = currentTimeMillis;
                    if (!this.h) {
                        if (i == 0 || i == 1) {
                            hr7 hr7Var2 = hr7VarArr[i];
                            if (!hr7Var2.C && !hr7Var2.s) {
                                hr7Var2.C = true;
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
                                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getFeed, new vf7(this, hr7Var2, i)), this.classGuid);
                            }
                        }
                    }
                } else {
                    hr7Var.D = false;
                }
            }
        }
    }

    public final void q0(ArrayList arrayList, ArrayList arrayList2) {
        getMessagesController().k4(arrayList, false);
        getMessagesController().d4(arrayList2, false);
        getMessagesStorage().o1(arrayList, arrayList2, true, true);
    }

    public final void q1() {
        if (!this.h) {
            r1();
            ir7 ir7Var = this.V;
            if (!ir7Var.b()) {
                Iterator it = this.W.values().iterator();
                boolean z = false;
                while (it.hasNext()) {
                    ir7 ir7Var2 = (ir7) it.next();
                    if (ir7Var2.b()) {
                        z = true;
                    } else if (ir7Var2.b == ir7Var.b) {
                        it.remove();
                    }
                }
                for (ir7 ir7Var3 : this.X.values()) {
                    z |= ir7Var3.b();
                }
                if (!z) {
                    Arrays.fill(this.Y, (Object) null);
                    hr7[] hr7VarArr = this.b;
                    for (hr7 hr7Var : hr7VarArr) {
                        gr7 gr7Var = hr7Var.g;
                        if (xq8.A(gr7Var)) {
                            int i = gr7.F3;
                            gr7Var.R1();
                        }
                    }
                    for (int i2 = 0; i2 < hr7VarArr.length; i2++) {
                        x1(i2);
                        v1(i2);
                    }
                }
            }
        }
    }

    public final void r0(int i) {
        this.B0[i] = -1;
        hr7 hr7Var = this.b[i];
        Iterator it = this.A0.entrySet().iterator();
        while (it.hasNext()) {
            kr7 kr7Var = (kr7) ((Map.Entry) it.next()).getValue();
            if (kr7Var.c == i) {
                ArrayList arrayList = hr7Var.a;
                e97 e97Var = kr7Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        if (arrayList.get(i2) == e97Var) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(kr7Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void r1() {
        int i = 0;
        while (true) {
            hr7[] hr7VarArr = this.b;
            if (i < hr7VarArr.length) {
                gr7 gr7Var = hr7VarArr[i].g;
                if (gr7Var != null) {
                    for (int i2 = 0; i2 < gr7Var.getChildCount(); i2++) {
                        View childAt = gr7Var.getChildAt(i2);
                        if (childAt instanceof ic4) {
                            ((ic4) childAt).B();
                        } else if (childAt instanceof rb4) {
                            ((rb4) childAt).p();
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

    public final dr7 s0(int i) {
        int S;
        gr7 gr7Var = this.b[i].g;
        if (gr7Var != null && gr7Var.getChildCount() != 0 && gr7Var.canScrollVertically(-1)) {
            float height = (gr7Var.getHeight() - gr7Var.getPaddingBottom()) / 2.0f;
            for (int i2 = 0; i2 < gr7Var.getChildCount(); i2++) {
                View childAt = gr7Var.getChildAt(i2);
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
        if (i != 0 && i != 1) {
            return;
        }
        hr7 hr7Var = this.b[i];
        if (i == 1 && hr7Var.E) {
            hr7Var.E = false;
            W1(1, true);
            n1(1, true);
            return;
        }
        hr7Var.f.clear();
        W1(i, true);
        E1(i);
    }

    public final void t0(int i, e97 e97Var) {
        String j;
        String str;
        boolean z;
        int i2;
        TLRPC.Message message;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        ts7 ts7Var = this.o0;
        if (i == 0 && e97Var != null && ts7Var.k(e97Var.k) == 2 && (j = ts7Var.j(e97Var.k)) != null && !"?".equals(j)) {
            ncc nccVar = getMessagesController().l4;
            String l = ts7.l(this.currentAccount);
            nccVar.getClass();
            StringBuilder sb = new StringBuilder("opened ");
            String str2 = null;
            if (e97Var == null) {
                str = null;
            } else {
                str = e97.B0(e97Var.k) + "_" + e97Var.f1();
            }
            wx6.v(sb, str, " ", j, ">");
            sb.append(l);
            sb.append(" text=");
            if (e97Var != null && e97Var.k.translatedText != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append(" tlang=");
            if (e97Var != null) {
                str2 = e97Var.k.translatedToLanguage;
            }
            sb.append(str2);
            sb.append(" edit=");
            if (e97Var == null) {
                i2 = 0;
            } else {
                i2 = e97Var.k.edit_date;
            }
            sb.append(i2);
            Log.d("NEWSTR", sb.toString());
            if (e97Var != null && e97Var.k != null && !TextUtils.isEmpty(j) && !TextUtils.isEmpty(l) && !j.equals(l) && (tL_textWithEntities = (message = e97Var.k).translatedText) != null && !TextUtils.isEmpty(tL_textWithEntities.text) && l.equals(message.translatedToLanguage)) {
                long B0 = e97.B0(e97Var.k);
                ?? obj = new Object();
                obj.a = message.edit_date;
                obj.b = j;
                obj.c = l;
                obj.d = message.translatedText;
                synchronized (nccVar.w) {
                    nccVar.w.put(B0 + "_" + message.id, obj);
                }
                Log.d("NEWSTR", "premium=" + nccVar.getUserConfig().p() + " chatTr=" + nccVar.r() + " avail=" + nccVar.v(B0) + " hasSetting=" + nccVar.a.indexOfKey(B0) + " hidden=" + nccVar.z(B0) + " restricted=" + nccVar.w(j) + " chatTo=" + nccVar.m(B0));
                if (nccVar.getUserConfig().p() && nccVar.r() && nccVar.v(B0) && nccVar.a.indexOfKey(B0) < 0 && !nccVar.z(B0) && !nccVar.w(j)) {
                    synchronized (nccVar) {
                        nccVar.b.add(Long.valueOf(B0));
                        nccVar.e.put(Long.valueOf(B0), j);
                        if (!l.equals(nccVar.m(B0))) {
                            nccVar.d.put(Long.valueOf(B0), l);
                        }
                        nccVar.a.put(B0, Boolean.TRUE);
                    }
                    nccVar.I();
                    ArrayList arrayList = (ArrayList) nccVar.n.U.f(B0);
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj2 = arrayList.get(i3);
                            i3++;
                            e97 e97Var2 = (e97) obj2;
                            if (e97Var2 != null && nccVar.a(e97Var2.k) && e97Var2.h6(false)) {
                                rt7.f(nccVar.currentAccount).k(2, 0);
                            }
                        }
                    }
                    rt7.f(nccVar.currentAccount).k(134, Long.valueOf(B0), Boolean.TRUE);
                }
            }
        }
    }

    public final void t1(mr7 mr7Var) {
        nr7 nr7Var;
        if (!TextUtils.isEmpty(mr7Var.f) && getParentActivity() != null) {
            nr7[] nr7VarArr = this.s0;
            int length = nr7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    nr7Var = nr7VarArr[i];
                    if (nr7Var != null && (nr7Var.d.contains(mr7Var) || nr7Var.c.contains(mr7Var))) {
                        break;
                    }
                    i++;
                } else {
                    nr7Var = null;
                    break;
                }
            }
            if (nr7Var != null) {
                TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
                tL_messages_clickSponsoredMessage.random_id = mr7Var.b.random_id;
                tL_messages_clickSponsoredMessage.media = false;
                ConnectionsManager.getInstance(nr7Var.a).sendRequest(tL_messages_clickSponsoredMessage, null);
            }
            l11.t(getParentActivity(), Uri.parse(mr7Var.f), true, false, false, null, null, false, getMessagesController().n4.L2.f, false, false);
        }
    }

    public final void u0() {
        hr7[] hr7VarArr;
        int i = this.w;
        int i2 = tla.R0;
        if (i != i2) {
            this.w = i2;
            for (hr7 hr7Var : this.b) {
                gr7 gr7Var = hr7Var.g;
                if (gr7Var != null) {
                    gr7Var.getRecycledViewPool().a();
                    for (int i3 = 0; i3 < hr7Var.g.getChildCount(); i3++) {
                        View childAt = hr7Var.g.getChildAt(i3);
                        if (childAt instanceof ic4) {
                            ic4 ic4Var = (ic4) childAt;
                            if (ic4Var.F0 != tla.R0) {
                                e97 e97Var = ic4Var.Q;
                                if (e97Var != null) {
                                    ic4Var.x(e97Var, ic4Var.R);
                                } else {
                                    ic4Var.a();
                                }
                            }
                        }
                    }
                }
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
            is1 is1Var = this.x;
            if (is1Var != null) {
                i = is1Var.getCurrentPosition();
            } else {
                i = -1;
            }
        }
        if (i >= 0) {
            hr7[] hr7VarArr = this.b;
            if (hr7VarArr[i].g != null) {
                if (i == 1 && hr7VarArr[1].E) {
                    s1(1);
                } else {
                    E1(i);
                }
            }
        }
    }

    public final void v0() {
        el3 el3Var = this.E;
        if (el3Var != null && this.N) {
            el3Var.post(new ob7(el3Var, (byte) 12));
            this.E.r.getText().clear();
            pl.v1(this.E.r);
            this.E.r.clearFocus();
            this.E.setCloseButtonVisible(false);
            K1(false);
        }
    }

    public final void v1(int i) {
        gr7 gr7Var;
        int height;
        Iterator it;
        float size;
        mr7 mr7Var;
        int i2;
        mr7 mr7Var2;
        int indexOf;
        int i3;
        nr7 nr7Var;
        int i4;
        View view;
        Integer num;
        float f;
        nr7 g0 = g0(i);
        hr7 hr7Var = this.b[i];
        if (g0 != null) {
            ArrayList arrayList = g0.d;
            ArrayList arrayList2 = g0.c;
            if (!this.h) {
                gr7 gr7Var2 = hr7Var.g;
                HashMap hashMap = hr7Var.J;
                if (gr7Var2 != null && hr7Var.t) {
                    if ((!hr7Var.s || !hr7Var.x) && !hr7Var.v && !U0() && (height = (gr7Var = hr7Var.g).getHeight()) > 0) {
                        HashMap hashMap2 = new HashMap();
                        for (int i5 = 0; i5 < gr7Var.getChildCount(); i5++) {
                            View childAt = gr7Var.getChildAt(i5);
                            if (childAt instanceof ic4) {
                                ic4 ic4Var = (ic4) childAt;
                                if (ic4Var.getMessage() != null) {
                                    String A1 = A1(ic4Var.getMessage().k);
                                    hashMap2.put(A1, childAt);
                                    hashMap.put(A1, Integer.valueOf(childAt.getHeight()));
                                }
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = hr7Var.a;
                        int size2 = arrayList4.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            Object obj = arrayList4.get(i6);
                            i6++;
                            if (obj instanceof e97) {
                                arrayList3.add(A1(((e97) obj).k));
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
                                mr7Var = null;
                                if (arrayList2.isEmpty()) {
                                    break;
                                }
                                if (arrayList.isEmpty()) {
                                    mr7Var2 = null;
                                } else {
                                    mr7Var2 = (mr7) a10.g(i7, arrayList);
                                }
                                if (mr7Var2 == null) {
                                    indexOf = -1;
                                } else {
                                    indexOf = arrayList3.indexOf(mr7Var2.i);
                                }
                                if (mr7Var2 != null) {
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
                                int size4 = (mr7Var2 != null && hr7Var.u) ? arrayList3.size() - 1 : arrayList3.size();
                                int i11 = indexOf + 1;
                                float f3 = 0.0f;
                                while (true) {
                                    nr7Var = g0;
                                    if (i11 >= size4) {
                                        break;
                                    }
                                    View view2 = (View) hashMap2.get(arrayList3.get(i11));
                                    if (view2 == null && i11 > i8) {
                                        i4 = i2;
                                    } else {
                                        i4 = 0;
                                    }
                                    if (i4 != 0 && mr7Var2 != null) {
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
                                    if (i11 >= i10 && (mr7Var2 == null || f3 >= (height << 1))) {
                                        if (view != null) {
                                            if (view.getBottom() >= height) {
                                                break;
                                            }
                                        } else if (i4 != 0) {
                                            break;
                                        }
                                    }
                                    i11++;
                                    g0 = nr7Var;
                                }
                                i11 = -1;
                                if (i11 < 0 && mr7Var2 == null && hr7Var.u) {
                                    i11 = Math.min(i10, arrayList3.size() - 1);
                                }
                                if (i11 < 0) {
                                    break;
                                }
                                mr7 mr7Var3 = (mr7) arrayList2.remove(0);
                                mr7Var3.i = (String) arrayList3.get(i11);
                                arrayList.add(mr7Var3);
                                i7 = i2;
                                i9 = i7;
                                g0 = nr7Var;
                            }
                            i2 = i7;
                            if (i9 != 0) {
                                T1(hr7Var);
                            }
                            if (!arrayList.isEmpty()) {
                                mr7Var = (mr7) a10.g(i2, arrayList);
                            }
                            mr7 mr7Var4 = mr7Var;
                            if (arrayList2.isEmpty()) {
                                if (mr7Var4 == null || (arrayList3.indexOf(mr7Var4.i) <= i8 && !hr7Var.u)) {
                                    C1(i);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void w0(String str) {
        if (pl.g(str)) {
            c41.b0(this).i(ag6.M0(2131743788, null)).j();
        }
    }

    public final FrameLayout x0(Context context, int i) {
        int i2;
        int i3;
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(pl.M(24.0f), pl.M(24.0f), pl.M(24.0f), pl.M(24.0f));
        frameLayout.addView(linearLayout, j0f.e(-1, -2, 17));
        bf0 bf0Var = new bf0(context);
        linearLayout.addView(bf0Var, j0f.r(130, 130, 1));
        sw6.d0(this.currentAccount).f2(bf0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        if (i == 1) {
            i2 = 2131747987;
        } else if (i == 2) {
            i2 = 2131747988;
        } else {
            i2 = 2131747989;
        }
        textView.setText(ag6.M0(i2, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(pl.o());
        jwb.X(textView, lvb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView m = xq8.m(linearLayout, textView, j0f.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        if (i == 1) {
            i3 = 2131747990;
        } else if (i == 2) {
            i3 = 2131747991;
        } else {
            i3 = 2131747992;
        }
        m.setText(ag6.M0(i3, null));
        m.setTextSize(14.0f);
        jwb.X(m, lvb.y6, getResourceProvider());
        m.setGravity(17);
        linearLayout.addView(m, j0f.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final void x1(int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lr7.x1(int):void");
    }

    public final hi2 y0(Context context) {
        ?? imageView = new ImageView(context);
        imageView.f(2131624317, 130, 130, null);
        imageView.d();
        TextView textView = new TextView(context);
        textView.setText(ag6.M0(2131745472, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(pl.o());
        jwb.X(textView, lvb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(ag6.M0(2131745479, null));
        textView2.setTextSize(14.0f);
        jwb.X(textView2, lvb.y6, getResourceProvider());
        textView2.setGravity(17);
        hi2 hi2Var = new hi2(context, textView, textView2, imageView);
        hi2Var.setOrientation(1);
        hi2Var.setGravity(17);
        hi2Var.setPadding(pl.M(24.0f), pl.M(12.0f), pl.M(24.0f), pl.M(12.0f));
        hi2Var.addView((View) imageView, j0f.t(130, 130, 1, 0, 0, 0, 16));
        hi2Var.addView(textView, j0f.o(-1, -2));
        hi2Var.addView(textView2, j0f.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return hi2Var;
    }

    public final void y1(bw1 bw1Var, int i, e97 e97Var) {
        jd4 D0 = D0(i, e97Var, "open_post", null);
        hd4 hd4Var = D0.f;
        if (hd4Var != null) {
            bw1Var.Hb = new sz0(hd4Var, new int[]{D0.d}, e97Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        bw1Var.Ib = D0;
    }

    public final gr7 z0(Context context, int i) {
        hr7 hr7Var = this.b[i];
        gr7 gr7Var = new gr7(this, context, i, new f(this, i, hr7Var, context, (byte) 7), new kf(this, i, hr7Var, (byte) 10), new eh(this, i, (byte) 16));
        gr7Var.setClipToPadding(false);
        gr7Var.setPadding(0, J0(), 0, K0(i));
        gr7Var.j(new br7(this, i, gr7Var, hr7Var));
        this.glassEngine.b(gr7Var);
        return gr7Var;
    }

    public final b8 z1(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, boolean z2, int i, String str, Runnable runnable) {
        b8 b8Var = new b8(0, this.resourceProvider, getParentActivity(), z, z2);
        b8Var.j(str, i, null);
        b8Var.setMinimumWidth(160);
        b8Var.setOnClickListener(new cy5(this, runnable, (byte) 13));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(b8Var);
        return b8Var;
    }

    @Override
    public final void w() {
    }
}
