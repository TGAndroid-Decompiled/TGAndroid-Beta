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
public final class gq7 extends e implements lm6, jr7, b7d {
    public static final dc4 j0 = new dc4(null, 0, null);
    public float E;
    public ValueAnimator F;
    public int G;
    public aw8 H;
    public o51 I;
    public Boolean J;
    public wp7 K;
    public rqa L;
    public boolean M;
    public boolean N;
    public int O;
    public int P;
    public String Q;
    public kp7 R;
    public qqa S;
    public boolean T;
    public final eq7 U;
    public final HashMap V;
    public final HashMap W;
    public final zp7[] X;
    public final bc4[] Y;
    public final kp7 Z;
    public e25 a;
    public final lc4 a0;
    public final dq7[] b;
    public String b0;
    public final ArrayList c;
    public boolean c0;
    public final HashSet d;
    public final iq7[] d0;
    public final HashSet e;
    public r69 e0;
    public boolean f;
    public r69 f0;
    public final HashMap g0;
    public boolean h;
    public final int[] h0;
    public sb i0;
    public boolean n;
    public boolean r;
    public boolean s;
    public vr1 w;
    public up7 x;
    public lk3 y;

    public gq7() {
        super(null);
        float f;
        this.b = new dq7[]{new dq7(), new dq7(), new dq7()};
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
        this.U = new eq7(this, f, f);
        this.V = new HashMap();
        this.W = new HashMap();
        this.X = new zp7[3];
        this.Y = new bc4[3];
        this.Z = new kp7(this, (byte) 2);
        this.a0 = new lc4(new et3((byte) 23), new wb4(cc4.i(this.currentAccount), (byte) 0));
        this.d0 = new iq7[2];
        this.g0 = new HashMap();
        this.h0 = new int[]{-1, -1, -1};
    }

    public static String P0(int i, a87 a87Var) {
        return i + "_" + a87.B0(a87Var.k) + "_" + a87Var.e1();
    }

    public static String S0(TLRPC.Message message) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(a87.B0(message));
        sb.append(":");
        if (message.grouped_id != 0) {
            valueOf = "g" + message.grouped_id;
        } else {
            valueOf = Integer.valueOf(message.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static void c1(dq7 dq7Var) {
        cq7 cq7Var = dq7Var.f;
        if (cq7Var != null) {
            cq7Var.g3.O(true);
        }
    }

    public static void g0(ViewGroup viewGroup, boolean z) {
        float f;
        gg7 gg7Var;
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
            gg7Var = null;
        } else {
            gg7Var = new gg7(viewGroup, (byte) 8);
        }
        interpolator.withEndAction(gg7Var).start();
    }

    public static void h0(dq7 dq7Var, List list, dc4 dc4Var) {
        HashMap hashMap = dq7Var.d;
        if (dc4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(S0(message))) {
                    hashMap.put(S0(message), dc4Var);
                }
            }
        }
    }

    public static float w0(View view, float f) {
        int height;
        if (view instanceof nb4) {
            nb4 nb4Var = (nb4) view;
            if (f < 0.0f) {
                f = nb4Var.getProgress();
            }
            height = gl.V1(Math.max(0.0f, Math.min(1.0f, f)), nb4Var.V, nb4Var.W);
        } else if (view instanceof ya4) {
            ya4 ya4Var = (ya4) view;
            if (f < 0.0f) {
                f = ya4Var.getProgress();
            }
            int i = ya4Var.S.p;
            int i2 = ya4Var.T.p;
            return (1.0f - ya4Var.g0) * gl.V1(Math.max(0.0f, Math.min(1.0f, f)), i, i2);
        } else {
            height = view.getHeight();
        }
        return height;
    }

    @Override
    public final h25 A() {
        return getBaseSimpleGlass().f();
    }

    public final boolean A0() {
        if (!this.U.b()) {
            for (eq7 eq7Var : this.V.values()) {
                if (eq7Var.b()) {
                    return true;
                }
            }
            for (eq7 eq7Var2 : this.W.values()) {
                if (eq7Var2.b()) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public final boolean B0(int i, a87 a87Var) {
        float f;
        eq7 eq7Var = (eq7) this.V.get(P0(i, a87Var));
        if (eq7Var != null) {
            f = eq7Var.b;
        } else {
            f = this.U.b;
        }
        if (f > 0.5f) {
            return true;
        }
        return false;
    }

    public final boolean C0(boolean z) {
        cq7 cq7Var;
        dq7 dq7Var;
        if (ve6.a0 == z) {
            boolean z2 = this.N;
            dq7[] dq7VarArr = this.b;
            if (z2) {
                dq7Var = dq7VarArr[2];
            } else {
                vr1 vr1Var = this.w;
                if (vr1Var != null) {
                    dq7Var = dq7VarArr[vr1Var.getCurrentPosition()];
                } else {
                    cq7Var = null;
                    if (!yo8.A(cq7Var) && cq7Var.o3) {
                        return true;
                    }
                }
            }
            cq7Var = dq7Var.f;
            return !yo8.A(cq7Var) ? false : false;
        }
        return false;
    }

    public final void D0(int r19, defpackage.dq7 r20, android.content.Context r21, java.util.ArrayList r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq7.D0(int, dq7, android.content.Context, java.util.ArrayList):void");
    }

    public final void E0(int i, dq7 dq7Var, fdc fdcVar, View view, Float f, Float f2) {
        nb4 nb4Var;
        String str;
        fc4 fc4Var;
        int i2;
        int i3 = 0;
        if (view instanceof ya4) {
            ya4 ya4Var = (ya4) view;
            float floatValue = f.floatValue();
            float floatValue2 = f2.floatValue();
            float f3 = ya4Var.Q;
            va4 va4Var = ya4Var.S;
            float f4 = va4Var.i;
            va4 va4Var2 = ya4Var.T;
            float S1 = gl.S1(f4, va4Var2.i, f3);
            float S12 = gl.S1(va4Var.j, va4Var2.j, f3);
            RectF rectF = ya4Var.y;
            rectF.set(S1 - gl.M(8.0f), S12 - gl.M(16.0f), S1 + ya4Var.b0 + gl.M(8.0f), S12 + gl.M(16.0f));
            if (rectF.contains(floatValue, floatValue2)) {
                i3 = 1;
            } else if (f3 > 0.5f && ya4Var.K.b != 4) {
                ya4Var.c(rectF, f3);
                if (!rectF.contains(floatValue, floatValue2) && (!ya4Var.a() || ya4Var.K.b != 3 || !ya4Var.h0.contains(floatValue, floatValue2))) {
                    int i4 = 0;
                    while (true) {
                        RectF[] rectFArr = va4Var2.e;
                        if (i4 >= rectFArr.length) {
                            break;
                        }
                        ya4.l(f3, rectF, va4Var.e[i4], rectFArr[i4]);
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
                b1(ya4Var);
                return;
            } else if (i3 == 1) {
                xg5.U0(getParentActivity(), this, this.resourceProvider, null);
                return;
            } else {
                hq7 ad = ya4Var.getAd();
                if (ad != null) {
                    N0(ad);
                    return;
                }
                return;
            }
        }
        Object obj = fdcVar.H;
        int i5 = -1;
        if (obj instanceof a87) {
            a87 a87Var = (a87) obj;
            if (view instanceof nb4) {
                nb4Var = (nb4) view;
            } else {
                nb4Var = null;
            }
            if (nb4Var != null) {
                float floatValue3 = f.floatValue();
                float floatValue4 = f2.floatValue();
                gb4 gb4Var = nb4Var.y;
                if (nb4Var.S >= 1.0f && gb4Var.getVisibility() == 0 && floatValue4 >= gb4Var.getTop() && floatValue4 <= gb4Var.getBottom()) {
                    float scrollX = (floatValue3 + gb4Var.getScrollX()) - nb4.h();
                    int i6 = 0;
                    while (true) {
                        int[] iArr = nb4Var.e0;
                        if (i6 >= iArr.length) {
                            break;
                        }
                        if (scrollX >= iArr[i6] && scrollX <= i2 + nb4Var.f0[i6]) {
                            i5 = i6;
                            break;
                        }
                        i6++;
                    }
                }
            }
            if (i5 >= 0) {
                ArrayList arrayList = new ArrayList(nb4Var.getMedia());
                if (i5 < arrayList.size() && getParentActivity() != null) {
                    String f5 = cc4.f((a87) arrayList.get(i5));
                    a87 message = nb4Var.getMessage();
                    if (f5 != null) {
                        fc4Var = p0(i, message, "open_media", f5);
                    } else {
                        fc4Var = null;
                    }
                    PhotoViewer.r0().T1(null, this, null);
                    if (PhotoViewer.r0().n1(arrayList, i5, a87.B0(((a87) arrayList.get(0)).k), 0L, 0L, new tp7(this, i, message)) && fc4Var != null) {
                        i0(fc4Var, true, null);
                        return;
                    }
                    return;
                }
                return;
            } else if (nb4Var != null && nb4Var.S > 0.5f && nb4Var.M && nb4Var.b0 > nb4Var.c0 && nb4Var.T < 1.0f) {
                String P0 = P0(i, a87Var);
                HashMap hashMap = this.W;
                eq7 eq7Var = (eq7) hashMap.get(P0);
                if (eq7Var == null || eq7Var.b < 1.0f) {
                    T0(p0(i, a87Var, "expand", null));
                }
                if (eq7Var == null) {
                    eq7Var = new eq7(this, 0.0f, 0.0f);
                    hashMap.put(P0, eq7Var);
                }
                eq7Var.a(1.0f);
                return;
            } else {
                Bundle bundle = new Bundle();
                long B0 = a87.B0(a87Var.k);
                if (B0 < 0) {
                    str = "chat_id";
                } else {
                    str = "user_id";
                }
                bundle.putLong(str, Math.abs(B0));
                bundle.putInt("message_id", a87Var.e1());
                bundle.putBoolean("from_news", true);
                bundle.putBoolean("for_news", true);
                if (getMessagesController().C(bundle, this, null, null)) {
                    ov1 ov1Var = new ov1(bundle);
                    ov1Var.vb = a87Var;
                    this.a0.b();
                    R0(ov1Var, i, a87Var);
                    presentFragment(ov1Var);
                    return;
                }
                return;
            }
        }
        int i7 = fdcVar.d;
        if (i7 == -1) {
            K0(i, dq7Var.r);
        } else if (i7 == -2) {
            J0();
        }
    }

    public final java.lang.Boolean F0(final int r24, defpackage.fdc r25, android.view.View r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq7.F0(int, fdc, android.view.View):java.lang.Boolean");
    }

    public final void G0() {
        xg5.U0(getParentActivity(), this, this.resourceProvider, null);
    }

    public final void H0(ix5 ix5Var, hq7 hq7Var) {
        ix5Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = hq7Var.b;
            p31 b0 = p31.b0(this);
            ysb ysbVar = this.resourceProvider;
            kp7 kp7Var = new kp7(this, (byte) 5);
            qp7 qp7Var = new qp7(this, hq7Var, (byte) 3);
            int i2 = ig9.r1;
            if (parentActivity == null) {
                return;
            }
            TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
            byte[] bArr = tL_sponsoredMessage.random_id;
            tL_messages_reportSponsoredMessage.random_id = bArr;
            tL_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_reportSponsoredMessage, new g45(parentActivity, ysbVar, 0L, bArr, qp7Var, b0, kp7Var, i));
        }
    }

    public final void I0() {
        this.glassEngine.g();
    }

    public final void J0() {
        if (!this.n && !this.h) {
            this.n = true;
            this.r = false;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new TL_feed.TL_feed_getInterestCategories(), new lp7(this, (byte) 0)), this.classGuid);
        }
    }

    public final void K0(int i, boolean z) {
        TL_feed.TL_feed_getForYou tL_feed_getForYou;
        TL_feed.FeedPosition feedPosition;
        vp7 vp7Var;
        dq7 dq7Var = this.b[i];
        if (!this.h) {
            if (dq7Var.l) {
                dq7Var.p |= z;
            } else if (z || !dq7Var.n) {
                if (i == 2) {
                    if (!TextUtils.isEmpty(this.Q)) {
                        if (!z && (this.R != null || !dq7Var.m)) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                String str = this.Q;
                dq7Var.q = z;
                dq7Var.r = z;
                if (z && (vp7Var = dq7Var.h) != null) {
                    vp7Var.setRefreshing(true);
                }
                dq7Var.l = true;
                dq7Var.o = false;
                c1(dq7Var);
                if (z) {
                    U0(i);
                }
                if (i != 0 && i != 2) {
                    TL_feed.TL_feed_getFeed tL_feed_getFeed = new TL_feed.TL_feed_getFeed();
                    tL_feed_getFeed.limit = 30;
                    if (z) {
                        feedPosition = null;
                    } else {
                        feedPosition = dq7Var.s;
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
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getForYou, new be7(this, dq7Var, i, str, z)), this.classGuid);
            }
        }
    }

    public final void L0(dq7 dq7Var) {
        cq7 cq7Var;
        int i;
        int i2;
        int i3;
        if (!this.h && (cq7Var = dq7Var.f) != null) {
            int K0 = cq7Var.f3.K0();
            int M0 = dq7Var.f.f3.M0();
            if (K0 >= 0) {
                TLRPC.Message message = null;
                while (K0 <= M0) {
                    fdc G = dq7Var.f.g3.G(K0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof a87) {
                            TLRPC.Message message2 = ((a87) obj).k;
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
                    TL_feed.FeedPosition feedPosition2 = dq7Var.t;
                    if (feedPosition2 != null && i4 <= (i = feedPosition2.date) && (i4 != i || i5 <= feedPosition2.id)) {
                        return;
                    }
                    dq7Var.t = feedPosition;
                    mp7 mp7Var = dq7Var.u;
                    if (mp7Var != null) {
                        gl.r(mp7Var);
                    }
                    mp7 mp7Var2 = new mp7(this, dq7Var, (byte) 1);
                    dq7Var.u = mp7Var2;
                    gl.e3(mp7Var2, 500L);
                }
            }
        }
    }

    public final void M0() {
        View m;
        float w0;
        int i = 0;
        while (true) {
            dq7[] dq7VarArr = this.b;
            if (i < dq7VarArr.length) {
                cq7 cq7Var = dq7VarArr[i].f;
                if (cq7Var != null) {
                    for (int i2 = 0; i2 < cq7Var.getChildCount(); i2++) {
                        View childAt = cq7Var.getChildAt(i2);
                        if (childAt instanceof nb4) {
                            ((nb4) childAt).r();
                        } else if (childAt instanceof ya4) {
                            ((ya4) childAt).p();
                        }
                    }
                    zp7 zp7Var = this.X[i];
                    cq7 cq7Var2 = dq7VarArr[i].f;
                    if (zp7Var != null && cq7Var2 != null && (m = cq7Var2.f3.m(zp7Var.e)) != null) {
                        if (!zp7Var.d) {
                            zp7Var.b = Math.round(w0) - ((zp7Var.f + zp7Var.g) - (w0(m, this.U.b) / 2.0f));
                            zp7Var.d = true;
                        }
                        float w02 = ((zp7Var.f + zp7Var.g) - (w0(m, -1.0f) / 2.0f)) + zp7Var.b;
                        zp7Var.a = w02;
                        zp7Var.c = true;
                        cq7Var2.f3.g1(zp7Var.e, Math.round(w02));
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void N0(hq7 hq7Var) {
        iq7 iq7Var;
        if (!TextUtils.isEmpty(hq7Var.f) && getParentActivity() != null) {
            iq7[] iq7VarArr = this.d0;
            int length = iq7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    iq7Var = iq7VarArr[i];
                    if (iq7Var != null && (iq7Var.d.contains(hq7Var) || iq7Var.c.contains(hq7Var))) {
                        break;
                    }
                    i++;
                } else {
                    iq7Var = null;
                    break;
                }
            }
            if (iq7Var != null) {
                TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
                tL_messages_clickSponsoredMessage.random_id = hq7Var.b.random_id;
                tL_messages_clickSponsoredMessage.media = false;
                ConnectionsManager.getInstance(iq7Var.a).sendRequest(tL_messages_clickSponsoredMessage, null);
            }
            y01.t(getParentActivity(), Uri.parse(hq7Var.f), true, false, false, null, null, false, getMessagesController().l4.J2.f, false, false);
        }
    }

    public final void O0(int i) {
        cq7 cq7Var;
        int height;
        Iterator it;
        float size;
        hq7 hq7Var;
        int i2;
        hq7 hq7Var2;
        int indexOf;
        int i3;
        int i4;
        View view;
        Integer num;
        float f;
        iq7 e0 = e0(i);
        dq7 dq7Var = this.b[i];
        if (e0 != null) {
            ArrayList arrayList = e0.d;
            ArrayList arrayList2 = e0.c;
            if (!this.h) {
                cq7 cq7Var2 = dq7Var.f;
                HashMap hashMap = dq7Var.v;
                if (cq7Var2 != null && dq7Var.m) {
                    if ((!dq7Var.l || !dq7Var.q) && !dq7Var.o && !A0() && (height = (cq7Var = dq7Var.f).getHeight()) > 0) {
                        HashMap hashMap2 = new HashMap();
                        for (int i5 = 0; i5 < cq7Var.getChildCount(); i5++) {
                            View childAt = cq7Var.getChildAt(i5);
                            if (childAt instanceof nb4) {
                                nb4 nb4Var = (nb4) childAt;
                                if (nb4Var.getMessage() != null) {
                                    String S0 = S0(nb4Var.getMessage().k);
                                    hashMap2.put(S0, childAt);
                                    hashMap.put(S0, Integer.valueOf(childAt.getHeight()));
                                }
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = dq7Var.a;
                        int size2 = arrayList4.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            Object obj = arrayList4.get(i6);
                            i6++;
                            if (obj instanceof a87) {
                                arrayList3.add(S0(((a87) obj).k));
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
                                hq7Var = null;
                                if (arrayList2.isEmpty()) {
                                    break;
                                }
                                if (arrayList.isEmpty()) {
                                    hq7Var2 = null;
                                } else {
                                    hq7Var2 = (hq7) m00.g(i7, arrayList);
                                }
                                if (hq7Var2 == null) {
                                    indexOf = -1;
                                } else {
                                    indexOf = arrayList3.indexOf(hq7Var2.i);
                                }
                                if (hq7Var2 != null) {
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
                                int size4 = (hq7Var2 != null && dq7Var.n) ? arrayList3.size() - 1 : arrayList3.size();
                                int i11 = indexOf + 1;
                                float f3 = 0.0f;
                                while (i11 < size4) {
                                    View view2 = (View) hashMap2.get(arrayList3.get(i11));
                                    if (view2 == null && i11 > i8) {
                                        i4 = i2;
                                    } else {
                                        i4 = 0;
                                    }
                                    if (i4 != 0 && hq7Var2 != null) {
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
                                    if (i11 >= i10 && (hq7Var2 == null || f3 >= (height << 1))) {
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
                                if (i11 < 0 && hq7Var2 == null && dq7Var.n) {
                                    i11 = Math.min(i10, arrayList3.size() - 1);
                                }
                                if (i11 < 0) {
                                    break;
                                }
                                hq7 hq7Var3 = (hq7) arrayList2.remove(0);
                                hq7Var3.i = (String) arrayList3.get(i11);
                                arrayList.add(hq7Var3);
                                i7 = i2;
                                i9 = i7;
                            }
                            i2 = i7;
                            if (i9 != 0) {
                                c1(dq7Var);
                            }
                            if (!arrayList.isEmpty()) {
                                hq7Var = (hq7) m00.g(i2, arrayList);
                            }
                            hq7 hq7Var4 = hq7Var;
                            if (arrayList2.isEmpty()) {
                                if (hq7Var4 == null || (arrayList3.indexOf(hq7Var4.i) <= i8 && !dq7Var.n)) {
                                    U0(i);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void P() {
        int i = this.P;
        if (this.O == i) {
            return;
        }
        this.O = i;
        d1(false);
    }

    public final void Q0(int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq7.Q0(int):void");
    }

    @Override
    public final View R() {
        return this.fragmentView;
    }

    public final void R0(ov1 ov1Var, int i, a87 a87Var) {
        fc4 p0 = p0(i, a87Var, "open_post", null);
        dc4 dc4Var = p0.f;
        if (dc4Var != null) {
            ov1Var.Cb = new fz0(dc4Var, new int[]{p0.d}, a87Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        ov1Var.Db = p0;
    }

    public final void T0(fc4 fc4Var) {
        this.a0.b();
        String i = cc4.i(this.currentAccount);
        if (i != null) {
            cc4.e.postRunnable(new vb4(i, fc4Var, (byte) 0));
        }
    }

    public final void U0(int i) {
        iq7 e0 = e0(i);
        if (e0 != null && !this.h) {
            int i2 = this.classGuid;
            ip7 ip7Var = new ip7(this, i, (byte) 0);
            if (!e0.g && !e0.h && e0.c.isEmpty()) {
                e0.g = true;
                TL_feed.TL_feed_getSponsoredMessages tL_feed_getSponsoredMessages = new TL_feed.TL_feed_getSponsoredMessages();
                tL_feed_getSponsoredMessages.for_you = e0.b;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(e0.a);
                int sendRequestTyped = connectionsManager.sendRequestTyped(tL_feed_getSponsoredMessages, new hc((byte) 0), new td7(e0, ip7Var, (byte) 3));
                if (i2 != 0) {
                    connectionsManager.bindRequestToGuid(sendRequestTyped, i2);
                }
            }
        }
    }

    public final void V0() {
        if (!this.f) {
            HashSet hashSet = this.d;
            if (!hashSet.isEmpty() && !hashSet.equals(this.e)) {
                this.f = true;
                d1(true);
                TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = new TL_feed.TL_feed_setInterestCategories();
                tL_feed_setInterestCategories.category_ids.addAll(hashSet);
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_setInterestCategories, new bp7(this, tL_feed_setInterestCategories, (byte) 1)), this.classGuid);
            }
        }
    }

    @Override
    public final boolean W(MotionEvent motionEvent, boolean z) {
        if (!C0(z)) {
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

    public final void W0(String str) {
        boolean z;
        if (!str.equals(this.Q)) {
            this.Q = str;
            dq7[] dq7VarArr = this.b;
            dq7 dq7Var = dq7VarArr[2];
            kp7 kp7Var = this.R;
            if (kp7Var != null) {
                gl.r(kp7Var);
            }
            this.R = null;
            dq7Var.a.clear();
            dq7Var.b.clear();
            dq7Var.c.clear();
            dq7Var.d.clear();
            j0(2);
            dq7Var.e.clear();
            dq7Var.i = null;
            dq7Var.m = false;
            dq7Var.o = false;
            dq7Var.n = false;
            dq7Var.p = false;
            c1(dq7Var);
            if (this.M && !TextUtils.isEmpty(this.Q)) {
                z = true;
            } else {
                z = false;
            }
            if (this.N != z) {
                this.N = z;
                cq7 cq7Var = dq7VarArr[2].f;
                g0(this.w, !z);
                g0(cq7Var, z);
                if (z) {
                    cq7Var.z0(0);
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
                duration.addUpdateListener(new jp7(this, (byte) 1));
                duration.start();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            kp7 kp7Var2 = new kp7(this, (byte) 0);
            this.R = kp7Var2;
            gl.e3(kp7Var2, 500L);
        }
    }

    public final float X0(int i) {
        cq7 cq7Var;
        View m;
        int M = gl.M(48.0f);
        if (i >= 0 && i < 2 && (cq7Var = this.b[i].f) != null && cq7Var.getChildCount() != 0) {
            if (cq7Var.f3.K0() > 0 || (m = cq7Var.f3.m(0)) == null) {
                return M;
            }
            return Math.max(0, Math.min(M, cq7Var.getPaddingTop() - m.getTop()));
        }
        return 0.0f;
    }

    public final void Y0(int i, a87 a87Var, boolean z) {
        String str;
        if (z) {
            str = "feed.likePost";
        } else {
            str = "feed.dislikePost";
        }
        T0(p0(i, a87Var, str, null));
        if (z) {
            et2.u(null, 2131747982, p31.b0(this), 2131624109, 36);
            return;
        }
        gl.e3(new zg7(this, this.b[i], a87Var, (byte) 10), 420L);
        et2.u(null, 2131747977, p31.b0(this), 2131624108, 36);
    }

    public final void Z0(boolean z) {
        if (getParentLayout() != null) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof mm6) {
                    ((mm6) eVar).F.a(z, true);
                }
            }
        }
    }

    public final void a1(boolean z) {
        float f;
        if (this.M == z) {
            return;
        }
        this.M = z;
        if (!z) {
            W0("");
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
        ofFloat.addUpdateListener(new jp7(this, (byte) 0));
        this.F.setDuration(350L);
        this.F.setInterpolator(q53.h);
        this.F.start();
    }

    public final void b1(ya4 ya4Var) {
        int i;
        boolean z;
        final hq7 ad = ya4Var.getAd();
        if (ad != null) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = ad.b;
            String str = ad.f;
            if (this.fragmentView != null) {
                final ix5 L = ix5.L(this, ya4Var);
                ix5 M = L.M();
                a8 a8Var = null;
                M.b(2131232065, ve6.M0(2131753741, null), new jo1(L, (byte) 0), false);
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
                        public final gq7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            hq7 hq7Var = ad;
                            ix5 ix5Var = L;
                            gq7 gq7Var = this.b;
                            switch (b) {
                                case 0:
                                    ix5Var.v();
                                    gq7Var.N0(hq7Var);
                                    return;
                                default:
                                    gq7Var.H0(ix5Var, hq7Var);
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
                    M.b(2131232096, str3, new qp7(this, ad, (byte) 0), false);
                }
                String str4 = ad.h;
                if (str4 != null) {
                    M.b(2131232193, str4, new qp7(this, ad, (byte) 1), false);
                }
                L.b(2131232096, ve6.M0(2131744897, null), new m10(L, M, (byte) 6), false);
                L.k();
                L.b(2131232111, ve6.M0(2131751724, null), new qp7(this, ad, (byte) 2), false);
                L.b(2131232193, ve6.M0(2131754939, null), new kp7(this, (byte) 3), false);
                if (tL_sponsoredMessage.can_report) {
                    L.b(2131232076, ve6.M0(2131745949, null), new Runnable(this) {
                        public final gq7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            hq7 hq7Var = ad;
                            ix5 ix5Var = L;
                            gq7 gq7Var = this.b;
                            switch (b) {
                                case 0:
                                    ix5Var.v();
                                    gq7Var.N0(hq7Var);
                                    return;
                                default:
                                    gq7Var.H0(ix5Var, hq7Var);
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
                int width = ya4Var.getWidth();
                float f = width;
                float x = sw6.x((((this.fragmentView.getRootView().getHeight() - s0) - M4) - M3) - gl.M(16.0f), ya4Var.getHeight(), (width - gl.M(16.0f)) / f, 0.3f);
                float M5 = gl.M(22.0f) / x;
                v0();
                L.Z(new aq7(M5, x, getThemedColor(ctb.d6)));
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new ev5(this, (byte) 11));
        qqa F = this.simpleActionBar.F();
        this.S = F;
        if (this.T) {
            i = 2131232455;
        } else {
            i = 2131232456;
        }
        this.L = F.a(1, i);
        e1(false);
        FrameLayout g56Var = new g56((byte) 5, context, this);
        hp6 hp6Var = new hp6(this, (byte) 18);
        WeakHashMap weakHashMap = lmc.a;
        dmc.i(g56Var, hp6Var);
        int i2 = ctb.d6;
        aub.h(i2, getResourceProvider(), g56Var);
        this.fragmentView = g56Var;
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        vr1 vr1Var = new vr1((byte) 4, context, this);
        this.w = vr1Var;
        vr1Var.setAllowDisallowInterceptTouch(false);
        this.w.setAdapter(new mn0((byte) 3, context, this));
        g56Var.addView(this.w, uxe.e(-1, -1, 119));
        dq7[] dq7VarArr = this.b;
        dq7VarArr[2].f = o0(context, 2);
        dq7VarArr[2].f.setAlpha(0.0f);
        dq7VarArr[2].f.setVisibility(8);
        g56Var.addView(dq7VarArr[2].f, uxe.c(-1.0f, -1));
        pg0 baseSimpleGlass = getBaseSimpleGlass();
        vr1 vr1Var2 = this.w;
        kqa kqaVar = this.simpleActionBar;
        ysb ysbVar = this.resourceProvider;
        baseSimpleGlass.m = g56Var;
        baseSimpleGlass.n = vr1Var2;
        baseSimpleGlass.a.c(vr1Var2);
        baseSimpleGlass.l(g56Var, kqaVar, ysbVar);
        this.simpleActionBar.setButtonsGlassColorProvider(hzd.n(this.resourceProvider));
        getBaseSimpleGlass().o = new og0(this, g56Var, (byte) 7);
        getBaseSimpleGlass().n = null;
        wp7 wp7Var = new wp7(this, context);
        this.K = wp7Var;
        wp7Var.setImportantForAccessibility(2);
        g56Var.addView(this.K, g56Var.indexOfChild(this.simpleActionBar), uxe.e(-1, 0, 48));
        lk3 lk3Var = new lk3(context, this.resourceProvider, (byte) 1);
        lk3Var.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        lk3Var.setPivotX(0.0f);
        lk3Var.setPivotY(0.0f);
        String M0 = ve6.M0(2131745556, null);
        l7 l7Var = lk3Var.r;
        l7Var.setHint(M0);
        l7Var.setContentDescription(ve6.M0(2131745556, null));
        ul0 c = getBaseSimpleGlass().c.c(lk3Var, null, false);
        c.q(hzd.n(this.resourceProvider));
        lk3Var.setupBlurredBackground(c);
        lk3Var.setBlurredBackgroundVisibility(0.0f);
        l7Var.setOnFocusChangeListener(new ft0(this, (byte) 15));
        lk3Var.setCloseButtonOnClickListener(new kp7(this, (byte) 6));
        lk3Var.setCloseButtonHideDuration(80L);
        l7Var.addTextChangedListener(new vk6(this, (byte) 3));
        this.y = lk3Var;
        g56Var.addView(lk3Var, g56Var.indexOfChild(this.K), uxe.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        ?? gi4Var = new gi4(context, this.resourceProvider);
        ul0 c2 = getBaseSimpleGlass().c.c(gi4Var, null, false);
        c2.q(hzd.r(this.resourceProvider));
        c2.s(gl.M(18.0f));
        c2.r(gl.M(6.666f));
        gi4Var.setBlurredBackground(c2);
        gi4Var.setPadding(0, gl.M(7.0f), 0, gl.M(7.0f));
        gi4Var.setDelegate(new mi4(this, (byte) 19));
        gi4Var.a(0, 0, ve6.M0(2131747984, null));
        gi4Var.a(1, 1, ve6.M0(2131754355, null));
        gi4Var.G.setItemAnimator(null);
        gi4Var.J.f();
        gi4Var.j(1.0f, 0);
        this.x = gi4Var;
        this.simpleActionBar.addView((View) gi4Var, uxe.e(-2, -2, 1));
        e25 e25Var = new e25();
        this.a = e25Var;
        e25Var.a(getThemedColor(i2));
        wl0 wl0Var = new wl0(e25Var, e25Var, e25Var);
        aw8 aw8Var = new aw8(context);
        this.H = aw8Var;
        ul0 c3 = wl0Var.c(aw8Var, new nl0(i2, this.resourceProvider), false);
        c3.r(gl.M(8.0f));
        c3.s(gl.M(22.0f));
        this.H.setBackground(c3);
        f4f.b(this.H, 0.02f, 1.2f);
        o51 o51Var = new o51(this.resourceProvider, context, true);
        this.I = o51Var;
        o51Var.setUseWrapContent(true);
        this.I.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        this.I.setRoundRadius(19);
        this.I.i(ve6.M0(2131747975, null), false, true);
        this.I.setShowZero(true);
        this.I.setStateListAnimator(null);
        this.H.addView(this.I, uxe.e(-2, -1, 17));
        this.H.setOnClickListener(new sp7(this, (byte) 1));
        g56Var.addView(this.H, uxe.e(-2, 60, 81));
        this.J = null;
        d1(false);
        J0();
        setBulletinDelegate(new fy(this, (byte) 13));
        return g56Var;
    }

    public final void d1(boolean z) {
        int t0;
        float f;
        float f2;
        int i;
        HashSet hashSet;
        boolean z0 = z0();
        if (this.H != null) {
            Boolean bool = this.J;
            if (bool == null || bool.booleanValue() != z0) {
                this.J = Boolean.valueOf(z0);
                this.H.animate().cancel();
                aw8 aw8Var = this.H;
                float f3 = 0.0f;
                float f4 = 1.0f;
                if (z) {
                    if (z0) {
                        if (aw8Var.getVisibility() != 0) {
                            this.H.setAlpha(0.0f);
                            this.H.setScaleX(0.7f);
                            this.H.setScaleY(0.7f);
                            this.H.setTranslationY(gl.M(10.0f));
                        }
                        this.H.setVisibility(0);
                        this.H.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(q53.h).withEndAction(null).start();
                    } else {
                        aw8Var.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(gl.M(10.0f)).setDuration(320L).setInterpolator(q53.h).withEndAction(new kp7(this, (byte) 4)).start();
                    }
                } else {
                    if (z0) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    aw8Var.setAlpha(f);
                    aw8 aw8Var2 = this.H;
                    if (z0) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.7f;
                    }
                    aw8Var2.setScaleX(f2);
                    aw8 aw8Var3 = this.H;
                    if (!z0) {
                        f4 = 0.7f;
                    }
                    aw8Var3.setScaleY(f4);
                    aw8 aw8Var4 = this.H;
                    if (!z0) {
                        f3 = gl.M(10.0f);
                    }
                    aw8Var4.setTranslationY(f3);
                    aw8 aw8Var5 = this.H;
                    if (z0) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    aw8Var5.setVisibility(i);
                }
            }
            this.H.setEnabled(!this.f);
            this.I.setLoading(this.f);
            this.I.c(this.d.size(), z);
            this.H.setContentDescription(ve6.M0(2131747975, null) + ", " + hashSet.size());
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.H.getLayoutParams();
            layoutParams.bottomMargin = gl.M(72.0f) + this.G;
            this.H.setLayoutParams(layoutParams);
        }
        int i2 = 0;
        while (true) {
            dq7[] dq7VarArr = this.b;
            if (i2 < dq7VarArr.length) {
                dq7 dq7Var = dq7VarArr[i2];
                if (dq7Var.f != null && dq7Var.f.getPaddingBottom() != (t0 = t0(i2))) {
                    cq7 cq7Var = dq7Var.f;
                    cq7Var.setPadding(0, cq7Var.getPaddingTop(), 0, t0);
                    ViewGroup viewGroup = dq7Var.i;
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

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z = true;
        if (i == nr7.Q) {
            K0(1, true);
        } else if (i == 1) {
            long longValue = ((Long) objArr[0]).longValue();
            if (!((Boolean) objArr[2]).booleanValue() && ((Integer) objArr[3]).intValue() == 0 && longValue < 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-longValue));
                if (ae2.V(M0) && !ae2.r0(M0)) {
                    dq7 dq7Var = this.b[1];
                    if (dq7Var.m) {
                        if (!dq7Var.l || !dq7Var.q) {
                            ArrayList arrayList = (ArrayList) objArr[1];
                            cq7 cq7Var = dq7Var.f;
                            if (cq7Var == null || cq7Var.canScrollVertically(-1)) {
                                z = false;
                            }
                            int size = arrayList.size();
                            int i3 = 0;
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj = arrayList.get(i4);
                                i4++;
                                TLRPC.Message message = ((a87) obj).k;
                                if (message != null && message.id > 0 && !(message instanceof TLRPC.TL_messageService) && f0(dq7Var, message, 0)) {
                                    i3++;
                                }
                            }
                            if (i3 > 0) {
                                c1(dq7Var);
                                if (z) {
                                    dq7Var.f.z0(0);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final iq7 e0(int i) {
        boolean z;
        if (i >= 0) {
            iq7[] iq7VarArr = this.d0;
            if (i < iq7VarArr.length) {
                if (iq7VarArr[i] == null) {
                    int i2 = this.currentAccount;
                    if (i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    iq7VarArr[i] = new iq7(i2, z);
                }
                return iq7VarArr[i];
            }
            return null;
        }
        return null;
    }

    public final void e1(boolean z) {
        int i;
        r69 r69Var;
        rqa rqaVar = this.L;
        if (rqaVar != null) {
            if (this.T) {
                i = 2131747988;
            } else {
                i = 2131747985;
            }
            rqaVar.setContentDescription(ve6.M0(i, null));
            u69 iconView = this.L.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.e0 == null) {
                r69 r69Var2 = new r69(2131624090, gl.M(24.0f), gl.M(24.0f));
                r69Var2.M(iconView);
                r69Var2.E(true);
                r69Var2.h = true;
                r69Var2.F(0);
                this.e0 = r69Var2;
                r69 r69Var3 = new r69(2131624087, gl.M(24.0f), gl.M(24.0f));
                r69Var3.M(iconView);
                r69Var3.E(true);
                r69Var3.h = true;
                r69Var3.F(0);
                this.f0 = r69Var3;
            }
            if (this.T) {
                r69Var = this.f0;
            } else {
                r69Var = this.e0;
            }
            if (z && (Build.VERSION.SDK_INT < 26 || ValueAnimator.areAnimatorsEnabled())) {
                this.e0.H(0);
                this.f0.H(0);
                iconView.setImageDrawable(r69Var);
                r69Var.start();
                return;
            }
            r69Var.stop();
            r69Var.I(r69Var.e[0] - 1, false, false);
            iconView.setImageDrawable(r69Var);
        }
    }

    public final boolean f0(dq7 dq7Var, TLRPC.Message message, int i) {
        int i2 = 0;
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = a87.B0(message) + ":" + message.id;
            HashSet hashSet = dq7Var.b;
            ArrayList arrayList = dq7Var.a;
            if (hashSet.add(str)) {
                a87 a87Var = new a87(this.currentAccount, message, false, false);
                if (dq7Var == this.b[2]) {
                    a87Var.J5(this.Q, true);
                }
                HashMap hashMap = dq7Var.e;
                String S0 = S0(message);
                int i3 = message.id;
                Integer num = (Integer) hashMap.get(S0);
                if (num == null || i3 < num.intValue()) {
                    hashMap.put(S0, Integer.valueOf(i3));
                }
                if (message.grouped_id != 0) {
                    long B0 = a87.B0(a87Var.k);
                    long j = a87Var.k.grouped_id;
                    while (true) {
                        IdentityHashMap identityHashMap = dq7Var.c;
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        if (obj instanceof a87) {
                            a87 a87Var2 = (a87) obj;
                            TLRPC.Message message2 = a87Var2.k;
                            if (message2.grouped_id == j && a87.B0(message2) == B0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(a87Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = of4.u(a87Var2);
                                }
                                arrayList2.add(a87Var);
                                Collections.sort(arrayList2, new jc6((byte) 29));
                                if (TextUtils.isEmpty(a87Var2.k.message) && !TextUtils.isEmpty(a87Var.k.message)) {
                                    identityHashMap.remove(a87Var2);
                                    arrayList.set(i2, a87Var);
                                } else {
                                    a87Var = a87Var2;
                                }
                                identityHashMap.put(a87Var, arrayList2);
                                return true;
                            }
                        }
                        i2++;
                    }
                }
                if (i < 0) {
                    arrayList.add(a87Var);
                    return true;
                }
                arrayList.add(i, a87Var);
                return true;
            }
        }
        return false;
    }

    public final void f1(int i) {
        dq7 dq7Var;
        int e1;
        String str;
        dq7 dq7Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        cq7 cq7Var = dq7Var2.f;
        int i2 = 0;
        while (cq7Var != null && i2 < cq7Var.getChildCount()) {
            View childAt = cq7Var.getChildAt(i2);
            if (childAt instanceof nb4) {
                nb4 nb4Var = (nb4) childAt;
                if (nb4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    a87 message = nb4Var.getMessage();
                    float y = childAt.getY() + cq7Var.getTranslationY();
                    dc4 dc4Var = (dc4) dq7Var2.d.get(S0(message.k));
                    long B0 = a87.B0(message.k);
                    Integer num = (Integer) dq7Var2.e.get(S0(message.k));
                    if (num != null) {
                        e1 = num.intValue();
                    } else {
                        e1 = message.e1();
                    }
                    int i3 = e1;
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = cq7Var.getPaddingTop();
                    dq7Var = dq7Var2;
                    float height2 = cq7Var.getHeight() - Math.max(cq7Var.getPaddingBottom(), this.O);
                    if (dc4Var == null) {
                        dc4Var = j0;
                    }
                    a87 message2 = nb4Var.getMessage();
                    if (!B0(i, message2)) {
                        str = "card";
                    } else {
                        eq7 eq7Var = (eq7) this.W.get(P0(i, message2));
                        if (nb4Var.M && nb4Var.b0 > nb4Var.c0 && (eq7Var == null || eq7Var.b < 1.0f)) {
                            str = "cut";
                        } else {
                            str = "whole";
                        }
                    }
                    ec4 a = yqe.a(B0, i3, j, y, height, paddingTop, height2, new dc4(dc4Var.a, dc4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    dq7Var2 = dq7Var;
                }
            }
            dq7Var = dq7Var2;
            i2++;
            dq7Var2 = dq7Var;
        }
        this.Y[i].a.d(arrayList);
    }

    public final void g1() {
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
            float S1 = gl.S1(X0(currentPosition), X0(i), abs);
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
            up7 up7Var = this.x;
            if (up7Var != null) {
                up7Var.setAlpha(f3);
            }
            qqa qqaVar = this.S;
            if (qqaVar != null) {
                qqaVar.setAlpha(f3);
                qqa qqaVar2 = this.S;
                if (f3 > 0.0f) {
                    i3 = 0;
                }
                qqaVar2.setVisibility(i3);
                this.simpleActionBar.setMenuPillAlpha(f3);
            }
        }
    }

    public final void i0(fc4 fc4Var, boolean z, String str) {
        boolean z2;
        if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a0.a(fc4Var, z, z2);
        cc4.c(this.currentAccount, fc4Var, str);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final h25 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j0(int i) {
        this.h0[i] = -1;
        dq7 dq7Var = this.b[i];
        Iterator it = this.g0.entrySet().iterator();
        while (it.hasNext()) {
            fq7 fq7Var = (fq7) ((Map.Entry) it.next()).getValue();
            if (fq7Var.c == i) {
                ArrayList arrayList = dq7Var.a;
                a87 a87Var = fq7Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        if (arrayList.get(i2) == a87Var) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(fq7Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void k0() {
        lk3 lk3Var = this.y;
        if (lk3Var != null && this.M) {
            lk3Var.post(new gg7(lk3Var, (byte) 9));
            this.y.r.getText().clear();
            gl.u1(this.y.r);
            this.y.r.clearFocus();
            this.y.setCloseButtonVisible(false);
            a1(false);
        }
    }

    public final void l0(String str) {
        if (gl.g(str)) {
            p31.b0(this).i(ve6.M0(2131743839, null)).j();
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
        frameLayout.addView(linearLayout, uxe.e(-1, -2, 17));
        ne0 ne0Var = new ne0(context);
        linearLayout.addView(ne0Var, uxe.r(130, 130, 1));
        ov6.d0(this.currentAccount).f2(ne0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        if (i == 1) {
            i2 = 2131747990;
        } else if (i == 2) {
            i2 = 2131747991;
        } else {
            i2 = 2131747992;
        }
        textView.setText(ve6.M0(i2, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(gl.o());
        aub.X(textView, ctb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView m = yo8.m(linearLayout, textView, uxe.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        if (i == 1) {
            i3 = 2131747993;
        } else if (i == 2) {
            i3 = 2131747994;
        } else {
            i3 = 2131747995;
        }
        m.setText(ve6.M0(i3, null));
        m.setTextSize(14.0f);
        aub.X(m, ctb.y6, getResourceProvider());
        m.setGravity(17);
        linearLayout.addView(m, uxe.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final uh2 n0(Context context) {
        ?? imageView = new ImageView(context);
        imageView.f(2131624317, 130, 130, null);
        imageView.d();
        TextView textView = new TextView(context);
        textView.setText(ve6.M0(2131745520, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(gl.o());
        aub.X(textView, ctb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(ve6.M0(2131745527, null));
        textView2.setTextSize(14.0f);
        aub.X(textView2, ctb.y6, getResourceProvider());
        textView2.setGravity(17);
        uh2 uh2Var = new uh2(context, textView, textView2, imageView);
        uh2Var.setOrientation(1);
        uh2Var.setGravity(17);
        uh2Var.setPadding(gl.M(24.0f), gl.M(12.0f), gl.M(24.0f), gl.M(12.0f));
        uh2Var.addView((View) imageView, uxe.t(130, 130, 1, 0, 0, 0, 16));
        uh2Var.addView(textView, uxe.o(-1, -2));
        uh2Var.addView(textView2, uxe.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return uh2Var;
    }

    @Override
    public final void o(e8d e8dVar) {
        int i = e8dVar.a.f(8).d;
        if (this.O == i) {
            return;
        }
        this.O = i;
        d1(false);
    }

    public final cq7 o0(Context context, int i) {
        dq7 dq7Var = this.b[i];
        cq7 cq7Var = new cq7(this, context, i, new f(this, i, dq7Var, context, (byte) 7), new af(this, i, dq7Var, (byte) 10), new vg(this, i, (byte) 16));
        cq7Var.setClipToPadding(false);
        cq7Var.setPadding(0, s0(), 0, t0(i));
        cq7Var.j(new xp7(this, i, cq7Var, dq7Var));
        this.glassEngine.b(cq7Var);
        return cq7Var;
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
        getNotificationCenter().b(this, nr7.Q);
        getNotificationCenter().b(this, 1);
        while (true) {
            bc4[] bc4VarArr = this.Y;
            if (i >= bc4VarArr.length) {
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
            bc4VarArr[i] = new bc4(i2, str);
            i++;
        }
        gl.e3(this.Z, 100L);
        String i3 = cc4.i(this.currentAccount);
        if (i3 != null) {
            cc4.e.postRunnable(new uv2(i3, (byte) 1));
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        bc4[] bc4VarArr;
        dq7[] dq7VarArr;
        HashMap hashMap = this.g0;
        for (fq7 fq7Var : hashMap.values()) {
            getFileLoader().f(fq7Var.b);
        }
        hashMap.clear();
        x0();
        this.h = true;
        gl.r(this.Z);
        lc4 lc4Var = this.a0;
        lc4Var.e &= lc4Var.d;
        lc4Var.b();
        for (bc4 bc4Var : this.Y) {
            bc4Var.a.b(false);
            bc4Var.a();
        }
        tua tuaVar = this.U.c;
        if (tuaVar != null) {
            tuaVar.d();
        }
        for (eq7 eq7Var : this.V.values()) {
            tua tuaVar2 = eq7Var.c;
            if (tuaVar2 != null) {
                tuaVar2.d();
            }
        }
        for (eq7 eq7Var2 : this.W.values()) {
            tua tuaVar3 = eq7Var2.c;
            if (tuaVar3 != null) {
                tuaVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.remove(this);
        }
        kp7 kp7Var = this.R;
        if (kp7Var != null) {
            gl.r(kp7Var);
        }
        getNotificationCenter().n(this, nr7.Q);
        getNotificationCenter().n(this, 1);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (dq7 dq7Var : this.b) {
            mp7 mp7Var = dq7Var.u;
            if (mp7Var != null) {
                gl.r(mp7Var);
                dq7Var.u.run();
            }
            dq7Var.f = null;
            dq7Var.g = null;
            dq7Var.h = null;
            dq7Var.i = null;
            dq7Var.j = null;
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            e25 e25Var = this.a;
            if (e25Var != null) {
                e25Var.a(getThemedColor(ctb.d6));
            }
            lk3 lk3Var = this.y;
            if (lk3Var != null) {
                lk3Var.updateColors();
            }
        } catch (Exception e) {
            ae4.g(e, true);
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

    public final fc4 p0(int i, a87 a87Var, String str, String str2) {
        long j;
        int e1;
        String str3;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-a87.B0(a87Var.k)));
        long B0 = a87.B0(a87Var.k);
        if (M0 != null && !M0.min) {
            j = M0.access_hash;
        } else {
            j = 0;
        }
        dq7[] dq7VarArr = this.b;
        Integer num = (Integer) dq7VarArr[i].e.get(S0(a87Var.k));
        if (num != null) {
            e1 = num.intValue();
        } else {
            e1 = a87Var.e1();
        }
        if (i == 2) {
            str3 = "search";
        } else if (i == 1) {
            str3 = "added";
        } else {
            str3 = "feed";
        }
        return new fc4(B0, j, e1, str, str2, str3, (dc4) dq7VarArr[i].d.get(S0(a87Var.k)), cc4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final LinearLayout q0(int i, Runnable runnable, Runnable runnable2) {
        boolean z;
        int i2;
        int i3;
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(gl.M(220.0f));
        linearLayout.setMinimumHeight(gl.M(64.0f));
        int themedColor = getThemedColor(ctb.F8);
        int themedColor2 = getThemedColor(ctb.E8);
        int themedColor3 = getThemedColor(ctb.I5);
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
            linearLayout2.addView(imageView, uxe.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            if (z) {
                i3 = 2131747983;
            } else {
                i3 = 2131747978;
            }
            textView.setText(ve6.M0(i3, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, uxe.t(-2, -2, 1, 0, 3, 0, 0));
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
            linearLayout.addView(linearLayout2, uxe.l(1.0f, 0, -1));
        }
        return linearLayout;
    }

    public final void r0(int i, a87 a87Var, ArrayList arrayList) {
        String sb;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-a87.B0(a87Var.k)));
        if (TextUtils.isEmpty(ae2.K(M0, false))) {
            sb = null;
        } else {
            String K = ae2.K(getMessagesController().M0(Long.valueOf(-a87.B0(a87Var.k))), false);
            String k = m00.k(new StringBuilder("https://"), getMessagesController().N2, "/");
            if (!TextUtils.isEmpty(K)) {
                StringBuilder p = yo8.p(k, K, "/");
                p.append(a87Var.e1());
                sb = p.toString();
            } else {
                StringBuilder l = m00.l(k, "c/");
                l.append(-a87.B0(a87Var.k));
                l.append("/");
                l.append(a87Var.e1());
                sb = l.toString();
            }
        }
        ija ijaVar = new ija(getParentActivity(), arrayList, null, ae2.V(M0), sb, false, this.resourceProvider);
        ijaVar.j2 = new jp(this, i, a87Var, (byte) 11);
        showDialog(ijaVar);
    }

    public final int s0() {
        int i;
        kqa kqaVar = this.simpleActionBar;
        if (kqaVar == null) {
            return a.getCurrentActionBarHeight();
        }
        if (kqaVar.getOccupyStatusBar()) {
            i = gl.m;
        } else {
            i = 0;
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + i;
    }

    public final int t0(int i) {
        int i2;
        int i3 = this.G;
        if (z0()) {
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
        dq7 dq7Var;
        cq7 cq7Var;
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
        if (i >= 0 && (cq7Var = (dq7Var = this.b[i]).f) != null) {
            if (cq7Var.f3.K0() < 2) {
                dq7Var.f.C0(0);
                return;
            }
            this.X[i] = null;
            lz6 lz6Var = dq7Var.g;
            if (lz6Var == null) {
                cq7 cq7Var2 = dq7Var.f;
                lz6Var = new lz6(cq7Var2, cq7Var2.f3);
                dq7Var.g = lz6Var;
            }
            lz6Var.o(1);
            dq7Var.g.n(0, 0, false, false);
        }
    }

    public final int u0() {
        int i;
        kqa kqaVar = this.simpleActionBar;
        if (kqaVar != null && kqaVar.getOccupyStatusBar()) {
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
            Z0(true);
        }
    }

    public final boolean y0(int i) {
        if (i != 2 || !TextUtils.isEmpty(this.Q)) {
            dq7 dq7Var = this.b[i];
            if (dq7Var.a.isEmpty()) {
                if (i == 2 || !dq7Var.q) {
                    if (dq7Var.l || !dq7Var.m) {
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

    public final boolean z0() {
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
    public final void w() {
    }
}
