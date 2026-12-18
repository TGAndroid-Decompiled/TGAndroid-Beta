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
public final class pz7 extends e implements hv6, r18, zmd {
    public static final rh4 I0 = new rh4(null, 0, null);
    public boolean A0;
    public int B0;
    public pr5 C0;
    public final HashMap D0;
    public final int[] E0;
    public wb F0;
    public final pp4[] G0;
    public oo3 H;
    public jn0 H0;
    public float I;
    public ValueAnimator J;
    public int K;
    public d79 L;
    public f71 M;
    public Boolean N;
    public fz7 O;
    public g3b P;
    public boolean Q;
    public boolean R;
    public int S;
    public int T;
    public String U;
    public qy7 V;
    public f3b W;
    public boolean X;
    public final mz7 Y;
    public final HashMap Z;
    public y95 a;
    public final HashMap a0;
    public final lz7[] b;
    public final hz7[] b0;
    public final ArrayList c;
    public final ph4[] c0;
    public final HashSet d;
    public final qy7 d0;
    public final HashSet e;
    public final ai4 e0;
    public boolean f;
    public String f0;
    public boolean g0;
    public boolean h;
    public int h0;
    public int i0;
    public boolean j0;
    public boolean k0;
    public byte l0;
    public final HashSet m0;
    public boolean n;
    public final HashSet n0;
    public int o0;
    public boolean p0;
    public HashSet q0;
    public boolean r;
    public final v08 r0;
    public boolean s;
    public boolean s0;
    public boolean t0;
    public final HashSet u0;
    public final rz7[] v0;
    public int w;
    public bi9 w0;
    public jt1 x;
    public bi9 x0;
    public dz7 y;
    public int y0;
    public boolean z0;

    public pz7() {
        super(null);
        float f;
        this.b = new lz7[]{new lz7(), new lz7(), new lz7()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.w = hwa.S0;
        this.U = "";
        boolean z = ep7.e1().getBoolean("news_expanded", false);
        this.X = z;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.Y = new mz7(this, f, f);
        this.Z = new HashMap();
        this.a0 = new HashMap();
        this.b0 = new hz7[3];
        this.c0 = new ph4[3];
        this.d0 = new qy7(this, (byte) 9);
        this.e0 = new ai4(new au3((byte) 27), new lf3(qh4.i(this.currentAccount), (byte) 1));
        this.h0 = -1;
        this.m0 = new HashSet();
        this.n0 = new HashSet();
        this.o0 = 1;
        this.r0 = new v08(this.currentAccount, new ry7(this, (byte) 6));
        this.u0 = new HashSet();
        this.v0 = new rz7[2];
        this.y0 = -1;
        this.B0 = -1;
        this.D0 = new HashMap();
        this.E0 = new int[]{-1, -1, -1};
        this.G0 = new pp4[2];
    }

    public static TLRPC.Message I1(ArrayList arrayList) {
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

    public static String K1(int i, ug7 ug7Var) {
        return i + "_" + ug7.B0(ug7Var.k) + "_" + ug7Var.f1();
    }

    public static String O1(TLRPC.Message message) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(ug7.B0(message));
        sb.append(":");
        if (message.grouped_id != 0) {
            valueOf = "g" + message.grouped_id;
        } else {
            valueOf = Integer.valueOf(message.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static void Q0(int i, pp4 pp4Var, nr7 nr7Var, ArrayList arrayList) {
        if (nr7Var != null) {
            ArrayList arrayList2 = nr7Var.c;
            ArrayList arrayList3 = nr7Var.b;
            if (!arrayList3.isEmpty()) {
                ep7.s1(i).k4(arrayList3, true);
            }
            if (!arrayList2.isEmpty()) {
                ep7.s1(i).d4(arrayList2, true);
            }
        }
        pp4Var.b = nr7Var;
        pp4Var.c = arrayList;
        pp4Var.a = true;
        rh5 rh5Var = (rh5) pp4Var.d;
        pp4Var.d = null;
        if (rh5Var != null) {
            rh5Var.run();
        }
    }

    public static boolean Z0(lz7 lz7Var) {
        ArrayList arrayList = lz7Var.a;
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

    public static boolean a1(lz7 lz7Var) {
        ArrayList arrayList = lz7Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof ug7) {
                return true;
            }
        }
        return false;
    }

    public static float c1(View view, float f) {
        int height;
        if (view instanceof tg4) {
            tg4 tg4Var = (tg4) view;
            if (f < 0.0f) {
                f = tg4Var.getProgress();
            }
            height = cm.X1(Math.max(0.0f, Math.min(1.0f, f)), tg4Var.j0, tg4Var.k0);
        } else if (view instanceof cg4) {
            cg4 cg4Var = (cg4) view;
            if (f < 0.0f) {
                f = cg4Var.getProgress();
            }
            int i = cg4Var.V.p;
            int i2 = cg4Var.W.p;
            return (1.0f - cg4Var.j0) * cm.X1(Math.max(0.0f, Math.min(1.0f, f)), i, i2);
        } else {
            height = view.getHeight();
        }
        return height;
    }

    public static void f2(lz7 lz7Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = lz7Var.a;
            HashSet hashSet = lz7Var.b;
            if (i < arrayList.size()) {
                if ((arrayList.get(i) instanceof ug7) && (i2 = i2 + 1) > 300) {
                    int i3 = i - 1;
                    ug7 ug7Var = (ug7) arrayList.remove(i);
                    ArrayList arrayList2 = (ArrayList) lz7Var.c.remove(ug7Var);
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            ug7 ug7Var2 = (ug7) obj;
                            if (ug7Var2 != null && ug7Var2.k != null) {
                                hashSet.remove(ug7.B0(ug7Var2.k) + ":" + ug7Var2.k.id);
                            }
                        }
                    } else if (ug7Var.k != null) {
                        hashSet.remove(ug7.B0(ug7Var.k) + ":" + ug7Var.k.id);
                    }
                    i = i3;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public static boolean g1(TL_feed.FeedPosition feedPosition, TL_feed.FeedPosition feedPosition2) {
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

    public static f6c h0(pz7 pz7Var) {
        return pz7Var.resourceProvider;
    }

    public static f6c i0(pz7 pz7Var) {
        return pz7Var.resourceProvider;
    }

    public static void o0(gh4 gh4Var, int i, HashSet hashSet) {
        String lowerCase;
        ArrayList arrayList = gh4Var.i;
        String l = v08.l(i);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(l);
        String l2 = v08.l(i);
        ArrayList arrayList3 = new ArrayList();
        ArrayList o = boc.o(l2);
        int size = o.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = o.get(i3);
            i3++;
            String i4 = v08.i(((tnc) obj).a);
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
            String A0 = rmc.A0(rmc.F0(str3, null, null, true));
            if (A0 == null) {
                A0 = str3;
            }
            arrayList.add(new eh4(A0, str3, null));
            if (str3.equals(l) || hashSet.contains(str3)) {
                gh4Var.j.add(str3);
            }
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(on6.M0(2131747871, null).concat(" ￼"));
        mq2 mq2Var = new mq2(2131232463, 2);
        mq2Var.c(cm.M(12.0f));
        spannableStringBuilder.setSpan(mq2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        arrayList.add(new eh4(spannableStringBuilder, "more", null));
    }

    public static void r0(ViewGroup viewGroup, boolean z) {
        float f;
        vf7 vf7Var;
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
        ViewPropertyAnimator interpolator = animate.alpha(f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(i83.h);
        if (z) {
            vf7Var = null;
        } else {
            vf7Var = new vf7(viewGroup, (byte) 16);
        }
        interpolator.withEndAction(vf7Var).start();
    }

    public static void x0(lz7 lz7Var, List list, rh4 rh4Var) {
        HashMap hashMap = lz7Var.d;
        if (rh4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(O1(message))) {
                    hashMap.put(O1(message), rh4Var);
                }
            }
        }
    }

    public final void A0(ArrayList arrayList, ArrayList arrayList2) {
        getMessagesController().k4(arrayList, false);
        getMessagesController().d4(arrayList2, false);
        getMessagesStorage().q1(arrayList, arrayList2, true, true);
    }

    public final void A1(int i, boolean z) {
        TL_feed.TL_feed_getForYou tL_feed_getForYou;
        TL_feed.FeedPosition feedPosition;
        ez7 ez7Var;
        lz7 lz7Var = this.b[i];
        if (!this.h) {
            if (lz7Var.s) {
                lz7Var.w |= z;
            } else if (z || !lz7Var.u) {
                if (i == 2) {
                    if (!TextUtils.isEmpty(this.U)) {
                        if (!z && (this.V != null || !lz7Var.t)) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                String str = this.U;
                lz7Var.x = z;
                lz7Var.y = z;
                boolean z2 = true;
                if (z) {
                    lz7Var.f.clear();
                    lz7Var.E = false;
                    if (i == 0 || i == 1) {
                        lz7Var.F = System.currentTimeMillis();
                        j2(i, true);
                    }
                } else if (!lz7Var.t && (i == 0 || i == 1)) {
                    lz7Var.F = System.currentTimeMillis();
                }
                if (z && (ez7Var = lz7Var.i) != null) {
                    ez7Var.setRefreshing(true);
                }
                lz7Var.s = true;
                lz7Var.v = false;
                g2(lz7Var);
                if (z) {
                    Q1(i);
                }
                if (i != 0 && i != 2) {
                    TL_feed.TL_feed_getFeed tL_feed_getFeed = new TL_feed.TL_feed_getFeed();
                    tL_feed_getFeed.limit = 30;
                    if (z) {
                        feedPosition = null;
                    } else {
                        feedPosition = lz7Var.G;
                    }
                    tL_feed_getFeed.offset_position = feedPosition;
                    tL_feed_getForYou = tL_feed_getFeed;
                } else {
                    TL_feed.TL_feed_getForYou tL_feed_getForYou2 = new TL_feed.TL_feed_getForYou();
                    tL_feed_getForYou2.limit = 30;
                    if (i == 2) {
                        tL_feed_getForYou2.query = str;
                    }
                    if (i != 0 || !z || !lz7Var.z) {
                        z2 = false;
                    }
                    tL_feed_getForYou2.refresh = z2;
                    lz7Var.z = false;
                    tL_feed_getForYou = tL_feed_getForYou2;
                }
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getForYou, new sm7(this, lz7Var, i, str, z)), this.classGuid);
            }
        }
    }

    public final void B0(int i) {
        this.E0[i] = -1;
        lz7 lz7Var = this.b[i];
        Iterator it = this.D0.entrySet().iterator();
        while (it.hasNext()) {
            oz7 oz7Var = (oz7) ((Map.Entry) it.next()).getValue();
            if (oz7Var.c == i) {
                ArrayList arrayList = lz7Var.a;
                ug7 ug7Var = oz7Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        if (arrayList.get(i2) == ug7Var) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(oz7Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void B1(int i) {
        if (i == 0 || i == 1) {
            lz7 lz7Var = this.b[i];
            if (!lz7Var.A && !lz7Var.B && !this.h) {
                lz7Var.A = true;
                pp4[] pp4VarArr = this.G0;
                pp4 pp4Var = pp4VarArr[i];
                pp4VarArr[i] = null;
                pp4 pp4Var2 = pp4Var;
                if (pp4Var == null) {
                    int i2 = this.currentAccount;
                    Object obj = new Object();
                    sr7 a0 = sr7.a0(i2);
                    a0.a.b(new rh5(a0, i, new is0(i2, obj, (byte) 3), (byte) 16));
                    pp4Var2 = obj;
                }
                if (pp4Var2.a) {
                    v0(i, pp4Var2);
                } else {
                    pp4Var2.d = new rh5(this, i, pp4Var2, (byte) 19);
                }
            }
        }
    }

    public final hz7 C0(int i) {
        int U;
        kz7 kz7Var = this.b[i].g;
        if (kz7Var != null && kz7Var.getChildCount() != 0 && kz7Var.canScrollVertically(-1)) {
            float height = (kz7Var.getHeight() - kz7Var.getPaddingBottom()) / 2.0f;
            for (int i2 = 0; i2 < kz7Var.getChildCount(); i2++) {
                View childAt = kz7Var.getChildAt(i2);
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

    public final void C1(lz7 lz7Var) {
        kz7 kz7Var;
        int i;
        int i2;
        if (!this.h && (kz7Var = lz7Var.g) != null) {
            int K0 = kz7Var.j3.K0();
            int M0 = lz7Var.g.j3.M0();
            if (K0 >= 0) {
                TLRPC.Message message = null;
                while (K0 <= M0) {
                    zqc G = lz7Var.g.k3.G(K0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof ug7) {
                            TLRPC.Message message2 = ((ug7) obj).k;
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
                    if (g1(feedPosition, lz7Var.H)) {
                        lz7Var.H = feedPosition;
                        sr7 messagesStorage = getMessagesStorage();
                        messagesStorage.a.b(new ln7(messagesStorage, lz7Var.G, lz7Var.H, (byte) 6));
                        j2(1, true);
                        xy7 xy7Var = lz7Var.I;
                        if (xy7Var != null) {
                            cm.r(xy7Var);
                        }
                        xy7 xy7Var2 = new xy7(this, lz7Var, (byte) 1);
                        lz7Var.I = xy7Var2;
                        cm.g3(xy7Var2, 500L);
                    }
                }
            }
        }
    }

    public final void D0(int i, ug7 ug7Var) {
        String j;
        String str;
        boolean z;
        int i2;
        TLRPC.Message message;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        v08 v08Var = this.r0;
        if (i == 0 && ug7Var != null && v08Var.k(ug7Var.k) == 2 && (j = v08Var.j(ug7Var.k)) != null && !"?".equals(j)) {
            boc bocVar = getMessagesController().o4;
            String l = v08.l(this.currentAccount);
            bocVar.getClass();
            StringBuilder sb = new StringBuilder("opened ");
            String str2 = null;
            if (ug7Var == null) {
                str = null;
            } else {
                str = ug7.B0(ug7Var.k) + "_" + ug7Var.f1();
            }
            ny6.v(sb, str, " ", j, ">");
            sb.append(l);
            sb.append(" text=");
            if (ug7Var != null && ug7Var.k.translatedText != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append(" tlang=");
            if (ug7Var != null) {
                str2 = ug7Var.k.translatedToLanguage;
            }
            sb.append(str2);
            sb.append(" edit=");
            if (ug7Var == null) {
                i2 = 0;
            } else {
                i2 = ug7Var.k.edit_date;
            }
            sb.append(i2);
            Log.d("NEWSTR", sb.toString());
            if (ug7Var != null && ug7Var.k != null && !TextUtils.isEmpty(j) && !TextUtils.isEmpty(l) && !j.equals(l) && (tL_textWithEntities = (message = ug7Var.k).translatedText) != null && !TextUtils.isEmpty(tL_textWithEntities.text) && l.equals(message.translatedToLanguage)) {
                long B0 = ug7.B0(ug7Var.k);
                ?? obj = new Object();
                obj.a = message.edit_date;
                obj.b = j;
                obj.c = l;
                obj.d = message.translatedText;
                synchronized (bocVar.w) {
                    bocVar.w.put(B0 + "_" + message.id, obj);
                }
                Log.d("NEWSTR", "premium=" + bocVar.getUserConfig().p() + " chatTr=" + bocVar.r() + " avail=" + bocVar.v(B0) + " hasSetting=" + bocVar.a.indexOfKey(B0) + " hidden=" + bocVar.z(B0) + " restricted=" + bocVar.w(j) + " chatTo=" + bocVar.m(B0));
                if (bocVar.getUserConfig().p() && bocVar.r() && bocVar.v(B0) && bocVar.a.indexOfKey(B0) < 0 && !bocVar.z(B0) && !bocVar.w(j)) {
                    synchronized (bocVar) {
                        bocVar.b.add(Long.valueOf(B0));
                        bocVar.e.put(Long.valueOf(B0), j);
                        if (!l.equals(bocVar.m(B0))) {
                            bocVar.d.put(Long.valueOf(B0), l);
                        }
                        bocVar.a.put(B0, Boolean.TRUE);
                    }
                    bocVar.I();
                    ArrayList arrayList = (ArrayList) bocVar.n.X.f(B0);
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj2 = arrayList.get(i3);
                            i3++;
                            ug7 ug7Var2 = (ug7) obj2;
                            if (ug7Var2 != null && bocVar.a(ug7Var2.k) && ug7Var2.n6(false)) {
                                v18.f(bocVar.currentAccount).k(2, 0);
                            }
                        }
                    }
                    v18.f(bocVar.currentAccount).k(134, Long.valueOf(B0), Boolean.TRUE);
                }
            }
        }
    }

    public final void D1(int i) {
        TL_feed.TL_feed_getFeed tL_feed_getFeed;
        if (!this.h) {
            if (i == 0 || i == 1) {
                lz7[] lz7VarArr = this.b;
                lz7 lz7Var = lz7VarArr[i];
                if (!lz7Var.B) {
                    lz7Var.D = true;
                } else if (!a1(lz7Var)) {
                    lz7Var.D = false;
                    lz7Var.F = System.currentTimeMillis();
                } else if (!lz7Var.s && !lz7Var.C) {
                    long currentTimeMillis = System.currentTimeMillis();
                    if (i == 0) {
                        long j = lz7Var.F;
                        if (j != 0 && currentTimeMillis >= j && currentTimeMillis - j < 600000) {
                            lz7Var.D = false;
                            return;
                        }
                    }
                    lz7Var.D = false;
                    lz7Var.F = currentTimeMillis;
                    if (!this.h) {
                        if (i == 0 || i == 1) {
                            lz7 lz7Var2 = lz7VarArr[i];
                            if (!lz7Var2.C && !lz7Var2.s) {
                                lz7Var2.C = true;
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
                                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getFeed, new qn7(this, lz7Var2, i)), this.classGuid);
                            }
                        }
                    }
                } else {
                    lz7Var.D = false;
                }
            }
        }
    }

    @Override
    public final ca5 E() {
        return getBaseSimpleGlass().f();
    }

    public final void E0() {
        lz7[] lz7VarArr;
        int i = this.w;
        int i2 = hwa.S0;
        if (i != i2) {
            this.w = i2;
            for (lz7 lz7Var : this.b) {
                kz7 kz7Var = lz7Var.g;
                if (kz7Var != null) {
                    kz7Var.getRecycledViewPool().a();
                    for (int i3 = 0; i3 < lz7Var.g.getChildCount(); i3++) {
                        View childAt = lz7Var.g.getChildAt(i3);
                        if (childAt instanceof tg4) {
                            tg4 tg4Var = (tg4) childAt;
                            if (tg4Var.I0 != hwa.S0) {
                                ug7 ug7Var = tg4Var.T;
                                if (ug7Var != null) {
                                    tg4Var.x(ug7Var, tg4Var.U);
                                } else {
                                    tg4Var.a();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void E1() {
        if (!this.h) {
            F1();
            mz7 mz7Var = this.Y;
            if (!mz7Var.b()) {
                Iterator it = this.Z.values().iterator();
                boolean z = false;
                while (it.hasNext()) {
                    mz7 mz7Var2 = (mz7) it.next();
                    if (mz7Var2.b()) {
                        z = true;
                    } else if (mz7Var2.b == mz7Var.b) {
                        it.remove();
                    }
                }
                for (mz7 mz7Var3 : this.a0.values()) {
                    z |= mz7Var3.b();
                }
                if (!z) {
                    Arrays.fill(this.b0, (Object) null);
                    lz7[] lz7VarArr = this.b;
                    for (lz7 lz7Var : lz7VarArr) {
                        kz7 kz7Var = lz7Var.g;
                        if (wz8.B(kz7Var)) {
                            int i = kz7.J3;
                            kz7Var.S1();
                        }
                    }
                    for (int i2 = 0; i2 < lz7VarArr.length; i2++) {
                        L1(i2);
                        J1(i2);
                    }
                }
            }
        }
    }

    public final void F0() {
        oo3 oo3Var = this.H;
        if (oo3Var != null && this.Q) {
            oo3Var.post(new vf7(oo3Var, (byte) 18));
            this.H.r.getText().clear();
            cm.w1(this.H.r);
            this.H.r.clearFocus();
            this.H.setCloseButtonVisible(false);
            Y1(false);
        }
    }

    public final void F1() {
        int i = 0;
        while (true) {
            lz7[] lz7VarArr = this.b;
            if (i < lz7VarArr.length) {
                kz7 kz7Var = lz7VarArr[i].g;
                if (kz7Var != null) {
                    for (int i2 = 0; i2 < kz7Var.getChildCount(); i2++) {
                        View childAt = kz7Var.getChildAt(i2);
                        if (childAt instanceof tg4) {
                            ((tg4) childAt).B();
                        } else if (childAt instanceof cg4) {
                            ((cg4) childAt).p();
                        }
                    }
                    u0(i);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void G0(String str) {
        if (cm.g(str)) {
            d51.b0(this).i(on6.M0(2131743714, null)).j();
        }
    }

    public final void G1(int i) {
        if (i != 0 && i != 1) {
            return;
        }
        lz7 lz7Var = this.b[i];
        if (i == 1 && lz7Var.E) {
            lz7Var.E = false;
            j2(1, true);
            A1(1, true);
            return;
        }
        lz7Var.f.clear();
        j2(i, true);
        S1(i);
    }

    public final FrameLayout H0(Context context, int i) {
        int i2;
        int i3;
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(cm.M(24.0f), cm.M(24.0f), cm.M(24.0f), cm.M(24.0f));
        frameLayout.addView(linearLayout, zdf.e(-1, -2, 17));
        xf0 xf0Var = new xf0(context);
        linearLayout.addView(xf0Var, zdf.r(130, 130, 1));
        l47.d0(this.currentAccount).f2(xf0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        if (i == 1) {
            i2 = 2131747919;
        } else if (i == 2) {
            i2 = 2131747920;
        } else {
            i2 = 2131747921;
        }
        textView.setText(on6.M0(i2, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(cm.o());
        m7c.X(textView, j6c.A6, getResourceProvider());
        textView.setGravity(17);
        TextView m = wz8.m(linearLayout, textView, zdf.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        if (i == 1) {
            i3 = 2131747922;
        } else if (i == 2) {
            i3 = 2131747923;
        } else {
            i3 = 2131747924;
        }
        m.setText(on6.M0(i3, null));
        m.setTextSize(14.0f);
        m7c.X(m, j6c.s6, getResourceProvider());
        m.setGravity(17);
        linearLayout.addView(m, zdf.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final void H1(qz7 qz7Var) {
        rz7 rz7Var;
        if (!TextUtils.isEmpty(qz7Var.f) && getParentActivity() != null) {
            rz7[] rz7VarArr = this.v0;
            int length = rz7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    rz7Var = rz7VarArr[i];
                    if (rz7Var != null && (rz7Var.d.contains(qz7Var) || rz7Var.c.contains(qz7Var))) {
                        break;
                    }
                    i++;
                } else {
                    rz7Var = null;
                    break;
                }
            }
            if (rz7Var != null) {
                TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
                tL_messages_clickSponsoredMessage.random_id = qz7Var.b.random_id;
                tL_messages_clickSponsoredMessage.media = false;
                ConnectionsManager.getInstance(rz7Var.a).sendRequest(tL_messages_clickSponsoredMessage, null);
            }
            l21.t(getParentActivity(), Uri.parse(qz7Var.f), true, false, false, null, null, false, getMessagesController().q4.K2.f, false, false);
        }
    }

    public final fk2 I0(Context context) {
        ?? imageView = new ImageView(context);
        imageView.f(2131624331, 130, 130, null);
        imageView.d();
        TextView textView = new TextView(context);
        textView.setText(on6.M0(2131745404, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(cm.o());
        m7c.X(textView, j6c.A6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(on6.M0(2131745411, null));
        textView2.setTextSize(14.0f);
        m7c.X(textView2, j6c.s6, getResourceProvider());
        textView2.setGravity(17);
        fk2 fk2Var = new fk2(context, textView, textView2, imageView);
        fk2Var.setOrientation(1);
        fk2Var.setGravity(17);
        fk2Var.setPadding(cm.M(24.0f), cm.M(12.0f), cm.M(24.0f), cm.M(12.0f));
        fk2Var.addView((View) imageView, zdf.t(130, 130, 1, 0, 0, 0, 16));
        fk2Var.addView(textView, zdf.o(-1, -2));
        fk2Var.addView(textView2, zdf.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return fk2Var;
    }

    @Override
    public final void J() {
        E0();
        jt1 jt1Var = this.x;
        if (jt1Var != null) {
            D1(jt1Var.getCurrentPosition());
        }
    }

    public final kz7 J0(Context context, int i) {
        lz7 lz7Var = this.b[i];
        kz7 kz7Var = new kz7(this, context, i, new e(this, i, lz7Var, context, (byte) 7), new xf(this, i, lz7Var, (byte) 10), new rh(this, i, (byte) 18));
        kz7Var.setClipToPadding(false);
        kz7Var.setPadding(0, U0(), 0, V0(i));
        kz7Var.l(new gz7(this, i, kz7Var, lz7Var));
        this.glassEngine.b(kz7Var);
        return kz7Var;
    }

    public final void J1(int i) {
        kz7 kz7Var;
        int height;
        Iterator it;
        float size;
        qz7 qz7Var;
        int i2;
        qz7 qz7Var2;
        int indexOf;
        int i3;
        rz7 rz7Var;
        int i4;
        View view;
        Integer num;
        float f;
        rz7 n0 = n0(i);
        lz7 lz7Var = this.b[i];
        if (n0 != null) {
            ArrayList arrayList = n0.d;
            ArrayList arrayList2 = n0.c;
            if (!this.h) {
                kz7 kz7Var2 = lz7Var.g;
                HashMap hashMap = lz7Var.J;
                if (kz7Var2 != null && lz7Var.t) {
                    if ((!lz7Var.s || !lz7Var.x) && !lz7Var.v && !f1() && (height = (kz7Var = lz7Var.g).getHeight()) > 0) {
                        HashMap hashMap2 = new HashMap();
                        for (int i5 = 0; i5 < kz7Var.getChildCount(); i5++) {
                            View childAt = kz7Var.getChildAt(i5);
                            if (childAt instanceof tg4) {
                                tg4 tg4Var = (tg4) childAt;
                                if (tg4Var.getMessage() != null) {
                                    String O1 = O1(tg4Var.getMessage().k);
                                    hashMap2.put(O1, childAt);
                                    hashMap.put(O1, Integer.valueOf(childAt.getHeight()));
                                }
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = lz7Var.a;
                        int size2 = arrayList4.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            Object obj = arrayList4.get(i6);
                            i6++;
                            if (obj instanceof ug7) {
                                arrayList3.add(O1(((ug7) obj).k));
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
                                qz7Var = null;
                                if (arrayList2.isEmpty()) {
                                    break;
                                }
                                if (arrayList.isEmpty()) {
                                    qz7Var2 = null;
                                } else {
                                    qz7Var2 = (qz7) y40.g(i7, arrayList);
                                }
                                if (qz7Var2 == null) {
                                    indexOf = -1;
                                } else {
                                    indexOf = arrayList3.indexOf(qz7Var2.i);
                                }
                                if (qz7Var2 != null) {
                                    if (indexOf < 0) {
                                        break;
                                    }
                                    i2 = i7;
                                    i3 = n0.f;
                                } else {
                                    i2 = i7;
                                    i3 = n0.e;
                                }
                                int i10 = i3 + indexOf;
                                int size4 = (qz7Var2 != null && lz7Var.u) ? arrayList3.size() - 1 : arrayList3.size();
                                int i11 = indexOf + 1;
                                float f3 = 0.0f;
                                while (true) {
                                    rz7Var = n0;
                                    if (i11 >= size4) {
                                        break;
                                    }
                                    View view2 = (View) hashMap2.get(arrayList3.get(i11));
                                    if (view2 == null && i11 > i8) {
                                        i4 = i2;
                                    } else {
                                        i4 = 0;
                                    }
                                    if (i4 != 0 && qz7Var2 != null) {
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
                                    if (i11 >= i10 && (qz7Var2 == null || f3 >= (height << 1))) {
                                        if (view != null) {
                                            if (view.getBottom() >= height) {
                                                break;
                                            }
                                        } else if (i4 != 0) {
                                            break;
                                        }
                                    }
                                    i11++;
                                    n0 = rz7Var;
                                }
                                i11 = -1;
                                if (i11 < 0 && qz7Var2 == null && lz7Var.u) {
                                    i11 = Math.min(i10, arrayList3.size() - 1);
                                }
                                if (i11 < 0) {
                                    break;
                                }
                                qz7 qz7Var3 = (qz7) arrayList2.remove(0);
                                qz7Var3.i = (String) arrayList3.get(i11);
                                arrayList.add(qz7Var3);
                                i7 = i2;
                                i9 = i7;
                                n0 = rz7Var;
                            }
                            i2 = i7;
                            if (i9 != 0) {
                                g2(lz7Var);
                            }
                            if (!arrayList.isEmpty()) {
                                qz7Var = (qz7) y40.g(i2, arrayList);
                            }
                            qz7 qz7Var4 = qz7Var;
                            if (arrayList2.isEmpty()) {
                                if (qz7Var4 == null || (arrayList3.indexOf(qz7Var4.i) <= i8 && !lz7Var.u)) {
                                    Q1(i);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void K0(Context context, int i) {
        lz7 lz7Var = this.b[i];
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        nz7 nz7Var = new nz7(context);
        jn0 jn0Var = this.H0;
        if (jn0Var == null) {
            y95 y95Var = new y95();
            this.a = y95Var;
            y95Var.a(getThemedColor(j6c.X5));
            jn0 jn0Var2 = new jn0(y95Var, y95Var, y95Var);
            this.H0 = jn0Var2;
            jn0Var = jn0Var2;
        }
        hn0 c = jn0Var.c(nz7Var, new an0(j6c.X5, this.resourceProvider), false);
        c.r(cm.M(8.0f));
        c.s(cm.M(22.0f));
        nz7Var.setBackground(c);
        nz7Var.setPadding(cm.M(11.0f), cm.M(11.0f), cm.M(11.0f), cm.M(11.0f));
        nkf.b(nz7Var, 0.02f, 1.2f);
        int i2 = j6c.Bi;
        int themedColor = getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(cm.M(14.0f), 0, cm.M(16.0f), 0);
        linearLayout.setDuplicateParentStateEnabled(true);
        int M = cm.M(19.0f);
        int themedColor2 = getThemedColor(j6c.xi);
        int p1 = j6c.p1(0.18f, getThemedColor(i2));
        linearLayout.setBackground(j6c.g0(M, M, M, M, themedColor2, p1, p1));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232460);
        imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
        linearLayout.addView(imageView, zdf.r(16, 16, 16));
        TextView textView = new TextView(context);
        textView.setTextSize(14.0f);
        textView.setTypeface(cm.o());
        textView.setSingleLine(true);
        textView.setTextColor(themedColor);
        textView.setText(on6.M0(2131747906, null));
        linearLayout.addView(textView, zdf.t(-2, -2, 16, 5, 0, 0, 0));
        nz7Var.addView(linearLayout, zdf.e(-2, -1, 17));
        nz7Var.setOnClickListener(new v0(this, i, (byte) 14));
        nz7Var.setVisibility(4);
        nz7Var.setAlpha(0.0f);
        frameLayout.addView(nz7Var, zdf.e(-2, -1, 17));
        lz7Var.j = frameLayout;
        lz7Var.k = nz7Var;
        lz7Var.l = linearLayout;
        lz7Var.m = imageView;
        lz7Var.n = textView;
        lz7Var.o = Boolean.FALSE;
    }

    public final void L0(String str) {
        int i;
        HashSet g = h08.g(this.currentAccount);
        if (g == null) {
            g = new HashSet();
        }
        if (g.add(str)) {
            h08.o(this.currentAccount, g);
            h08.k(this.currentAccount, null);
        }
        w0();
        boolean[] zArr = new boolean[1];
        String F0 = rmc.F0(str, zArr, null, true);
        if (zArr[0]) {
            i = 2131754349;
        } else {
            i = 2131754348;
        }
        d51.b0(this).K(2131624121, rmc.y0(cm.V2(on6.a0(null, null, i, F0))), on6.M0(2131745093, null), new qy7(this, (byte) 14)).j();
    }

    public final void L1(int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pz7.L1(int):void");
    }

    public final String M0(int i, ug7 ug7Var) {
        String j;
        if (i == 0 && ug7Var != null && v08.f(this.currentAccount)) {
            TLRPC.Message message = ug7Var.k;
            v08 v08Var = this.r0;
            if (v08Var.k(message) != 0 && (j = v08Var.j(ug7Var.k)) != null && !"?".equals(j) && rmc.F0(j, null, null, false) != null) {
                return j;
            }
        }
        return null;
    }

    public final void M1(zw1 zw1Var, int i, ug7 ug7Var) {
        th4 N0 = N0(i, ug7Var, "open_post", null);
        rh4 rh4Var = N0.f;
        if (rh4Var != null) {
            zw1Var.Ob = new q01(rh4Var, new int[]{N0.d}, ug7Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        zw1Var.Pb = N0;
    }

    public final th4 N0(int i, ug7 ug7Var, String str, String str2) {
        long j;
        int f1;
        String str3;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-ug7.B0(ug7Var.k)));
        long B0 = ug7.B0(ug7Var.k);
        if (M0 != null && !M0.min) {
            j = M0.access_hash;
        } else {
            j = 0;
        }
        lz7[] lz7VarArr = this.b;
        Integer num = (Integer) lz7VarArr[i].e.get(O1(ug7Var.k));
        if (num != null) {
            f1 = num.intValue();
        } else {
            f1 = ug7Var.f1();
        }
        if (i == 2) {
            str3 = "search";
        } else if (i == 1) {
            str3 = "added";
        } else {
            str3 = "feed";
        }
        return new th4(B0, j, f1, str, str2, str3, (rh4) lz7VarArr[i].d.get(O1(ug7Var.k)), qh4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final c8 N1(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, boolean z2, int i, String str, Runnable runnable) {
        c8 c8Var = new c8(0, this.resourceProvider, getParentActivity(), z, z2);
        c8Var.k(str, i, null);
        c8Var.setMinimumWidth(160);
        c8Var.setOnClickListener(new k36(this, runnable, (byte) 15));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        return c8Var;
    }

    public final LinearLayout O0(int i, Runnable runnable, Runnable runnable2) {
        boolean z;
        int i2;
        int i3;
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(cm.M(220.0f));
        linearLayout.setMinimumHeight(cm.M(64.0f));
        int themedColor = getThemedColor(j6c.z8);
        int themedColor2 = getThemedColor(j6c.y8);
        int themedColor3 = getThemedColor(j6c.C5);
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
            linearLayout2.addView(imageView, zdf.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            if (z) {
                i3 = 2131747911;
            } else {
                i3 = 2131747904;
            }
            textView.setText(on6.M0(i3, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, zdf.t(-2, -2, 1, 0, 3, 0, 0));
            float M = cm.M(i);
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
            linearLayout2.setOnClickListener(new d03(z, runnable, runnable2, (byte) 2));
            linearLayout.addView(linearLayout2, zdf.l(1.0f, 0, -1));
        }
        return linearLayout;
    }

    public final int P0(int i) {
        lz7 lz7Var = this.b[i];
        kz7 kz7Var = lz7Var.g;
        int i2 = -1;
        if (kz7Var != null && kz7Var.getChildCount() != 0) {
            int round = Math.round(W0(i));
            for (int i3 = 0; i3 < lz7Var.g.getChildCount(); i3++) {
                View childAt = lz7Var.g.getChildAt(i3);
                lz7Var.g.getClass();
                int U = RecyclerView.U(childAt);
                if (U >= 0 && childAt.getBottom() > cm.M(1.0f) + round && (i2 < 0 || U < i2)) {
                    i2 = U;
                }
            }
        }
        return i2;
    }

    public final void P1(th4 th4Var) {
        this.e0.b();
        String i = qh4.i(this.currentAccount);
        if (i != null) {
            qh4.e.postRunnable(new kh4(i, th4Var, (byte) 0));
        }
    }

    public final void Q1(int i) {
        rz7 n0 = n0(i);
        if (n0 != null && !this.h) {
            int i2 = this.classGuid;
            py7 py7Var = new py7(this, i, (byte) 1);
            if (!n0.g && !n0.h && n0.c.isEmpty()) {
                n0.g = true;
                TL_feed.TL_feed_getSponsoredMessages tL_feed_getSponsoredMessages = new TL_feed.TL_feed_getSponsoredMessages();
                tL_feed_getSponsoredMessages.for_you = n0.b;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(n0.a);
                int sendRequestTyped = connectionsManager.sendRequestTyped(tL_feed_getSponsoredMessages, new tc((byte) 0), new tm7(n0, py7Var, (byte) 2));
                if (i2 != 0) {
                    connectionsManager.bindRequestToGuid(sendRequestTyped, i2);
                }
            }
        }
    }

    public final void R0() {
        boolean z;
        if (ep7.s1(this.currentAccount).d4.getBoolean("news_pinch_done", false)) {
            return;
        }
        ep7.s1(this.currentAccount).d4.edit().putBoolean("news_pinch_done", true).apply();
        this.z0 = true;
        if (this.Y.b > 0.5f) {
            z = true;
        } else {
            z = false;
        }
        this.A0 = z;
        lz7[] lz7VarArr = this.b;
        g2(lz7VarArr[0]);
        g2(lz7VarArr[1]);
    }

    public final void R1(int i) {
        TLRPC.Message message;
        if (i != 0 && i != 1) {
            return;
        }
        lz7 lz7Var = this.b[i];
        sr7 messagesStorage = getMessagesStorage();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = lz7Var.a;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            if (obj instanceof ug7) {
                i2++;
                if (i2 > 300) {
                    break;
                }
                ug7 ug7Var = (ug7) obj;
                ArrayList arrayList3 = (ArrayList) lz7Var.c.get(ug7Var);
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    int size2 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList3.get(i4);
                        i4++;
                        ug7 ug7Var2 = (ug7) obj2;
                        if (ug7Var2 != null && (message = ug7Var2.k) != null) {
                            arrayList.add(message);
                        }
                    }
                } else {
                    TLRPC.Message message2 = ug7Var.k;
                    if (message2 != null) {
                        arrayList.add(message2);
                    }
                }
            }
        }
        TL_feed.FeedPosition feedPosition = lz7Var.G;
        TL_feed.FeedPosition feedPosition2 = lz7Var.H;
        messagesStorage.getClass();
        messagesStorage.a.b(new tj7(messagesStorage, i, new ArrayList(arrayList), feedPosition, feedPosition2, (byte) 23));
    }

    public final int S0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pz7.S0():int");
    }

    public final void S1(int i) {
        lz7 lz7Var;
        kz7 kz7Var;
        if (i >= 0) {
            lz7[] lz7VarArr = this.b;
            if (i < lz7VarArr.length && (kz7Var = (lz7Var = lz7VarArr[i]).g) != null) {
                if (kz7Var.j3.K0() < 2) {
                    lz7Var.g.E0(0);
                    return;
                }
                this.b0[i] = null;
                f87 f87Var = lz7Var.h;
                if (f87Var == null) {
                    kz7 kz7Var2 = lz7Var.g;
                    f87Var = new f87(kz7Var2, kz7Var2.j3);
                    lz7Var.h = f87Var;
                    f87Var.h = new ny7(this);
                    f87Var.i = new w14(this, (byte) 1);
                }
                f87Var.e(1);
                lz7Var.h.d(0, 0, false, false);
            }
        }
    }

    public final void T0(int i, ug7 ug7Var, ArrayList arrayList) {
        String sb;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-ug7.B0(ug7Var.k)));
        if (TextUtils.isEmpty(dg2.K(M0, false))) {
            sb = null;
        } else {
            String K = dg2.K(getMessagesController().M0(Long.valueOf(-ug7.B0(ug7Var.k))), false);
            String k = y40.k(new StringBuilder("https://"), getMessagesController().S2, "/");
            if (!TextUtils.isEmpty(K)) {
                StringBuilder p = wz8.p(k, K, "/");
                p.append(ug7Var.f1());
                sb = p.toString();
            } else {
                StringBuilder l = y40.l(k, "c/");
                l.append(-ug7.B0(ug7Var.k));
                l.append("/");
                l.append(ug7Var.f1());
                sb = l.toString();
            }
        }
        tva tvaVar = new tva(getParentActivity(), arrayList, null, dg2.V(M0), sb, false, this.resourceProvider);
        tvaVar.m2 = new lq(this, i, ug7Var, (byte) 11);
        showDialog(tvaVar);
    }

    public final void T1(String str) {
        boolean z;
        if (!str.equals(this.U)) {
            this.U = str;
            lz7[] lz7VarArr = this.b;
            lz7 lz7Var = lz7VarArr[2];
            qy7 qy7Var = this.V;
            if (qy7Var != null) {
                cm.r(qy7Var);
            }
            this.V = null;
            lz7Var.a.clear();
            lz7Var.b.clear();
            lz7Var.c.clear();
            lz7Var.d.clear();
            B0(2);
            lz7Var.e.clear();
            lz7Var.p = null;
            lz7Var.t = false;
            lz7Var.v = false;
            lz7Var.u = false;
            lz7Var.w = false;
            g2(lz7Var);
            if (this.Q && !TextUtils.isEmpty(this.U)) {
                z = true;
            } else {
                z = false;
            }
            if (this.R != z) {
                this.R = z;
                kz7 kz7Var = lz7VarArr[2].g;
                r0(this.x, !z);
                r0(kz7Var, z);
                if (z) {
                    kz7Var.B0(0);
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
                duration.addUpdateListener(new sy7(this, (byte) 1));
                duration.start();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            qy7 qy7Var2 = new qy7(this, (byte) 1);
            this.V = qy7Var2;
            cm.g3(qy7Var2, 500L);
        }
    }

    public final int U0() {
        int i;
        z2b z2bVar = this.simpleActionBar;
        if (z2bVar == null) {
            return a.getCurrentActionBarHeight();
        }
        if (z2bVar.getOccupyStatusBar()) {
            i = cm.m;
        } else {
            i = 0;
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + i;
    }

    public final float U1(int i) {
        kz7 kz7Var;
        View m;
        int M = cm.M(48.0f);
        if (i < 0 || i >= 2 || (kz7Var = this.b[i].g) == null || kz7Var.getChildCount() == 0) {
            return 0.0f;
        }
        if (kz7Var.j3.K0() > 0 || (m = kz7Var.j3.m(0)) == null || (kz7Var.Z1 && m.getTranslationY() == 0.0f)) {
            return M;
        }
        return Math.max(0.0f, Math.min(M, kz7Var.getPaddingTop() - m.getY()));
    }

    @Override
    public final void V() {
        int i = this.T;
        if (this.S == i) {
            return;
        }
        this.S = i;
        h2(false);
    }

    public final int V0(int i) {
        int i2;
        int i3 = this.K;
        if (S0() != 0) {
            i2 = 60;
        } else {
            i2 = 0;
        }
        int M = cm.M(i2 + 72) + i3;
        if (i == 2) {
            return Math.max(M, this.S);
        }
        return M;
    }

    public final void V1(int i, ug7 ug7Var, boolean z) {
        String str;
        if (z) {
            str = "feed.likePost";
        } else {
            str = "feed.dislikePost";
        }
        P1(N0(i, ug7Var, str, null));
        if (z) {
            xv2.v(null, 2131747910, d51.b0(this), 2131624126, 36);
            return;
        }
        h08.m(this.currentAccount, -ug7.B0(ug7Var.k), new ry7(this, (byte) 4), true);
        lz7 lz7Var = this.b[i];
        if (lz7Var.a.remove(ug7Var)) {
            lz7Var.c.remove(ug7Var);
            g2(lz7Var);
        }
        xv2.v(null, 2131747903, d51.b0(this), 2131624125, 36);
    }

    public final float W0(int i) {
        float U1 = U1(i);
        int U0 = U0() - cm.M(9.0f);
        return Math.max(U0(), ((cm.M(48.0f) + U0) - cm.M(4.0f)) - U1);
    }

    public final void W1(boolean z, boolean z2) {
        lz7[] lz7VarArr;
        float f;
        if (this.X != z) {
            this.X = z;
            Arrays.fill(this.E0, -1);
            i2(true);
            ep7.e1().edit().putBoolean("news_expanded", z).apply();
            Y0();
            int i = 0;
            while (true) {
                lz7VarArr = this.b;
                if (i >= lz7VarArr.length) {
                    break;
                }
                hz7[] hz7VarArr = this.b0;
                if (!z2) {
                    hz7VarArr[i] = C0(i);
                } else {
                    hz7 hz7Var = hz7VarArr[i];
                    if (hz7Var != null) {
                        hz7Var.d = false;
                    }
                }
                i++;
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            for (mz7 mz7Var : this.Z.values()) {
                mz7Var.a(f);
            }
            this.Y.a(f);
            if (!ep7.s1(this.currentAccount).d4.getBoolean("news_pinch_done", false) && !this.z0) {
                for (int i2 = 0; i2 < 2; i2++) {
                    g2(lz7VarArr[i2]);
                }
            }
        }
    }

    @Override
    public final View X() {
        return this.fragmentView;
    }

    public final int X0() {
        int i;
        z2b z2bVar = this.simpleActionBar;
        if (z2bVar != null && z2bVar.getOccupyStatusBar()) {
            i = cm.m;
        } else {
            i = 0;
        }
        return ((a.getCurrentActionBarHeight() - cm.M(48.0f)) / 2) + i;
    }

    public final void X1(boolean z) {
        if (getParentLayout() != null) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof iv6) {
                    ((iv6) eVar).I.a(z, true);
                }
            }
        }
    }

    public final void Y0() {
        try {
            View view = this.fragmentView;
            if (view != null) {
                view.performHapticFeedback(3, 2);
            }
        } catch (Exception unused) {
        }
    }

    public final void Y1(boolean z) {
        float f;
        if (this.Q == z) {
            return;
        }
        this.Q = z;
        if (!z) {
            T1("");
        }
        ValueAnimator valueAnimator = this.J;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.I;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.J = ofFloat;
        ofFloat.addUpdateListener(new sy7(this, (byte) 0));
        this.J.setDuration(350L);
        this.J.setInterpolator(i83.h);
        this.J.start();
        j2(0, true);
        j2(1, true);
        h2(true);
    }

    public final void Z1(cg4 cg4Var) {
        boolean z;
        final qz7 ad = cg4Var.getAd();
        if (ad != null) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = ad.b;
            String str = ad.f;
            if (this.fragmentView != null) {
                final y56 L = y56.L(this, cg4Var);
                y56 M = L.M();
                c8 c8Var = null;
                M.b(2131232071, on6.M0(2131753742, null), new aq1(L, (byte) 0), false);
                M.k();
                if (!TextUtils.isEmpty(str)) {
                    String str2 = "";
                    if (str != null) {
                        try {
                            Uri parse = Uri.parse(str);
                            if (parse.getHost() != null) {
                                str = l21.x(parse, null, null, l21.a(parse.getHost()), null);
                            }
                        } catch (Exception unused) {
                        }
                        str2 = str.replaceFirst("(?i)^https?://", "");
                    }
                    M.b(2131232218, str2, new Runnable(this) {
                        public final pz7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            qz7 qz7Var = ad;
                            y56 y56Var = L;
                            pz7 pz7Var = this.b;
                            switch (b) {
                                case 0:
                                    y56Var.v();
                                    pz7Var.H1(qz7Var);
                                    return;
                                default:
                                    pz7Var.u1(y56Var, qz7Var);
                                    return;
                            }
                        }
                    }, false);
                    View C = M.C();
                    if (C instanceof c8) {
                        c8 c8Var2 = (c8) C;
                        c8Var2.setMultiline(false);
                        bn textView = c8Var2.getTextView();
                        textView.setMaxWidth(cm.M(260.0f));
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                    }
                    if (C != null) {
                        C.setOnLongClickListener(new u0(this, ad, (byte) 5));
                    }
                }
                String str3 = ad.g;
                if (str3 != null) {
                    M.b(2131232102, str3, new zy7(this, ad, (byte) 0), false);
                }
                String str4 = ad.h;
                if (str4 != null) {
                    M.b(2131232199, str4, new zy7(this, ad, (byte) 1), false);
                }
                L.b(2131232102, on6.M0(2131744772, null), new t20(L, M, (byte) 6), false);
                L.k();
                L.b(2131232117, on6.M0(2131751726, null), new zy7(this, ad, (byte) 2), false);
                int i = 4;
                L.b(2131232199, on6.M0(2131754939, null), new qy7(this, (byte) 4), false);
                if (tL_sponsoredMessage.can_report) {
                    L.b(2131232082, on6.M0(2131745834, null), new Runnable(this) {
                        public final pz7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            qz7 qz7Var = ad;
                            y56 y56Var = L;
                            pz7 pz7Var = this.b;
                            switch (b) {
                                case 0:
                                    y56Var.v();
                                    pz7Var.H1(qz7Var);
                                    return;
                                default:
                                    pz7Var.u1(y56Var, qz7Var);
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
                int M2 = cm.M(48.0f);
                if (!tL_sponsoredMessage.can_report) {
                    i = 3;
                }
                int M3 = cm.M(16.0f) + cm.M(8.0f) + (M2 * i);
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                int U0 = U0() + iArr[1];
                int M4 = cm.M(72.0f) + ((this.fragmentView.getRootView().getHeight() - iArr[1]) - this.fragmentView.getHeight()) + this.K;
                int width = cg4Var.getWidth();
                float f = width;
                float x = ny6.x((((this.fragmentView.getRootView().getHeight() - U0) - M4) - M3) - cm.M(16.0f), cg4Var.getHeight(), (width - cm.M(16.0f)) / f, 0.3f);
                float M5 = cm.M(22.0f) / x;
                Y0();
                L.Z(new iz7(M5, x, getThemedColor(j6c.X5)));
                L.y = true;
                L.z = true;
                L.D = 0.5f;
                L.l = (int) M5;
                L.k = 0;
                L.u = true;
                L.v = true;
                L.S = true;
                L.b0 = x;
                L.a0 = true;
                L.W = U0;
                L.X = M4;
                L.o0 = true;
                L.g0 = true;
                L.T = (byte) 3;
                L.d0(((1.0f - x) * f) / 2.0f, 0.0f);
                L.c0();
            }
        }
    }

    public final void a2() {
        z2b z2bVar;
        View backButton;
        int i;
        kz7 kz7Var;
        if (!this.h && (this.fragmentView instanceof FrameLayout) && (z2bVar = this.simpleActionBar) != null && (backButton = z2bVar.getBackButton()) != null && backButton.getVisibility() == 0 && backButton.isAttachedToWindow()) {
            pr5 pr5Var = this.C0;
            if (pr5Var != null) {
                pr5Var.f(true);
            }
            pr5 pr5Var2 = new pr5(getParentActivity(), 1);
            pr5Var2.r(true);
            pr5Var2.d = 3500L;
            pr5Var2.a0 = true;
            pr5Var2.e = true;
            pr5Var2.s(12.0f);
            pr5Var2.o(11.0f, 7.15f, 11.0f, 6.85f);
            pr5Var2.w(14.0f);
            pr5Var2.j1 = cm.O(16.0f);
            pr5Var2.H = cm.O(7.0f);
            pr5Var2.I = cm.O(6.0f);
            pr5Var2.k1 = cm.O(2.5f);
            pr5Var2.l1 = cm.O(4.0f);
            this.C0 = pr5Var2;
            pr5Var2.setPadding(Math.round(this.simpleActionBar.getLeft() + backButton.getLeft()), 0, cm.M(8.0f), 0);
            jt1 jt1Var = this.x;
            if (jt1Var != null) {
                i = jt1Var.getCurrentPosition();
            } else {
                i = 0;
            }
            lz7 lz7Var = this.b[i];
            if (Build.VERSION.SDK_INT >= 31 && (kz7Var = lz7Var.g) != null) {
                pr5Var2.Y0 = kz7Var;
                pr5Var2.invalidate();
            } else {
                pr5Var2.l(getBaseSimpleGlass().c, null);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(on6.M0(2131747888, null));
            spannableStringBuilder.setSpan(new wqc(cm.o()), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append('\n').append((CharSequence) on6.M0(2131747887, null));
            pr5Var2.v(spannableStringBuilder);
            pr5Var2.u0 = new dq7(this, pr5Var2, (byte) 19);
            ((FrameLayout) this.fragmentView).addView(pr5Var2, zdf.e(-1, 150, 55));
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            backButton.getLocationInWindow(iArr);
            this.fragmentView.getLocationInWindow(iArr2);
            float scaleX = ((backButton.getScaleX() * backButton.getWidth()) / 2.0f) + (iArr[0] - iArr2[0]);
            float height = backButton.getHeight() + (iArr[1] - iArr2[1]);
            pr5Var2.q(0.0f, scaleX - pr5Var2.getPaddingLeft());
            pr5Var2.setTranslationY((height - cm.O(1.67f)) + cm.M(4.0f));
            pr5Var2.x();
        }
    }

    public final nn0 b1(boolean z) {
        float f;
        float f2;
        nn0 nn0Var = new nn0(this.resourceProvider);
        nn0Var.e = new tr7((byte) 5);
        nn0Var.d(285212672, 117440511);
        nn0Var.c(536870912, 301989887);
        nn0Var.b(536870912, 83886079);
        if (z) {
            f = 1.75f;
        } else {
            f = 2.667f;
        }
        float O = cm.O(f);
        if (z) {
            f2 = 0.6f;
        } else {
            f2 = 0.85f;
        }
        float O2 = cm.O(f2);
        nn0Var.n = O;
        nn0Var.r = O2;
        float O3 = cm.O(0.4f);
        float O4 = cm.O(0.4f);
        nn0Var.f = O3;
        nn0Var.h = O4;
        return nn0Var;
    }

    public final int b2() {
        byte b = this.l0;
        if (b != 0) {
            return b;
        }
        if (!ep7.s1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false) && h08.b(this.currentAccount) > 0) {
            return 1;
        }
        if (ep7.s1(this.currentAccount).d4.getBoolean("news_src_folders_answered", false) || h08.d(this.currentAccount).isEmpty()) {
            return 0;
        }
        return 2;
    }

    public final HashSet c2() {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList = this.b[1].a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof ug7) {
                long B0 = ug7.B0(((ug7) obj).k);
                if (hashSet2.add(Long.valueOf(B0)) && h08.h(this.currentAccount, B0)) {
                    hashSet.add(Long.valueOf(B0));
                }
            }
        }
        return hashSet;
    }

    @Override
    public final boolean clipsScrimUnderOccluders() {
        return true;
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.R = false;
        this.Q = false;
        this.U = "";
        this.simpleActionBar.setActionBarMenuOnItemClick(new t36(this, (byte) 11));
        f3b C = this.simpleActionBar.C();
        this.W = C;
        if (this.X) {
            i = 2131232464;
        } else {
            i = 2131232466;
        }
        this.P = C.a(1, i);
        i2(false);
        this.simpleActionBar.setBackButtonImage(2131232465);
        this.simpleActionBar.setBackButtonContentDescription(on6.M0(2131747898, null));
        FrameLayout la6Var = new la6((byte) 6, context, this);
        ny7 ny7Var = new ny7(this);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(la6Var, ny7Var);
        int i2 = j6c.X5;
        m7c.h(i2, getResourceProvider(), la6Var);
        this.fragmentView = la6Var;
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (launchActivity != null) {
            launchActivity.j1.d.add(this);
        }
        jt1 jt1Var = new jt1((byte) 4, context, this);
        this.x = jt1Var;
        jt1Var.setAllowDisallowInterceptTouch(false);
        this.x.setAdapter(new ap0((byte) 3, context, this));
        la6Var.addView(this.x, zdf.e(-1, -1, 119));
        lz7[] lz7VarArr = this.b;
        lz7VarArr[2].g = J0(context, 2);
        lz7VarArr[2].g.setAlpha(0.0f);
        lz7VarArr[2].g.setVisibility(8);
        la6Var.addView(lz7VarArr[2].g, zdf.c(-1.0f, -1));
        zh0 baseSimpleGlass = getBaseSimpleGlass();
        jt1 jt1Var2 = this.x;
        z2b z2bVar = this.simpleActionBar;
        f6c f6cVar = this.resourceProvider;
        baseSimpleGlass.n = la6Var;
        baseSimpleGlass.o = jt1Var2;
        baseSimpleGlass.a.c(jt1Var2);
        baseSimpleGlass.l(la6Var, z2bVar, f6cVar);
        this.simpleActionBar.setButtonsGlassColorProvider(b1(false));
        getBaseSimpleGlass().p = new yh0(this, la6Var, (byte) 7);
        getBaseSimpleGlass().o = null;
        fz7 fz7Var = new fz7(this, context);
        this.O = fz7Var;
        fz7Var.setImportantForAccessibility(2);
        la6Var.addView(this.O, la6Var.indexOfChild(this.simpleActionBar), zdf.e(-1, 0, 48));
        oo3 oo3Var = new oo3(context, this.resourceProvider, (byte) 1);
        oo3Var.setPadding(cm.M(4.0f), cm.M(4.0f), cm.M(4.0f), cm.M(4.0f));
        oo3Var.setPivotX(0.0f);
        oo3Var.setPivotY(0.0f);
        String M0 = on6.M0(2131745440, null);
        n7 n7Var = oo3Var.r;
        n7Var.setHint(M0);
        n7Var.setContentDescription(on6.M0(2131745440, null));
        hn0 c = getBaseSimpleGlass().c.c(oo3Var, null, false);
        c.q(b1(false));
        oo3Var.setupBlurredBackground(c);
        oo3Var.setBlurredBackgroundVisibility(0.0f);
        n7Var.setOnFocusChangeListener(new qu0(this, (byte) 15));
        oo3Var.setCloseButtonOnClickListener(new qy7(this, (byte) 0));
        oo3Var.setCloseButtonHideDuration(80L);
        n7Var.addTextChangedListener(new xr6(this, (byte) 5));
        this.H = oo3Var;
        la6Var.addView(oo3Var, la6Var.indexOfChild(this.O), zdf.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        ?? wn4Var = new wn4(context, this.resourceProvider);
        hn0 c2 = getBaseSimpleGlass().c.c(wn4Var, null, false);
        c2.q(b1(true));
        c2.s(cm.M(18.0f));
        c2.r(cm.M(6.666f));
        wn4Var.setBlurredBackground(c2);
        wn4Var.setPadding(0, cm.M(7.0f), 0, cm.M(7.0f));
        wn4Var.setDelegate(new br4(this, (byte) 21));
        wn4Var.a(0, 0, on6.M0(2131747913, null));
        wn4Var.a(1, 1, on6.M0(2131754355, null));
        wn4Var.J.setItemAnimator(null);
        wn4Var.M.f();
        wn4Var.j(1.0f, 0);
        this.y = wn4Var;
        this.simpleActionBar.addView((View) wn4Var, zdf.e(-2, -2, 1));
        jn0 jn0Var = this.H0;
        if (jn0Var == null) {
            y95 y95Var = new y95();
            this.a = y95Var;
            y95Var.a(getThemedColor(i2));
            jn0 jn0Var2 = new jn0(y95Var, y95Var, y95Var);
            this.H0 = jn0Var2;
            jn0Var = jn0Var2;
        }
        d79 d79Var = new d79(context);
        this.L = d79Var;
        hn0 c3 = jn0Var.c(d79Var, new an0(i2, this.resourceProvider), false);
        c3.r(cm.M(8.0f));
        c3.s(cm.M(22.0f));
        this.L.setBackground(c3);
        nkf.b(this.L, 0.02f, 1.2f);
        f71 f71Var = new f71(this.resourceProvider, context, true);
        this.M = f71Var;
        f71Var.setUseWrapContent(true);
        this.M.setPadding(cm.M(16.0f), 0, cm.M(16.0f), 0);
        this.M.setRoundRadius(19);
        this.M.i(on6.M0(2131747899, null), false, true);
        this.M.setShowZero(true);
        this.M.setStateListAnimator(null);
        this.L.addView(this.M, zdf.e(-2, -1, 17));
        this.L.setOnClickListener(new oy7(this, (byte) 0));
        la6Var.addView(this.L, zdf.e(-2, 60, 81));
        this.N = null;
        h2(false);
        z1();
        setBulletinDelegate(new iz(this, (byte) 14));
        int currentPosition = this.x.getCurrentPosition();
        int i3 = this.i0;
        if (currentPosition != i3) {
            this.j0 = true;
            this.x.setPosition(i3);
            this.j0 = false;
        }
        return la6Var;
    }

    @Override
    public final boolean d0(MotionEvent motionEvent, boolean z) {
        int[] iArr;
        if (!i1(z)) {
            lz7[] lz7VarArr = this.b;
            int length = lz7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    kz7 kz7Var = lz7VarArr[i].g;
                    if (wz8.B(kz7Var) && kz7Var.y3) {
                        break;
                    }
                    i++;
                } else if (motionEvent.getPointerCount() <= 1) {
                    if (!this.R) {
                        jt1 jt1Var = this.x;
                        if (jt1Var != null && this.simpleActionBar != null && !jt1Var.s()) {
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

    public final void d1() {
        wb wbVar = this.F0;
        if (wbVar != null && wbVar.getVisibility() == 0) {
            this.F0.setVisibility(8);
            this.F0.setBackground(null);
            X1(true);
        }
    }

    public final void d2(int i) {
        kz7 kz7Var;
        if (!this.h && !this.Q) {
            if (i == 0 || i == 1) {
                jt1 jt1Var = this.x;
                if (jt1Var == null || jt1Var.getCurrentPosition() == i) {
                    lz7 lz7Var = this.b[i];
                    HashSet hashSet = lz7Var.f;
                    if (!hashSet.isEmpty() && (kz7Var = lz7Var.g) != null && kz7Var.getChildCount() != 0) {
                        kz7 kz7Var2 = lz7Var.g;
                        int round = Math.round(W0(i));
                        int height = kz7Var2.getHeight() - kz7Var2.getPaddingBottom();
                        View m = kz7Var2.j3.m(0);
                        if (m == null || m.getTop() < round - cm.M(1.0f)) {
                            int i2 = -1;
                            if (kz7Var2.canScrollVertically(-1)) {
                                for (int i3 = 0; i3 < kz7Var2.getChildCount(); i3++) {
                                    View childAt = kz7Var2.getChildAt(i3);
                                    int U = RecyclerView.U(childAt);
                                    if (U >= 0 && childAt.getTop() >= round - cm.M(1.0f) && childAt.getBottom() <= cm.M(1.0f) + height && (i2 < 0 || U < i2)) {
                                        i2 = U;
                                    }
                                }
                                if (i2 >= 0) {
                                    HashSet hashSet2 = new HashSet();
                                    for (int i4 = 0; i4 < i2; i4++) {
                                        zqc G = kz7Var2.k3.G(i4);
                                        if (G != null) {
                                            Object obj = G.H;
                                            if (obj instanceof ug7) {
                                                String O1 = O1(((ug7) obj).k);
                                                if (hashSet.contains(O1)) {
                                                    hashSet2.add(O1);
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
    public final void didReceivedNotification(int r12, int r13, java.lang.Object... r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pz7.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final boolean e1(int i) {
        if (i != 2 || !TextUtils.isEmpty(this.U)) {
            lz7 lz7Var = this.b[i];
            if ((i == 2 || lz7Var.B) && lz7Var.a.isEmpty()) {
                if (i == 2 || !lz7Var.x) {
                    if (lz7Var.s || !lz7Var.t) {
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

    public final void e2(int i) {
        lz7 lz7Var;
        kz7 kz7Var;
        v08 v08Var;
        if (i == 0 && v08.f(this.currentAccount) && (kz7Var = (lz7Var = this.b[i]).g) != null && kz7Var.k3 != null) {
            int K0 = kz7Var.j3.K0();
            int M0 = lz7Var.g.j3.M0();
            if (K0 >= 0) {
                int size = lz7Var.g.k3.H.size();
                while (true) {
                    v08Var = this.r0;
                    if (K0 > M0 || K0 >= size) {
                        break;
                    }
                    zqc G = lz7Var.g.k3.G(K0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof ug7) {
                            TLRPC.Message message = ((ug7) obj).k;
                            int i2 = v08Var.a;
                            if (v08.d(message) && v08.f(i2) && !v08Var.l) {
                                t08.b(i2).c(new q08(v08Var, message, (byte) 1));
                            }
                        }
                    }
                    K0++;
                }
                int i3 = 0;
                for (int i4 = M0 + 1; i4 < size && i3 < 12; i4++) {
                    zqc G2 = lz7Var.g.k3.G(i4);
                    if (G2 != null) {
                        Object obj2 = G2.H;
                        if (obj2 instanceof ug7) {
                            TLRPC.Message message2 = ((ug7) obj2).k;
                            int i5 = v08Var.a;
                            if (v08.d(message2) && v08.f(i5) && !v08Var.l) {
                                String g = v08.g(message2);
                                if (!v08Var.c.containsKey(g) && !v08Var.d.containsKey(g)) {
                                    t08.b(i5).c(new q08(v08Var, message2, (byte) 0));
                                }
                            }
                            i3++;
                        }
                    }
                }
            }
        }
    }

    public final boolean f1() {
        if (!this.Y.b()) {
            for (mz7 mz7Var : this.Z.values()) {
                if (mz7Var.b()) {
                    return true;
                }
            }
            for (mz7 mz7Var2 : this.a0.values()) {
                if (mz7Var2.b()) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public final void g2(lz7 lz7Var) {
        kz7 kz7Var = lz7Var.g;
        if (kz7Var != null) {
            kz7Var.k3.O(true);
        }
        if (lz7Var.g != null && v08.f(this.currentAccount)) {
            int i = 0;
            while (true) {
                lz7[] lz7VarArr = this.b;
                if (i < lz7VarArr.length) {
                    if (lz7VarArr[i] == lz7Var) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                lz7Var.g.post(new py7(this, i, (byte) 0));
            }
        }
    }

    public final boolean h1(int i, ug7 ug7Var) {
        float f;
        mz7 mz7Var = (mz7) this.Z.get(K1(i, ug7Var));
        if (mz7Var != null) {
            f = mz7Var.b;
        } else {
            f = this.Y.b;
        }
        if (f > 0.5f) {
            return true;
        }
        return false;
    }

    public final void h2(boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pz7.h2(boolean):void");
    }

    public final boolean i1(boolean z) {
        kz7 kz7Var;
        lz7 lz7Var;
        if (on6.a0 == z) {
            boolean z2 = this.R;
            lz7[] lz7VarArr = this.b;
            if (z2) {
                lz7Var = lz7VarArr[2];
            } else {
                jt1 jt1Var = this.x;
                if (jt1Var != null) {
                    lz7Var = lz7VarArr[jt1Var.getCurrentPosition()];
                } else {
                    kz7Var = null;
                    if (!wz8.B(kz7Var) && kz7Var.s3) {
                        return true;
                    }
                }
            }
            kz7Var = lz7Var.g;
            return !wz8.B(kz7Var) ? false : false;
        }
        return false;
    }

    public final void i2(boolean z) {
        int i;
        bi9 bi9Var;
        g3b g3bVar = this.P;
        if (g3bVar != null) {
            if (this.X) {
                i = 2131747917;
            } else {
                i = 2131747914;
            }
            g3bVar.setContentDescription(on6.M0(i, null));
            ei9 iconView = this.P.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.w0 == null) {
                bi9 bi9Var2 = new bi9(2131624107, cm.M(24.0f), cm.M(24.0f));
                bi9Var2.N(iconView);
                bi9Var2.F(true);
                bi9Var2.h = true;
                bi9Var2.G(0);
                this.w0 = bi9Var2;
                bi9 bi9Var3 = new bi9(2131624104, cm.M(24.0f), cm.M(24.0f));
                bi9Var3.N(iconView);
                bi9Var3.F(true);
                bi9Var3.h = true;
                bi9Var3.G(0);
                this.x0 = bi9Var3;
            }
            if (this.X) {
                bi9Var = this.x0;
            } else {
                bi9Var = this.w0;
            }
            if (z && (Build.VERSION.SDK_INT < 26 || ValueAnimator.areAnimatorsEnabled())) {
                this.w0.I(0);
                this.x0.I(0);
                iconView.setImageDrawable(bi9Var);
                bi9Var.start();
                return;
            }
            bi9Var.stop();
            bi9Var.J(bi9Var.e[0] - 1, false, false);
            iconView.setImageDrawable(bi9Var);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j1(kz7 kz7Var) {
        this.q0 = null;
        if (this.b[1].g != kz7Var) {
            return;
        }
        kz7Var.k3.O(false);
        kz7Var.B0(0);
        kz7Var.setTranslationY(cm.M(12.0f));
        kz7Var.animate().alpha(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(i83.h).withEndAction(null).start();
        this.glassEngine.g();
    }

    public final void j2(int r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pz7.j2(int, boolean):void");
    }

    @Override
    public final ca5 k() {
        return getBaseSimpleGlass().e();
    }

    public final void k1(int r29, defpackage.lz7 r30, android.content.Context r31, java.util.ArrayList r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pz7.k1(int, lz7, android.content.Context, java.util.ArrayList):void");
    }

    public final void k2(int i) {
        FrameLayout frameLayout;
        if ((i != 0 && i != 1) || (frameLayout = this.b[i].j) == null) {
            return;
        }
        frameLayout.setTranslationY(W0(i) - cm.M(4.0f));
    }

    public final void l1(int r29, defpackage.lz7 r30, defpackage.zqc r31, android.view.View r32, java.lang.Float r33, java.lang.Float r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pz7.l1(int, lz7, zqc, android.view.View, java.lang.Float, java.lang.Float):void");
    }

    public final void l2(int i) {
        lz7 lz7Var;
        int f1;
        String str;
        lz7 lz7Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        kz7 kz7Var = lz7Var2.g;
        int i2 = 0;
        while (kz7Var != null && i2 < kz7Var.getChildCount()) {
            View childAt = kz7Var.getChildAt(i2);
            if (childAt instanceof tg4) {
                tg4 tg4Var = (tg4) childAt;
                if (tg4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    ug7 message = tg4Var.getMessage();
                    float y = childAt.getY() + kz7Var.getTranslationY();
                    rh4 rh4Var = (rh4) lz7Var2.d.get(O1(message.k));
                    long B0 = ug7.B0(message.k);
                    Integer num = (Integer) lz7Var2.e.get(O1(message.k));
                    if (num != null) {
                        f1 = num.intValue();
                    } else {
                        f1 = message.f1();
                    }
                    int i3 = f1;
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = kz7Var.getPaddingTop();
                    lz7Var = lz7Var2;
                    float height2 = kz7Var.getHeight() - Math.max(kz7Var.getPaddingBottom(), this.S);
                    if (rh4Var == null) {
                        rh4Var = I0;
                    }
                    ug7 message2 = tg4Var.getMessage();
                    if (!h1(i, message2)) {
                        str = "card";
                    } else {
                        mz7 mz7Var = (mz7) this.a0.get(K1(i, message2));
                        if (tg4Var.a0 && tg4Var.F0 > tg4Var.G0 && (mz7Var == null || mz7Var.b < 1.0f)) {
                            str = "cut";
                        } else {
                            str = "whole";
                        }
                    }
                    sh4 a = a8f.a(B0, i3, j, y, height, paddingTop, height2, new rh4(rh4Var.a, rh4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    lz7Var2 = lz7Var;
                }
            }
            lz7Var = lz7Var2;
            i2++;
            lz7Var2 = lz7Var;
        }
        this.c0[i].a.d(arrayList);
    }

    public final java.lang.Boolean m1(final int r21, defpackage.zqc r22, android.view.View r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pz7.m1(int, zqc, android.view.View):java.lang.Boolean");
    }

    public final void m2() {
        jt1 jt1Var;
        int i;
        int i2;
        float f;
        View view;
        int i3;
        if (this.H != null && (jt1Var = this.x) != null) {
            int currentPosition = jt1Var.getCurrentPosition();
            float positionAnimated = this.x.getPositionAnimated();
            float f2 = currentPosition;
            float abs = Math.abs(positionAnimated - f2);
            if (positionAnimated > f2) {
                i = currentPosition + 1;
            } else {
                i = currentPosition - 1;
            }
            float U1 = cm.U1(U1(currentPosition), U1(i), abs);
            float U0 = (U0() - cm.M(9.0f)) - U1;
            float X0 = X0();
            this.H.setTranslationY(cm.U1(U0, X0, this.I));
            this.x.setTranslationY((X0 - U0) * this.I);
            float U12 = cm.U1(1.0f - (U1 / cm.M(48.0f)), 1.0f, this.I);
            this.H.setAlpha(U12);
            oo3 oo3Var = this.H;
            int i4 = 4;
            if (U12 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            oo3Var.setVisibility(i2);
            this.H.setBlurredBackgroundVisibility(this.I);
            oo3 oo3Var2 = this.H;
            if (this.I > 0.0f) {
                f = cm.M(1.0f);
            } else {
                f = 0.0f;
            }
            oo3Var2.setTranslationZ(f);
            float f3 = 1.0f - this.I;
            dz7 dz7Var = this.y;
            if (dz7Var != null) {
                dz7Var.setAlpha(f3);
            }
            f3b f3bVar = this.W;
            if (f3bVar != null) {
                f3bVar.setAlpha(f3);
                f3b f3bVar2 = this.W;
                if (f3 > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
                f3bVar2.setVisibility(i3);
                z2b z2bVar = this.simpleActionBar;
                if (z2bVar != null) {
                    z2bVar.setMenuPillAlpha(f3);
                }
            }
            z2b z2bVar2 = this.simpleActionBar;
            if (z2bVar2 != null) {
                view = z2bVar2.getBackButton();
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
            k2(0);
            k2(1);
        }
    }

    public final rz7 n0(int i) {
        boolean z;
        if (i >= 0) {
            rz7[] rz7VarArr = this.v0;
            if (i < rz7VarArr.length) {
                if (rz7VarArr[i] == null) {
                    int i2 = this.currentAccount;
                    if (i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    rz7VarArr[i] = new rz7(i2, z);
                }
                return rz7VarArr[i];
            }
            return null;
        }
        return null;
    }

    public final void n1() {
        int S0 = S0();
        if (S0 == 2) {
            if (this.l0 == 0) {
                if (this.q0 == null) {
                    this.q0 = c2();
                }
                HashSet hashSet = new HashSet();
                ArrayList d = h08.d(this.currentAccount);
                int size = d.size();
                int i = 0;
                while (i < size) {
                    Object obj = d.get(i);
                    i++;
                    hashSet.add(Integer.valueOf(((ko7) obj).a));
                }
                HashSet hashSet2 = new HashSet(this.m0);
                hashSet2.retainAll(hashSet);
                h08.n(this.currentAccount, hashSet, hashSet2);
                this.l0 = (byte) 2;
                g2(this.b[1]);
                h2(true);
                h08.l(this.currentAccount, new ry7(this, (byte) 1));
            }
        } else if (S0 == 3) {
            t0(true);
        } else if (!this.f) {
            HashSet hashSet3 = this.d;
            if (!hashSet3.isEmpty() && !hashSet3.equals(this.e)) {
                this.f = true;
                h2(true);
                TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = new TL_feed.TL_feed_setInterestCategories();
                tL_feed_setInterestCategories.category_ids.addAll(hashSet3);
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_setInterestCategories, new ym7(this, tL_feed_setInterestCategories, (byte) 2)), this.classGuid);
            }
        }
    }

    public final void o1(TLObject tLObject) {
        if (this.h) {
            return;
        }
        this.n = false;
        boolean z = tLObject instanceof TL_feed.TL_interestCategories;
        lz7[] lz7VarArr = this.b;
        if (!z) {
            this.r = true;
            g2(lz7VarArr[0]);
            return;
        }
        TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
        int i = this.currentAccount;
        h08 e = h08.e(i);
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
        h2(false);
        g2(lz7VarArr[0]);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.Q) {
            if (z) {
                F0();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        aw5 aw5Var = this.parentLayout;
        if (aw5Var != null && ((ActionBarLayout) aw5Var).v()) {
            return;
        }
        d1();
    }

    @Override
    public final boolean onFragmentCreate() {
        String str;
        int i = 0;
        if (!super.onFragmentCreate()) {
            return false;
        }
        getNotificationCenter().b(this, v18.Q);
        getNotificationCenter().b(this, 1);
        getNotificationCenter().b(this, v18.R);
        getNotificationCenter().b(this, v18.S);
        getNotificationCenter().b(this, v18.r);
        boolean z = h08.e(this.currentAccount).c;
        this.i0 = z ? 1 : 0;
        if (!z || z) {
            pp4[] pp4VarArr = this.G0;
            if (pp4VarArr[z ? 1 : 0] == null) {
                lz7 lz7Var = this.b[z ? 1 : 0];
                if (!lz7Var.A && !lz7Var.B) {
                    int i2 = this.currentAccount;
                    Object obj = new Object();
                    sr7 a0 = sr7.a0(i2);
                    a0.a.b(new rh5(a0, z ? 1 : 0, new is0(i2, obj, (byte) 3), (byte) 16));
                    pp4VarArr[z ? 1 : 0] = obj;
                }
            }
        }
        if (v08.f(this.currentAccount)) {
            Utilities.e.b(new ur3((byte) 20));
        }
        y1();
        int i3 = this.currentAccount;
        ConnectionsManager.getInstance(i3).sendRequest(new TL_feed.TL_feed_getSettings(), new by0(i3, (byte) 3));
        while (true) {
            ph4[] ph4VarArr = this.c0;
            if (i >= ph4VarArr.length) {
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
            ph4VarArr[i] = new ph4(i4, str);
            i++;
        }
        cm.g3(this.d0, 100L);
        String i5 = qh4.i(this.currentAccount);
        if (i5 != null) {
            qh4.e.postRunnable(new my2(i5, (byte) 1));
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        ph4[] ph4VarArr;
        lz7[] lz7VarArr;
        HashMap hashMap = this.D0;
        for (oz7 oz7Var : hashMap.values()) {
            getFileLoader().f(oz7Var.b);
        }
        hashMap.clear();
        d1();
        this.h = true;
        cm.r(this.d0);
        ai4 ai4Var = this.e0;
        ai4Var.e &= ai4Var.d;
        ai4Var.b();
        for (ph4 ph4Var : this.c0) {
            ph4Var.a.b(false);
            ph4Var.a();
        }
        j7b j7bVar = this.Y.c;
        if (j7bVar != null) {
            j7bVar.d();
        }
        for (mz7 mz7Var : this.Z.values()) {
            j7b j7bVar2 = mz7Var.c;
            if (j7bVar2 != null) {
                j7bVar2.d();
            }
        }
        for (mz7 mz7Var2 : this.a0.values()) {
            j7b j7bVar3 = mz7Var2.c;
            if (j7bVar3 != null) {
                j7bVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (launchActivity != null) {
            launchActivity.j1.d.remove(this);
        }
        qy7 qy7Var = this.V;
        if (qy7Var != null) {
            cm.r(qy7Var);
        }
        getNotificationCenter().n(this, v18.Q);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, v18.R);
        getNotificationCenter().n(this, v18.S);
        getNotificationCenter().n(this, v18.r);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (lz7 lz7Var : this.b) {
            xy7 xy7Var = lz7Var.I;
            if (xy7Var != null) {
                cm.r(xy7Var);
                lz7Var.I.run();
            }
            lz7Var.g = null;
            lz7Var.h = null;
            lz7Var.i = null;
            lz7Var.j = null;
            lz7Var.k = null;
            lz7Var.l = null;
            lz7Var.m = null;
            lz7Var.n = null;
            lz7Var.o = null;
            lz7Var.p = null;
            lz7Var.q = null;
        }
    }

    @Override
    public final void onResume() {
        jt1 jt1Var;
        super.onResume();
        aw5 aw5Var = this.parentLayout;
        if (aw5Var == null || !((ActionBarLayout) aw5Var).v()) {
            d1();
        }
        E0();
        if (this.g0 && (jt1Var = this.x) != null) {
            D1(jt1Var.getCurrentPosition());
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            y95 y95Var = this.a;
            if (y95Var != null) {
                y95Var.a(getThemedColor(j6c.X5));
            }
            oo3 oo3Var = this.H;
            if (oo3Var != null) {
                oo3Var.updateColors();
            }
            getThemedColor(j6c.h6);
            for (int i = 0; i < 2; i++) {
                lz7 lz7Var = this.b[i];
                int i2 = j6c.Bi;
                int themedColor = getThemedColor(i2);
                TextView textView = lz7Var.n;
                if (textView != null) {
                    textView.setTextColor(themedColor);
                }
                ImageView imageView = lz7Var.m;
                if (imageView != null) {
                    imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                }
                LinearLayout linearLayout = lz7Var.l;
                if (linearLayout != null) {
                    int M = cm.M(19.0f);
                    int themedColor2 = getThemedColor(j6c.xi);
                    int p1 = j6c.p1(0.18f, getThemedColor(i2));
                    linearLayout.setBackground(j6c.g0(M, M, M, M, themedColor2, p1, p1));
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            d1();
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        wb wbVar = this.F0;
        if (wbVar != null && wbVar.getVisibility() == 0) {
            wb wbVar2 = this.F0;
            if (z) {
                f = 1.0f - f;
            }
            wbVar2.setAlpha(f);
        }
    }

    public final boolean p0(lz7 lz7Var, ug7 ug7Var, int i) {
        TLRPC.Message message = ug7Var.k;
        int i2 = 0;
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = ug7.B0(message) + ":" + message.id;
            HashSet hashSet = lz7Var.b;
            ArrayList arrayList = lz7Var.a;
            if (hashSet.add(str)) {
                if (lz7Var == this.b[2]) {
                    ug7Var.R5(this.U, true);
                }
                HashMap hashMap = lz7Var.e;
                String O1 = O1(message);
                int i3 = message.id;
                Integer num = (Integer) hashMap.get(O1);
                if (num == null || i3 < num.intValue()) {
                    hashMap.put(O1, Integer.valueOf(i3));
                }
                if (message.grouped_id != 0) {
                    long B0 = ug7.B0(ug7Var.k);
                    long j = ug7Var.k.grouped_id;
                    while (true) {
                        IdentityHashMap identityHashMap = lz7Var.c;
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        if (obj instanceof ug7) {
                            ug7 ug7Var2 = (ug7) obj;
                            TLRPC.Message message2 = ug7Var2.k;
                            if (message2.grouped_id == j && ug7.B0(message2) == B0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(ug7Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = ny6.r(ug7Var2);
                                }
                                arrayList2.add(ug7Var);
                                Collections.sort(arrayList2, new ku7((byte) 1));
                                if (TextUtils.isEmpty(ug7Var2.k.message) && !TextUtils.isEmpty(ug7Var.k.message)) {
                                    identityHashMap.remove(ug7Var2);
                                    arrayList.set(i2, ug7Var);
                                } else {
                                    ug7Var = ug7Var2;
                                }
                                identityHashMap.put(ug7Var, arrayList2);
                                return true;
                            }
                        }
                        i2++;
                    }
                }
                if (i < 0) {
                    arrayList.add(ug7Var);
                    return true;
                }
                arrayList.add(i, ug7Var);
                return true;
            }
        }
        return false;
    }

    public final void p1(org.telegram.tgnet.TLObject r19, defpackage.lz7 r20, int r21, java.lang.String r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pz7.p1(org.telegram.tgnet.TLObject, lz7, int, java.lang.String, boolean):void");
    }

    @Override
    public final void q(cod codVar) {
        int i = codVar.a.f(8).d;
        if (this.S == i) {
            return;
        }
        this.S = i;
        h2(false);
    }

    public final boolean q0(lz7 lz7Var, TLRPC.Message message, int i) {
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            HashSet hashSet = lz7Var.b;
            if (!hashSet.contains(ug7.B0(message) + ":" + message.id)) {
                return p0(lz7Var, new ug7(this.currentAccount, message, false, false), i);
            }
        }
        return false;
    }

    public final void q1(TLObject tLObject, lz7 lz7Var, int i) {
        int i2;
        int i3;
        boolean z;
        ArrayList arrayList;
        kz7 kz7Var;
        View view;
        if (!this.h) {
            if (tLObject instanceof TL_feed.FeedMessages) {
                h08.a(this.currentAccount, h08.p((TL_feed.FeedMessages) tLObject));
            }
            lz7Var.C = false;
            HashSet hashSet = lz7Var.f;
            ArrayList arrayList2 = lz7Var.a;
            if (!lz7Var.s || !lz7Var.x) {
                boolean a1 = a1(lz7Var);
                Long l = null;
                if (a1 && (kz7Var = lz7Var.g) != null) {
                    if (kz7Var.getChildCount() > 0) {
                        i2 = lz7Var.g.j3.K0();
                        if (i2 >= 0) {
                            view = lz7Var.g.j3.m(i2);
                        } else {
                            view = null;
                        }
                        if (view != null) {
                            i3 = view.getTop() - lz7Var.g.getPaddingTop();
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
                        A0(forYouFeed.users, forYouFeed.chats);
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
                                x0(lz7Var, Collections.singletonList(message), new rh4(l, i5, "preview"));
                                int size2 = arrayList.size();
                                if (q0(lz7Var, message, i4)) {
                                    if (arrayList.size() > size2) {
                                        i4++;
                                    }
                                    arrayList3.add(O1(message));
                                }
                            } else {
                                arrayList = arrayList2;
                                if (feedItem2 instanceof TL_feed.TL_feedItemMessageGroup) {
                                    ArrayList<TLRPC.Message> arrayList6 = ((TL_feed.TL_feedItemMessageGroup) feedItem2).messages;
                                    if (arrayList6 != null) {
                                        i5++;
                                        x0(lz7Var, arrayList6, new rh4(l, i5, "preview"));
                                    }
                                    TLRPC.Message I1 = I1(arrayList6);
                                    int size3 = arrayList.size();
                                    if (q0(lz7Var, I1, i4)) {
                                        if (arrayList.size() > size3) {
                                            i4++;
                                        }
                                        if (I1 != null) {
                                            arrayList3.add(O1(I1));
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
                                            if (message3 != I1) {
                                                q0(lz7Var, message3, i4);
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
                            if (a1) {
                                hashSet.addAll(arrayList3);
                            }
                            f2(lz7Var);
                            R1(0);
                            kz7 kz7Var2 = lz7Var.g;
                            if (kz7Var2 != null) {
                                kz7Var2.k3.O(false);
                                if (a1 && i2 >= 0) {
                                    lz7Var.g.j3.g1(i2 + i4, i3);
                                }
                                lz7Var.g.post(new qy7(this, (byte) 5));
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i != 1 && (tLObject instanceof TL_feed.TL_feedMessages)) {
                        TL_feed.TL_feedMessages tL_feedMessages = (TL_feed.TL_feedMessages) tLObject;
                        A0(tL_feedMessages.users, tL_feedMessages.chats);
                        TL_feed.FeedPosition feedPosition = tL_feedMessages.read_max_position;
                        if (feedPosition != null && g1(feedPosition, lz7Var.H)) {
                            lz7Var.H = tL_feedMessages.read_max_position;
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
                                    if (lz7Var.b.contains(ug7.B0(message5) + ":" + message5.id)) {
                                        z = true;
                                        break;
                                    }
                                }
                            } else {
                                z = false;
                                break;
                            }
                        }
                        if (a1 && !z && tL_feedMessages.messages.size() >= 30) {
                            lz7Var.E = true;
                            j2(1, true);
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
                            if (q0(lz7Var, message7, i9)) {
                                if (arrayList2.size() > size7) {
                                    i9++;
                                }
                                arrayList9.add(O1(message7));
                            }
                        }
                        if (i9 > 0) {
                            if (a1 && lz7Var.H == null) {
                                hashSet.addAll(arrayList9);
                            }
                            f2(lz7Var);
                            R1(1);
                            kz7 kz7Var3 = lz7Var.g;
                            if (kz7Var3 != null) {
                                kz7Var3.k3.O(false);
                                if (a1 && i2 >= 0) {
                                    lz7Var.g.j3.g1(i2 + i9, i3);
                                }
                                lz7Var.g.post(new qy7(this, (byte) 6));
                                return;
                            }
                            return;
                        }
                        j2(1, true);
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

    public final ug4 r1(Context context, boolean z) {
        return new ug4(this.resourceProvider, context, !z);
    }

    public final void s0(boolean z) {
        if (this.l0 != 0) {
            return;
        }
        if (this.q0 == null) {
            this.q0 = c2();
        }
        int i = this.currentAccount;
        if (!ep7.s1(i).d4.getBoolean("news_src_archive_answered", false)) {
            ep7.s1(i).d4.edit().putBoolean("news_src_archive_answered", true).apply();
        }
        h08 e = h08.e(i);
        e.a = z;
        e.q(i);
        if (b2() != 2) {
            this.l0 = (byte) 1;
        }
        this.p0 = false;
        g2(this.b[1]);
        h08.l(this.currentAccount, new ry7(this, (byte) 1));
    }

    public final void s1(TLObject tLObject, TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories) {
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
            TL_feed.TL_interestCategories f = h08.f(i);
            if (f != null) {
                f.selected = new ArrayList<>(arrayList);
                h08.e(i).r(i);
            }
            this.s = true;
            lz7[] lz7VarArr = this.b;
            for (int size = lz7VarArr[0].a.size() - 1; size >= 0; size--) {
                if (lz7VarArr[0].a.get(size) instanceof TL_feed.TL_feedItemInterestCategories) {
                    lz7VarArr[0].a.remove(size);
                }
            }
            g2(lz7VarArr[0]);
            w41 Q = d51.b0(this).Q(2131623990, 36, on6.M0(2131747907, null));
            a41 a41Var = Q.e;
            Q.l = true;
            a41Var.pillStyle = true;
            a41Var.f();
            if (a41Var instanceof d41) {
                int themedColor = getThemedColor(j6c.qj);
                ((d41) a41Var).a.setColorFilter(new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, Color.red(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.green(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.blue(themedColor), 0.33333334f, 0.33333334f, 0.33333334f, 0.0f, 0.0f}));
            }
            Q.j();
        } else {
            cyb.v(null, 2131747908, d51.b0(this), null);
        }
        h2(true);
    }

    public final void t0(boolean z) {
        if (this.t0) {
            return;
        }
        if (z) {
            h08.o(this.currentAccount, this.u0);
        }
        int i = this.currentAccount;
        if (!ep7.s1(i).d4.getBoolean("news_tr_answered", false)) {
            ep7.s1(i).d4.edit().putBoolean("news_tr_answered", true).apply();
        }
        h08 e = h08.e(i);
        e.d = z;
        e.q(i);
        this.t0 = true;
        g2(this.b[0]);
        h2(true);
        if (z) {
            h08.k(this.currentAccount, new ry7(this, (byte) 0));
        } else {
            cm.g3(new qy7(this, (byte) 3), 420L);
        }
        w0();
    }

    public final void t1() {
        bp5.U0(getParentActivity(), this, this.resourceProvider, null);
    }

    public final void u0(int i) {
        View m;
        float c1;
        float c12;
        float max;
        hz7 hz7Var = this.b0[i];
        kz7 kz7Var = this.b[i].g;
        if (hz7Var != null && kz7Var != null && (m = kz7Var.j3.m(hz7Var.e)) != null) {
            boolean z = hz7Var.h;
            mz7 mz7Var = this.Y;
            if (z) {
                float c13 = c1(m, -1.0f);
                float f = hz7Var.i - (hz7Var.j * c13);
                float f2 = hz7Var.k;
                if (f2 >= 1.0f) {
                    max = 0.0f;
                } else {
                    max = Math.max(0.0f, Math.min(1.0f, (mz7Var.a - f2) / (1.0f - f2)));
                }
                float f3 = hz7Var.n;
                float f4 = 1.0f - max;
                c1 = f3 - (Math.max(0.0f, f3 - hz7Var.l) * f4);
                float f5 = hz7Var.o;
                float max2 = (Math.max(0.0f, hz7Var.m - f5) * f4) + f5;
                if (f + c13 > max2) {
                    f = max2 - c13;
                }
                if (f >= c1) {
                    c1 = f;
                }
            } else {
                if (!hz7Var.d) {
                    hz7Var.b = Math.round(c12) - ((hz7Var.f + hz7Var.g) - (c1(m, mz7Var.b) / 2.0f));
                    hz7Var.d = true;
                }
                c1 = ((hz7Var.f + hz7Var.g) - (c1(m, -1.0f) / 2.0f)) + hz7Var.b;
            }
            hz7Var.a = c1;
            hz7Var.c = true;
            kz7Var.j3.g1(hz7Var.e, Math.round(c1) - kz7Var.getPaddingTop());
        }
    }

    public final void u1(y56 y56Var, qz7 qz7Var) {
        y56Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = qz7Var.b;
            d51 b0 = d51.b0(this);
            f6c f6cVar = this.resourceProvider;
            qy7 qy7Var = new qy7(this, (byte) 7);
            zy7 zy7Var = new zy7(this, qz7Var, (byte) 3);
            int i2 = or9.u1;
            if (parentActivity == null) {
                return;
            }
            TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
            byte[] bArr = tL_sponsoredMessage.random_id;
            tL_messages_reportSponsoredMessage.random_id = bArr;
            tL_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_reportSponsoredMessage, new cc5(parentActivity, f6cVar, 0L, bArr, zy7Var, b0, qy7Var, i));
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(int i, pp4 pp4Var) {
        if (!this.h) {
            lz7 lz7Var = this.b[i];
            lz7Var.A = false;
            lz7Var.B = true;
            nr7 nr7Var = (nr7) pp4Var.b;
            if (nr7Var != null && ((ArrayList) pp4Var.c) != null && lz7Var.a.isEmpty() && !((ArrayList) pp4Var.c).isEmpty()) {
                ArrayList arrayList = (ArrayList) pp4Var.c;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    p0(lz7Var, (ug7) obj, -1);
                }
                lz7Var.G = nr7Var.d;
                lz7Var.H = nr7Var.e;
                lz7Var.t = true;
                kz7 kz7Var = lz7Var.g;
                if (kz7Var != null) {
                    kz7Var.k3.O(false);
                    lz7Var.g.post(new py7(this, i, (byte) 4));
                }
                D1(i);
            } else if (!lz7Var.t) {
                A1(i, false);
            } else if (lz7Var.D) {
                D1(i);
            }
        }
    }

    public final void v1() {
        if (this.t0) {
            return;
        }
        this.s0 = true;
        HashSet hashSet = this.u0;
        hashSet.clear();
        HashSet g = h08.g(this.currentAccount);
        if (g == null) {
            g = h08.c(this.currentAccount);
        }
        hashSet.addAll(g);
        hashSet.remove(v08.l(this.currentAccount));
        g2(this.b[0]);
        h2(true);
    }

    public final void w0() {
        lz7[] lz7VarArr;
        for (lz7 lz7Var : this.b) {
            if (lz7Var.g != null) {
                for (int i = 0; i < lz7Var.g.getChildCount(); i++) {
                    View childAt = lz7Var.g.getChildAt(i);
                    if (childAt instanceof tg4) {
                        ((tg4) childAt).D(true);
                    }
                }
            }
        }
        e2(0);
    }

    public final void w1(String str) {
        if (str.equals(v08.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.u0;
        if (equals) {
            rgf.b(this, ih4.S, v08.l(this.currentAccount), new HashSet(hashSet), null, new ry7(this, (byte) 7));
            return;
        }
        if (!hashSet.remove(str)) {
            hashSet.add(str);
        }
        g2(this.b[0]);
        h2(true);
    }

    @Override
    public final void x() {
        int i;
        if (this.R) {
            i = 2;
        } else {
            jt1 jt1Var = this.x;
            if (jt1Var != null) {
                i = jt1Var.getCurrentPosition();
            } else {
                i = -1;
            }
        }
        if (i >= 0) {
            lz7[] lz7VarArr = this.b;
            if (lz7VarArr[i].g != null) {
                if (i == 1 && lz7VarArr[1].E) {
                    G1(1);
                } else {
                    S1(i);
                }
            }
        }
    }

    public final void x1() {
        this.glassEngine.g();
    }

    public final void y0(th4 th4Var, boolean z, String str) {
        boolean z2;
        if (PhotoViewer.C0() && PhotoViewer.q0().V0()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.e0.a(th4Var, z, z2);
        qh4.c(this.currentAccount, th4Var, str);
    }

    public final void y1() {
        if (!this.h && !ep7.s1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false)) {
            ep7 messagesController = getMessagesController();
            if (!messagesController.Y1.get(1) && messagesController.W0(1).size() < 1000) {
                boolean z = messagesController.Z1.get(1);
                boolean z2 = !z;
                if (!z || !messagesController.a2.get(1)) {
                    messagesController.d3(1, -1, 100, z2, null);
                }
            }
        }
    }

    public final void z1() {
        if (!this.n && !this.h) {
            this.n = true;
            this.r = false;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new TL_feed.TL_feed_getInterestCategories(), new ty7(this, (byte) 0)), this.classGuid);
        }
    }

    @Override
    public final void y() {
    }
}
