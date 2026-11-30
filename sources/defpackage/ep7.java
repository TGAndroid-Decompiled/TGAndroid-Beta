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
public final class ep7 extends e implements nl6, hq7, x5d {
    public static final hb4 j0 = new hb4(null, 0, null);
    public float E;
    public ValueAnimator F;
    public int G;
    public xu8 H;
    public d51 I;
    public Boolean J;
    public vo7 K;
    public kpa L;
    public boolean M;
    public boolean N;
    public int O;
    public int P;
    public String Q;
    public ko7 R;
    public jpa S;
    public boolean T;
    public final cp7 U;
    public final HashMap V;
    public final HashMap W;
    public final yo7[] X;
    public final fb4[] Y;
    public final ko7 Z;
    public g15 a;
    public final pb4 a0;
    public final bp7[] b;
    public String b0;
    public final ArrayList c;
    public boolean c0;
    public final HashSet d;
    public final gp7[] d0;
    public final HashSet e;
    public p59 e0;
    public boolean f;
    public p59 f0;
    public final HashMap g0;
    public boolean h;
    public final int[] h0;
    public tb i0;
    public boolean n;
    public boolean r;
    public boolean s;
    public kr1 w;
    public uo7 x;
    public sj3 y;

    public ep7() {
        super(null);
        float f;
        this.b = new bp7[]{new bp7(), new bp7(), new bp7()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.Q = "";
        boolean z = ef7.e1().getBoolean("news_expanded", false);
        this.T = z;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.U = new cp7(this, f, f);
        this.V = new HashMap();
        this.W = new HashMap();
        this.X = new yo7[3];
        this.Y = new fb4[3];
        this.Z = new ko7(this, (byte) 2);
        this.a0 = new pb4(new js3((byte) 23), new ab4(gb4.i(this.currentAccount), (byte) 0));
        this.d0 = new gp7[2];
        this.g0 = new HashMap();
        this.h0 = new int[]{-1, -1, -1};
    }

    public static String N0(int i, a77 a77Var) {
        return i + "_" + a77.B0(a77Var.k) + "_" + a77Var.e1();
    }

    public static String Q0(TLRPC.Message message) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(a77.B0(message));
        sb.append(":");
        if (message.grouped_id != 0) {
            valueOf = "g" + message.grouped_id;
        } else {
            valueOf = Integer.valueOf(message.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static void a1(bp7 bp7Var) {
        ap7 ap7Var = bp7Var.f;
        if (ap7Var != null) {
            ap7Var.g3.O(true);
        }
    }

    public static void g0(ViewGroup viewGroup, boolean z) {
        float f;
        qg7 qg7Var;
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
        ViewPropertyAnimator interpolator = animate.alpha(f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(v43.h);
        if (z) {
            qg7Var = null;
        } else {
            qg7Var = new qg7(viewGroup, (byte) 7);
        }
        interpolator.withEndAction(qg7Var).start();
    }

    public static void h0(bp7 bp7Var, List list, hb4 hb4Var) {
        HashMap hashMap = bp7Var.d;
        if (hb4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(Q0(message))) {
                    hashMap.put(Q0(message), hb4Var);
                }
            }
        }
    }

    public static float w0(View view, float f) {
        int height;
        if (view instanceof ra4) {
            ra4 ra4Var = (ra4) view;
            if (f < 0.0f) {
                f = ra4Var.getProgress();
            }
            height = hl.V1(Math.max(0.0f, Math.min(1.0f, f)), ra4Var.V, ra4Var.W);
        } else if (view instanceof ca4) {
            ca4 ca4Var = (ca4) view;
            if (f < 0.0f) {
                f = ca4Var.getProgress();
            }
            int i = ca4Var.S.p;
            int i2 = ca4Var.T.p;
            return (1.0f - ca4Var.g0) * hl.V1(Math.max(0.0f, Math.min(1.0f, f)), i, i2);
        } else {
            height = view.getHeight();
        }
        return height;
    }

    public final boolean A0(int i, a77 a77Var) {
        float f;
        cp7 cp7Var = (cp7) this.V.get(N0(i, a77Var));
        if (cp7Var != null) {
            f = cp7Var.b;
        } else {
            f = this.U.b;
        }
        if (f > 0.5f) {
            return true;
        }
        return false;
    }

    public final boolean B0(boolean z) {
        ap7 ap7Var;
        bp7 bp7Var;
        if (xd6.a0 == z) {
            boolean z2 = this.N;
            bp7[] bp7VarArr = this.b;
            if (z2) {
                bp7Var = bp7VarArr[2];
            } else {
                kr1 kr1Var = this.w;
                if (kr1Var != null) {
                    bp7Var = bp7VarArr[kr1Var.getCurrentPosition()];
                } else {
                    ap7Var = null;
                    if (!tn8.A(ap7Var) && ap7Var.o3) {
                        return true;
                    }
                }
            }
            ap7Var = bp7Var.f;
            return !tn8.A(ap7Var) ? false : false;
        }
        return false;
    }

    public final void C0(int i, bp7 bp7Var, acc accVar, View view, Float f, Float f2) {
        ra4 ra4Var;
        String str;
        jb4 jb4Var;
        int i2;
        int i3 = 0;
        if (view instanceof ca4) {
            ca4 ca4Var = (ca4) view;
            float floatValue = f.floatValue();
            float floatValue2 = f2.floatValue();
            float f3 = ca4Var.Q;
            z94 z94Var = ca4Var.S;
            float f4 = z94Var.i;
            z94 z94Var2 = ca4Var.T;
            float S1 = hl.S1(f4, z94Var2.i, f3);
            float S12 = hl.S1(z94Var.j, z94Var2.j, f3);
            RectF rectF = ca4Var.y;
            rectF.set(S1 - hl.M(8.0f), S12 - hl.M(16.0f), S1 + ca4Var.b0 + hl.M(8.0f), S12 + hl.M(16.0f));
            if (rectF.contains(floatValue, floatValue2)) {
                i3 = 1;
            } else if (f3 > 0.5f && ca4Var.K.b != 4) {
                ca4Var.c(rectF, f3);
                if (!rectF.contains(floatValue, floatValue2) && (!ca4Var.a() || ca4Var.K.b != 3 || !ca4Var.h0.contains(floatValue, floatValue2))) {
                    int i4 = 0;
                    while (true) {
                        RectF[] rectFArr = z94Var2.e;
                        if (i4 >= rectFArr.length) {
                            break;
                        }
                        ca4.l(f3, rectF, z94Var.e[i4], rectFArr[i4]);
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
                Z0(ca4Var);
                return;
            } else if (i3 == 1) {
                zf5.a1(getParentActivity(), this, this.resourceProvider, null);
                return;
            } else {
                fp7 ad = ca4Var.getAd();
                if (ad != null) {
                    L0(ad);
                    return;
                }
                return;
            }
        }
        Object obj = accVar.H;
        int i5 = -1;
        if (obj instanceof a77) {
            a77 a77Var = (a77) obj;
            if (view instanceof ra4) {
                ra4Var = (ra4) view;
            } else {
                ra4Var = null;
            }
            if (ra4Var != null) {
                float floatValue3 = f.floatValue();
                float floatValue4 = f2.floatValue();
                ka4 ka4Var = ra4Var.y;
                if (ra4Var.S >= 1.0f && ka4Var.getVisibility() == 0 && floatValue4 >= ka4Var.getTop() && floatValue4 <= ka4Var.getBottom()) {
                    float scrollX = (floatValue3 + ka4Var.getScrollX()) - ra4.h();
                    int i6 = 0;
                    while (true) {
                        int[] iArr = ra4Var.e0;
                        if (i6 >= iArr.length) {
                            break;
                        }
                        if (scrollX >= iArr[i6] && scrollX <= i2 + ra4Var.f0[i6]) {
                            i5 = i6;
                            break;
                        }
                        i6++;
                    }
                }
            }
            if (i5 >= 0) {
                ArrayList arrayList = new ArrayList(ra4Var.getMedia());
                if (i5 < arrayList.size() && getParentActivity() != null) {
                    String f5 = gb4.f((a77) arrayList.get(i5));
                    a77 message = ra4Var.getMessage();
                    if (f5 != null) {
                        jb4Var = p0(i, message, "open_media", f5);
                    } else {
                        jb4Var = null;
                    }
                    PhotoViewer.r0().T1(null, this, null);
                    if (PhotoViewer.r0().n1(arrayList, i5, a77.B0(((a77) arrayList.get(0)).k), 0L, 0L, new to7(this, i, message)) && jb4Var != null) {
                        i0(jb4Var, true, null);
                        return;
                    }
                    return;
                }
                return;
            } else if (ra4Var != null && ra4Var.S > 0.5f && ra4Var.M && ra4Var.b0 > ra4Var.c0 && ra4Var.T < 1.0f) {
                String N0 = N0(i, a77Var);
                HashMap hashMap = this.W;
                cp7 cp7Var = (cp7) hashMap.get(N0);
                if (cp7Var == null || cp7Var.b < 1.0f) {
                    R0(p0(i, a77Var, "expand", null));
                }
                if (cp7Var == null) {
                    cp7Var = new cp7(this, 0.0f, 0.0f);
                    hashMap.put(N0, cp7Var);
                }
                cp7Var.a(1.0f);
                return;
            } else {
                Bundle bundle = new Bundle();
                long B0 = a77.B0(a77Var.k);
                if (B0 < 0) {
                    str = "chat_id";
                } else {
                    str = "user_id";
                }
                bundle.putLong(str, Math.abs(B0));
                bundle.putInt("message_id", a77Var.e1());
                bundle.putBoolean("from_news", true);
                bundle.putBoolean("for_news", true);
                if (getMessagesController().C(bundle, this, null, null)) {
                    cv1 cv1Var = new cv1(bundle);
                    cv1Var.vb = a77Var;
                    this.a0.b();
                    P0(cv1Var, i, a77Var);
                    presentFragment(cv1Var);
                    return;
                }
                return;
            }
        }
        int i7 = accVar.d;
        if (i7 == -1) {
            I0(i, bp7Var.q);
        } else if (i7 == -2) {
            H0();
        }
    }

    public final java.lang.Boolean D0(final int r24, defpackage.acc r25, android.view.View r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ep7.D0(int, acc, android.view.View):java.lang.Boolean");
    }

    public final void E0() {
        zf5.a1(getParentActivity(), this, this.resourceProvider, null);
    }

    public final void F0(jw5 jw5Var, fp7 fp7Var) {
        jw5Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = fp7Var.b;
            e31 b0 = e31.b0(this);
            trb trbVar = this.resourceProvider;
            ko7 ko7Var = new ko7(this, (byte) 5);
            qo7 qo7Var = new qo7(this, fp7Var, (byte) 3);
            int i2 = ef9.v1;
            if (parentActivity == null) {
                return;
            }
            TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
            byte[] bArr = tL_sponsoredMessage.random_id;
            tL_messages_reportSponsoredMessage.random_id = bArr;
            tL_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_reportSponsoredMessage, new i35(parentActivity, trbVar, 0L, bArr, qo7Var, b0, ko7Var, i));
        }
    }

    public final void G0() {
        this.glassEngine.g();
    }

    public final void H0() {
        if (!this.n && !this.h) {
            this.n = true;
            this.r = false;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new TL_feed.TL_feed_getInterestCategories(), new lo7(this, (byte) 0)), this.classGuid);
        }
    }

    public final void I0(int i, boolean z) {
        TL_feed.TL_feed_getForYou tL_feed_getForYou;
        TL_feed.FeedPosition feedPosition;
        ya4 ya4Var;
        bp7 bp7Var = this.b[i];
        if (!this.h) {
            if (bp7Var.k) {
                bp7Var.o |= z;
            } else if (z || !bp7Var.m) {
                if (i == 2) {
                    if (!TextUtils.isEmpty(this.Q)) {
                        if (!z && (this.R != null || !bp7Var.l)) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                String str = this.Q;
                bp7Var.p = z;
                bp7Var.q = z;
                if (z && (ya4Var = bp7Var.h) != null) {
                    ya4Var.setRefreshing(true);
                }
                bp7Var.k = true;
                bp7Var.n = false;
                a1(bp7Var);
                if (z) {
                    S0(i);
                }
                if (i != 0 && i != 2) {
                    TL_feed.TL_feed_getFeed tL_feed_getFeed = new TL_feed.TL_feed_getFeed();
                    tL_feed_getFeed.limit = 30;
                    if (z) {
                        feedPosition = null;
                    } else {
                        feedPosition = bp7Var.r;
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
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getForYou, new ad7(this, bp7Var, i, str, z)), this.classGuid);
            }
        }
    }

    public final void J0(bp7 bp7Var) {
        ap7 ap7Var;
        int i;
        int i2;
        int i3;
        if (!this.h && (ap7Var = bp7Var.f) != null) {
            int K0 = ap7Var.f3.K0();
            int M0 = bp7Var.f.f3.M0();
            if (K0 >= 0) {
                TLRPC.Message message = null;
                while (K0 <= M0) {
                    acc G = bp7Var.f.g3.G(K0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof a77) {
                            TLRPC.Message message2 = ((a77) obj).k;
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
                    TL_feed.FeedPosition feedPosition2 = bp7Var.s;
                    if (feedPosition2 != null && i4 <= (i = feedPosition2.date) && (i4 != i || i5 <= feedPosition2.id)) {
                        return;
                    }
                    bp7Var.s = feedPosition;
                    mo7 mo7Var = bp7Var.t;
                    if (mo7Var != null) {
                        hl.r(mo7Var);
                    }
                    mo7 mo7Var2 = new mo7(this, bp7Var, (byte) 1);
                    bp7Var.t = mo7Var2;
                    hl.e3(mo7Var2, 500L);
                }
            }
        }
    }

    public final void K0() {
        View m;
        float w0;
        int i = 0;
        while (true) {
            bp7[] bp7VarArr = this.b;
            if (i < bp7VarArr.length) {
                ap7 ap7Var = bp7VarArr[i].f;
                if (ap7Var != null) {
                    for (int i2 = 0; i2 < ap7Var.getChildCount(); i2++) {
                        View childAt = ap7Var.getChildAt(i2);
                        if (childAt instanceof ra4) {
                            ((ra4) childAt).r();
                        } else if (childAt instanceof ca4) {
                            ((ca4) childAt).p();
                        }
                    }
                    yo7 yo7Var = this.X[i];
                    ap7 ap7Var2 = bp7VarArr[i].f;
                    if (yo7Var != null && ap7Var2 != null && (m = ap7Var2.f3.m(yo7Var.e)) != null) {
                        if (!yo7Var.d) {
                            yo7Var.b = Math.round(w0) - ((yo7Var.f + yo7Var.g) - (w0(m, this.U.b) / 2.0f));
                            yo7Var.d = true;
                        }
                        float w02 = ((yo7Var.f + yo7Var.g) - (w0(m, -1.0f) / 2.0f)) + yo7Var.b;
                        yo7Var.a = w02;
                        yo7Var.c = true;
                        ap7Var2.f3.g1(yo7Var.e, Math.round(w02));
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void L0(fp7 fp7Var) {
        gp7 gp7Var;
        if (!TextUtils.isEmpty(fp7Var.f) && getParentActivity() != null) {
            gp7[] gp7VarArr = this.d0;
            int length = gp7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    gp7Var = gp7VarArr[i];
                    if (gp7Var != null && (gp7Var.d.contains(fp7Var) || gp7Var.c.contains(fp7Var))) {
                        break;
                    }
                    i++;
                } else {
                    gp7Var = null;
                    break;
                }
            }
            if (gp7Var != null) {
                TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
                tL_messages_clickSponsoredMessage.random_id = fp7Var.b.random_id;
                tL_messages_clickSponsoredMessage.media = false;
                ConnectionsManager.getInstance(gp7Var.a).sendRequest(tL_messages_clickSponsoredMessage, null);
            }
            n01.t(getParentActivity(), Uri.parse(fp7Var.f), true, false, false, null, null, false, getMessagesController().l4.J2.f, false, false);
        }
    }

    public final void M0(int i) {
        ap7 ap7Var;
        int height;
        Iterator it;
        float size;
        fp7 fp7Var;
        int i2;
        fp7 fp7Var2;
        int indexOf;
        int i3;
        int i4;
        View view;
        Integer num;
        float f;
        gp7 e0 = e0(i);
        bp7 bp7Var = this.b[i];
        if (e0 != null) {
            ArrayList arrayList = e0.d;
            ArrayList arrayList2 = e0.c;
            if (!this.h) {
                ap7 ap7Var2 = bp7Var.f;
                HashMap hashMap = bp7Var.u;
                if (ap7Var2 != null && bp7Var.l) {
                    if ((!bp7Var.k || !bp7Var.p) && !bp7Var.n && !z0() && (height = (ap7Var = bp7Var.f).getHeight()) > 0) {
                        HashMap hashMap2 = new HashMap();
                        for (int i5 = 0; i5 < ap7Var.getChildCount(); i5++) {
                            View childAt = ap7Var.getChildAt(i5);
                            if (childAt instanceof ra4) {
                                ra4 ra4Var = (ra4) childAt;
                                if (ra4Var.getMessage() != null) {
                                    String Q0 = Q0(ra4Var.getMessage().k);
                                    hashMap2.put(Q0, childAt);
                                    hashMap.put(Q0, Integer.valueOf(childAt.getHeight()));
                                }
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = bp7Var.a;
                        int size2 = arrayList4.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            Object obj = arrayList4.get(i6);
                            i6++;
                            if (obj instanceof a77) {
                                arrayList3.add(Q0(((a77) obj).k));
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
                                fp7Var = null;
                                if (arrayList2.isEmpty()) {
                                    break;
                                }
                                if (arrayList.isEmpty()) {
                                    fp7Var2 = null;
                                } else {
                                    fp7Var2 = (fp7) b00.g(i7, arrayList);
                                }
                                if (fp7Var2 == null) {
                                    indexOf = -1;
                                } else {
                                    indexOf = arrayList3.indexOf(fp7Var2.i);
                                }
                                if (fp7Var2 != null) {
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
                                int size4 = (fp7Var2 != null && bp7Var.m) ? arrayList3.size() - 1 : arrayList3.size();
                                int i11 = indexOf + 1;
                                float f3 = 0.0f;
                                while (i11 < size4) {
                                    View view2 = (View) hashMap2.get(arrayList3.get(i11));
                                    if (view2 == null && i11 > i8) {
                                        i4 = i2;
                                    } else {
                                        i4 = 0;
                                    }
                                    if (i4 != 0 && fp7Var2 != null) {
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
                                    if (i11 >= i10 && (fp7Var2 == null || f3 >= (height << 1))) {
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
                                if (i11 < 0 && fp7Var2 == null && bp7Var.m) {
                                    i11 = Math.min(i10, arrayList3.size() - 1);
                                }
                                if (i11 < 0) {
                                    break;
                                }
                                fp7 fp7Var3 = (fp7) arrayList2.remove(0);
                                fp7Var3.i = (String) arrayList3.get(i11);
                                arrayList.add(fp7Var3);
                                i7 = i2;
                                i9 = i7;
                            }
                            i2 = i7;
                            if (i9 != 0) {
                                a1(bp7Var);
                            }
                            if (!arrayList.isEmpty()) {
                                fp7Var = (fp7) b00.g(i2, arrayList);
                            }
                            fp7 fp7Var4 = fp7Var;
                            if (arrayList2.isEmpty()) {
                                if (fp7Var4 == null || (arrayList3.indexOf(fp7Var4.i) <= i8 && !bp7Var.m)) {
                                    S0(i);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void O() {
        int i = this.P;
        if (this.O == i) {
            return;
        }
        this.O = i;
        b1(false);
    }

    public final void O0(int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ep7.O0(int):void");
    }

    public final void P0(cv1 cv1Var, int i, a77 a77Var) {
        jb4 p0 = p0(i, a77Var, "open_post", null);
        hb4 hb4Var = p0.f;
        if (hb4Var != null) {
            cv1Var.Cb = new uy0(hb4Var, new int[]{p0.d}, a77Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        cv1Var.Db = p0;
    }

    @Override
    public final View Q() {
        return this.fragmentView;
    }

    public final void R0(jb4 jb4Var) {
        this.a0.b();
        String i = gb4.i(this.currentAccount);
        if (i != null) {
            gb4.e.postRunnable(new za4(i, jb4Var, (byte) 0));
        }
    }

    public final void S0(int i) {
        gp7 e0 = e0(i);
        if (e0 != null && !this.h) {
            int i2 = this.classGuid;
            io7 io7Var = new io7(this, i, (byte) 0);
            if (!e0.g && !e0.h && e0.c.isEmpty()) {
                e0.g = true;
                TL_feed.TL_feed_getSponsoredMessages tL_feed_getSponsoredMessages = new TL_feed.TL_feed_getSponsoredMessages();
                tL_feed_getSponsoredMessages.for_you = e0.b;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(e0.a);
                int sendRequestTyped = connectionsManager.sendRequestTyped(tL_feed_getSponsoredMessages, new ic((byte) 0), new sc7(e0, io7Var, (byte) 3));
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
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_setInterestCategories, new bo7(this, tL_feed_setInterestCategories, (byte) 1)), this.classGuid);
            }
        }
    }

    public final void U0(String str) {
        boolean z;
        if (!str.equals(this.Q)) {
            this.Q = str;
            bp7[] bp7VarArr = this.b;
            bp7 bp7Var = bp7VarArr[2];
            ko7 ko7Var = this.R;
            if (ko7Var != null) {
                hl.r(ko7Var);
            }
            this.R = null;
            bp7Var.a.clear();
            bp7Var.b.clear();
            bp7Var.c.clear();
            bp7Var.d.clear();
            j0(2);
            bp7Var.e.clear();
            bp7Var.i = null;
            bp7Var.l = false;
            bp7Var.n = false;
            bp7Var.m = false;
            bp7Var.o = false;
            a1(bp7Var);
            if (this.M && !TextUtils.isEmpty(this.Q)) {
                z = true;
            } else {
                z = false;
            }
            if (this.N != z) {
                this.N = z;
                ap7 ap7Var = bp7VarArr[2].f;
                g0(this.w, !z);
                g0(ap7Var, z);
                if (z) {
                    ap7Var.y0(0);
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
                duration.addUpdateListener(new jo7(this, (byte) 1));
                duration.start();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            ko7 ko7Var2 = new ko7(this, (byte) 0);
            this.R = ko7Var2;
            hl.e3(ko7Var2, 500L);
        }
    }

    @Override
    public final boolean V(MotionEvent motionEvent, boolean z) {
        if (!B0(z)) {
            if (!this.N) {
                kr1 kr1Var = this.w;
                if (kr1Var != null && !kr1Var.s()) {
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

    public final float V0(int i) {
        ap7 ap7Var;
        View m;
        int M = hl.M(48.0f);
        if (i >= 0 && i < 2 && (ap7Var = this.b[i].f) != null && ap7Var.getChildCount() != 0) {
            if (ap7Var.f3.K0() > 0 || (m = ap7Var.f3.m(0)) == null) {
                return M;
            }
            return Math.max(0, Math.min(M, ap7Var.getPaddingTop() - m.getTop()));
        }
        return 0.0f;
    }

    public final void W0(int i, a77 a77Var, boolean z) {
        String str;
        if (z) {
            str = "feed.likePost";
        } else {
            str = "feed.dislikePost";
        }
        R0(p0(i, a77Var, str, null));
        if (z) {
            ls2.u(null, 2131747982, e31.b0(this), 2131624109, 36);
            return;
        }
        hl.e3(new qf7(this, this.b[i], a77Var, (byte) 11), 420L);
        ls2.u(null, 2131747977, e31.b0(this), 2131624108, 36);
    }

    public final void X0(boolean z) {
        if (getParentLayout() != null) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof ol6) {
                    ((ol6) eVar).F.a(z, true);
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
        ofFloat.addUpdateListener(new jo7(this, (byte) 0));
        this.F.setDuration(350L);
        this.F.setInterpolator(v43.h);
        this.F.start();
    }

    public final void Z0(ca4 ca4Var) {
        int i;
        boolean z;
        final fp7 ad = ca4Var.getAd();
        if (ad != null) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = ad.b;
            String str = ad.f;
            if (this.fragmentView != null) {
                final jw5 L = jw5.L(this, ca4Var);
                jw5 M = L.M();
                a8 a8Var = null;
                M.b(2131232065, xd6.M0(2131753741, null), new xn1(L, (byte) 0), false);
                M.k();
                if (!TextUtils.isEmpty(str)) {
                    String str2 = "";
                    if (str != null) {
                        try {
                            Uri parse = Uri.parse(str);
                            if (parse.getHost() != null) {
                                str = n01.x(parse, null, null, n01.a(parse.getHost()), null);
                            }
                        } catch (Exception unused) {
                        }
                        str2 = str.replaceFirst("(?i)^https?://", "");
                    }
                    M.b(2131232212, str2, new Runnable(this) {
                        public final ep7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            fp7 fp7Var = ad;
                            jw5 jw5Var = L;
                            ep7 ep7Var = this.b;
                            switch (b) {
                                case 0:
                                    jw5Var.v();
                                    ep7Var.L0(fp7Var);
                                    return;
                                default:
                                    ep7Var.F0(jw5Var, fp7Var);
                                    return;
                            }
                        }
                    }, false);
                    View C = M.C();
                    if (C instanceof a8) {
                        a8 a8Var2 = (a8) C;
                        a8Var2.setMultiline(false);
                        gm textView = a8Var2.getTextView();
                        textView.setMaxWidth(hl.M(260.0f));
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                    }
                    if (C != null) {
                        C.setOnLongClickListener(new v0(this, ad, (byte) 3));
                    }
                }
                String str3 = ad.g;
                if (str3 != null) {
                    M.b(2131232096, str3, new qo7(this, ad, (byte) 0), false);
                }
                String str4 = ad.h;
                if (str4 != null) {
                    M.b(2131232193, str4, new qo7(this, ad, (byte) 1), false);
                }
                L.b(2131232096, xd6.M0(2131744897, null), new b10(L, M, (byte) 6), false);
                L.k();
                L.b(2131232111, xd6.M0(2131751724, null), new qo7(this, ad, (byte) 2), false);
                L.b(2131232193, xd6.M0(2131754939, null), new ko7(this, (byte) 3), false);
                if (tL_sponsoredMessage.can_report) {
                    L.b(2131232076, xd6.M0(2131745949, null), new Runnable(this) {
                        public final ep7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            fp7 fp7Var = ad;
                            jw5 jw5Var = L;
                            ep7 ep7Var = this.b;
                            switch (b) {
                                case 0:
                                    jw5Var.v();
                                    ep7Var.L0(fp7Var);
                                    return;
                                default:
                                    ep7Var.F0(jw5Var, fp7Var);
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
                int M2 = hl.M(48.0f);
                if (tL_sponsoredMessage.can_report) {
                    i = 4;
                } else {
                    i = 3;
                }
                int M3 = hl.M(16.0f) + hl.M(8.0f) + (M2 * i);
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                int s0 = s0() + iArr[1];
                int M4 = hl.M(72.0f) + ((this.fragmentView.getRootView().getHeight() - iArr[1]) - this.fragmentView.getHeight()) + this.G;
                int width = ca4Var.getWidth();
                float f = width;
                float x = uv6.x((((this.fragmentView.getRootView().getHeight() - s0) - M4) - M3) - hl.M(16.0f), ca4Var.getHeight(), (width - hl.M(16.0f)) / f, 0.3f);
                float M5 = hl.M(22.0f) / x;
                v0();
                L.Z(new zo7(M5, x, getThemedColor(xrb.d6)));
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
                xu8 xu8Var = this.H;
                float f3 = 0.0f;
                float f4 = 1.0f;
                if (z) {
                    if (y0) {
                        if (xu8Var.getVisibility() != 0) {
                            this.H.setAlpha(0.0f);
                            this.H.setScaleX(0.7f);
                            this.H.setScaleY(0.7f);
                            this.H.setTranslationY(hl.M(10.0f));
                        }
                        this.H.setVisibility(0);
                        this.H.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(v43.h).withEndAction(null).start();
                    } else {
                        xu8Var.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(hl.M(10.0f)).setDuration(320L).setInterpolator(v43.h).withEndAction(new ko7(this, (byte) 4)).start();
                    }
                } else {
                    if (y0) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    xu8Var.setAlpha(f);
                    xu8 xu8Var2 = this.H;
                    if (y0) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.7f;
                    }
                    xu8Var2.setScaleX(f2);
                    xu8 xu8Var3 = this.H;
                    if (!y0) {
                        f4 = 0.7f;
                    }
                    xu8Var3.setScaleY(f4);
                    xu8 xu8Var4 = this.H;
                    if (!y0) {
                        f3 = hl.M(10.0f);
                    }
                    xu8Var4.setTranslationY(f3);
                    xu8 xu8Var5 = this.H;
                    if (y0) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    xu8Var5.setVisibility(i);
                }
            }
            this.H.setEnabled(!this.f);
            this.I.setLoading(this.f);
            this.I.c(this.d.size(), z);
            this.H.setContentDescription(xd6.M0(2131747975, null) + ", " + hashSet.size());
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.H.getLayoutParams();
            layoutParams.bottomMargin = hl.M(72.0f) + this.G;
            this.H.setLayoutParams(layoutParams);
        }
        int i2 = 0;
        while (true) {
            bp7[] bp7VarArr = this.b;
            if (i2 < bp7VarArr.length) {
                bp7 bp7Var = bp7VarArr[i2];
                if (bp7Var.f != null && bp7Var.f.getPaddingBottom() != (t0 = t0(i2))) {
                    ap7 ap7Var = bp7Var.f;
                    ap7Var.setPadding(0, ap7Var.getPaddingTop(), 0, t0);
                    ViewGroup viewGroup = bp7Var.i;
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
        p59 p59Var;
        kpa kpaVar = this.L;
        if (kpaVar != null) {
            if (this.T) {
                i = 2131747988;
            } else {
                i = 2131747985;
            }
            kpaVar.setContentDescription(xd6.M0(i, null));
            s59 iconView = this.L.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.e0 == null) {
                p59 p59Var2 = new p59(2131624090, hl.M(24.0f), hl.M(24.0f));
                p59Var2.M(iconView);
                p59Var2.E(true);
                p59Var2.h = true;
                p59Var2.F(0);
                this.e0 = p59Var2;
                p59 p59Var3 = new p59(2131624087, hl.M(24.0f), hl.M(24.0f));
                p59Var3.M(iconView);
                p59Var3.E(true);
                p59Var3.h = true;
                p59Var3.F(0);
                this.f0 = p59Var3;
            }
            if (this.T) {
                p59Var = this.f0;
            } else {
                p59Var = this.e0;
            }
            if (z && (Build.VERSION.SDK_INT < 26 || ValueAnimator.areAnimatorsEnabled())) {
                this.e0.H(0);
                this.f0.H(0);
                iconView.setImageDrawable(p59Var);
                p59Var.start();
                return;
            }
            p59Var.stop();
            p59Var.I(p59Var.e[0] - 1, false, false);
            iconView.setImageDrawable(p59Var);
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new co5(this, (byte) 12));
        jpa u = this.simpleActionBar.u();
        this.S = u;
        if (this.T) {
            i = 2131232455;
        } else {
            i = 2131232456;
        }
        this.L = u.a(1, i);
        c1(false);
        FrameLayout i46Var = new i46((byte) 5, context, this);
        fp6 fp6Var = new fp6(this, (byte) 17);
        WeakHashMap weakHashMap = hlc.a;
        zkc.i(i46Var, fp6Var);
        int i2 = xrb.d6;
        vsb.h(i2, getResourceProvider(), i46Var);
        this.fragmentView = i46Var;
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        kr1 kr1Var = new kr1((byte) 4, context, this);
        this.w = kr1Var;
        kr1Var.setAllowDisallowInterceptTouch(false);
        this.w.setAdapter(new bn0((byte) 3, context, this));
        i46Var.addView(this.w, rwe.e(-1, -1, 119));
        bp7[] bp7VarArr = this.b;
        bp7VarArr[2].f = o0(context, 2);
        bp7VarArr[2].f.setAlpha(0.0f);
        bp7VarArr[2].f.setVisibility(8);
        i46Var.addView(bp7VarArr[2].f, rwe.c(-1.0f, -1));
        eg0 baseSimpleGlass = getBaseSimpleGlass();
        kr1 kr1Var2 = this.w;
        cpa cpaVar = this.simpleActionBar;
        trb trbVar = this.resourceProvider;
        baseSimpleGlass.m = i46Var;
        baseSimpleGlass.n = kr1Var2;
        baseSimpleGlass.a.c(kr1Var2);
        baseSimpleGlass.j(i46Var, cpaVar, trbVar);
        this.simpleActionBar.setButtonsGlassColorProvider(cyd.n(this.resourceProvider));
        getBaseSimpleGlass().o = new dg0(this, i46Var, (byte) 7);
        getBaseSimpleGlass().n = null;
        vo7 vo7Var = new vo7(this, context);
        this.K = vo7Var;
        vo7Var.setImportantForAccessibility(2);
        i46Var.addView(this.K, i46Var.indexOfChild(this.simpleActionBar), rwe.e(-1, 0, 48));
        sj3 sj3Var = new sj3(context, this.resourceProvider, (byte) 1);
        sj3Var.setPadding(hl.M(4.0f), hl.M(4.0f), hl.M(4.0f), hl.M(4.0f));
        sj3Var.setPivotX(0.0f);
        sj3Var.setPivotY(0.0f);
        String M0 = xd6.M0(2131745556, null);
        l7 l7Var = sj3Var.r;
        l7Var.setHint(M0);
        l7Var.setContentDescription(xd6.M0(2131745556, null));
        jl0 c = getBaseSimpleGlass().c.c(sj3Var, null, false);
        c.q(cyd.n(this.resourceProvider));
        sj3Var.setupBlurredBackground(c);
        sj3Var.setBlurredBackgroundVisibility(0.0f);
        l7Var.setOnFocusChangeListener(new ts0(this, (byte) 15));
        sj3Var.setCloseButtonOnClickListener(new ko7(this, (byte) 6));
        sj3Var.setCloseButtonHideDuration(80L);
        l7Var.addTextChangedListener(new xj6(this, (byte) 3));
        this.y = sj3Var;
        i46Var.addView(sj3Var, i46Var.indexOfChild(this.K), rwe.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        ?? ih4Var = new ih4(context, this.resourceProvider);
        jl0 c2 = getBaseSimpleGlass().c.c(ih4Var, null, false);
        c2.q(cyd.r(this.resourceProvider));
        c2.s(hl.M(18.0f));
        c2.r(hl.M(6.666f));
        ih4Var.setBlurredBackground(c2);
        ih4Var.setPadding(0, hl.M(7.0f), 0, hl.M(7.0f));
        ih4Var.setDelegate(new yj3(this, (byte) 23));
        ih4Var.a(0, 0, xd6.M0(2131747984, null));
        ih4Var.a(1, 1, xd6.M0(2131754355, null));
        ih4Var.G.setItemAnimator(null);
        ih4Var.J.f();
        ih4Var.j(1.0f, 0);
        this.x = ih4Var;
        this.simpleActionBar.addView((View) ih4Var, rwe.e(-2, -2, 1));
        g15 g15Var = new g15();
        this.a = g15Var;
        g15Var.a(getThemedColor(i2));
        ll0 ll0Var = new ll0(g15Var, g15Var, g15Var);
        xu8 xu8Var = new xu8(context);
        this.H = xu8Var;
        jl0 c3 = ll0Var.c(xu8Var, new cl0(i2, this.resourceProvider), false);
        c3.r(hl.M(8.0f));
        c3.s(hl.M(22.0f));
        this.H.setBackground(c3);
        c3f.b(this.H, 0.02f, 1.2f);
        d51 d51Var = new d51(this.resourceProvider, context, true);
        this.I = d51Var;
        d51Var.setUseWrapContent(true);
        this.I.setPadding(hl.M(16.0f), 0, hl.M(16.0f), 0);
        this.I.setRoundRadius(19);
        this.I.i(xd6.M0(2131747975, null), false, true);
        this.I.setShowZero(true);
        this.I.setStateListAnimator(null);
        this.H.addView(this.I, rwe.e(-2, -1, 17));
        this.H.setOnClickListener(new so7(this, (byte) 1));
        i46Var.addView(this.H, rwe.e(-2, 60, 81));
        b1(false);
        H0();
        setBulletinDelegate(new s10(this, (byte) 13));
        return i46Var;
    }

    public final void d1(int i) {
        bp7 bp7Var;
        int e1;
        String str;
        bp7 bp7Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        ap7 ap7Var = bp7Var2.f;
        int i2 = 0;
        while (ap7Var != null && i2 < ap7Var.getChildCount()) {
            View childAt = ap7Var.getChildAt(i2);
            if (childAt instanceof ra4) {
                ra4 ra4Var = (ra4) childAt;
                if (ra4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    a77 message = ra4Var.getMessage();
                    float y = childAt.getY() + ap7Var.getTranslationY();
                    hb4 hb4Var = (hb4) bp7Var2.d.get(Q0(message.k));
                    long B0 = a77.B0(message.k);
                    Integer num = (Integer) bp7Var2.e.get(Q0(message.k));
                    if (num != null) {
                        e1 = num.intValue();
                    } else {
                        e1 = message.e1();
                    }
                    int i3 = e1;
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = ap7Var.getPaddingTop();
                    bp7Var = bp7Var2;
                    float height2 = ap7Var.getHeight() - Math.max(ap7Var.getPaddingBottom(), this.O);
                    if (hb4Var == null) {
                        hb4Var = j0;
                    }
                    a77 message2 = ra4Var.getMessage();
                    if (!A0(i, message2)) {
                        str = "card";
                    } else {
                        cp7 cp7Var = (cp7) this.W.get(N0(i, message2));
                        if (ra4Var.M && ra4Var.b0 > ra4Var.c0 && (cp7Var == null || cp7Var.b < 1.0f)) {
                            str = "cut";
                        } else {
                            str = "whole";
                        }
                    }
                    ib4 a = tpe.a(B0, i3, j, y, height, paddingTop, height2, new hb4(hb4Var.a, hb4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    bp7Var2 = bp7Var;
                }
            }
            bp7Var = bp7Var2;
            i2++;
            bp7Var2 = bp7Var;
        }
        this.Y[i].a.d(arrayList);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z = true;
        if (i == lq7.Q) {
            I0(1, true);
        } else if (i == 1) {
            long longValue = ((Long) objArr[0]).longValue();
            if (!((Boolean) objArr[2]).booleanValue() && ((Integer) objArr[3]).intValue() == 0 && longValue < 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-longValue));
                if (gd2.V(M0) && !gd2.r0(M0)) {
                    bp7 bp7Var = this.b[1];
                    if (bp7Var.l) {
                        if (!bp7Var.k || !bp7Var.p) {
                            ArrayList arrayList = (ArrayList) objArr[1];
                            ap7 ap7Var = bp7Var.f;
                            if (ap7Var == null || ap7Var.canScrollVertically(-1)) {
                                z = false;
                            }
                            int size = arrayList.size();
                            int i3 = 0;
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj = arrayList.get(i4);
                                i4++;
                                TLRPC.Message message = ((a77) obj).k;
                                if (message != null && message.id > 0 && !(message instanceof TLRPC.TL_messageService) && f0(bp7Var, message, 0)) {
                                    i3++;
                                }
                            }
                            if (i3 > 0) {
                                a1(bp7Var);
                                if (z) {
                                    bp7Var.f.y0(0);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final gp7 e0(int i) {
        boolean z;
        if (i >= 0) {
            gp7[] gp7VarArr = this.d0;
            if (i < gp7VarArr.length) {
                if (gp7VarArr[i] == null) {
                    int i2 = this.currentAccount;
                    if (i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    gp7VarArr[i] = new gp7(i2, z);
                }
                return gp7VarArr[i];
            }
            return null;
        }
        return null;
    }

    public final void e1() {
        kr1 kr1Var;
        int i;
        int i2;
        float f;
        if (this.y != null && (kr1Var = this.w) != null) {
            int currentPosition = kr1Var.getCurrentPosition();
            float positionAnimated = this.w.getPositionAnimated();
            float f2 = currentPosition;
            float abs = Math.abs(positionAnimated - f2);
            if (positionAnimated > f2) {
                i = currentPosition + 1;
            } else {
                i = currentPosition - 1;
            }
            float S1 = hl.S1(V0(currentPosition), V0(i), abs);
            float s0 = (s0() - hl.M(9.0f)) - S1;
            float u0 = u0();
            this.y.setTranslationY(hl.S1(s0, u0, this.E));
            this.w.setTranslationY((u0 - s0) * this.E);
            float S12 = hl.S1(1.0f - (S1 / hl.M(48.0f)), 1.0f, this.E);
            this.y.setAlpha(S12);
            sj3 sj3Var = this.y;
            int i3 = 4;
            if (S12 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            sj3Var.setVisibility(i2);
            this.y.setBlurredBackgroundVisibility(this.E);
            sj3 sj3Var2 = this.y;
            if (this.E > 0.0f) {
                f = hl.M(1.0f);
            } else {
                f = 0.0f;
            }
            sj3Var2.setTranslationZ(f);
            float f3 = 1.0f - this.E;
            uo7 uo7Var = this.x;
            if (uo7Var != null) {
                uo7Var.setAlpha(f3);
            }
            jpa jpaVar = this.S;
            if (jpaVar != null) {
                jpaVar.setAlpha(f3);
                jpa jpaVar2 = this.S;
                if (f3 > 0.0f) {
                    i3 = 0;
                }
                jpaVar2.setVisibility(i3);
                this.simpleActionBar.setMenuPillAlpha(f3);
            }
        }
    }

    public final boolean f0(bp7 bp7Var, TLRPC.Message message, int i) {
        int i2 = 0;
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = a77.B0(message) + ":" + message.id;
            HashSet hashSet = bp7Var.b;
            ArrayList arrayList = bp7Var.a;
            if (hashSet.add(str)) {
                a77 a77Var = new a77(this.currentAccount, message, false, false);
                if (bp7Var == this.b[2]) {
                    a77Var.J5(this.Q, true);
                }
                HashMap hashMap = bp7Var.e;
                String Q0 = Q0(message);
                int i3 = message.id;
                Integer num = (Integer) hashMap.get(Q0);
                if (num == null || i3 < num.intValue()) {
                    hashMap.put(Q0, Integer.valueOf(i3));
                }
                if (message.grouped_id != 0) {
                    long B0 = a77.B0(a77Var.k);
                    long j = a77Var.k.grouped_id;
                    while (true) {
                        IdentityHashMap identityHashMap = bp7Var.c;
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        if (obj instanceof a77) {
                            a77 a77Var2 = (a77) obj;
                            TLRPC.Message message2 = a77Var2.k;
                            if (message2.grouped_id == j && a77.B0(message2) == B0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(a77Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = se4.u(a77Var2);
                                }
                                arrayList2.add(a77Var);
                                Collections.sort(arrayList2, new lb6((byte) 29));
                                if (TextUtils.isEmpty(a77Var2.k.message) && !TextUtils.isEmpty(a77Var.k.message)) {
                                    identityHashMap.remove(a77Var2);
                                    arrayList.set(i2, a77Var);
                                } else {
                                    a77Var = a77Var2;
                                }
                                identityHashMap.put(a77Var, arrayList2);
                                return true;
                            }
                        }
                        i2++;
                    }
                }
                if (i < 0) {
                    arrayList.add(a77Var);
                    return true;
                }
                arrayList.add(i, a77Var);
                return true;
            }
        }
        return false;
    }

    public final void i0(jb4 jb4Var, boolean z, String str) {
        boolean z2;
        if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a0.a(jb4Var, z, z2);
        gb4.c(this.currentAccount, jb4Var, str);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final j15 j() {
        return getBaseSimpleGlass().c();
    }

    public final void j0(int i) {
        this.h0[i] = -1;
        bp7 bp7Var = this.b[i];
        Iterator it = this.g0.entrySet().iterator();
        while (it.hasNext()) {
            dp7 dp7Var = (dp7) ((Map.Entry) it.next()).getValue();
            if (dp7Var.c == i) {
                ArrayList arrayList = bp7Var.a;
                a77 a77Var = dp7Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        if (arrayList.get(i2) == a77Var) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(dp7Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void k0() {
        sj3 sj3Var = this.y;
        if (sj3Var != null && this.M) {
            sj3Var.post(new qg7(sj3Var, (byte) 8));
            this.y.r.getText().clear();
            hl.u1(this.y.r);
            this.y.r.clearFocus();
            this.y.setCloseButtonVisible(false);
            Y0(false);
        }
    }

    public final void l0(String str) {
        if (hl.g(str)) {
            e31.b0(this).i(xd6.M0(2131743839, null)).j();
        }
    }

    public final FrameLayout m0(Context context, int i) {
        int i2;
        int i3;
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(hl.M(24.0f), hl.M(24.0f), hl.M(24.0f), hl.M(24.0f));
        frameLayout.addView(linearLayout, rwe.e(-1, -2, 17));
        de0 de0Var = new de0(context);
        linearLayout.addView(de0Var, rwe.r(130, 130, 1));
        qu6.d0(this.currentAccount).f2(de0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        if (i == 1) {
            i2 = 2131747990;
        } else if (i == 2) {
            i2 = 2131747991;
        } else {
            i2 = 2131747992;
        }
        textView.setText(xd6.M0(i2, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(hl.o());
        vsb.X(textView, xrb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView m = tn8.m(linearLayout, textView, rwe.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        if (i == 1) {
            i3 = 2131747993;
        } else if (i == 2) {
            i3 = 2131747994;
        } else {
            i3 = 2131747995;
        }
        m.setText(xd6.M0(i3, null));
        m.setTextSize(14.0f);
        vsb.X(m, xrb.y6, getResourceProvider());
        m.setGravity(17);
        linearLayout.addView(m, rwe.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final bh2 n0(Context context) {
        ?? imageView = new ImageView(context);
        imageView.f(2131624317, 130, 130, null);
        imageView.d();
        TextView textView = new TextView(context);
        textView.setText(xd6.M0(2131745520, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(hl.o());
        vsb.X(textView, xrb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(xd6.M0(2131745527, null));
        textView2.setTextSize(14.0f);
        vsb.X(textView2, xrb.y6, getResourceProvider());
        textView2.setGravity(17);
        bh2 bh2Var = new bh2(context, textView, textView2, imageView);
        bh2Var.setOrientation(1);
        bh2Var.setGravity(17);
        bh2Var.setPadding(hl.M(24.0f), hl.M(12.0f), hl.M(24.0f), hl.M(12.0f));
        bh2Var.addView((View) imageView, rwe.t(130, 130, 1, 0, 0, 0, 16));
        bh2Var.addView(textView, rwe.o(-1, -2));
        bh2Var.addView(textView2, rwe.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return bh2Var;
    }

    @Override
    public final void o(a7d a7dVar) {
        int i = a7dVar.a.f(8).d;
        if (this.O == i) {
            return;
        }
        this.O = i;
        b1(false);
    }

    public final ap7 o0(Context context, int i) {
        bp7 bp7Var = this.b[i];
        ap7 ap7Var = new ap7(this, context, i, new f(this, i, bp7Var, context, (byte) 7), new bf(this, i, bp7Var, (byte) 10), new wg(this, i, (byte) 16));
        ap7Var.setClipToPadding(false);
        ap7Var.setPadding(0, s0(), 0, t0(i));
        ap7Var.j(new wo7(this, i, ap7Var, bp7Var));
        this.glassEngine.b(ap7Var);
        return ap7Var;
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
        getNotificationCenter().b(this, lq7.Q);
        getNotificationCenter().b(this, 1);
        while (true) {
            fb4[] fb4VarArr = this.Y;
            if (i >= fb4VarArr.length) {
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
            fb4VarArr[i] = new fb4(i2, str);
            i++;
        }
        hl.e3(this.Z, 100L);
        String i3 = gb4.i(this.currentAccount);
        if (i3 != null) {
            gb4.e.postRunnable(new bv2(i3, (byte) 1));
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        fb4[] fb4VarArr;
        bp7[] bp7VarArr;
        HashMap hashMap = this.g0;
        for (dp7 dp7Var : hashMap.values()) {
            getFileLoader().f(dp7Var.b);
        }
        hashMap.clear();
        x0();
        this.h = true;
        hl.r(this.Z);
        pb4 pb4Var = this.a0;
        pb4Var.e &= pb4Var.d;
        pb4Var.b();
        for (fb4 fb4Var : this.Y) {
            fb4Var.a.b(false);
            fb4Var.a();
        }
        pta ptaVar = this.U.c;
        if (ptaVar != null) {
            ptaVar.d();
        }
        for (cp7 cp7Var : this.V.values()) {
            pta ptaVar2 = cp7Var.c;
            if (ptaVar2 != null) {
                ptaVar2.d();
            }
        }
        for (cp7 cp7Var2 : this.W.values()) {
            pta ptaVar3 = cp7Var2.c;
            if (ptaVar3 != null) {
                ptaVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.remove(this);
        }
        ko7 ko7Var = this.R;
        if (ko7Var != null) {
            hl.r(ko7Var);
        }
        getNotificationCenter().n(this, lq7.Q);
        getNotificationCenter().n(this, 1);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (bp7 bp7Var : this.b) {
            mo7 mo7Var = bp7Var.t;
            if (mo7Var != null) {
                hl.r(mo7Var);
                bp7Var.t.run();
            }
            bp7Var.f = null;
            bp7Var.g = null;
            bp7Var.h = null;
            bp7Var.i = null;
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            g15 g15Var = this.a;
            if (g15Var != null) {
                g15Var.a(getThemedColor(xrb.d6));
            }
            sj3 sj3Var = this.y;
            if (sj3Var != null) {
                sj3Var.updateColors();
            }
        } catch (Exception e) {
            ed4.g(e, true);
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
        tb tbVar = this.i0;
        if (tbVar != null && tbVar.getVisibility() == 0) {
            tb tbVar2 = this.i0;
            if (z) {
                f = 1.0f - f;
            }
            tbVar2.setAlpha(f);
        }
    }

    public final jb4 p0(int i, a77 a77Var, String str, String str2) {
        long j;
        int e1;
        String str3;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-a77.B0(a77Var.k)));
        long B0 = a77.B0(a77Var.k);
        if (M0 != null && !M0.min) {
            j = M0.access_hash;
        } else {
            j = 0;
        }
        bp7[] bp7VarArr = this.b;
        Integer num = (Integer) bp7VarArr[i].e.get(Q0(a77Var.k));
        if (num != null) {
            e1 = num.intValue();
        } else {
            e1 = a77Var.e1();
        }
        if (i == 2) {
            str3 = "search";
        } else if (i == 1) {
            str3 = "added";
        } else {
            str3 = "feed";
        }
        return new jb4(B0, j, e1, str, str2, str3, (hb4) bp7VarArr[i].d.get(Q0(a77Var.k)), gb4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final LinearLayout q0(int i, Runnable runnable, Runnable runnable2) {
        boolean z;
        int i2;
        int i3;
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(hl.M(220.0f));
        linearLayout.setMinimumHeight(hl.M(64.0f));
        int themedColor = getThemedColor(xrb.F8);
        int themedColor2 = getThemedColor(xrb.E8);
        int themedColor3 = getThemedColor(xrb.I5);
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
            linearLayout2.addView(imageView, rwe.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            if (z) {
                i3 = 2131747983;
            } else {
                i3 = 2131747978;
            }
            textView.setText(xd6.M0(i3, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, rwe.t(-2, -2, 1, 0, 3, 0, 0));
            float M = hl.M(i);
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
            linearLayout2.setOnClickListener(new sw2(z, runnable, runnable2, (byte) 2));
            linearLayout.addView(linearLayout2, rwe.l(1.0f, 0, -1));
        }
        return linearLayout;
    }

    public final void r0(int i, a77 a77Var, ArrayList arrayList) {
        String sb;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-a77.B0(a77Var.k)));
        if (TextUtils.isEmpty(gd2.K(M0, false))) {
            sb = null;
        } else {
            String K = gd2.K(getMessagesController().M0(Long.valueOf(-a77.B0(a77Var.k))), false);
            String k = b00.k(new StringBuilder("https://"), getMessagesController().N2, "/");
            if (!TextUtils.isEmpty(K)) {
                StringBuilder p = tn8.p(k, K, "/");
                p.append(a77Var.e1());
                sb = p.toString();
            } else {
                StringBuilder l = b00.l(k, "c/");
                l.append(-a77.B0(a77Var.k));
                l.append("/");
                l.append(a77Var.e1());
                sb = l.toString();
            }
        }
        dia diaVar = new dia(getParentActivity(), arrayList, null, gd2.V(M0), sb, false, this.resourceProvider);
        diaVar.n2 = new kp(this, i, a77Var, (byte) 11);
        showDialog(diaVar);
    }

    public final int s0() {
        int i;
        cpa cpaVar = this.simpleActionBar;
        if (cpaVar == null) {
            return a.getCurrentActionBarHeight();
        }
        if (cpaVar.getOccupyStatusBar()) {
            i = hl.m;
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
        int M = hl.M(i2 + 72) + i3;
        if (i == 2) {
            return Math.max(M, this.O);
        }
        return M;
    }

    @Override
    public final void u() {
        int i;
        bp7 bp7Var;
        ap7 ap7Var;
        if (this.N) {
            i = 2;
        } else {
            kr1 kr1Var = this.w;
            if (kr1Var != null) {
                i = kr1Var.getCurrentPosition();
            } else {
                i = -1;
            }
        }
        if (i >= 0 && (ap7Var = (bp7Var = this.b[i]).f) != null) {
            if (ap7Var.f3.K0() < 2) {
                bp7Var.f.B0(0);
                return;
            }
            this.X[i] = null;
            my6 my6Var = bp7Var.g;
            if (my6Var == null) {
                ap7 ap7Var2 = bp7Var.f;
                my6Var = new my6(ap7Var2, ap7Var2.f3);
                bp7Var.g = my6Var;
            }
            my6Var.l(1);
            bp7Var.g.k(0, 0, false, false);
        }
    }

    public final int u0() {
        int i;
        cpa cpaVar = this.simpleActionBar;
        if (cpaVar != null && cpaVar.getOccupyStatusBar()) {
            i = hl.m;
        } else {
            i = 0;
        }
        return ((a.getCurrentActionBarHeight() - hl.M(48.0f)) / 2) + i;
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
        tb tbVar = this.i0;
        if (tbVar != null && tbVar.getVisibility() == 0) {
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

    @Override
    public final j15 z() {
        return getBaseSimpleGlass().d();
    }

    public final boolean z0() {
        if (!this.U.b()) {
            for (cp7 cp7Var : this.V.values()) {
                if (cp7Var.b()) {
                    return true;
                }
            }
            for (cp7 cp7Var2 : this.W.values()) {
                if (cp7Var2.b()) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    @Override
    public final void v() {
    }
}
