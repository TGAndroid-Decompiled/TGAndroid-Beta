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
public final class o08 extends e implements ow6, r28, eod {
    public static final ti4 J0 = new ti4(null, 0, null);
    public int A0;
    public boolean B0;
    public boolean C0;
    public int D0;
    public ss5 E0;
    public final HashMap F0;
    public final int[] G0;
    public rp3 H;
    public wb H0;
    public float I;
    public jo0 I0;
    public ValueAnimator J;
    public int K;
    public s79 L;
    public d81 M;
    public Boolean N;
    public e08 O;
    public c4b P;
    public boolean Q;
    public boolean R;
    public int S;
    public int T;
    public String U;
    public oz7 V;
    public b4b W;
    public boolean X;
    public final l08 Y;
    public final HashMap Z;
    public fb5 a;
    public final HashMap a0;
    public final k08[] b;
    public final g08[] b0;
    public final ArrayList c;
    public final ri4[] c0;
    public final HashSet d;
    public final oz7 d0;
    public final HashSet e;
    public final cj4 e0;
    public boolean f;
    public String f0;
    public boolean g0;
    public boolean h;
    public int h0;
    public long i0;
    public boolean j0;
    public int k0;
    public boolean l0;
    public boolean m0;
    public boolean n;
    public byte n0;
    public final HashSet o0;
    public final HashSet p0;
    public int q0;
    public boolean r;
    public boolean r0;
    public boolean s;
    public HashSet s0;
    public final w18 t0;
    public boolean u0;
    public boolean v0;
    public int w;
    public final HashSet w0;
    public eu1 x;
    public final q08[] x0;
    public c08 y;
    public vi9 y0;
    public vi9 z0;

    public o08() {
        super(null);
        float f;
        this.b = new k08[]{new k08(), new k08(), new k08()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.w = xwa.S0;
        this.U = "";
        boolean z = cq7.g1().getBoolean("news_expanded", false);
        this.X = z;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.Y = new l08(this, f, f);
        this.Z = new HashMap();
        this.a0 = new HashMap();
        this.b0 = new g08[3];
        this.c0 = new ri4[3];
        this.d0 = new oz7(this, (byte) 12);
        this.e0 = new cj4(new fv3((byte) 28), new ng3(si4.i(this.currentAccount), (byte) 1));
        this.h0 = -1;
        this.o0 = new HashSet();
        this.p0 = new HashSet();
        this.q0 = 1;
        this.t0 = new w18(this.currentAccount, new pz7(this, (byte) 5));
        this.w0 = new HashSet();
        this.x0 = new q08[2];
        this.A0 = -1;
        this.D0 = -1;
        this.F0 = new HashMap();
        this.G0 = new int[]{-1, -1, -1};
    }

    public static String I1(int i, qh7 qh7Var) {
        return i + "_" + qh7.E0(qh7Var.k) + "_" + qh7Var.i1();
    }

    public static String M1(TLRPC.Message message) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(qh7.E0(message));
        sb.append(":");
        if (message.grouped_id != 0) {
            valueOf = "g" + message.grouped_id;
        } else {
            valueOf = Integer.valueOf(message.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static String N1(k08 k08Var, int i) {
        ArrayList arrayList = k08Var.a;
        HashSet hashSet = k08Var.b;
        qh7 qh7Var = (qh7) arrayList.remove(i);
        ArrayList arrayList2 = (ArrayList) k08Var.c.remove(qh7Var);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                qh7 qh7Var2 = (qh7) obj;
                if (qh7Var2 != null && qh7Var2.k != null) {
                    hashSet.remove(qh7.E0(qh7Var2.k) + ":" + qh7Var2.k.id);
                }
            }
        } else {
            hashSet.remove(qh7.E0(qh7Var.k) + ":" + qh7Var.k.id);
        }
        String M1 = M1(qh7Var.k);
        k08Var.d.remove(M1);
        k08Var.e.remove(M1);
        return M1;
    }

    public static boolean W0(k08 k08Var) {
        ArrayList arrayList = k08Var.a;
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

    public static boolean X0(k08 k08Var) {
        ArrayList arrayList = k08Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof qh7) {
                return true;
            }
        }
        return false;
    }

    public static float Z0(View view, float f) {
        int height;
        if (view instanceof vh4) {
            vh4 vh4Var = (vh4) view;
            if (f < 0.0f) {
                f = vh4Var.getProgress();
            }
            height = cn.Y1(Math.max(0.0f, Math.min(1.0f, f)), vh4Var.k0, vh4Var.l0);
        } else if (view instanceof eh4) {
            eh4 eh4Var = (eh4) view;
            if (f < 0.0f) {
                f = eh4Var.getProgress();
            }
            int i = eh4Var.V.p;
            int i2 = eh4Var.W.p;
            return (1.0f - eh4Var.j0) * cn.Y1(Math.max(0.0f, Math.min(1.0f, f)), i, i2);
        } else {
            height = view.getHeight();
        }
        return height;
    }

    public static boolean d1(TL_feed.FeedPosition feedPosition, TL_feed.FeedPosition feedPosition2) {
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

    public static void f2(k08 k08Var) {
        ArrayList arrayList = k08Var.a;
        int i = 0;
        int i2 = 0;
        while (i < arrayList.size()) {
            if ((arrayList.get(i) instanceof qh7) && (i2 = i2 + 1) > 300) {
                N1(k08Var, i);
                i--;
            }
            i++;
        }
    }

    public static z6c h0(o08 o08Var) {
        return o08Var.resourceProvider;
    }

    public static z6c i0(o08 o08Var) {
        return o08Var.resourceProvider;
    }

    public static void o0(ii4 ii4Var, int i, HashSet hashSet) {
        String lowerCase;
        ArrayList arrayList = ii4Var.i;
        String l = w18.l(i);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(l);
        String l2 = w18.l(i);
        ArrayList arrayList3 = new ArrayList();
        ArrayList o = yoc.o(l2);
        int size = o.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = o.get(i3);
            i3++;
            String i4 = w18.i(((qoc) obj).a);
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
            String H0 = onc.H0(str3);
            if (H0 == null) {
                H0 = str3;
            }
            arrayList.add(new gi4(H0, str3, null));
            if (str3.equals(l) || hashSet.contains(str3)) {
                ii4Var.j.add(str3);
            }
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(uo6.M0(2131747830, null).concat(" ￼"));
        nr2 nr2Var = new nr2(2131232464, 2);
        nr2Var.c(cn.M(12.0f));
        spannableStringBuilder.setSpan(nr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        arrayList.add(new gi4(spannableStringBuilder, "more", null));
    }

    public static void q0(ViewGroup viewGroup, boolean z) {
        float f;
        r17 r17Var;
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
        ViewPropertyAnimator interpolator = animate.alpha(f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(k93.h);
        if (z) {
            r17Var = null;
        } else {
            r17Var = new r17(viewGroup, (byte) 24);
        }
        interpolator.withEndAction(r17Var).start();
    }

    public static void w0(k08 k08Var, List list, ti4 ti4Var) {
        HashMap hashMap = k08Var.d;
        if (ti4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(M1(message))) {
                    hashMap.put(M1(message), ti4Var);
                }
            }
        }
    }

    public final g08 A0(int i) {
        int U;
        j08 j08Var = this.b[i].h;
        if (j08Var != null && j08Var.getChildCount() != 0 && j08Var.canScrollVertically(-1)) {
            float height = (j08Var.getHeight() - j08Var.getPaddingBottom()) / 2.0f;
            for (int i2 = 0; i2 < j08Var.getChildCount(); i2++) {
                View childAt = j08Var.getChildAt(i2);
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

    public final void A1(int i) {
        if (!this.h) {
            if (i != 0) {
                if (i == 1) {
                    k08[] k08VarArr = this.b;
                    k08 k08Var = k08VarArr[1];
                    if (!k08Var.E) {
                        k08Var.G = true;
                        return;
                    }
                    k08Var.G = false;
                    if (X0(k08Var) && !k08Var.t && !k08Var.F) {
                        k08 k08Var2 = k08VarArr[1];
                        k08Var2.F = true;
                        TLMethod_feed_getFeed tLMethod_feed_getFeed = new TLMethod_feed_getFeed();
                        tLMethod_feed_getFeed.limit = 30;
                        tLMethod_feed_getFeed.offset_position = null;
                        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_feed_getFeed, new ao7(this, k08Var2, (byte) 2)), this.classGuid);
                        return;
                    }
                    return;
                }
                return;
            }
            G1();
        }
    }

    public final void B0(int i, qh7 qh7Var) {
        String j;
        String str;
        boolean z;
        int i2;
        TLRPC.Message message;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        w18 w18Var = this.t0;
        if (i == 0 && qh7Var != null && w18Var.k(qh7Var.k) == 2 && (j = w18Var.j(qh7Var.k)) != null && !"?".equals(j)) {
            yoc yocVar = getMessagesController().o4;
            String l = w18.l(this.currentAccount);
            yocVar.getClass();
            StringBuilder sb = new StringBuilder("opened ");
            String str2 = null;
            if (qh7Var == null) {
                str = null;
            } else {
                str = qh7.E0(qh7Var.k) + "_" + qh7Var.i1();
            }
            jz6.w(sb, str, " ", j, ">");
            sb.append(l);
            sb.append(" text=");
            if (qh7Var != null && qh7Var.k.translatedText != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append(" tlang=");
            if (qh7Var != null) {
                str2 = qh7Var.k.translatedToLanguage;
            }
            sb.append(str2);
            sb.append(" edit=");
            if (qh7Var == null) {
                i2 = 0;
            } else {
                i2 = qh7Var.k.edit_date;
            }
            sb.append(i2);
            Log.d("NEWSTR", sb.toString());
            if (qh7Var != null && qh7Var.k != null && !TextUtils.isEmpty(j) && !TextUtils.isEmpty(l) && !j.equals(l) && (tL_textWithEntities = (message = qh7Var.k).translatedText) != null && !TextUtils.isEmpty(tL_textWithEntities.text) && l.equals(message.translatedToLanguage)) {
                long E0 = qh7.E0(qh7Var.k);
                ?? obj = new Object();
                obj.a = message.edit_date;
                obj.b = j;
                obj.c = l;
                obj.d = message.translatedText;
                synchronized (yocVar.w) {
                    yocVar.w.put(E0 + "_" + message.id, obj);
                }
                Log.d("NEWSTR", "premium=" + yocVar.getUserConfig().p() + " chatTr=" + yocVar.r() + " avail=" + yocVar.v(E0) + " hasSetting=" + yocVar.a.indexOfKey(E0) + " hidden=" + yocVar.z(E0) + " restricted=" + yocVar.w(j) + " chatTo=" + yocVar.m(E0));
                if (yocVar.getUserConfig().p() && yocVar.r() && yocVar.v(E0) && yocVar.a.indexOfKey(E0) < 0 && !yocVar.z(E0) && !yocVar.w(j)) {
                    synchronized (yocVar) {
                        yocVar.b.add(Long.valueOf(E0));
                        yocVar.e.put(Long.valueOf(E0), j);
                        if (!l.equals(yocVar.m(E0))) {
                            yocVar.d.put(Long.valueOf(E0), l);
                        }
                        yocVar.a.put(E0, Boolean.TRUE);
                    }
                    yocVar.I();
                    ArrayList arrayList = (ArrayList) yocVar.n.X.f(E0);
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj2 = arrayList.get(i3);
                            i3++;
                            qh7 qh7Var2 = (qh7) obj2;
                            if (qh7Var2 != null && yocVar.a(qh7Var2.k) && qh7Var2.u6(false)) {
                                v28.f(yocVar.currentAccount).k(2, 0);
                            }
                        }
                    }
                    v28.f(yocVar.currentAccount).k(134, Long.valueOf(E0), Boolean.TRUE);
                }
            }
        }
    }

    public final void B1() {
        int i = 0;
        k08 k08Var = this.b[0];
        while (true) {
            j08 j08Var = k08Var.h;
            if (j08Var != null && i < j08Var.getChildCount()) {
                View childAt = k08Var.h.getChildAt(i);
                if (childAt instanceof vh4) {
                    vh4 vh4Var = (vh4) childAt;
                    if (vh4Var.getMessage() != null) {
                        k08Var.g.add(M1(vh4Var.getMessage().k));
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void C0() {
        k08[] k08VarArr;
        int i = this.w;
        int i2 = xwa.S0;
        if (i != i2) {
            this.w = i2;
            for (k08 k08Var : this.b) {
                j08 j08Var = k08Var.h;
                if (j08Var != null) {
                    j08Var.getRecycledViewPool().a();
                    for (int i3 = 0; i3 < k08Var.h.getChildCount(); i3++) {
                        View childAt = k08Var.h.getChildAt(i3);
                        if (childAt instanceof vh4) {
                            vh4 vh4Var = (vh4) childAt;
                            if (vh4Var.J0 != xwa.S0) {
                                qh7 qh7Var = vh4Var.U;
                                if (qh7Var != null) {
                                    vh4Var.x(qh7Var, vh4Var.V);
                                } else {
                                    vh4Var.a();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void C1() {
        if (!this.h) {
            D1();
            l08 l08Var = this.Y;
            if (!l08Var.b()) {
                Iterator it = this.Z.values().iterator();
                boolean z = false;
                while (it.hasNext()) {
                    l08 l08Var2 = (l08) it.next();
                    if (l08Var2.b()) {
                        z = true;
                    } else if (l08Var2.b == l08Var.b) {
                        it.remove();
                    }
                }
                for (l08 l08Var3 : this.a0.values()) {
                    z |= l08Var3.b();
                }
                if (!z) {
                    Arrays.fill(this.b0, (Object) null);
                    k08[] k08VarArr = this.b;
                    for (k08 k08Var : k08VarArr) {
                        j08 j08Var = k08Var.h;
                        if (k09.B(j08Var)) {
                            int i = j08.G3;
                            j08Var.U1();
                        }
                    }
                    for (int i2 = 0; i2 < k08VarArr.length; i2++) {
                        J1(i2);
                        H1(i2);
                    }
                }
            }
        }
    }

    public final void D0(int i) {
        k08 k08Var = this.b[i];
        k08Var.a.clear();
        k08Var.b.clear();
        k08Var.c.clear();
        k08Var.d.clear();
        k08Var.e.clear();
        k08Var.g.clear();
        k08Var.q = null;
        k08Var.s = Utilities.b.nextInt(3);
        k08Var.I = null;
        k08Var.v = false;
        k08Var.L.clear();
        q08 n0 = n0(i);
        if (n0 != null) {
            n0.d.clear();
        }
    }

    public final void D1() {
        int i = 0;
        while (true) {
            k08[] k08VarArr = this.b;
            if (i < k08VarArr.length) {
                j08 j08Var = k08VarArr[i].h;
                if (j08Var != null) {
                    for (int i2 = 0; i2 < j08Var.getChildCount(); i2++) {
                        View childAt = j08Var.getChildAt(i2);
                        if (childAt instanceof vh4) {
                            ((vh4) childAt).B();
                        } else if (childAt instanceof eh4) {
                            ((eh4) childAt).p();
                        }
                    }
                    t0(i);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void E0() {
        rp3 rp3Var = this.H;
        if (rp3Var != null && this.Q) {
            rp3Var.post(new r17(rp3Var, (byte) 26));
            this.H.r.getText().clear();
            cn.x1(this.H.r);
            this.H.r.clearFocus();
            this.H.setCloseButtonVisible(false);
            Y1(false);
        }
    }

    public final void E1(int i) {
        boolean z;
        if (i != 0 && i != 1) {
            return;
        }
        k08 k08Var = this.b[i];
        if (k08Var.H) {
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            k08Var.A = z;
            k08Var.C = true;
            k08Var.H = false;
            j2(i, true);
            y1(i, true);
            return;
        }
        k08Var.f.clear();
        j2(i, true);
        S1(i);
    }

    @Override
    public final jb5 F() {
        return getBaseSimpleGlass().f();
    }

    public final void F0(String str) {
        if (cn.g(str)) {
            b61.b0(this).i(uo6.M0(2131743643, null)).j();
        }
    }

    public final void F1(p08 p08Var) {
        q08 q08Var;
        if (!TextUtils.isEmpty(p08Var.f) && getParentActivity() != null) {
            q08[] q08VarArr = this.x0;
            int length = q08VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    q08Var = q08VarArr[i];
                    if (q08Var != null && (q08Var.d.contains(p08Var) || q08Var.c.contains(p08Var))) {
                        break;
                    }
                    i++;
                } else {
                    q08Var = null;
                    break;
                }
            }
            if (q08Var != null) {
                TLMethod_messages_clickSponsoredMessage tLMethod_messages_clickSponsoredMessage = new TLMethod_messages_clickSponsoredMessage();
                tLMethod_messages_clickSponsoredMessage.random_id = p08Var.b.random_id;
                tLMethod_messages_clickSponsoredMessage.media = false;
                ConnectionsManager.getInstance(q08Var.a).sendRequest(tLMethod_messages_clickSponsoredMessage, null);
            }
            k31.t(getParentActivity(), Uri.parse(p08Var.f), true, false, false, null, null, false, getMessagesController().r4.P2.f, false, false);
        }
    }

    public final FrameLayout G0(Context context, int i) {
        int i2;
        int i3;
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(cn.M(24.0f), cn.M(24.0f), cn.M(24.0f), cn.M(24.0f));
        frameLayout.addView(linearLayout, eff.e(-1, -2, 17));
        yg0 yg0Var = new yg0(context);
        linearLayout.addView(yg0Var, eff.r(130, 130, 1));
        i57.e0(this.currentAccount).g2(yg0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        if (i == 1) {
            i2 = 2131747878;
        } else if (i == 2) {
            i2 = 2131747879;
        } else {
            i2 = 2131747880;
        }
        textView.setText(uo6.M0(i2, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(cn.o());
        f8c.X(textView, d7c.A6, getResourceProvider());
        textView.setGravity(17);
        TextView l = hd9.l(linearLayout, textView, eff.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        if (i == 1) {
            i3 = 2131747881;
        } else if (i == 2) {
            i3 = 2131747882;
        } else {
            i3 = 2131747883;
        }
        l.setText(uo6.M0(i3, null));
        l.setTextSize(14.0f);
        f8c.X(l, d7c.s6, getResourceProvider());
        l.setGravity(17);
        linearLayout.addView(l, eff.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final void G1() {
        k08 k08Var = this.b[0];
        if (k08Var.E && !k08Var.y && X0(k08Var)) {
            long max = Math.max(0L, System.currentTimeMillis() - this.i0);
            if (max >= 600000) {
                if (max < 3600000) {
                    k08Var.H = true;
                    j2(0, true);
                    return;
                }
                D0(0);
                k08Var.u = false;
                k08Var.w = false;
                k08Var.H = false;
                k08Var.A = true;
                k08Var.B = k08Var.t;
                this.b0[0] = null;
                j08 j08Var = k08Var.h;
                if (j08Var != null) {
                    j08Var.I0();
                    k08Var.h.j3.O(false);
                    k08Var.h.B0(0);
                }
                m2();
                j2(0, false);
                h2(true);
                z0(0);
                P1(0);
                y1(0, false);
            }
        }
    }

    public final gl2 H0(Context context) {
        ?? imageView = new ImageView(context);
        imageView.f(2131624332, 130, 130, null);
        imageView.d();
        TextView textView = new TextView(context);
        textView.setText(uo6.M0(2131745362, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(cn.o());
        f8c.X(textView, d7c.A6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(uo6.M0(2131745369, null));
        textView2.setTextSize(14.0f);
        f8c.X(textView2, d7c.s6, getResourceProvider());
        textView2.setGravity(17);
        gl2 gl2Var = new gl2(context, textView, textView2, imageView);
        gl2Var.setOrientation(1);
        gl2Var.setGravity(17);
        gl2Var.setPadding(cn.M(24.0f), cn.M(12.0f), cn.M(24.0f), cn.M(12.0f));
        gl2Var.addView((View) imageView, eff.t(130, 130, 1, 0, 0, 0, 16));
        gl2Var.addView(textView, eff.o(-1, -2));
        gl2Var.addView(textView2, eff.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return gl2Var;
    }

    public final void H1(int i) {
        j08 j08Var;
        int height;
        Iterator it;
        float size;
        p08 p08Var;
        int i2;
        p08 p08Var2;
        int indexOf;
        int i3;
        q08 q08Var;
        int i4;
        View view;
        Integer num;
        float f;
        q08 n0 = n0(i);
        k08 k08Var = this.b[i];
        if (n0 != null) {
            ArrayList arrayList = n0.d;
            ArrayList arrayList2 = n0.c;
            if (!this.h) {
                j08 j08Var2 = k08Var.h;
                HashMap hashMap = k08Var.L;
                if (j08Var2 != null && k08Var.u) {
                    if ((!k08Var.t || !k08Var.y) && !k08Var.w && !c1() && (height = (j08Var = k08Var.h).getHeight()) > 0) {
                        HashMap hashMap2 = new HashMap();
                        for (int i5 = 0; i5 < j08Var.getChildCount(); i5++) {
                            View childAt = j08Var.getChildAt(i5);
                            if (childAt instanceof vh4) {
                                vh4 vh4Var = (vh4) childAt;
                                if (vh4Var.getMessage() != null) {
                                    String M1 = M1(vh4Var.getMessage().k);
                                    hashMap2.put(M1, childAt);
                                    hashMap.put(M1, Integer.valueOf(childAt.getHeight()));
                                }
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = k08Var.a;
                        int size2 = arrayList4.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            Object obj = arrayList4.get(i6);
                            i6++;
                            if (obj instanceof qh7) {
                                arrayList3.add(M1(((qh7) obj).k));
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
                                p08Var = null;
                                if (arrayList2.isEmpty()) {
                                    break;
                                }
                                if (arrayList.isEmpty()) {
                                    p08Var2 = null;
                                } else {
                                    p08Var2 = (p08) y50.g(i7, arrayList);
                                }
                                if (p08Var2 == null) {
                                    indexOf = -1;
                                } else {
                                    indexOf = arrayList3.indexOf(p08Var2.i);
                                }
                                if (p08Var2 != null) {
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
                                int size4 = (p08Var2 != null && k08Var.v) ? arrayList3.size() - 1 : arrayList3.size();
                                int i11 = indexOf + 1;
                                float f3 = 0.0f;
                                while (true) {
                                    q08Var = n0;
                                    if (i11 >= size4) {
                                        break;
                                    }
                                    View view2 = (View) hashMap2.get(arrayList3.get(i11));
                                    if (view2 == null && i11 > i8) {
                                        i4 = i2;
                                    } else {
                                        i4 = 0;
                                    }
                                    if (i4 != 0 && p08Var2 != null) {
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
                                    if (i11 >= i10 && (p08Var2 == null || f3 >= (height << 1))) {
                                        if (view != null) {
                                            if (view.getBottom() >= height) {
                                                break;
                                            }
                                        } else if (i4 != 0) {
                                            break;
                                        }
                                    }
                                    i11++;
                                    n0 = q08Var;
                                }
                                i11 = -1;
                                if (i11 < 0 && p08Var2 == null && k08Var.v) {
                                    i11 = Math.min(i10, arrayList3.size() - 1);
                                }
                                if (i11 < 0) {
                                    break;
                                }
                                p08 p08Var3 = (p08) arrayList2.remove(0);
                                p08Var3.i = (String) arrayList3.get(i11);
                                arrayList.add(p08Var3);
                                i7 = i2;
                                i9 = i7;
                                n0 = q08Var;
                            }
                            i2 = i7;
                            if (i9 != 0) {
                                g2(k08Var);
                            }
                            if (!arrayList.isEmpty()) {
                                p08Var = (p08) y50.g(i2, arrayList);
                            }
                            p08 p08Var4 = p08Var;
                            if (arrayList2.isEmpty()) {
                                if (p08Var4 == null || (arrayList3.indexOf(p08Var4.i) <= i8 && !k08Var.v)) {
                                    P1(i);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final j08 I0(Context context, int i) {
        k08 k08Var = this.b[i];
        j08 j08Var = new j08(this, context, i, new e(this, i, k08Var, context, (byte) 7), new xg(this, i, k08Var, (byte) 10), new ri(this, i, (byte) 17));
        j08Var.setClipToPadding(false);
        j08Var.setPadding(0, R0(), 0, S0(i));
        j08Var.l(new f08(this, i, j08Var, k08Var));
        this.glassEngine.b(j08Var);
        return j08Var;
    }

    public final void J0(Context context, int i) {
        k08 k08Var = this.b[i];
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        m08 m08Var = new m08(context);
        jo0 jo0Var = this.I0;
        if (jo0Var == null) {
            fb5 fb5Var = new fb5();
            this.a = fb5Var;
            fb5Var.a(getThemedColor(d7c.X5));
            jo0 jo0Var2 = new jo0(fb5Var, fb5Var, fb5Var);
            this.I0 = jo0Var2;
            jo0Var = jo0Var2;
        }
        ho0 c = jo0Var.c(m08Var, new ao0(d7c.X5, this.resourceProvider), false);
        c.r(cn.M(8.0f));
        c.s(cn.M(22.0f));
        m08Var.setBackground(c);
        m08Var.setPadding(cn.M(11.0f), cn.M(11.0f), cn.M(11.0f), cn.M(11.0f));
        slf.b(m08Var, 0.02f, 1.2f);
        int i2 = d7c.Bi;
        int themedColor = getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(cn.M(14.0f), 0, cn.M(16.0f), 0);
        linearLayout.setDuplicateParentStateEnabled(true);
        int M = cn.M(19.0f);
        int themedColor2 = getThemedColor(d7c.xi);
        int q1 = d7c.q1(0.18f, getThemedColor(i2));
        linearLayout.setBackground(d7c.h0(M, M, M, M, themedColor2, q1, q1));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232461);
        imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
        linearLayout.addView(imageView, eff.r(16, 16, 16));
        TextView textView = new TextView(context);
        textView.setTextSize(14.0f);
        textView.setTypeface(cn.o());
        textView.setSingleLine(true);
        textView.setTextColor(themedColor);
        textView.setText(uo6.M0(2131747865, null));
        linearLayout.addView(textView, eff.t(-2, -2, 16, 5, 0, 0, 0));
        m08Var.addView(linearLayout, eff.e(-2, -1, 17));
        m08Var.setOnClickListener(new v0(this, i, (byte) 14));
        m08Var.setVisibility(4);
        m08Var.setAlpha(0.0f);
        frameLayout.addView(m08Var, eff.e(-2, -1, 17));
        k08Var.k = frameLayout;
        k08Var.l = m08Var;
        k08Var.m = linearLayout;
        k08Var.n = imageView;
        k08Var.o = textView;
        k08Var.p = Boolean.FALSE;
    }

    public final void J1(int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o08.J1(int):void");
    }

    @Override
    public final void K() {
        C0();
        eu1 eu1Var = this.x;
        if (eu1Var != null) {
            A1(eu1Var.getCurrentPosition());
        }
    }

    public final void K0(String str) {
        int i;
        HashSet g = g18.g(this.currentAccount);
        if (g == null) {
            g = new HashSet();
        }
        if (g.add(str)) {
            g18.o(this.currentAccount, g);
            g18.k(this.currentAccount, null);
        }
        v0();
        boolean[] zArr = new boolean[1];
        String G0 = onc.G0(str, zArr, null);
        if (zArr[0]) {
            i = 2131754349;
        } else {
            i = 2131754348;
        }
        b61.b0(this).K(2131624122, onc.A0(cn.W2(uo6.a0(null, null, i, G0))), uo6.M0(2131745051, null), new oz7(this, (byte) 13)).j();
    }

    public final void K1(wx1 wx1Var, int i, qh7 qh7Var) {
        vi4 M0 = M0(i, qh7Var, "open_post", null);
        ti4 ti4Var = M0.f;
        if (ti4Var != null) {
            wx1Var.Qb = new p11(ti4Var, new int[]{M0.d}, qh7Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        wx1Var.Rb = M0;
    }

    public final String L0(int i, qh7 qh7Var) {
        String j;
        if (i == 0 && qh7Var != null && w18.f(this.currentAccount)) {
            TLRPC.Message message = qh7Var.k;
            w18 w18Var = this.t0;
            if (w18Var.k(message) != 0 && (j = w18Var.j(qh7Var.k)) != null && !"?".equals(j) && onc.G0(j, null, null) != null) {
                return j;
            }
        }
        return null;
    }

    public final c8 L1(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, boolean z2, int i, String str, Runnable runnable) {
        c8 c8Var = new c8(0, this.resourceProvider, getParentActivity(), z, z2);
        c8Var.k(str, i, null);
        c8Var.setMinimumWidth(160);
        c8Var.setOnClickListener(new o46(this, runnable, (byte) 15));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        return c8Var;
    }

    public final vi4 M0(int i, qh7 qh7Var, String str, String str2) {
        long j;
        int i1;
        String str3;
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-qh7.E0(qh7Var.k)));
        long E0 = qh7.E0(qh7Var.k);
        if (O0 != null && !O0.min) {
            j = O0.access_hash;
        } else {
            j = 0;
        }
        k08[] k08VarArr = this.b;
        Integer num = (Integer) k08VarArr[i].e.get(M1(qh7Var.k));
        if (num != null) {
            i1 = num.intValue();
        } else {
            i1 = qh7Var.i1();
        }
        if (i == 2) {
            str3 = "search";
        } else if (i == 1) {
            str3 = "added";
        } else {
            str3 = "feed";
        }
        return new vi4(E0, j, i1, str, str2, str3, (ti4) k08VarArr[i].d.get(M1(qh7Var.k)), si4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final LinearLayout N0(int i, Runnable runnable, Runnable runnable2) {
        boolean z;
        int i2;
        int i3;
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(cn.M(220.0f));
        linearLayout.setMinimumHeight(cn.M(64.0f));
        int themedColor = getThemedColor(d7c.z8);
        int themedColor2 = getThemedColor(d7c.y8);
        int themedColor3 = getThemedColor(d7c.C5);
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
                i2 = 2131232337;
            } else {
                i2 = 2131232336;
            }
            imageView.setImageResource(i2);
            imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout2.addView(imageView, eff.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            if (z) {
                i3 = 2131747870;
            } else {
                i3 = 2131747863;
            }
            textView.setText(uo6.M0(i3, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, eff.t(-2, -2, 1, 0, 3, 0, 0));
            float M = cn.M(i);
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
            linearLayout2.setOnClickListener(new d13(z, runnable, runnable2, (byte) 2));
            linearLayout.addView(linearLayout2, eff.l(1.0f, 0, -1));
        }
        return linearLayout;
    }

    public final void O0() {
        boolean z;
        if (cq7.w1(this.currentAccount).d4.getBoolean("news_pinch_done", false)) {
            return;
        }
        cq7.w1(this.currentAccount).d4.edit().putBoolean("news_pinch_done", true).apply();
        this.B0 = true;
        if (this.Y.b > 0.5f) {
            z = true;
        } else {
            z = false;
        }
        this.C0 = z;
        k08[] k08VarArr = this.b;
        g2(k08VarArr[0]);
        g2(k08VarArr[1]);
    }

    public final void O1(vi4 vi4Var) {
        this.e0.b();
        String i = si4.i(this.currentAccount);
        if (i != null) {
            si4.e.postRunnable(new mi4(i, vi4Var, (byte) 0));
        }
    }

    public final int P0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o08.P0():int");
    }

    public final void P1(int i) {
        q08 n0 = n0(i);
        if (n0 != null && !this.h) {
            int i2 = this.classGuid;
            nz7 nz7Var = new nz7(this, i, (byte) 1);
            if (!n0.g && !n0.h && n0.c.isEmpty()) {
                n0.g = true;
                TLMethod_feed_getSponsoredMessages tLMethod_feed_getSponsoredMessages = new TLMethod_feed_getSponsoredMessages();
                tLMethod_feed_getSponsoredMessages.for_you = n0.b;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(n0.a);
                int sendRequestTyped = connectionsManager.sendRequestTyped(tLMethod_feed_getSponsoredMessages, new oc((byte) 0), new ym7(n0, nz7Var, (byte) 4));
                if (i2 != 0) {
                    connectionsManager.bindRequestToGuid(sendRequestTyped, i2);
                }
            }
        }
    }

    public final void Q0(int i, qh7 qh7Var, ArrayList arrayList) {
        String sb;
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-qh7.E0(qh7Var.k)));
        if (TextUtils.isEmpty(fh2.K(O0, false))) {
            sb = null;
        } else {
            String K = fh2.K(getMessagesController().O0(Long.valueOf(-qh7.E0(qh7Var.k))), false);
            String k = y50.k(new StringBuilder("https://"), getMessagesController().S2, "/");
            if (!TextUtils.isEmpty(K)) {
                StringBuilder p = k09.p(k, K, "/");
                p.append(qh7Var.i1());
                sb = p.toString();
            } else {
                StringBuilder l = y50.l(k, "c/");
                l.append(-qh7.E0(qh7Var.k));
                l.append("/");
                l.append(qh7Var.i1());
                sb = l.toString();
            }
        }
        jwa jwaVar = new jwa(getParentActivity(), arrayList, null, fh2.V(O0), sb, false, this.resourceProvider);
        jwaVar.m2 = new lr(this, i, qh7Var, (byte) 11);
        showDialog(jwaVar);
    }

    public final void Q1(int i) {
        TLRPC.Message message;
        if (i != 0 && i != 1) {
            return;
        }
        k08 k08Var = this.b[i];
        qs7 messagesStorage = getMessagesStorage();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = k08Var.a;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            if (obj instanceof qh7) {
                i2++;
                if (i2 > 300) {
                    break;
                }
                qh7 qh7Var = (qh7) obj;
                ArrayList arrayList3 = (ArrayList) k08Var.c.get(qh7Var);
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    int size2 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList3.get(i4);
                        i4++;
                        qh7 qh7Var2 = (qh7) obj2;
                        if (qh7Var2 != null && (message = qh7Var2.k) != null) {
                            arrayList.add(message);
                        }
                    }
                } else {
                    TLRPC.Message message2 = qh7Var.k;
                    if (message2 != null) {
                        arrayList.add(message2);
                    }
                }
            }
        }
        TL_feed.FeedPosition feedPosition = k08Var.I;
        TL_feed.FeedPosition feedPosition2 = k08Var.J;
        messagesStorage.getClass();
        messagesStorage.a.b(new pk7(messagesStorage, i, new ArrayList(arrayList), feedPosition, feedPosition2, (byte) 23));
    }

    public final int R0() {
        int i;
        v3b v3bVar = this.simpleActionBar;
        if (v3bVar == null) {
            return a.getCurrentActionBarHeight();
        }
        if (v3bVar.getOccupyStatusBar()) {
            i = cn.m;
        } else {
            i = 0;
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + i;
    }

    public final void R1() {
        int U;
        if (this.i0 == 0) {
            return;
        }
        int i = 0;
        j08 j08Var = this.b[0].h;
        String str = null;
        if (j08Var != null && j08Var.canScrollVertically(-1)) {
            int i2 = Integer.MAX_VALUE;
            String str2 = null;
            int i3 = 0;
            while (i < j08Var.getChildCount()) {
                View childAt = j08Var.getChildAt(i);
                if (childAt instanceof vh4) {
                    vh4 vh4Var = (vh4) childAt;
                    if (vh4Var.getMessage() != null && (U = RecyclerView.U(childAt)) >= 0 && U < i2 && childAt.getBottom() > j08Var.getPaddingTop()) {
                        str2 = M1(vh4Var.getMessage().k);
                        i3 = childAt.getTop() - j08Var.getPaddingTop();
                        i2 = U;
                    }
                }
                i++;
            }
            i = i3;
            str = str2;
        }
        cq7.w1(this.currentAccount).d4.edit().putLong("news_for_you_viewed", this.i0).putString("news_for_you_post", str).putInt("news_for_you_offset", i).apply();
    }

    public final int S0(int i) {
        int i2;
        int i3 = this.K;
        if (P0() != 0) {
            i2 = 60;
        } else {
            i2 = 0;
        }
        int M = cn.M(i2 + 72) + i3;
        if (i == 2) {
            return Math.max(M, this.S);
        }
        return M;
    }

    public final void S1(int i) {
        k08 k08Var;
        j08 j08Var;
        if (i >= 0) {
            k08[] k08VarArr = this.b;
            if (i < k08VarArr.length && (j08Var = (k08Var = k08VarArr[i]).h) != null) {
                if (j08Var.i3.K0() < 2) {
                    k08Var.h.E0(0);
                    return;
                }
                this.b0[i] = null;
                c97 c97Var = k08Var.i;
                if (c97Var == null) {
                    j08 j08Var2 = k08Var.h;
                    c97Var = new c97(j08Var2, j08Var2.i3);
                    k08Var.i = c97Var;
                    c97Var.h = new lz7(this);
                    c97Var.i = new c34(this, (byte) 1);
                }
                c97Var.e(1);
                k08Var.i.d(0, 0, false, false);
            }
        }
    }

    public final float T0(int i) {
        float U1 = U1(i);
        int R0 = R0() - cn.M(9.0f);
        return Math.max(R0(), ((cn.M(48.0f) + R0) - cn.M(4.0f)) - U1);
    }

    public final void T1(String str) {
        boolean z;
        if (!str.equals(this.U)) {
            this.U = str;
            k08[] k08VarArr = this.b;
            k08 k08Var = k08VarArr[2];
            oz7 oz7Var = this.V;
            if (oz7Var != null) {
                cn.r(oz7Var);
            }
            this.V = null;
            k08Var.a.clear();
            k08Var.b.clear();
            k08Var.c.clear();
            k08Var.d.clear();
            z0(2);
            k08Var.e.clear();
            k08Var.q = null;
            k08Var.u = false;
            k08Var.w = false;
            k08Var.v = false;
            k08Var.x = false;
            g2(k08Var);
            if (this.Q && !TextUtils.isEmpty(this.U)) {
                z = true;
            } else {
                z = false;
            }
            if (this.R != z) {
                this.R = z;
                j08 j08Var = k08VarArr[2].h;
                q0(this.x, !z);
                q0(j08Var, z);
                if (z) {
                    j08Var.B0(0);
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
                duration.addUpdateListener(new rz7(this, (byte) 1));
                duration.start();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            oz7 oz7Var2 = new oz7(this, (byte) 1);
            this.V = oz7Var2;
            cn.h3(oz7Var2, 500L);
        }
    }

    public final int U0() {
        int i;
        v3b v3bVar = this.simpleActionBar;
        if (v3bVar != null && v3bVar.getOccupyStatusBar()) {
            i = cn.m;
        } else {
            i = 0;
        }
        return ((a.getCurrentActionBarHeight() - cn.M(48.0f)) / 2) + i;
    }

    public final float U1(int i) {
        j08 j08Var;
        View m;
        int M = cn.M(48.0f);
        if (i < 0 || i >= 2 || (j08Var = this.b[i].h) == null || j08Var.getChildCount() == 0) {
            return 0.0f;
        }
        if (j08Var.i3.K0() > 0 || (m = j08Var.i3.m(0)) == null || (j08Var.Z1 && m.getTranslationY() == 0.0f)) {
            return M;
        }
        return Math.max(0.0f, Math.min(M, j08Var.getPaddingTop() - m.getY()));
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

    public final void V0() {
        try {
            View view = this.fragmentView;
            if (view != null) {
                view.performHapticFeedback(3, 2);
            }
        } catch (Exception unused) {
        }
    }

    public final void V1(int i, qh7 qh7Var, boolean z) {
        if (z) {
            O1(M0(i, qh7Var, "feed.likePost", null));
            yw2.v(null, 2131747869, b61.b0(this), 2131624127, 36);
            return;
        }
        wq7 wq7Var = new wq7(new WeakReference(this), new int[]{2}, (byte) 22);
        this.e0.b();
        int i2 = this.currentAccount;
        vi4 M0 = M0(i, qh7Var, "feed.dislikePost", null);
        String i3 = si4.i(i2);
        if (i3 != null) {
            si4.e.postRunnable(new v33(M0, wq7Var, i3));
        }
        g18.m(this.currentAccount, -qh7.E0(qh7Var.k), new fe5(this, wq7Var, (byte) 15), true);
        k08 k08Var = this.b[i];
        if (k08Var.a.remove(qh7Var)) {
            k08Var.c.remove(qh7Var);
            g2(k08Var);
        }
        yw2.v(null, 2131747862, b61.b0(this), 2131624126, 36);
    }

    public final void W1(boolean z, boolean z2) {
        k08[] k08VarArr;
        float f;
        if (this.X != z) {
            this.X = z;
            Arrays.fill(this.G0, -1);
            i2(true);
            cq7.g1().edit().putBoolean("news_expanded", z).apply();
            V0();
            int i = 0;
            while (true) {
                k08VarArr = this.b;
                if (i >= k08VarArr.length) {
                    break;
                }
                g08[] g08VarArr = this.b0;
                if (!z2) {
                    g08VarArr[i] = A0(i);
                } else {
                    g08 g08Var = g08VarArr[i];
                    if (g08Var != null) {
                        g08Var.d = false;
                    }
                }
                i++;
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            for (l08 l08Var : this.Z.values()) {
                l08Var.a(f);
            }
            this.Y.a(f);
            if (!cq7.w1(this.currentAccount).d4.getBoolean("news_pinch_done", false) && !this.B0) {
                for (int i2 = 0; i2 < 2; i2++) {
                    g2(k08VarArr[i2]);
                }
            }
        }
    }

    @Override
    public final View X() {
        return this.fragmentView;
    }

    public final void X1(boolean z) {
        if (getParentLayout() != null) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof pw6) {
                    ((pw6) eVar).I.a(z, true);
                }
            }
        }
    }

    public final mo0 Y0(boolean z) {
        float f;
        float f2;
        mo0 mo0Var = new mo0(this.resourceProvider);
        mo0Var.e = new rs7((byte) 5);
        mo0Var.f(285212672, 117440511);
        mo0Var.e(536870912, 301989887);
        mo0Var.d(536870912, 83886079);
        if (z) {
            f = 1.75f;
        } else {
            f = 2.667f;
        }
        float O = cn.O(f);
        if (z) {
            f2 = 0.6f;
        } else {
            f2 = 0.85f;
        }
        float O2 = cn.O(f2);
        mo0Var.n = O;
        mo0Var.r = O2;
        float O3 = cn.O(0.4f);
        float O4 = cn.O(0.4f);
        mo0Var.f = O3;
        mo0Var.h = O4;
        return mo0Var;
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
        ofFloat.addUpdateListener(new rz7(this, (byte) 0));
        this.J.setDuration(350L);
        this.J.setInterpolator(k93.h);
        this.J.start();
        j2(0, true);
        j2(1, true);
        h2(true);
    }

    public final void Z1(eh4 eh4Var) {
        int i;
        boolean z;
        final p08 ad = eh4Var.getAd();
        if (ad != null) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = ad.b;
            String str = ad.f;
            if (this.fragmentView != null) {
                final d76 L = d76.L(this, eh4Var);
                d76 M = L.M();
                c8 c8Var = null;
                M.b(2131232072, uo6.M0(2131753710, null), new wq1(L, (byte) 0), false);
                M.k();
                if (!TextUtils.isEmpty(str)) {
                    String str2 = "";
                    if (str != null) {
                        try {
                            Uri parse = Uri.parse(str);
                            if (parse.getHost() != null) {
                                str = k31.x(parse, null, null, k31.a(parse.getHost()), null);
                            }
                        } catch (Exception unused) {
                        }
                        str2 = str.replaceFirst("(?i)^https?://", "");
                    }
                    M.b(2131232219, str2, new Runnable(this) {
                        public final o08 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            p08 p08Var = ad;
                            d76 d76Var = L;
                            o08 o08Var = this.b;
                            switch (b) {
                                case 0:
                                    d76Var.v();
                                    o08Var.F1(p08Var);
                                    return;
                                default:
                                    o08Var.s1(d76Var, p08Var);
                                    return;
                            }
                        }
                    }, false);
                    View C = M.C();
                    if (C instanceof c8) {
                        c8 c8Var2 = (c8) C;
                        c8Var2.setMultiline(false);
                        bo textView = c8Var2.getTextView();
                        textView.setMaxWidth(cn.M(260.0f));
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                    }
                    if (C != null) {
                        C.setOnLongClickListener(new u0(this, ad, (byte) 5));
                    }
                }
                String str3 = ad.g;
                if (str3 != null) {
                    M.b(2131232103, str3, new xz7(this, ad, (byte) 0), false);
                }
                String str4 = ad.h;
                if (str4 != null) {
                    M.b(2131232200, str4, new xz7(this, ad, (byte) 1), false);
                }
                L.b(2131232103, uo6.M0(2131744701, null), new u30(L, M, (byte) 6), false);
                L.k();
                L.b(2131232118, uo6.M0(2131751690, null), new xz7(this, ad, (byte) 2), false);
                L.b(2131232200, uo6.M0(2131754939, null), new oz7(this, (byte) 5), false);
                if (tL_sponsoredMessage.can_report) {
                    L.b(2131232083, uo6.M0(2131745792, null), new Runnable(this) {
                        public final o08 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            p08 p08Var = ad;
                            d76 d76Var = L;
                            o08 o08Var = this.b;
                            switch (b) {
                                case 0:
                                    d76Var.v();
                                    o08Var.F1(p08Var);
                                    return;
                                default:
                                    o08Var.s1(d76Var, p08Var);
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
                int M2 = cn.M(48.0f);
                if (tL_sponsoredMessage.can_report) {
                    i = 4;
                } else {
                    i = 3;
                }
                int M3 = cn.M(16.0f) + cn.M(8.0f) + (M2 * i);
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                int R0 = R0() + iArr[1];
                int M4 = cn.M(72.0f) + ((this.fragmentView.getRootView().getHeight() - iArr[1]) - this.fragmentView.getHeight()) + this.K;
                int width = eh4Var.getWidth();
                float f = width;
                float y = jz6.y((((this.fragmentView.getRootView().getHeight() - R0) - M4) - M3) - cn.M(16.0f), eh4Var.getHeight(), (width - cn.M(16.0f)) / f, 0.3f);
                float M5 = cn.M(22.0f) / y;
                V0();
                L.Z(new h08(M5, y, getThemedColor(d7c.X5)));
                L.y = true;
                L.z = true;
                L.D = 0.5f;
                L.l = (int) M5;
                L.k = 0;
                L.u = true;
                L.v = true;
                L.S = true;
                L.b0 = y;
                L.a0 = true;
                L.W = R0;
                L.X = M4;
                L.o0 = true;
                L.g0 = true;
                L.T = (byte) 3;
                L.d0(((1.0f - y) * f) / 2.0f, 0.0f);
                L.c0();
            }
        }
    }

    public final void a1() {
        wb wbVar = this.H0;
        if (wbVar != null && wbVar.getVisibility() == 0) {
            this.H0.setVisibility(8);
            this.H0.setBackground(null);
            X1(true);
        }
    }

    public final void a2() {
        v3b v3bVar;
        View backButton;
        int i;
        j08 j08Var;
        if (!this.h && (this.fragmentView instanceof FrameLayout) && (v3bVar = this.simpleActionBar) != null && (backButton = v3bVar.getBackButton()) != null && backButton.getVisibility() == 0 && backButton.isAttachedToWindow()) {
            ss5 ss5Var = this.E0;
            if (ss5Var != null) {
                ss5Var.f(true);
            }
            ss5 ss5Var2 = new ss5(getParentActivity(), 1);
            ss5Var2.r(true);
            ss5Var2.d = 3500L;
            ss5Var2.a0 = true;
            ss5Var2.e = true;
            ss5Var2.s(12.0f);
            ss5Var2.o(11.0f, 7.15f, 11.0f, 6.85f);
            ss5Var2.x(14.0f);
            ss5Var2.j1 = cn.O(16.0f);
            ss5Var2.H = cn.O(7.0f);
            ss5Var2.I = cn.O(6.0f);
            ss5Var2.k1 = cn.O(2.5f);
            ss5Var2.l1 = cn.O(4.0f);
            this.E0 = ss5Var2;
            ss5Var2.setPadding(Math.round(this.simpleActionBar.getLeft() + backButton.getLeft()), 0, cn.M(8.0f), 0);
            eu1 eu1Var = this.x;
            if (eu1Var != null) {
                i = eu1Var.getCurrentPosition();
            } else {
                i = 0;
            }
            k08 k08Var = this.b[i];
            if (Build.VERSION.SDK_INT >= 31 && (j08Var = k08Var.h) != null) {
                ss5Var2.Y0 = j08Var;
                ss5Var2.invalidate();
            } else {
                ss5Var2.l(getBaseSimpleGlass().c, null);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(uo6.M0(2131747847, null));
            spannableStringBuilder.setSpan(new vrc(cn.o()), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append('\n').append((CharSequence) uo6.M0(2131747846, null));
            ss5Var2.v(spannableStringBuilder);
            ss5Var2.u0 = new wq7(this, ss5Var2, (byte) 20);
            ((FrameLayout) this.fragmentView).addView(ss5Var2, eff.e(-1, 150, 55));
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            backButton.getLocationInWindow(iArr);
            this.fragmentView.getLocationInWindow(iArr2);
            float scaleX = ((backButton.getScaleX() * backButton.getWidth()) / 2.0f) + (iArr[0] - iArr2[0]);
            float height = backButton.getHeight() + (iArr[1] - iArr2[1]);
            ss5Var2.q(0.0f, scaleX - ss5Var2.getPaddingLeft());
            ss5Var2.setTranslationY((height - cn.O(1.67f)) + cn.M(4.0f));
            ss5Var2.y();
        }
    }

    public final boolean b1(int i) {
        if (i != 2 || !TextUtils.isEmpty(this.U)) {
            k08 k08Var = this.b[i];
            if ((i == 2 || k08Var.E) && k08Var.a.isEmpty()) {
                if (i == 2 || !k08Var.y) {
                    if (k08Var.t || !k08Var.u) {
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

    public final int b2() {
        byte b = this.n0;
        if (b != 0) {
            return b;
        }
        if (!cq7.w1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false) && g18.b(this.currentAccount) > 0) {
            return 1;
        }
        if (cq7.w1(this.currentAccount).d4.getBoolean("news_src_folders_answered", false) || g18.d(this.currentAccount).isEmpty()) {
            return 0;
        }
        return 2;
    }

    public final boolean c1() {
        if (!this.Y.b()) {
            for (l08 l08Var : this.Z.values()) {
                if (l08Var.b()) {
                    return true;
                }
            }
            for (l08 l08Var2 : this.a0.values()) {
                if (l08Var2.b()) {
                    return true;
                }
            }
            return false;
        }
        return true;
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
            if (obj instanceof qh7) {
                long E0 = qh7.E0(((qh7) obj).k);
                if (hashSet2.add(Long.valueOf(E0)) && g18.h(this.currentAccount, E0)) {
                    hashSet.add(Long.valueOf(E0));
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new y46(this, (byte) 11));
        b4b F = this.simpleActionBar.F();
        this.W = F;
        if (this.X) {
            i = 2131232465;
        } else {
            i = 2131232467;
        }
        this.P = F.a(1, i);
        i2(false);
        this.simpleActionBar.setBackButtonImage(2131232466);
        this.simpleActionBar.setBackButtonContentDescription(uo6.M0(2131747857, null));
        FrameLayout ff6Var = new ff6((byte) 5, context, this);
        lz7 lz7Var = new lz7(this);
        WeakHashMap weakHashMap = b3d.a;
        t2d.i(ff6Var, lz7Var);
        int i2 = d7c.X5;
        f8c.h(i2, getResourceProvider(), ff6Var);
        this.fragmentView = ff6Var;
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.j1.d.add(this);
        }
        eu1 eu1Var = new eu1((byte) 4, context, this);
        this.x = eu1Var;
        eu1Var.setAllowDisallowInterceptTouch(false);
        this.x.setAdapter(new zp0((byte) 3, context, this));
        ff6Var.addView(this.x, eff.e(-1, -1, 119));
        k08[] k08VarArr = this.b;
        k08VarArr[2].h = I0(context, 2);
        k08VarArr[2].h.setAlpha(0.0f);
        k08VarArr[2].h.setVisibility(8);
        ff6Var.addView(k08VarArr[2].h, eff.c(-1.0f, -1));
        zi0 baseSimpleGlass = getBaseSimpleGlass();
        eu1 eu1Var2 = this.x;
        v3b v3bVar = this.simpleActionBar;
        z6c z6cVar = this.resourceProvider;
        baseSimpleGlass.n = ff6Var;
        baseSimpleGlass.o = eu1Var2;
        baseSimpleGlass.a.c(eu1Var2);
        baseSimpleGlass.l(ff6Var, v3bVar, z6cVar);
        this.simpleActionBar.setButtonsGlassColorProvider(Y0(false));
        getBaseSimpleGlass().p = new yi0(this, ff6Var, (byte) 7);
        getBaseSimpleGlass().o = null;
        e08 e08Var = new e08(this, context);
        this.O = e08Var;
        e08Var.setImportantForAccessibility(2);
        ff6Var.addView(this.O, ff6Var.indexOfChild(this.simpleActionBar), eff.e(-1, 0, 48));
        rp3 rp3Var = new rp3(context, this.resourceProvider, (byte) 1);
        rp3Var.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
        rp3Var.setPivotX(0.0f);
        rp3Var.setPivotY(0.0f);
        String M0 = uo6.M0(2131745398, null);
        n7 n7Var = rp3Var.r;
        n7Var.setHint(M0);
        n7Var.setContentDescription(uo6.M0(2131745398, null));
        ho0 c = getBaseSimpleGlass().c.c(rp3Var, null, false);
        c.q(Y0(false));
        rp3Var.setupBlurredBackground(c);
        rp3Var.setBlurredBackgroundVisibility(0.0f);
        n7Var.setOnFocusChangeListener(new pv0(this, (byte) 15));
        rp3Var.setCloseButtonOnClickListener(new oz7(this, (byte) 0));
        rp3Var.setCloseButtonHideDuration(80L);
        n7Var.addTextChangedListener(new ms6(this, (byte) 6));
        this.H = rp3Var;
        ff6Var.addView(rp3Var, ff6Var.indexOfChild(this.O), eff.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        ?? ap4Var = new ap4(context, this.resourceProvider);
        ho0 c2 = getBaseSimpleGlass().c.c(ap4Var, null, false);
        c2.q(Y0(true));
        c2.s(cn.M(18.0f));
        c2.r(cn.M(6.666f));
        ap4Var.setBlurredBackground(c2);
        ap4Var.setPadding(0, cn.M(7.0f), 0, cn.M(7.0f));
        ap4Var.setDelegate(new sp4(this, (byte) 24));
        ap4Var.a(0, 0, uo6.M0(2131747872, null));
        ap4Var.a(1, 1, uo6.M0(2131754355, null));
        ap4Var.J.setItemAnimator(null);
        ap4Var.M.f();
        ap4Var.j(1.0f, 0);
        this.y = ap4Var;
        this.simpleActionBar.addView((View) ap4Var, eff.e(-2, -2, 1));
        jo0 jo0Var = this.I0;
        if (jo0Var == null) {
            fb5 fb5Var = new fb5();
            this.a = fb5Var;
            fb5Var.a(getThemedColor(i2));
            jo0 jo0Var2 = new jo0(fb5Var, fb5Var, fb5Var);
            this.I0 = jo0Var2;
            jo0Var = jo0Var2;
        }
        s79 s79Var = new s79(context);
        this.L = s79Var;
        ho0 c3 = jo0Var.c(s79Var, new ao0(i2, this.resourceProvider), false);
        c3.r(cn.M(8.0f));
        c3.s(cn.M(22.0f));
        this.L.setBackground(c3);
        slf.b(this.L, 0.02f, 1.2f);
        d81 d81Var = new d81(this.resourceProvider, context, true);
        this.M = d81Var;
        d81Var.setUseWrapContent(true);
        this.M.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        this.M.setRoundRadius(19);
        this.M.i(uo6.M0(2131747858, null), false, true);
        this.M.setShowZero(true);
        this.M.setStateListAnimator(null);
        this.L.addView(this.M, eff.e(-2, -1, 17));
        this.L.setOnClickListener(new mz7(this, (byte) 0));
        ff6Var.addView(this.L, eff.e(-2, 60, 81));
        this.N = null;
        h2(false);
        x1();
        setBulletinDelegate(new k00(this, (byte) 15));
        int currentPosition = this.x.getCurrentPosition();
        int i3 = this.k0;
        if (currentPosition != i3) {
            this.l0 = true;
            this.x.setPosition(i3);
            this.l0 = false;
        }
        return ff6Var;
    }

    @Override
    public final boolean d0(MotionEvent motionEvent, boolean z) {
        int[] iArr;
        if (!f1(z)) {
            k08[] k08VarArr = this.b;
            int length = k08VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    j08 j08Var = k08VarArr[i].h;
                    if (k09.B(j08Var) && j08Var.x3) {
                        break;
                    }
                    i++;
                } else if (motionEvent.getPointerCount() <= 1) {
                    if (!this.R) {
                        eu1 eu1Var = this.x;
                        if (eu1Var != null && !eu1Var.s()) {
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

    public final void d2(int i) {
        j08 j08Var;
        if (!this.h && !this.Q && i == 1) {
            eu1 eu1Var = this.x;
            if (eu1Var == null || eu1Var.getCurrentPosition() == i) {
                k08 k08Var = this.b[i];
                HashSet hashSet = k08Var.f;
                if (!hashSet.isEmpty() && (j08Var = k08Var.h) != null && j08Var.getChildCount() != 0) {
                    j08 j08Var2 = k08Var.h;
                    int round = Math.round(T0(i));
                    int height = j08Var2.getHeight() - j08Var2.getPaddingBottom();
                    View m = j08Var2.i3.m(0);
                    if (m == null || m.getTop() < round - cn.M(1.0f)) {
                        int i2 = -1;
                        if (j08Var2.canScrollVertically(-1)) {
                            for (int i3 = 0; i3 < j08Var2.getChildCount(); i3++) {
                                View childAt = j08Var2.getChildAt(i3);
                                int U = RecyclerView.U(childAt);
                                if (U >= 0 && childAt.getTop() >= round - cn.M(1.0f) && childAt.getBottom() <= cn.M(1.0f) + height && (i2 < 0 || U < i2)) {
                                    i2 = U;
                                }
                            }
                            if (i2 >= 0) {
                                HashSet hashSet2 = new HashSet();
                                for (int i4 = 0; i4 < i2; i4++) {
                                    yrc G = j08Var2.j3.G(i4);
                                    if (G != null) {
                                        Object obj = G.H;
                                        if (obj instanceof qh7) {
                                            String M1 = M1(((qh7) obj).k);
                                            if (hashSet.contains(M1)) {
                                                hashSet2.add(M1);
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

    @Override
    public final void didReceivedNotification(int r12, int r13, java.lang.Object... r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o08.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final boolean e1(int i, qh7 qh7Var) {
        float f;
        l08 l08Var = (l08) this.Z.get(I1(i, qh7Var));
        if (l08Var != null) {
            f = l08Var.b;
        } else {
            f = this.Y.b;
        }
        if (f > 0.5f) {
            return true;
        }
        return false;
    }

    public final void e2(int i) {
        k08 k08Var;
        j08 j08Var;
        w18 w18Var;
        if (i == 0 && w18.f(this.currentAccount) && (j08Var = (k08Var = this.b[i]).h) != null && j08Var.j3 != null) {
            int K0 = j08Var.i3.K0();
            int M0 = k08Var.h.i3.M0();
            if (K0 >= 0) {
                int size = k08Var.h.j3.H.size();
                while (true) {
                    w18Var = this.t0;
                    if (K0 > M0 || K0 >= size) {
                        break;
                    }
                    yrc G = k08Var.h.j3.G(K0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof qh7) {
                            TLRPC.Message message = ((qh7) obj).k;
                            int i2 = w18Var.a;
                            if (w18.d(message) && w18.f(i2) && !w18Var.l) {
                                u18.b(i2).c(new q18(w18Var, message, (byte) 1));
                            }
                        }
                    }
                    K0++;
                }
                int i3 = 0;
                for (int i4 = M0 + 1; i4 < size && i3 < 12; i4++) {
                    yrc G2 = k08Var.h.j3.G(i4);
                    if (G2 != null) {
                        Object obj2 = G2.H;
                        if (obj2 instanceof qh7) {
                            TLRPC.Message message2 = ((qh7) obj2).k;
                            int i5 = w18Var.a;
                            if (w18.d(message2) && w18.f(i5) && !w18Var.l) {
                                String g = w18.g(message2);
                                if (!w18Var.c.containsKey(g) && !w18Var.d.containsKey(g)) {
                                    u18.b(i5).c(new q18(w18Var, message2, (byte) 0));
                                }
                            }
                            i3++;
                        }
                    }
                }
            }
        }
    }

    public final boolean f1(boolean z) {
        j08 j08Var;
        k08 k08Var;
        if (uo6.a0 == z) {
            boolean z2 = this.R;
            k08[] k08VarArr = this.b;
            if (z2) {
                k08Var = k08VarArr[2];
            } else {
                eu1 eu1Var = this.x;
                if (eu1Var != null) {
                    k08Var = k08VarArr[eu1Var.getCurrentPosition()];
                } else {
                    j08Var = null;
                    if (!k09.B(j08Var) && j08Var.r3) {
                        return true;
                    }
                }
            }
            j08Var = k08Var.h;
            return !k09.B(j08Var) ? false : false;
        }
        return false;
    }

    public final void g1(j08 j08Var) {
        this.s0 = null;
        if (this.b[1].h != j08Var) {
            return;
        }
        j08Var.j3.O(false);
        j08Var.B0(0);
        j08Var.setTranslationY(cn.M(12.0f));
        j08Var.animate().alpha(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(k93.h).withEndAction(null).start();
        this.glassEngine.g();
    }

    public final void g2(k08 k08Var) {
        j08 j08Var = k08Var.h;
        if (j08Var != null) {
            j08Var.j3.O(true);
        }
        if (k08Var.h != null && w18.f(this.currentAccount)) {
            int i = 0;
            while (true) {
                k08[] k08VarArr = this.b;
                if (i < k08VarArr.length) {
                    if (k08VarArr[i] == k08Var) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                k08Var.h.post(new nz7(this, i, (byte) 0));
            }
        }
    }

    public final void h1(int r28, defpackage.k08 r29, android.content.Context r30, java.util.ArrayList r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o08.h1(int, k08, android.content.Context, java.util.ArrayList):void");
    }

    public final void h2(boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o08.h2(boolean):void");
    }

    public final void i1(int r29, defpackage.k08 r30, defpackage.yrc r31, android.view.View r32, java.lang.Float r33, java.lang.Float r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o08.i1(int, k08, yrc, android.view.View, java.lang.Float, java.lang.Float):void");
    }

    public final void i2(boolean z) {
        int i;
        vi9 vi9Var;
        c4b c4bVar = this.P;
        if (c4bVar != null) {
            if (this.X) {
                i = 2131747876;
            } else {
                i = 2131747873;
            }
            c4bVar.setContentDescription(uo6.M0(i, null));
            yi9 iconView = this.P.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.y0 == null) {
                vi9 vi9Var2 = new vi9(2131624108, cn.M(24.0f), cn.M(24.0f));
                vi9Var2.N(iconView);
                vi9Var2.F(true);
                vi9Var2.h = true;
                vi9Var2.G(0);
                this.y0 = vi9Var2;
                vi9 vi9Var3 = new vi9(2131624105, cn.M(24.0f), cn.M(24.0f));
                vi9Var3.N(iconView);
                vi9Var3.F(true);
                vi9Var3.h = true;
                vi9Var3.G(0);
                this.z0 = vi9Var3;
            }
            if (this.X) {
                vi9Var = this.z0;
            } else {
                vi9Var = this.y0;
            }
            if (z && (Build.VERSION.SDK_INT < 26 || ValueAnimator.areAnimatorsEnabled())) {
                this.y0.I(0);
                this.z0.I(0);
                iconView.setImageDrawable(vi9Var);
                vi9Var.start();
                return;
            }
            vi9Var.stop();
            vi9Var.J(vi9Var.e[0] - 1, false, false);
            iconView.setImageDrawable(vi9Var);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final Boolean j1(final int i, yrc yrcVar, View view) {
        boolean z;
        final qh7 qh7Var;
        d76 d76Var;
        final int i2;
        int width;
        int i3;
        Bundle bundle;
        String str;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        int i4;
        boolean z2;
        int i5;
        o08 o08Var = this;
        if (view instanceof eh4) {
            o08Var.Z1((eh4) view);
            return Boolean.TRUE;
        }
        Object obj = yrcVar.H;
        if ((obj instanceof qh7) && (view instanceof vh4)) {
            vh4 vh4Var = (vh4) view;
            final qh7 qh7Var2 = (qh7) obj;
            ArrayList arrayList = (ArrayList) yrcVar.I;
            l08 l08Var = (l08) o08Var.Z.get(I1(i, qh7Var2));
            if (l08Var == null) {
                l08Var = o08Var.Y;
            }
            if (!l08Var.b() && o08Var.fragmentView != null) {
                if (i != 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (arrayList == null || arrayList.isEmpty()) {
                    arrayList = new ArrayList(Collections.singletonList(qh7Var2));
                }
                final ArrayList arrayList2 = arrayList;
                if (!o08Var.e1(i, qh7Var2)) {
                    if (o08Var.getParentActivity() != null) {
                        Point point = cn.q;
                        if (point.x <= point.y) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", -qh7.E0(qh7Var2.k));
                            bundle2.putInt("message_id", qh7Var2.i1());
                            if (o08Var.getMessagesController().C(bundle2, o08Var, null, null)) {
                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232598, 2, o08Var.resourceProvider, o08Var.getParentActivity());
                                if (z) {
                                    actionBarPopupWindow$ActionBarPopupWindowLayout2.a(o08Var.N0(12, new Runnable(o08Var) {
                                        public final o08 b;

                                        {
                                            this.b = o08Var;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            qh7 qh7Var3 = qh7Var2;
                                            int i6 = i;
                                            o08 o08Var2 = this.b;
                                            switch (b) {
                                                case 0:
                                                    o08Var2.finishPreviewFragment();
                                                    o08Var2.V1(i6, qh7Var3, true);
                                                    return;
                                                default:
                                                    o08Var2.finishPreviewFragment();
                                                    o08Var2.V1(i6, qh7Var3, false);
                                                    return;
                                            }
                                        }
                                    }, new Runnable(o08Var) {
                                        public final o08 b;

                                        {
                                            this.b = o08Var;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            qh7 qh7Var3 = qh7Var2;
                                            int i6 = i;
                                            o08 o08Var2 = this.b;
                                            switch (b) {
                                                case 0:
                                                    o08Var2.finishPreviewFragment();
                                                    o08Var2.V1(i6, qh7Var3, true);
                                                    return;
                                                default:
                                                    o08Var2.finishPreviewFragment();
                                                    o08Var2.V1(i6, qh7Var3, false);
                                                    return;
                                            }
                                        }
                                    }), eff.o(-1, 64));
                                    actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new l8(o08Var.getParentActivity(), o08Var.resourceProvider), eff.o(-1, 8));
                                }
                                final String L0 = o08Var.L0(i, qh7Var2);
                                if (L0 != null) {
                                    boolean z3 = !z;
                                    boolean[] zArr = new boolean[1];
                                    String G0 = onc.G0(L0, zArr, null);
                                    if (zArr[0]) {
                                        i5 = 2131751280;
                                    } else {
                                        i5 = 2131751279;
                                    }
                                    i4 = 2131745015;
                                    bundle = bundle2;
                                    str = null;
                                    c8 L1 = L1(actionBarPopupWindow$ActionBarPopupWindowLayout2, z3, false, 2131232083, uo6.a0(null, null, i5, G0), new Runnable(o08Var) {
                                        public final o08 b;

                                        {
                                            this.b = o08Var;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            String str2 = L0;
                                            o08 o08Var2 = this.b;
                                            switch (b) {
                                                case 0:
                                                    o08Var2.K0(str2);
                                                    return;
                                                default:
                                                    o08Var2.K0(str2);
                                                    return;
                                            }
                                        }
                                    });
                                    actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                    L1.setMultiline(false);
                                } else {
                                    bundle = bundle2;
                                    str = null;
                                    actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                    i4 = 2131745015;
                                }
                                if (!z && L0 == null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                                L1(actionBarPopupWindow$ActionBarPopupWindowLayout3, z2, true, 2131232378, uo6.M0(i4, str), new Runnable(this) {
                                    public final o08 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void run() {
                                        switch (r5) {
                                            case 0:
                                                this.b.Q0(i, qh7Var2, arrayList2);
                                                return;
                                            default:
                                                this.b.Q0(i, qh7Var2, arrayList2);
                                                return;
                                        }
                                    }
                                });
                                V0();
                                View view2 = this.fragmentView;
                                if (view2 != null && view2.getWidth() != 0) {
                                    if (this.H0 == null) {
                                        wb wbVar = new wb((byte) 22, getParentActivity(), this);
                                        this.H0 = wbVar;
                                        wbVar.setForeground(new ColorDrawable(mr2.p(getThemedColor(d7c.X5), 100)));
                                        this.H0.setImportantForAccessibility(2);
                                        this.H0.setOnClickListener(new mz7(this, (byte) 1));
                                        ((FrameLayout) this.fragmentView).addView(this.H0, eff.c(-1.0f, -1));
                                    }
                                    int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
                                    int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
                                    Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                                    createBitmap.eraseColor(getThemedColor(d7c.X5));
                                    Canvas canvas = new Canvas(createBitmap);
                                    canvas.scale(0.11111111f, 0.11111111f);
                                    this.H0.setVisibility(8);
                                    this.fragmentView.draw(canvas);
                                    Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / 180));
                                    this.H0.setBackground(new BitmapDrawable(getParentActivity().getResources(), createBitmap));
                                    this.H0.setAlpha(0.0f);
                                    this.H0.setVisibility(0);
                                    this.H0.bringToFront();
                                    X1(false);
                                }
                                B0(i, qh7Var2);
                                wx1 wx1Var = new wx1(bundle);
                                if (presentFragmentAsPreviewWithMenu(wx1Var, actionBarPopupWindow$ActionBarPopupWindowLayout3)) {
                                    wx1Var.ra = true;
                                } else {
                                    a1();
                                }
                            }
                        }
                    }
                } else {
                    final d76 K = d76.K(o08Var, vh4Var);
                    if (z) {
                        Runnable runnable = new Runnable(o08Var) {
                            public final o08 b;

                            {
                                this.b = o08Var;
                            }

                            @Override
                            public final void run() {
                                byte b = r5;
                                qh7 qh7Var3 = qh7Var2;
                                int i6 = i;
                                d76 d76Var2 = K;
                                o08 o08Var2 = this.b;
                                o08Var2.getClass();
                                switch (b) {
                                    case 0:
                                        d76Var2.v();
                                        o08Var2.V1(i6, qh7Var3, true);
                                        return;
                                    default:
                                        d76Var2.B = true;
                                        d76Var2.v();
                                        o08Var2.V1(i6, qh7Var3, false);
                                        return;
                                }
                            }
                        };
                        o08Var = this;
                        Runnable runnable2 = new Runnable(o08Var) {
                            public final o08 b;

                            {
                                this.b = o08Var;
                            }

                            @Override
                            public final void run() {
                                byte b = r5;
                                qh7 qh7Var3 = qh7Var2;
                                int i6 = i;
                                d76 d76Var2 = K;
                                o08 o08Var2 = this.b;
                                o08Var2.getClass();
                                switch (b) {
                                    case 0:
                                        d76Var2.v();
                                        o08Var2.V1(i6, qh7Var3, true);
                                        return;
                                    default:
                                        d76Var2.B = true;
                                        d76Var2.v();
                                        o08Var2.V1(i6, qh7Var3, false);
                                        return;
                                }
                            }
                        };
                        d76Var = K;
                        i2 = i;
                        qh7Var = qh7Var2;
                        d76Var.q(o08Var.N0(22, runnable, runnable2));
                        d76Var.k();
                    } else {
                        qh7Var = qh7Var2;
                        d76Var = K;
                        i2 = i;
                    }
                    final String L02 = o08Var.L0(i2, qh7Var);
                    if (L02 != null) {
                        boolean[] zArr2 = new boolean[1];
                        String G02 = onc.G0(L02, zArr2, null);
                        if (zArr2[0]) {
                            i3 = 2131751280;
                        } else {
                            i3 = 2131751279;
                        }
                        d76Var.b(2131232083, uo6.a0(null, null, i3, G02), new Runnable(o08Var) {
                            public final o08 b;

                            {
                                this.b = o08Var;
                            }

                            @Override
                            public final void run() {
                                byte b = r3;
                                String str2 = L02;
                                o08 o08Var2 = this.b;
                                switch (b) {
                                    case 0:
                                        o08Var2.K0(str2);
                                        return;
                                    default:
                                        o08Var2.K0(str2);
                                        return;
                                }
                            }
                        }, false);
                        d76Var.H();
                    }
                    d76Var.b(2131232378, uo6.M0(2131745015, null), new Runnable(o08Var) {
                        public final o08 b;

                        {
                            this.b = o08Var;
                        }

                        @Override
                        public final void run() {
                            switch (r5) {
                                case 0:
                                    this.b.Q0(i2, qh7Var, arrayList2);
                                    return;
                                default:
                                    this.b.Q0(i2, qh7Var, arrayList2);
                                    return;
                            }
                        }
                    }, false);
                    int[] iArr = new int[2];
                    o08Var.fragmentView.getLocationInWindow(iArr);
                    int R0 = o08Var.R0() + iArr[1];
                    int M = cn.M(72.0f) + ((o08Var.fragmentView.getRootView().getHeight() - iArr[1]) - o08Var.fragmentView.getHeight()) + o08Var.K;
                    float M2 = (width - cn.M(16.0f)) / vh4Var.getWidth();
                    float M3 = cn.M(22.0f) / M2;
                    d76Var.Z(new h08(M3, M2, o08Var.getThemedColor(d7c.X5)));
                    d76Var.C = cn.M(22.0f);
                    d76Var.y = true;
                    d76Var.z = true;
                    d76Var.D = 0.5f;
                    d76Var.l = (int) M3;
                    d76Var.k = 0;
                    d76Var.u = true;
                    d76Var.v = true;
                    d76Var.S = true;
                    d76Var.b0 = M2;
                    d76Var.c0 = true;
                    d76Var.a0 = true;
                    d76Var.W = R0;
                    d76Var.X = M;
                    d76Var.o0 = true;
                    d76Var.g0 = true;
                    d76Var.c0();
                }
            }
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public final void j2(int r11, boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o08.j2(int, boolean):void");
    }

    @Override
    public final jb5 k() {
        return getBaseSimpleGlass().e();
    }

    public final void k1() {
        int P0 = P0();
        if (P0 == 2) {
            if (this.n0 == 0) {
                if (this.s0 == null) {
                    this.s0 = c2();
                }
                HashSet hashSet = new HashSet();
                ArrayList d = g18.d(this.currentAccount);
                int size = d.size();
                int i = 0;
                while (i < size) {
                    Object obj = d.get(i);
                    i++;
                    hashSet.add(Integer.valueOf(((ip7) obj).a));
                }
                HashSet hashSet2 = new HashSet(this.o0);
                hashSet2.retainAll(hashSet);
                g18.n(this.currentAccount, hashSet, hashSet2);
                this.n0 = (byte) 2;
                g2(this.b[1]);
                h2(true);
                g18.l(this.currentAccount, new pz7(this, (byte) 1));
            }
        } else if (P0 == 3) {
            s0(true);
        } else if (!this.f) {
            HashSet hashSet3 = this.d;
            if (!hashSet3.isEmpty() && !hashSet3.equals(this.e)) {
                this.f = true;
                h2(true);
                TLMethod_feed_setInterestCategories tLMethod_feed_setInterestCategories = new TLMethod_feed_setInterestCategories();
                tLMethod_feed_setInterestCategories.category_ids.addAll(hashSet3);
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_feed_setInterestCategories, new ao7(this, tLMethod_feed_setInterestCategories, (byte) 3)), this.classGuid);
            }
        }
    }

    public final void k2(int i) {
        FrameLayout frameLayout;
        if ((i != 0 && i != 1) || (frameLayout = this.b[i].k) == null) {
            return;
        }
        frameLayout.setTranslationY(T0(i) - cn.M(4.0f));
    }

    public final void l1(org.telegram.tgnet.TLObject r18, defpackage.k08 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o08.l1(org.telegram.tgnet.TLObject, k08):void");
    }

    public final void l2(int i) {
        k08 k08Var;
        int i1;
        String str;
        k08 k08Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        j08 j08Var = k08Var2.h;
        int i2 = 0;
        while (j08Var != null && i2 < j08Var.getChildCount()) {
            View childAt = j08Var.getChildAt(i2);
            if (childAt instanceof vh4) {
                vh4 vh4Var = (vh4) childAt;
                if (vh4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    qh7 message = vh4Var.getMessage();
                    float y = childAt.getY() + j08Var.getTranslationY();
                    ti4 ti4Var = (ti4) k08Var2.d.get(M1(message.k));
                    long E0 = qh7.E0(message.k);
                    Integer num = (Integer) k08Var2.e.get(M1(message.k));
                    if (num != null) {
                        i1 = num.intValue();
                    } else {
                        i1 = message.i1();
                    }
                    int i3 = i1;
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = j08Var.getPaddingTop();
                    k08Var = k08Var2;
                    float height2 = j08Var.getHeight() - Math.max(j08Var.getPaddingBottom(), this.S);
                    if (ti4Var == null) {
                        ti4Var = J0;
                    }
                    qh7 message2 = vh4Var.getMessage();
                    if (!e1(i, message2)) {
                        str = "card";
                    } else {
                        l08 l08Var = (l08) this.a0.get(I1(i, message2));
                        if (vh4Var.b0 && vh4Var.G0 > vh4Var.H0 && (l08Var == null || l08Var.b < 1.0f)) {
                            str = "cut";
                        } else {
                            str = "whole";
                        }
                    }
                    ui4 a = h9f.a(E0, i3, j, y, height, paddingTop, height2, new ti4(ti4Var.a, ti4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    k08Var2 = k08Var;
                }
            }
            k08Var = k08Var2;
            i2++;
            k08Var2 = k08Var;
        }
        this.c0[i].a.d(arrayList);
    }

    public final void m1(TLObject tLObject) {
        if (this.h) {
            return;
        }
        this.n = false;
        boolean z = tLObject instanceof TL_feed.TL_interestCategories;
        k08[] k08VarArr = this.b;
        if (!z) {
            this.r = true;
            g2(k08VarArr[0]);
            return;
        }
        TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
        int i = this.currentAccount;
        g18 e = g18.e(i);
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
        g2(k08VarArr[0]);
    }

    public final void m2() {
        eu1 eu1Var;
        int i;
        int i2;
        float f;
        int i3;
        if (this.H != null && (eu1Var = this.x) != null) {
            int currentPosition = eu1Var.getCurrentPosition();
            float positionAnimated = this.x.getPositionAnimated();
            float f2 = currentPosition;
            float abs = Math.abs(positionAnimated - f2);
            if (positionAnimated > f2) {
                i = currentPosition + 1;
            } else {
                i = currentPosition - 1;
            }
            float V1 = cn.V1(U1(currentPosition), U1(i), abs);
            float R0 = (R0() - cn.M(9.0f)) - V1;
            float U0 = U0();
            this.H.setTranslationY(cn.V1(R0, U0, this.I));
            this.x.setTranslationY((U0 - R0) * this.I);
            float V12 = cn.V1(1.0f - (V1 / cn.M(48.0f)), 1.0f, this.I);
            this.H.setAlpha(V12);
            rp3 rp3Var = this.H;
            int i4 = 4;
            if (V12 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            rp3Var.setVisibility(i2);
            this.H.setBlurredBackgroundVisibility(this.I);
            rp3 rp3Var2 = this.H;
            if (this.I > 0.0f) {
                f = cn.M(1.0f);
            } else {
                f = 0.0f;
            }
            rp3Var2.setTranslationZ(f);
            float f3 = 1.0f - this.I;
            c08 c08Var = this.y;
            if (c08Var != null) {
                c08Var.setAlpha(f3);
            }
            b4b b4bVar = this.W;
            if (b4bVar != null) {
                b4bVar.setAlpha(f3);
                b4b b4bVar2 = this.W;
                if (f3 > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
                b4bVar2.setVisibility(i3);
                v3b v3bVar = this.simpleActionBar;
                if (v3bVar != null) {
                    v3bVar.setMenuPillAlpha(f3);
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
            k2(0);
            k2(1);
        }
    }

    public final q08 n0(int i) {
        boolean z;
        if (i >= 0) {
            q08[] q08VarArr = this.x0;
            if (i < q08VarArr.length) {
                if (q08VarArr[i] == null) {
                    int i2 = this.currentAccount;
                    if (i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    q08VarArr[i] = new q08(i2, z);
                }
                return q08VarArr[i];
            }
            return null;
        }
        return null;
    }

    public final void n1(org.telegram.tgnet.TLObject r18, defpackage.k08 r19, int r20, boolean r21, java.lang.String r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o08.n1(org.telegram.tgnet.TLObject, k08, int, boolean, java.lang.String, boolean):void");
    }

    public final void o1(k08 k08Var, int i, ls7 ls7Var) {
        boolean z;
        if (!this.h) {
            k08Var.D = false;
            k08Var.E = true;
            if (ls7Var != null) {
                ArrayList arrayList = ls7Var.c;
                ArrayList arrayList2 = ls7Var.b;
                ArrayList arrayList3 = ls7Var.a;
                if (!arrayList2.isEmpty()) {
                    getMessagesController().p4(arrayList2, true);
                }
                if (!arrayList.isEmpty()) {
                    getMessagesController().i4(arrayList, true);
                }
                if (i == 0 && this.i0 == 0) {
                    this.i0 = ls7Var.f;
                }
                if (i == 0 && !arrayList3.isEmpty() && Math.max(0L, System.currentTimeMillis() - this.i0) >= 3600000) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && !k08Var.u) {
                    k08Var.A = true;
                }
                if (k08Var.a.isEmpty() && !arrayList3.isEmpty() && !z) {
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList3.get(i2);
                        i2++;
                        p0(k08Var, (TLRPC.Message) obj, -1);
                    }
                    k08Var.I = ls7Var.d;
                    k08Var.J = ls7Var.e;
                    k08Var.u = true;
                    j08 j08Var = k08Var.h;
                    if (j08Var != null) {
                        j08Var.j3.O(false);
                        if (i == 0) {
                            j08 j08Var2 = this.b[0].h;
                            String string = cq7.w1(this.currentAccount).d4.getString("news_for_you_post", null);
                            if (j08Var2 != null) {
                                jtc jtcVar = j08Var2.j3;
                                if (string != null) {
                                    int i3 = 0;
                                    while (true) {
                                        if (i3 >= jtcVar.H.size()) {
                                            break;
                                        }
                                        yrc G = jtcVar.G(i3);
                                        if (G != null) {
                                            Object obj2 = G.H;
                                            if ((obj2 instanceof qh7) && string.equals(M1(((qh7) obj2).k))) {
                                                j08Var2.i3.g1(i3, cq7.w1(this.currentAccount).d4.getInt("news_for_you_offset", 0));
                                                break;
                                            }
                                        }
                                        i3++;
                                    }
                                }
                            }
                        }
                        k08Var.h.post(new nz7(this, i, (byte) 4));
                    }
                    A1(i);
                    return;
                }
            }
            if (!k08Var.u) {
                y1(i, false);
            } else if (k08Var.G) {
                A1(i);
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.Q) {
            if (z) {
                E0();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        dx5 dx5Var = this.parentLayout;
        if (dx5Var != null && ((ActionBarLayout) dx5Var).w()) {
            return;
        }
        a1();
    }

    @Override
    public final boolean onFragmentCreate() {
        String str;
        int i = 0;
        if (!super.onFragmentCreate()) {
            return false;
        }
        getNotificationCenter().b(this, v28.Q);
        getNotificationCenter().b(this, 1);
        getNotificationCenter().b(this, v28.R);
        getNotificationCenter().b(this, v28.S);
        getNotificationCenter().b(this, v28.r);
        w1();
        this.k0 = g18.e(this.currentAccount).c ? 1 : 0;
        int i2 = this.currentAccount;
        ConnectionsManager.getInstance(i2).sendRequest(new TLMethod_feed_getSettings(), new zy0(i2, (byte) 3));
        this.i0 = cq7.w1(this.currentAccount).d4.getLong("news_for_you_viewed", 0L);
        while (true) {
            ri4[] ri4VarArr = this.c0;
            if (i >= ri4VarArr.length) {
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
            ri4VarArr[i] = new ri4(i3, str);
            i++;
        }
        cn.h3(this.d0, 100L);
        String i4 = si4.i(this.currentAccount);
        if (i4 != null) {
            si4.e.postRunnable(new nz2(i4, (byte) 1));
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        ri4[] ri4VarArr;
        k08[] k08VarArr;
        HashMap hashMap = this.F0;
        for (n08 n08Var : hashMap.values()) {
            getFileLoader().f(n08Var.b);
        }
        hashMap.clear();
        a1();
        this.h = true;
        cn.r(this.d0);
        cj4 cj4Var = this.e0;
        cj4Var.e &= cj4Var.d;
        cj4Var.b();
        for (ri4 ri4Var : this.c0) {
            ri4Var.a.b(false);
            ri4Var.a();
        }
        h8b h8bVar = this.Y.c;
        if (h8bVar != null) {
            h8bVar.d();
        }
        for (l08 l08Var : this.Z.values()) {
            h8b h8bVar2 = l08Var.c;
            if (h8bVar2 != null) {
                h8bVar2.d();
            }
        }
        for (l08 l08Var2 : this.a0.values()) {
            h8b h8bVar3 = l08Var2.c;
            if (h8bVar3 != null) {
                h8bVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.j1.d.remove(this);
        }
        oz7 oz7Var = this.V;
        if (oz7Var != null) {
            cn.r(oz7Var);
        }
        getNotificationCenter().n(this, v28.Q);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, v28.R);
        getNotificationCenter().n(this, v28.S);
        getNotificationCenter().n(this, v28.r);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (k08 k08Var : this.b) {
            yz7 yz7Var = k08Var.K;
            if (yz7Var != null) {
                cn.r(yz7Var);
                k08Var.K.run();
            }
            k08Var.h = null;
            k08Var.i = null;
            k08Var.j = null;
            k08Var.k = null;
            k08Var.l = null;
            k08Var.m = null;
            k08Var.n = null;
            k08Var.o = null;
            k08Var.p = null;
            k08Var.q = null;
            k08Var.r = null;
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        if (this.j0) {
            R1();
        }
    }

    @Override
    public final void onResume() {
        eu1 eu1Var;
        super.onResume();
        dx5 dx5Var = this.parentLayout;
        if (dx5Var == null || !((ActionBarLayout) dx5Var).w()) {
            a1();
        }
        C0();
        if (this.g0 && (eu1Var = this.x) != null) {
            A1(eu1Var.getCurrentPosition());
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            fb5 fb5Var = this.a;
            if (fb5Var != null) {
                fb5Var.a(getThemedColor(d7c.X5));
            }
            rp3 rp3Var = this.H;
            if (rp3Var != null) {
                rp3Var.updateColors();
            }
            getThemedColor(d7c.h6);
            for (int i = 0; i < 2; i++) {
                k08 k08Var = this.b[i];
                int i2 = d7c.Bi;
                int themedColor = getThemedColor(i2);
                TextView textView = k08Var.o;
                if (textView != null) {
                    textView.setTextColor(themedColor);
                }
                ImageView imageView = k08Var.n;
                if (imageView != null) {
                    imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                }
                LinearLayout linearLayout = k08Var.m;
                if (linearLayout != null) {
                    int M = cn.M(19.0f);
                    int themedColor2 = getThemedColor(d7c.xi);
                    int q1 = d7c.q1(0.18f, getThemedColor(i2));
                    linearLayout.setBackground(d7c.h0(M, M, M, M, themedColor2, q1, q1));
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            a1();
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        wb wbVar = this.H0;
        if (wbVar != null && wbVar.getVisibility() == 0) {
            wb wbVar2 = this.H0;
            if (z) {
                f = 1.0f - f;
            }
            wbVar2.setAlpha(f);
        }
    }

    public final boolean p0(k08 k08Var, TLRPC.Message message, int i) {
        int i2 = 0;
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = qh7.E0(message) + ":" + message.id;
            HashSet hashSet = k08Var.b;
            ArrayList arrayList = k08Var.a;
            if (hashSet.add(str)) {
                qh7 qh7Var = new qh7(this.currentAccount, message, false, false);
                if (k08Var == this.b[2]) {
                    qh7Var.Y5(this.U, true);
                }
                HashMap hashMap = k08Var.e;
                String M1 = M1(message);
                int i3 = message.id;
                Integer num = (Integer) hashMap.get(M1);
                if (num == null || i3 < num.intValue()) {
                    hashMap.put(M1, Integer.valueOf(i3));
                }
                if (message.grouped_id != 0) {
                    long E0 = qh7.E0(qh7Var.k);
                    long j = qh7Var.k.grouped_id;
                    while (true) {
                        IdentityHashMap identityHashMap = k08Var.c;
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        if (obj instanceof qh7) {
                            qh7 qh7Var2 = (qh7) obj;
                            TLRPC.Message message2 = qh7Var2.k;
                            if (message2.grouped_id == j && qh7.E0(message2) == E0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(qh7Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = jz6.s(qh7Var2);
                                }
                                arrayList2.add(qh7Var);
                                Collections.sort(arrayList2, new iv7((byte) 1));
                                if (TextUtils.isEmpty(qh7Var2.k.message) && !TextUtils.isEmpty(qh7Var.k.message)) {
                                    identityHashMap.remove(qh7Var2);
                                    arrayList.set(i2, qh7Var);
                                } else {
                                    qh7Var = qh7Var2;
                                }
                                identityHashMap.put(qh7Var, arrayList2);
                                return true;
                            }
                        }
                        i2++;
                    }
                }
                if (i < 0) {
                    arrayList.add(qh7Var);
                    return true;
                }
                arrayList.add(i, qh7Var);
                return true;
            }
        }
        return false;
    }

    public final wh4 p1(Context context, boolean z) {
        return new wh4(this.resourceProvider, context, !z);
    }

    @Override
    public final void q(ipd ipdVar) {
        int i = ipdVar.a.f(8).d;
        if (this.S == i) {
            return;
        }
        this.S = i;
        h2(false);
    }

    public final void q1(TLObject tLObject, TLMethod_feed_setInterestCategories tLMethod_feed_setInterestCategories) {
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
            TL_feed.TL_interestCategories f = g18.f(i);
            if (f != null) {
                f.selected = new ArrayList<>(arrayList);
                g18.e(i).r(i);
            }
            this.s = true;
            k08[] k08VarArr = this.b;
            for (int size = k08VarArr[0].a.size() - 1; size >= 0; size--) {
                if (k08VarArr[0].a.get(size) instanceof TL_feed.TL_feedItemInterestCategories) {
                    k08VarArr[0].a.remove(size);
                }
            }
            g2(k08VarArr[0]);
            u51 Q = b61.b0(this).Q(2131623990, 36, uo6.M0(2131747866, null));
            y41 y41Var = Q.e;
            Q.l = true;
            y41Var.pillStyle = true;
            y41Var.f();
            if (y41Var instanceof b51) {
                int themedColor = getThemedColor(d7c.qj);
                ((b51) y41Var).a.setColorFilter(new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, Color.red(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.green(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.blue(themedColor), 0.33333334f, 0.33333334f, 0.33333334f, 0.0f, 0.0f}));
            }
            Q.j();
        } else {
            bxb.v(null, 2131747867, b61.b0(this), null);
        }
        h2(true);
    }

    public final void r0(boolean z) {
        if (this.n0 != 0) {
            return;
        }
        if (this.s0 == null) {
            this.s0 = c2();
        }
        int i = this.currentAccount;
        if (!cq7.w1(i).d4.getBoolean("news_src_archive_answered", false)) {
            cq7.w1(i).d4.edit().putBoolean("news_src_archive_answered", true).apply();
        }
        g18 e = g18.e(i);
        e.a = z;
        e.q(i);
        if (b2() != 2) {
            this.n0 = (byte) 1;
        }
        this.r0 = false;
        g2(this.b[1]);
        g18.l(this.currentAccount, new pz7(this, (byte) 1));
    }

    public final void r1() {
        eq5.V0(getParentActivity(), this, this.resourceProvider, null);
    }

    public final void s0(boolean z) {
        if (this.v0) {
            return;
        }
        if (z) {
            g18.o(this.currentAccount, this.w0);
        }
        int i = this.currentAccount;
        if (!cq7.w1(i).d4.getBoolean("news_tr_answered", false)) {
            cq7.w1(i).d4.edit().putBoolean("news_tr_answered", true).apply();
        }
        g18 e = g18.e(i);
        e.d = z;
        e.q(i);
        this.v0 = true;
        g2(this.b[0]);
        h2(true);
        if (z) {
            g18.k(this.currentAccount, new pz7(this, (byte) 0));
        } else {
            cn.h3(new oz7(this, (byte) 4), 420L);
        }
        v0();
    }

    public final void s1(d76 d76Var, p08 p08Var) {
        d76Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = p08Var.b;
            b61 b0 = b61.b0(this);
            z6c z6cVar = this.resourceProvider;
            oz7 oz7Var = new oz7(this, (byte) 6);
            xz7 xz7Var = new xz7(this, p08Var, (byte) 3);
            int i2 = gs9.u1;
            if (parentActivity == null) {
                return;
            }
            TLMethod_messages_reportSponsoredMessage tLMethod_messages_reportSponsoredMessage = new TLMethod_messages_reportSponsoredMessage();
            byte[] bArr = tL_sponsoredMessage.random_id;
            tLMethod_messages_reportSponsoredMessage.random_id = bArr;
            tLMethod_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_reportSponsoredMessage, new jd5(parentActivity, z6cVar, 0L, bArr, xz7Var, b0, oz7Var, i));
        }
    }

    public final void t0(int i) {
        View m;
        float Z0;
        float Z02;
        float max;
        g08 g08Var = this.b0[i];
        j08 j08Var = this.b[i].h;
        if (g08Var != null && j08Var != null && (m = j08Var.i3.m(g08Var.e)) != null) {
            boolean z = g08Var.h;
            l08 l08Var = this.Y;
            if (z) {
                float Z03 = Z0(m, -1.0f);
                float f = g08Var.i - (g08Var.j * Z03);
                float f2 = g08Var.k;
                if (f2 >= 1.0f) {
                    max = 0.0f;
                } else {
                    max = Math.max(0.0f, Math.min(1.0f, (l08Var.a - f2) / (1.0f - f2)));
                }
                float f3 = g08Var.n;
                float f4 = 1.0f - max;
                Z0 = f3 - (Math.max(0.0f, f3 - g08Var.l) * f4);
                float f5 = g08Var.o;
                float max2 = (Math.max(0.0f, g08Var.m - f5) * f4) + f5;
                if (f + Z03 > max2) {
                    f = max2 - Z03;
                }
                if (f >= Z0) {
                    Z0 = f;
                }
            } else {
                if (!g08Var.d) {
                    g08Var.b = Math.round(Z02) - ((g08Var.f + g08Var.g) - (Z0(m, l08Var.b) / 2.0f));
                    g08Var.d = true;
                }
                Z0 = ((g08Var.f + g08Var.g) - (Z0(m, -1.0f) / 2.0f)) + g08Var.b;
            }
            g08Var.a = Z0;
            g08Var.c = true;
            j08Var.i3.g1(g08Var.e, Math.round(Z0) - j08Var.getPaddingTop());
        }
    }

    public final void t1() {
        if (this.v0) {
            return;
        }
        this.u0 = true;
        HashSet hashSet = this.w0;
        hashSet.clear();
        HashSet g = g18.g(this.currentAccount);
        if (g == null) {
            g = g18.c(this.currentAccount);
        }
        hashSet.addAll(g);
        hashSet.remove(w18.l(this.currentAccount));
        g2(this.b[0]);
        h2(true);
    }

    public final void u1(String str) {
        if (str.equals(w18.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.w0;
        if (equals) {
            whf.b(this, ki4.S, w18.l(this.currentAccount), new HashSet(hashSet), null, new pz7(this, (byte) 6));
            return;
        }
        if (!hashSet.remove(str)) {
            hashSet.add(str);
        }
        g2(this.b[0]);
        h2(true);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        k08[] k08VarArr;
        for (k08 k08Var : this.b) {
            if (k08Var.h != null) {
                for (int i = 0; i < k08Var.h.getChildCount(); i++) {
                    View childAt = k08Var.h.getChildAt(i);
                    if (childAt instanceof vh4) {
                        ((vh4) childAt).D(true);
                    }
                }
            }
        }
        e2(0);
    }

    public final void v1() {
        this.glassEngine.g();
    }

    public final void w1() {
        if (!this.h && !cq7.w1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false)) {
            cq7 messagesController = getMessagesController();
            if (!messagesController.Y1.get(1) && messagesController.Y0(1).size() < 1000) {
                boolean z = messagesController.Z1.get(1);
                boolean z2 = !z;
                if (!z || !messagesController.a2.get(1)) {
                    messagesController.i3(1, -1, 100, z2, null);
                }
            }
        }
    }

    public final void x0(vi4 vi4Var, boolean z, String str) {
        boolean z2;
        if (PhotoViewer.D0() && PhotoViewer.r0().W0()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.e0.a(vi4Var, z, z2);
        si4.c(this.currentAccount, vi4Var, str);
    }

    public final void x1() {
        if (!this.n && !this.h) {
            this.n = true;
            this.r = false;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new TLMethod_feed_getInterestCategories(), new sz7(this, (byte) 0)), this.classGuid);
        }
    }

    @Override
    public final void y() {
        int i;
        if (this.R) {
            i = 2;
        } else {
            eu1 eu1Var = this.x;
            if (eu1Var != null) {
                i = eu1Var.getCurrentPosition();
            } else {
                i = -1;
            }
        }
        if (i >= 0) {
            k08[] k08VarArr = this.b;
            if (k08VarArr[i].h != null) {
                if (i == 1 && k08VarArr[1].H) {
                    E1(1);
                } else {
                    S1(i);
                }
            }
        }
    }

    public final void y0(ArrayList arrayList, ArrayList arrayList2) {
        getMessagesController().p4(arrayList, false);
        getMessagesController().i4(arrayList2, false);
        getMessagesStorage().q1(arrayList, arrayList2, true, true);
    }

    public final void y1(int i, boolean z) {
        boolean z2;
        TLMethod_feed_getForYou tLMethod_feed_getForYou;
        TL_feed.FeedPosition feedPosition;
        d08 d08Var;
        k08 k08Var = this.b[i];
        if (!this.h) {
            if (k08Var.t) {
                k08Var.x |= z;
            } else if (z || !k08Var.v) {
                if (i == 2) {
                    if (!TextUtils.isEmpty(this.U)) {
                        if (!z && (this.V != null || !k08Var.u)) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                String str = this.U;
                k08Var.y = z;
                k08Var.z = z;
                if (z) {
                    k08Var.f.clear();
                    k08Var.H = false;
                    if (i == 0 || i == 1) {
                        j2(i, true);
                    }
                }
                if (z && (d08Var = k08Var.j) != null) {
                    d08Var.setRefreshing(true);
                }
                k08Var.t = true;
                k08Var.B = false;
                k08Var.w = false;
                g2(k08Var);
                if (z) {
                    P1(i);
                }
                if (i == 0 && k08Var.A) {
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
                        feedPosition = k08Var.I;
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
                    k08Var.A = false;
                    tLMethod_feed_getForYou = tLMethod_feed_getForYou2;
                }
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_feed_getForYou, new nh1(this, k08Var, i, z2, str, z)), this.classGuid);
            }
        }
    }

    public final void z0(int i) {
        this.G0[i] = -1;
        k08 k08Var = this.b[i];
        Iterator it = this.F0.entrySet().iterator();
        while (it.hasNext()) {
            n08 n08Var = (n08) ((Map.Entry) it.next()).getValue();
            if (n08Var.c == i) {
                ArrayList arrayList = k08Var.a;
                qh7 qh7Var = n08Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        if (arrayList.get(i2) == qh7Var) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(n08Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void z1(k08 k08Var) {
        j08 j08Var;
        int i;
        int i2;
        if (!this.h && (j08Var = k08Var.h) != null) {
            int K0 = j08Var.i3.K0();
            int M0 = k08Var.h.i3.M0();
            if (K0 >= 0) {
                TLRPC.Message message = null;
                while (K0 <= M0) {
                    yrc G = k08Var.h.j3.G(K0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof qh7) {
                            TLRPC.Message message2 = ((qh7) obj).k;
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
                    if (d1(feedPosition, k08Var.J)) {
                        k08Var.J = feedPosition;
                        qs7 messagesStorage = getMessagesStorage();
                        messagesStorage.a.b(new gn7(messagesStorage, k08Var.I, k08Var.J, (byte) 9));
                        j2(1, true);
                        yz7 yz7Var = k08Var.K;
                        if (yz7Var != null) {
                            cn.r(yz7Var);
                        }
                        yz7 yz7Var2 = new yz7(this, k08Var, (byte) 1);
                        k08Var.K = yz7Var2;
                        cn.h3(yz7Var2, 500L);
                    }
                }
            }
        }
    }

    @Override
    public final void z() {
    }
}
