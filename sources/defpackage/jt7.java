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
public final class jt7 extends e implements vp6, kv7, bcd {
    public static final ce4 F0 = new ce4(null, 0, null);
    public final HashMap A0;
    public final int[] B0;
    public wb C0;
    public final tl4[] D0;
    public am3 E;
    public tm0 E0;
    public float F;
    public ValueAnimator G;
    public int H;
    public e09 I;
    public o61 J;
    public Boolean K;
    public zs7 L;
    public fva M;
    public boolean N;
    public boolean O;
    public int P;
    public int Q;
    public String R;
    public is7 S;
    public eva T;
    public boolean U;
    public final gt7 V;
    public final HashMap W;
    public final HashMap X;
    public final bt7[] Y;
    public final ae4[] Z;
    public g55 a;
    public final is7 a0;
    public final ft7[] b;
    public final ke4 b0;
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
    public final pu7 o0;
    public boolean p0;
    public boolean q0;
    public boolean r;
    public final HashSet r0;
    public boolean s;
    public final lt7[] s0;
    public ab9 t0;
    public ab9 u0;
    public int v0;
    public int w;
    public boolean w0;
    public rs1 x;
    public boolean x0;
    public xs7 y;
    public int y0;
    public sm5 z0;

    public jt7() {
        super(null);
        float f;
        this.b = new ft7[]{new ft7(), new ft7(), new ft7()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.w = doa.S0;
        this.R = "";
        boolean z = ij7.e1().getBoolean("news_expanded", false);
        this.U = z;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.V = new gt7(this, f, f);
        this.W = new HashMap();
        this.X = new HashMap();
        this.Y = new bt7[3];
        this.Z = new ae4[3];
        this.a0 = new is7(this, (byte) 9);
        this.b0 = new ke4(new tu3((byte) 23), new vd4(be4.i(this.currentAccount), (byte) 0));
        this.e0 = -1;
        this.j0 = new HashSet();
        this.k0 = new HashSet();
        this.l0 = 1;
        this.o0 = new pu7(this.currentAccount, new js7(this, (byte) 6));
        this.r0 = new HashSet();
        this.s0 = new lt7[2];
        this.v0 = -1;
        this.y0 = -1;
        this.A0 = new HashMap();
        this.B0 = new int[]{-1, -1, -1};
        this.D0 = new tl4[2];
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

    public static String D1(int i, xa7 xa7Var) {
        return i + "_" + xa7.B0(xa7Var.k) + "_" + xa7Var.f1();
    }

    public static String H1(TLRPC.Message message) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(xa7.B0(message));
        sb.append(":");
        if (message.grouped_id != 0) {
            valueOf = "g" + message.grouped_id;
        } else {
            valueOf = Integer.valueOf(message.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static void J0(int i, tl4 tl4Var, rl7 rl7Var, ArrayList arrayList) {
        if (rl7Var != null) {
            ArrayList arrayList2 = rl7Var.c;
            ArrayList arrayList3 = rl7Var.b;
            if (!arrayList3.isEmpty()) {
                ij7.s1(i).k4(arrayList3, true);
            }
            if (!arrayList2.isEmpty()) {
                ij7.s1(i).d4(arrayList2, true);
            }
        }
        tl4Var.b = rl7Var;
        tl4Var.c = arrayList;
        tl4Var.a = true;
        tc5 tc5Var = (tc5) tl4Var.d;
        tl4Var.d = null;
        if (tc5Var != null) {
            tc5Var.run();
        }
    }

    public static boolean S0(ft7 ft7Var) {
        ArrayList arrayList = ft7Var.a;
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

    public static boolean T0(ft7 ft7Var) {
        ArrayList arrayList = ft7Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof xa7) {
                return true;
            }
        }
        return false;
    }

    public static float V0(View view, float f) {
        int height;
        if (view instanceof cd4) {
            cd4 cd4Var = (cd4) view;
            if (f < 0.0f) {
                f = cd4Var.getProgress();
            }
            height = bm.X1(Math.max(0.0f, Math.min(1.0f, f)), cd4Var.g0, cd4Var.h0);
        } else if (view instanceof mc4) {
            mc4 mc4Var = (mc4) view;
            if (f < 0.0f) {
                f = mc4Var.getProgress();
            }
            int i = mc4Var.S.p;
            int i2 = mc4Var.T.p;
            return (1.0f - mc4Var.g0) * bm.X1(Math.max(0.0f, Math.min(1.0f, f)), i, i2);
        } else {
            height = view.getHeight();
        }
        return height;
    }

    public static void Y1(ft7 ft7Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = ft7Var.a;
            HashSet hashSet = ft7Var.b;
            if (i < arrayList.size()) {
                if ((arrayList.get(i) instanceof xa7) && (i2 = i2 + 1) > 300) {
                    int i3 = i - 1;
                    xa7 xa7Var = (xa7) arrayList.remove(i);
                    ArrayList arrayList2 = (ArrayList) ft7Var.c.remove(xa7Var);
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            xa7 xa7Var2 = (xa7) obj;
                            if (xa7Var2 != null && xa7Var2.k != null) {
                                hashSet.remove(xa7.B0(xa7Var2.k) + ":" + xa7Var2.k.id);
                            }
                        }
                    } else if (xa7Var.k != null) {
                        hashSet.remove(xa7.B0(xa7Var.k) + ":" + xa7Var.k.id);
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

    public static rxb b0(jt7 jt7Var) {
        return jt7Var.resourceProvider;
    }

    public static rxb c0(jt7 jt7Var) {
        return jt7Var.resourceProvider;
    }

    public static void i0(qd4 qd4Var, int i, HashSet hashSet) {
        String lowerCase;
        ArrayList arrayList = qd4Var.i;
        String l = pu7.l(i);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(l);
        String l2 = pu7.l(i);
        ArrayList arrayList3 = new ArrayList();
        ArrayList o = afc.o(l2);
        int size = o.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = o.get(i3);
            i3++;
            String i4 = pu7.i(((sec) obj).a);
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
            String A0 = qdc.A0(qdc.F0(str3, null, null, true));
            if (A0 == null) {
                A0 = str3;
            }
            arrayList.add(new od4(A0, str3, null));
            if (str3.equals(l) || hashSet.contains(str3)) {
                qd4Var.j.add(str3);
            }
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fi6.M0(2131747907, null).concat(" ￼"));
        ip2 ip2Var = new ip2(2131232459, 2);
        ip2Var.c(bm.M(12.0f));
        spannableStringBuilder.setSpan(ip2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        arrayList.add(new od4(spannableStringBuilder, "more", null));
    }

    public static void l0(ViewGroup viewGroup, boolean z) {
        float f;
        z97 z97Var;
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
            z97Var = null;
        } else {
            z97Var = new z97(viewGroup, (byte) 14);
        }
        interpolator.withEndAction(z97Var).start();
    }

    public static void r0(ft7 ft7Var, List list, ce4 ce4Var) {
        HashMap hashMap = ft7Var.d;
        if (ce4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(H1(message))) {
                    hashMap.put(H1(message), ce4Var);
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
        frameLayout.addView(linearLayout, x2f.e(-1, -2, 17));
        mf0 mf0Var = new mf0(context);
        linearLayout.addView(mf0Var, x2f.r(130, 130, 1));
        my6.d0(this.currentAccount).f2(mf0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        if (i == 1) {
            i2 = 2131747955;
        } else if (i == 2) {
            i2 = 2131747956;
        } else {
            i2 = 2131747957;
        }
        textView.setText(fi6.M0(i2, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(bm.o());
        xyb.X(textView, vxb.A6, getResourceProvider());
        textView.setGravity(17);
        TextView m = zs8.m(linearLayout, textView, x2f.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        if (i == 1) {
            i3 = 2131747958;
        } else if (i == 2) {
            i3 = 2131747959;
        } else {
            i3 = 2131747960;
        }
        m.setText(fi6.M0(i3, null));
        m.setTextSize(14.0f);
        xyb.X(m, vxb.s6, getResourceProvider());
        m.setGravity(17);
        linearLayout.addView(m, x2f.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final void A1(kt7 kt7Var) {
        lt7 lt7Var;
        if (!TextUtils.isEmpty(kt7Var.f) && getParentActivity() != null) {
            lt7[] lt7VarArr = this.s0;
            int length = lt7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    lt7Var = lt7VarArr[i];
                    if (lt7Var != null && (lt7Var.d.contains(kt7Var) || lt7Var.c.contains(kt7Var))) {
                        break;
                    }
                    i++;
                } else {
                    lt7Var = null;
                    break;
                }
            }
            if (lt7Var != null) {
                TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
                tL_messages_clickSponsoredMessage.random_id = kt7Var.b.random_id;
                tL_messages_clickSponsoredMessage.media = false;
                ConnectionsManager.getInstance(lt7Var.a).sendRequest(tL_messages_clickSponsoredMessage, null);
            }
            v11.t(getParentActivity(), Uri.parse(kt7Var.f), true, false, false, null, null, false, getMessagesController().n4.J2.f, false, false);
        }
    }

    @Override
    public final k55 B() {
        return getBaseSimpleGlass().f();
    }

    public final cj2 B0(Context context) {
        ?? imageView = new ImageView(context);
        imageView.f(2131624318, 130, 130, null);
        imageView.d();
        TextView textView = new TextView(context);
        textView.setText(fi6.M0(2131745440, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(bm.o());
        xyb.X(textView, vxb.A6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(fi6.M0(2131745447, null));
        textView2.setTextSize(14.0f);
        xyb.X(textView2, vxb.s6, getResourceProvider());
        textView2.setGravity(17);
        cj2 cj2Var = new cj2(context, textView, textView2, imageView);
        cj2Var.setOrientation(1);
        cj2Var.setGravity(17);
        cj2Var.setPadding(bm.M(24.0f), bm.M(12.0f), bm.M(24.0f), bm.M(12.0f));
        cj2Var.addView((View) imageView, x2f.t(130, 130, 1, 0, 0, 0, 16));
        cj2Var.addView(textView, x2f.o(-1, -2));
        cj2Var.addView(textView2, x2f.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return cj2Var;
    }

    public final et7 C0(Context context, int i) {
        ft7 ft7Var = this.b[i];
        et7 et7Var = new et7(this, context, i, new f(this, i, ft7Var, context, (byte) 7), new wf(this, i, ft7Var, (byte) 10), new qh(this, i, (byte) 15));
        et7Var.setClipToPadding(false);
        et7Var.setPadding(0, N0(), 0, O0(i));
        et7Var.k(new at7(this, i, et7Var, ft7Var));
        this.glassEngine.b(et7Var);
        return et7Var;
    }

    public final void C1(int i) {
        et7 et7Var;
        int height;
        Iterator it;
        float size;
        kt7 kt7Var;
        int i2;
        kt7 kt7Var2;
        int indexOf;
        int i3;
        lt7 lt7Var;
        int i4;
        View view;
        Integer num;
        float f;
        lt7 h0 = h0(i);
        ft7 ft7Var = this.b[i];
        if (h0 != null) {
            ArrayList arrayList = h0.d;
            ArrayList arrayList2 = h0.c;
            if (!this.h) {
                et7 et7Var2 = ft7Var.g;
                HashMap hashMap = ft7Var.J;
                if (et7Var2 != null && ft7Var.t) {
                    if ((!ft7Var.s || !ft7Var.x) && !ft7Var.v && !Y0() && (height = (et7Var = ft7Var.g).getHeight()) > 0) {
                        HashMap hashMap2 = new HashMap();
                        for (int i5 = 0; i5 < et7Var.getChildCount(); i5++) {
                            View childAt = et7Var.getChildAt(i5);
                            if (childAt instanceof cd4) {
                                cd4 cd4Var = (cd4) childAt;
                                if (cd4Var.getMessage() != null) {
                                    String H1 = H1(cd4Var.getMessage().k);
                                    hashMap2.put(H1, childAt);
                                    hashMap.put(H1, Integer.valueOf(childAt.getHeight()));
                                }
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = ft7Var.a;
                        int size2 = arrayList4.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            Object obj = arrayList4.get(i6);
                            i6++;
                            if (obj instanceof xa7) {
                                arrayList3.add(H1(((xa7) obj).k));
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
                                kt7Var = null;
                                if (arrayList2.isEmpty()) {
                                    break;
                                }
                                if (arrayList.isEmpty()) {
                                    kt7Var2 = null;
                                } else {
                                    kt7Var2 = (kt7) o40.h(i7, arrayList);
                                }
                                if (kt7Var2 == null) {
                                    indexOf = -1;
                                } else {
                                    indexOf = arrayList3.indexOf(kt7Var2.i);
                                }
                                if (kt7Var2 != null) {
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
                                int size4 = (kt7Var2 != null && ft7Var.u) ? arrayList3.size() - 1 : arrayList3.size();
                                int i11 = indexOf + 1;
                                float f3 = 0.0f;
                                while (true) {
                                    lt7Var = h0;
                                    if (i11 >= size4) {
                                        break;
                                    }
                                    View view2 = (View) hashMap2.get(arrayList3.get(i11));
                                    if (view2 == null && i11 > i8) {
                                        i4 = i2;
                                    } else {
                                        i4 = 0;
                                    }
                                    if (i4 != 0 && kt7Var2 != null) {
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
                                    if (i11 >= i10 && (kt7Var2 == null || f3 >= (height << 1))) {
                                        if (view != null) {
                                            if (view.getBottom() >= height) {
                                                break;
                                            }
                                        } else if (i4 != 0) {
                                            break;
                                        }
                                    }
                                    i11++;
                                    h0 = lt7Var;
                                }
                                i11 = -1;
                                if (i11 < 0 && kt7Var2 == null && ft7Var.u) {
                                    i11 = Math.min(i10, arrayList3.size() - 1);
                                }
                                if (i11 < 0) {
                                    break;
                                }
                                kt7 kt7Var3 = (kt7) arrayList2.remove(0);
                                kt7Var3.i = (String) arrayList3.get(i11);
                                arrayList.add(kt7Var3);
                                i7 = i2;
                                i9 = i7;
                                h0 = lt7Var;
                            }
                            i2 = i7;
                            if (i9 != 0) {
                                Z1(ft7Var);
                            }
                            if (!arrayList.isEmpty()) {
                                kt7Var = (kt7) o40.h(i2, arrayList);
                            }
                            kt7 kt7Var4 = kt7Var;
                            if (arrayList2.isEmpty()) {
                                if (kt7Var4 == null || (arrayList3.indexOf(kt7Var4.i) <= i8 && !ft7Var.u)) {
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
        ft7 ft7Var = this.b[i];
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        ht7 ht7Var = new ht7(context);
        tm0 tm0Var = this.E0;
        if (tm0Var == null) {
            g55 g55Var = new g55();
            this.a = g55Var;
            g55Var.a(getThemedColor(vxb.X5));
            tm0 tm0Var2 = new tm0(g55Var, g55Var, g55Var);
            this.E0 = tm0Var2;
            tm0Var = tm0Var2;
        }
        rm0 c = tm0Var.c(ht7Var, new km0(vxb.X5, this.resourceProvider), false);
        c.r(bm.M(8.0f));
        c.s(bm.M(22.0f));
        ht7Var.setBackground(c);
        ht7Var.setPadding(bm.M(11.0f), bm.M(11.0f), bm.M(11.0f), bm.M(11.0f));
        h9f.b(ht7Var, 0.02f, 1.2f);
        int i2 = vxb.Bi;
        int themedColor = getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(bm.M(14.0f), 0, bm.M(16.0f), 0);
        linearLayout.setDuplicateParentStateEnabled(true);
        int M = bm.M(19.0f);
        int themedColor2 = getThemedColor(vxb.xi);
        int p1 = vxb.p1(0.18f, getThemedColor(i2));
        linearLayout.setBackground(vxb.g0(M, M, M, M, themedColor2, p1, p1));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232456);
        imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
        linearLayout.addView(imageView, x2f.r(16, 16, 16));
        TextView textView = new TextView(context);
        textView.setTextSize(14.0f);
        textView.setTypeface(bm.o());
        textView.setSingleLine(true);
        textView.setTextColor(themedColor);
        textView.setText(fi6.M0(2131747942, null));
        linearLayout.addView(textView, x2f.t(-2, -2, 16, 5, 0, 0, 0));
        ht7Var.addView(linearLayout, x2f.e(-2, -1, 17));
        ht7Var.setOnClickListener(new w0(this, i, (byte) 14));
        ht7Var.setVisibility(4);
        ht7Var.setAlpha(0.0f);
        frameLayout.addView(ht7Var, x2f.e(-2, -1, 17));
        ft7Var.j = frameLayout;
        ft7Var.k = ht7Var;
        ft7Var.l = linearLayout;
        ft7Var.m = imageView;
        ft7Var.n = textView;
        ft7Var.o = Boolean.FALSE;
    }

    public final void E0(String str) {
        int i;
        HashSet g = bu7.g(this.currentAccount);
        if (g == null) {
            g = new HashSet();
        }
        if (g.add(str)) {
            bu7.o(this.currentAccount, g);
            bu7.k(this.currentAccount, null);
        }
        q0();
        boolean[] zArr = new boolean[1];
        String F02 = qdc.F0(str, zArr, null, true);
        if (zArr[0]) {
            i = 2131754349;
        } else {
            i = 2131754348;
        }
        m41.b0(this).K(2131624105, qdc.z0(bm.V2(fi6.a0(null, null, i, F02))), fi6.M0(2131745129, null), new is7(this, (byte) 14)).j();
    }

    public final void E1(int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jt7.E1(int):void");
    }

    public final String F0(int i, xa7 xa7Var) {
        String j;
        if (i == 0 && xa7Var != null && pu7.f(this.currentAccount)) {
            TLRPC.Message message = xa7Var.k;
            pu7 pu7Var = this.o0;
            if (pu7Var.k(message) != 0 && (j = pu7Var.j(xa7Var.k)) != null && !"?".equals(j) && qdc.F0(j, null, null, false) != null) {
                return j;
            }
        }
        return null;
    }

    public final void F1(gw1 gw1Var, int i, xa7 xa7Var) {
        ee4 G0 = G0(i, xa7Var, "open_post", null);
        ce4 ce4Var = G0.f;
        if (ce4Var != null) {
            gw1Var.Kb = new c01(ce4Var, new int[]{G0.d}, xa7Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        gw1Var.Lb = G0;
    }

    public final ee4 G0(int i, xa7 xa7Var, String str, String str2) {
        long j;
        int f1;
        String str3;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-xa7.B0(xa7Var.k)));
        long B0 = xa7.B0(xa7Var.k);
        if (M0 != null && !M0.min) {
            j = M0.access_hash;
        } else {
            j = 0;
        }
        ft7[] ft7VarArr = this.b;
        Integer num = (Integer) ft7VarArr[i].e.get(H1(xa7Var.k));
        if (num != null) {
            f1 = num.intValue();
        } else {
            f1 = xa7Var.f1();
        }
        if (i == 2) {
            str3 = "search";
        } else if (i == 1) {
            str3 = "added";
        } else {
            str3 = "feed";
        }
        return new ee4(B0, j, f1, str, str2, str3, (ce4) ft7VarArr[i].d.get(H1(xa7Var.k)), be4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final c8 G1(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, boolean z2, int i, String str, Runnable runnable) {
        c8 c8Var = new c8(0, this.resourceProvider, getParentActivity(), z, z2);
        c8Var.k(str, i, null);
        c8Var.setMinimumWidth(160);
        c8Var.setOnClickListener(new cy5(this, runnable, (byte) 15));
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
        int themedColor = getThemedColor(vxb.z8);
        int themedColor2 = getThemedColor(vxb.y8);
        int themedColor3 = getThemedColor(vxb.C5);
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
            linearLayout2.addView(imageView, x2f.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            if (z) {
                i3 = 2131747947;
            } else {
                i3 = 2131747940;
            }
            textView.setText(fi6.M0(i3, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, x2f.t(-2, -2, 1, 0, 3, 0, 0));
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
            linearLayout.addView(linearLayout2, x2f.l(1.0f, 0, -1));
        }
        return linearLayout;
    }

    public final int I0(int i) {
        ft7 ft7Var = this.b[i];
        et7 et7Var = ft7Var.g;
        int i2 = -1;
        if (et7Var != null && et7Var.getChildCount() != 0) {
            int round = Math.round(P0(i));
            for (int i3 = 0; i3 < ft7Var.g.getChildCount(); i3++) {
                View childAt = ft7Var.g.getChildAt(i3);
                ft7Var.g.getClass();
                int T = RecyclerView.T(childAt);
                if (T >= 0 && childAt.getBottom() > bm.M(1.0f) + round && (i2 < 0 || T < i2)) {
                    i2 = T;
                }
            }
        }
        return i2;
    }

    public final void I1(ee4 ee4Var) {
        this.b0.b();
        String i = be4.i(this.currentAccount);
        if (i != null) {
            be4.e.postRunnable(new ud4(i, ee4Var, (byte) 0));
        }
    }

    public final void J1(int i) {
        lt7 h0 = h0(i);
        if (h0 != null && !this.h) {
            int i2 = this.classGuid;
            hs7 hs7Var = new hs7(this, i, (byte) 1);
            if (!h0.g && !h0.h && h0.c.isEmpty()) {
                h0.g = true;
                TL_feed.TL_feed_getSponsoredMessages tL_feed_getSponsoredMessages = new TL_feed.TL_feed_getSponsoredMessages();
                tL_feed_getSponsoredMessages.for_you = h0.b;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(h0.a);
                int sendRequestTyped = connectionsManager.sendRequestTyped(tL_feed_getSponsoredMessages, new tc((byte) 0), new yg7(h0, hs7Var, (byte) 2));
                if (i2 != 0) {
                    connectionsManager.bindRequestToGuid(sendRequestTyped, i2);
                }
            }
        }
    }

    public final void K0() {
        boolean z;
        if (ij7.s1(this.currentAccount).a4.getBoolean("news_pinch_done", false)) {
            return;
        }
        ij7.s1(this.currentAccount).a4.edit().putBoolean("news_pinch_done", true).apply();
        this.w0 = true;
        if (this.V.b > 0.5f) {
            z = true;
        } else {
            z = false;
        }
        this.x0 = z;
        ft7[] ft7VarArr = this.b;
        Z1(ft7VarArr[0]);
        Z1(ft7VarArr[1]);
    }

    public final void K1(int i) {
        TLRPC.Message message;
        if (i != 0 && i != 1) {
            return;
        }
        ft7 ft7Var = this.b[i];
        wl7 messagesStorage = getMessagesStorage();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = ft7Var.a;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            if (obj instanceof xa7) {
                i2++;
                if (i2 > 300) {
                    break;
                }
                xa7 xa7Var = (xa7) obj;
                ArrayList arrayList3 = (ArrayList) ft7Var.c.get(xa7Var);
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    int size2 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList3.get(i4);
                        i4++;
                        xa7 xa7Var2 = (xa7) obj2;
                        if (xa7Var2 != null && (message = xa7Var2.k) != null) {
                            arrayList.add(message);
                        }
                    }
                } else {
                    TLRPC.Message message2 = xa7Var.k;
                    if (message2 != null) {
                        arrayList.add(message2);
                    }
                }
            }
        }
        TL_feed.FeedPosition feedPosition = ft7Var.G;
        TL_feed.FeedPosition feedPosition2 = ft7Var.H;
        messagesStorage.getClass();
        messagesStorage.a.b(new xd7(messagesStorage, i, new ArrayList(arrayList), feedPosition, feedPosition2, (byte) 23));
    }

    public final int L0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jt7.L0():int");
    }

    public final void L1(int i) {
        ft7 ft7Var;
        et7 et7Var;
        if (i >= 0) {
            ft7[] ft7VarArr = this.b;
            if (i < ft7VarArr.length && (et7Var = (ft7Var = ft7VarArr[i]).g) != null) {
                if (et7Var.g3.K0() < 2) {
                    ft7Var.g.D0(0);
                    return;
                }
                this.Y[i] = null;
                h27 h27Var = ft7Var.h;
                if (h27Var == null) {
                    et7 et7Var2 = ft7Var.g;
                    h27Var = new h27(et7Var2, et7Var2.g3);
                    ft7Var.h = h27Var;
                    h27Var.h = new fs7(this);
                    h27Var.i = new zy3(this, (byte) 1);
                }
                h27Var.e(1);
                ft7Var.h.d(0, 0, false, false);
            }
        }
    }

    public final void M0(int i, xa7 xa7Var, ArrayList arrayList) {
        String sb;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-xa7.B0(xa7Var.k)));
        if (TextUtils.isEmpty(bf2.K(M0, false))) {
            sb = null;
        } else {
            String K = bf2.K(getMessagesController().M0(Long.valueOf(-xa7.B0(xa7Var.k))), false);
            String l = o40.l(new StringBuilder("https://"), getMessagesController().P2, "/");
            if (!TextUtils.isEmpty(K)) {
                StringBuilder p = zs8.p(l, K, "/");
                p.append(xa7Var.f1());
                sb = p.toString();
            } else {
                StringBuilder m = o40.m(l, "c/");
                m.append(-xa7.B0(xa7Var.k));
                m.append("/");
                m.append(xa7Var.f1());
                sb = m.toString();
            }
        }
        qna qnaVar = new qna(getParentActivity(), arrayList, null, bf2.V(M0), sb, false, this.resourceProvider);
        qnaVar.j2 = new kq(this, i, xa7Var, (byte) 10);
        showDialog(qnaVar);
    }

    public final void M1(String str) {
        boolean z;
        if (!str.equals(this.R)) {
            this.R = str;
            ft7[] ft7VarArr = this.b;
            ft7 ft7Var = ft7VarArr[2];
            is7 is7Var = this.S;
            if (is7Var != null) {
                bm.r(is7Var);
            }
            this.S = null;
            ft7Var.a.clear();
            ft7Var.b.clear();
            ft7Var.c.clear();
            ft7Var.d.clear();
            u0(2);
            ft7Var.e.clear();
            ft7Var.p = null;
            ft7Var.t = false;
            ft7Var.v = false;
            ft7Var.u = false;
            ft7Var.w = false;
            Z1(ft7Var);
            if (this.N && !TextUtils.isEmpty(this.R)) {
                z = true;
            } else {
                z = false;
            }
            if (this.O != z) {
                this.O = z;
                et7 et7Var = ft7VarArr[2].g;
                l0(this.x, !z);
                l0(et7Var, z);
                if (z) {
                    et7Var.A0(0);
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
                duration.addUpdateListener(new ls7(this, (byte) 1));
                duration.start();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            is7 is7Var2 = new is7(this, (byte) 1);
            this.S = is7Var2;
            bm.g3(is7Var2, 500L);
        }
    }

    public final int N0() {
        int i;
        yua yuaVar = this.simpleActionBar;
        if (yuaVar == null) {
            return a.getCurrentActionBarHeight();
        }
        if (yuaVar.getOccupyStatusBar()) {
            i = bm.m;
        } else {
            i = 0;
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + i;
    }

    public final float N1(int i) {
        et7 et7Var;
        View m;
        int M = bm.M(48.0f);
        if (i < 0 || i >= 2 || (et7Var = this.b[i].g) == null || et7Var.getChildCount() == 0) {
            return 0.0f;
        }
        if (et7Var.g3.K0() > 0 || (m = et7Var.g3.m(0)) == null || (et7Var.W1 && m.getTranslationY() == 0.0f)) {
            return M;
        }
        return Math.max(0.0f, Math.min(M, et7Var.getPaddingTop() - m.getY()));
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

    public final void O1(int i, xa7 xa7Var, boolean z) {
        String str;
        if (z) {
            str = "feed.likePost";
        } else {
            str = "feed.dislikePost";
        }
        I1(G0(i, xa7Var, str, null));
        if (z) {
            zu2.u(null, 2131747946, m41.b0(this), 2131624110, 36);
            return;
        }
        bu7.m(this.currentAccount, -xa7.B0(xa7Var.k), new js7(this, (byte) 4), true);
        ft7 ft7Var = this.b[i];
        if (ft7Var.a.remove(xa7Var)) {
            ft7Var.c.remove(xa7Var);
            Z1(ft7Var);
        }
        zu2.u(null, 2131747939, m41.b0(this), 2131624109, 36);
    }

    public final float P0(int i) {
        float N1 = N1(i);
        int N0 = N0() - bm.M(9.0f);
        return Math.max(N0(), ((bm.M(48.0f) + N0) - bm.M(4.0f)) - N1);
    }

    public final void P1(boolean z, boolean z2) {
        ft7[] ft7VarArr;
        float f;
        if (this.U != z) {
            this.U = z;
            Arrays.fill(this.B0, -1);
            b2(true);
            ij7.e1().edit().putBoolean("news_expanded", z).apply();
            R0();
            int i = 0;
            while (true) {
                ft7VarArr = this.b;
                if (i >= ft7VarArr.length) {
                    break;
                }
                bt7[] bt7VarArr = this.Y;
                if (!z2) {
                    bt7VarArr[i] = v0(i);
                } else {
                    bt7 bt7Var = bt7VarArr[i];
                    if (bt7Var != null) {
                        bt7Var.d = false;
                    }
                }
                i++;
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            for (gt7 gt7Var : this.W.values()) {
                gt7Var.a(f);
            }
            this.V.a(f);
            if (!ij7.s1(this.currentAccount).a4.getBoolean("news_pinch_done", false) && !this.w0) {
                for (int i2 = 0; i2 < 2; i2++) {
                    Z1(ft7VarArr[i2]);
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
        yua yuaVar = this.simpleActionBar;
        if (yuaVar != null && yuaVar.getOccupyStatusBar()) {
            i = bm.m;
        } else {
            i = 0;
        }
        return ((a.getCurrentActionBarHeight() - bm.M(48.0f)) / 2) + i;
    }

    public final void Q1(boolean z) {
        if (getParentLayout() != null) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof wp6) {
                    ((wp6) eVar).F.a(z, true);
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
        ofFloat.addUpdateListener(new ls7(this, (byte) 0));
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

    public final void S1(mc4 mc4Var) {
        boolean z;
        final kt7 ad = mc4Var.getAd();
        if (ad != null) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = ad.b;
            String str = ad.f;
            if (this.fragmentView != null) {
                final q06 L = q06.L(this, mc4Var);
                q06 M = L.M();
                c8 c8Var = null;
                M.b(2131232067, fi6.M0(2131753742, null), new uo1(L, (byte) 0), false);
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
                        public final jt7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            kt7 kt7Var = ad;
                            q06 q06Var = L;
                            jt7 jt7Var = this.b;
                            switch (b) {
                                case 0:
                                    q06Var.v();
                                    jt7Var.A1(kt7Var);
                                    return;
                                default:
                                    jt7Var.n1(q06Var, kt7Var);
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
                    M.b(2131232098, str3, new ts7(this, ad, (byte) 0), false);
                }
                String str4 = ad.h;
                if (str4 != null) {
                    M.b(2131232195, str4, new ts7(this, ad, (byte) 1), false);
                }
                L.b(2131232098, fi6.M0(2131744808, null), new j20(L, M, (byte) 6), false);
                L.k();
                L.b(2131232113, fi6.M0(2131751726, null), new ts7(this, ad, (byte) 2), false);
                int i = 4;
                L.b(2131232195, fi6.M0(2131754939, null), new is7(this, (byte) 4), false);
                if (tL_sponsoredMessage.can_report) {
                    L.b(2131232078, fi6.M0(2131745870, null), new Runnable(this) {
                        public final jt7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            kt7 kt7Var = ad;
                            q06 q06Var = L;
                            jt7 jt7Var = this.b;
                            switch (b) {
                                case 0:
                                    q06Var.v();
                                    jt7Var.A1(kt7Var);
                                    return;
                                default:
                                    jt7Var.n1(q06Var, kt7Var);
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
                int width = mc4Var.getWidth();
                float f = width;
                float d = a37.d((((this.fragmentView.getRootView().getHeight() - N0) - M4) - M3) - bm.M(16.0f), mc4Var.getHeight(), (width - bm.M(16.0f)) / f, 0.3f);
                float M5 = bm.M(22.0f) / d;
                R0();
                L.Z(new ct7(M5, d, getThemedColor(vxb.X5)));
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
        yua yuaVar;
        View backButton;
        int i;
        et7 et7Var;
        if (!this.h && (this.fragmentView instanceof FrameLayout) && (yuaVar = this.simpleActionBar) != null && (backButton = yuaVar.getBackButton()) != null && backButton.getVisibility() == 0 && backButton.isAttachedToWindow()) {
            sm5 sm5Var = this.z0;
            if (sm5Var != null) {
                sm5Var.f(true);
            }
            sm5 sm5Var2 = new sm5(getParentActivity(), 1);
            sm5Var2.q(true);
            sm5Var2.d = 3500L;
            sm5Var2.U = true;
            sm5Var2.e = true;
            sm5Var2.r(12.0f);
            sm5Var2.n(11.0f, 7.15f, 11.0f, 6.85f);
            sm5Var2.v(14.0f);
            sm5Var2.g1 = bm.O(16.0f);
            sm5Var2.E = bm.O(7.0f);
            sm5Var2.F = bm.O(6.0f);
            sm5Var2.h1 = bm.O(2.5f);
            sm5Var2.i1 = bm.O(4.0f);
            this.z0 = sm5Var2;
            sm5Var2.setPadding(Math.round(this.simpleActionBar.getLeft() + backButton.getLeft()), 0, bm.M(8.0f), 0);
            rs1 rs1Var = this.x;
            if (rs1Var != null) {
                i = rs1Var.getCurrentPosition();
            } else {
                i = 0;
            }
            ft7 ft7Var = this.b[i];
            if (Build.VERSION.SDK_INT >= 31 && (et7Var = ft7Var.g) != null) {
                sm5Var2.V0 = et7Var;
                sm5Var2.invalidate();
            } else {
                sm5Var2.l(getBaseSimpleGlass().c);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fi6.M0(2131747924, null));
            spannableStringBuilder.setSpan(new whc(bm.o()), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append('\n').append((CharSequence) fi6.M0(2131747923, null));
            sm5Var2.u(spannableStringBuilder);
            sm5Var2.r0 = new cl7(this, sm5Var2, (byte) 8);
            ((FrameLayout) this.fragmentView).addView(sm5Var2, x2f.e(-1, 150, 55));
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            backButton.getLocationInWindow(iArr);
            this.fragmentView.getLocationInWindow(iArr2);
            float scaleX = ((backButton.getScaleX() * backButton.getWidth()) / 2.0f) + (iArr[0] - iArr2[0]);
            float height = backButton.getHeight() + (iArr[1] - iArr2[1]);
            sm5Var2.p(0.0f, scaleX - sm5Var2.getPaddingLeft());
            sm5Var2.setTranslationY((height - bm.O(1.67f)) + bm.M(4.0f));
            sm5Var2.w();
        }
    }

    public final xm0 U0(boolean z) {
        float f;
        float f2;
        xm0 xm0Var = new xm0(this.resourceProvider);
        xm0Var.e = new ms7((byte) 0);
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
        if (!ij7.s1(this.currentAccount).a4.getBoolean("news_src_archive_answered", false) && bu7.b(this.currentAccount) > 0) {
            return 1;
        }
        if (ij7.s1(this.currentAccount).a4.getBoolean("news_src_folders_answered", false) || bu7.d(this.currentAccount).isEmpty()) {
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
            if (obj instanceof xa7) {
                long B0 = xa7.B0(((xa7) obj).k);
                if (hashSet2.add(Long.valueOf(B0)) && bu7.h(this.currentAccount, B0)) {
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
        et7 et7Var;
        if (!this.h && !this.N) {
            if (i == 0 || i == 1) {
                rs1 rs1Var = this.x;
                if (rs1Var == null || rs1Var.getCurrentPosition() == i) {
                    ft7 ft7Var = this.b[i];
                    HashSet hashSet = ft7Var.f;
                    if (!hashSet.isEmpty() && (et7Var = ft7Var.g) != null && et7Var.getChildCount() != 0) {
                        et7 et7Var2 = ft7Var.g;
                        int round = Math.round(P0(i));
                        int height = et7Var2.getHeight() - et7Var2.getPaddingBottom();
                        View m = et7Var2.g3.m(0);
                        if (m == null || m.getTop() < round - bm.M(1.0f)) {
                            int i2 = -1;
                            if (et7Var2.canScrollVertically(-1)) {
                                for (int i3 = 0; i3 < et7Var2.getChildCount(); i3++) {
                                    View childAt = et7Var2.getChildAt(i3);
                                    int T = RecyclerView.T(childAt);
                                    if (T >= 0 && childAt.getTop() >= round - bm.M(1.0f) && childAt.getBottom() <= bm.M(1.0f) + height && (i2 < 0 || T < i2)) {
                                        i2 = T;
                                    }
                                }
                                if (i2 >= 0) {
                                    HashSet hashSet2 = new HashSet();
                                    for (int i4 = 0; i4 < i2; i4++) {
                                        zhc G = et7Var2.h3.G(i4);
                                        if (G != null) {
                                            Object obj = G.H;
                                            if (obj instanceof xa7) {
                                                String H1 = H1(((xa7) obj).k);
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
            ft7[] ft7VarArr = this.b;
            int length = ft7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    et7 et7Var = ft7VarArr[i].g;
                    if (zs8.B(et7Var) && et7Var.v3) {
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
            ft7 ft7Var = this.b[i];
            if ((i == 2 || ft7Var.B) && ft7Var.a.isEmpty()) {
                if (i == 2 || !ft7Var.x) {
                    if (ft7Var.s || !ft7Var.t) {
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
        ft7 ft7Var;
        et7 et7Var;
        pu7 pu7Var;
        if (i == 0 && pu7.f(this.currentAccount) && (et7Var = (ft7Var = this.b[i]).g) != null && et7Var.h3 != null) {
            int K0 = et7Var.g3.K0();
            int M0 = ft7Var.g.g3.M0();
            if (K0 >= 0) {
                int size = ft7Var.g.h3.E.size();
                while (true) {
                    pu7Var = this.o0;
                    if (K0 > M0 || K0 >= size) {
                        break;
                    }
                    zhc G = ft7Var.g.h3.G(K0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof xa7) {
                            TLRPC.Message message = ((xa7) obj).k;
                            int i2 = pu7Var.a;
                            if (pu7.d(message) && pu7.f(i2) && !pu7Var.l) {
                                nu7.b(i2).c(new ku7(pu7Var, message, (byte) 1));
                            }
                        }
                    }
                    K0++;
                }
                int i3 = 0;
                for (int i4 = M0 + 1; i4 < size && i3 < 12; i4++) {
                    zhc G2 = ft7Var.g.h3.G(i4);
                    if (G2 != null) {
                        Object obj2 = G2.H;
                        if (obj2 instanceof xa7) {
                            TLRPC.Message message2 = ((xa7) obj2).k;
                            int i5 = pu7Var.a;
                            if (pu7.d(message2) && pu7.f(i5) && !pu7Var.l) {
                                String g = pu7.g(message2);
                                if (!pu7Var.c.containsKey(g) && !pu7Var.d.containsKey(g)) {
                                    nu7.b(i5).c(new ku7(pu7Var, message2, (byte) 0));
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
            for (gt7 gt7Var : this.W.values()) {
                if (gt7Var.b()) {
                    return true;
                }
            }
            for (gt7 gt7Var2 : this.X.values()) {
                if (gt7Var2.b()) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public final void Z1(ft7 ft7Var) {
        et7 et7Var = ft7Var.g;
        if (et7Var != null) {
            et7Var.h3.O(true);
        }
        if (ft7Var.g != null && pu7.f(this.currentAccount)) {
            int i = 0;
            while (true) {
                ft7[] ft7VarArr = this.b;
                if (i < ft7VarArr.length) {
                    if (ft7VarArr[i] == ft7Var) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                ft7Var.g.post(new hs7(this, i, (byte) 0));
            }
        }
    }

    public final boolean a1(int i, xa7 xa7Var) {
        float f;
        gt7 gt7Var = (gt7) this.W.get(D1(i, xa7Var));
        if (gt7Var != null) {
            f = gt7Var.b;
        } else {
            f = this.V.b;
        }
        if (f > 0.5f) {
            return true;
        }
        return false;
    }

    public final void a2(boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jt7.a2(boolean):void");
    }

    public final boolean b1(boolean z) {
        et7 et7Var;
        ft7 ft7Var;
        if (fi6.a0 == z) {
            boolean z2 = this.O;
            ft7[] ft7VarArr = this.b;
            if (z2) {
                ft7Var = ft7VarArr[2];
            } else {
                rs1 rs1Var = this.x;
                if (rs1Var != null) {
                    ft7Var = ft7VarArr[rs1Var.getCurrentPosition()];
                } else {
                    et7Var = null;
                    if (!zs8.B(et7Var) && et7Var.p3) {
                        return true;
                    }
                }
            }
            et7Var = ft7Var.g;
            return !zs8.B(et7Var) ? false : false;
        }
        return false;
    }

    public final void b2(boolean z) {
        int i;
        ab9 ab9Var;
        fva fvaVar = this.M;
        if (fvaVar != null) {
            if (this.U) {
                i = 2131747953;
            } else {
                i = 2131747950;
            }
            fvaVar.setContentDescription(fi6.M0(i, null));
            db9 iconView = this.M.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.t0 == null) {
                ab9 ab9Var2 = new ab9(2131624091, bm.M(24.0f), bm.M(24.0f));
                ab9Var2.N(iconView);
                ab9Var2.F(true);
                ab9Var2.h = true;
                ab9Var2.G(0);
                this.t0 = ab9Var2;
                ab9 ab9Var3 = new ab9(2131624088, bm.M(24.0f), bm.M(24.0f));
                ab9Var3.N(iconView);
                ab9Var3.F(true);
                ab9Var3.h = true;
                ab9Var3.G(0);
                this.u0 = ab9Var3;
            }
            if (this.U) {
                ab9Var = this.u0;
            } else {
                ab9Var = this.t0;
            }
            if (z && (Build.VERSION.SDK_INT < 26 || ValueAnimator.areAnimatorsEnabled())) {
                this.t0.I(0);
                this.u0.I(0);
                iconView.setImageDrawable(ab9Var);
                ab9Var.start();
                return;
            }
            ab9Var.stop();
            ab9Var.J(ab9Var.e[0] - 1, false, false);
            iconView.setImageDrawable(ab9Var);
        }
    }

    public final void c1(et7 et7Var) {
        this.n0 = null;
        if (this.b[1].g != et7Var) {
            return;
        }
        et7Var.h3.O(false);
        et7Var.A0(0);
        et7Var.setTranslationY(bm.M(12.0f));
        et7Var.animate().alpha(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(f73.h).withEndAction(null).start();
        this.glassEngine.g();
    }

    public final void c2(int r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jt7.c2(int, boolean):void");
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new ly5(this, (byte) 11));
        eva D = this.simpleActionBar.D();
        this.T = D;
        if (this.U) {
            i = 2131232460;
        } else {
            i = 2131232462;
        }
        this.M = D.a(1, i);
        b2(false);
        this.simpleActionBar.setBackButtonImage(2131232461);
        this.simpleActionBar.setBackButtonContentDescription(fi6.M0(2131747934, null));
        FrameLayout q86Var = new q86((byte) 5, context, this);
        fs7 fs7Var = new fs7(this);
        WeakHashMap weakHashMap = jrc.a;
        brc.i(q86Var, fs7Var);
        int i2 = vxb.X5;
        xyb.h(i2, getResourceProvider(), q86Var);
        this.fragmentView = q86Var;
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        rs1 rs1Var = new rs1((byte) 4, context, this);
        this.x = rs1Var;
        rs1Var.setAllowDisallowInterceptTouch(false);
        this.x.setAdapter(new ko0((byte) 3, context, this));
        q86Var.addView(this.x, x2f.e(-1, -1, 119));
        ft7[] ft7VarArr = this.b;
        ft7VarArr[2].g = C0(context, 2);
        ft7VarArr[2].g.setAlpha(0.0f);
        ft7VarArr[2].g.setVisibility(8);
        q86Var.addView(ft7VarArr[2].g, x2f.c(-1.0f, -1));
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        rs1 rs1Var2 = this.x;
        yua yuaVar = this.simpleActionBar;
        rxb rxbVar = this.resourceProvider;
        baseSimpleGlass.n = q86Var;
        baseSimpleGlass.o = rs1Var2;
        baseSimpleGlass.a.c(rs1Var2);
        baseSimpleGlass.l(q86Var, yuaVar, rxbVar);
        this.simpleActionBar.setButtonsGlassColorProvider(U0(false));
        getBaseSimpleGlass().p = new nh0(this, q86Var, (byte) 7);
        getBaseSimpleGlass().o = null;
        zs7 zs7Var = new zs7(this, context);
        this.L = zs7Var;
        zs7Var.setImportantForAccessibility(2);
        q86Var.addView(this.L, q86Var.indexOfChild(this.simpleActionBar), x2f.e(-1, 0, 48));
        am3 am3Var = new am3(context, this.resourceProvider, (byte) 1);
        am3Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        am3Var.setPivotX(0.0f);
        am3Var.setPivotY(0.0f);
        String M0 = fi6.M0(2131745476, null);
        n7 n7Var = am3Var.r;
        n7Var.setHint(M0);
        n7Var.setContentDescription(fi6.M0(2131745476, null));
        rm0 c = getBaseSimpleGlass().c.c(am3Var, null, false);
        c.q(U0(false));
        am3Var.setupBlurredBackground(c);
        am3Var.setBlurredBackgroundVisibility(0.0f);
        n7Var.setOnFocusChangeListener(new cu0(this, (byte) 15));
        am3Var.setCloseButtonOnClickListener(new is7(this, (byte) 0));
        am3Var.setCloseButtonHideDuration(80L);
        n7Var.addTextChangedListener(new nm6(this, (byte) 5));
        this.E = am3Var;
        q86Var.addView(am3Var, q86Var.indexOfChild(this.L), x2f.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        ?? dk4Var = new dk4(context, this.resourceProvider);
        rm0 c2 = getBaseSimpleGlass().c.c(dk4Var, null, false);
        c2.q(U0(true));
        c2.s(bm.M(18.0f));
        c2.r(bm.M(6.666f));
        dk4Var.setBlurredBackground(c2);
        dk4Var.setPadding(0, bm.M(7.0f), 0, bm.M(7.0f));
        dk4Var.setDelegate(new t64(this));
        dk4Var.a(0, 0, fi6.M0(2131747949, null));
        dk4Var.a(1, 1, fi6.M0(2131754355, null));
        dk4Var.G.setItemAnimator(null);
        dk4Var.J.f();
        dk4Var.j(1.0f, 0);
        this.y = dk4Var;
        this.simpleActionBar.addView((View) dk4Var, x2f.e(-2, -2, 1));
        tm0 tm0Var = this.E0;
        if (tm0Var == null) {
            g55 g55Var = new g55();
            this.a = g55Var;
            g55Var.a(getThemedColor(i2));
            tm0 tm0Var2 = new tm0(g55Var, g55Var, g55Var);
            this.E0 = tm0Var2;
            tm0Var = tm0Var2;
        }
        e09 e09Var = new e09(context);
        this.I = e09Var;
        rm0 c3 = tm0Var.c(e09Var, new km0(i2, this.resourceProvider), false);
        c3.r(bm.M(8.0f));
        c3.s(bm.M(22.0f));
        this.I.setBackground(c3);
        h9f.b(this.I, 0.02f, 1.2f);
        o61 o61Var = new o61(this.resourceProvider, context, true);
        this.J = o61Var;
        o61Var.setUseWrapContent(true);
        this.J.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        this.J.setRoundRadius(19);
        this.J.i(fi6.M0(2131747935, null), false, true);
        this.J.setShowZero(true);
        this.J.setStateListAnimator(null);
        this.I.addView(this.J, x2f.e(-2, -1, 17));
        this.I.setOnClickListener(new gs7(this, (byte) 0));
        q86Var.addView(this.I, x2f.e(-2, 60, 81));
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
        return q86Var;
    }

    public final void d1(int r29, defpackage.ft7 r30, android.content.Context r31, java.util.ArrayList r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jt7.d1(int, ft7, android.content.Context, java.util.ArrayList):void");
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jt7.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e1(int r29, defpackage.ft7 r30, defpackage.zhc r31, android.view.View r32, java.lang.Float r33, java.lang.Float r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jt7.e1(int, ft7, zhc, android.view.View, java.lang.Float, java.lang.Float):void");
    }

    public final void e2(int i) {
        ft7 ft7Var;
        int f1;
        String str;
        ft7 ft7Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        et7 et7Var = ft7Var2.g;
        int i2 = 0;
        while (et7Var != null && i2 < et7Var.getChildCount()) {
            View childAt = et7Var.getChildAt(i2);
            if (childAt instanceof cd4) {
                cd4 cd4Var = (cd4) childAt;
                if (cd4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    xa7 message = cd4Var.getMessage();
                    float y = childAt.getY() + et7Var.getTranslationY();
                    ce4 ce4Var = (ce4) ft7Var2.d.get(H1(message.k));
                    long B0 = xa7.B0(message.k);
                    Integer num = (Integer) ft7Var2.e.get(H1(message.k));
                    if (num != null) {
                        f1 = num.intValue();
                    } else {
                        f1 = message.f1();
                    }
                    int i3 = f1;
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = et7Var.getPaddingTop();
                    ft7Var = ft7Var2;
                    float height2 = et7Var.getHeight() - Math.max(et7Var.getPaddingBottom(), this.P);
                    if (ce4Var == null) {
                        ce4Var = F0;
                    }
                    xa7 message2 = cd4Var.getMessage();
                    if (!a1(i, message2)) {
                        str = "card";
                    } else {
                        gt7 gt7Var = (gt7) this.X.get(D1(i, message2));
                        if (cd4Var.U && cd4Var.C0 > cd4Var.D0 && (gt7Var == null || gt7Var.b < 1.0f)) {
                            str = "cut";
                        } else {
                            str = "whole";
                        }
                    }
                    de4 a = awe.a(B0, i3, j, y, height, paddingTop, height2, new ce4(ce4Var.a, ce4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    ft7Var2 = ft7Var;
                }
            }
            ft7Var = ft7Var2;
            i2++;
            ft7Var2 = ft7Var;
        }
        this.Z[i].a.d(arrayList);
    }

    public final java.lang.Boolean f1(final int r21, defpackage.zhc r22, android.view.View r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jt7.f1(int, zhc, android.view.View):java.lang.Boolean");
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
            am3 am3Var = this.E;
            int i4 = 4;
            if (U12 > 0.0f) {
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
            xs7 xs7Var = this.y;
            if (xs7Var != null) {
                xs7Var.setAlpha(f3);
            }
            eva evaVar = this.T;
            if (evaVar != null) {
                evaVar.setAlpha(f3);
                eva evaVar2 = this.T;
                if (f3 > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
                evaVar2.setVisibility(i3);
                yua yuaVar = this.simpleActionBar;
                if (yuaVar != null) {
                    yuaVar.setMenuPillAlpha(f3);
                }
            }
            yua yuaVar2 = this.simpleActionBar;
            if (yuaVar2 != null) {
                view = yuaVar2.getBackButton();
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
                ArrayList d = bu7.d(this.currentAccount);
                int size = d.size();
                int i = 0;
                while (i < size) {
                    Object obj = d.get(i);
                    i++;
                    hashSet.add(Integer.valueOf(((ni7) obj).a));
                }
                HashSet hashSet2 = new HashSet(this.j0);
                hashSet2.retainAll(hashSet);
                bu7.n(this.currentAccount, hashSet, hashSet2);
                this.i0 = (byte) 2;
                Z1(this.b[1]);
                a2(true);
                bu7.l(this.currentAccount, new js7(this, (byte) 1));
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
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_setInterestCategories, new zr7(this, tL_feed_setInterestCategories, (byte) 1)), this.classGuid);
            }
        }
    }

    public final lt7 h0(int i) {
        boolean z;
        if (i >= 0) {
            lt7[] lt7VarArr = this.s0;
            if (i < lt7VarArr.length) {
                if (lt7VarArr[i] == null) {
                    int i2 = this.currentAccount;
                    if (i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    lt7VarArr[i] = new lt7(i2, z);
                }
                return lt7VarArr[i];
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
        ft7[] ft7VarArr = this.b;
        if (!z) {
            this.r = true;
            Z1(ft7VarArr[0]);
            return;
        }
        TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
        int i = this.currentAccount;
        bu7 e = bu7.e(i);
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
        Z1(ft7VarArr[0]);
    }

    public final void i1(org.telegram.tgnet.TLObject r19, defpackage.ft7 r20, int r21, java.lang.String r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jt7.i1(org.telegram.tgnet.TLObject, ft7, int, java.lang.String, boolean):void");
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final k55 j() {
        return getBaseSimpleGlass().e();
    }

    public final boolean j0(ft7 ft7Var, xa7 xa7Var, int i) {
        TLRPC.Message message = xa7Var.k;
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = xa7.B0(message) + ":" + message.id;
            HashSet hashSet = ft7Var.b;
            ArrayList arrayList = ft7Var.a;
            if (hashSet.add(str)) {
                if (ft7Var == this.b[2]) {
                    xa7Var.O5(this.R, true);
                }
                HashMap hashMap = ft7Var.e;
                String H1 = H1(message);
                int i2 = message.id;
                Integer num = (Integer) hashMap.get(H1);
                if (num == null || i2 < num.intValue()) {
                    hashMap.put(H1, Integer.valueOf(i2));
                }
                if (message.grouped_id != 0) {
                    long B0 = xa7.B0(xa7Var.k);
                    long j = xa7Var.k.grouped_id;
                    int i3 = 0;
                    while (true) {
                        IdentityHashMap identityHashMap = ft7Var.c;
                        if (i3 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i3);
                        if (obj instanceof xa7) {
                            xa7 xa7Var2 = (xa7) obj;
                            TLRPC.Message message2 = xa7Var2.k;
                            if (message2.grouped_id == j && xa7.B0(message2) == B0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(xa7Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = go4.t(xa7Var2);
                                }
                                arrayList2.add(xa7Var);
                                Collections.sort(arrayList2, new ks7((byte) 0));
                                if (TextUtils.isEmpty(xa7Var2.k.message) && !TextUtils.isEmpty(xa7Var.k.message)) {
                                    identityHashMap.remove(xa7Var2);
                                    arrayList.set(i3, xa7Var);
                                } else {
                                    xa7Var = xa7Var2;
                                }
                                identityHashMap.put(xa7Var, arrayList2);
                                return true;
                            }
                        }
                        i3++;
                    }
                }
                if (i < 0) {
                    arrayList.add(xa7Var);
                    return true;
                }
                arrayList.add(i, xa7Var);
                return true;
            }
        }
        return false;
    }

    public final void j1(TLObject tLObject, ft7 ft7Var, int i) {
        int i2;
        int i3;
        boolean z;
        ArrayList arrayList;
        et7 et7Var;
        View view;
        if (!this.h) {
            if (tLObject instanceof TL_feed.FeedMessages) {
                bu7.a(this.currentAccount, bu7.p((TL_feed.FeedMessages) tLObject));
            }
            ft7Var.C = false;
            HashSet hashSet = ft7Var.f;
            ArrayList arrayList2 = ft7Var.a;
            if (!ft7Var.s || !ft7Var.x) {
                boolean T0 = T0(ft7Var);
                Long l = null;
                if (T0 && (et7Var = ft7Var.g) != null) {
                    if (et7Var.getChildCount() > 0) {
                        i2 = ft7Var.g.g3.K0();
                        if (i2 >= 0) {
                            view = ft7Var.g.g3.m(i2);
                        } else {
                            view = null;
                        }
                        if (view != null) {
                            i3 = view.getTop() - ft7Var.g.getPaddingTop();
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
                                r0(ft7Var, Collections.singletonList(message), new ce4(l, i5, "preview"));
                                int size2 = arrayList.size();
                                if (k0(ft7Var, message, i4)) {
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
                                        r0(ft7Var, arrayList6, new ce4(l, i5, "preview"));
                                    }
                                    TLRPC.Message B1 = B1(arrayList6);
                                    int size3 = arrayList.size();
                                    if (k0(ft7Var, B1, i4)) {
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
                                                k0(ft7Var, message3, i4);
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
                            Y1(ft7Var);
                            K1(0);
                            et7 et7Var2 = ft7Var.g;
                            if (et7Var2 != null) {
                                et7Var2.h3.O(false);
                                if (T0 && i2 >= 0) {
                                    ft7Var.g.g3.g1(i2 + i4, i3);
                                }
                                ft7Var.g.post(new is7(this, (byte) 5));
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i != 1 && (tLObject instanceof TL_feed.TL_feedMessages)) {
                        TL_feed.TL_feedMessages tL_feedMessages = (TL_feed.TL_feedMessages) tLObject;
                        t0(tL_feedMessages.users, tL_feedMessages.chats);
                        TL_feed.FeedPosition feedPosition = tL_feedMessages.read_max_position;
                        if (feedPosition != null && Z0(feedPosition, ft7Var.H)) {
                            ft7Var.H = tL_feedMessages.read_max_position;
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
                                    if (ft7Var.b.contains(xa7.B0(message5) + ":" + message5.id)) {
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
                            ft7Var.E = true;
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
                            if (k0(ft7Var, message7, i9)) {
                                if (arrayList2.size() > size7) {
                                    i9++;
                                }
                                arrayList9.add(H1(message7));
                            }
                        }
                        if (i9 > 0) {
                            if (T0 && ft7Var.H == null) {
                                hashSet.addAll(arrayList9);
                            }
                            Y1(ft7Var);
                            K1(1);
                            et7 et7Var3 = ft7Var.g;
                            if (et7Var3 != null) {
                                et7Var3.h3.O(false);
                                if (T0 && i2 >= 0) {
                                    ft7Var.g.g3.g1(i2 + i9, i3);
                                }
                                ft7Var.g.post(new is7(this, (byte) 6));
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

    public final boolean k0(ft7 ft7Var, TLRPC.Message message, int i) {
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            HashSet hashSet = ft7Var.b;
            if (!hashSet.contains(xa7.B0(message) + ":" + message.id)) {
                return j0(ft7Var, new xa7(this.currentAccount, message, false, false), i);
            }
        }
        return false;
    }

    public final dd4 k1(Context context, boolean z) {
        return new dd4(this.resourceProvider, context, !z);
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
            TL_feed.TL_interestCategories f = bu7.f(i);
            if (f != null) {
                f.selected = new ArrayList<>(arrayList);
                bu7.e(i).r(i);
            }
            this.s = true;
            ft7[] ft7VarArr = this.b;
            for (int size = ft7VarArr[0].a.size() - 1; size >= 0; size--) {
                if (ft7VarArr[0].a.get(size) instanceof TL_feed.TL_feedItemInterestCategories) {
                    ft7VarArr[0].a.remove(size);
                }
            }
            Z1(ft7VarArr[0]);
            e41 Q = m41.b0(this).Q(2131623990, 36, fi6.M0(2131747943, null));
            i31 i31Var = Q.e;
            Q.l = true;
            i31Var.pillStyle = true;
            i31Var.f();
            if (i31Var instanceof l31) {
                int themedColor = getThemedColor(vxb.qj);
                ((l31) i31Var).a.setColorFilter(new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, Color.red(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.green(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.blue(themedColor), 0.33333334f, 0.33333334f, 0.33333334f, 0.0f, 0.0f}));
            }
            Q.j();
        } else {
            c4c.x(null, 2131747944, m41.b0(this), null);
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
        if (!ij7.s1(i).a4.getBoolean("news_src_archive_answered", false)) {
            ij7.s1(i).a4.edit().putBoolean("news_src_archive_answered", true).apply();
        }
        bu7 e = bu7.e(i);
        e.a = z;
        e.q(i);
        if (U1() != 2) {
            this.i0 = (byte) 1;
        }
        this.m0 = false;
        Z1(this.b[1]);
        bu7.l(this.currentAccount, new js7(this, (byte) 1));
    }

    public final void m1() {
        ek5.U0(getParentActivity(), this, this.resourceProvider, null);
    }

    public final void n0(boolean z) {
        if (this.q0) {
            return;
        }
        if (z) {
            bu7.o(this.currentAccount, this.r0);
        }
        int i = this.currentAccount;
        if (!ij7.s1(i).a4.getBoolean("news_tr_answered", false)) {
            ij7.s1(i).a4.edit().putBoolean("news_tr_answered", true).apply();
        }
        bu7 e = bu7.e(i);
        e.d = z;
        e.q(i);
        this.q0 = true;
        Z1(this.b[0]);
        a2(true);
        if (z) {
            bu7.k(this.currentAccount, new js7(this, (byte) 0));
        } else {
            bm.g3(new is7(this, (byte) 3), 420L);
        }
        q0();
    }

    public final void n1(q06 q06Var, kt7 kt7Var) {
        q06Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = kt7Var.b;
            m41 b0 = m41.b0(this);
            rxb rxbVar = this.resourceProvider;
            is7 is7Var = new is7(this, (byte) 7);
            ts7 ts7Var = new ts7(this, kt7Var, (byte) 3);
            int i2 = lk9.r1;
            if (parentActivity == null) {
                return;
            }
            TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
            byte[] bArr = tL_sponsoredMessage.random_id;
            tL_messages_reportSponsoredMessage.random_id = bArr;
            tL_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_reportSponsoredMessage, new j75(parentActivity, rxbVar, 0L, bArr, ts7Var, b0, is7Var, i));
        }
    }

    public final void o0(int i) {
        View m;
        float V0;
        float V02;
        float max;
        bt7 bt7Var = this.Y[i];
        et7 et7Var = this.b[i].g;
        if (bt7Var != null && et7Var != null && (m = et7Var.g3.m(bt7Var.e)) != null) {
            boolean z = bt7Var.h;
            gt7 gt7Var = this.V;
            if (z) {
                float V03 = V0(m, -1.0f);
                float f = bt7Var.i - (bt7Var.j * V03);
                float f2 = bt7Var.k;
                if (f2 >= 1.0f) {
                    max = 0.0f;
                } else {
                    max = Math.max(0.0f, Math.min(1.0f, (gt7Var.a - f2) / (1.0f - f2)));
                }
                float f3 = bt7Var.n;
                float f4 = 1.0f - max;
                V0 = f3 - (Math.max(0.0f, f3 - bt7Var.l) * f4);
                float f5 = bt7Var.o;
                float max2 = (Math.max(0.0f, bt7Var.m - f5) * f4) + f5;
                if (f + V03 > max2) {
                    f = max2 - V03;
                }
                if (f >= V0) {
                    V0 = f;
                }
            } else {
                if (!bt7Var.d) {
                    bt7Var.b = Math.round(V02) - ((bt7Var.f + bt7Var.g) - (V0(m, gt7Var.b) / 2.0f));
                    bt7Var.d = true;
                }
                V0 = ((bt7Var.f + bt7Var.g) - (V0(m, -1.0f) / 2.0f)) + bt7Var.b;
            }
            bt7Var.a = V0;
            bt7Var.c = true;
            et7Var.g3.g1(bt7Var.e, Math.round(V0) - et7Var.getPaddingTop());
        }
    }

    public final void o1() {
        if (this.q0) {
            return;
        }
        this.p0 = true;
        HashSet hashSet = this.r0;
        hashSet.clear();
        HashSet g = bu7.g(this.currentAccount);
        if (g == null) {
            g = bu7.c(this.currentAccount);
        }
        hashSet.addAll(g);
        hashSet.remove(pu7.l(this.currentAccount));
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
        dr5 dr5Var = this.parentLayout;
        if (dr5Var != null && ((ActionBarLayout) dr5Var).v()) {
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
        getNotificationCenter().b(this, ov7.Q);
        getNotificationCenter().b(this, 1);
        getNotificationCenter().b(this, ov7.R);
        getNotificationCenter().b(this, ov7.S);
        getNotificationCenter().b(this, ov7.r);
        boolean z = bu7.e(this.currentAccount).c;
        this.f0 = z ? 1 : 0;
        if (!z || z) {
            tl4[] tl4VarArr = this.D0;
            if (tl4VarArr[z ? 1 : 0] == null) {
                ft7 ft7Var = this.b[z ? 1 : 0];
                if (!ft7Var.A && !ft7Var.B) {
                    int i2 = this.currentAccount;
                    Object obj = new Object();
                    wl7 a0 = wl7.a0(i2);
                    a0.a.b(new tc5(a0, z ? 1 : 0, new sr0(i2, obj, (byte) 3), (byte) 15));
                    tl4VarArr[z ? 1 : 0] = obj;
                }
            }
        }
        if (pu7.f(this.currentAccount)) {
            Utilities.e.b(new cp3((byte) 20));
        }
        r1();
        int i3 = this.currentAccount;
        ConnectionsManager.getInstance(i3).sendRequest(new TL_feed.TL_feed_getSettings(), new nx0(i3, (byte) 3));
        while (true) {
            ae4[] ae4VarArr = this.Z;
            if (i >= ae4VarArr.length) {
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
            ae4VarArr[i] = new ae4(i4, str);
            i++;
        }
        bm.g3(this.a0, 100L);
        String i5 = be4.i(this.currentAccount);
        if (i5 != null) {
            be4.e.postRunnable(new ix2(i5, (byte) 1));
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        ae4[] ae4VarArr;
        ft7[] ft7VarArr;
        HashMap hashMap = this.A0;
        for (it7 it7Var : hashMap.values()) {
            getFileLoader().f(it7Var.b);
        }
        hashMap.clear();
        W0();
        this.h = true;
        bm.r(this.a0);
        ke4 ke4Var = this.b0;
        ke4Var.e &= ke4Var.d;
        ke4Var.b();
        for (ae4 ae4Var : this.Z) {
            ae4Var.a.b(false);
            ae4Var.a();
        }
        jza jzaVar = this.V.c;
        if (jzaVar != null) {
            jzaVar.d();
        }
        for (gt7 gt7Var : this.W.values()) {
            jza jzaVar2 = gt7Var.c;
            if (jzaVar2 != null) {
                jzaVar2.d();
            }
        }
        for (gt7 gt7Var2 : this.X.values()) {
            jza jzaVar3 = gt7Var2.c;
            if (jzaVar3 != null) {
                jzaVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity != null) {
            launchActivity.g1.d.remove(this);
        }
        is7 is7Var = this.S;
        if (is7Var != null) {
            bm.r(is7Var);
        }
        getNotificationCenter().n(this, ov7.Q);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, ov7.R);
        getNotificationCenter().n(this, ov7.S);
        getNotificationCenter().n(this, ov7.r);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (ft7 ft7Var : this.b) {
            rs7 rs7Var = ft7Var.I;
            if (rs7Var != null) {
                bm.r(rs7Var);
                ft7Var.I.run();
            }
            ft7Var.g = null;
            ft7Var.h = null;
            ft7Var.i = null;
            ft7Var.j = null;
            ft7Var.k = null;
            ft7Var.l = null;
            ft7Var.m = null;
            ft7Var.n = null;
            ft7Var.o = null;
            ft7Var.p = null;
            ft7Var.q = null;
        }
    }

    @Override
    public final void onResume() {
        rs1 rs1Var;
        super.onResume();
        dr5 dr5Var = this.parentLayout;
        if (dr5Var == null || !((ActionBarLayout) dr5Var).v()) {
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
            g55 g55Var = this.a;
            if (g55Var != null) {
                g55Var.a(getThemedColor(vxb.X5));
            }
            am3 am3Var = this.E;
            if (am3Var != null) {
                am3Var.updateColors();
            }
            getThemedColor(vxb.h6);
            for (int i = 0; i < 2; i++) {
                ft7 ft7Var = this.b[i];
                int i2 = vxb.Bi;
                int themedColor = getThemedColor(i2);
                TextView textView = ft7Var.n;
                if (textView != null) {
                    textView.setTextColor(themedColor);
                }
                ImageView imageView = ft7Var.m;
                if (imageView != null) {
                    imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                }
                LinearLayout linearLayout = ft7Var.l;
                if (linearLayout != null) {
                    int M = bm.M(19.0f);
                    int themedColor2 = getThemedColor(vxb.xi);
                    int p1 = vxb.p1(0.18f, getThemedColor(i2));
                    linearLayout.setBackground(vxb.g0(M, M, M, M, themedColor2, p1, p1));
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
    public final void p(edd eddVar) {
        int i = eddVar.a.f(8).d;
        if (this.P == i) {
            return;
        }
        this.P = i;
        a2(false);
    }

    public final void p0(int i, tl4 tl4Var) {
        if (!this.h) {
            ft7 ft7Var = this.b[i];
            ft7Var.A = false;
            ft7Var.B = true;
            rl7 rl7Var = (rl7) tl4Var.b;
            if (rl7Var != null && ((ArrayList) tl4Var.c) != null && ft7Var.a.isEmpty() && !((ArrayList) tl4Var.c).isEmpty()) {
                ArrayList arrayList = (ArrayList) tl4Var.c;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    j0(ft7Var, (xa7) obj, -1);
                }
                ft7Var.G = rl7Var.d;
                ft7Var.H = rl7Var.e;
                ft7Var.t = true;
                et7 et7Var = ft7Var.g;
                if (et7Var != null) {
                    et7Var.h3.O(false);
                    ft7Var.g.post(new hs7(this, i, (byte) 4));
                }
                w1(i);
            } else if (!ft7Var.t) {
                t1(i, false);
            } else if (ft7Var.D) {
                w1(i);
            }
        }
    }

    public final void p1(String str) {
        if (str.equals(pu7.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.r0;
        if (equals) {
            k5f.b(this, sd4.P, pu7.l(this.currentAccount), new HashSet(hashSet), null, new js7(this, (byte) 7));
            return;
        }
        if (!hashSet.remove(str)) {
            hashSet.add(str);
        }
        Z1(this.b[0]);
        a2(true);
    }

    public final void q0() {
        ft7[] ft7VarArr;
        for (ft7 ft7Var : this.b) {
            if (ft7Var.g != null) {
                for (int i = 0; i < ft7Var.g.getChildCount(); i++) {
                    View childAt = ft7Var.g.getChildAt(i);
                    if (childAt instanceof cd4) {
                        ((cd4) childAt).D(true);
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
        if (!this.h && !ij7.s1(this.currentAccount).a4.getBoolean("news_src_archive_answered", false)) {
            ij7 messagesController = getMessagesController();
            if (!messagesController.V1.get(1) && messagesController.W0(1).size() < 1000) {
                boolean z = messagesController.W1.get(1);
                boolean z2 = !z;
                if (!z || !messagesController.X1.get(1)) {
                    messagesController.d3(1, -1, 100, z2, null);
                }
            }
        }
    }

    public final void s0(ee4 ee4Var, boolean z, String str) {
        boolean z2;
        if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b0.a(ee4Var, z, z2);
        be4.c(this.currentAccount, ee4Var, str);
    }

    public final void s1() {
        if (!this.n && !this.h) {
            this.n = true;
            this.r = false;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new TL_feed.TL_feed_getInterestCategories(), new ns7(this, (byte) 0)), this.classGuid);
        }
    }

    public final void t0(ArrayList arrayList, ArrayList arrayList2) {
        getMessagesController().k4(arrayList, false);
        getMessagesController().d4(arrayList2, false);
        getMessagesStorage().p1(arrayList, arrayList2, true, true);
    }

    public final void t1(int i, boolean z) {
        TL_feed.TL_feed_getForYou tL_feed_getForYou;
        TL_feed.FeedPosition feedPosition;
        ys7 ys7Var;
        ft7 ft7Var = this.b[i];
        if (!this.h) {
            if (ft7Var.s) {
                ft7Var.w |= z;
            } else if (z || !ft7Var.u) {
                if (i == 2) {
                    if (!TextUtils.isEmpty(this.R)) {
                        if (!z && (this.S != null || !ft7Var.t)) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                String str = this.R;
                ft7Var.x = z;
                ft7Var.y = z;
                boolean z2 = true;
                if (z) {
                    ft7Var.f.clear();
                    ft7Var.E = false;
                    if (i == 0 || i == 1) {
                        ft7Var.F = System.currentTimeMillis();
                        c2(i, true);
                    }
                } else if (!ft7Var.t && (i == 0 || i == 1)) {
                    ft7Var.F = System.currentTimeMillis();
                }
                if (z && (ys7Var = ft7Var.i) != null) {
                    ys7Var.setRefreshing(true);
                }
                ft7Var.s = true;
                ft7Var.v = false;
                Z1(ft7Var);
                if (z) {
                    J1(i);
                }
                if (i != 0 && i != 2) {
                    TL_feed.TL_feed_getFeed tL_feed_getFeed = new TL_feed.TL_feed_getFeed();
                    tL_feed_getFeed.limit = 30;
                    if (z) {
                        feedPosition = null;
                    } else {
                        feedPosition = ft7Var.G;
                    }
                    tL_feed_getFeed.offset_position = feedPosition;
                    tL_feed_getForYou = tL_feed_getFeed;
                } else {
                    TL_feed.TL_feed_getForYou tL_feed_getForYou2 = new TL_feed.TL_feed_getForYou();
                    tL_feed_getForYou2.limit = 30;
                    if (i == 2) {
                        tL_feed_getForYou2.query = str;
                    }
                    if (i != 0 || !z || !ft7Var.z) {
                        z2 = false;
                    }
                    tL_feed_getForYou2.refresh = z2;
                    ft7Var.z = false;
                    tL_feed_getForYou = tL_feed_getForYou2;
                }
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getForYou, new xg7(this, ft7Var, i, str, z)), this.classGuid);
            }
        }
    }

    public final void u0(int i) {
        this.B0[i] = -1;
        ft7 ft7Var = this.b[i];
        Iterator it = this.A0.entrySet().iterator();
        while (it.hasNext()) {
            it7 it7Var = (it7) ((Map.Entry) it.next()).getValue();
            if (it7Var.c == i) {
                ArrayList arrayList = ft7Var.a;
                xa7 xa7Var = it7Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        if (arrayList.get(i2) == xa7Var) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(it7Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void u1(int i) {
        if (i == 0 || i == 1) {
            ft7 ft7Var = this.b[i];
            if (!ft7Var.A && !ft7Var.B && !this.h) {
                ft7Var.A = true;
                tl4[] tl4VarArr = this.D0;
                tl4 tl4Var = tl4VarArr[i];
                tl4VarArr[i] = null;
                tl4 tl4Var2 = tl4Var;
                if (tl4Var == null) {
                    int i2 = this.currentAccount;
                    Object obj = new Object();
                    wl7 a0 = wl7.a0(i2);
                    a0.a.b(new tc5(a0, i, new sr0(i2, obj, (byte) 3), (byte) 15));
                    tl4Var2 = obj;
                }
                if (tl4Var2.a) {
                    p0(i, tl4Var2);
                } else {
                    tl4Var2.d = new tc5(this, i, tl4Var2, (byte) 18);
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
            rs1 rs1Var = this.x;
            if (rs1Var != null) {
                i = rs1Var.getCurrentPosition();
            } else {
                i = -1;
            }
        }
        if (i >= 0) {
            ft7[] ft7VarArr = this.b;
            if (ft7VarArr[i].g != null) {
                if (i == 1 && ft7VarArr[1].E) {
                    z1(1);
                } else {
                    L1(i);
                }
            }
        }
    }

    public final bt7 v0(int i) {
        int T;
        et7 et7Var = this.b[i].g;
        if (et7Var != null && et7Var.getChildCount() != 0 && et7Var.canScrollVertically(-1)) {
            float height = (et7Var.getHeight() - et7Var.getPaddingBottom()) / 2.0f;
            for (int i2 = 0; i2 < et7Var.getChildCount(); i2++) {
                View childAt = et7Var.getChildAt(i2);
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

    public final void v1(ft7 ft7Var) {
        et7 et7Var;
        int i;
        int i2;
        if (!this.h && (et7Var = ft7Var.g) != null) {
            int K0 = et7Var.g3.K0();
            int M0 = ft7Var.g.g3.M0();
            if (K0 >= 0) {
                TLRPC.Message message = null;
                while (K0 <= M0) {
                    zhc G = ft7Var.g.h3.G(K0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof xa7) {
                            TLRPC.Message message2 = ((xa7) obj).k;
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
                    if (Z0(feedPosition, ft7Var.H)) {
                        ft7Var.H = feedPosition;
                        wl7 messagesStorage = getMessagesStorage();
                        messagesStorage.a.b(new cj7(messagesStorage, ft7Var.G, ft7Var.H, (byte) 5));
                        c2(1, true);
                        rs7 rs7Var = ft7Var.I;
                        if (rs7Var != null) {
                            bm.r(rs7Var);
                        }
                        rs7 rs7Var2 = new rs7(this, ft7Var, (byte) 1);
                        ft7Var.I = rs7Var2;
                        bm.g3(rs7Var2, 500L);
                    }
                }
            }
        }
    }

    public final void w0(int i, xa7 xa7Var) {
        String j;
        String str;
        boolean z;
        int i2;
        TLRPC.Message message;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        pu7 pu7Var = this.o0;
        if (i == 0 && xa7Var != null && pu7Var.k(xa7Var.k) == 2 && (j = pu7Var.j(xa7Var.k)) != null && !"?".equals(j)) {
            afc afcVar = getMessagesController().l4;
            String l = pu7.l(this.currentAccount);
            afcVar.getClass();
            StringBuilder sb = new StringBuilder("opened ");
            String str2 = null;
            if (xa7Var == null) {
                str = null;
            } else {
                str = xa7.B0(xa7Var.k) + "_" + xa7Var.f1();
            }
            a37.u(sb, str, " ", j, ">");
            sb.append(l);
            sb.append(" text=");
            if (xa7Var != null && xa7Var.k.translatedText != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append(" tlang=");
            if (xa7Var != null) {
                str2 = xa7Var.k.translatedToLanguage;
            }
            sb.append(str2);
            sb.append(" edit=");
            if (xa7Var == null) {
                i2 = 0;
            } else {
                i2 = xa7Var.k.edit_date;
            }
            sb.append(i2);
            Log.d("NEWSTR", sb.toString());
            if (xa7Var != null && xa7Var.k != null && !TextUtils.isEmpty(j) && !TextUtils.isEmpty(l) && !j.equals(l) && (tL_textWithEntities = (message = xa7Var.k).translatedText) != null && !TextUtils.isEmpty(tL_textWithEntities.text) && l.equals(message.translatedToLanguage)) {
                long B0 = xa7.B0(xa7Var.k);
                ?? obj = new Object();
                obj.a = message.edit_date;
                obj.b = j;
                obj.c = l;
                obj.d = message.translatedText;
                synchronized (afcVar.w) {
                    afcVar.w.put(B0 + "_" + message.id, obj);
                }
                Log.d("NEWSTR", "premium=" + afcVar.getUserConfig().p() + " chatTr=" + afcVar.r() + " avail=" + afcVar.v(B0) + " hasSetting=" + afcVar.a.indexOfKey(B0) + " hidden=" + afcVar.z(B0) + " restricted=" + afcVar.w(j) + " chatTo=" + afcVar.m(B0));
                if (afcVar.getUserConfig().p() && afcVar.r() && afcVar.v(B0) && afcVar.a.indexOfKey(B0) < 0 && !afcVar.z(B0) && !afcVar.w(j)) {
                    synchronized (afcVar) {
                        afcVar.b.add(Long.valueOf(B0));
                        afcVar.e.put(Long.valueOf(B0), j);
                        if (!l.equals(afcVar.m(B0))) {
                            afcVar.d.put(Long.valueOf(B0), l);
                        }
                        afcVar.a.put(B0, Boolean.TRUE);
                    }
                    afcVar.I();
                    ArrayList arrayList = (ArrayList) afcVar.n.U.f(B0);
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj2 = arrayList.get(i3);
                            i3++;
                            xa7 xa7Var2 = (xa7) obj2;
                            if (xa7Var2 != null && afcVar.a(xa7Var2.k) && xa7Var2.k6(false)) {
                                ov7.f(afcVar.currentAccount).k(2, 0);
                            }
                        }
                    }
                    ov7.f(afcVar.currentAccount).k(134, Long.valueOf(B0), Boolean.TRUE);
                }
            }
        }
    }

    public final void w1(int i) {
        TL_feed.TL_feed_getFeed tL_feed_getFeed;
        if (!this.h) {
            if (i == 0 || i == 1) {
                ft7[] ft7VarArr = this.b;
                ft7 ft7Var = ft7VarArr[i];
                if (!ft7Var.B) {
                    ft7Var.D = true;
                } else if (!T0(ft7Var)) {
                    ft7Var.D = false;
                    ft7Var.F = System.currentTimeMillis();
                } else if (!ft7Var.s && !ft7Var.C) {
                    long currentTimeMillis = System.currentTimeMillis();
                    if (i == 0) {
                        long j = ft7Var.F;
                        if (j != 0 && currentTimeMillis >= j && currentTimeMillis - j < 600000) {
                            ft7Var.D = false;
                            return;
                        }
                    }
                    ft7Var.D = false;
                    ft7Var.F = currentTimeMillis;
                    if (!this.h) {
                        if (i == 0 || i == 1) {
                            ft7 ft7Var2 = ft7VarArr[i];
                            if (!ft7Var2.C && !ft7Var2.s) {
                                ft7Var2.C = true;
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
                                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getFeed, new th7(this, ft7Var2, i)), this.classGuid);
                            }
                        }
                    }
                } else {
                    ft7Var.D = false;
                }
            }
        }
    }

    public final void x0() {
        ft7[] ft7VarArr;
        int i = this.w;
        int i2 = doa.S0;
        if (i != i2) {
            this.w = i2;
            for (ft7 ft7Var : this.b) {
                et7 et7Var = ft7Var.g;
                if (et7Var != null) {
                    et7Var.getRecycledViewPool().a();
                    for (int i3 = 0; i3 < ft7Var.g.getChildCount(); i3++) {
                        View childAt = ft7Var.g.getChildAt(i3);
                        if (childAt instanceof cd4) {
                            cd4 cd4Var = (cd4) childAt;
                            if (cd4Var.F0 != doa.S0) {
                                xa7 xa7Var = cd4Var.Q;
                                if (xa7Var != null) {
                                    cd4Var.x(xa7Var, cd4Var.R);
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

    public final void x1() {
        if (!this.h) {
            y1();
            gt7 gt7Var = this.V;
            if (!gt7Var.b()) {
                Iterator it = this.W.values().iterator();
                boolean z = false;
                while (it.hasNext()) {
                    gt7 gt7Var2 = (gt7) it.next();
                    if (gt7Var2.b()) {
                        z = true;
                    } else if (gt7Var2.b == gt7Var.b) {
                        it.remove();
                    }
                }
                for (gt7 gt7Var3 : this.X.values()) {
                    z |= gt7Var3.b();
                }
                if (!z) {
                    Arrays.fill(this.Y, (Object) null);
                    ft7[] ft7VarArr = this.b;
                    for (ft7 ft7Var : ft7VarArr) {
                        et7 et7Var = ft7Var.g;
                        if (zs8.B(et7Var)) {
                            int i = et7.G3;
                            et7Var.S1();
                        }
                    }
                    for (int i2 = 0; i2 < ft7VarArr.length; i2++) {
                        E1(i2);
                        C1(i2);
                    }
                }
            }
        }
    }

    public final void y0() {
        am3 am3Var = this.E;
        if (am3Var != null && this.N) {
            am3Var.post(new z97(am3Var, (byte) 16));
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
            ft7[] ft7VarArr = this.b;
            if (i < ft7VarArr.length) {
                et7 et7Var = ft7VarArr[i].g;
                if (et7Var != null) {
                    for (int i2 = 0; i2 < et7Var.getChildCount(); i2++) {
                        View childAt = et7Var.getChildAt(i2);
                        if (childAt instanceof cd4) {
                            ((cd4) childAt).B();
                        } else if (childAt instanceof mc4) {
                            ((mc4) childAt).p();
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
            m41.b0(this).i(fi6.M0(2131743750, null)).j();
        }
    }

    public final void z1(int i) {
        if (i != 0 && i != 1) {
            return;
        }
        ft7 ft7Var = this.b[i];
        if (i == 1 && ft7Var.E) {
            ft7Var.E = false;
            c2(1, true);
            t1(1, true);
            return;
        }
        ft7Var.f.clear();
        c2(i, true);
        L1(i);
    }

    @Override
    public final void x() {
    }
}
