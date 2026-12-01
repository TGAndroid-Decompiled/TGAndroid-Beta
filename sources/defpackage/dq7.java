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
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class dq7 extends e implements km6, gr7, y6d {
    public static final cc4 j0 = new cc4(null, 0, null);
    public float E;
    public ValueAnimator F;
    public int G;
    public xv8 H;
    public o51 I;
    public Boolean J;
    public up7 K;
    public oqa L;
    public boolean M;
    public boolean N;
    public int O;
    public int P;
    public String Q;
    public jp7 R;
    public nqa S;
    public boolean T;
    public final bq7 U;
    public final HashMap V;
    public final HashMap W;
    public final xp7[] X;
    public final ac4[] Y;
    public final jp7 Z;
    public d25 a;
    public final kc4 a0;
    public final aq7[] b;
    public String b0;
    public final ArrayList c;
    public boolean c0;
    public final HashSet d;
    public final fq7[] d0;
    public final HashSet e;
    public o69 e0;
    public boolean f;
    public o69 f0;
    public final HashMap g0;
    public boolean h;
    public final int[] h0;
    public sb i0;
    public boolean n;
    public boolean r;
    public boolean s;
    public vr1 w;
    public tp7 x;
    public lk3 y;

    public dq7() {
        super(null);
        float f;
        this.b = new aq7[]{new aq7(), new aq7(), new aq7()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.Q = "";
        boolean z = fg7.e1().getBoolean("news_expanded", false);
        this.T = z;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.U = new bq7(this, f, f);
        this.V = new HashMap();
        this.W = new HashMap();
        this.X = new xp7[3];
        this.Y = new ac4[3];
        this.Z = new jp7(this, (byte) 2);
        this.a0 = new kc4(new dt3((byte) 23), new vb4(bc4.i(this.currentAccount), (byte) 0));
        this.d0 = new fq7[2];
        this.g0 = new HashMap();
        this.h0 = new int[]{-1, -1, -1};
    }

    public static String N0(int i, z77 z77Var) {
        return i + "_" + z77.B0(z77Var.k) + "_" + z77Var.e1();
    }

    public static String Q0(TLRPC.Message message) {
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

    public static void a1(aq7 aq7Var) {
        zp7 zp7Var = aq7Var.f;
        if (zp7Var != null) {
            zp7Var.g3.O(true);
        }
    }

    public static void g0(ViewGroup viewGroup, boolean z) {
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

    public static void h0(aq7 aq7Var, List list, cc4 cc4Var) {
        HashMap hashMap = aq7Var.d;
        if (cc4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(Q0(message))) {
                    hashMap.put(Q0(message), cc4Var);
                }
            }
        }
    }

    public static float w0(View view, float f) {
        int height;
        if (view instanceof mb4) {
            mb4 mb4Var = (mb4) view;
            if (f < 0.0f) {
                f = mb4Var.getProgress();
            }
            height = gl.V1(Math.max(0.0f, Math.min(1.0f, f)), mb4Var.V, mb4Var.W);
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

    @Override
    public final g25 A() {
        return getBaseSimpleGlass().f();
    }

    public final boolean A0(int i, z77 z77Var) {
        float f;
        bq7 bq7Var = (bq7) this.V.get(N0(i, z77Var));
        if (bq7Var != null) {
            f = bq7Var.b;
        } else {
            f = this.U.b;
        }
        if (f > 0.5f) {
            return true;
        }
        return false;
    }

    public final boolean B0(boolean z) {
        zp7 zp7Var;
        aq7 aq7Var;
        if (ue6.a0 == z) {
            boolean z2 = this.N;
            aq7[] aq7VarArr = this.b;
            if (z2) {
                aq7Var = aq7VarArr[2];
            } else {
                vr1 vr1Var = this.w;
                if (vr1Var != null) {
                    aq7Var = aq7VarArr[vr1Var.getCurrentPosition()];
                } else {
                    zp7Var = null;
                    if (!vo8.A(zp7Var) && zp7Var.o3) {
                        return true;
                    }
                }
            }
            zp7Var = aq7Var.f;
            return !vo8.A(zp7Var) ? false : false;
        }
        return false;
    }

    public final void C0(int i, aq7 aq7Var, cdc cdcVar, View view, Float f, Float f2) {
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
                Z0(xa4Var);
                return;
            } else if (i3 == 1) {
                wg5.U0(getParentActivity(), this, this.resourceProvider, null);
                return;
            } else {
                eq7 ad = xa4Var.getAd();
                if (ad != null) {
                    L0(ad);
                    return;
                }
                return;
            }
        }
        Object obj = cdcVar.H;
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
                fb4 fb4Var = mb4Var.y;
                if (mb4Var.S >= 1.0f && fb4Var.getVisibility() == 0 && floatValue4 >= fb4Var.getTop() && floatValue4 <= fb4Var.getBottom()) {
                    float scrollX = (floatValue3 + fb4Var.getScrollX()) - mb4.h();
                    int i6 = 0;
                    while (true) {
                        int[] iArr = mb4Var.e0;
                        if (i6 >= iArr.length) {
                            break;
                        }
                        if (scrollX >= iArr[i6] && scrollX <= i2 + mb4Var.f0[i6]) {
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
                        ec4Var = p0(i, message, "open_media", f5);
                    } else {
                        ec4Var = null;
                    }
                    PhotoViewer.r0().T1(null, this, null);
                    if (PhotoViewer.r0().n1(arrayList, i5, z77.B0(((z77) arrayList.get(0)).k), 0L, 0L, new sp7(this, i, message)) && ec4Var != null) {
                        i0(ec4Var, true, null);
                        return;
                    }
                    return;
                }
                return;
            } else if (mb4Var != null && mb4Var.S > 0.5f && mb4Var.M && mb4Var.b0 > mb4Var.c0 && mb4Var.T < 1.0f) {
                String N0 = N0(i, z77Var);
                HashMap hashMap = this.W;
                bq7 bq7Var = (bq7) hashMap.get(N0);
                if (bq7Var == null || bq7Var.b < 1.0f) {
                    R0(p0(i, z77Var, "expand", null));
                }
                if (bq7Var == null) {
                    bq7Var = new bq7(this, 0.0f, 0.0f);
                    hashMap.put(N0, bq7Var);
                }
                bq7Var.a(1.0f);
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
                    this.a0.b();
                    P0(ov1Var, i, z77Var);
                    presentFragment(ov1Var);
                    return;
                }
                return;
            }
        }
        int i7 = cdcVar.d;
        if (i7 == -1) {
            I0(i, aq7Var.q);
        } else if (i7 == -2) {
            H0();
        }
    }

    public final java.lang.Boolean D0(final int r24, defpackage.cdc r25, android.view.View r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dq7.D0(int, cdc, android.view.View):java.lang.Boolean");
    }

    public final void E0() {
        wg5.U0(getParentActivity(), this, this.resourceProvider, null);
    }

    public final void F0(hx5 hx5Var, eq7 eq7Var) {
        hx5Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = eq7Var.b;
            p31 b0 = p31.b0(this);
            vsb vsbVar = this.resourceProvider;
            jp7 jp7Var = new jp7(this, (byte) 5);
            pp7 pp7Var = new pp7(this, eq7Var, (byte) 3);
            int i2 = fg9.r1;
            if (parentActivity == null) {
                return;
            }
            TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
            byte[] bArr = tL_sponsoredMessage.random_id;
            tL_messages_reportSponsoredMessage.random_id = bArr;
            tL_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_reportSponsoredMessage, new f45(parentActivity, vsbVar, 0L, bArr, pp7Var, b0, jp7Var, i));
        }
    }

    public final void G0() {
        this.glassEngine.g();
    }

    public final void H0() {
        if (!this.n && !this.h) {
            this.n = true;
            this.r = false;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new TL_feed.TL_feed_getInterestCategories(), new kp7(this, (byte) 0)), this.classGuid);
        }
    }

    public final void I0(int i, boolean z) {
        TL_feed.TL_feed_getForYou tL_feed_getForYou;
        TL_feed.FeedPosition feedPosition;
        tb4 tb4Var;
        aq7 aq7Var = this.b[i];
        if (!this.h) {
            if (aq7Var.k) {
                aq7Var.o |= z;
            } else if (z || !aq7Var.m) {
                if (i == 2) {
                    if (!TextUtils.isEmpty(this.Q)) {
                        if (!z && (this.R != null || !aq7Var.l)) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                String str = this.Q;
                aq7Var.p = z;
                aq7Var.q = z;
                if (z && (tb4Var = aq7Var.h) != null) {
                    tb4Var.setRefreshing(true);
                }
                aq7Var.k = true;
                aq7Var.n = false;
                a1(aq7Var);
                if (z) {
                    S0(i);
                }
                if (i != 0 && i != 2) {
                    TL_feed.TL_feed_getFeed tL_feed_getFeed = new TL_feed.TL_feed_getFeed();
                    tL_feed_getFeed.limit = 30;
                    if (z) {
                        feedPosition = null;
                    } else {
                        feedPosition = aq7Var.r;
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
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getForYou, new be7(this, aq7Var, i, str, z)), this.classGuid);
            }
        }
    }

    public final void J0(aq7 aq7Var) {
        zp7 zp7Var;
        int i;
        int i2;
        int i3;
        if (!this.h && (zp7Var = aq7Var.f) != null) {
            int K0 = zp7Var.f3.K0();
            int M0 = aq7Var.f.f3.M0();
            if (K0 >= 0) {
                TLRPC.Message message = null;
                while (K0 <= M0) {
                    cdc G = aq7Var.f.g3.G(K0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof z77) {
                            TLRPC.Message message2 = ((z77) obj).k;
                            if (message == null || (i2 = message2.date) > (i3 = message.date) || (i2 == i3 && message2.id > message.id)) {
                                message = message2;
                            }
                        }
                    }
                    K0++;
                }
                if (message != null) {
                    TL_feed.FeedPosition feedPosition = new TL_feed.FeedPosition();
                    int i4 = message.date;
                    feedPosition.date = i4;
                    feedPosition.peer = message.peer_id;
                    int i5 = message.id;
                    feedPosition.id = i5;
                    TL_feed.FeedPosition feedPosition2 = aq7Var.s;
                    if (feedPosition2 != null && i4 <= (i = feedPosition2.date) && (i4 != i || i5 <= feedPosition2.id)) {
                        return;
                    }
                    aq7Var.s = feedPosition;
                    lp7 lp7Var = aq7Var.t;
                    if (lp7Var != null) {
                        gl.r(lp7Var);
                    }
                    lp7 lp7Var2 = new lp7(this, aq7Var, (byte) 1);
                    aq7Var.t = lp7Var2;
                    gl.e3(lp7Var2, 500L);
                }
            }
        }
    }

    public final void K0() {
        View m;
        float w0;
        int i = 0;
        while (true) {
            aq7[] aq7VarArr = this.b;
            if (i < aq7VarArr.length) {
                zp7 zp7Var = aq7VarArr[i].f;
                if (zp7Var != null) {
                    for (int i2 = 0; i2 < zp7Var.getChildCount(); i2++) {
                        View childAt = zp7Var.getChildAt(i2);
                        if (childAt instanceof mb4) {
                            ((mb4) childAt).r();
                        } else if (childAt instanceof xa4) {
                            ((xa4) childAt).p();
                        }
                    }
                    xp7 xp7Var = this.X[i];
                    zp7 zp7Var2 = aq7VarArr[i].f;
                    if (xp7Var != null && zp7Var2 != null && (m = zp7Var2.f3.m(xp7Var.e)) != null) {
                        if (!xp7Var.d) {
                            xp7Var.b = Math.round(w0) - ((xp7Var.f + xp7Var.g) - (w0(m, this.U.b) / 2.0f));
                            xp7Var.d = true;
                        }
                        float w02 = ((xp7Var.f + xp7Var.g) - (w0(m, -1.0f) / 2.0f)) + xp7Var.b;
                        xp7Var.a = w02;
                        xp7Var.c = true;
                        zp7Var2.f3.g1(xp7Var.e, Math.round(w02));
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void L0(eq7 eq7Var) {
        fq7 fq7Var;
        if (!TextUtils.isEmpty(eq7Var.f) && getParentActivity() != null) {
            fq7[] fq7VarArr = this.d0;
            int length = fq7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    fq7Var = fq7VarArr[i];
                    if (fq7Var != null && (fq7Var.d.contains(eq7Var) || fq7Var.c.contains(eq7Var))) {
                        break;
                    }
                    i++;
                } else {
                    fq7Var = null;
                    break;
                }
            }
            if (fq7Var != null) {
                TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
                tL_messages_clickSponsoredMessage.random_id = eq7Var.b.random_id;
                tL_messages_clickSponsoredMessage.media = false;
                ConnectionsManager.getInstance(fq7Var.a).sendRequest(tL_messages_clickSponsoredMessage, null);
            }
            y01.t(getParentActivity(), Uri.parse(eq7Var.f), true, false, false, null, null, false, getMessagesController().l4.J2.f, false, false);
        }
    }

    public final void M0(int i) {
        zp7 zp7Var;
        int height;
        Iterator it;
        float size;
        eq7 eq7Var;
        int i2;
        eq7 eq7Var2;
        int indexOf;
        int i3;
        int i4;
        View view;
        Integer num;
        float f;
        fq7 e0 = e0(i);
        aq7 aq7Var = this.b[i];
        if (e0 != null) {
            ArrayList arrayList = e0.d;
            ArrayList arrayList2 = e0.c;
            if (!this.h) {
                zp7 zp7Var2 = aq7Var.f;
                HashMap hashMap = aq7Var.u;
                if (zp7Var2 != null && aq7Var.l) {
                    if ((!aq7Var.k || !aq7Var.p) && !aq7Var.n && !z0() && (height = (zp7Var = aq7Var.f).getHeight()) > 0) {
                        HashMap hashMap2 = new HashMap();
                        for (int i5 = 0; i5 < zp7Var.getChildCount(); i5++) {
                            View childAt = zp7Var.getChildAt(i5);
                            if (childAt instanceof mb4) {
                                mb4 mb4Var = (mb4) childAt;
                                if (mb4Var.getMessage() != null) {
                                    String Q0 = Q0(mb4Var.getMessage().k);
                                    hashMap2.put(Q0, childAt);
                                    hashMap.put(Q0, Integer.valueOf(childAt.getHeight()));
                                }
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = aq7Var.a;
                        int size2 = arrayList4.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            Object obj = arrayList4.get(i6);
                            i6++;
                            if (obj instanceof z77) {
                                arrayList3.add(Q0(((z77) obj).k));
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
                                eq7Var = null;
                                if (arrayList2.isEmpty()) {
                                    break;
                                }
                                if (arrayList.isEmpty()) {
                                    eq7Var2 = null;
                                } else {
                                    eq7Var2 = (eq7) m00.g(i7, arrayList);
                                }
                                if (eq7Var2 == null) {
                                    indexOf = -1;
                                } else {
                                    indexOf = arrayList3.indexOf(eq7Var2.i);
                                }
                                if (eq7Var2 != null) {
                                    if (indexOf < 0) {
                                        break;
                                    }
                                    i2 = i7;
                                    i3 = e0.f;
                                } else {
                                    i2 = i7;
                                    i3 = e0.e;
                                }
                                int i10 = i3 + indexOf;
                                int size4 = (eq7Var2 != null && aq7Var.m) ? arrayList3.size() - 1 : arrayList3.size();
                                int i11 = indexOf + 1;
                                float f3 = 0.0f;
                                while (i11 < size4) {
                                    View view2 = (View) hashMap2.get(arrayList3.get(i11));
                                    if (view2 == null && i11 > i8) {
                                        i4 = i2;
                                    } else {
                                        i4 = 0;
                                    }
                                    if (i4 != 0 && eq7Var2 != null) {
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
                                    if (i11 >= i10 && (eq7Var2 == null || f3 >= (height << 1))) {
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
                                if (i11 < 0 && eq7Var2 == null && aq7Var.m) {
                                    i11 = Math.min(i10, arrayList3.size() - 1);
                                }
                                if (i11 < 0) {
                                    break;
                                }
                                eq7 eq7Var3 = (eq7) arrayList2.remove(0);
                                eq7Var3.i = (String) arrayList3.get(i11);
                                arrayList.add(eq7Var3);
                                i7 = i2;
                                i9 = i7;
                            }
                            i2 = i7;
                            if (i9 != 0) {
                                a1(aq7Var);
                            }
                            if (!arrayList.isEmpty()) {
                                eq7Var = (eq7) m00.g(i2, arrayList);
                            }
                            eq7 eq7Var4 = eq7Var;
                            if (arrayList2.isEmpty()) {
                                if (eq7Var4 == null || (arrayList3.indexOf(eq7Var4.i) <= i8 && !aq7Var.m)) {
                                    S0(i);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void O0(int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dq7.O0(int):void");
    }

    @Override
    public final void P() {
        int i = this.P;
        if (this.O == i) {
            return;
        }
        this.O = i;
        b1(false);
    }

    public final void P0(ov1 ov1Var, int i, z77 z77Var) {
        ec4 p0 = p0(i, z77Var, "open_post", null);
        cc4 cc4Var = p0.f;
        if (cc4Var != null) {
            ov1Var.Cb = new fz0(cc4Var, new int[]{p0.d}, z77Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        ov1Var.Db = p0;
    }

    @Override
    public final View R() {
        return this.fragmentView;
    }

    public final void R0(ec4 ec4Var) {
        this.a0.b();
        String i = bc4.i(this.currentAccount);
        if (i != null) {
            bc4.e.postRunnable(new ub4(i, ec4Var, (byte) 0));
        }
    }

    public final void S0(int i) {
        fq7 e0 = e0(i);
        if (e0 != null && !this.h) {
            int i2 = this.classGuid;
            hp7 hp7Var = new hp7(this, i, (byte) 0);
            if (!e0.g && !e0.h && e0.c.isEmpty()) {
                e0.g = true;
                TL_feed.TL_feed_getSponsoredMessages tL_feed_getSponsoredMessages = new TL_feed.TL_feed_getSponsoredMessages();
                tL_feed_getSponsoredMessages.for_you = e0.b;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(e0.a);
                int sendRequestTyped = connectionsManager.sendRequestTyped(tL_feed_getSponsoredMessages, new hc((byte) 0), new td7(e0, hp7Var, (byte) 3));
                if (i2 != 0) {
                    connectionsManager.bindRequestToGuid(sendRequestTyped, i2);
                }
            }
        }
    }

    public final void T0() {
        if (!this.f) {
            HashSet hashSet = this.d;
            if (!hashSet.isEmpty() && !hashSet.equals(this.e)) {
                this.f = true;
                b1(true);
                TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = new TL_feed.TL_feed_setInterestCategories();
                tL_feed_setInterestCategories.category_ids.addAll(hashSet);
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_setInterestCategories, new ap7(this, tL_feed_setInterestCategories, (byte) 1)), this.classGuid);
            }
        }
    }

    public final void U0(String str) {
        boolean z;
        if (!str.equals(this.Q)) {
            this.Q = str;
            aq7[] aq7VarArr = this.b;
            aq7 aq7Var = aq7VarArr[2];
            jp7 jp7Var = this.R;
            if (jp7Var != null) {
                gl.r(jp7Var);
            }
            this.R = null;
            aq7Var.a.clear();
            aq7Var.b.clear();
            aq7Var.c.clear();
            aq7Var.d.clear();
            j0(2);
            aq7Var.e.clear();
            aq7Var.i = null;
            aq7Var.l = false;
            aq7Var.n = false;
            aq7Var.m = false;
            aq7Var.o = false;
            a1(aq7Var);
            if (this.M && !TextUtils.isEmpty(this.Q)) {
                z = true;
            } else {
                z = false;
            }
            if (this.N != z) {
                this.N = z;
                zp7 zp7Var = aq7VarArr[2].f;
                g0(this.w, !z);
                g0(zp7Var, z);
                if (z) {
                    zp7Var.z0(0);
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
                duration.addUpdateListener(new ip7(this, (byte) 1));
                duration.start();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            jp7 jp7Var2 = new jp7(this, (byte) 0);
            this.R = jp7Var2;
            gl.e3(jp7Var2, 500L);
        }
    }

    public final float V0(int i) {
        zp7 zp7Var;
        View m;
        int M = gl.M(48.0f);
        if (i >= 0 && i < 2 && (zp7Var = this.b[i].f) != null && zp7Var.getChildCount() != 0) {
            if (zp7Var.f3.K0() > 0 || (m = zp7Var.f3.m(0)) == null) {
                return M;
            }
            return Math.max(0, Math.min(M, zp7Var.getPaddingTop() - m.getTop()));
        }
        return 0.0f;
    }

    @Override
    public final boolean W(MotionEvent motionEvent, boolean z) {
        if (!B0(z)) {
            if (!this.N) {
                vr1 vr1Var = this.w;
                if (vr1Var != null && !vr1Var.q()) {
                    int[] iArr = new int[2];
                    this.simpleActionBar.getLocationOnScreen(iArr);
                    if (motionEvent.getRawY() >= this.simpleActionBar.getHeight() + iArr[1] && !z && this.w.getCurrentPosition() > 0) {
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

    public final void W0(int i, z77 z77Var, boolean z) {
        String str;
        if (z) {
            str = "feed.likePost";
        } else {
            str = "feed.dislikePost";
        }
        R0(p0(i, z77Var, str, null));
        if (z) {
            et2.u(null, 2131747982, p31.b0(this), 2131624109, 36);
            return;
        }
        gl.e3(new yg7(this, this.b[i], z77Var, (byte) 10), 420L);
        et2.u(null, 2131747977, p31.b0(this), 2131624108, 36);
    }

    public final void X0(boolean z) {
        if (getParentLayout() != null) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof lm6) {
                    ((lm6) eVar).F.a(z, true);
                }
            }
        }
    }

    public final void Y0(boolean z) {
        float f;
        if (this.M == z) {
            return;
        }
        this.M = z;
        if (!z) {
            U0("");
        }
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.E;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new ip7(this, (byte) 0));
        this.F.setDuration(350L);
        this.F.setInterpolator(q53.h);
        this.F.start();
    }

    public final void Z0(xa4 xa4Var) {
        int i;
        boolean z;
        final eq7 ad = xa4Var.getAd();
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
                        public final dq7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            eq7 eq7Var = ad;
                            hx5 hx5Var = L;
                            dq7 dq7Var = this.b;
                            switch (b) {
                                case 0:
                                    hx5Var.v();
                                    dq7Var.L0(eq7Var);
                                    return;
                                default:
                                    dq7Var.F0(hx5Var, eq7Var);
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
                    M.b(2131232096, str3, new pp7(this, ad, (byte) 0), false);
                }
                String str4 = ad.h;
                if (str4 != null) {
                    M.b(2131232193, str4, new pp7(this, ad, (byte) 1), false);
                }
                L.b(2131232096, ue6.M0(2131744897, null), new m10(L, M, (byte) 6), false);
                L.k();
                L.b(2131232111, ue6.M0(2131751724, null), new pp7(this, ad, (byte) 2), false);
                L.b(2131232193, ue6.M0(2131754939, null), new jp7(this, (byte) 3), false);
                if (tL_sponsoredMessage.can_report) {
                    L.b(2131232076, ue6.M0(2131745949, null), new Runnable(this) {
                        public final dq7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            eq7 eq7Var = ad;
                            hx5 hx5Var = L;
                            dq7 dq7Var = this.b;
                            switch (b) {
                                case 0:
                                    hx5Var.v();
                                    dq7Var.L0(eq7Var);
                                    return;
                                default:
                                    dq7Var.F0(hx5Var, eq7Var);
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
                int s0 = s0() + iArr[1];
                int M4 = gl.M(72.0f) + ((this.fragmentView.getRootView().getHeight() - iArr[1]) - this.fragmentView.getHeight()) + this.G;
                int width = xa4Var.getWidth();
                float f = width;
                float x = rw6.x((((this.fragmentView.getRootView().getHeight() - s0) - M4) - M3) - gl.M(16.0f), xa4Var.getHeight(), (width - gl.M(16.0f)) / f, 0.3f);
                float M5 = gl.M(22.0f) / x;
                v0();
                L.Z(new yp7(M5, x, getThemedColor(zsb.d6)));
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
                L.U = s0;
                L.V = M4;
                L.h0 = true;
                L.a0 = true;
                L.R = (byte) 3;
                L.d0(((1.0f - x) * f) / 2.0f, 0.0f);
                L.c0();
            }
        }
    }

    public final void b1(boolean z) {
        int t0;
        float f;
        float f2;
        int i;
        HashSet hashSet;
        boolean y0 = y0();
        if (this.H != null) {
            Boolean bool = this.J;
            if (bool == null || bool.booleanValue() != y0) {
                this.J = Boolean.valueOf(y0);
                this.H.animate().cancel();
                xv8 xv8Var = this.H;
                float f3 = 0.0f;
                float f4 = 1.0f;
                if (z) {
                    if (y0) {
                        if (xv8Var.getVisibility() != 0) {
                            this.H.setAlpha(0.0f);
                            this.H.setScaleX(0.7f);
                            this.H.setScaleY(0.7f);
                            this.H.setTranslationY(gl.M(10.0f));
                        }
                        this.H.setVisibility(0);
                        this.H.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(q53.h).withEndAction(null).start();
                    } else {
                        xv8Var.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(gl.M(10.0f)).setDuration(320L).setInterpolator(q53.h).withEndAction(new jp7(this, (byte) 4)).start();
                    }
                } else {
                    if (y0) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    xv8Var.setAlpha(f);
                    xv8 xv8Var2 = this.H;
                    if (y0) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.7f;
                    }
                    xv8Var2.setScaleX(f2);
                    xv8 xv8Var3 = this.H;
                    if (!y0) {
                        f4 = 0.7f;
                    }
                    xv8Var3.setScaleY(f4);
                    xv8 xv8Var4 = this.H;
                    if (!y0) {
                        f3 = gl.M(10.0f);
                    }
                    xv8Var4.setTranslationY(f3);
                    xv8 xv8Var5 = this.H;
                    if (y0) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    xv8Var5.setVisibility(i);
                }
            }
            this.H.setEnabled(!this.f);
            this.I.setLoading(this.f);
            this.I.c(this.d.size(), z);
            this.H.setContentDescription(ue6.M0(2131747975, null) + ", " + hashSet.size());
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.H.getLayoutParams();
            layoutParams.bottomMargin = gl.M(72.0f) + this.G;
            this.H.setLayoutParams(layoutParams);
        }
        int i2 = 0;
        while (true) {
            aq7[] aq7VarArr = this.b;
            if (i2 < aq7VarArr.length) {
                aq7 aq7Var = aq7VarArr[i2];
                if (aq7Var.f != null && aq7Var.f.getPaddingBottom() != (t0 = t0(i2))) {
                    zp7 zp7Var = aq7Var.f;
                    zp7Var.setPadding(0, zp7Var.getPaddingTop(), 0, t0);
                    ViewGroup viewGroup = aq7Var.i;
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

    public final void c1(boolean z) {
        int i;
        o69 o69Var;
        oqa oqaVar = this.L;
        if (oqaVar != null) {
            if (this.T) {
                i = 2131747988;
            } else {
                i = 2131747985;
            }
            oqaVar.setContentDescription(ue6.M0(i, null));
            r69 iconView = this.L.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.e0 == null) {
                o69 o69Var2 = new o69(2131624090, gl.M(24.0f), gl.M(24.0f));
                o69Var2.M(iconView);
                o69Var2.E(true);
                o69Var2.h = true;
                o69Var2.F(0);
                this.e0 = o69Var2;
                o69 o69Var3 = new o69(2131624087, gl.M(24.0f), gl.M(24.0f));
                o69Var3.M(iconView);
                o69Var3.E(true);
                o69Var3.h = true;
                o69Var3.F(0);
                this.f0 = o69Var3;
            }
            if (this.T) {
                o69Var = this.f0;
            } else {
                o69Var = this.e0;
            }
            if (z && (Build.VERSION.SDK_INT < 26 || ValueAnimator.areAnimatorsEnabled())) {
                this.e0.H(0);
                this.f0.H(0);
                iconView.setImageDrawable(o69Var);
                o69Var.start();
                return;
            }
            o69Var.stop();
            o69Var.I(o69Var.e[0] - 1, false, false);
            iconView.setImageDrawable(o69Var);
        }
    }

    @Override
    public final boolean clipsScrimUnderOccluders() {
        return true;
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.N = false;
        this.M = false;
        this.Q = "";
        this.simpleActionBar.setActionBarMenuOnItemClick(new dv5(this, (byte) 11));
        nqa F = this.simpleActionBar.F();
        this.S = F;
        if (this.T) {
            i = 2131232455;
        } else {
            i = 2131232456;
        }
        this.L = F.a(1, i);
        c1(false);
        FrameLayout f56Var = new f56((byte) 5, context, this);
        gp6 gp6Var = new gp6(this, (byte) 18);
        WeakHashMap weakHashMap = imc.a;
        amc.i(f56Var, gp6Var);
        int i2 = zsb.d6;
        xtb.h(i2, getResourceProvider(), f56Var);
        this.fragmentView = f56Var;
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        vr1 vr1Var = new vr1((byte) 4, context, this);
        this.w = vr1Var;
        vr1Var.setAllowDisallowInterceptTouch(false);
        this.w.setAdapter(new mn0((byte) 3, context, this));
        f56Var.addView(this.w, rxe.e(-1, -1, 119));
        aq7[] aq7VarArr = this.b;
        aq7VarArr[2].f = o0(context, 2);
        aq7VarArr[2].f.setAlpha(0.0f);
        aq7VarArr[2].f.setVisibility(8);
        f56Var.addView(aq7VarArr[2].f, rxe.c(-1.0f, -1));
        pg0 baseSimpleGlass = getBaseSimpleGlass();
        vr1 vr1Var2 = this.w;
        hqa hqaVar = this.simpleActionBar;
        vsb vsbVar = this.resourceProvider;
        baseSimpleGlass.m = f56Var;
        baseSimpleGlass.n = vr1Var2;
        baseSimpleGlass.a.c(vr1Var2);
        baseSimpleGlass.l(f56Var, hqaVar, vsbVar);
        this.simpleActionBar.setButtonsGlassColorProvider(ezd.n(this.resourceProvider));
        getBaseSimpleGlass().o = new og0(this, f56Var, (byte) 7);
        getBaseSimpleGlass().n = null;
        up7 up7Var = new up7(this, context);
        this.K = up7Var;
        up7Var.setImportantForAccessibility(2);
        f56Var.addView(this.K, f56Var.indexOfChild(this.simpleActionBar), rxe.e(-1, 0, 48));
        lk3 lk3Var = new lk3(context, this.resourceProvider, (byte) 1);
        lk3Var.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        lk3Var.setPivotX(0.0f);
        lk3Var.setPivotY(0.0f);
        String M0 = ue6.M0(2131745556, null);
        l7 l7Var = lk3Var.r;
        l7Var.setHint(M0);
        l7Var.setContentDescription(ue6.M0(2131745556, null));
        ul0 c = getBaseSimpleGlass().c.c(lk3Var, null, false);
        c.q(ezd.n(this.resourceProvider));
        lk3Var.setupBlurredBackground(c);
        lk3Var.setBlurredBackgroundVisibility(0.0f);
        l7Var.setOnFocusChangeListener(new ft0(this, (byte) 15));
        lk3Var.setCloseButtonOnClickListener(new jp7(this, (byte) 6));
        lk3Var.setCloseButtonHideDuration(80L);
        l7Var.addTextChangedListener(new uk6(this, (byte) 3));
        this.y = lk3Var;
        f56Var.addView(lk3Var, f56Var.indexOfChild(this.K), rxe.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        ?? fi4Var = new fi4(context, this.resourceProvider);
        ul0 c2 = getBaseSimpleGlass().c.c(fi4Var, null, false);
        c2.q(ezd.r(this.resourceProvider));
        c2.s(gl.M(18.0f));
        c2.r(gl.M(6.666f));
        fi4Var.setBlurredBackground(c2);
        fi4Var.setPadding(0, gl.M(7.0f), 0, gl.M(7.0f));
        fi4Var.setDelegate(new li4(this, (byte) 19));
        fi4Var.a(0, 0, ue6.M0(2131747984, null));
        fi4Var.a(1, 1, ue6.M0(2131754355, null));
        fi4Var.G.setItemAnimator(null);
        fi4Var.J.f();
        fi4Var.j(1.0f, 0);
        this.x = fi4Var;
        this.simpleActionBar.addView((View) fi4Var, rxe.e(-2, -2, 1));
        d25 d25Var = new d25();
        this.a = d25Var;
        d25Var.a(getThemedColor(i2));
        wl0 wl0Var = new wl0(d25Var, d25Var, d25Var);
        xv8 xv8Var = new xv8(context);
        this.H = xv8Var;
        ul0 c3 = wl0Var.c(xv8Var, new nl0(i2, this.resourceProvider), false);
        c3.r(gl.M(8.0f));
        c3.s(gl.M(22.0f));
        this.H.setBackground(c3);
        c4f.b(this.H, 0.02f, 1.2f);
        o51 o51Var = new o51(this.resourceProvider, context, true);
        this.I = o51Var;
        o51Var.setUseWrapContent(true);
        this.I.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        this.I.setRoundRadius(19);
        this.I.i(ue6.M0(2131747975, null), false, true);
        this.I.setShowZero(true);
        this.I.setStateListAnimator(null);
        this.H.addView(this.I, rxe.e(-2, -1, 17));
        this.H.setOnClickListener(new rp7(this, (byte) 1));
        f56Var.addView(this.H, rxe.e(-2, 60, 81));
        b1(false);
        H0();
        setBulletinDelegate(new fy(this, (byte) 13));
        return f56Var;
    }

    public final void d1(int i) {
        aq7 aq7Var;
        int e1;
        String str;
        aq7 aq7Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        zp7 zp7Var = aq7Var2.f;
        int i2 = 0;
        while (zp7Var != null && i2 < zp7Var.getChildCount()) {
            View childAt = zp7Var.getChildAt(i2);
            if (childAt instanceof mb4) {
                mb4 mb4Var = (mb4) childAt;
                if (mb4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    z77 message = mb4Var.getMessage();
                    float y = childAt.getY() + zp7Var.getTranslationY();
                    cc4 cc4Var = (cc4) aq7Var2.d.get(Q0(message.k));
                    long B0 = z77.B0(message.k);
                    Integer num = (Integer) aq7Var2.e.get(Q0(message.k));
                    if (num != null) {
                        e1 = num.intValue();
                    } else {
                        e1 = message.e1();
                    }
                    int i3 = e1;
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = zp7Var.getPaddingTop();
                    aq7Var = aq7Var2;
                    float height2 = zp7Var.getHeight() - Math.max(zp7Var.getPaddingBottom(), this.O);
                    if (cc4Var == null) {
                        cc4Var = j0;
                    }
                    z77 message2 = mb4Var.getMessage();
                    if (!A0(i, message2)) {
                        str = "card";
                    } else {
                        bq7 bq7Var = (bq7) this.W.get(N0(i, message2));
                        if (mb4Var.M && mb4Var.b0 > mb4Var.c0 && (bq7Var == null || bq7Var.b < 1.0f)) {
                            str = "cut";
                        } else {
                            str = "whole";
                        }
                    }
                    dc4 a = vqe.a(B0, i3, j, y, height, paddingTop, height2, new cc4(cc4Var.a, cc4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    aq7Var2 = aq7Var;
                }
            }
            aq7Var = aq7Var2;
            i2++;
            aq7Var2 = aq7Var;
        }
        this.Y[i].a.d(arrayList);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z = true;
        if (i == kr7.Q) {
            I0(1, true);
        } else if (i == 1) {
            long longValue = ((Long) objArr[0]).longValue();
            if (!((Boolean) objArr[2]).booleanValue() && ((Integer) objArr[3]).intValue() == 0 && longValue < 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-longValue));
                if (ae2.V(M0) && !ae2.r0(M0)) {
                    aq7 aq7Var = this.b[1];
                    if (aq7Var.l) {
                        if (!aq7Var.k || !aq7Var.p) {
                            ArrayList arrayList = (ArrayList) objArr[1];
                            zp7 zp7Var = aq7Var.f;
                            if (zp7Var == null || zp7Var.canScrollVertically(-1)) {
                                z = false;
                            }
                            int size = arrayList.size();
                            int i3 = 0;
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj = arrayList.get(i4);
                                i4++;
                                TLRPC.Message message = ((z77) obj).k;
                                if (message != null && message.id > 0 && !(message instanceof TLRPC.TL_messageService) && f0(aq7Var, message, 0)) {
                                    i3++;
                                }
                            }
                            if (i3 > 0) {
                                a1(aq7Var);
                                if (z) {
                                    aq7Var.f.z0(0);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final fq7 e0(int i) {
        boolean z;
        if (i >= 0) {
            fq7[] fq7VarArr = this.d0;
            if (i < fq7VarArr.length) {
                if (fq7VarArr[i] == null) {
                    int i2 = this.currentAccount;
                    if (i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    fq7VarArr[i] = new fq7(i2, z);
                }
                return fq7VarArr[i];
            }
            return null;
        }
        return null;
    }

    public final void e1() {
        vr1 vr1Var;
        int i;
        int i2;
        float f;
        if (this.y != null && (vr1Var = this.w) != null) {
            int currentPosition = vr1Var.getCurrentPosition();
            float positionAnimated = this.w.getPositionAnimated();
            float f2 = currentPosition;
            float abs = Math.abs(positionAnimated - f2);
            if (positionAnimated > f2) {
                i = currentPosition + 1;
            } else {
                i = currentPosition - 1;
            }
            float S1 = gl.S1(V0(currentPosition), V0(i), abs);
            float s0 = (s0() - gl.M(9.0f)) - S1;
            float u0 = u0();
            this.y.setTranslationY(gl.S1(s0, u0, this.E));
            this.w.setTranslationY((u0 - s0) * this.E);
            float S12 = gl.S1(1.0f - (S1 / gl.M(48.0f)), 1.0f, this.E);
            this.y.setAlpha(S12);
            lk3 lk3Var = this.y;
            int i3 = 4;
            if (S12 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            lk3Var.setVisibility(i2);
            this.y.setBlurredBackgroundVisibility(this.E);
            lk3 lk3Var2 = this.y;
            if (this.E > 0.0f) {
                f = gl.M(1.0f);
            } else {
                f = 0.0f;
            }
            lk3Var2.setTranslationZ(f);
            float f3 = 1.0f - this.E;
            tp7 tp7Var = this.x;
            if (tp7Var != null) {
                tp7Var.setAlpha(f3);
            }
            nqa nqaVar = this.S;
            if (nqaVar != null) {
                nqaVar.setAlpha(f3);
                nqa nqaVar2 = this.S;
                if (f3 > 0.0f) {
                    i3 = 0;
                }
                nqaVar2.setVisibility(i3);
                this.simpleActionBar.setMenuPillAlpha(f3);
            }
        }
    }

    public final boolean f0(aq7 aq7Var, TLRPC.Message message, int i) {
        int i2 = 0;
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = z77.B0(message) + ":" + message.id;
            HashSet hashSet = aq7Var.b;
            ArrayList arrayList = aq7Var.a;
            if (hashSet.add(str)) {
                z77 z77Var = new z77(this.currentAccount, message, false, false);
                if (aq7Var == this.b[2]) {
                    z77Var.J5(this.Q, true);
                }
                HashMap hashMap = aq7Var.e;
                String Q0 = Q0(message);
                int i3 = message.id;
                Integer num = (Integer) hashMap.get(Q0);
                if (num == null || i3 < num.intValue()) {
                    hashMap.put(Q0, Integer.valueOf(i3));
                }
                if (message.grouped_id != 0) {
                    long B0 = z77.B0(z77Var.k);
                    long j = z77Var.k.grouped_id;
                    while (true) {
                        IdentityHashMap identityHashMap = aq7Var.c;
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

    public final void i0(ec4 ec4Var, boolean z, String str) {
        boolean z2;
        if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a0.a(ec4Var, z, z2);
        bc4.c(this.currentAccount, ec4Var, str);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final g25 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j0(int i) {
        this.h0[i] = -1;
        aq7 aq7Var = this.b[i];
        Iterator it = this.g0.entrySet().iterator();
        while (it.hasNext()) {
            cq7 cq7Var = (cq7) ((Map.Entry) it.next()).getValue();
            if (cq7Var.c == i) {
                ArrayList arrayList = aq7Var.a;
                z77 z77Var = cq7Var.a;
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
                    getFileLoader().f(cq7Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void k0() {
        lk3 lk3Var = this.y;
        if (lk3Var != null && this.M) {
            lk3Var.post(new ja7(lk3Var, (byte) 11));
            this.y.r.getText().clear();
            gl.u1(this.y.r);
            this.y.r.clearFocus();
            this.y.setCloseButtonVisible(false);
            Y0(false);
        }
    }

    public final void l0(String str) {
        if (gl.g(str)) {
            p31.b0(this).i(ue6.M0(2131743839, null)).j();
        }
    }

    public final FrameLayout m0(Context context, int i) {
        int i2;
        int i3;
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(gl.M(24.0f), gl.M(24.0f), gl.M(24.0f), gl.M(24.0f));
        frameLayout.addView(linearLayout, rxe.e(-1, -2, 17));
        ne0 ne0Var = new ne0(context);
        linearLayout.addView(ne0Var, rxe.r(130, 130, 1));
        nv6.d0(this.currentAccount).f2(ne0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        if (i == 1) {
            i2 = 2131747990;
        } else if (i == 2) {
            i2 = 2131747991;
        } else {
            i2 = 2131747992;
        }
        textView.setText(ue6.M0(i2, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(gl.o());
        xtb.X(textView, zsb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView m = vo8.m(linearLayout, textView, rxe.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        if (i == 1) {
            i3 = 2131747993;
        } else if (i == 2) {
            i3 = 2131747994;
        } else {
            i3 = 2131747995;
        }
        m.setText(ue6.M0(i3, null));
        m.setTextSize(14.0f);
        xtb.X(m, zsb.y6, getResourceProvider());
        m.setGravity(17);
        linearLayout.addView(m, rxe.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final uh2 n0(Context context) {
        ?? imageView = new ImageView(context);
        imageView.f(2131624317, 130, 130, null);
        imageView.d();
        TextView textView = new TextView(context);
        textView.setText(ue6.M0(2131745520, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(gl.o());
        xtb.X(textView, zsb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(ue6.M0(2131745527, null));
        textView2.setTextSize(14.0f);
        xtb.X(textView2, zsb.y6, getResourceProvider());
        textView2.setGravity(17);
        uh2 uh2Var = new uh2(context, textView, textView2, imageView);
        uh2Var.setOrientation(1);
        uh2Var.setGravity(17);
        uh2Var.setPadding(gl.M(24.0f), gl.M(12.0f), gl.M(24.0f), gl.M(12.0f));
        uh2Var.addView((View) imageView, rxe.t(130, 130, 1, 0, 0, 0, 16));
        uh2Var.addView(textView, rxe.o(-1, -2));
        uh2Var.addView(textView2, rxe.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return uh2Var;
    }

    @Override
    public final void o(b8d b8dVar) {
        int i = b8dVar.a.f(8).d;
        if (this.O == i) {
            return;
        }
        this.O = i;
        b1(false);
    }

    public final zp7 o0(Context context, int i) {
        aq7 aq7Var = this.b[i];
        zp7 zp7Var = new zp7(this, context, i, new f(this, i, aq7Var, context, (byte) 7), new af(this, i, aq7Var, (byte) 10), new vg(this, i, (byte) 16));
        zp7Var.setClipToPadding(false);
        zp7Var.setPadding(0, s0(), 0, t0(i));
        zp7Var.j(new vp7(this, i, zp7Var, aq7Var));
        this.glassEngine.b(zp7Var);
        return zp7Var;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.M) {
            if (z) {
                k0();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        String str;
        int i = 0;
        if (!super.onFragmentCreate()) {
            return false;
        }
        getNotificationCenter().b(this, kr7.Q);
        getNotificationCenter().b(this, 1);
        while (true) {
            ac4[] ac4VarArr = this.Y;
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
        gl.e3(this.Z, 100L);
        String i3 = bc4.i(this.currentAccount);
        if (i3 != null) {
            bc4.e.postRunnable(new uv2(i3, (byte) 1));
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        ac4[] ac4VarArr;
        aq7[] aq7VarArr;
        HashMap hashMap = this.g0;
        for (cq7 cq7Var : hashMap.values()) {
            getFileLoader().f(cq7Var.b);
        }
        hashMap.clear();
        x0();
        this.h = true;
        gl.r(this.Z);
        kc4 kc4Var = this.a0;
        kc4Var.e &= kc4Var.d;
        kc4Var.b();
        for (ac4 ac4Var : this.Y) {
            ac4Var.a.b(false);
            ac4Var.a();
        }
        qua quaVar = this.U.c;
        if (quaVar != null) {
            quaVar.d();
        }
        for (bq7 bq7Var : this.V.values()) {
            qua quaVar2 = bq7Var.c;
            if (quaVar2 != null) {
                quaVar2.d();
            }
        }
        for (bq7 bq7Var2 : this.W.values()) {
            qua quaVar3 = bq7Var2.c;
            if (quaVar3 != null) {
                quaVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.remove(this);
        }
        jp7 jp7Var = this.R;
        if (jp7Var != null) {
            gl.r(jp7Var);
        }
        getNotificationCenter().n(this, kr7.Q);
        getNotificationCenter().n(this, 1);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (aq7 aq7Var : this.b) {
            lp7 lp7Var = aq7Var.t;
            if (lp7Var != null) {
                gl.r(lp7Var);
                aq7Var.t.run();
            }
            aq7Var.f = null;
            aq7Var.g = null;
            aq7Var.h = null;
            aq7Var.i = null;
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            d25 d25Var = this.a;
            if (d25Var != null) {
                d25Var.a(getThemedColor(zsb.d6));
            }
            lk3 lk3Var = this.y;
            if (lk3Var != null) {
                lk3Var.updateColors();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            x0();
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        sb sbVar = this.i0;
        if (sbVar != null && sbVar.getVisibility() == 0) {
            sb sbVar2 = this.i0;
            if (z) {
                f = 1.0f - f;
            }
            sbVar2.setAlpha(f);
        }
    }

    public final ec4 p0(int i, z77 z77Var, String str, String str2) {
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
        aq7[] aq7VarArr = this.b;
        Integer num = (Integer) aq7VarArr[i].e.get(Q0(z77Var.k));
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
        return new ec4(B0, j, e1, str, str2, str3, (cc4) aq7VarArr[i].d.get(Q0(z77Var.k)), bc4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final LinearLayout q0(int i, Runnable runnable, Runnable runnable2) {
        boolean z;
        int i2;
        int i3;
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(gl.M(220.0f));
        linearLayout.setMinimumHeight(gl.M(64.0f));
        int themedColor = getThemedColor(zsb.F8);
        int themedColor2 = getThemedColor(zsb.E8);
        int themedColor3 = getThemedColor(zsb.I5);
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
            linearLayout2.addView(imageView, rxe.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            if (z) {
                i3 = 2131747983;
            } else {
                i3 = 2131747978;
            }
            textView.setText(ue6.M0(i3, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, rxe.t(-2, -2, 1, 0, 3, 0, 0));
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
            linearLayout.addView(linearLayout2, rxe.l(1.0f, 0, -1));
        }
        return linearLayout;
    }

    public final void r0(int i, z77 z77Var, ArrayList arrayList) {
        String sb;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-z77.B0(z77Var.k)));
        if (TextUtils.isEmpty(ae2.K(M0, false))) {
            sb = null;
        } else {
            String K = ae2.K(getMessagesController().M0(Long.valueOf(-z77.B0(z77Var.k))), false);
            String k = m00.k(new StringBuilder("https://"), getMessagesController().N2, "/");
            if (!TextUtils.isEmpty(K)) {
                StringBuilder p = vo8.p(k, K, "/");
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
        fja fjaVar = new fja(getParentActivity(), arrayList, null, ae2.V(M0), sb, false, this.resourceProvider);
        fjaVar.j2 = new jp(this, i, z77Var, (byte) 11);
        showDialog(fjaVar);
    }

    public final int s0() {
        int i;
        hqa hqaVar = this.simpleActionBar;
        if (hqaVar == null) {
            return a.getCurrentActionBarHeight();
        }
        if (hqaVar.getOccupyStatusBar()) {
            i = gl.m;
        } else {
            i = 0;
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + i;
    }

    public final int t0(int i) {
        int i2;
        int i3 = this.G;
        if (y0()) {
            i2 = 60;
        } else {
            i2 = 0;
        }
        int M = gl.M(i2 + 72) + i3;
        if (i == 2) {
            return Math.max(M, this.O);
        }
        return M;
    }

    @Override
    public final void u() {
        int i;
        aq7 aq7Var;
        zp7 zp7Var;
        if (this.N) {
            i = 2;
        } else {
            vr1 vr1Var = this.w;
            if (vr1Var != null) {
                i = vr1Var.getCurrentPosition();
            } else {
                i = -1;
            }
        }
        if (i >= 0 && (zp7Var = (aq7Var = this.b[i]).f) != null) {
            if (zp7Var.f3.K0() < 2) {
                aq7Var.f.C0(0);
                return;
            }
            this.X[i] = null;
            kz6 kz6Var = aq7Var.g;
            if (kz6Var == null) {
                zp7 zp7Var2 = aq7Var.f;
                kz6Var = new kz6(zp7Var2, zp7Var2.f3);
                aq7Var.g = kz6Var;
            }
            kz6Var.o(1);
            aq7Var.g.n(0, 0, false, false);
        }
    }

    public final int u0() {
        int i;
        hqa hqaVar = this.simpleActionBar;
        if (hqaVar != null && hqaVar.getOccupyStatusBar()) {
            i = gl.m;
        } else {
            i = 0;
        }
        return ((a.getCurrentActionBarHeight() - gl.M(48.0f)) / 2) + i;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        try {
            View view = this.fragmentView;
            if (view != null) {
                view.performHapticFeedback(3, 2);
            }
        } catch (Exception unused) {
        }
    }

    public final void x0() {
        sb sbVar = this.i0;
        if (sbVar != null && sbVar.getVisibility() == 0) {
            this.i0.setVisibility(8);
            this.i0.setBackground(null);
            X0(true);
        }
    }

    public final boolean y0() {
        if (!this.f) {
            HashSet hashSet = this.d;
            if (hashSet.isEmpty() || hashSet.equals(this.e)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean z0() {
        if (!this.U.b()) {
            for (bq7 bq7Var : this.V.values()) {
                if (bq7Var.b()) {
                    return true;
                }
            }
            for (bq7 bq7Var2 : this.W.values()) {
                if (bq7Var2.b()) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    @Override
    public final void w() {
    }
}
