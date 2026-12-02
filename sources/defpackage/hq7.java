package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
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
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class hq7 extends e implements km6, kr7, c7d {
    public static final cc4 l0 = new cc4(null, 0, null);
    public lk3 E;
    public float F;
    public ValueAnimator G;
    public int H;
    public bw8 I;
    public o51 J;
    public Boolean K;
    public xp7 L;
    public sqa M;
    public boolean N;
    public boolean O;
    public int P;
    public int Q;
    public String R;
    public kp7 S;
    public rqa T;
    public boolean U;
    public final fq7 V;
    public final HashMap W;
    public final HashMap X;
    public final aq7[] Y;
    public final ac4[] Z;
    public d25 a;
    public final kp7 a0;
    public final eq7[] b;
    public final kc4 b0;
    public final ArrayList c;
    public String c0;
    public final HashSet d;
    public boolean d0;
    public final HashSet e;
    public int e0;
    public boolean f;
    public final jq7[] f0;
    public t69 g0;
    public boolean h;
    public t69 h0;
    public final HashMap i0;
    public final int[] j0;
    public sb k0;
    public boolean n;
    public boolean r;
    public boolean s;
    public int w;
    public vr1 x;
    public vp7 y;

    public hq7() {
        super(null);
        float f;
        this.b = new eq7[]{new eq7(), new eq7(), new eq7()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.w = wja.S0;
        this.R = "";
        boolean z = fg7.e1().getBoolean("news_expanded", false);
        this.U = z;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.V = new fq7(this, f, f);
        this.W = new HashMap();
        this.X = new HashMap();
        this.Y = new aq7[3];
        this.Z = new ac4[3];
        this.a0 = new kp7(this, (byte) 7);
        this.b0 = new kc4(new dt3((byte) 23), new vb4(bc4.i(this.currentAccount), (byte) 0));
        this.e0 = -1;
        this.f0 = new jq7[2];
        this.i0 = new HashMap();
        this.j0 = new int[]{-1, -1, -1};
    }

    public static float C0(View view, float f) {
        int height;
        if (view instanceof mb4) {
            mb4 mb4Var = (mb4) view;
            if (f < 0.0f) {
                f = mb4Var.getProgress();
            }
            height = gl.V1(Math.max(0.0f, Math.min(1.0f, f)), mb4Var.W, mb4Var.a0);
        } else if (view instanceof xa4) {
            xa4 xa4Var = (xa4) view;
            if (f < 0.0f) {
                f = xa4Var.getProgress();
            }
            int i = xa4Var.S.p;
            int i2 = xa4Var.T.p;
            return (1.0f - xa4Var.g0) * gl.V1(Math.max(0.0f, Math.min(1.0f, f)), i, i2);
        } else {
            height = view.getHeight();
        }
        return height;
    }

    public static boolean H0(TL_feed.FeedPosition feedPosition, TL_feed.FeedPosition feedPosition2) {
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

    public static TLRPC.Message X0(ArrayList arrayList) {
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

    public static String Z0(int i, z77 z77Var) {
        return i + "_" + z77.B0(z77Var.k) + "_" + z77Var.e1();
    }

    public static String c1(TLRPC.Message message) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(z77.B0(message));
        sb.append(":");
        if (message.grouped_id != 0) {
            valueOf = "g" + message.grouped_id;
        } else {
            valueOf = Integer.valueOf(message.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static void h0(ViewGroup viewGroup, boolean z) {
        float f;
        ja7 ja7Var;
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
        ViewPropertyAnimator interpolator = animate.alpha(f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(q53.h);
        if (z) {
            ja7Var = null;
        } else {
            ja7Var = new ja7(viewGroup, (byte) 10);
        }
        interpolator.withEndAction(ja7Var).start();
    }

    public static void i0(eq7 eq7Var, List list, cc4 cc4Var) {
        HashMap hashMap = eq7Var.d;
        if (cc4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(c1(message))) {
                    hashMap.put(c1(message), cc4Var);
                }
            }
        }
    }

    public static void p1(eq7 eq7Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = eq7Var.a;
            HashSet hashSet = eq7Var.b;
            if (i < arrayList.size()) {
                if ((arrayList.get(i) instanceof z77) && (i2 = i2 + 1) > 300) {
                    int i3 = i - 1;
                    z77 z77Var = (z77) arrayList.remove(i);
                    ArrayList arrayList2 = (ArrayList) eq7Var.c.remove(z77Var);
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            z77 z77Var2 = (z77) obj;
                            if (z77Var2 != null && z77Var2.k != null) {
                                hashSet.remove(z77.B0(z77Var2.k) + ":" + z77Var2.k.id);
                            }
                        }
                    } else if (z77Var.k != null) {
                        hashSet.remove(z77.B0(z77Var.k) + ":" + z77Var.k.id);
                    }
                    i = i3;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public static void q1(eq7 eq7Var) {
        dq7 dq7Var = eq7Var.g;
        if (dq7Var != null) {
            dq7Var.g3.O(true);
        }
    }

    @Override
    public final g25 A() {
        return getBaseSimpleGlass().f();
    }

    public final int A0() {
        int i;
        lqa lqaVar = this.simpleActionBar;
        if (lqaVar != null && lqaVar.getOccupyStatusBar()) {
            i = gl.m;
        } else {
            i = 0;
        }
        return ((a.getCurrentActionBarHeight() - gl.M(48.0f)) / 2) + i;
    }

    public final void B0() {
        try {
            View view = this.fragmentView;
            if (view != null) {
                view.performHapticFeedback(3, 2);
            }
        } catch (Exception unused) {
        }
    }

    public final void D0() {
        sb sbVar = this.k0;
        if (sbVar != null && sbVar.getVisibility() == 0) {
            this.k0.setVisibility(8);
            this.k0.setBackground(null);
            l1(true);
        }
    }

    public final boolean E0(int i) {
        if (i != 2 || !TextUtils.isEmpty(this.R)) {
            eq7 eq7Var = this.b[i];
            if ((i == 2 || eq7Var.A) && eq7Var.a.isEmpty()) {
                if (i == 2 || !eq7Var.x) {
                    if (eq7Var.s || !eq7Var.t) {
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

    public final boolean F0() {
        if (!this.f) {
            HashSet hashSet = this.d;
            if (hashSet.isEmpty() || hashSet.equals(this.e)) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final void G() {
        m0();
        vr1 vr1Var = this.x;
        if (vr1Var != null) {
            T0(vr1Var.getCurrentPosition());
        }
    }

    public final boolean G0() {
        if (!this.V.b()) {
            for (fq7 fq7Var : this.W.values()) {
                if (fq7Var.b()) {
                    return true;
                }
            }
            for (fq7 fq7Var2 : this.X.values()) {
                if (fq7Var2.b()) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public final boolean I0(int i, z77 z77Var) {
        float f;
        fq7 fq7Var = (fq7) this.W.get(Z0(i, z77Var));
        if (fq7Var != null) {
            f = fq7Var.b;
        } else {
            f = this.V.b;
        }
        if (f > 0.5f) {
            return true;
        }
        return false;
    }

    public final boolean J0(boolean z) {
        dq7 dq7Var;
        eq7 eq7Var;
        if (ue6.a0 == z) {
            boolean z2 = this.O;
            eq7[] eq7VarArr = this.b;
            if (z2) {
                eq7Var = eq7VarArr[2];
            } else {
                vr1 vr1Var = this.x;
                if (vr1Var != null) {
                    eq7Var = eq7VarArr[vr1Var.getCurrentPosition()];
                } else {
                    dq7Var = null;
                    if (!zo8.A(dq7Var) && dq7Var.o3) {
                        return true;
                    }
                }
            }
            dq7Var = eq7Var.g;
            return !zo8.A(dq7Var) ? false : false;
        }
        return false;
    }

    public final void K0(int r19, defpackage.eq7 r20, android.content.Context r21, java.util.ArrayList r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hq7.K0(int, eq7, android.content.Context, java.util.ArrayList):void");
    }

    public final void L0(int i, eq7 eq7Var, hdc hdcVar, View view, Float f, Float f2) {
        mb4 mb4Var;
        String str;
        ec4 ec4Var;
        int i2;
        int i3 = 0;
        if (view instanceof xa4) {
            xa4 xa4Var = (xa4) view;
            float floatValue = f.floatValue();
            float floatValue2 = f2.floatValue();
            float f3 = xa4Var.Q;
            ua4 ua4Var = xa4Var.S;
            float f4 = ua4Var.i;
            ua4 ua4Var2 = xa4Var.T;
            float S1 = gl.S1(f4, ua4Var2.i, f3);
            float S12 = gl.S1(ua4Var.j, ua4Var2.j, f3);
            RectF rectF = xa4Var.y;
            rectF.set(S1 - gl.M(8.0f), S12 - gl.M(16.0f), S1 + xa4Var.b0 + gl.M(8.0f), S12 + gl.M(16.0f));
            if (rectF.contains(floatValue, floatValue2)) {
                i3 = 1;
            } else if (f3 > 0.5f && xa4Var.K.b != 4) {
                xa4Var.c(rectF, f3);
                if (!rectF.contains(floatValue, floatValue2) && (!xa4Var.a() || xa4Var.K.b != 3 || !xa4Var.h0.contains(floatValue, floatValue2))) {
                    int i4 = 0;
                    while (true) {
                        RectF[] rectFArr = ua4Var2.e;
                        if (i4 >= rectFArr.length) {
                            break;
                        }
                        xa4.l(f3, rectF, ua4Var.e[i4], rectFArr[i4]);
                        if (rectF.contains(floatValue, floatValue2)) {
                            i3 = i4 + 10;
                            break;
                        }
                        i4++;
                    }
                } else {
                    i3 = 2;
                }
            }
            if (i3 == 1) {
                n1(xa4Var);
                return;
            } else if (i3 == 1) {
                wg5.U0(getParentActivity(), this, this.resourceProvider, null);
                return;
            } else {
                iq7 ad = xa4Var.getAd();
                if (ad != null) {
                    W0(ad);
                    return;
                }
                return;
            }
        }
        Object obj = hdcVar.H;
        int i5 = -1;
        if (obj instanceof z77) {
            z77 z77Var = (z77) obj;
            if (view instanceof mb4) {
                mb4Var = (mb4) view;
            } else {
                mb4Var = null;
            }
            if (mb4Var != null) {
                float floatValue3 = f.floatValue();
                float floatValue4 = f2.floatValue();
                fb4 fb4Var = mb4Var.E;
                if (mb4Var.T >= 1.0f && fb4Var.getVisibility() == 0 && floatValue4 >= fb4Var.getTop() && floatValue4 <= fb4Var.getBottom()) {
                    float scrollX = (floatValue3 + fb4Var.getScrollX()) - mb4.j();
                    int i6 = 0;
                    while (true) {
                        int[] iArr = mb4Var.h0;
                        if (i6 >= iArr.length) {
                            break;
                        }
                        if (scrollX >= iArr[i6] && scrollX <= i2 + mb4Var.i0[i6]) {
                            i5 = i6;
                            break;
                        }
                        i6++;
                    }
                }
            }
            if (i5 >= 0) {
                ArrayList arrayList = new ArrayList(mb4Var.getMedia());
                if (i5 < arrayList.size() && getParentActivity() != null) {
                    String f5 = bc4.f((z77) arrayList.get(i5));
                    z77 message = mb4Var.getMessage();
                    if (f5 != null) {
                        ec4Var = t0(i, message, "open_media", f5);
                    } else {
                        ec4Var = null;
                    }
                    PhotoViewer.r0().T1(null, this, null);
                    if (PhotoViewer.r0().n1(arrayList, i5, z77.B0(((z77) arrayList.get(0)).k), 0L, 0L, new up7(this, i, message)) && ec4Var != null) {
                        j0(ec4Var, true, null);
                        return;
                    }
                    return;
                }
                return;
            } else if (mb4Var != null && mb4Var.T > 0.5f && mb4Var.N && mb4Var.d0 > mb4Var.e0 && mb4Var.U < 1.0f) {
                String Z0 = Z0(i, z77Var);
                HashMap hashMap = this.X;
                fq7 fq7Var = (fq7) hashMap.get(Z0);
                if (fq7Var == null || fq7Var.b < 1.0f) {
                    d1(t0(i, z77Var, "expand", null));
                }
                if (fq7Var == null) {
                    fq7Var = new fq7(this, 0.0f, 0.0f);
                    hashMap.put(Z0, fq7Var);
                }
                fq7Var.a(1.0f);
                return;
            } else {
                Bundle bundle = new Bundle();
                long B0 = z77.B0(z77Var.k);
                if (B0 < 0) {
                    str = "chat_id";
                } else {
                    str = "user_id";
                }
                bundle.putLong(str, Math.abs(B0));
                bundle.putInt("message_id", z77Var.e1());
                bundle.putBoolean("from_news", true);
                bundle.putBoolean("for_news", true);
                if (getMessagesController().C(bundle, this, null, null)) {
                    ov1 ov1Var = new ov1(bundle);
                    ov1Var.vb = z77Var;
                    this.b0.b();
                    b1(ov1Var, i, z77Var);
                    presentFragment(ov1Var);
                    return;
                }
                return;
            }
        }
        int i7 = hdcVar.d;
        if (i7 == -1) {
            R0(i, eq7Var.y);
        } else if (i7 == -2) {
            Q0();
        }
    }

    public final java.lang.Boolean M0(final int r24, defpackage.hdc r25, android.view.View r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hq7.M0(int, hdc, android.view.View):java.lang.Boolean");
    }

    public final void N0() {
        wg5.U0(getParentActivity(), this, this.resourceProvider, null);
    }

    public final void O0(hx5 hx5Var, iq7 iq7Var) {
        hx5Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = iq7Var.b;
            p31 b0 = p31.b0(this);
            atb atbVar = this.resourceProvider;
            kp7 kp7Var = new kp7(this, (byte) 6);
            sp7 sp7Var = new sp7(this, iq7Var, (byte) 3);
            int i2 = ig9.r1;
            if (parentActivity == null) {
                return;
            }
            TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
            byte[] bArr = tL_sponsoredMessage.random_id;
            tL_messages_reportSponsoredMessage.random_id = bArr;
            tL_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_reportSponsoredMessage, new f45(parentActivity, atbVar, 0L, bArr, sp7Var, b0, kp7Var, i));
        }
    }

    public final void P0() {
        this.glassEngine.g();
    }

    @Override
    public final void Q() {
        int i = this.Q;
        if (this.P == i) {
            return;
        }
        this.P = i;
        r1(false);
    }

    public final void Q0() {
        if (!this.n && !this.h) {
            this.n = true;
            this.r = false;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new TL_feed.TL_feed_getInterestCategories(), new np7(this, (byte) 0)), this.classGuid);
        }
    }

    public final void R0(int i, boolean z) {
        TL_feed.TL_feed_getForYou tL_feed_getForYou;
        TL_feed.FeedPosition feedPosition;
        wp7 wp7Var;
        eq7 eq7Var = this.b[i];
        if (!this.h) {
            if (eq7Var.s) {
                eq7Var.w |= z;
            } else if (z || !eq7Var.u) {
                if (i == 2) {
                    if (!TextUtils.isEmpty(this.R)) {
                        if (!z && (this.S != null || !eq7Var.t)) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                String str = this.R;
                eq7Var.x = z;
                eq7Var.y = z;
                if (z) {
                    eq7Var.f.clear();
                    eq7Var.D = false;
                    if (i == 0 || i == 1) {
                        eq7Var.E = System.currentTimeMillis();
                        t1(i, true);
                    }
                } else if (!eq7Var.t && (i == 0 || i == 1)) {
                    eq7Var.E = System.currentTimeMillis();
                }
                if (z && (wp7Var = eq7Var.i) != null) {
                    wp7Var.setRefreshing(true);
                }
                eq7Var.s = true;
                eq7Var.v = false;
                q1(eq7Var);
                if (z) {
                    e1(i);
                }
                if (i != 0 && i != 2) {
                    TL_feed.TL_feed_getFeed tL_feed_getFeed = new TL_feed.TL_feed_getFeed();
                    tL_feed_getFeed.limit = 30;
                    if (z) {
                        feedPosition = null;
                    } else {
                        feedPosition = eq7Var.F;
                    }
                    tL_feed_getFeed.offset_position = feedPosition;
                    tL_feed_getForYou = tL_feed_getFeed;
                } else {
                    TL_feed.TL_feed_getForYou tL_feed_getForYou2 = new TL_feed.TL_feed_getForYou();
                    tL_feed_getForYou2.limit = 30;
                    if (i == 2) {
                        tL_feed_getForYou2.query = str;
                    }
                    tL_feed_getForYou = tL_feed_getForYou2;
                }
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getForYou, new be7(this, eq7Var, i, str, z)), this.classGuid);
            }
        }
    }

    @Override
    public final View S() {
        return this.fragmentView;
    }

    public final void S0(eq7 eq7Var) {
        dq7 dq7Var;
        int i;
        int i2;
        if (!this.h && (dq7Var = eq7Var.g) != null) {
            int K0 = dq7Var.f3.K0();
            int M0 = eq7Var.g.f3.M0();
            if (K0 >= 0) {
                TLRPC.Message message = null;
                while (K0 <= M0) {
                    hdc G = eq7Var.g.g3.G(K0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof z77) {
                            TLRPC.Message message2 = ((z77) obj).k;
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
                    if (H0(feedPosition, eq7Var.G)) {
                        eq7Var.G = feedPosition;
                        vi7 messagesStorage = getMessagesStorage();
                        messagesStorage.a.c(new ah7(messagesStorage, eq7Var.F, eq7Var.G, (byte) 5));
                        t1(1, true);
                        op7 op7Var = eq7Var.H;
                        if (op7Var != null) {
                            gl.r(op7Var);
                        }
                        op7 op7Var2 = new op7(this, eq7Var, (byte) 1);
                        eq7Var.H = op7Var2;
                        gl.e3(op7Var2, 500L);
                    }
                }
            }
        }
    }

    public final void T0(int i) {
        TL_feed.TL_feed_getFeed tL_feed_getFeed;
        if (!this.h) {
            if (i == 0 || i == 1) {
                eq7[] eq7VarArr = this.b;
                eq7 eq7Var = eq7VarArr[i];
                if (!eq7Var.A) {
                    eq7Var.C = true;
                    return;
                }
                ArrayList arrayList = eq7Var.a;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    if (obj instanceof z77) {
                        if (!eq7Var.s && !eq7Var.B) {
                            long currentTimeMillis = System.currentTimeMillis();
                            if (i == 0) {
                                long j = eq7Var.E;
                                if (j != 0 && currentTimeMillis >= j && currentTimeMillis - j < 600000) {
                                    eq7Var.C = false;
                                    return;
                                }
                            }
                            eq7Var.C = false;
                            eq7Var.E = currentTimeMillis;
                            if (!this.h) {
                                if (i == 0 || i == 1) {
                                    eq7 eq7Var2 = eq7VarArr[i];
                                    if (!eq7Var2.B && !eq7Var2.s) {
                                        eq7Var2.B = true;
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
                                        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getFeed, new se7(this, eq7Var2, i)), this.classGuid);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        eq7Var.C = false;
                        return;
                    }
                }
                eq7Var.C = false;
                eq7Var.E = System.currentTimeMillis();
            }
        }
    }

    public final void U0() {
        View m;
        float C0;
        int i = 0;
        while (true) {
            eq7[] eq7VarArr = this.b;
            if (i < eq7VarArr.length) {
                dq7 dq7Var = eq7VarArr[i].g;
                if (dq7Var != null) {
                    for (int i2 = 0; i2 < dq7Var.getChildCount(); i2++) {
                        View childAt = dq7Var.getChildAt(i2);
                        if (childAt instanceof mb4) {
                            ((mb4) childAt).u();
                        } else if (childAt instanceof xa4) {
                            ((xa4) childAt).p();
                        }
                    }
                    aq7 aq7Var = this.Y[i];
                    dq7 dq7Var2 = eq7VarArr[i].g;
                    if (aq7Var != null && dq7Var2 != null && (m = dq7Var2.f3.m(aq7Var.e)) != null) {
                        if (!aq7Var.d) {
                            aq7Var.b = Math.round(C0) - ((aq7Var.f + aq7Var.g) - (C0(m, this.V.b) / 2.0f));
                            aq7Var.d = true;
                        }
                        float C02 = ((aq7Var.f + aq7Var.g) - (C0(m, -1.0f) / 2.0f)) + aq7Var.b;
                        aq7Var.a = C02;
                        aq7Var.c = true;
                        dq7Var2.f3.g1(aq7Var.e, Math.round(C02));
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void V0(int i) {
        if (i != 0 && i != 1) {
            return;
        }
        eq7 eq7Var = this.b[i];
        if (i == 1 && eq7Var.D) {
            eq7Var.D = false;
            t1(1, true);
            R0(1, true);
            return;
        }
        eq7Var.f.clear();
        t1(i, true);
        h1(i);
    }

    public final void W0(iq7 iq7Var) {
        jq7 jq7Var;
        if (!TextUtils.isEmpty(iq7Var.f) && getParentActivity() != null) {
            jq7[] jq7VarArr = this.f0;
            int length = jq7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    jq7Var = jq7VarArr[i];
                    if (jq7Var != null && (jq7Var.d.contains(iq7Var) || jq7Var.c.contains(iq7Var))) {
                        break;
                    }
                    i++;
                } else {
                    jq7Var = null;
                    break;
                }
            }
            if (jq7Var != null) {
                TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
                tL_messages_clickSponsoredMessage.random_id = iq7Var.b.random_id;
                tL_messages_clickSponsoredMessage.media = false;
                ConnectionsManager.getInstance(jq7Var.a).sendRequest(tL_messages_clickSponsoredMessage, null);
            }
            y01.t(getParentActivity(), Uri.parse(iq7Var.f), true, false, false, null, null, false, getMessagesController().l4.J2.f, false, false);
        }
    }

    @Override
    public final boolean X(MotionEvent motionEvent, boolean z) {
        if (!J0(z)) {
            if (!this.O) {
                vr1 vr1Var = this.x;
                if (vr1Var != null && !vr1Var.q()) {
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

    public final void Y0(int i) {
        dq7 dq7Var;
        int height;
        Iterator it;
        float size;
        iq7 iq7Var;
        int i2;
        iq7 iq7Var2;
        int indexOf;
        int i3;
        int i4;
        View view;
        Integer num;
        float f;
        jq7 f0 = f0(i);
        eq7 eq7Var = this.b[i];
        if (f0 != null) {
            ArrayList arrayList = f0.d;
            ArrayList arrayList2 = f0.c;
            if (!this.h) {
                dq7 dq7Var2 = eq7Var.g;
                HashMap hashMap = eq7Var.I;
                if (dq7Var2 != null && eq7Var.t) {
                    if ((!eq7Var.s || !eq7Var.x) && !eq7Var.v && !G0() && (height = (dq7Var = eq7Var.g).getHeight()) > 0) {
                        HashMap hashMap2 = new HashMap();
                        for (int i5 = 0; i5 < dq7Var.getChildCount(); i5++) {
                            View childAt = dq7Var.getChildAt(i5);
                            if (childAt instanceof mb4) {
                                mb4 mb4Var = (mb4) childAt;
                                if (mb4Var.getMessage() != null) {
                                    String c1 = c1(mb4Var.getMessage().k);
                                    hashMap2.put(c1, childAt);
                                    hashMap.put(c1, Integer.valueOf(childAt.getHeight()));
                                }
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = eq7Var.a;
                        int size2 = arrayList4.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            Object obj = arrayList4.get(i6);
                            i6++;
                            if (obj instanceof z77) {
                                arrayList3.add(c1(((z77) obj).k));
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
                                iq7Var = null;
                                if (arrayList2.isEmpty()) {
                                    break;
                                }
                                if (arrayList.isEmpty()) {
                                    iq7Var2 = null;
                                } else {
                                    iq7Var2 = (iq7) m00.g(i7, arrayList);
                                }
                                if (iq7Var2 == null) {
                                    indexOf = -1;
                                } else {
                                    indexOf = arrayList3.indexOf(iq7Var2.i);
                                }
                                if (iq7Var2 != null) {
                                    if (indexOf < 0) {
                                        break;
                                    }
                                    i2 = i7;
                                    i3 = f0.f;
                                } else {
                                    i2 = i7;
                                    i3 = f0.e;
                                }
                                int i10 = i3 + indexOf;
                                int size4 = (iq7Var2 != null && eq7Var.u) ? arrayList3.size() - 1 : arrayList3.size();
                                int i11 = indexOf + 1;
                                float f3 = 0.0f;
                                while (i11 < size4) {
                                    View view2 = (View) hashMap2.get(arrayList3.get(i11));
                                    if (view2 == null && i11 > i8) {
                                        i4 = i2;
                                    } else {
                                        i4 = 0;
                                    }
                                    if (i4 != 0 && iq7Var2 != null) {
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
                                    if (i11 >= i10 && (iq7Var2 == null || f3 >= (height << 1))) {
                                        if (view != null) {
                                            if (view.getBottom() >= height) {
                                                break;
                                            }
                                        } else if (i4 != 0) {
                                            break;
                                        }
                                    }
                                    i11++;
                                }
                                i11 = -1;
                                if (i11 < 0 && iq7Var2 == null && eq7Var.u) {
                                    i11 = Math.min(i10, arrayList3.size() - 1);
                                }
                                if (i11 < 0) {
                                    break;
                                }
                                iq7 iq7Var3 = (iq7) arrayList2.remove(0);
                                iq7Var3.i = (String) arrayList3.get(i11);
                                arrayList.add(iq7Var3);
                                i7 = i2;
                                i9 = i7;
                            }
                            i2 = i7;
                            if (i9 != 0) {
                                q1(eq7Var);
                            }
                            if (!arrayList.isEmpty()) {
                                iq7Var = (iq7) m00.g(i2, arrayList);
                            }
                            iq7 iq7Var4 = iq7Var;
                            if (arrayList2.isEmpty()) {
                                if (iq7Var4 == null || (arrayList3.indexOf(iq7Var4.i) <= i8 && !eq7Var.u)) {
                                    e1(i);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void a1(int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hq7.a1(int):void");
    }

    public final void b1(ov1 ov1Var, int i, z77 z77Var) {
        ec4 t0 = t0(i, z77Var, "open_post", null);
        cc4 cc4Var = t0.f;
        if (cc4Var != null) {
            ov1Var.Cb = new fz0(cc4Var, new int[]{t0.d}, z77Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        ov1Var.Db = t0;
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new dv5(this, (byte) 11));
        rqa F = this.simpleActionBar.F();
        this.T = F;
        if (this.U) {
            i = 2131232456;
        } else {
            i = 2131232457;
        }
        this.M = F.a(1, i);
        s1(false);
        FrameLayout f56Var = new f56((byte) 5, context, this);
        ip7 ip7Var = new ip7(this);
        WeakHashMap weakHashMap = pmc.a;
        hmc.i(f56Var, ip7Var);
        int i2 = etb.d6;
        cub.h(i2, getResourceProvider(), f56Var);
        this.fragmentView = f56Var;
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        vr1 vr1Var = new vr1((byte) 4, context, this);
        this.x = vr1Var;
        vr1Var.setAllowDisallowInterceptTouch(false);
        this.x.setAdapter(new mn0((byte) 3, context, this));
        f56Var.addView(this.x, vxe.e(-1, -1, 119));
        eq7[] eq7VarArr = this.b;
        eq7VarArr[2].g = r0(context, 2);
        eq7VarArr[2].g.setAlpha(0.0f);
        eq7VarArr[2].g.setVisibility(8);
        f56Var.addView(eq7VarArr[2].g, vxe.c(-1.0f, -1));
        pg0 baseSimpleGlass = getBaseSimpleGlass();
        vr1 vr1Var2 = this.x;
        lqa lqaVar = this.simpleActionBar;
        atb atbVar = this.resourceProvider;
        baseSimpleGlass.m = f56Var;
        baseSimpleGlass.n = vr1Var2;
        baseSimpleGlass.a.c(vr1Var2);
        baseSimpleGlass.l(f56Var, lqaVar, atbVar);
        this.simpleActionBar.setButtonsGlassColorProvider(izd.n(this.resourceProvider));
        getBaseSimpleGlass().o = new og0(this, f56Var, (byte) 7);
        getBaseSimpleGlass().n = null;
        xp7 xp7Var = new xp7(this, context);
        this.L = xp7Var;
        xp7Var.setImportantForAccessibility(2);
        f56Var.addView(this.L, f56Var.indexOfChild(this.simpleActionBar), vxe.e(-1, 0, 48));
        lk3 lk3Var = new lk3(context, this.resourceProvider, (byte) 1);
        lk3Var.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        lk3Var.setPivotX(0.0f);
        lk3Var.setPivotY(0.0f);
        String M0 = ue6.M0(2131745551, null);
        l7 l7Var = lk3Var.r;
        l7Var.setHint(M0);
        l7Var.setContentDescription(ue6.M0(2131745551, null));
        ul0 c = getBaseSimpleGlass().c.c(lk3Var, null, false);
        c.q(izd.n(this.resourceProvider));
        lk3Var.setupBlurredBackground(c);
        lk3Var.setBlurredBackgroundVisibility(0.0f);
        l7Var.setOnFocusChangeListener(new ft0(this, (byte) 15));
        lk3Var.setCloseButtonOnClickListener(new kp7(this, (byte) 0));
        lk3Var.setCloseButtonHideDuration(80L);
        l7Var.addTextChangedListener(new uk6(this, (byte) 3));
        this.E = lk3Var;
        f56Var.addView(lk3Var, f56Var.indexOfChild(this.L), vxe.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        ?? fi4Var = new fi4(context, this.resourceProvider);
        ul0 c2 = getBaseSimpleGlass().c.c(fi4Var, null, false);
        c2.q(izd.r(this.resourceProvider));
        c2.s(gl.M(18.0f));
        c2.r(gl.M(6.666f));
        fi4Var.setBlurredBackground(c2);
        fi4Var.setPadding(0, gl.M(7.0f), 0, gl.M(7.0f));
        fi4Var.setDelegate(new li4(this, (byte) 19));
        fi4Var.a(0, 0, ue6.M0(2131747981, null));
        fi4Var.a(1, 1, ue6.M0(2131754355, null));
        fi4Var.G.setItemAnimator(null);
        fi4Var.J.f();
        fi4Var.j(1.0f, 0);
        this.y = fi4Var;
        this.simpleActionBar.addView((View) fi4Var, vxe.e(-2, -2, 1));
        d25 d25Var = new d25();
        this.a = d25Var;
        d25Var.a(getThemedColor(i2));
        wl0 wl0Var = new wl0(d25Var, d25Var, d25Var);
        bw8 bw8Var = new bw8(context);
        this.I = bw8Var;
        ul0 c3 = wl0Var.c(bw8Var, new nl0(i2, this.resourceProvider), false);
        c3.r(gl.M(8.0f));
        c3.s(gl.M(22.0f));
        this.I.setBackground(c3);
        g4f.b(this.I, 0.02f, 1.2f);
        o51 o51Var = new o51(this.resourceProvider, context, true);
        this.J = o51Var;
        o51Var.setUseWrapContent(true);
        this.J.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        this.J.setRoundRadius(19);
        this.J.i(ue6.M0(2131747970, null), false, true);
        this.J.setShowZero(true);
        this.J.setStateListAnimator(null);
        this.I.addView(this.J, vxe.e(-2, -1, 17));
        this.I.setOnClickListener(new jp7(this, (byte) 0));
        f56Var.addView(this.I, vxe.e(-2, 60, 81));
        this.K = null;
        r1(false);
        Q0();
        setBulletinDelegate(new fy(this, (byte) 13));
        return f56Var;
    }

    public final void d1(ec4 ec4Var) {
        this.b0.b();
        String i = bc4.i(this.currentAccount);
        if (i != null) {
            bc4.e.postRunnable(new ub4(i, ec4Var, (byte) 0));
        }
    }

    @Override
    public final void didReceivedNotification(int r12, int r13, java.lang.Object... r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hq7.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e1(int i) {
        jq7 f0 = f0(i);
        if (f0 != null && !this.h) {
            int i2 = this.classGuid;
            lp7 lp7Var = new lp7(this, i, (byte) 0);
            if (!f0.g && !f0.h && f0.c.isEmpty()) {
                f0.g = true;
                TL_feed.TL_feed_getSponsoredMessages tL_feed_getSponsoredMessages = new TL_feed.TL_feed_getSponsoredMessages();
                tL_feed_getSponsoredMessages.for_you = f0.b;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(f0.a);
                int sendRequestTyped = connectionsManager.sendRequestTyped(tL_feed_getSponsoredMessages, new hc((byte) 0), new td7(f0, lp7Var, (byte) 3));
                if (i2 != 0) {
                    connectionsManager.bindRequestToGuid(sendRequestTyped, i2);
                }
            }
        }
    }

    public final jq7 f0(int i) {
        boolean z;
        if (i >= 0) {
            jq7[] jq7VarArr = this.f0;
            if (i < jq7VarArr.length) {
                if (jq7VarArr[i] == null) {
                    int i2 = this.currentAccount;
                    if (i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    jq7VarArr[i] = new jq7(i2, z);
                }
                return jq7VarArr[i];
            }
            return null;
        }
        return null;
    }

    public final void f1() {
        if (!this.f) {
            HashSet hashSet = this.d;
            if (!hashSet.isEmpty() && !hashSet.equals(this.e)) {
                this.f = true;
                r1(true);
                TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = new TL_feed.TL_feed_setInterestCategories();
                tL_feed_setInterestCategories.category_ids.addAll(hashSet);
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_setInterestCategories, new bp7(this, tL_feed_setInterestCategories, (byte) 1)), this.classGuid);
            }
        }
    }

    public final boolean g0(eq7 eq7Var, TLRPC.Message message, int i) {
        int i2 = 0;
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = z77.B0(message) + ":" + message.id;
            HashSet hashSet = eq7Var.b;
            ArrayList arrayList = eq7Var.a;
            if (hashSet.add(str)) {
                z77 z77Var = new z77(this.currentAccount, message, false, false);
                if (eq7Var == this.b[2]) {
                    z77Var.J5(this.R, true);
                }
                HashMap hashMap = eq7Var.e;
                String c1 = c1(message);
                int i3 = message.id;
                Integer num = (Integer) hashMap.get(c1);
                if (num == null || i3 < num.intValue()) {
                    hashMap.put(c1, Integer.valueOf(i3));
                }
                if (message.grouped_id != 0) {
                    long B0 = z77.B0(z77Var.k);
                    long j = z77Var.k.grouped_id;
                    while (true) {
                        IdentityHashMap identityHashMap = eq7Var.c;
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        if (obj instanceof z77) {
                            z77 z77Var2 = (z77) obj;
                            TLRPC.Message message2 = z77Var2.k;
                            if (message2.grouped_id == j && z77.B0(message2) == B0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(z77Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = nf4.u(z77Var2);
                                }
                                arrayList2.add(z77Var);
                                Collections.sort(arrayList2, new ic6((byte) 29));
                                if (TextUtils.isEmpty(z77Var2.k.message) && !TextUtils.isEmpty(z77Var.k.message)) {
                                    identityHashMap.remove(z77Var2);
                                    arrayList.set(i2, z77Var);
                                } else {
                                    z77Var = z77Var2;
                                }
                                identityHashMap.put(z77Var, arrayList2);
                                return true;
                            }
                        }
                        i2++;
                    }
                }
                if (i < 0) {
                    arrayList.add(z77Var);
                    return true;
                }
                arrayList.add(i, z77Var);
                return true;
            }
        }
        return false;
    }

    public final void g1(int i) {
        TLRPC.Message message;
        if (i != 0 && i != 1) {
            return;
        }
        eq7 eq7Var = this.b[i];
        vi7 messagesStorage = getMessagesStorage();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = eq7Var.a;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            if (obj instanceof z77) {
                i2++;
                if (i2 > 300) {
                    break;
                }
                z77 z77Var = (z77) obj;
                ArrayList arrayList3 = (ArrayList) eq7Var.c.get(z77Var);
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    int size2 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList3.get(i4);
                        i4++;
                        z77 z77Var2 = (z77) obj2;
                        if (z77Var2 != null && (message = z77Var2.k) != null) {
                            arrayList.add(message);
                        }
                    }
                } else {
                    TLRPC.Message message2 = z77Var.k;
                    if (message2 != null) {
                        arrayList.add(message2);
                    }
                }
            }
        }
        TL_feed.FeedPosition feedPosition = eq7Var.F;
        TL_feed.FeedPosition feedPosition2 = eq7Var.G;
        messagesStorage.getClass();
        messagesStorage.a.c(new va7(messagesStorage, i, new ArrayList(arrayList), feedPosition, feedPosition2, (byte) 23));
    }

    public final void h1(int i) {
        eq7 eq7Var;
        dq7 dq7Var;
        if (i >= 0) {
            eq7[] eq7VarArr = this.b;
            if (i < eq7VarArr.length && (dq7Var = (eq7Var = eq7VarArr[i]).g) != null) {
                if (dq7Var.f3.K0() < 2) {
                    eq7Var.g.C0(0);
                    return;
                }
                this.Y[i] = null;
                kz6 kz6Var = eq7Var.h;
                if (kz6Var == null) {
                    dq7 dq7Var2 = eq7Var.g;
                    kz6Var = new kz6(dq7Var2, dq7Var2.f3);
                    eq7Var.h = kz6Var;
                    kz6Var.n = new ip7(this);
                    kz6Var.r = new jx3(this, (byte) 1);
                }
                kz6Var.p(1);
                eq7Var.h.o(0, 0, false, false);
            }
        }
    }

    public final void i1(String str) {
        boolean z;
        if (!str.equals(this.R)) {
            this.R = str;
            eq7[] eq7VarArr = this.b;
            eq7 eq7Var = eq7VarArr[2];
            kp7 kp7Var = this.S;
            if (kp7Var != null) {
                gl.r(kp7Var);
            }
            this.S = null;
            eq7Var.a.clear();
            eq7Var.b.clear();
            eq7Var.c.clear();
            eq7Var.d.clear();
            l0(2);
            eq7Var.e.clear();
            eq7Var.p = null;
            eq7Var.t = false;
            eq7Var.v = false;
            eq7Var.u = false;
            eq7Var.w = false;
            q1(eq7Var);
            if (this.N && !TextUtils.isEmpty(this.R)) {
                z = true;
            } else {
                z = false;
            }
            if (this.O != z) {
                this.O = z;
                dq7 dq7Var = eq7VarArr[2].g;
                h0(this.x, !z);
                h0(dq7Var, z);
                if (z) {
                    dq7Var.z0(0);
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
                duration.addUpdateListener(new mp7(this, (byte) 1));
                duration.start();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            kp7 kp7Var2 = new kp7(this, (byte) 1);
            this.S = kp7Var2;
            gl.e3(kp7Var2, 500L);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final g25 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j0(ec4 ec4Var, boolean z, String str) {
        boolean z2;
        if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b0.a(ec4Var, z, z2);
        bc4.c(this.currentAccount, ec4Var, str);
    }

    public final float j1(int i) {
        dq7 dq7Var;
        View m;
        int M = gl.M(48.0f);
        if (i < 0 || i >= 2 || (dq7Var = this.b[i].g) == null || dq7Var.getChildCount() == 0) {
            return 0.0f;
        }
        if (dq7Var.f3.K0() > 0 || (m = dq7Var.f3.m(0)) == null || (dq7Var.W1 && m.getTranslationY() == 0.0f)) {
            return M;
        }
        return Math.max(0.0f, Math.min(M, dq7Var.getPaddingTop() - m.getY()));
    }

    public final void k0(ArrayList arrayList, ArrayList arrayList2) {
        getMessagesController().j4(arrayList, false);
        getMessagesController().c4(arrayList2, false);
        getMessagesStorage().n1(arrayList, arrayList2, true, true);
    }

    public final void k1(int i, z77 z77Var, boolean z) {
        String str;
        if (z) {
            str = "feed.likePost";
        } else {
            str = "feed.dislikePost";
        }
        d1(t0(i, z77Var, str, null));
        if (z) {
            et2.u(null, 2131747979, p31.b0(this), 2131624109, 36);
            return;
        }
        gl.e3(new ah7(this, this.b[i], z77Var, (byte) 11), 420L);
        et2.u(null, 2131747972, p31.b0(this), 2131624108, 36);
    }

    public final void l0(int i) {
        this.j0[i] = -1;
        eq7 eq7Var = this.b[i];
        Iterator it = this.i0.entrySet().iterator();
        while (it.hasNext()) {
            gq7 gq7Var = (gq7) ((Map.Entry) it.next()).getValue();
            if (gq7Var.c == i) {
                ArrayList arrayList = eq7Var.a;
                z77 z77Var = gq7Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        if (arrayList.get(i2) == z77Var) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(gq7Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void l1(boolean z) {
        if (getParentLayout() != null) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof lm6) {
                    ((lm6) eVar).F.a(z, true);
                }
            }
        }
    }

    public final void m0() {
        eq7[] eq7VarArr;
        int i = this.w;
        int i2 = wja.S0;
        if (i != i2) {
            this.w = i2;
            for (eq7 eq7Var : this.b) {
                dq7 dq7Var = eq7Var.g;
                if (dq7Var != null) {
                    dq7Var.getRecycledViewPool().a();
                    for (int i3 = 0; i3 < eq7Var.g.getChildCount(); i3++) {
                        View childAt = eq7Var.g.getChildAt(i3);
                        if (childAt instanceof mb4) {
                            mb4 mb4Var = (mb4) childAt;
                            if (mb4Var.g0 != wja.S0) {
                                z77 z77Var = mb4Var.K;
                                if (z77Var != null) {
                                    mb4Var.r(z77Var, mb4Var.L);
                                } else {
                                    mb4Var.a();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void m1(boolean z) {
        float f;
        if (this.N == z) {
            return;
        }
        this.N = z;
        if (!z) {
            i1("");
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
        ofFloat.addUpdateListener(new mp7(this, (byte) 0));
        this.G.setDuration(350L);
        this.G.setInterpolator(q53.h);
        this.G.start();
        t1(0, true);
        t1(1, true);
    }

    public final void n0() {
        lk3 lk3Var = this.E;
        if (lk3Var != null && this.N) {
            lk3Var.post(new ja7(lk3Var, (byte) 12));
            this.E.r.getText().clear();
            gl.u1(this.E.r);
            this.E.r.clearFocus();
            this.E.setCloseButtonVisible(false);
            m1(false);
        }
    }

    public final void n1(xa4 xa4Var) {
        int i;
        boolean z;
        final iq7 ad = xa4Var.getAd();
        if (ad != null) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = ad.b;
            String str = ad.f;
            if (this.fragmentView != null) {
                final hx5 L = hx5.L(this, xa4Var);
                hx5 M = L.M();
                a8 a8Var = null;
                M.b(2131232065, ue6.M0(2131753741, null), new jo1(L, (byte) 0), false);
                M.k();
                if (!TextUtils.isEmpty(str)) {
                    String str2 = "";
                    if (str != null) {
                        try {
                            Uri parse = Uri.parse(str);
                            if (parse.getHost() != null) {
                                str = y01.x(parse, null, null, y01.a(parse.getHost()), null);
                            }
                        } catch (Exception unused) {
                        }
                        str2 = str.replaceFirst("(?i)^https?://", "");
                    }
                    M.b(2131232212, str2, new Runnable(this) {
                        public final hq7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            iq7 iq7Var = ad;
                            hx5 hx5Var = L;
                            hq7 hq7Var = this.b;
                            switch (b) {
                                case 0:
                                    hx5Var.v();
                                    hq7Var.W0(iq7Var);
                                    return;
                                default:
                                    hq7Var.O0(hx5Var, iq7Var);
                                    return;
                            }
                        }
                    }, false);
                    View C = M.C();
                    if (C instanceof a8) {
                        a8 a8Var2 = (a8) C;
                        a8Var2.setMultiline(false);
                        fm textView = a8Var2.getTextView();
                        textView.setMaxWidth(gl.M(260.0f));
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                    }
                    if (C != null) {
                        C.setOnLongClickListener(new v0(this, ad, (byte) 3));
                    }
                }
                String str3 = ad.g;
                if (str3 != null) {
                    M.b(2131232096, str3, new sp7(this, ad, (byte) 0), false);
                }
                String str4 = ad.h;
                if (str4 != null) {
                    M.b(2131232193, str4, new sp7(this, ad, (byte) 1), false);
                }
                L.b(2131232096, ue6.M0(2131744892, null), new m10(L, M, (byte) 6), false);
                L.k();
                L.b(2131232111, ue6.M0(2131751724, null), new sp7(this, ad, (byte) 2), false);
                L.b(2131232193, ue6.M0(2131754939, null), new kp7(this, (byte) 3), false);
                if (tL_sponsoredMessage.can_report) {
                    L.b(2131232076, ue6.M0(2131745944, null), new Runnable(this) {
                        public final hq7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            iq7 iq7Var = ad;
                            hx5 hx5Var = L;
                            hq7 hq7Var = this.b;
                            switch (b) {
                                case 0:
                                    hx5Var.v();
                                    hq7Var.W0(iq7Var);
                                    return;
                                default:
                                    hq7Var.O0(hx5Var, iq7Var);
                                    return;
                            }
                        }
                    }, false);
                }
                LinearLayout linearLayout = M.G;
                if (linearLayout != null) {
                    a8 a8Var3 = null;
                    for (int i2 = 0; i2 < linearLayout.getChildCount(); i2++) {
                        if (linearLayout.getChildAt(i2) instanceof a8) {
                            if (a8Var == null) {
                                a8Var = (a8) linearLayout.getChildAt(i2);
                            }
                            a8Var3 = (a8) linearLayout.getChildAt(i2);
                        }
                    }
                    if (a8Var != null) {
                        if (a8Var == a8Var3) {
                            z = true;
                        } else {
                            z = false;
                        }
                        a8Var.m(12, true, z);
                    }
                    if (a8Var3 != null && a8Var3 != a8Var) {
                        a8Var3.m(12, false, true);
                    }
                }
                int M2 = gl.M(48.0f);
                if (tL_sponsoredMessage.can_report) {
                    i = 4;
                } else {
                    i = 3;
                }
                int M3 = gl.M(16.0f) + gl.M(8.0f) + (M2 * i);
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                int x0 = x0() + iArr[1];
                int M4 = gl.M(72.0f) + ((this.fragmentView.getRootView().getHeight() - iArr[1]) - this.fragmentView.getHeight()) + this.H;
                int width = xa4Var.getWidth();
                float f = width;
                float x = rw6.x((((this.fragmentView.getRootView().getHeight() - x0) - M4) - M3) - gl.M(16.0f), xa4Var.getHeight(), (width - gl.M(16.0f)) / f, 0.3f);
                float M5 = gl.M(22.0f) / x;
                B0();
                L.Z(new bq7(M5, x, getThemedColor(etb.d6)));
                L.x = true;
                L.y = true;
                L.B = 0.5f;
                L.l = (int) M5;
                L.k = 0;
                L.u = true;
                L.v = true;
                L.Q = true;
                L.Z = x;
                L.Y = true;
                L.U = x0;
                L.V = M4;
                L.h0 = true;
                L.a0 = true;
                L.R = (byte) 3;
                L.d0(((1.0f - x) * f) / 2.0f, 0.0f);
                L.c0();
            }
        }
    }

    @Override
    public final void o(f8d f8dVar) {
        int i = f8dVar.a.f(8).d;
        if (this.P == i) {
            return;
        }
        this.P = i;
        r1(false);
    }

    public final void o0(String str) {
        if (gl.g(str)) {
            p31.b0(this).i(ue6.M0(2131743834, null)).j();
        }
    }

    public final void o1(int i) {
        dq7 dq7Var;
        if (!this.h && !this.N) {
            if (i == 0 || i == 1) {
                vr1 vr1Var = this.x;
                if (vr1Var == null || vr1Var.getCurrentPosition() == i) {
                    eq7 eq7Var = this.b[i];
                    HashSet hashSet = eq7Var.f;
                    if (!hashSet.isEmpty() && (dq7Var = eq7Var.g) != null && dq7Var.getChildCount() != 0) {
                        dq7 dq7Var2 = eq7Var.g;
                        int round = Math.round(z0(i));
                        int height = dq7Var2.getHeight() - dq7Var2.getPaddingBottom();
                        View m = dq7Var2.f3.m(0);
                        if (m == null || m.getTop() < round - gl.M(1.0f)) {
                            int i2 = -1;
                            if (dq7Var2.canScrollVertically(-1)) {
                                for (int i3 = 0; i3 < dq7Var2.getChildCount(); i3++) {
                                    View childAt = dq7Var2.getChildAt(i3);
                                    int S = RecyclerView.S(childAt);
                                    if (S >= 0 && childAt.getTop() >= round - gl.M(1.0f) && childAt.getBottom() <= gl.M(1.0f) + height && (i2 < 0 || S < i2)) {
                                        i2 = S;
                                    }
                                }
                                if (i2 >= 0) {
                                    HashSet hashSet2 = new HashSet();
                                    for (int i4 = 0; i4 < i2; i4++) {
                                        hdc G = dq7Var2.g3.G(i4);
                                        if (G != null) {
                                            Object obj = G.H;
                                            if (obj instanceof z77) {
                                                String c1 = c1(((z77) obj).k);
                                                if (hashSet.contains(c1)) {
                                                    hashSet2.add(c1);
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
    public final boolean onBackPressed(boolean z) {
        if (this.N) {
            if (z) {
                n0();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        wn5 wn5Var = this.parentLayout;
        if (wn5Var != null && ((ActionBarLayout) wn5Var).w()) {
            return;
        }
        D0();
    }

    @Override
    public final boolean onFragmentCreate() {
        String str;
        int i = 0;
        if (!super.onFragmentCreate()) {
            return false;
        }
        getNotificationCenter().b(this, or7.Q);
        getNotificationCenter().b(this, 1);
        while (true) {
            ac4[] ac4VarArr = this.Z;
            if (i >= ac4VarArr.length) {
                break;
            }
            int i2 = this.currentAccount;
            if (i == 2) {
                str = "search";
            } else if (i == 1) {
                str = "added";
            } else {
                str = "feed";
            }
            ac4VarArr[i] = new ac4(i2, str);
            i++;
        }
        gl.e3(this.a0, 100L);
        String i3 = bc4.i(this.currentAccount);
        if (i3 != null) {
            bc4.e.postRunnable(new uv2(i3, (byte) 1));
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        ac4[] ac4VarArr;
        eq7[] eq7VarArr;
        HashMap hashMap = this.i0;
        for (gq7 gq7Var : hashMap.values()) {
            getFileLoader().f(gq7Var.b);
        }
        hashMap.clear();
        D0();
        this.h = true;
        gl.r(this.a0);
        kc4 kc4Var = this.b0;
        kc4Var.e &= kc4Var.d;
        kc4Var.b();
        for (ac4 ac4Var : this.Z) {
            ac4Var.a.b(false);
            ac4Var.a();
        }
        uua uuaVar = this.V.c;
        if (uuaVar != null) {
            uuaVar.d();
        }
        for (fq7 fq7Var : this.W.values()) {
            uua uuaVar2 = fq7Var.c;
            if (uuaVar2 != null) {
                uuaVar2.d();
            }
        }
        for (fq7 fq7Var2 : this.X.values()) {
            uua uuaVar3 = fq7Var2.c;
            if (uuaVar3 != null) {
                uuaVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.remove(this);
        }
        kp7 kp7Var = this.S;
        if (kp7Var != null) {
            gl.r(kp7Var);
        }
        getNotificationCenter().n(this, or7.Q);
        getNotificationCenter().n(this, 1);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (eq7 eq7Var : this.b) {
            op7 op7Var = eq7Var.H;
            if (op7Var != null) {
                gl.r(op7Var);
                eq7Var.H.run();
            }
            eq7Var.g = null;
            eq7Var.h = null;
            eq7Var.i = null;
            eq7Var.j = null;
            eq7Var.k = null;
            eq7Var.l = null;
            eq7Var.m = null;
            eq7Var.n = null;
            eq7Var.o = null;
            eq7Var.p = null;
            eq7Var.q = null;
        }
    }

    @Override
    public final void onResume() {
        vr1 vr1Var;
        super.onResume();
        wn5 wn5Var = this.parentLayout;
        if (wn5Var == null || !((ActionBarLayout) wn5Var).w()) {
            D0();
        }
        m0();
        if (this.d0 && (vr1Var = this.x) != null) {
            T0(vr1Var.getCurrentPosition());
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            d25 d25Var = this.a;
            if (d25Var != null) {
                d25Var.a(getThemedColor(etb.d6));
            }
            lk3 lk3Var = this.E;
            if (lk3Var != null) {
                lk3Var.updateColors();
            }
            int themedColor = getThemedColor(etb.n6);
            for (int i = 0; i < 2; i++) {
                eq7 eq7Var = this.b[i];
                TextView textView = eq7Var.n;
                if (textView != null) {
                    textView.setTextColor(themedColor);
                }
                ImageView imageView = eq7Var.m;
                if (imageView != null) {
                    imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                }
                LinearLayout linearLayout = eq7Var.l;
                if (linearLayout != null) {
                    linearLayout.setBackground(etb.Y(etb.p1(0.14f, themedColor), 18, 18));
                }
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            D0();
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        sb sbVar = this.k0;
        if (sbVar != null && sbVar.getVisibility() == 0) {
            sb sbVar2 = this.k0;
            if (z) {
                f = 1.0f - f;
            }
            sbVar2.setAlpha(f);
        }
    }

    public final FrameLayout p0(Context context, int i) {
        int i2;
        int i3;
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(gl.M(24.0f), gl.M(24.0f), gl.M(24.0f), gl.M(24.0f));
        frameLayout.addView(linearLayout, vxe.e(-1, -2, 17));
        ne0 ne0Var = new ne0(context);
        linearLayout.addView(ne0Var, vxe.r(130, 130, 1));
        nv6.d0(this.currentAccount).f2(ne0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        if (i == 1) {
            i2 = 2131747987;
        } else if (i == 2) {
            i2 = 2131747988;
        } else {
            i2 = 2131747989;
        }
        textView.setText(ue6.M0(i2, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(gl.o());
        cub.X(textView, etb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView m = zo8.m(linearLayout, textView, vxe.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        if (i == 1) {
            i3 = 2131747990;
        } else if (i == 2) {
            i3 = 2131747991;
        } else {
            i3 = 2131747992;
        }
        m.setText(ue6.M0(i3, null));
        m.setTextSize(14.0f);
        cub.X(m, etb.y6, getResourceProvider());
        m.setGravity(17);
        linearLayout.addView(m, vxe.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final uh2 q0(Context context) {
        ?? imageView = new ImageView(context);
        imageView.f(2131624317, 130, 130, null);
        imageView.d();
        TextView textView = new TextView(context);
        textView.setText(ue6.M0(2131745515, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(gl.o());
        cub.X(textView, etb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(ue6.M0(2131745522, null));
        textView2.setTextSize(14.0f);
        cub.X(textView2, etb.y6, getResourceProvider());
        textView2.setGravity(17);
        uh2 uh2Var = new uh2(context, textView, textView2, imageView);
        uh2Var.setOrientation(1);
        uh2Var.setGravity(17);
        uh2Var.setPadding(gl.M(24.0f), gl.M(12.0f), gl.M(24.0f), gl.M(12.0f));
        uh2Var.addView((View) imageView, vxe.t(130, 130, 1, 0, 0, 0, 16));
        uh2Var.addView(textView, vxe.o(-1, -2));
        uh2Var.addView(textView2, vxe.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return uh2Var;
    }

    public final dq7 r0(Context context, int i) {
        eq7 eq7Var = this.b[i];
        dq7 dq7Var = new dq7(this, context, i, new f(this, i, eq7Var, context, (byte) 7), new af(this, i, eq7Var, (byte) 10), new vg(this, i, (byte) 16));
        dq7Var.setClipToPadding(false);
        dq7Var.setPadding(0, x0(), 0, y0(i));
        dq7Var.j(new yp7(this, i, dq7Var, eq7Var));
        this.glassEngine.b(dq7Var);
        return dq7Var;
    }

    public final void r1(boolean z) {
        int y0;
        float f;
        float f2;
        HashSet hashSet;
        boolean F0 = F0();
        if (this.I != null) {
            Boolean bool = this.K;
            if (bool == null || bool.booleanValue() != F0) {
                this.K = Boolean.valueOf(F0);
                this.I.animate().cancel();
                bw8 bw8Var = this.I;
                int i = 8;
                float f3 = 0.0f;
                float f4 = 1.0f;
                if (z) {
                    if (F0) {
                        if (bw8Var.getVisibility() != 0) {
                            this.I.setAlpha(0.0f);
                            this.I.setScaleX(0.7f);
                            this.I.setScaleY(0.7f);
                            this.I.setTranslationY(gl.M(10.0f));
                        }
                        this.I.setVisibility(0);
                        this.I.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(q53.h).withEndAction(null).start();
                    } else {
                        bw8Var.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(gl.M(10.0f)).setDuration(320L).setInterpolator(q53.h).withEndAction(new kp7(this, (byte) 8)).start();
                    }
                } else {
                    if (F0) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    bw8Var.setAlpha(f);
                    bw8 bw8Var2 = this.I;
                    if (F0) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.7f;
                    }
                    bw8Var2.setScaleX(f2);
                    bw8 bw8Var3 = this.I;
                    if (!F0) {
                        f4 = 0.7f;
                    }
                    bw8Var3.setScaleY(f4);
                    bw8 bw8Var4 = this.I;
                    if (!F0) {
                        f3 = gl.M(10.0f);
                    }
                    bw8Var4.setTranslationY(f3);
                    bw8 bw8Var5 = this.I;
                    if (F0) {
                        i = 0;
                    }
                    bw8Var5.setVisibility(i);
                }
            }
            this.I.setEnabled(!this.f);
            this.J.setLoading(this.f);
            this.J.c(this.d.size(), z);
            this.I.setContentDescription(ue6.M0(2131747970, null) + ", " + hashSet.size());
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.I.getLayoutParams();
            layoutParams.bottomMargin = gl.M(72.0f) + this.H;
            this.I.setLayoutParams(layoutParams);
        }
        int i2 = 0;
        while (true) {
            eq7[] eq7VarArr = this.b;
            if (i2 < eq7VarArr.length) {
                eq7 eq7Var = eq7VarArr[i2];
                if (eq7Var.g != null && eq7Var.g.getPaddingBottom() != (y0 = y0(i2))) {
                    dq7 dq7Var = eq7Var.g;
                    dq7Var.setPadding(0, dq7Var.getPaddingTop(), 0, y0);
                    ViewGroup viewGroup = eq7Var.p;
                    if (viewGroup != null) {
                        viewGroup.requestLayout();
                    }
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public final void s0(Context context, int i) {
        eq7 eq7Var = this.b[i];
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        bw8 bw8Var = new bw8(context);
        ul0 c = getBaseSimpleGlass().c.c(bw8Var, izd.n(this.resourceProvider), false);
        c.r(gl.M(8.0f));
        c.s(gl.M(18.0f));
        bw8Var.setBackground(c);
        bw8Var.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        g4f.b(bw8Var, 0.06f, 1.5f);
        int themedColor = getThemedColor(etb.n6);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(gl.M(14.0f), 0, gl.M(16.0f), 0);
        linearLayout.setDuplicateParentStateEnabled(true);
        linearLayout.setBackground(etb.Y(etb.p1(0.14f, themedColor), 18, 18));
        ImageView k = nf4.k(context, 2131232454);
        k.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
        linearLayout.addView(k, vxe.r(16, 16, 16));
        TextView textView = new TextView(context);
        textView.setTextSize(16.0f);
        textView.setTypeface(gl.o());
        textView.setSingleLine(true);
        textView.setTextColor(themedColor);
        textView.setText(ue6.M0(2131747975, null));
        linearLayout.addView(textView, vxe.t(-2, -2, 16, 5, 0, 0, 0));
        bw8Var.addView(linearLayout, vxe.e(-2, -1, 17));
        bw8Var.setOnClickListener(new w0(this, i, (byte) 13));
        bw8Var.setVisibility(8);
        bw8Var.setAlpha(0.0f);
        frameLayout.addView(bw8Var, vxe.e(-2, -1, 17));
        eq7Var.j = frameLayout;
        eq7Var.k = bw8Var;
        eq7Var.l = linearLayout;
        eq7Var.m = k;
        eq7Var.n = textView;
        eq7Var.o = Boolean.FALSE;
    }

    public final void s1(boolean z) {
        int i;
        t69 t69Var;
        sqa sqaVar = this.M;
        if (sqaVar != null) {
            if (this.U) {
                i = 2131747985;
            } else {
                i = 2131747982;
            }
            sqaVar.setContentDescription(ue6.M0(i, null));
            w69 iconView = this.M.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.g0 == null) {
                t69 t69Var2 = new t69(2131624090, gl.M(24.0f), gl.M(24.0f));
                t69Var2.M(iconView);
                t69Var2.E(true);
                t69Var2.h = true;
                t69Var2.F(0);
                this.g0 = t69Var2;
                t69 t69Var3 = new t69(2131624087, gl.M(24.0f), gl.M(24.0f));
                t69Var3.M(iconView);
                t69Var3.E(true);
                t69Var3.h = true;
                t69Var3.F(0);
                this.h0 = t69Var3;
            }
            if (this.U) {
                t69Var = this.h0;
            } else {
                t69Var = this.g0;
            }
            if (z && (Build.VERSION.SDK_INT < 26 || ValueAnimator.areAnimatorsEnabled())) {
                this.g0.H(0);
                this.h0.H(0);
                iconView.setImageDrawable(t69Var);
                t69Var.start();
                return;
            }
            t69Var.stop();
            t69Var.I(t69Var.e[0] - 1, false, false);
            iconView.setImageDrawable(t69Var);
        }
    }

    public final ec4 t0(int i, z77 z77Var, String str, String str2) {
        long j;
        int e1;
        String str3;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-z77.B0(z77Var.k)));
        long B0 = z77.B0(z77Var.k);
        if (M0 != null && !M0.min) {
            j = M0.access_hash;
        } else {
            j = 0;
        }
        eq7[] eq7VarArr = this.b;
        Integer num = (Integer) eq7VarArr[i].e.get(c1(z77Var.k));
        if (num != null) {
            e1 = num.intValue();
        } else {
            e1 = z77Var.e1();
        }
        if (i == 2) {
            str3 = "search";
        } else if (i == 1) {
            str3 = "added";
        } else {
            str3 = "feed";
        }
        return new ec4(B0, j, e1, str, str2, str3, (cc4) eq7VarArr[i].d.get(c1(z77Var.k)), bc4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final void t1(int r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hq7.t1(int, boolean):void");
    }

    @Override
    public final void u() {
        int i;
        if (this.O) {
            i = 2;
        } else {
            vr1 vr1Var = this.x;
            if (vr1Var != null) {
                i = vr1Var.getCurrentPosition();
            } else {
                i = -1;
            }
        }
        if (i >= 0) {
            eq7[] eq7VarArr = this.b;
            if (eq7VarArr[i].g != null) {
                if (i == 1 && eq7VarArr[1].D) {
                    V0(1);
                } else {
                    h1(i);
                }
            }
        }
    }

    public final LinearLayout u0(int i, Runnable runnable, Runnable runnable2) {
        boolean z;
        int i2;
        int i3;
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(gl.M(220.0f));
        linearLayout.setMinimumHeight(gl.M(64.0f));
        int themedColor = getThemedColor(etb.F8);
        int themedColor2 = getThemedColor(etb.E8);
        int themedColor3 = getThemedColor(etb.I5);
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
            linearLayout2.addView(imageView, vxe.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            if (z) {
                i3 = 2131747980;
            } else {
                i3 = 2131747973;
            }
            textView.setText(ue6.M0(i3, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, vxe.t(-2, -2, 1, 0, 3, 0, 0));
            float M = gl.M(i);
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
            linearLayout2.setOnClickListener(new lx2(z, runnable, runnable2, (byte) 2));
            linearLayout.addView(linearLayout2, vxe.l(1.0f, 0, -1));
        }
        return linearLayout;
    }

    public final void u1(int i) {
        FrameLayout frameLayout;
        if ((i != 0 && i != 1) || (frameLayout = this.b[i].j) == null) {
            return;
        }
        frameLayout.setTranslationY(z0(i));
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final int v0(int i) {
        eq7 eq7Var = this.b[i];
        dq7 dq7Var = eq7Var.g;
        int i2 = -1;
        if (dq7Var != null && dq7Var.getChildCount() != 0) {
            int round = Math.round(z0(i));
            for (int i3 = 0; i3 < eq7Var.g.getChildCount(); i3++) {
                View childAt = eq7Var.g.getChildAt(i3);
                eq7Var.g.getClass();
                int S = RecyclerView.S(childAt);
                if (S >= 0 && childAt.getBottom() > gl.M(1.0f) + round && (i2 < 0 || S < i2)) {
                    i2 = S;
                }
            }
        }
        return i2;
    }

    public final void v1(int i) {
        eq7 eq7Var;
        int e1;
        String str;
        eq7 eq7Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        dq7 dq7Var = eq7Var2.g;
        int i2 = 0;
        while (dq7Var != null && i2 < dq7Var.getChildCount()) {
            View childAt = dq7Var.getChildAt(i2);
            if (childAt instanceof mb4) {
                mb4 mb4Var = (mb4) childAt;
                if (mb4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    z77 message = mb4Var.getMessage();
                    float y = childAt.getY() + dq7Var.getTranslationY();
                    cc4 cc4Var = (cc4) eq7Var2.d.get(c1(message.k));
                    long B0 = z77.B0(message.k);
                    Integer num = (Integer) eq7Var2.e.get(c1(message.k));
                    if (num != null) {
                        e1 = num.intValue();
                    } else {
                        e1 = message.e1();
                    }
                    int i3 = e1;
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = dq7Var.getPaddingTop();
                    eq7Var = eq7Var2;
                    float height2 = dq7Var.getHeight() - Math.max(dq7Var.getPaddingBottom(), this.P);
                    if (cc4Var == null) {
                        cc4Var = l0;
                    }
                    z77 message2 = mb4Var.getMessage();
                    if (!I0(i, message2)) {
                        str = "card";
                    } else {
                        fq7 fq7Var = (fq7) this.X.get(Z0(i, message2));
                        if (mb4Var.N && mb4Var.d0 > mb4Var.e0 && (fq7Var == null || fq7Var.b < 1.0f)) {
                            str = "cut";
                        } else {
                            str = "whole";
                        }
                    }
                    dc4 a = zqe.a(B0, i3, j, y, height, paddingTop, height2, new cc4(cc4Var.a, cc4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    eq7Var2 = eq7Var;
                }
            }
            eq7Var = eq7Var2;
            i2++;
            eq7Var2 = eq7Var;
        }
        this.Z[i].a.d(arrayList);
    }

    public final void w0(int i, z77 z77Var, ArrayList arrayList) {
        String sb;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-z77.B0(z77Var.k)));
        if (TextUtils.isEmpty(ae2.K(M0, false))) {
            sb = null;
        } else {
            String K = ae2.K(getMessagesController().M0(Long.valueOf(-z77.B0(z77Var.k))), false);
            String k = m00.k(new StringBuilder("https://"), getMessagesController().N2, "/");
            if (!TextUtils.isEmpty(K)) {
                StringBuilder p = zo8.p(k, K, "/");
                p.append(z77Var.e1());
                sb = p.toString();
            } else {
                StringBuilder l = m00.l(k, "c/");
                l.append(-z77.B0(z77Var.k));
                l.append("/");
                l.append(z77Var.e1());
                sb = l.toString();
            }
        }
        jja jjaVar = new jja(getParentActivity(), arrayList, null, ae2.V(M0), sb, false, this.resourceProvider);
        jjaVar.j2 = new jp(this, i, z77Var, (byte) 11);
        showDialog(jjaVar);
    }

    public final void w1() {
        vr1 vr1Var;
        int i;
        int i2;
        float f;
        if (this.E != null && (vr1Var = this.x) != null) {
            int currentPosition = vr1Var.getCurrentPosition();
            float positionAnimated = this.x.getPositionAnimated();
            float f2 = currentPosition;
            float abs = Math.abs(positionAnimated - f2);
            if (positionAnimated > f2) {
                i = currentPosition + 1;
            } else {
                i = currentPosition - 1;
            }
            float S1 = gl.S1(j1(currentPosition), j1(i), abs);
            float x0 = (x0() - gl.M(9.0f)) - S1;
            float A0 = A0();
            this.E.setTranslationY(gl.S1(x0, A0, this.F));
            this.x.setTranslationY((A0 - x0) * this.F);
            float S12 = gl.S1(1.0f - (S1 / gl.M(48.0f)), 1.0f, this.F);
            this.E.setAlpha(S12);
            lk3 lk3Var = this.E;
            int i3 = 4;
            if (S12 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            lk3Var.setVisibility(i2);
            this.E.setBlurredBackgroundVisibility(this.F);
            lk3 lk3Var2 = this.E;
            if (this.F > 0.0f) {
                f = gl.M(1.0f);
            } else {
                f = 0.0f;
            }
            lk3Var2.setTranslationZ(f);
            float f3 = 1.0f - this.F;
            vp7 vp7Var = this.y;
            if (vp7Var != null) {
                vp7Var.setAlpha(f3);
            }
            rqa rqaVar = this.T;
            if (rqaVar != null) {
                rqaVar.setAlpha(f3);
                rqa rqaVar2 = this.T;
                if (f3 > 0.0f) {
                    i3 = 0;
                }
                rqaVar2.setVisibility(i3);
                this.simpleActionBar.setMenuPillAlpha(f3);
            }
            u1(0);
            u1(1);
        }
    }

    public final int x0() {
        int i;
        lqa lqaVar = this.simpleActionBar;
        if (lqaVar == null) {
            return a.getCurrentActionBarHeight();
        }
        if (lqaVar.getOccupyStatusBar()) {
            i = gl.m;
        } else {
            i = 0;
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + i;
    }

    public final int y0(int i) {
        int i2;
        int i3 = this.H;
        if (F0()) {
            i2 = 60;
        } else {
            i2 = 0;
        }
        int M = gl.M(i2 + 72) + i3;
        if (i == 2) {
            return Math.max(M, this.P);
        }
        return M;
    }

    public final float z0(int i) {
        float j1 = j1(i);
        int x0 = x0() - gl.M(9.0f);
        return Math.max(x0(), ((gl.M(48.0f) + x0) - gl.M(4.0f)) - j1);
    }

    @Override
    public final void w() {
    }
}
