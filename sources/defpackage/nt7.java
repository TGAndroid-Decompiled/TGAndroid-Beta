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
public final class nt7 extends e implements yp6, ov7, mcd {
    public static final fe4 F0 = new fe4(null, 0, null);
    public final HashMap A0;
    public final int[] B0;
    public wb C0;
    public final wl4[] D0;
    public bm3 E;
    public tm0 E0;
    public float F;
    public ValueAnimator G;
    public int H;
    public k09 I;
    public o61 J;
    public Boolean K;
    public dt7 L;
    public jva M;
    public boolean N;
    public boolean O;
    public int P;
    public int Q;
    public String R;
    public ms7 S;
    public iva T;
    public boolean U;
    public final kt7 V;
    public final HashMap W;
    public final HashMap X;
    public final ft7[] Y;
    public final de4[] Z;
    public j55 a;
    public final ms7 a0;
    public final jt7[] b;
    public final ne4 b0;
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
    public final tu7 o0;
    public boolean p0;
    public boolean q0;
    public boolean r;
    public final HashSet r0;
    public boolean s;
    public final pt7[] s0;
    public eb9 t0;
    public eb9 u0;
    public int v0;
    public int w;
    public boolean w0;
    public rs1 x;
    public boolean x0;
    public bt7 y;
    public int y0;
    public vm5 z0;

    public nt7() {
        super(null);
        float f;
        this.b = new jt7[]{new jt7(), new jt7(), new jt7()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.w = hoa.S0;
        this.R = "";
        boolean z = mj7.e1().getBoolean("news_expanded", false);
        this.U = z;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.V = new kt7(this, f, f);
        this.W = new HashMap();
        this.X = new HashMap();
        this.Y = new ft7[3];
        this.Z = new de4[3];
        this.a0 = new ms7(this, (byte) 9);
        this.b0 = new ne4(new wu3((byte) 23), new yd4(ee4.i(this.currentAccount), (byte) 0));
        this.e0 = -1;
        this.j0 = new HashSet();
        this.k0 = new HashSet();
        this.l0 = 1;
        this.o0 = new tu7(this.currentAccount, new ns7(this, (byte) 6));
        this.r0 = new HashSet();
        this.s0 = new pt7[2];
        this.v0 = -1;
        this.y0 = -1;
        this.A0 = new HashMap();
        this.B0 = new int[]{-1, -1, -1};
        this.D0 = new wl4[2];
    }

    public static TLRPC.Message B1(ArrayList arrayList) {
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

    public static String D1(int i, bb7 bb7Var) {
        return i + "_" + bb7.B0(bb7Var.k) + "_" + bb7Var.f1();
    }

    public static String H1(TLRPC.Message message) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(bb7.B0(message));
        sb.append(":");
        if (message.grouped_id != 0) {
            valueOf = "g" + message.grouped_id;
        } else {
            valueOf = Integer.valueOf(message.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static void J0(int i, wl4 wl4Var, vl7 vl7Var, ArrayList arrayList) {
        if (vl7Var != null) {
            ArrayList arrayList2 = vl7Var.c;
            ArrayList arrayList3 = vl7Var.b;
            if (!arrayList3.isEmpty()) {
                mj7.s1(i).k4(arrayList3, true);
            }
            if (!arrayList2.isEmpty()) {
                mj7.s1(i).d4(arrayList2, true);
            }
        }
        wl4Var.b = vl7Var;
        wl4Var.c = arrayList;
        wl4Var.a = true;
        wc5 wc5Var = (wc5) wl4Var.d;
        wl4Var.d = null;
        if (wc5Var != null) {
            wc5Var.run();
        }
    }

    public static boolean S0(jt7 jt7Var) {
        ArrayList arrayList = jt7Var.a;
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

    public static boolean T0(jt7 jt7Var) {
        ArrayList arrayList = jt7Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof bb7) {
                return true;
            }
        }
        return false;
    }

    public static float V0(View view, float f) {
        int height;
        if (view instanceof fd4) {
            fd4 fd4Var = (fd4) view;
            if (f < 0.0f) {
                f = fd4Var.getProgress();
            }
            height = bm.X1(Math.max(0.0f, Math.min(1.0f, f)), fd4Var.g0, fd4Var.h0);
        } else if (view instanceof pc4) {
            pc4 pc4Var = (pc4) view;
            if (f < 0.0f) {
                f = pc4Var.getProgress();
            }
            int i = pc4Var.S.p;
            int i2 = pc4Var.T.p;
            return (1.0f - pc4Var.g0) * bm.X1(Math.max(0.0f, Math.min(1.0f, f)), i, i2);
        } else {
            height = view.getHeight();
        }
        return height;
    }

    public static void Y1(jt7 jt7Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = jt7Var.a;
            HashSet hashSet = jt7Var.b;
            if (i < arrayList.size()) {
                if ((arrayList.get(i) instanceof bb7) && (i2 = i2 + 1) > 300) {
                    int i3 = i - 1;
                    bb7 bb7Var = (bb7) arrayList.remove(i);
                    ArrayList arrayList2 = (ArrayList) jt7Var.c.remove(bb7Var);
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            bb7 bb7Var2 = (bb7) obj;
                            if (bb7Var2 != null && bb7Var2.k != null) {
                                hashSet.remove(bb7.B0(bb7Var2.k) + ":" + bb7Var2.k.id);
                            }
                        }
                    } else if (bb7Var.k != null) {
                        hashSet.remove(bb7.B0(bb7Var.k) + ":" + bb7Var.k.id);
                    }
                    i = i3;
                }
                i++;
            } else {
                return;
            }
        }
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

    public static ayb b0(nt7 nt7Var) {
        return nt7Var.resourceProvider;
    }

    public static ayb c0(nt7 nt7Var) {
        return nt7Var.resourceProvider;
    }

    public static void i0(td4 td4Var, int i, HashSet hashSet) {
        String lowerCase;
        ArrayList arrayList = td4Var.i;
        String l = tu7.l(i);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(l);
        String l2 = tu7.l(i);
        ArrayList arrayList3 = new ArrayList();
        ArrayList o = jfc.o(l2);
        int size = o.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = o.get(i3);
            i3++;
            String i4 = tu7.i(((bfc) obj).a);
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
            String A0 = zdc.A0(zdc.F0(str3, null, null, true));
            if (A0 == null) {
                A0 = str3;
            }
            arrayList.add(new rd4(A0, str3, null));
            if (str3.equals(l) || hashSet.contains(str3)) {
                td4Var.j.add(str3);
            }
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ii6.M0(2131747907, null).concat(" ￼"));
        ip2 ip2Var = new ip2(2131232459, 2);
        ip2Var.c(bm.M(12.0f));
        spannableStringBuilder.setSpan(ip2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        arrayList.add(new rd4(spannableStringBuilder, "more", null));
    }

    public static void l0(ViewGroup viewGroup, boolean z) {
        float f;
        da7 da7Var;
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
        ViewPropertyAnimator interpolator = animate.alpha(f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(f73.h);
        if (z) {
            da7Var = null;
        } else {
            da7Var = new da7(viewGroup, (byte) 14);
        }
        interpolator.withEndAction(da7Var).start();
    }

    public static void r0(jt7 jt7Var, List list, fe4 fe4Var) {
        HashMap hashMap = jt7Var.d;
        if (fe4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(H1(message))) {
                    hashMap.put(H1(message), fe4Var);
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
        linearLayout.setPadding(bm.M(24.0f), bm.M(24.0f), bm.M(24.0f), bm.M(24.0f));
        frameLayout.addView(linearLayout, j3f.e(-1, -2, 17));
        mf0 mf0Var = new mf0(context);
        linearLayout.addView(mf0Var, j3f.r(130, 130, 1));
        qy6.d0(this.currentAccount).f2(mf0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        if (i == 1) {
            i2 = 2131747955;
        } else if (i == 2) {
            i2 = 2131747956;
        } else {
            i2 = 2131747957;
        }
        textView.setText(ii6.M0(i2, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(bm.o());
        gzb.X(textView, eyb.A6, getResourceProvider());
        textView.setGravity(17);
        TextView m = dt8.m(linearLayout, textView, j3f.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        if (i == 1) {
            i3 = 2131747958;
        } else if (i == 2) {
            i3 = 2131747959;
        } else {
            i3 = 2131747960;
        }
        m.setText(ii6.M0(i3, null));
        m.setTextSize(14.0f);
        gzb.X(m, eyb.s6, getResourceProvider());
        m.setGravity(17);
        linearLayout.addView(m, j3f.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final void A1(ot7 ot7Var) {
        pt7 pt7Var;
        if (!TextUtils.isEmpty(ot7Var.f) && getParentActivity() != null) {
            pt7[] pt7VarArr = this.s0;
            int length = pt7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    pt7Var = pt7VarArr[i];
                    if (pt7Var != null && (pt7Var.d.contains(ot7Var) || pt7Var.c.contains(ot7Var))) {
                        break;
                    }
                    i++;
                } else {
                    pt7Var = null;
                    break;
                }
            }
            if (pt7Var != null) {
                TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
                tL_messages_clickSponsoredMessage.random_id = ot7Var.b.random_id;
                tL_messages_clickSponsoredMessage.media = false;
                ConnectionsManager.getInstance(pt7Var.a).sendRequest(tL_messages_clickSponsoredMessage, null);
            }
            v11.t(getParentActivity(), Uri.parse(ot7Var.f), true, false, false, null, null, false, getMessagesController().n4.J2.f, false, false);
        }
    }

    @Override
    public final n55 B() {
        return getBaseSimpleGlass().f();
    }

    public final cj2 B0(Context context) {
        ?? imageView = new ImageView(context);
        imageView.f(2131624318, 130, 130, null);
        imageView.d();
        TextView textView = new TextView(context);
        textView.setText(ii6.M0(2131745440, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(bm.o());
        gzb.X(textView, eyb.A6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(ii6.M0(2131745447, null));
        textView2.setTextSize(14.0f);
        gzb.X(textView2, eyb.s6, getResourceProvider());
        textView2.setGravity(17);
        cj2 cj2Var = new cj2(context, textView, textView2, imageView);
        cj2Var.setOrientation(1);
        cj2Var.setGravity(17);
        cj2Var.setPadding(bm.M(24.0f), bm.M(12.0f), bm.M(24.0f), bm.M(12.0f));
        cj2Var.addView((View) imageView, j3f.t(130, 130, 1, 0, 0, 0, 16));
        cj2Var.addView(textView, j3f.o(-1, -2));
        cj2Var.addView(textView2, j3f.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return cj2Var;
    }

    public final it7 C0(Context context, int i) {
        jt7 jt7Var = this.b[i];
        it7 it7Var = new it7(this, context, i, new f(this, i, jt7Var, context, (byte) 7), new wf(this, i, jt7Var, (byte) 10), new qh(this, i, (byte) 15));
        it7Var.setClipToPadding(false);
        it7Var.setPadding(0, N0(), 0, O0(i));
        it7Var.k(new et7(this, i, it7Var, jt7Var));
        this.glassEngine.b(it7Var);
        return it7Var;
    }

    public final void C1(int i) {
        it7 it7Var;
        int height;
        Iterator it;
        float size;
        ot7 ot7Var;
        int i2;
        ot7 ot7Var2;
        int indexOf;
        int i3;
        pt7 pt7Var;
        int i4;
        View view;
        Integer num;
        float f;
        pt7 h0 = h0(i);
        jt7 jt7Var = this.b[i];
        if (h0 != null) {
            ArrayList arrayList = h0.d;
            ArrayList arrayList2 = h0.c;
            if (!this.h) {
                it7 it7Var2 = jt7Var.g;
                HashMap hashMap = jt7Var.J;
                if (it7Var2 != null && jt7Var.t) {
                    if ((!jt7Var.s || !jt7Var.x) && !jt7Var.v && !Y0() && (height = (it7Var = jt7Var.g).getHeight()) > 0) {
                        HashMap hashMap2 = new HashMap();
                        for (int i5 = 0; i5 < it7Var.getChildCount(); i5++) {
                            View childAt = it7Var.getChildAt(i5);
                            if (childAt instanceof fd4) {
                                fd4 fd4Var = (fd4) childAt;
                                if (fd4Var.getMessage() != null) {
                                    String H1 = H1(fd4Var.getMessage().k);
                                    hashMap2.put(H1, childAt);
                                    hashMap.put(H1, Integer.valueOf(childAt.getHeight()));
                                }
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = jt7Var.a;
                        int size2 = arrayList4.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            Object obj = arrayList4.get(i6);
                            i6++;
                            if (obj instanceof bb7) {
                                arrayList3.add(H1(((bb7) obj).k));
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
                                ot7Var = null;
                                if (arrayList2.isEmpty()) {
                                    break;
                                }
                                if (arrayList.isEmpty()) {
                                    ot7Var2 = null;
                                } else {
                                    ot7Var2 = (ot7) o40.h(i7, arrayList);
                                }
                                if (ot7Var2 == null) {
                                    indexOf = -1;
                                } else {
                                    indexOf = arrayList3.indexOf(ot7Var2.i);
                                }
                                if (ot7Var2 != null) {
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
                                int size4 = (ot7Var2 != null && jt7Var.u) ? arrayList3.size() - 1 : arrayList3.size();
                                int i11 = indexOf + 1;
                                float f3 = 0.0f;
                                while (true) {
                                    pt7Var = h0;
                                    if (i11 >= size4) {
                                        break;
                                    }
                                    View view2 = (View) hashMap2.get(arrayList3.get(i11));
                                    if (view2 == null && i11 > i8) {
                                        i4 = i2;
                                    } else {
                                        i4 = 0;
                                    }
                                    if (i4 != 0 && ot7Var2 != null) {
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
                                    if (i11 >= i10 && (ot7Var2 == null || f3 >= (height << 1))) {
                                        if (view != null) {
                                            if (view.getBottom() >= height) {
                                                break;
                                            }
                                        } else if (i4 != 0) {
                                            break;
                                        }
                                    }
                                    i11++;
                                    h0 = pt7Var;
                                }
                                i11 = -1;
                                if (i11 < 0 && ot7Var2 == null && jt7Var.u) {
                                    i11 = Math.min(i10, arrayList3.size() - 1);
                                }
                                if (i11 < 0) {
                                    break;
                                }
                                ot7 ot7Var3 = (ot7) arrayList2.remove(0);
                                ot7Var3.i = (String) arrayList3.get(i11);
                                arrayList.add(ot7Var3);
                                i7 = i2;
                                i9 = i7;
                                h0 = pt7Var;
                            }
                            i2 = i7;
                            if (i9 != 0) {
                                Z1(jt7Var);
                            }
                            if (!arrayList.isEmpty()) {
                                ot7Var = (ot7) o40.h(i2, arrayList);
                            }
                            ot7 ot7Var4 = ot7Var;
                            if (arrayList2.isEmpty()) {
                                if (ot7Var4 == null || (arrayList3.indexOf(ot7Var4.i) <= i8 && !jt7Var.u)) {
                                    J1(i);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void D0(Context context, int i) {
        jt7 jt7Var = this.b[i];
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        lt7 lt7Var = new lt7(context);
        tm0 tm0Var = this.E0;
        if (tm0Var == null) {
            j55 j55Var = new j55();
            this.a = j55Var;
            j55Var.a(getThemedColor(eyb.X5));
            tm0 tm0Var2 = new tm0(j55Var, j55Var, j55Var);
            this.E0 = tm0Var2;
            tm0Var = tm0Var2;
        }
        rm0 c = tm0Var.c(lt7Var, new km0(eyb.X5, this.resourceProvider), false);
        c.r(bm.M(8.0f));
        c.s(bm.M(22.0f));
        lt7Var.setBackground(c);
        lt7Var.setPadding(bm.M(11.0f), bm.M(11.0f), bm.M(11.0f), bm.M(11.0f));
        t9f.b(lt7Var, 0.02f, 1.2f);
        int i2 = eyb.Bi;
        int themedColor = getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(bm.M(14.0f), 0, bm.M(16.0f), 0);
        linearLayout.setDuplicateParentStateEnabled(true);
        int M = bm.M(19.0f);
        int themedColor2 = getThemedColor(eyb.xi);
        int p1 = eyb.p1(0.18f, getThemedColor(i2));
        linearLayout.setBackground(eyb.g0(M, M, M, M, themedColor2, p1, p1));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232456);
        imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
        linearLayout.addView(imageView, j3f.r(16, 16, 16));
        TextView textView = new TextView(context);
        textView.setTextSize(14.0f);
        textView.setTypeface(bm.o());
        textView.setSingleLine(true);
        textView.setTextColor(themedColor);
        textView.setText(ii6.M0(2131747942, null));
        linearLayout.addView(textView, j3f.t(-2, -2, 16, 5, 0, 0, 0));
        lt7Var.addView(linearLayout, j3f.e(-2, -1, 17));
        lt7Var.setOnClickListener(new w0(this, i, (byte) 14));
        lt7Var.setVisibility(4);
        lt7Var.setAlpha(0.0f);
        frameLayout.addView(lt7Var, j3f.e(-2, -1, 17));
        jt7Var.j = frameLayout;
        jt7Var.k = lt7Var;
        jt7Var.l = linearLayout;
        jt7Var.m = imageView;
        jt7Var.n = textView;
        jt7Var.o = Boolean.FALSE;
    }

    public final void E0(String str) {
        int i;
        HashSet g = fu7.g(this.currentAccount);
        if (g == null) {
            g = new HashSet();
        }
        if (g.add(str)) {
            fu7.o(this.currentAccount, g);
            fu7.k(this.currentAccount, null);
        }
        q0();
        boolean[] zArr = new boolean[1];
        String F02 = zdc.F0(str, zArr, null, true);
        if (zArr[0]) {
            i = 2131754349;
        } else {
            i = 2131754348;
        }
        m41.b0(this).K(2131624105, zdc.z0(bm.V2(ii6.a0(null, null, i, F02))), ii6.M0(2131745129, null), new ms7(this, (byte) 14)).j();
    }

    public final void E1(int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nt7.E1(int):void");
    }

    public final String F0(int i, bb7 bb7Var) {
        String j;
        if (i == 0 && bb7Var != null && tu7.f(this.currentAccount)) {
            TLRPC.Message message = bb7Var.k;
            tu7 tu7Var = this.o0;
            if (tu7Var.k(message) != 0 && (j = tu7Var.j(bb7Var.k)) != null && !"?".equals(j) && zdc.F0(j, null, null, false) != null) {
                return j;
            }
        }
        return null;
    }

    public final void F1(gw1 gw1Var, int i, bb7 bb7Var) {
        he4 G0 = G0(i, bb7Var, "open_post", null);
        fe4 fe4Var = G0.f;
        if (fe4Var != null) {
            gw1Var.Kb = new c01(fe4Var, new int[]{G0.d}, bb7Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        gw1Var.Lb = G0;
    }

    public final he4 G0(int i, bb7 bb7Var, String str, String str2) {
        long j;
        int f1;
        String str3;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-bb7.B0(bb7Var.k)));
        long B0 = bb7.B0(bb7Var.k);
        if (M0 != null && !M0.min) {
            j = M0.access_hash;
        } else {
            j = 0;
        }
        jt7[] jt7VarArr = this.b;
        Integer num = (Integer) jt7VarArr[i].e.get(H1(bb7Var.k));
        if (num != null) {
            f1 = num.intValue();
        } else {
            f1 = bb7Var.f1();
        }
        if (i == 2) {
            str3 = "search";
        } else if (i == 1) {
            str3 = "added";
        } else {
            str3 = "feed";
        }
        return new he4(B0, j, f1, str, str2, str3, (fe4) jt7VarArr[i].d.get(H1(bb7Var.k)), ee4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final c8 G1(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, boolean z2, int i, String str, Runnable runnable) {
        c8 c8Var = new c8(0, this.resourceProvider, getParentActivity(), z, z2);
        c8Var.k(str, i, null);
        c8Var.setMinimumWidth(160);
        c8Var.setOnClickListener(new fy5(this, runnable, (byte) 15));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        return c8Var;
    }

    @Override
    public final void H() {
        x0();
        rs1 rs1Var = this.x;
        if (rs1Var != null) {
            w1(rs1Var.getCurrentPosition());
        }
    }

    public final LinearLayout H0(int i, Runnable runnable, Runnable runnable2) {
        boolean z;
        int i2;
        int i3;
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(bm.M(220.0f));
        linearLayout.setMinimumHeight(bm.M(64.0f));
        int themedColor = getThemedColor(eyb.z8);
        int themedColor2 = getThemedColor(eyb.y8);
        int themedColor3 = getThemedColor(eyb.C5);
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
            linearLayout2.addView(imageView, j3f.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            if (z) {
                i3 = 2131747947;
            } else {
                i3 = 2131747940;
            }
            textView.setText(ii6.M0(i3, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, j3f.t(-2, -2, 1, 0, 3, 0, 0));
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
            linearLayout2.setOnClickListener(new yy2(z, runnable, runnable2, (byte) 2));
            linearLayout.addView(linearLayout2, j3f.l(1.0f, 0, -1));
        }
        return linearLayout;
    }

    public final int I0(int i) {
        jt7 jt7Var = this.b[i];
        it7 it7Var = jt7Var.g;
        int i2 = -1;
        if (it7Var != null && it7Var.getChildCount() != 0) {
            int round = Math.round(P0(i));
            for (int i3 = 0; i3 < jt7Var.g.getChildCount(); i3++) {
                View childAt = jt7Var.g.getChildAt(i3);
                jt7Var.g.getClass();
                int T = RecyclerView.T(childAt);
                if (T >= 0 && childAt.getBottom() > bm.M(1.0f) + round && (i2 < 0 || T < i2)) {
                    i2 = T;
                }
            }
        }
        return i2;
    }

    public final void I1(he4 he4Var) {
        this.b0.b();
        String i = ee4.i(this.currentAccount);
        if (i != null) {
            ee4.e.postRunnable(new xd4(i, he4Var, (byte) 0));
        }
    }

    public final void J1(int i) {
        pt7 h0 = h0(i);
        if (h0 != null && !this.h) {
            int i2 = this.classGuid;
            ls7 ls7Var = new ls7(this, i, (byte) 1);
            if (!h0.g && !h0.h && h0.c.isEmpty()) {
                h0.g = true;
                TL_feed.TL_feed_getSponsoredMessages tL_feed_getSponsoredMessages = new TL_feed.TL_feed_getSponsoredMessages();
                tL_feed_getSponsoredMessages.for_you = h0.b;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(h0.a);
                int sendRequestTyped = connectionsManager.sendRequestTyped(tL_feed_getSponsoredMessages, new tc((byte) 0), new ch7(h0, ls7Var, (byte) 2));
                if (i2 != 0) {
                    connectionsManager.bindRequestToGuid(sendRequestTyped, i2);
                }
            }
        }
    }

    public final void K0() {
        boolean z;
        if (mj7.s1(this.currentAccount).a4.getBoolean("news_pinch_done", false)) {
            return;
        }
        mj7.s1(this.currentAccount).a4.edit().putBoolean("news_pinch_done", true).apply();
        this.w0 = true;
        if (this.V.b > 0.5f) {
            z = true;
        } else {
            z = false;
        }
        this.x0 = z;
        jt7[] jt7VarArr = this.b;
        Z1(jt7VarArr[0]);
        Z1(jt7VarArr[1]);
    }

    public final void K1(int i) {
        TLRPC.Message message;
        if (i != 0 && i != 1) {
            return;
        }
        jt7 jt7Var = this.b[i];
        am7 messagesStorage = getMessagesStorage();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = jt7Var.a;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            if (obj instanceof bb7) {
                i2++;
                if (i2 > 300) {
                    break;
                }
                bb7 bb7Var = (bb7) obj;
                ArrayList arrayList3 = (ArrayList) jt7Var.c.get(bb7Var);
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    int size2 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList3.get(i4);
                        i4++;
                        bb7 bb7Var2 = (bb7) obj2;
                        if (bb7Var2 != null && (message = bb7Var2.k) != null) {
                            arrayList.add(message);
                        }
                    }
                } else {
                    TLRPC.Message message2 = bb7Var.k;
                    if (message2 != null) {
                        arrayList.add(message2);
                    }
                }
            }
        }
        TL_feed.FeedPosition feedPosition = jt7Var.G;
        TL_feed.FeedPosition feedPosition2 = jt7Var.H;
        messagesStorage.getClass();
        messagesStorage.a.b(new be7(messagesStorage, i, new ArrayList(arrayList), feedPosition, feedPosition2, (byte) 23));
    }

    public final int L0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nt7.L0():int");
    }

    public final void L1(int i) {
        jt7 jt7Var;
        it7 it7Var;
        if (i >= 0) {
            jt7[] jt7VarArr = this.b;
            if (i < jt7VarArr.length && (it7Var = (jt7Var = jt7VarArr[i]).g) != null) {
                if (it7Var.g3.K0() < 2) {
                    jt7Var.g.D0(0);
                    return;
                }
                this.Y[i] = null;
                l27 l27Var = jt7Var.h;
                if (l27Var == null) {
                    it7 it7Var2 = jt7Var.g;
                    l27Var = new l27(it7Var2, it7Var2.g3);
                    jt7Var.h = l27Var;
                    l27Var.h = new js7(this);
                    l27Var.i = new cz3(this, (byte) 1);
                }
                l27Var.e(1);
                jt7Var.h.d(0, 0, false, false);
            }
        }
    }

    public final void M0(int i, bb7 bb7Var, ArrayList arrayList) {
        String sb;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-bb7.B0(bb7Var.k)));
        if (TextUtils.isEmpty(bf2.K(M0, false))) {
            sb = null;
        } else {
            String K = bf2.K(getMessagesController().M0(Long.valueOf(-bb7.B0(bb7Var.k))), false);
            String l = o40.l(new StringBuilder("https://"), getMessagesController().P2, "/");
            if (!TextUtils.isEmpty(K)) {
                StringBuilder p = dt8.p(l, K, "/");
                p.append(bb7Var.f1());
                sb = p.toString();
            } else {
                StringBuilder m = o40.m(l, "c/");
                m.append(-bb7.B0(bb7Var.k));
                m.append("/");
                m.append(bb7Var.f1());
                sb = m.toString();
            }
        }
        una unaVar = new una(getParentActivity(), arrayList, null, bf2.V(M0), sb, false, this.resourceProvider);
        unaVar.j2 = new kq(this, i, bb7Var, (byte) 10);
        showDialog(unaVar);
    }

    public final void M1(String str) {
        boolean z;
        if (!str.equals(this.R)) {
            this.R = str;
            jt7[] jt7VarArr = this.b;
            jt7 jt7Var = jt7VarArr[2];
            ms7 ms7Var = this.S;
            if (ms7Var != null) {
                bm.r(ms7Var);
            }
            this.S = null;
            jt7Var.a.clear();
            jt7Var.b.clear();
            jt7Var.c.clear();
            jt7Var.d.clear();
            u0(2);
            jt7Var.e.clear();
            jt7Var.p = null;
            jt7Var.t = false;
            jt7Var.v = false;
            jt7Var.u = false;
            jt7Var.w = false;
            Z1(jt7Var);
            if (this.N && !TextUtils.isEmpty(this.R)) {
                z = true;
            } else {
                z = false;
            }
            if (this.O != z) {
                this.O = z;
                it7 it7Var = jt7VarArr[2].g;
                l0(this.x, !z);
                l0(it7Var, z);
                if (z) {
                    it7Var.A0(0);
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
                duration.addUpdateListener(new ps7(this, (byte) 1));
                duration.start();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            ms7 ms7Var2 = new ms7(this, (byte) 1);
            this.S = ms7Var2;
            bm.g3(ms7Var2, 500L);
        }
    }

    public final int N0() {
        int i;
        cva cvaVar = this.simpleActionBar;
        if (cvaVar == null) {
            return a.getCurrentActionBarHeight();
        }
        if (cvaVar.getOccupyStatusBar()) {
            i = bm.m;
        } else {
            i = 0;
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + i;
    }

    public final float N1(int i) {
        it7 it7Var;
        View m;
        int M = bm.M(48.0f);
        if (i < 0 || i >= 2 || (it7Var = this.b[i].g) == null || it7Var.getChildCount() == 0) {
            return 0.0f;
        }
        if (it7Var.g3.K0() > 0 || (m = it7Var.g3.m(0)) == null || (it7Var.W1 && m.getTranslationY() == 0.0f)) {
            return M;
        }
        return Math.max(0.0f, Math.min(M, it7Var.getPaddingTop() - m.getY()));
    }

    public final int O0(int i) {
        int i2;
        int i3 = this.H;
        if (L0() != 0) {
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

    public final void O1(int i, bb7 bb7Var, boolean z) {
        String str;
        if (z) {
            str = "feed.likePost";
        } else {
            str = "feed.dislikePost";
        }
        I1(G0(i, bb7Var, str, null));
        if (z) {
            zu2.u(null, 2131747946, m41.b0(this), 2131624110, 36);
            return;
        }
        fu7.m(this.currentAccount, -bb7.B0(bb7Var.k), new ns7(this, (byte) 4), true);
        jt7 jt7Var = this.b[i];
        if (jt7Var.a.remove(bb7Var)) {
            jt7Var.c.remove(bb7Var);
            Z1(jt7Var);
        }
        zu2.u(null, 2131747939, m41.b0(this), 2131624109, 36);
    }

    public final float P0(int i) {
        float N1 = N1(i);
        int N0 = N0() - bm.M(9.0f);
        return Math.max(N0(), ((bm.M(48.0f) + N0) - bm.M(4.0f)) - N1);
    }

    public final void P1(boolean z, boolean z2) {
        jt7[] jt7VarArr;
        float f;
        if (this.U != z) {
            this.U = z;
            Arrays.fill(this.B0, -1);
            b2(true);
            mj7.e1().edit().putBoolean("news_expanded", z).apply();
            R0();
            int i = 0;
            while (true) {
                jt7VarArr = this.b;
                if (i >= jt7VarArr.length) {
                    break;
                }
                ft7[] ft7VarArr = this.Y;
                if (!z2) {
                    ft7VarArr[i] = v0(i);
                } else {
                    ft7 ft7Var = ft7VarArr[i];
                    if (ft7Var != null) {
                        ft7Var.d = false;
                    }
                }
                i++;
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            for (kt7 kt7Var : this.W.values()) {
                kt7Var.a(f);
            }
            this.V.a(f);
            if (!mj7.s1(this.currentAccount).a4.getBoolean("news_pinch_done", false) && !this.w0) {
                for (int i2 = 0; i2 < 2; i2++) {
                    Z1(jt7VarArr[i2]);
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
        a2(false);
    }

    public final int Q0() {
        int i;
        cva cvaVar = this.simpleActionBar;
        if (cvaVar != null && cvaVar.getOccupyStatusBar()) {
            i = bm.m;
        } else {
            i = 0;
        }
        return ((a.getCurrentActionBarHeight() - bm.M(48.0f)) / 2) + i;
    }

    public final void Q1(boolean z) {
        if (getParentLayout() != null) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof zp6) {
                    ((zp6) eVar).F.a(z, true);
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
        ofFloat.addUpdateListener(new ps7(this, (byte) 0));
        this.G.setDuration(350L);
        this.G.setInterpolator(f73.h);
        this.G.start();
        c2(0, true);
        c2(1, true);
        a2(true);
    }

    @Override
    public final View S() {
        return this.fragmentView;
    }

    public final void S1(pc4 pc4Var) {
        boolean z;
        final ot7 ad = pc4Var.getAd();
        if (ad != null) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = ad.b;
            String str = ad.f;
            if (this.fragmentView != null) {
                final t06 L = t06.L(this, pc4Var);
                t06 M = L.M();
                c8 c8Var = null;
                M.b(2131232067, ii6.M0(2131753742, null), new uo1(L, (byte) 0), false);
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
                        public final nt7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            ot7 ot7Var = ad;
                            t06 t06Var = L;
                            nt7 nt7Var = this.b;
                            switch (b) {
                                case 0:
                                    t06Var.v();
                                    nt7Var.A1(ot7Var);
                                    return;
                                default:
                                    nt7Var.n1(t06Var, ot7Var);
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
                    M.b(2131232098, str3, new xs7(this, ad, (byte) 0), false);
                }
                String str4 = ad.h;
                if (str4 != null) {
                    M.b(2131232195, str4, new xs7(this, ad, (byte) 1), false);
                }
                L.b(2131232098, ii6.M0(2131744808, null), new j20(L, M, (byte) 6), false);
                L.k();
                L.b(2131232113, ii6.M0(2131751726, null), new xs7(this, ad, (byte) 2), false);
                int i = 4;
                L.b(2131232195, ii6.M0(2131754939, null), new ms7(this, (byte) 4), false);
                if (tL_sponsoredMessage.can_report) {
                    L.b(2131232078, ii6.M0(2131745870, null), new Runnable(this) {
                        public final nt7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            ot7 ot7Var = ad;
                            t06 t06Var = L;
                            nt7 nt7Var = this.b;
                            switch (b) {
                                case 0:
                                    t06Var.v();
                                    nt7Var.A1(ot7Var);
                                    return;
                                default:
                                    nt7Var.n1(t06Var, ot7Var);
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
                if (!tL_sponsoredMessage.can_report) {
                    i = 3;
                }
                int M3 = bm.M(16.0f) + bm.M(8.0f) + (M2 * i);
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                int N0 = N0() + iArr[1];
                int M4 = bm.M(72.0f) + ((this.fragmentView.getRootView().getHeight() - iArr[1]) - this.fragmentView.getHeight()) + this.H;
                int width = pc4Var.getWidth();
                float f = width;
                float d = e37.d((((this.fragmentView.getRootView().getHeight() - N0) - M4) - M3) - bm.M(16.0f), pc4Var.getHeight(), (width - bm.M(16.0f)) / f, 0.3f);
                float M5 = bm.M(22.0f) / d;
                R0();
                L.Z(new gt7(M5, d, getThemedColor(eyb.X5)));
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
                L.W = N0;
                L.X = M4;
                L.o0 = true;
                L.g0 = true;
                L.T = (byte) 3;
                L.d0(((1.0f - d) * f) / 2.0f, 0.0f);
                L.c0();
            }
        }
    }

    public final void T1() {
        cva cvaVar;
        View backButton;
        int i;
        it7 it7Var;
        if (!this.h && (this.fragmentView instanceof FrameLayout) && (cvaVar = this.simpleActionBar) != null && (backButton = cvaVar.getBackButton()) != null && backButton.getVisibility() == 0 && backButton.isAttachedToWindow()) {
            vm5 vm5Var = this.z0;
            if (vm5Var != null) {
                vm5Var.f(true);
            }
            vm5 vm5Var2 = new vm5(getParentActivity(), 1);
            vm5Var2.q(true);
            vm5Var2.d = 3500L;
            vm5Var2.U = true;
            vm5Var2.e = true;
            vm5Var2.r(12.0f);
            vm5Var2.n(11.0f, 7.15f, 11.0f, 6.85f);
            vm5Var2.v(14.0f);
            vm5Var2.g1 = bm.O(16.0f);
            vm5Var2.E = bm.O(7.0f);
            vm5Var2.F = bm.O(6.0f);
            vm5Var2.h1 = bm.O(2.5f);
            vm5Var2.i1 = bm.O(4.0f);
            this.z0 = vm5Var2;
            vm5Var2.setPadding(Math.round(this.simpleActionBar.getLeft() + backButton.getLeft()), 0, bm.M(8.0f), 0);
            rs1 rs1Var = this.x;
            if (rs1Var != null) {
                i = rs1Var.getCurrentPosition();
            } else {
                i = 0;
            }
            jt7 jt7Var = this.b[i];
            if (Build.VERSION.SDK_INT >= 31 && (it7Var = jt7Var.g) != null) {
                vm5Var2.V0 = it7Var;
                vm5Var2.invalidate();
            } else {
                vm5Var2.l(getBaseSimpleGlass().c);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ii6.M0(2131747924, null));
            spannableStringBuilder.setSpan(new fic(bm.o()), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append('\n').append((CharSequence) ii6.M0(2131747923, null));
            vm5Var2.u(spannableStringBuilder);
            vm5Var2.r0 = new gl7(this, vm5Var2, (byte) 9);
            ((FrameLayout) this.fragmentView).addView(vm5Var2, j3f.e(-1, 150, 55));
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            backButton.getLocationInWindow(iArr);
            this.fragmentView.getLocationInWindow(iArr2);
            float scaleX = ((backButton.getScaleX() * backButton.getWidth()) / 2.0f) + (iArr[0] - iArr2[0]);
            float height = backButton.getHeight() + (iArr[1] - iArr2[1]);
            vm5Var2.p(0.0f, scaleX - vm5Var2.getPaddingLeft());
            vm5Var2.setTranslationY((height - bm.O(1.67f)) + bm.M(4.0f));
            vm5Var2.w();
        }
    }

    public final xm0 U0(boolean z) {
        float f;
        float f2;
        xm0 xm0Var = new xm0(this.resourceProvider);
        xm0Var.e = new qs7((byte) 0);
        xm0Var.d(285212672, 117440511);
        xm0Var.c(536870912, 301989887);
        xm0Var.b(536870912, 83886079);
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
        xm0Var.n = O;
        xm0Var.r = O2;
        float O3 = bm.O(0.4f);
        float O4 = bm.O(0.4f);
        xm0Var.f = O3;
        xm0Var.h = O4;
        return xm0Var;
    }

    public final int U1() {
        byte b = this.i0;
        if (b != 0) {
            return b;
        }
        if (!mj7.s1(this.currentAccount).a4.getBoolean("news_src_archive_answered", false) && fu7.b(this.currentAccount) > 0) {
            return 1;
        }
        if (mj7.s1(this.currentAccount).a4.getBoolean("news_src_folders_answered", false) || fu7.d(this.currentAccount).isEmpty()) {
            return 0;
        }
        return 2;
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
            if (obj instanceof bb7) {
                long B0 = bb7.B0(((bb7) obj).k);
                if (hashSet2.add(Long.valueOf(B0)) && fu7.h(this.currentAccount, B0)) {
                    hashSet.add(Long.valueOf(B0));
                }
            }
        }
        return hashSet;
    }

    public final void W0() {
        wb wbVar = this.C0;
        if (wbVar != null && wbVar.getVisibility() == 0) {
            this.C0.setVisibility(8);
            this.C0.setBackground(null);
            Q1(true);
        }
    }

    public final void W1(int i) {
        it7 it7Var;
        if (!this.h && !this.N) {
            if (i == 0 || i == 1) {
                rs1 rs1Var = this.x;
                if (rs1Var == null || rs1Var.getCurrentPosition() == i) {
                    jt7 jt7Var = this.b[i];
                    HashSet hashSet = jt7Var.f;
                    if (!hashSet.isEmpty() && (it7Var = jt7Var.g) != null && it7Var.getChildCount() != 0) {
                        it7 it7Var2 = jt7Var.g;
                        int round = Math.round(P0(i));
                        int height = it7Var2.getHeight() - it7Var2.getPaddingBottom();
                        View m = it7Var2.g3.m(0);
                        if (m == null || m.getTop() < round - bm.M(1.0f)) {
                            int i2 = -1;
                            if (it7Var2.canScrollVertically(-1)) {
                                for (int i3 = 0; i3 < it7Var2.getChildCount(); i3++) {
                                    View childAt = it7Var2.getChildAt(i3);
                                    int T = RecyclerView.T(childAt);
                                    if (T >= 0 && childAt.getTop() >= round - bm.M(1.0f) && childAt.getBottom() <= bm.M(1.0f) + height && (i2 < 0 || T < i2)) {
                                        i2 = T;
                                    }
                                }
                                if (i2 >= 0) {
                                    HashSet hashSet2 = new HashSet();
                                    for (int i4 = 0; i4 < i2; i4++) {
                                        iic G = it7Var2.h3.G(i4);
                                        if (G != null) {
                                            Object obj = G.H;
                                            if (obj instanceof bb7) {
                                                String H1 = H1(((bb7) obj).k);
                                                if (hashSet.contains(H1)) {
                                                    hashSet2.add(H1);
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
    public final boolean X(MotionEvent motionEvent, boolean z) {
        int[] iArr;
        if (!b1(z)) {
            jt7[] jt7VarArr = this.b;
            int length = jt7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    it7 it7Var = jt7VarArr[i].g;
                    if (dt8.B(it7Var) && it7Var.v3) {
                        break;
                    }
                    i++;
                } else if (motionEvent.getPointerCount() <= 1) {
                    if (!this.O) {
                        rs1 rs1Var = this.x;
                        if (rs1Var != null && this.simpleActionBar != null && !rs1Var.r()) {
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

    public final boolean X0(int i) {
        if (i != 2 || !TextUtils.isEmpty(this.R)) {
            jt7 jt7Var = this.b[i];
            if ((i == 2 || jt7Var.B) && jt7Var.a.isEmpty()) {
                if (i == 2 || !jt7Var.x) {
                    if (jt7Var.s || !jt7Var.t) {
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
        jt7 jt7Var;
        it7 it7Var;
        tu7 tu7Var;
        if (i == 0 && tu7.f(this.currentAccount) && (it7Var = (jt7Var = this.b[i]).g) != null && it7Var.h3 != null) {
            int K0 = it7Var.g3.K0();
            int M0 = jt7Var.g.g3.M0();
            if (K0 >= 0) {
                int size = jt7Var.g.h3.E.size();
                while (true) {
                    tu7Var = this.o0;
                    if (K0 > M0 || K0 >= size) {
                        break;
                    }
                    iic G = jt7Var.g.h3.G(K0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof bb7) {
                            TLRPC.Message message = ((bb7) obj).k;
                            int i2 = tu7Var.a;
                            if (tu7.d(message) && tu7.f(i2) && !tu7Var.l) {
                                ru7.b(i2).c(new ou7(tu7Var, message, (byte) 1));
                            }
                        }
                    }
                    K0++;
                }
                int i3 = 0;
                for (int i4 = M0 + 1; i4 < size && i3 < 12; i4++) {
                    iic G2 = jt7Var.g.h3.G(i4);
                    if (G2 != null) {
                        Object obj2 = G2.H;
                        if (obj2 instanceof bb7) {
                            TLRPC.Message message2 = ((bb7) obj2).k;
                            int i5 = tu7Var.a;
                            if (tu7.d(message2) && tu7.f(i5) && !tu7Var.l) {
                                String g = tu7.g(message2);
                                if (!tu7Var.c.containsKey(g) && !tu7Var.d.containsKey(g)) {
                                    ru7.b(i5).c(new ou7(tu7Var, message2, (byte) 0));
                                }
                            }
                            i3++;
                        }
                    }
                }
            }
        }
    }

    public final boolean Y0() {
        if (!this.V.b()) {
            for (kt7 kt7Var : this.W.values()) {
                if (kt7Var.b()) {
                    return true;
                }
            }
            for (kt7 kt7Var2 : this.X.values()) {
                if (kt7Var2.b()) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public final void Z1(jt7 jt7Var) {
        it7 it7Var = jt7Var.g;
        if (it7Var != null) {
            it7Var.h3.O(true);
        }
        if (jt7Var.g != null && tu7.f(this.currentAccount)) {
            int i = 0;
            while (true) {
                jt7[] jt7VarArr = this.b;
                if (i < jt7VarArr.length) {
                    if (jt7VarArr[i] == jt7Var) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                jt7Var.g.post(new ls7(this, i, (byte) 0));
            }
        }
    }

    public final boolean a1(int i, bb7 bb7Var) {
        float f;
        kt7 kt7Var = (kt7) this.W.get(D1(i, bb7Var));
        if (kt7Var != null) {
            f = kt7Var.b;
        } else {
            f = this.V.b;
        }
        if (f > 0.5f) {
            return true;
        }
        return false;
    }

    public final void a2(boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nt7.a2(boolean):void");
    }

    public final boolean b1(boolean z) {
        it7 it7Var;
        jt7 jt7Var;
        if (ii6.a0 == z) {
            boolean z2 = this.O;
            jt7[] jt7VarArr = this.b;
            if (z2) {
                jt7Var = jt7VarArr[2];
            } else {
                rs1 rs1Var = this.x;
                if (rs1Var != null) {
                    jt7Var = jt7VarArr[rs1Var.getCurrentPosition()];
                } else {
                    it7Var = null;
                    if (!dt8.B(it7Var) && it7Var.p3) {
                        return true;
                    }
                }
            }
            it7Var = jt7Var.g;
            return !dt8.B(it7Var) ? false : false;
        }
        return false;
    }

    public final void b2(boolean z) {
        int i;
        eb9 eb9Var;
        jva jvaVar = this.M;
        if (jvaVar != null) {
            if (this.U) {
                i = 2131747953;
            } else {
                i = 2131747950;
            }
            jvaVar.setContentDescription(ii6.M0(i, null));
            hb9 iconView = this.M.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.t0 == null) {
                eb9 eb9Var2 = new eb9(2131624091, bm.M(24.0f), bm.M(24.0f));
                eb9Var2.N(iconView);
                eb9Var2.F(true);
                eb9Var2.h = true;
                eb9Var2.G(0);
                this.t0 = eb9Var2;
                eb9 eb9Var3 = new eb9(2131624088, bm.M(24.0f), bm.M(24.0f));
                eb9Var3.N(iconView);
                eb9Var3.F(true);
                eb9Var3.h = true;
                eb9Var3.G(0);
                this.u0 = eb9Var3;
            }
            if (this.U) {
                eb9Var = this.u0;
            } else {
                eb9Var = this.t0;
            }
            if (z && (Build.VERSION.SDK_INT < 26 || ValueAnimator.areAnimatorsEnabled())) {
                this.t0.I(0);
                this.u0.I(0);
                iconView.setImageDrawable(eb9Var);
                eb9Var.start();
                return;
            }
            eb9Var.stop();
            eb9Var.J(eb9Var.e[0] - 1, false, false);
            iconView.setImageDrawable(eb9Var);
        }
    }

    public final void c1(it7 it7Var) {
        this.n0 = null;
        if (this.b[1].g != it7Var) {
            return;
        }
        it7Var.h3.O(false);
        it7Var.A0(0);
        it7Var.setTranslationY(bm.M(12.0f));
        it7Var.animate().alpha(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(f73.h).withEndAction(null).start();
        this.glassEngine.g();
    }

    public final void c2(int r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nt7.c2(int, boolean):void");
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new oy5(this, (byte) 11));
        iva D = this.simpleActionBar.D();
        this.T = D;
        if (this.U) {
            i = 2131232460;
        } else {
            i = 2131232462;
        }
        this.M = D.a(1, i);
        b2(false);
        this.simpleActionBar.setBackButtonImage(2131232461);
        this.simpleActionBar.setBackButtonContentDescription(ii6.M0(2131747934, null));
        FrameLayout t86Var = new t86((byte) 5, context, this);
        js7 js7Var = new js7(this);
        WeakHashMap weakHashMap = trc.a;
        lrc.i(t86Var, js7Var);
        int i2 = eyb.X5;
        gzb.h(i2, getResourceProvider(), t86Var);
        this.fragmentView = t86Var;
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        rs1 rs1Var = new rs1((byte) 4, context, this);
        this.x = rs1Var;
        rs1Var.setAllowDisallowInterceptTouch(false);
        this.x.setAdapter(new ko0((byte) 3, context, this));
        t86Var.addView(this.x, j3f.e(-1, -1, 119));
        jt7[] jt7VarArr = this.b;
        jt7VarArr[2].g = C0(context, 2);
        jt7VarArr[2].g.setAlpha(0.0f);
        jt7VarArr[2].g.setVisibility(8);
        t86Var.addView(jt7VarArr[2].g, j3f.c(-1.0f, -1));
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        rs1 rs1Var2 = this.x;
        cva cvaVar = this.simpleActionBar;
        ayb aybVar = this.resourceProvider;
        baseSimpleGlass.n = t86Var;
        baseSimpleGlass.o = rs1Var2;
        baseSimpleGlass.a.c(rs1Var2);
        baseSimpleGlass.l(t86Var, cvaVar, aybVar);
        this.simpleActionBar.setButtonsGlassColorProvider(U0(false));
        getBaseSimpleGlass().p = new nh0(this, t86Var, (byte) 7);
        getBaseSimpleGlass().o = null;
        dt7 dt7Var = new dt7(this, context);
        this.L = dt7Var;
        dt7Var.setImportantForAccessibility(2);
        t86Var.addView(this.L, t86Var.indexOfChild(this.simpleActionBar), j3f.e(-1, 0, 48));
        bm3 bm3Var = new bm3(context, this.resourceProvider, (byte) 1);
        bm3Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        bm3Var.setPivotX(0.0f);
        bm3Var.setPivotY(0.0f);
        String M0 = ii6.M0(2131745476, null);
        n7 n7Var = bm3Var.r;
        n7Var.setHint(M0);
        n7Var.setContentDescription(ii6.M0(2131745476, null));
        rm0 c = getBaseSimpleGlass().c.c(bm3Var, null, false);
        c.q(U0(false));
        bm3Var.setupBlurredBackground(c);
        bm3Var.setBlurredBackgroundVisibility(0.0f);
        n7Var.setOnFocusChangeListener(new cu0(this, (byte) 15));
        bm3Var.setCloseButtonOnClickListener(new ms7(this, (byte) 0));
        bm3Var.setCloseButtonHideDuration(80L);
        n7Var.addTextChangedListener(new qm6(this, (byte) 5));
        this.E = bm3Var;
        t86Var.addView(bm3Var, t86Var.indexOfChild(this.L), j3f.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        ?? gk4Var = new gk4(context, this.resourceProvider);
        rm0 c2 = getBaseSimpleGlass().c.c(gk4Var, null, false);
        c2.q(U0(true));
        c2.s(bm.M(18.0f));
        c2.r(bm.M(6.666f));
        gk4Var.setBlurredBackground(c2);
        gk4Var.setPadding(0, bm.M(7.0f), 0, bm.M(7.0f));
        gk4Var.setDelegate(new w64(this));
        gk4Var.a(0, 0, ii6.M0(2131747949, null));
        gk4Var.a(1, 1, ii6.M0(2131754355, null));
        gk4Var.G.setItemAnimator(null);
        gk4Var.J.f();
        gk4Var.j(1.0f, 0);
        this.y = gk4Var;
        this.simpleActionBar.addView((View) gk4Var, j3f.e(-2, -2, 1));
        tm0 tm0Var = this.E0;
        if (tm0Var == null) {
            j55 j55Var = new j55();
            this.a = j55Var;
            j55Var.a(getThemedColor(i2));
            tm0 tm0Var2 = new tm0(j55Var, j55Var, j55Var);
            this.E0 = tm0Var2;
            tm0Var = tm0Var2;
        }
        k09 k09Var = new k09(context);
        this.I = k09Var;
        rm0 c3 = tm0Var.c(k09Var, new km0(i2, this.resourceProvider), false);
        c3.r(bm.M(8.0f));
        c3.s(bm.M(22.0f));
        this.I.setBackground(c3);
        t9f.b(this.I, 0.02f, 1.2f);
        o61 o61Var = new o61(this.resourceProvider, context, true);
        this.J = o61Var;
        o61Var.setUseWrapContent(true);
        this.J.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        this.J.setRoundRadius(19);
        this.J.i(ii6.M0(2131747935, null), false, true);
        this.J.setShowZero(true);
        this.J.setStateListAnimator(null);
        this.I.addView(this.J, j3f.e(-2, -1, 17));
        this.I.setOnClickListener(new ks7(this, (byte) 0));
        t86Var.addView(this.I, j3f.e(-2, 60, 81));
        this.K = null;
        a2(false);
        s1();
        setBulletinDelegate(new dz(this, (byte) 14));
        int currentPosition = this.x.getCurrentPosition();
        int i3 = this.f0;
        if (currentPosition != i3) {
            this.g0 = true;
            this.x.setPosition(i3);
            this.g0 = false;
        }
        return t86Var;
    }

    public final void d1(int r29, defpackage.jt7 r30, android.content.Context r31, java.util.ArrayList r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nt7.d1(int, jt7, android.content.Context, java.util.ArrayList):void");
    }

    public final void d2(int i) {
        FrameLayout frameLayout;
        if ((i != 0 && i != 1) || (frameLayout = this.b[i].j) == null) {
            return;
        }
        frameLayout.setTranslationY(P0(i) - bm.M(4.0f));
    }

    @Override
    public final void didReceivedNotification(int r12, int r13, java.lang.Object... r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nt7.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e1(int r29, defpackage.jt7 r30, defpackage.iic r31, android.view.View r32, java.lang.Float r33, java.lang.Float r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nt7.e1(int, jt7, iic, android.view.View, java.lang.Float, java.lang.Float):void");
    }

    public final void e2(int i) {
        jt7 jt7Var;
        int f1;
        String str;
        jt7 jt7Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        it7 it7Var = jt7Var2.g;
        int i2 = 0;
        while (it7Var != null && i2 < it7Var.getChildCount()) {
            View childAt = it7Var.getChildAt(i2);
            if (childAt instanceof fd4) {
                fd4 fd4Var = (fd4) childAt;
                if (fd4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    bb7 message = fd4Var.getMessage();
                    float y = childAt.getY() + it7Var.getTranslationY();
                    fe4 fe4Var = (fe4) jt7Var2.d.get(H1(message.k));
                    long B0 = bb7.B0(message.k);
                    Integer num = (Integer) jt7Var2.e.get(H1(message.k));
                    if (num != null) {
                        f1 = num.intValue();
                    } else {
                        f1 = message.f1();
                    }
                    int i3 = f1;
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = it7Var.getPaddingTop();
                    jt7Var = jt7Var2;
                    float height2 = it7Var.getHeight() - Math.max(it7Var.getPaddingBottom(), this.P);
                    if (fe4Var == null) {
                        fe4Var = F0;
                    }
                    bb7 message2 = fd4Var.getMessage();
                    if (!a1(i, message2)) {
                        str = "card";
                    } else {
                        kt7 kt7Var = (kt7) this.X.get(D1(i, message2));
                        if (fd4Var.U && fd4Var.C0 > fd4Var.D0 && (kt7Var == null || kt7Var.b < 1.0f)) {
                            str = "cut";
                        } else {
                            str = "whole";
                        }
                    }
                    ge4 a = mwe.a(B0, i3, j, y, height, paddingTop, height2, new fe4(fe4Var.a, fe4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    jt7Var2 = jt7Var;
                }
            }
            jt7Var = jt7Var2;
            i2++;
            jt7Var2 = jt7Var;
        }
        this.Z[i].a.d(arrayList);
    }

    public final java.lang.Boolean f1(final int r21, defpackage.iic r22, android.view.View r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nt7.f1(int, iic, android.view.View):java.lang.Boolean");
    }

    public final void f2() {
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
            float U1 = bm.U1(N1(currentPosition), N1(i), abs);
            float N0 = (N0() - bm.M(9.0f)) - U1;
            float Q0 = Q0();
            this.E.setTranslationY(bm.U1(N0, Q0, this.F));
            this.x.setTranslationY((Q0 - N0) * this.F);
            float U12 = bm.U1(1.0f - (U1 / bm.M(48.0f)), 1.0f, this.F);
            this.E.setAlpha(U12);
            bm3 bm3Var = this.E;
            int i4 = 4;
            if (U12 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            bm3Var.setVisibility(i2);
            this.E.setBlurredBackgroundVisibility(this.F);
            bm3 bm3Var2 = this.E;
            if (this.F > 0.0f) {
                f = bm.M(1.0f);
            } else {
                f = 0.0f;
            }
            bm3Var2.setTranslationZ(f);
            float f3 = 1.0f - this.F;
            bt7 bt7Var = this.y;
            if (bt7Var != null) {
                bt7Var.setAlpha(f3);
            }
            iva ivaVar = this.T;
            if (ivaVar != null) {
                ivaVar.setAlpha(f3);
                iva ivaVar2 = this.T;
                if (f3 > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
                ivaVar2.setVisibility(i3);
                cva cvaVar = this.simpleActionBar;
                if (cvaVar != null) {
                    cvaVar.setMenuPillAlpha(f3);
                }
            }
            cva cvaVar2 = this.simpleActionBar;
            if (cvaVar2 != null) {
                view = cvaVar2.getBackButton();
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
            d2(0);
            d2(1);
        }
    }

    public final void g1() {
        int L0 = L0();
        if (L0 == 2) {
            if (this.i0 == 0) {
                if (this.n0 == null) {
                    this.n0 = V1();
                }
                HashSet hashSet = new HashSet();
                ArrayList d = fu7.d(this.currentAccount);
                int size = d.size();
                int i = 0;
                while (i < size) {
                    Object obj = d.get(i);
                    i++;
                    hashSet.add(Integer.valueOf(((ri7) obj).a));
                }
                HashSet hashSet2 = new HashSet(this.j0);
                hashSet2.retainAll(hashSet);
                fu7.n(this.currentAccount, hashSet, hashSet2);
                this.i0 = (byte) 2;
                Z1(this.b[1]);
                a2(true);
                fu7.l(this.currentAccount, new ns7(this, (byte) 1));
            }
        } else if (L0 == 3) {
            n0(true);
        } else if (!this.f) {
            HashSet hashSet3 = this.d;
            if (!hashSet3.isEmpty() && !hashSet3.equals(this.e)) {
                this.f = true;
                a2(true);
                TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = new TL_feed.TL_feed_setInterestCategories();
                tL_feed_setInterestCategories.category_ids.addAll(hashSet3);
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_setInterestCategories, new ds7(this, tL_feed_setInterestCategories, (byte) 1)), this.classGuid);
            }
        }
    }

    public final pt7 h0(int i) {
        boolean z;
        if (i >= 0) {
            pt7[] pt7VarArr = this.s0;
            if (i < pt7VarArr.length) {
                if (pt7VarArr[i] == null) {
                    int i2 = this.currentAccount;
                    if (i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    pt7VarArr[i] = new pt7(i2, z);
                }
                return pt7VarArr[i];
            }
            return null;
        }
        return null;
    }

    public final void h1(TLObject tLObject) {
        if (this.h) {
            return;
        }
        this.n = false;
        boolean z = tLObject instanceof TL_feed.TL_interestCategories;
        jt7[] jt7VarArr = this.b;
        if (!z) {
            this.r = true;
            Z1(jt7VarArr[0]);
            return;
        }
        TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
        int i = this.currentAccount;
        fu7 e = fu7.e(i);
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
        Z1(jt7VarArr[0]);
    }

    public final void i1(org.telegram.tgnet.TLObject r19, defpackage.jt7 r20, int r21, java.lang.String r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nt7.i1(org.telegram.tgnet.TLObject, jt7, int, java.lang.String, boolean):void");
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final n55 j() {
        return getBaseSimpleGlass().e();
    }

    public final boolean j0(jt7 jt7Var, bb7 bb7Var, int i) {
        TLRPC.Message message = bb7Var.k;
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = bb7.B0(message) + ":" + message.id;
            HashSet hashSet = jt7Var.b;
            ArrayList arrayList = jt7Var.a;
            if (hashSet.add(str)) {
                if (jt7Var == this.b[2]) {
                    bb7Var.O5(this.R, true);
                }
                HashMap hashMap = jt7Var.e;
                String H1 = H1(message);
                int i2 = message.id;
                Integer num = (Integer) hashMap.get(H1);
                if (num == null || i2 < num.intValue()) {
                    hashMap.put(H1, Integer.valueOf(i2));
                }
                if (message.grouped_id != 0) {
                    long B0 = bb7.B0(bb7Var.k);
                    long j = bb7Var.k.grouped_id;
                    int i3 = 0;
                    while (true) {
                        IdentityHashMap identityHashMap = jt7Var.c;
                        if (i3 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i3);
                        if (obj instanceof bb7) {
                            bb7 bb7Var2 = (bb7) obj;
                            TLRPC.Message message2 = bb7Var2.k;
                            if (message2.grouped_id == j && bb7.B0(message2) == B0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(bb7Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = jo4.t(bb7Var2);
                                }
                                arrayList2.add(bb7Var);
                                Collections.sort(arrayList2, new os7((byte) 0));
                                if (TextUtils.isEmpty(bb7Var2.k.message) && !TextUtils.isEmpty(bb7Var.k.message)) {
                                    identityHashMap.remove(bb7Var2);
                                    arrayList.set(i3, bb7Var);
                                } else {
                                    bb7Var = bb7Var2;
                                }
                                identityHashMap.put(bb7Var, arrayList2);
                                return true;
                            }
                        }
                        i3++;
                    }
                }
                if (i < 0) {
                    arrayList.add(bb7Var);
                    return true;
                }
                arrayList.add(i, bb7Var);
                return true;
            }
        }
        return false;
    }

    public final void j1(TLObject tLObject, jt7 jt7Var, int i) {
        int i2;
        int i3;
        boolean z;
        ArrayList arrayList;
        it7 it7Var;
        View view;
        if (!this.h) {
            if (tLObject instanceof TL_feed.FeedMessages) {
                fu7.a(this.currentAccount, fu7.p((TL_feed.FeedMessages) tLObject));
            }
            jt7Var.C = false;
            HashSet hashSet = jt7Var.f;
            ArrayList arrayList2 = jt7Var.a;
            if (!jt7Var.s || !jt7Var.x) {
                boolean T0 = T0(jt7Var);
                Long l = null;
                if (T0 && (it7Var = jt7Var.g) != null) {
                    if (it7Var.getChildCount() > 0) {
                        i2 = jt7Var.g.g3.K0();
                        if (i2 >= 0) {
                            view = jt7Var.g.g3.m(i2);
                        } else {
                            view = null;
                        }
                        if (view != null) {
                            i3 = view.getTop() - jt7Var.g.getPaddingTop();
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
                                r0(jt7Var, Collections.singletonList(message), new fe4(l, i5, "preview"));
                                int size2 = arrayList.size();
                                if (k0(jt7Var, message, i4)) {
                                    if (arrayList.size() > size2) {
                                        i4++;
                                    }
                                    arrayList3.add(H1(message));
                                }
                            } else {
                                arrayList = arrayList2;
                                if (feedItem2 instanceof TL_feed.TL_feedItemMessageGroup) {
                                    ArrayList<TLRPC.Message> arrayList6 = ((TL_feed.TL_feedItemMessageGroup) feedItem2).messages;
                                    if (arrayList6 != null) {
                                        i5++;
                                        r0(jt7Var, arrayList6, new fe4(l, i5, "preview"));
                                    }
                                    TLRPC.Message B1 = B1(arrayList6);
                                    int size3 = arrayList.size();
                                    if (k0(jt7Var, B1, i4)) {
                                        if (arrayList.size() > size3) {
                                            i4++;
                                        }
                                        if (B1 != null) {
                                            arrayList3.add(H1(B1));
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
                                            if (message3 != B1) {
                                                k0(jt7Var, message3, i4);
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
                            Y1(jt7Var);
                            K1(0);
                            it7 it7Var2 = jt7Var.g;
                            if (it7Var2 != null) {
                                it7Var2.h3.O(false);
                                if (T0 && i2 >= 0) {
                                    jt7Var.g.g3.g1(i2 + i4, i3);
                                }
                                jt7Var.g.post(new ms7(this, (byte) 5));
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i != 1 && (tLObject instanceof TL_feed.TL_feedMessages)) {
                        TL_feed.TL_feedMessages tL_feedMessages = (TL_feed.TL_feedMessages) tLObject;
                        t0(tL_feedMessages.users, tL_feedMessages.chats);
                        TL_feed.FeedPosition feedPosition = tL_feedMessages.read_max_position;
                        if (feedPosition != null && Z0(feedPosition, jt7Var.H)) {
                            jt7Var.H = tL_feedMessages.read_max_position;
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
                                    if (jt7Var.b.contains(bb7.B0(message5) + ":" + message5.id)) {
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
                            jt7Var.E = true;
                            c2(1, true);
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
                            if (k0(jt7Var, message7, i9)) {
                                if (arrayList2.size() > size7) {
                                    i9++;
                                }
                                arrayList9.add(H1(message7));
                            }
                        }
                        if (i9 > 0) {
                            if (T0 && jt7Var.H == null) {
                                hashSet.addAll(arrayList9);
                            }
                            Y1(jt7Var);
                            K1(1);
                            it7 it7Var3 = jt7Var.g;
                            if (it7Var3 != null) {
                                it7Var3.h3.O(false);
                                if (T0 && i2 >= 0) {
                                    jt7Var.g.g3.g1(i2 + i9, i3);
                                }
                                jt7Var.g.post(new ms7(this, (byte) 6));
                                return;
                            }
                            return;
                        }
                        c2(1, true);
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

    public final boolean k0(jt7 jt7Var, TLRPC.Message message, int i) {
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            HashSet hashSet = jt7Var.b;
            if (!hashSet.contains(bb7.B0(message) + ":" + message.id)) {
                return j0(jt7Var, new bb7(this.currentAccount, message, false, false), i);
            }
        }
        return false;
    }

    public final gd4 k1(Context context, boolean z) {
        return new gd4(this.resourceProvider, context, !z);
    }

    public final void l1(TLObject tLObject, TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories) {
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
            TL_feed.TL_interestCategories f = fu7.f(i);
            if (f != null) {
                f.selected = new ArrayList<>(arrayList);
                fu7.e(i).r(i);
            }
            this.s = true;
            jt7[] jt7VarArr = this.b;
            for (int size = jt7VarArr[0].a.size() - 1; size >= 0; size--) {
                if (jt7VarArr[0].a.get(size) instanceof TL_feed.TL_feedItemInterestCategories) {
                    jt7VarArr[0].a.remove(size);
                }
            }
            Z1(jt7VarArr[0]);
            e41 Q = m41.b0(this).Q(2131623990, 36, ii6.M0(2131747943, null));
            i31 i31Var = Q.e;
            Q.l = true;
            i31Var.pillStyle = true;
            i31Var.f();
            if (i31Var instanceof l31) {
                int themedColor = getThemedColor(eyb.qj);
                ((l31) i31Var).a.setColorFilter(new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, Color.red(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.green(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.blue(themedColor), 0.33333334f, 0.33333334f, 0.33333334f, 0.0f, 0.0f}));
            }
            Q.j();
        } else {
            l4c.x(null, 2131747944, m41.b0(this), null);
        }
        a2(true);
    }

    public final void m0(boolean z) {
        if (this.i0 != 0) {
            return;
        }
        if (this.n0 == null) {
            this.n0 = V1();
        }
        int i = this.currentAccount;
        if (!mj7.s1(i).a4.getBoolean("news_src_archive_answered", false)) {
            mj7.s1(i).a4.edit().putBoolean("news_src_archive_answered", true).apply();
        }
        fu7 e = fu7.e(i);
        e.a = z;
        e.q(i);
        if (U1() != 2) {
            this.i0 = (byte) 1;
        }
        this.m0 = false;
        Z1(this.b[1]);
        fu7.l(this.currentAccount, new ns7(this, (byte) 1));
    }

    public final void m1() {
        hk5.U0(getParentActivity(), this, this.resourceProvider, null);
    }

    public final void n0(boolean z) {
        if (this.q0) {
            return;
        }
        if (z) {
            fu7.o(this.currentAccount, this.r0);
        }
        int i = this.currentAccount;
        if (!mj7.s1(i).a4.getBoolean("news_tr_answered", false)) {
            mj7.s1(i).a4.edit().putBoolean("news_tr_answered", true).apply();
        }
        fu7 e = fu7.e(i);
        e.d = z;
        e.q(i);
        this.q0 = true;
        Z1(this.b[0]);
        a2(true);
        if (z) {
            fu7.k(this.currentAccount, new ns7(this, (byte) 0));
        } else {
            bm.g3(new ms7(this, (byte) 3), 420L);
        }
        q0();
    }

    public final void n1(t06 t06Var, ot7 ot7Var) {
        t06Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = ot7Var.b;
            m41 b0 = m41.b0(this);
            ayb aybVar = this.resourceProvider;
            ms7 ms7Var = new ms7(this, (byte) 7);
            xs7 xs7Var = new xs7(this, ot7Var, (byte) 3);
            int i2 = pk9.r1;
            if (parentActivity == null) {
                return;
            }
            TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
            byte[] bArr = tL_sponsoredMessage.random_id;
            tL_messages_reportSponsoredMessage.random_id = bArr;
            tL_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_reportSponsoredMessage, new m75(parentActivity, aybVar, 0L, bArr, xs7Var, b0, ms7Var, i));
        }
    }

    public final void o0(int i) {
        View m;
        float V0;
        float V02;
        float max;
        ft7 ft7Var = this.Y[i];
        it7 it7Var = this.b[i].g;
        if (ft7Var != null && it7Var != null && (m = it7Var.g3.m(ft7Var.e)) != null) {
            boolean z = ft7Var.h;
            kt7 kt7Var = this.V;
            if (z) {
                float V03 = V0(m, -1.0f);
                float f = ft7Var.i - (ft7Var.j * V03);
                float f2 = ft7Var.k;
                if (f2 >= 1.0f) {
                    max = 0.0f;
                } else {
                    max = Math.max(0.0f, Math.min(1.0f, (kt7Var.a - f2) / (1.0f - f2)));
                }
                float f3 = ft7Var.n;
                float f4 = 1.0f - max;
                V0 = f3 - (Math.max(0.0f, f3 - ft7Var.l) * f4);
                float f5 = ft7Var.o;
                float max2 = (Math.max(0.0f, ft7Var.m - f5) * f4) + f5;
                if (f + V03 > max2) {
                    f = max2 - V03;
                }
                if (f >= V0) {
                    V0 = f;
                }
            } else {
                if (!ft7Var.d) {
                    ft7Var.b = Math.round(V02) - ((ft7Var.f + ft7Var.g) - (V0(m, kt7Var.b) / 2.0f));
                    ft7Var.d = true;
                }
                V0 = ((ft7Var.f + ft7Var.g) - (V0(m, -1.0f) / 2.0f)) + ft7Var.b;
            }
            ft7Var.a = V0;
            ft7Var.c = true;
            it7Var.g3.g1(ft7Var.e, Math.round(V0) - it7Var.getPaddingTop());
        }
    }

    public final void o1() {
        if (this.q0) {
            return;
        }
        this.p0 = true;
        HashSet hashSet = this.r0;
        hashSet.clear();
        HashSet g = fu7.g(this.currentAccount);
        if (g == null) {
            g = fu7.c(this.currentAccount);
        }
        hashSet.addAll(g);
        hashSet.remove(tu7.l(this.currentAccount));
        Z1(this.b[0]);
        a2(true);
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
        gr5 gr5Var = this.parentLayout;
        if (gr5Var != null && ((ActionBarLayout) gr5Var).v()) {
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
        getNotificationCenter().b(this, sv7.Q);
        getNotificationCenter().b(this, 1);
        getNotificationCenter().b(this, sv7.R);
        getNotificationCenter().b(this, sv7.S);
        getNotificationCenter().b(this, sv7.r);
        boolean z = fu7.e(this.currentAccount).c;
        this.f0 = z ? 1 : 0;
        if (!z || z) {
            wl4[] wl4VarArr = this.D0;
            if (wl4VarArr[z ? 1 : 0] == null) {
                jt7 jt7Var = this.b[z ? 1 : 0];
                if (!jt7Var.A && !jt7Var.B) {
                    int i2 = this.currentAccount;
                    Object obj = new Object();
                    am7 a0 = am7.a0(i2);
                    a0.a.b(new wc5(a0, z ? 1 : 0, new sr0(i2, obj, (byte) 3), (byte) 16));
                    wl4VarArr[z ? 1 : 0] = obj;
                }
            }
        }
        if (tu7.f(this.currentAccount)) {
            Utilities.e.b(new fp3((byte) 20));
        }
        r1();
        int i3 = this.currentAccount;
        ConnectionsManager.getInstance(i3).sendRequest(new TL_feed.TL_feed_getSettings(), new nx0(i3, (byte) 3));
        while (true) {
            de4[] de4VarArr = this.Z;
            if (i >= de4VarArr.length) {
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
            de4VarArr[i] = new de4(i4, str);
            i++;
        }
        bm.g3(this.a0, 100L);
        String i5 = ee4.i(this.currentAccount);
        if (i5 != null) {
            ee4.e.postRunnable(new ix2(i5, (byte) 1));
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        de4[] de4VarArr;
        jt7[] jt7VarArr;
        HashMap hashMap = this.A0;
        for (mt7 mt7Var : hashMap.values()) {
            getFileLoader().f(mt7Var.b);
        }
        hashMap.clear();
        W0();
        this.h = true;
        bm.r(this.a0);
        ne4 ne4Var = this.b0;
        ne4Var.e &= ne4Var.d;
        ne4Var.b();
        for (de4 de4Var : this.Z) {
            de4Var.a.b(false);
            de4Var.a();
        }
        nza nzaVar = this.V.c;
        if (nzaVar != null) {
            nzaVar.d();
        }
        for (kt7 kt7Var : this.W.values()) {
            nza nzaVar2 = kt7Var.c;
            if (nzaVar2 != null) {
                nzaVar2.d();
            }
        }
        for (kt7 kt7Var2 : this.X.values()) {
            nza nzaVar3 = kt7Var2.c;
            if (nzaVar3 != null) {
                nzaVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity != null) {
            launchActivity.g1.d.remove(this);
        }
        ms7 ms7Var = this.S;
        if (ms7Var != null) {
            bm.r(ms7Var);
        }
        getNotificationCenter().n(this, sv7.Q);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, sv7.R);
        getNotificationCenter().n(this, sv7.S);
        getNotificationCenter().n(this, sv7.r);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (jt7 jt7Var : this.b) {
            vs7 vs7Var = jt7Var.I;
            if (vs7Var != null) {
                bm.r(vs7Var);
                jt7Var.I.run();
            }
            jt7Var.g = null;
            jt7Var.h = null;
            jt7Var.i = null;
            jt7Var.j = null;
            jt7Var.k = null;
            jt7Var.l = null;
            jt7Var.m = null;
            jt7Var.n = null;
            jt7Var.o = null;
            jt7Var.p = null;
            jt7Var.q = null;
        }
    }

    @Override
    public final void onResume() {
        rs1 rs1Var;
        super.onResume();
        gr5 gr5Var = this.parentLayout;
        if (gr5Var == null || !((ActionBarLayout) gr5Var).v()) {
            W0();
        }
        x0();
        if (this.d0 && (rs1Var = this.x) != null) {
            w1(rs1Var.getCurrentPosition());
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            j55 j55Var = this.a;
            if (j55Var != null) {
                j55Var.a(getThemedColor(eyb.X5));
            }
            bm3 bm3Var = this.E;
            if (bm3Var != null) {
                bm3Var.updateColors();
            }
            getThemedColor(eyb.h6);
            for (int i = 0; i < 2; i++) {
                jt7 jt7Var = this.b[i];
                int i2 = eyb.Bi;
                int themedColor = getThemedColor(i2);
                TextView textView = jt7Var.n;
                if (textView != null) {
                    textView.setTextColor(themedColor);
                }
                ImageView imageView = jt7Var.m;
                if (imageView != null) {
                    imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                }
                LinearLayout linearLayout = jt7Var.l;
                if (linearLayout != null) {
                    int M = bm.M(19.0f);
                    int themedColor2 = getThemedColor(eyb.xi);
                    int p1 = eyb.p1(0.18f, getThemedColor(i2));
                    linearLayout.setBackground(eyb.g0(M, M, M, M, themedColor2, p1, p1));
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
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
        wb wbVar = this.C0;
        if (wbVar != null && wbVar.getVisibility() == 0) {
            wb wbVar2 = this.C0;
            if (z) {
                f = 1.0f - f;
            }
            wbVar2.setAlpha(f);
        }
    }

    @Override
    public final void p(pdd pddVar) {
        int i = pddVar.a.f(8).d;
        if (this.P == i) {
            return;
        }
        this.P = i;
        a2(false);
    }

    public final void p0(int i, wl4 wl4Var) {
        if (!this.h) {
            jt7 jt7Var = this.b[i];
            jt7Var.A = false;
            jt7Var.B = true;
            vl7 vl7Var = (vl7) wl4Var.b;
            if (vl7Var != null && ((ArrayList) wl4Var.c) != null && jt7Var.a.isEmpty() && !((ArrayList) wl4Var.c).isEmpty()) {
                ArrayList arrayList = (ArrayList) wl4Var.c;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    j0(jt7Var, (bb7) obj, -1);
                }
                jt7Var.G = vl7Var.d;
                jt7Var.H = vl7Var.e;
                jt7Var.t = true;
                it7 it7Var = jt7Var.g;
                if (it7Var != null) {
                    it7Var.h3.O(false);
                    jt7Var.g.post(new ls7(this, i, (byte) 4));
                }
                w1(i);
            } else if (!jt7Var.t) {
                t1(i, false);
            } else if (jt7Var.D) {
                w1(i);
            }
        }
    }

    public final void p1(String str) {
        if (str.equals(tu7.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.r0;
        if (equals) {
            w5f.b(this, vd4.P, tu7.l(this.currentAccount), new HashSet(hashSet), null, new ns7(this, (byte) 7));
            return;
        }
        if (!hashSet.remove(str)) {
            hashSet.add(str);
        }
        Z1(this.b[0]);
        a2(true);
    }

    public final void q0() {
        jt7[] jt7VarArr;
        for (jt7 jt7Var : this.b) {
            if (jt7Var.g != null) {
                for (int i = 0; i < jt7Var.g.getChildCount(); i++) {
                    View childAt = jt7Var.g.getChildAt(i);
                    if (childAt instanceof fd4) {
                        ((fd4) childAt).D(true);
                    }
                }
            }
        }
        X1(0);
    }

    public final void q1() {
        this.glassEngine.g();
    }

    public final void r1() {
        if (!this.h && !mj7.s1(this.currentAccount).a4.getBoolean("news_src_archive_answered", false)) {
            mj7 messagesController = getMessagesController();
            if (!messagesController.V1.get(1) && messagesController.W0(1).size() < 1000) {
                boolean z = messagesController.W1.get(1);
                boolean z2 = !z;
                if (!z || !messagesController.X1.get(1)) {
                    messagesController.d3(1, -1, 100, z2, null);
                }
            }
        }
    }

    public final void s0(he4 he4Var, boolean z, String str) {
        boolean z2;
        if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b0.a(he4Var, z, z2);
        ee4.c(this.currentAccount, he4Var, str);
    }

    public final void s1() {
        if (!this.n && !this.h) {
            this.n = true;
            this.r = false;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new TL_feed.TL_feed_getInterestCategories(), new rs7(this, (byte) 0)), this.classGuid);
        }
    }

    public final void t0(ArrayList arrayList, ArrayList arrayList2) {
        getMessagesController().k4(arrayList, false);
        getMessagesController().d4(arrayList2, false);
        getMessagesStorage().q1(arrayList, arrayList2, true, true);
    }

    public final void t1(int i, boolean z) {
        TL_feed.TL_feed_getForYou tL_feed_getForYou;
        TL_feed.FeedPosition feedPosition;
        ct7 ct7Var;
        jt7 jt7Var = this.b[i];
        if (!this.h) {
            if (jt7Var.s) {
                jt7Var.w |= z;
            } else if (z || !jt7Var.u) {
                if (i == 2) {
                    if (!TextUtils.isEmpty(this.R)) {
                        if (!z && (this.S != null || !jt7Var.t)) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                String str = this.R;
                jt7Var.x = z;
                jt7Var.y = z;
                boolean z2 = true;
                if (z) {
                    jt7Var.f.clear();
                    jt7Var.E = false;
                    if (i == 0 || i == 1) {
                        jt7Var.F = System.currentTimeMillis();
                        c2(i, true);
                    }
                } else if (!jt7Var.t && (i == 0 || i == 1)) {
                    jt7Var.F = System.currentTimeMillis();
                }
                if (z && (ct7Var = jt7Var.i) != null) {
                    ct7Var.setRefreshing(true);
                }
                jt7Var.s = true;
                jt7Var.v = false;
                Z1(jt7Var);
                if (z) {
                    J1(i);
                }
                if (i != 0 && i != 2) {
                    TL_feed.TL_feed_getFeed tL_feed_getFeed = new TL_feed.TL_feed_getFeed();
                    tL_feed_getFeed.limit = 30;
                    if (z) {
                        feedPosition = null;
                    } else {
                        feedPosition = jt7Var.G;
                    }
                    tL_feed_getFeed.offset_position = feedPosition;
                    tL_feed_getForYou = tL_feed_getFeed;
                } else {
                    TL_feed.TL_feed_getForYou tL_feed_getForYou2 = new TL_feed.TL_feed_getForYou();
                    tL_feed_getForYou2.limit = 30;
                    if (i == 2) {
                        tL_feed_getForYou2.query = str;
                    }
                    if (i != 0 || !z || !jt7Var.z) {
                        z2 = false;
                    }
                    tL_feed_getForYou2.refresh = z2;
                    jt7Var.z = false;
                    tL_feed_getForYou = tL_feed_getForYou2;
                }
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getForYou, new bh7(this, jt7Var, i, str, z)), this.classGuid);
            }
        }
    }

    public final void u0(int i) {
        this.B0[i] = -1;
        jt7 jt7Var = this.b[i];
        Iterator it = this.A0.entrySet().iterator();
        while (it.hasNext()) {
            mt7 mt7Var = (mt7) ((Map.Entry) it.next()).getValue();
            if (mt7Var.c == i) {
                ArrayList arrayList = jt7Var.a;
                bb7 bb7Var = mt7Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        if (arrayList.get(i2) == bb7Var) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(mt7Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void u1(int i) {
        if (i == 0 || i == 1) {
            jt7 jt7Var = this.b[i];
            if (!jt7Var.A && !jt7Var.B && !this.h) {
                jt7Var.A = true;
                wl4[] wl4VarArr = this.D0;
                wl4 wl4Var = wl4VarArr[i];
                wl4VarArr[i] = null;
                wl4 wl4Var2 = wl4Var;
                if (wl4Var == null) {
                    int i2 = this.currentAccount;
                    Object obj = new Object();
                    am7 a0 = am7.a0(i2);
                    a0.a.b(new wc5(a0, i, new sr0(i2, obj, (byte) 3), (byte) 16));
                    wl4Var2 = obj;
                }
                if (wl4Var2.a) {
                    p0(i, wl4Var2);
                } else {
                    wl4Var2.d = new wc5(this, i, wl4Var2, (byte) 19);
                }
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final ft7 v0(int i) {
        int T;
        it7 it7Var = this.b[i].g;
        if (it7Var != null && it7Var.getChildCount() != 0 && it7Var.canScrollVertically(-1)) {
            float height = (it7Var.getHeight() - it7Var.getPaddingBottom()) / 2.0f;
            for (int i2 = 0; i2 < it7Var.getChildCount(); i2++) {
                View childAt = it7Var.getChildAt(i2);
                if (childAt.getTop() <= height && childAt.getBottom() >= height && (T = RecyclerView.T(childAt)) != -1) {
                    ?? obj = new Object();
                    obj.e = T;
                    obj.f = height;
                    obj.g = ((childAt.getBottom() + childAt.getTop()) / 2.0f) - height;
                    return obj;
                }
            }
            return null;
        }
        return null;
    }

    public final void v1(jt7 jt7Var) {
        it7 it7Var;
        int i;
        int i2;
        if (!this.h && (it7Var = jt7Var.g) != null) {
            int K0 = it7Var.g3.K0();
            int M0 = jt7Var.g.g3.M0();
            if (K0 >= 0) {
                TLRPC.Message message = null;
                while (K0 <= M0) {
                    iic G = jt7Var.g.h3.G(K0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof bb7) {
                            TLRPC.Message message2 = ((bb7) obj).k;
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
                    if (Z0(feedPosition, jt7Var.H)) {
                        jt7Var.H = feedPosition;
                        am7 messagesStorage = getMessagesStorage();
                        messagesStorage.a.b(new gj7(messagesStorage, jt7Var.G, jt7Var.H, (byte) 5));
                        c2(1, true);
                        vs7 vs7Var = jt7Var.I;
                        if (vs7Var != null) {
                            bm.r(vs7Var);
                        }
                        vs7 vs7Var2 = new vs7(this, jt7Var, (byte) 1);
                        jt7Var.I = vs7Var2;
                        bm.g3(vs7Var2, 500L);
                    }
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
            jt7[] jt7VarArr = this.b;
            if (jt7VarArr[i].g != null) {
                if (i == 1 && jt7VarArr[1].E) {
                    z1(1);
                } else {
                    L1(i);
                }
            }
        }
    }

    public final void w0(int i, bb7 bb7Var) {
        String j;
        String str;
        boolean z;
        int i2;
        TLRPC.Message message;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        tu7 tu7Var = this.o0;
        if (i == 0 && bb7Var != null && tu7Var.k(bb7Var.k) == 2 && (j = tu7Var.j(bb7Var.k)) != null && !"?".equals(j)) {
            jfc jfcVar = getMessagesController().l4;
            String l = tu7.l(this.currentAccount);
            jfcVar.getClass();
            StringBuilder sb = new StringBuilder("opened ");
            String str2 = null;
            if (bb7Var == null) {
                str = null;
            } else {
                str = bb7.B0(bb7Var.k) + "_" + bb7Var.f1();
            }
            e37.u(sb, str, " ", j, ">");
            sb.append(l);
            sb.append(" text=");
            if (bb7Var != null && bb7Var.k.translatedText != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append(" tlang=");
            if (bb7Var != null) {
                str2 = bb7Var.k.translatedToLanguage;
            }
            sb.append(str2);
            sb.append(" edit=");
            if (bb7Var == null) {
                i2 = 0;
            } else {
                i2 = bb7Var.k.edit_date;
            }
            sb.append(i2);
            Log.d("NEWSTR", sb.toString());
            if (bb7Var != null && bb7Var.k != null && !TextUtils.isEmpty(j) && !TextUtils.isEmpty(l) && !j.equals(l) && (tL_textWithEntities = (message = bb7Var.k).translatedText) != null && !TextUtils.isEmpty(tL_textWithEntities.text) && l.equals(message.translatedToLanguage)) {
                long B0 = bb7.B0(bb7Var.k);
                ?? obj = new Object();
                obj.a = message.edit_date;
                obj.b = j;
                obj.c = l;
                obj.d = message.translatedText;
                synchronized (jfcVar.w) {
                    jfcVar.w.put(B0 + "_" + message.id, obj);
                }
                Log.d("NEWSTR", "premium=" + jfcVar.getUserConfig().p() + " chatTr=" + jfcVar.r() + " avail=" + jfcVar.v(B0) + " hasSetting=" + jfcVar.a.indexOfKey(B0) + " hidden=" + jfcVar.z(B0) + " restricted=" + jfcVar.w(j) + " chatTo=" + jfcVar.m(B0));
                if (jfcVar.getUserConfig().p() && jfcVar.r() && jfcVar.v(B0) && jfcVar.a.indexOfKey(B0) < 0 && !jfcVar.z(B0) && !jfcVar.w(j)) {
                    synchronized (jfcVar) {
                        jfcVar.b.add(Long.valueOf(B0));
                        jfcVar.e.put(Long.valueOf(B0), j);
                        if (!l.equals(jfcVar.m(B0))) {
                            jfcVar.d.put(Long.valueOf(B0), l);
                        }
                        jfcVar.a.put(B0, Boolean.TRUE);
                    }
                    jfcVar.I();
                    ArrayList arrayList = (ArrayList) jfcVar.n.U.f(B0);
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj2 = arrayList.get(i3);
                            i3++;
                            bb7 bb7Var2 = (bb7) obj2;
                            if (bb7Var2 != null && jfcVar.a(bb7Var2.k) && bb7Var2.k6(false)) {
                                sv7.f(jfcVar.currentAccount).k(2, 0);
                            }
                        }
                    }
                    sv7.f(jfcVar.currentAccount).k(134, Long.valueOf(B0), Boolean.TRUE);
                }
            }
        }
    }

    public final void w1(int i) {
        TL_feed.TL_feed_getFeed tL_feed_getFeed;
        if (!this.h) {
            if (i == 0 || i == 1) {
                jt7[] jt7VarArr = this.b;
                jt7 jt7Var = jt7VarArr[i];
                if (!jt7Var.B) {
                    jt7Var.D = true;
                } else if (!T0(jt7Var)) {
                    jt7Var.D = false;
                    jt7Var.F = System.currentTimeMillis();
                } else if (!jt7Var.s && !jt7Var.C) {
                    long currentTimeMillis = System.currentTimeMillis();
                    if (i == 0) {
                        long j = jt7Var.F;
                        if (j != 0 && currentTimeMillis >= j && currentTimeMillis - j < 600000) {
                            jt7Var.D = false;
                            return;
                        }
                    }
                    jt7Var.D = false;
                    jt7Var.F = currentTimeMillis;
                    if (!this.h) {
                        if (i == 0 || i == 1) {
                            jt7 jt7Var2 = jt7VarArr[i];
                            if (!jt7Var2.C && !jt7Var2.s) {
                                jt7Var2.C = true;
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
                                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getFeed, new xh7(this, jt7Var2, i)), this.classGuid);
                            }
                        }
                    }
                } else {
                    jt7Var.D = false;
                }
            }
        }
    }

    public final void x0() {
        jt7[] jt7VarArr;
        int i = this.w;
        int i2 = hoa.S0;
        if (i != i2) {
            this.w = i2;
            for (jt7 jt7Var : this.b) {
                it7 it7Var = jt7Var.g;
                if (it7Var != null) {
                    it7Var.getRecycledViewPool().a();
                    for (int i3 = 0; i3 < jt7Var.g.getChildCount(); i3++) {
                        View childAt = jt7Var.g.getChildAt(i3);
                        if (childAt instanceof fd4) {
                            fd4 fd4Var = (fd4) childAt;
                            if (fd4Var.F0 != hoa.S0) {
                                bb7 bb7Var = fd4Var.Q;
                                if (bb7Var != null) {
                                    fd4Var.x(bb7Var, fd4Var.R);
                                } else {
                                    fd4Var.a();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void x1() {
        if (!this.h) {
            y1();
            kt7 kt7Var = this.V;
            if (!kt7Var.b()) {
                Iterator it = this.W.values().iterator();
                boolean z = false;
                while (it.hasNext()) {
                    kt7 kt7Var2 = (kt7) it.next();
                    if (kt7Var2.b()) {
                        z = true;
                    } else if (kt7Var2.b == kt7Var.b) {
                        it.remove();
                    }
                }
                for (kt7 kt7Var3 : this.X.values()) {
                    z |= kt7Var3.b();
                }
                if (!z) {
                    Arrays.fill(this.Y, (Object) null);
                    jt7[] jt7VarArr = this.b;
                    for (jt7 jt7Var : jt7VarArr) {
                        it7 it7Var = jt7Var.g;
                        if (dt8.B(it7Var)) {
                            int i = it7.G3;
                            it7Var.S1();
                        }
                    }
                    for (int i2 = 0; i2 < jt7VarArr.length; i2++) {
                        E1(i2);
                        C1(i2);
                    }
                }
            }
        }
    }

    public final void y0() {
        bm3 bm3Var = this.E;
        if (bm3Var != null && this.N) {
            bm3Var.post(new da7(bm3Var, (byte) 16));
            this.E.r.getText().clear();
            bm.w1(this.E.r);
            this.E.r.clearFocus();
            this.E.setCloseButtonVisible(false);
            R1(false);
        }
    }

    public final void y1() {
        int i = 0;
        while (true) {
            jt7[] jt7VarArr = this.b;
            if (i < jt7VarArr.length) {
                it7 it7Var = jt7VarArr[i].g;
                if (it7Var != null) {
                    for (int i2 = 0; i2 < it7Var.getChildCount(); i2++) {
                        View childAt = it7Var.getChildAt(i2);
                        if (childAt instanceof fd4) {
                            ((fd4) childAt).B();
                        } else if (childAt instanceof pc4) {
                            ((pc4) childAt).p();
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

    public final void z0(String str) {
        if (bm.g(str)) {
            m41.b0(this).i(ii6.M0(2131743750, null)).j();
        }
    }

    public final void z1(int i) {
        if (i != 0 && i != 1) {
            return;
        }
        jt7 jt7Var = this.b[i];
        if (i == 1 && jt7Var.E) {
            jt7Var.E = false;
            c2(1, true);
            t1(1, true);
            return;
        }
        jt7Var.f.clear();
        c2(i, true);
        L1(i);
    }

    @Override
    public final void x() {
    }
}
