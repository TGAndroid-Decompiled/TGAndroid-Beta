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
public final class c18 extends e implements rw6, f38, opd {
    public static final vi4 J0 = new vi4(null, 0, null);
    public int A0;
    public boolean B0;
    public boolean C0;
    public int D0;
    public ws5 E0;
    public final HashMap F0;
    public final int[] G0;
    public tp3 H;
    public wb H0;
    public float I;
    public ko0 I0;
    public ValueAnimator J;
    public int K;
    public p89 L;
    public f81 M;
    public Boolean N;
    public s08 O;
    public c5b P;
    public boolean Q;
    public boolean R;
    public int S;
    public int T;
    public String U;
    public c08 V;
    public b5b W;
    public boolean X;
    public final z08 Y;
    public final HashMap Z;
    public hb5 a;
    public final HashMap a0;
    public final y08[] b;
    public final u08[] b0;
    public final ArrayList c;
    public final ti4[] c0;
    public final HashSet d;
    public final c08 d0;
    public final HashSet e;
    public final ej4 e0;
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
    public final j28 t0;
    public boolean u0;
    public boolean v0;
    public int w;
    public final HashSet w0;
    public gu1 x;
    public final e18[] x0;
    public q08 y;
    public vj9 y0;
    public vj9 z0;

    public c18() {
        super(null);
        float f;
        this.b = new y08[]{new y08(), new y08(), new y08()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.w = yxa.S0;
        this.U = "";
        boolean z = pq7.f1().getBoolean("news_expanded", false);
        this.X = z;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.Y = new z08(this, f, f);
        this.Z = new HashMap();
        this.a0 = new HashMap();
        this.b0 = new u08[3];
        this.c0 = new ti4[3];
        this.d0 = new c08(this, (byte) 12);
        this.e0 = new ej4(new hv3((byte) 27), new pg3(ui4.i(this.currentAccount), (byte) 1));
        this.h0 = -1;
        this.o0 = new HashSet();
        this.p0 = new HashSet();
        this.q0 = 1;
        this.t0 = new j28(this.currentAccount, new d08(this, (byte) 5));
        this.w0 = new HashSet();
        this.x0 = new e18[2];
        this.A0 = -1;
        this.D0 = -1;
        this.F0 = new HashMap();
        this.G0 = new int[]{-1, -1, -1};
    }

    public static String I1(int i, fi7 fi7Var) {
        return i + "_" + fi7.E0(fi7Var.k) + "_" + fi7Var.i1();
    }

    public static String M1(TLRPC.Message message) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(fi7.E0(message));
        sb.append(":");
        if (message.grouped_id != 0) {
            valueOf = "g" + message.grouped_id;
        } else {
            valueOf = Integer.valueOf(message.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static String N1(y08 y08Var, int i) {
        ArrayList arrayList = y08Var.a;
        HashSet hashSet = y08Var.b;
        fi7 fi7Var = (fi7) arrayList.remove(i);
        ArrayList arrayList2 = (ArrayList) y08Var.c.remove(fi7Var);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                fi7 fi7Var2 = (fi7) obj;
                if (fi7Var2 != null && fi7Var2.k != null) {
                    hashSet.remove(fi7.E0(fi7Var2.k) + ":" + fi7Var2.k.id);
                }
            }
        } else {
            hashSet.remove(fi7.E0(fi7Var.k) + ":" + fi7Var.k.id);
        }
        String M1 = M1(fi7Var.k);
        y08Var.d.remove(M1);
        y08Var.e.remove(M1);
        return M1;
    }

    public static boolean W0(y08 y08Var) {
        ArrayList arrayList = y08Var.a;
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

    public static boolean X0(y08 y08Var) {
        ArrayList arrayList = y08Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof fi7) {
                return true;
            }
        }
        return false;
    }

    public static float Z0(View view, float f) {
        int height;
        if (view instanceof xh4) {
            xh4 xh4Var = (xh4) view;
            if (f < 0.0f) {
                f = xh4Var.getProgress();
            }
            height = cn.Y1(Math.max(0.0f, Math.min(1.0f, f)), xh4Var.k0, xh4Var.l0);
        } else if (view instanceof gh4) {
            gh4 gh4Var = (gh4) view;
            if (f < 0.0f) {
                f = gh4Var.getProgress();
            }
            int i = gh4Var.V.p;
            int i2 = gh4Var.W.p;
            return (1.0f - gh4Var.j0) * cn.Y1(Math.max(0.0f, Math.min(1.0f, f)), i, i2);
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

    public static void f2(y08 y08Var) {
        ArrayList arrayList = y08Var.a;
        int i = 0;
        int i2 = 0;
        while (i < arrayList.size()) {
            if ((arrayList.get(i) instanceof fi7) && (i2 = i2 + 1) > 300) {
                N1(y08Var, i);
                i--;
            }
            i++;
        }
    }

    public static h8c h0(c18 c18Var) {
        return c18Var.resourceProvider;
    }

    public static h8c i0(c18 c18Var) {
        return c18Var.resourceProvider;
    }

    public static void o0(ki4 ki4Var, int i, HashSet hashSet) {
        String lowerCase;
        ArrayList arrayList = ki4Var.i;
        String l = j28.l(i);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(l);
        String l2 = j28.l(i);
        ArrayList arrayList3 = new ArrayList();
        ArrayList o = hqc.o(l2);
        int size = o.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = o.get(i3);
            i3++;
            String i4 = j28.i(((zpc) obj).a);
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
            String H0 = voc.H0(str3);
            if (H0 == null) {
                H0 = str3;
            }
            arrayList.add(new ii4(H0, str3, null));
            if (str3.equals(l) || hashSet.contains(str3)) {
                ki4Var.j.add(str3);
            }
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xo6.M0(2131747827, null).concat(" ￼"));
        pr2 pr2Var = new pr2(2131232464, 2);
        pr2Var.c(cn.M(12.0f));
        spannableStringBuilder.setSpan(pr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        arrayList.add(new ii4(spannableStringBuilder, "more", null));
    }

    public static void q0(ViewGroup viewGroup, boolean z) {
        float f;
        j57 j57Var;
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
        ViewPropertyAnimator interpolator = animate.alpha(f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(m93.h);
        if (z) {
            j57Var = null;
        } else {
            j57Var = new j57(viewGroup, (byte) 22);
        }
        interpolator.withEndAction(j57Var).start();
    }

    public static void w0(y08 y08Var, List list, vi4 vi4Var) {
        HashMap hashMap = y08Var.d;
        if (vi4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(M1(message))) {
                    hashMap.put(M1(message), vi4Var);
                }
            }
        }
    }

    public final u08 A0(int i) {
        int U;
        x08 x08Var = this.b[i].h;
        if (x08Var != null && x08Var.getChildCount() != 0 && x08Var.canScrollVertically(-1)) {
            float height = (x08Var.getHeight() - x08Var.getPaddingBottom()) / 2.0f;
            for (int i2 = 0; i2 < x08Var.getChildCount(); i2++) {
                View childAt = x08Var.getChildAt(i2);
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
                    y08[] y08VarArr = this.b;
                    y08 y08Var = y08VarArr[1];
                    if (!y08Var.E) {
                        y08Var.G = true;
                        return;
                    }
                    y08Var.G = false;
                    if (X0(y08Var) && !y08Var.t && !y08Var.F) {
                        y08 y08Var2 = y08VarArr[1];
                        y08Var2.F = true;
                        TLMethod_feed_getFeed tLMethod_feed_getFeed = new TLMethod_feed_getFeed();
                        tLMethod_feed_getFeed.limit = 30;
                        tLMethod_feed_getFeed.offset_position = null;
                        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_feed_getFeed, new al7(this, y08Var2, (byte) 3)), this.classGuid);
                        return;
                    }
                    return;
                }
                return;
            }
            G1();
        }
    }

    public final void B0(int i, fi7 fi7Var) {
        String j;
        String str;
        boolean z;
        int i2;
        TLRPC.Message message;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        j28 j28Var = this.t0;
        if (i == 0 && fi7Var != null && j28Var.k(fi7Var.k) == 2 && (j = j28Var.j(fi7Var.k)) != null && !"?".equals(j)) {
            hqc hqcVar = getMessagesController().o4;
            String l = j28.l(this.currentAccount);
            hqcVar.getClass();
            StringBuilder sb = new StringBuilder("opened ");
            String str2 = null;
            if (fi7Var == null) {
                str = null;
            } else {
                str = fi7.E0(fi7Var.k) + "_" + fi7Var.i1();
            }
            yz6.v(sb, str, " ", j, ">");
            sb.append(l);
            sb.append(" text=");
            if (fi7Var != null && fi7Var.k.translatedText != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append(" tlang=");
            if (fi7Var != null) {
                str2 = fi7Var.k.translatedToLanguage;
            }
            sb.append(str2);
            sb.append(" edit=");
            if (fi7Var == null) {
                i2 = 0;
            } else {
                i2 = fi7Var.k.edit_date;
            }
            sb.append(i2);
            Log.d("NEWSTR", sb.toString());
            if (fi7Var != null && fi7Var.k != null && !TextUtils.isEmpty(j) && !TextUtils.isEmpty(l) && !j.equals(l) && (tL_textWithEntities = (message = fi7Var.k).translatedText) != null && !TextUtils.isEmpty(tL_textWithEntities.text) && l.equals(message.translatedToLanguage)) {
                long E0 = fi7.E0(fi7Var.k);
                ?? obj = new Object();
                obj.a = message.edit_date;
                obj.b = j;
                obj.c = l;
                obj.d = message.translatedText;
                synchronized (hqcVar.w) {
                    hqcVar.w.put(E0 + "_" + message.id, obj);
                }
                Log.d("NEWSTR", "premium=" + hqcVar.getUserConfig().p() + " chatTr=" + hqcVar.r() + " avail=" + hqcVar.v(E0) + " hasSetting=" + hqcVar.a.indexOfKey(E0) + " hidden=" + hqcVar.z(E0) + " restricted=" + hqcVar.w(j) + " chatTo=" + hqcVar.m(E0));
                if (hqcVar.getUserConfig().p() && hqcVar.r() && hqcVar.v(E0) && hqcVar.a.indexOfKey(E0) < 0 && !hqcVar.z(E0) && !hqcVar.w(j)) {
                    synchronized (hqcVar) {
                        hqcVar.b.add(Long.valueOf(E0));
                        hqcVar.e.put(Long.valueOf(E0), j);
                        if (!l.equals(hqcVar.m(E0))) {
                            hqcVar.d.put(Long.valueOf(E0), l);
                        }
                        hqcVar.a.put(E0, Boolean.TRUE);
                    }
                    hqcVar.I();
                    ArrayList arrayList = (ArrayList) hqcVar.n.X.f(E0);
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj2 = arrayList.get(i3);
                            i3++;
                            fi7 fi7Var2 = (fi7) obj2;
                            if (fi7Var2 != null && hqcVar.a(fi7Var2.k) && fi7Var2.u6(false)) {
                                j38.f(hqcVar.currentAccount).k(2, 0);
                            }
                        }
                    }
                    j38.f(hqcVar.currentAccount).k(134, Long.valueOf(E0), Boolean.TRUE);
                }
            }
        }
    }

    public final void B1() {
        int i = 0;
        y08 y08Var = this.b[0];
        while (true) {
            x08 x08Var = y08Var.h;
            if (x08Var != null && i < x08Var.getChildCount()) {
                View childAt = y08Var.h.getChildAt(i);
                if (childAt instanceof xh4) {
                    xh4 xh4Var = (xh4) childAt;
                    if (xh4Var.getMessage() != null) {
                        y08Var.g.add(M1(xh4Var.getMessage().k));
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void C0() {
        y08[] y08VarArr;
        int i = this.w;
        int i2 = yxa.S0;
        if (i != i2) {
            this.w = i2;
            for (y08 y08Var : this.b) {
                x08 x08Var = y08Var.h;
                if (x08Var != null) {
                    x08Var.getRecycledViewPool().a();
                    for (int i3 = 0; i3 < y08Var.h.getChildCount(); i3++) {
                        View childAt = y08Var.h.getChildAt(i3);
                        if (childAt instanceof xh4) {
                            xh4 xh4Var = (xh4) childAt;
                            if (xh4Var.J0 != yxa.S0) {
                                fi7 fi7Var = xh4Var.U;
                                if (fi7Var != null) {
                                    xh4Var.x(fi7Var, xh4Var.V);
                                } else {
                                    xh4Var.a();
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
            z08 z08Var = this.Y;
            if (!z08Var.b()) {
                Iterator it = this.Z.values().iterator();
                boolean z = false;
                while (it.hasNext()) {
                    z08 z08Var2 = (z08) it.next();
                    if (z08Var2.b()) {
                        z = true;
                    } else if (z08Var2.b == z08Var.b) {
                        it.remove();
                    }
                }
                for (z08 z08Var3 : this.a0.values()) {
                    z |= z08Var3.b();
                }
                if (!z) {
                    Arrays.fill(this.b0, (Object) null);
                    y08[] y08VarArr = this.b;
                    for (y08 y08Var : y08VarArr) {
                        x08 x08Var = y08Var.h;
                        if (j19.B(x08Var)) {
                            int i = x08.G3;
                            x08Var.T1();
                        }
                    }
                    for (int i2 = 0; i2 < y08VarArr.length; i2++) {
                        J1(i2);
                        H1(i2);
                    }
                }
            }
        }
    }

    public final void D0(int i) {
        y08 y08Var = this.b[i];
        y08Var.a.clear();
        y08Var.b.clear();
        y08Var.c.clear();
        y08Var.d.clear();
        y08Var.e.clear();
        y08Var.g.clear();
        y08Var.q = null;
        y08Var.s = Utilities.b.nextInt(3);
        y08Var.I = null;
        y08Var.v = false;
        y08Var.L.clear();
        e18 n0 = n0(i);
        if (n0 != null) {
            n0.d.clear();
        }
    }

    public final void D1() {
        int i = 0;
        while (true) {
            y08[] y08VarArr = this.b;
            if (i < y08VarArr.length) {
                x08 x08Var = y08VarArr[i].h;
                if (x08Var != null) {
                    for (int i2 = 0; i2 < x08Var.getChildCount(); i2++) {
                        View childAt = x08Var.getChildAt(i2);
                        if (childAt instanceof xh4) {
                            ((xh4) childAt).B();
                        } else if (childAt instanceof gh4) {
                            ((gh4) childAt).p();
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
        tp3 tp3Var = this.H;
        if (tp3Var != null && this.Q) {
            tp3Var.post(new j57(tp3Var, (byte) 24));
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
        y08 y08Var = this.b[i];
        if (y08Var.H) {
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            y08Var.A = z;
            y08Var.C = true;
            y08Var.H = false;
            j2(i, true);
            y1(i, true);
            return;
        }
        y08Var.f.clear();
        j2(i, true);
        S1(i);
    }

    @Override
    public final lb5 F() {
        return getBaseSimpleGlass().f();
    }

    public final void F0(String str) {
        if (cn.g(str)) {
            d61.b0(this).i(xo6.M0(2131743640, null)).j();
        }
    }

    public final void F1(d18 d18Var) {
        e18 e18Var;
        if (!TextUtils.isEmpty(d18Var.f) && getParentActivity() != null) {
            e18[] e18VarArr = this.x0;
            int length = e18VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    e18Var = e18VarArr[i];
                    if (e18Var != null && (e18Var.d.contains(d18Var) || e18Var.c.contains(d18Var))) {
                        break;
                    }
                    i++;
                } else {
                    e18Var = null;
                    break;
                }
            }
            if (e18Var != null) {
                TLMethod_messages_clickSponsoredMessage tLMethod_messages_clickSponsoredMessage = new TLMethod_messages_clickSponsoredMessage();
                tLMethod_messages_clickSponsoredMessage.random_id = d18Var.b.random_id;
                tLMethod_messages_clickSponsoredMessage.media = false;
                ConnectionsManager.getInstance(e18Var.a).sendRequest(tLMethod_messages_clickSponsoredMessage, null);
            }
            m31.t(getParentActivity(), Uri.parse(d18Var.f), true, false, false, null, null, false, getMessagesController().r4.P2.f, false, false);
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
        frameLayout.addView(linearLayout, mgf.e(-1, -2, 17));
        yg0 yg0Var = new yg0(context);
        linearLayout.addView(yg0Var, mgf.r(130, 130, 1));
        x57.e0(this.currentAccount).g2(yg0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        if (i == 1) {
            i2 = 2131747875;
        } else if (i == 2) {
            i2 = 2131747876;
        } else {
            i2 = 2131747877;
        }
        textView.setText(xo6.M0(i2, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(cn.o());
        n9c.X(textView, l8c.A6, getResourceProvider());
        textView.setGravity(17);
        TextView l = dg9.l(linearLayout, textView, mgf.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        if (i == 1) {
            i3 = 2131747878;
        } else if (i == 2) {
            i3 = 2131747879;
        } else {
            i3 = 2131747880;
        }
        l.setText(xo6.M0(i3, null));
        l.setTextSize(14.0f);
        n9c.X(l, l8c.s6, getResourceProvider());
        l.setGravity(17);
        linearLayout.addView(l, mgf.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final void G1() {
        y08 y08Var = this.b[0];
        if (y08Var.E && !y08Var.y && X0(y08Var)) {
            long max = Math.max(0L, System.currentTimeMillis() - this.i0);
            if (max >= 600000) {
                if (max < 3600000) {
                    y08Var.H = true;
                    j2(0, true);
                    return;
                }
                D0(0);
                y08Var.u = false;
                y08Var.w = false;
                y08Var.H = false;
                y08Var.A = true;
                y08Var.B = y08Var.t;
                this.b0[0] = null;
                x08 x08Var = y08Var.h;
                if (x08Var != null) {
                    x08Var.I0();
                    y08Var.h.j3.O(false);
                    y08Var.h.B0(0);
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

    public final il2 H0(Context context) {
        ?? imageView = new ImageView(context);
        imageView.f(2131624332, 130, 130, null);
        imageView.d();
        TextView textView = new TextView(context);
        textView.setText(xo6.M0(2131745359, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(cn.o());
        n9c.X(textView, l8c.A6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(xo6.M0(2131745366, null));
        textView2.setTextSize(14.0f);
        n9c.X(textView2, l8c.s6, getResourceProvider());
        textView2.setGravity(17);
        il2 il2Var = new il2(context, textView, textView2, imageView);
        il2Var.setOrientation(1);
        il2Var.setGravity(17);
        il2Var.setPadding(cn.M(24.0f), cn.M(12.0f), cn.M(24.0f), cn.M(12.0f));
        il2Var.addView((View) imageView, mgf.t(130, 130, 1, 0, 0, 0, 16));
        il2Var.addView(textView, mgf.o(-1, -2));
        il2Var.addView(textView2, mgf.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return il2Var;
    }

    public final void H1(int i) {
        x08 x08Var;
        int height;
        Iterator it;
        float size;
        d18 d18Var;
        int i2;
        d18 d18Var2;
        int indexOf;
        int i3;
        e18 e18Var;
        int i4;
        View view;
        Integer num;
        float f;
        e18 n0 = n0(i);
        y08 y08Var = this.b[i];
        if (n0 != null) {
            ArrayList arrayList = n0.d;
            ArrayList arrayList2 = n0.c;
            if (!this.h) {
                x08 x08Var2 = y08Var.h;
                HashMap hashMap = y08Var.L;
                if (x08Var2 != null && y08Var.u) {
                    if ((!y08Var.t || !y08Var.y) && !y08Var.w && !c1() && (height = (x08Var = y08Var.h).getHeight()) > 0) {
                        HashMap hashMap2 = new HashMap();
                        for (int i5 = 0; i5 < x08Var.getChildCount(); i5++) {
                            View childAt = x08Var.getChildAt(i5);
                            if (childAt instanceof xh4) {
                                xh4 xh4Var = (xh4) childAt;
                                if (xh4Var.getMessage() != null) {
                                    String M1 = M1(xh4Var.getMessage().k);
                                    hashMap2.put(M1, childAt);
                                    hashMap.put(M1, Integer.valueOf(childAt.getHeight()));
                                }
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = y08Var.a;
                        int size2 = arrayList4.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            Object obj = arrayList4.get(i6);
                            i6++;
                            if (obj instanceof fi7) {
                                arrayList3.add(M1(((fi7) obj).k));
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
                                d18Var = null;
                                if (arrayList2.isEmpty()) {
                                    break;
                                }
                                if (arrayList.isEmpty()) {
                                    d18Var2 = null;
                                } else {
                                    d18Var2 = (d18) y50.g(i7, arrayList);
                                }
                                if (d18Var2 == null) {
                                    indexOf = -1;
                                } else {
                                    indexOf = arrayList3.indexOf(d18Var2.i);
                                }
                                if (d18Var2 != null) {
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
                                int size4 = (d18Var2 != null && y08Var.v) ? arrayList3.size() - 1 : arrayList3.size();
                                int i11 = indexOf + 1;
                                float f3 = 0.0f;
                                while (true) {
                                    e18Var = n0;
                                    if (i11 >= size4) {
                                        break;
                                    }
                                    View view2 = (View) hashMap2.get(arrayList3.get(i11));
                                    if (view2 == null && i11 > i8) {
                                        i4 = i2;
                                    } else {
                                        i4 = 0;
                                    }
                                    if (i4 != 0 && d18Var2 != null) {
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
                                    if (i11 >= i10 && (d18Var2 == null || f3 >= (height << 1))) {
                                        if (view != null) {
                                            if (view.getBottom() >= height) {
                                                break;
                                            }
                                        } else if (i4 != 0) {
                                            break;
                                        }
                                    }
                                    i11++;
                                    n0 = e18Var;
                                }
                                i11 = -1;
                                if (i11 < 0 && d18Var2 == null && y08Var.v) {
                                    i11 = Math.min(i10, arrayList3.size() - 1);
                                }
                                if (i11 < 0) {
                                    break;
                                }
                                d18 d18Var3 = (d18) arrayList2.remove(0);
                                d18Var3.i = (String) arrayList3.get(i11);
                                arrayList.add(d18Var3);
                                i7 = i2;
                                i9 = i7;
                                n0 = e18Var;
                            }
                            i2 = i7;
                            if (i9 != 0) {
                                g2(y08Var);
                            }
                            if (!arrayList.isEmpty()) {
                                d18Var = (d18) y50.g(i2, arrayList);
                            }
                            d18 d18Var4 = d18Var;
                            if (arrayList2.isEmpty()) {
                                if (d18Var4 == null || (arrayList3.indexOf(d18Var4.i) <= i8 && !y08Var.v)) {
                                    P1(i);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final x08 I0(Context context, int i) {
        y08 y08Var = this.b[i];
        x08 x08Var = new x08(this, context, i, new e(this, i, y08Var, context, (byte) 7), new xg(this, i, y08Var, (byte) 10), new ri(this, i, (byte) 17));
        x08Var.setClipToPadding(false);
        x08Var.setPadding(0, R0(), 0, S0(i));
        x08Var.l(new t08(this, i, x08Var, y08Var));
        this.glassEngine.b(x08Var);
        return x08Var;
    }

    public final void J0(Context context, int i) {
        y08 y08Var = this.b[i];
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        a18 a18Var = new a18(context);
        ko0 ko0Var = this.I0;
        if (ko0Var == null) {
            hb5 hb5Var = new hb5();
            this.a = hb5Var;
            hb5Var.a(getThemedColor(l8c.X5));
            ko0 ko0Var2 = new ko0(hb5Var, hb5Var, hb5Var);
            this.I0 = ko0Var2;
            ko0Var = ko0Var2;
        }
        io0 c = ko0Var.c(a18Var, new bo0(l8c.X5, this.resourceProvider), false);
        c.r(cn.M(8.0f));
        c.s(cn.M(22.0f));
        a18Var.setBackground(c);
        a18Var.setPadding(cn.M(11.0f), cn.M(11.0f), cn.M(11.0f), cn.M(11.0f));
        anf.b(a18Var, 0.02f, 1.2f);
        int i2 = l8c.Bi;
        int themedColor = getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(cn.M(14.0f), 0, cn.M(16.0f), 0);
        linearLayout.setDuplicateParentStateEnabled(true);
        int M = cn.M(19.0f);
        int themedColor2 = getThemedColor(l8c.xi);
        int q1 = l8c.q1(0.18f, getThemedColor(i2));
        linearLayout.setBackground(l8c.h0(M, M, M, M, themedColor2, q1, q1));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232461);
        imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
        linearLayout.addView(imageView, mgf.r(16, 16, 16));
        TextView textView = new TextView(context);
        textView.setTextSize(14.0f);
        textView.setTypeface(cn.o());
        textView.setSingleLine(true);
        textView.setTextColor(themedColor);
        textView.setText(xo6.M0(2131747862, null));
        linearLayout.addView(textView, mgf.t(-2, -2, 16, 5, 0, 0, 0));
        a18Var.addView(linearLayout, mgf.e(-2, -1, 17));
        a18Var.setOnClickListener(new v0(this, i, (byte) 14));
        a18Var.setVisibility(4);
        a18Var.setAlpha(0.0f);
        frameLayout.addView(a18Var, mgf.e(-2, -1, 17));
        y08Var.k = frameLayout;
        y08Var.l = a18Var;
        y08Var.m = linearLayout;
        y08Var.n = imageView;
        y08Var.o = textView;
        y08Var.p = Boolean.FALSE;
    }

    public final void J1(int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c18.J1(int):void");
    }

    @Override
    public final void K() {
        C0();
        gu1 gu1Var = this.x;
        if (gu1Var != null) {
            A1(gu1Var.getCurrentPosition());
        }
    }

    public final void K0(String str) {
        int i;
        HashSet g = u18.g(this.currentAccount);
        if (g == null) {
            g = new HashSet();
        }
        if (g.add(str)) {
            u18.o(this.currentAccount, g);
            u18.k(this.currentAccount, null);
        }
        u0();
        boolean[] zArr = new boolean[1];
        String G0 = voc.G0(str, zArr, null);
        if (zArr[0]) {
            i = 2131754349;
        } else {
            i = 2131754348;
        }
        d61.b0(this).K(2131624122, voc.A0(cn.W2(xo6.a0(null, null, i, G0))), xo6.M0(2131745048, null), new c08(this, (byte) 13)).j();
    }

    public final void K1(yx1 yx1Var, int i, fi7 fi7Var) {
        xi4 M0 = M0(i, fi7Var, "open_post", null);
        vi4 vi4Var = M0.f;
        if (vi4Var != null) {
            yx1Var.Qb = new q11(vi4Var, new int[]{M0.d}, fi7Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        yx1Var.Rb = M0;
    }

    public final String L0(int i, fi7 fi7Var) {
        String j;
        if (i == 0 && fi7Var != null && j28.f(this.currentAccount)) {
            TLRPC.Message message = fi7Var.k;
            j28 j28Var = this.t0;
            if (j28Var.k(message) != 0 && (j = j28Var.j(fi7Var.k)) != null && !"?".equals(j) && voc.G0(j, null, null) != null) {
                return j;
            }
        }
        return null;
    }

    public final c8 L1(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, boolean z2, int i, String str, Runnable runnable) {
        c8 c8Var = new c8(0, this.resourceProvider, getParentActivity(), z, z2);
        c8Var.k(str, i, null);
        c8Var.setMinimumWidth(160);
        c8Var.setOnClickListener(new r46(this, runnable, (byte) 15));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        return c8Var;
    }

    public final xi4 M0(int i, fi7 fi7Var, String str, String str2) {
        long j;
        int i1;
        String str3;
        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-fi7.E0(fi7Var.k)));
        long E0 = fi7.E0(fi7Var.k);
        if (N0 != null && !N0.min) {
            j = N0.access_hash;
        } else {
            j = 0;
        }
        y08[] y08VarArr = this.b;
        Integer num = (Integer) y08VarArr[i].e.get(M1(fi7Var.k));
        if (num != null) {
            i1 = num.intValue();
        } else {
            i1 = fi7Var.i1();
        }
        if (i == 2) {
            str3 = "search";
        } else if (i == 1) {
            str3 = "added";
        } else {
            str3 = "feed";
        }
        return new xi4(E0, j, i1, str, str2, str3, (vi4) y08VarArr[i].d.get(M1(fi7Var.k)), ui4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final LinearLayout N0(int i, Runnable runnable, Runnable runnable2) {
        boolean z;
        int i2;
        int i3;
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(cn.M(220.0f));
        linearLayout.setMinimumHeight(cn.M(64.0f));
        int themedColor = getThemedColor(l8c.z8);
        int themedColor2 = getThemedColor(l8c.y8);
        int themedColor3 = getThemedColor(l8c.C5);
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
            linearLayout2.addView(imageView, mgf.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            if (z) {
                i3 = 2131747867;
            } else {
                i3 = 2131747860;
            }
            textView.setText(xo6.M0(i3, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, mgf.t(-2, -2, 1, 0, 3, 0, 0));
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
            linearLayout2.setOnClickListener(new f13(z, runnable, runnable2, (byte) 2));
            linearLayout.addView(linearLayout2, mgf.l(1.0f, 0, -1));
        }
        return linearLayout;
    }

    public final void O0() {
        boolean z;
        if (pq7.v1(this.currentAccount).d4.getBoolean("news_pinch_done", false)) {
            return;
        }
        pq7.v1(this.currentAccount).d4.edit().putBoolean("news_pinch_done", true).apply();
        this.B0 = true;
        if (this.Y.b > 0.5f) {
            z = true;
        } else {
            z = false;
        }
        this.C0 = z;
        y08[] y08VarArr = this.b;
        g2(y08VarArr[0]);
        g2(y08VarArr[1]);
    }

    public final void O1(xi4 xi4Var) {
        this.e0.b();
        String i = ui4.i(this.currentAccount);
        if (i != null) {
            ui4.e.postRunnable(new oi4(i, xi4Var, (byte) 0));
        }
    }

    public final int P0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c18.P0():int");
    }

    public final void P1(int i) {
        e18 n0 = n0(i);
        if (n0 != null && !this.h) {
            int i2 = this.classGuid;
            b08 b08Var = new b08(this, i, (byte) 1);
            if (!n0.g && !n0.h && n0.c.isEmpty()) {
                n0.g = true;
                TLMethod_feed_getSponsoredMessages tLMethod_feed_getSponsoredMessages = new TLMethod_feed_getSponsoredMessages();
                tLMethod_feed_getSponsoredMessages.for_you = n0.b;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(n0.a);
                int sendRequestTyped = connectionsManager.sendRequestTyped(tLMethod_feed_getSponsoredMessages, new oc((byte) 0), new nn7(n0, b08Var, (byte) 4));
                if (i2 != 0) {
                    connectionsManager.bindRequestToGuid(sendRequestTyped, i2);
                }
            }
        }
    }

    public final void Q0(int i, fi7 fi7Var, ArrayList arrayList) {
        String sb;
        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-fi7.E0(fi7Var.k)));
        if (TextUtils.isEmpty(hh2.K(N0, false))) {
            sb = null;
        } else {
            String K = hh2.K(getMessagesController().N0(Long.valueOf(-fi7.E0(fi7Var.k))), false);
            String k = y50.k(new StringBuilder("https://"), getMessagesController().S2, "/");
            if (!TextUtils.isEmpty(K)) {
                StringBuilder p = j19.p(k, K, "/");
                p.append(fi7Var.i1());
                sb = p.toString();
            } else {
                StringBuilder l = y50.l(k, "c/");
                l.append(-fi7.E0(fi7Var.k));
                l.append("/");
                l.append(fi7Var.i1());
                sb = l.toString();
            }
        }
        jxa jxaVar = new jxa(getParentActivity(), arrayList, null, hh2.V(N0), sb, false, this.resourceProvider);
        jxaVar.m2 = new lr(this, i, fi7Var, (byte) 11);
        showDialog(jxaVar);
    }

    public final void Q1(int i) {
        TLRPC.Message message;
        if (i != 0 && i != 1) {
            return;
        }
        y08 y08Var = this.b[i];
        et7 messagesStorage = getMessagesStorage();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = y08Var.a;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            if (obj instanceof fi7) {
                i2++;
                if (i2 > 300) {
                    break;
                }
                fi7 fi7Var = (fi7) obj;
                ArrayList arrayList3 = (ArrayList) y08Var.c.get(fi7Var);
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    int size2 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList3.get(i4);
                        i4++;
                        fi7 fi7Var2 = (fi7) obj2;
                        if (fi7Var2 != null && (message = fi7Var2.k) != null) {
                            arrayList.add(message);
                        }
                    }
                } else {
                    TLRPC.Message message2 = fi7Var.k;
                    if (message2 != null) {
                        arrayList.add(message2);
                    }
                }
            }
        }
        TL_feed.FeedPosition feedPosition = y08Var.I;
        TL_feed.FeedPosition feedPosition2 = y08Var.J;
        messagesStorage.getClass();
        messagesStorage.a.b(new fl7(messagesStorage, i, new ArrayList(arrayList), feedPosition, feedPosition2, (byte) 23));
    }

    public final int R0() {
        int i;
        v4b v4bVar = this.simpleActionBar;
        if (v4bVar == null) {
            return a.getCurrentActionBarHeight();
        }
        if (v4bVar.getOccupyStatusBar()) {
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
        x08 x08Var = this.b[0].h;
        String str = null;
        if (x08Var != null && x08Var.canScrollVertically(-1)) {
            int i2 = Integer.MAX_VALUE;
            String str2 = null;
            int i3 = 0;
            while (i < x08Var.getChildCount()) {
                View childAt = x08Var.getChildAt(i);
                if (childAt instanceof xh4) {
                    xh4 xh4Var = (xh4) childAt;
                    if (xh4Var.getMessage() != null && (U = RecyclerView.U(childAt)) >= 0 && U < i2 && childAt.getBottom() > x08Var.getPaddingTop()) {
                        str2 = M1(xh4Var.getMessage().k);
                        i3 = childAt.getTop() - x08Var.getPaddingTop();
                        i2 = U;
                    }
                }
                i++;
            }
            i = i3;
            str = str2;
        }
        pq7.v1(this.currentAccount).d4.edit().putLong("news_for_you_viewed", this.i0).putString("news_for_you_post", str).putInt("news_for_you_offset", i).apply();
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
        y08 y08Var;
        x08 x08Var;
        if (i >= 0) {
            y08[] y08VarArr = this.b;
            if (i < y08VarArr.length && (x08Var = (y08Var = y08VarArr[i]).h) != null) {
                if (x08Var.i3.K0() < 2) {
                    y08Var.h.E0(0);
                    return;
                }
                this.b0[i] = null;
                r97 r97Var = y08Var.i;
                if (r97Var == null) {
                    x08 x08Var2 = y08Var.h;
                    r97Var = new r97(x08Var2, x08Var2.i3);
                    y08Var.i = r97Var;
                    r97Var.h = new zz7(this);
                    r97Var.i = new e34(this, (byte) 1);
                }
                r97Var.e(1);
                y08Var.i.d(0, 0, false, false);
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
            y08[] y08VarArr = this.b;
            y08 y08Var = y08VarArr[2];
            c08 c08Var = this.V;
            if (c08Var != null) {
                cn.r(c08Var);
            }
            this.V = null;
            y08Var.a.clear();
            y08Var.b.clear();
            y08Var.c.clear();
            y08Var.d.clear();
            z0(2);
            y08Var.e.clear();
            y08Var.q = null;
            y08Var.u = false;
            y08Var.w = false;
            y08Var.v = false;
            y08Var.x = false;
            g2(y08Var);
            if (this.Q && !TextUtils.isEmpty(this.U)) {
                z = true;
            } else {
                z = false;
            }
            if (this.R != z) {
                this.R = z;
                x08 x08Var = y08VarArr[2].h;
                q0(this.x, !z);
                q0(x08Var, z);
                if (z) {
                    x08Var.B0(0);
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
                duration.addUpdateListener(new f08(this, (byte) 1));
                duration.start();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            c08 c08Var2 = new c08(this, (byte) 1);
            this.V = c08Var2;
            cn.h3(c08Var2, 500L);
        }
    }

    public final int U0() {
        int i;
        v4b v4bVar = this.simpleActionBar;
        if (v4bVar != null && v4bVar.getOccupyStatusBar()) {
            i = cn.m;
        } else {
            i = 0;
        }
        return ((a.getCurrentActionBarHeight() - cn.M(48.0f)) / 2) + i;
    }

    public final float U1(int i) {
        x08 x08Var;
        View m;
        int M = cn.M(48.0f);
        if (i < 0 || i >= 2 || (x08Var = this.b[i].h) == null || x08Var.getChildCount() == 0) {
            return 0.0f;
        }
        if (x08Var.i3.K0() > 0 || (m = x08Var.i3.m(0)) == null || (x08Var.Z1 && m.getTranslationY() == 0.0f)) {
            return M;
        }
        return Math.max(0.0f, Math.min(M, x08Var.getPaddingTop() - m.getY()));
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

    public final void V1(int i, fi7 fi7Var, boolean z) {
        if (z) {
            O1(M0(i, fi7Var, "feed.likePost", null));
            ax2.v(null, 2131747866, d61.b0(this), 2131624127, 36);
            return;
        }
        ar7 ar7Var = new ar7(new WeakReference(this), new int[]{2}, (byte) 23);
        this.e0.b();
        int i2 = this.currentAccount;
        xi4 M0 = M0(i, fi7Var, "feed.dislikePost", null);
        String i3 = ui4.i(i2);
        if (i3 != null) {
            ui4.e.postRunnable(new x33(M0, ar7Var, i3));
        }
        u18.m(this.currentAccount, -fi7.E0(fi7Var.k), new je5(this, ar7Var, (byte) 16), true);
        y08 y08Var = this.b[i];
        if (y08Var.a.remove(fi7Var)) {
            y08Var.c.remove(fi7Var);
            g2(y08Var);
        }
        ax2.v(null, 2131747859, d61.b0(this), 2131624126, 36);
    }

    public final void W1(boolean z, boolean z2) {
        y08[] y08VarArr;
        float f;
        if (this.X != z) {
            this.X = z;
            Arrays.fill(this.G0, -1);
            i2(true);
            pq7.f1().edit().putBoolean("news_expanded", z).apply();
            V0();
            int i = 0;
            while (true) {
                y08VarArr = this.b;
                if (i >= y08VarArr.length) {
                    break;
                }
                u08[] u08VarArr = this.b0;
                if (!z2) {
                    u08VarArr[i] = A0(i);
                } else {
                    u08 u08Var = u08VarArr[i];
                    if (u08Var != null) {
                        u08Var.d = false;
                    }
                }
                i++;
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            for (z08 z08Var : this.Z.values()) {
                z08Var.a(f);
            }
            this.Y.a(f);
            if (!pq7.v1(this.currentAccount).d4.getBoolean("news_pinch_done", false) && !this.B0) {
                for (int i2 = 0; i2 < 2; i2++) {
                    g2(y08VarArr[i2]);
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
                if (eVar instanceof sw6) {
                    ((sw6) eVar).I.a(z, true);
                }
            }
        }
    }

    public final no0 Y0(boolean z) {
        float f;
        float f2;
        no0 no0Var = new no0(this.resourceProvider);
        no0Var.e = new ft7((byte) 5);
        no0Var.f(285212672, 117440511);
        no0Var.e(536870912, 301989887);
        no0Var.d(536870912, 83886079);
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
        no0Var.n = O;
        no0Var.r = O2;
        float O3 = cn.O(0.4f);
        float O4 = cn.O(0.4f);
        no0Var.f = O3;
        no0Var.h = O4;
        return no0Var;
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
        ofFloat.addUpdateListener(new f08(this, (byte) 0));
        this.J.setDuration(350L);
        this.J.setInterpolator(m93.h);
        this.J.start();
        j2(0, true);
        j2(1, true);
        h2(true);
    }

    public final void Z1(gh4 gh4Var) {
        int i;
        boolean z;
        final d18 ad = gh4Var.getAd();
        if (ad != null) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = ad.b;
            String str = ad.f;
            if (this.fragmentView != null) {
                final g76 L = g76.L(this, gh4Var);
                g76 M = L.M();
                c8 c8Var = null;
                M.b(2131232072, xo6.M0(2131753710, null), new yq1(L, (byte) 0), false);
                M.k();
                if (!TextUtils.isEmpty(str)) {
                    String str2 = "";
                    if (str != null) {
                        try {
                            Uri parse = Uri.parse(str);
                            if (parse.getHost() != null) {
                                str = m31.x(parse, null, null, m31.a(parse.getHost()), null);
                            }
                        } catch (Exception unused) {
                        }
                        str2 = str.replaceFirst("(?i)^https?://", "");
                    }
                    M.b(2131232219, str2, new Runnable(this) {
                        public final c18 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            d18 d18Var = ad;
                            g76 g76Var = L;
                            c18 c18Var = this.b;
                            switch (b) {
                                case 0:
                                    g76Var.v();
                                    c18Var.F1(d18Var);
                                    return;
                                default:
                                    c18Var.s1(g76Var, d18Var);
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
                    M.b(2131232103, str3, new l08(this, ad, (byte) 0), false);
                }
                String str4 = ad.h;
                if (str4 != null) {
                    M.b(2131232200, str4, new l08(this, ad, (byte) 1), false);
                }
                L.b(2131232103, xo6.M0(2131744698, null), new u30(L, M, (byte) 6), false);
                L.k();
                L.b(2131232118, xo6.M0(2131751690, null), new l08(this, ad, (byte) 2), false);
                L.b(2131232200, xo6.M0(2131754939, null), new c08(this, (byte) 5), false);
                if (tL_sponsoredMessage.can_report) {
                    L.b(2131232083, xo6.M0(2131745789, null), new Runnable(this) {
                        public final c18 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            d18 d18Var = ad;
                            g76 g76Var = L;
                            c18 c18Var = this.b;
                            switch (b) {
                                case 0:
                                    g76Var.v();
                                    c18Var.F1(d18Var);
                                    return;
                                default:
                                    c18Var.s1(g76Var, d18Var);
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
                int width = gh4Var.getWidth();
                float f = width;
                float x = yz6.x((((this.fragmentView.getRootView().getHeight() - R0) - M4) - M3) - cn.M(16.0f), gh4Var.getHeight(), (width - cn.M(16.0f)) / f, 0.3f);
                float M5 = cn.M(22.0f) / x;
                V0();
                L.Z(new v08(M5, x, getThemedColor(l8c.X5)));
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
                L.W = R0;
                L.X = M4;
                L.o0 = true;
                L.g0 = true;
                L.T = (byte) 3;
                L.d0(((1.0f - x) * f) / 2.0f, 0.0f);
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
        v4b v4bVar;
        View backButton;
        int i;
        x08 x08Var;
        if (!this.h && (this.fragmentView instanceof FrameLayout) && (v4bVar = this.simpleActionBar) != null && (backButton = v4bVar.getBackButton()) != null && backButton.getVisibility() == 0 && backButton.isAttachedToWindow()) {
            ws5 ws5Var = this.E0;
            if (ws5Var != null) {
                ws5Var.f(true);
            }
            ws5 ws5Var2 = new ws5(getParentActivity(), 1);
            ws5Var2.r(true);
            ws5Var2.d = 3500L;
            ws5Var2.a0 = true;
            ws5Var2.e = true;
            ws5Var2.s(12.0f);
            ws5Var2.o(11.0f, 7.15f, 11.0f, 6.85f);
            ws5Var2.x(14.0f);
            ws5Var2.j1 = cn.O(16.0f);
            ws5Var2.H = cn.O(7.0f);
            ws5Var2.I = cn.O(6.0f);
            ws5Var2.k1 = cn.O(2.5f);
            ws5Var2.l1 = cn.O(4.0f);
            this.E0 = ws5Var2;
            ws5Var2.setPadding(Math.round(this.simpleActionBar.getLeft() + backButton.getLeft()), 0, cn.M(8.0f), 0);
            gu1 gu1Var = this.x;
            if (gu1Var != null) {
                i = gu1Var.getCurrentPosition();
            } else {
                i = 0;
            }
            y08 y08Var = this.b[i];
            if (Build.VERSION.SDK_INT >= 31 && (x08Var = y08Var.h) != null) {
                ws5Var2.Y0 = x08Var;
                ws5Var2.invalidate();
            } else {
                ws5Var2.l(getBaseSimpleGlass().c, null);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xo6.M0(2131747844, null));
            spannableStringBuilder.setSpan(new etc(cn.o()), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append('\n').append((CharSequence) xo6.M0(2131747843, null));
            ws5Var2.v(spannableStringBuilder);
            ws5Var2.u0 = new ar7(this, ws5Var2, (byte) 21);
            ((FrameLayout) this.fragmentView).addView(ws5Var2, mgf.e(-1, 150, 55));
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            backButton.getLocationInWindow(iArr);
            this.fragmentView.getLocationInWindow(iArr2);
            float scaleX = ((backButton.getScaleX() * backButton.getWidth()) / 2.0f) + (iArr[0] - iArr2[0]);
            float height = backButton.getHeight() + (iArr[1] - iArr2[1]);
            ws5Var2.q(0.0f, scaleX - ws5Var2.getPaddingLeft());
            ws5Var2.setTranslationY((height - cn.O(1.67f)) + cn.M(4.0f));
            ws5Var2.y();
        }
    }

    public final boolean b1(int i) {
        if (i != 2 || !TextUtils.isEmpty(this.U)) {
            y08 y08Var = this.b[i];
            if ((i == 2 || y08Var.E) && y08Var.a.isEmpty()) {
                if (i == 2 || !y08Var.y) {
                    if (y08Var.t || !y08Var.u) {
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
        if (!pq7.v1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false) && u18.b(this.currentAccount) > 0) {
            return 1;
        }
        if (pq7.v1(this.currentAccount).d4.getBoolean("news_src_folders_answered", false) || u18.d(this.currentAccount).isEmpty()) {
            return 0;
        }
        return 2;
    }

    public final boolean c1() {
        if (!this.Y.b()) {
            for (z08 z08Var : this.Z.values()) {
                if (z08Var.b()) {
                    return true;
                }
            }
            for (z08 z08Var2 : this.a0.values()) {
                if (z08Var2.b()) {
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
            if (obj instanceof fi7) {
                long E0 = fi7.E0(((fi7) obj).k);
                if (hashSet2.add(Long.valueOf(E0)) && u18.h(this.currentAccount, E0)) {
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new b56(this, (byte) 11));
        b5b E = this.simpleActionBar.E();
        this.W = E;
        if (this.X) {
            i = 2131232465;
        } else {
            i = 2131232467;
        }
        this.P = E.a(1, i);
        i2(false);
        this.simpleActionBar.setBackButtonImage(2131232466);
        this.simpleActionBar.setBackButtonContentDescription(xo6.M0(2131747854, null));
        FrameLayout if6Var = new if6((byte) 5, context, this);
        zz7 zz7Var = new zz7(this);
        WeakHashMap weakHashMap = m4d.a;
        e4d.i(if6Var, zz7Var);
        int i2 = l8c.X5;
        n9c.h(i2, getResourceProvider(), if6Var);
        this.fragmentView = if6Var;
        LaunchActivity launchActivity = LaunchActivity.O1;
        if (launchActivity != null) {
            launchActivity.j1.d.add(this);
        }
        gu1 gu1Var = new gu1((byte) 4, context, this);
        this.x = gu1Var;
        gu1Var.setAllowDisallowInterceptTouch(false);
        this.x.setAdapter(new aq0((byte) 3, context, this));
        if6Var.addView(this.x, mgf.e(-1, -1, 119));
        y08[] y08VarArr = this.b;
        y08VarArr[2].h = I0(context, 2);
        y08VarArr[2].h.setAlpha(0.0f);
        y08VarArr[2].h.setVisibility(8);
        if6Var.addView(y08VarArr[2].h, mgf.c(-1.0f, -1));
        zi0 baseSimpleGlass = getBaseSimpleGlass();
        gu1 gu1Var2 = this.x;
        v4b v4bVar = this.simpleActionBar;
        h8c h8cVar = this.resourceProvider;
        baseSimpleGlass.n = if6Var;
        baseSimpleGlass.o = gu1Var2;
        baseSimpleGlass.a.c(gu1Var2);
        baseSimpleGlass.l(if6Var, v4bVar, h8cVar);
        this.simpleActionBar.setButtonsGlassColorProvider(Y0(false));
        getBaseSimpleGlass().p = new yi0(this, if6Var, (byte) 7);
        getBaseSimpleGlass().o = null;
        s08 s08Var = new s08(this, context);
        this.O = s08Var;
        s08Var.setImportantForAccessibility(2);
        if6Var.addView(this.O, if6Var.indexOfChild(this.simpleActionBar), mgf.e(-1, 0, 48));
        tp3 tp3Var = new tp3(context, this.resourceProvider, (byte) 1);
        tp3Var.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
        tp3Var.setPivotX(0.0f);
        tp3Var.setPivotY(0.0f);
        String M0 = xo6.M0(2131745395, null);
        n7 n7Var = tp3Var.r;
        n7Var.setHint(M0);
        n7Var.setContentDescription(xo6.M0(2131745395, null));
        io0 c = getBaseSimpleGlass().c.c(tp3Var, null, false);
        c.q(Y0(false));
        tp3Var.setupBlurredBackground(c);
        tp3Var.setBlurredBackgroundVisibility(0.0f);
        n7Var.setOnFocusChangeListener(new qv0(this, (byte) 15));
        tp3Var.setCloseButtonOnClickListener(new c08(this, (byte) 0));
        tp3Var.setCloseButtonHideDuration(80L);
        n7Var.addTextChangedListener(new os6(this, (byte) 6));
        this.H = tp3Var;
        if6Var.addView(tp3Var, if6Var.indexOfChild(this.O), mgf.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        ?? bp4Var = new bp4(context, this.resourceProvider);
        io0 c2 = getBaseSimpleGlass().c.c(bp4Var, null, false);
        c2.q(Y0(true));
        c2.s(cn.M(18.0f));
        c2.r(cn.M(6.666f));
        bp4Var.setBlurredBackground(c2);
        bp4Var.setPadding(0, cn.M(7.0f), 0, cn.M(7.0f));
        bp4Var.setDelegate(new up4(this, (byte) 24));
        bp4Var.a(0, 0, xo6.M0(2131747869, null));
        bp4Var.a(1, 1, xo6.M0(2131754355, null));
        bp4Var.J.setItemAnimator(null);
        bp4Var.M.f();
        bp4Var.j(1.0f, 0);
        this.y = bp4Var;
        this.simpleActionBar.addView((View) bp4Var, mgf.e(-2, -2, 1));
        ko0 ko0Var = this.I0;
        if (ko0Var == null) {
            hb5 hb5Var = new hb5();
            this.a = hb5Var;
            hb5Var.a(getThemedColor(i2));
            ko0 ko0Var2 = new ko0(hb5Var, hb5Var, hb5Var);
            this.I0 = ko0Var2;
            ko0Var = ko0Var2;
        }
        p89 p89Var = new p89(context);
        this.L = p89Var;
        io0 c3 = ko0Var.c(p89Var, new bo0(i2, this.resourceProvider), false);
        c3.r(cn.M(8.0f));
        c3.s(cn.M(22.0f));
        this.L.setBackground(c3);
        anf.b(this.L, 0.02f, 1.2f);
        f81 f81Var = new f81(this.resourceProvider, context, true);
        this.M = f81Var;
        f81Var.setUseWrapContent(true);
        this.M.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        this.M.setRoundRadius(19);
        this.M.i(xo6.M0(2131747855, null), false, true);
        this.M.setShowZero(true);
        this.M.setStateListAnimator(null);
        this.L.addView(this.M, mgf.e(-2, -1, 17));
        this.L.setOnClickListener(new a08(this, (byte) 0));
        if6Var.addView(this.L, mgf.e(-2, 60, 81));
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
        return if6Var;
    }

    @Override
    public final boolean d0(MotionEvent motionEvent, boolean z) {
        int[] iArr;
        if (!f1(z)) {
            y08[] y08VarArr = this.b;
            int length = y08VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    x08 x08Var = y08VarArr[i].h;
                    if (j19.B(x08Var) && x08Var.x3) {
                        break;
                    }
                    i++;
                } else if (motionEvent.getPointerCount() <= 1) {
                    if (!this.R) {
                        gu1 gu1Var = this.x;
                        if (gu1Var != null && !gu1Var.s()) {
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
        x08 x08Var;
        if (!this.h && !this.Q && i == 1) {
            gu1 gu1Var = this.x;
            if (gu1Var == null || gu1Var.getCurrentPosition() == i) {
                y08 y08Var = this.b[i];
                HashSet hashSet = y08Var.f;
                if (!hashSet.isEmpty() && (x08Var = y08Var.h) != null && x08Var.getChildCount() != 0) {
                    x08 x08Var2 = y08Var.h;
                    int round = Math.round(T0(i));
                    int height = x08Var2.getHeight() - x08Var2.getPaddingBottom();
                    View m = x08Var2.i3.m(0);
                    if (m == null || m.getTop() < round - cn.M(1.0f)) {
                        int i2 = -1;
                        if (x08Var2.canScrollVertically(-1)) {
                            for (int i3 = 0; i3 < x08Var2.getChildCount(); i3++) {
                                View childAt = x08Var2.getChildAt(i3);
                                int U = RecyclerView.U(childAt);
                                if (U >= 0 && childAt.getTop() >= round - cn.M(1.0f) && childAt.getBottom() <= cn.M(1.0f) + height && (i2 < 0 || U < i2)) {
                                    i2 = U;
                                }
                            }
                            if (i2 >= 0) {
                                HashSet hashSet2 = new HashSet();
                                for (int i4 = 0; i4 < i2; i4++) {
                                    htc G = x08Var2.j3.G(i4);
                                    if (G != null) {
                                        Object obj = G.H;
                                        if (obj instanceof fi7) {
                                            String M1 = M1(((fi7) obj).k);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c18.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final boolean e1(int i, fi7 fi7Var) {
        float f;
        z08 z08Var = (z08) this.Z.get(I1(i, fi7Var));
        if (z08Var != null) {
            f = z08Var.b;
        } else {
            f = this.Y.b;
        }
        if (f > 0.5f) {
            return true;
        }
        return false;
    }

    public final void e2(int i) {
        y08 y08Var;
        x08 x08Var;
        j28 j28Var;
        if (i == 0 && j28.f(this.currentAccount) && (x08Var = (y08Var = this.b[i]).h) != null && x08Var.j3 != null) {
            int K0 = x08Var.i3.K0();
            int M0 = y08Var.h.i3.M0();
            if (K0 >= 0) {
                int size = y08Var.h.j3.H.size();
                while (true) {
                    j28Var = this.t0;
                    if (K0 > M0 || K0 >= size) {
                        break;
                    }
                    htc G = y08Var.h.j3.G(K0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof fi7) {
                            TLRPC.Message message = ((fi7) obj).k;
                            int i2 = j28Var.a;
                            if (j28.d(message) && j28.f(i2) && !j28Var.l) {
                                h28.b(i2).c(new e28(j28Var, message, (byte) 1));
                            }
                        }
                    }
                    K0++;
                }
                int i3 = 0;
                for (int i4 = M0 + 1; i4 < size && i3 < 12; i4++) {
                    htc G2 = y08Var.h.j3.G(i4);
                    if (G2 != null) {
                        Object obj2 = G2.H;
                        if (obj2 instanceof fi7) {
                            TLRPC.Message message2 = ((fi7) obj2).k;
                            int i5 = j28Var.a;
                            if (j28.d(message2) && j28.f(i5) && !j28Var.l) {
                                String g = j28.g(message2);
                                if (!j28Var.c.containsKey(g) && !j28Var.d.containsKey(g)) {
                                    h28.b(i5).c(new e28(j28Var, message2, (byte) 0));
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
        x08 x08Var;
        y08 y08Var;
        if (xo6.a0 == z) {
            boolean z2 = this.R;
            y08[] y08VarArr = this.b;
            if (z2) {
                y08Var = y08VarArr[2];
            } else {
                gu1 gu1Var = this.x;
                if (gu1Var != null) {
                    y08Var = y08VarArr[gu1Var.getCurrentPosition()];
                } else {
                    x08Var = null;
                    if (!j19.B(x08Var) && x08Var.r3) {
                        return true;
                    }
                }
            }
            x08Var = y08Var.h;
            return !j19.B(x08Var) ? false : false;
        }
        return false;
    }

    public final void g1(x08 x08Var) {
        this.s0 = null;
        if (this.b[1].h != x08Var) {
            return;
        }
        x08Var.j3.O(false);
        x08Var.B0(0);
        x08Var.setTranslationY(cn.M(12.0f));
        x08Var.animate().alpha(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(m93.h).withEndAction(null).start();
        this.glassEngine.g();
    }

    public final void g2(y08 y08Var) {
        x08 x08Var = y08Var.h;
        if (x08Var != null) {
            x08Var.j3.O(true);
        }
        if (y08Var.h != null && j28.f(this.currentAccount)) {
            int i = 0;
            while (true) {
                y08[] y08VarArr = this.b;
                if (i < y08VarArr.length) {
                    if (y08VarArr[i] == y08Var) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                y08Var.h.post(new b08(this, i, (byte) 0));
            }
        }
    }

    public final void h1(int r28, defpackage.y08 r29, android.content.Context r30, java.util.ArrayList r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c18.h1(int, y08, android.content.Context, java.util.ArrayList):void");
    }

    public final void h2(boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c18.h2(boolean):void");
    }

    public final void i1(int r29, defpackage.y08 r30, defpackage.htc r31, android.view.View r32, java.lang.Float r33, java.lang.Float r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c18.i1(int, y08, htc, android.view.View, java.lang.Float, java.lang.Float):void");
    }

    public final void i2(boolean z) {
        int i;
        vj9 vj9Var;
        c5b c5bVar = this.P;
        if (c5bVar != null) {
            if (this.X) {
                i = 2131747873;
            } else {
                i = 2131747870;
            }
            c5bVar.setContentDescription(xo6.M0(i, null));
            yj9 iconView = this.P.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.y0 == null) {
                vj9 vj9Var2 = new vj9(2131624108, cn.M(24.0f), cn.M(24.0f));
                vj9Var2.N(iconView);
                vj9Var2.F(true);
                vj9Var2.h = true;
                vj9Var2.G(0);
                this.y0 = vj9Var2;
                vj9 vj9Var3 = new vj9(2131624105, cn.M(24.0f), cn.M(24.0f));
                vj9Var3.N(iconView);
                vj9Var3.F(true);
                vj9Var3.h = true;
                vj9Var3.G(0);
                this.z0 = vj9Var3;
            }
            if (this.X) {
                vj9Var = this.z0;
            } else {
                vj9Var = this.y0;
            }
            if (z && (Build.VERSION.SDK_INT < 26 || ValueAnimator.areAnimatorsEnabled())) {
                this.y0.I(0);
                this.z0.I(0);
                iconView.setImageDrawable(vj9Var);
                vj9Var.start();
                return;
            }
            vj9Var.stop();
            vj9Var.J(vj9Var.e[0] - 1, false, false);
            iconView.setImageDrawable(vj9Var);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final Boolean j1(final int i, htc htcVar, View view) {
        boolean z;
        final fi7 fi7Var;
        g76 g76Var;
        final int i2;
        int width;
        int i3;
        Bundle bundle;
        String str;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        int i4;
        boolean z2;
        int i5;
        c18 c18Var = this;
        if (view instanceof gh4) {
            c18Var.Z1((gh4) view);
            return Boolean.TRUE;
        }
        Object obj = htcVar.H;
        if ((obj instanceof fi7) && (view instanceof xh4)) {
            xh4 xh4Var = (xh4) view;
            final fi7 fi7Var2 = (fi7) obj;
            ArrayList arrayList = (ArrayList) htcVar.I;
            z08 z08Var = (z08) c18Var.Z.get(I1(i, fi7Var2));
            if (z08Var == null) {
                z08Var = c18Var.Y;
            }
            if (!z08Var.b() && c18Var.fragmentView != null) {
                if (i != 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (arrayList == null || arrayList.isEmpty()) {
                    arrayList = new ArrayList(Collections.singletonList(fi7Var2));
                }
                final ArrayList arrayList2 = arrayList;
                if (!c18Var.e1(i, fi7Var2)) {
                    if (c18Var.getParentActivity() != null) {
                        Point point = cn.q;
                        if (point.x <= point.y) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", -fi7.E0(fi7Var2.k));
                            bundle2.putInt("message_id", fi7Var2.i1());
                            if (c18Var.getMessagesController().C(bundle2, c18Var, null, null)) {
                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232598, 2, c18Var.resourceProvider, c18Var.getParentActivity());
                                if (z) {
                                    actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c18Var.N0(12, new Runnable(c18Var) {
                                        public final c18 b;

                                        {
                                            this.b = c18Var;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            fi7 fi7Var3 = fi7Var2;
                                            int i6 = i;
                                            c18 c18Var2 = this.b;
                                            switch (b) {
                                                case 0:
                                                    c18Var2.finishPreviewFragment();
                                                    c18Var2.V1(i6, fi7Var3, true);
                                                    return;
                                                default:
                                                    c18Var2.finishPreviewFragment();
                                                    c18Var2.V1(i6, fi7Var3, false);
                                                    return;
                                            }
                                        }
                                    }, new Runnable(c18Var) {
                                        public final c18 b;

                                        {
                                            this.b = c18Var;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            fi7 fi7Var3 = fi7Var2;
                                            int i6 = i;
                                            c18 c18Var2 = this.b;
                                            switch (b) {
                                                case 0:
                                                    c18Var2.finishPreviewFragment();
                                                    c18Var2.V1(i6, fi7Var3, true);
                                                    return;
                                                default:
                                                    c18Var2.finishPreviewFragment();
                                                    c18Var2.V1(i6, fi7Var3, false);
                                                    return;
                                            }
                                        }
                                    }), mgf.o(-1, 64));
                                    actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new l8(c18Var.getParentActivity(), c18Var.resourceProvider), mgf.o(-1, 8));
                                }
                                final String L0 = c18Var.L0(i, fi7Var2);
                                if (L0 != null) {
                                    boolean z3 = !z;
                                    boolean[] zArr = new boolean[1];
                                    String G0 = voc.G0(L0, zArr, null);
                                    if (zArr[0]) {
                                        i5 = 2131751280;
                                    } else {
                                        i5 = 2131751279;
                                    }
                                    i4 = 2131745012;
                                    bundle = bundle2;
                                    str = null;
                                    c8 L1 = L1(actionBarPopupWindow$ActionBarPopupWindowLayout2, z3, false, 2131232083, xo6.a0(null, null, i5, G0), new Runnable(c18Var) {
                                        public final c18 b;

                                        {
                                            this.b = c18Var;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            String str2 = L0;
                                            c18 c18Var2 = this.b;
                                            switch (b) {
                                                case 0:
                                                    c18Var2.K0(str2);
                                                    return;
                                                default:
                                                    c18Var2.K0(str2);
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
                                    i4 = 2131745012;
                                }
                                if (!z && L0 == null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                                L1(actionBarPopupWindow$ActionBarPopupWindowLayout3, z2, true, 2131232378, xo6.M0(i4, str), new Runnable(this) {
                                    public final c18 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void run() {
                                        switch (r5) {
                                            case 0:
                                                this.b.Q0(i, fi7Var2, arrayList2);
                                                return;
                                            default:
                                                this.b.Q0(i, fi7Var2, arrayList2);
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
                                        wbVar.setForeground(new ColorDrawable(or2.p(getThemedColor(l8c.X5), 100)));
                                        this.H0.setImportantForAccessibility(2);
                                        this.H0.setOnClickListener(new a08(this, (byte) 1));
                                        ((FrameLayout) this.fragmentView).addView(this.H0, mgf.c(-1.0f, -1));
                                    }
                                    int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
                                    int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
                                    Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                                    createBitmap.eraseColor(getThemedColor(l8c.X5));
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
                                B0(i, fi7Var2);
                                yx1 yx1Var = new yx1(bundle);
                                if (presentFragmentAsPreviewWithMenu(yx1Var, actionBarPopupWindow$ActionBarPopupWindowLayout3)) {
                                    yx1Var.ra = true;
                                } else {
                                    a1();
                                }
                            }
                        }
                    }
                } else {
                    final g76 K = g76.K(c18Var, xh4Var);
                    if (z) {
                        Runnable runnable = new Runnable(c18Var) {
                            public final c18 b;

                            {
                                this.b = c18Var;
                            }

                            @Override
                            public final void run() {
                                byte b = r5;
                                fi7 fi7Var3 = fi7Var2;
                                int i6 = i;
                                g76 g76Var2 = K;
                                c18 c18Var2 = this.b;
                                c18Var2.getClass();
                                switch (b) {
                                    case 0:
                                        g76Var2.v();
                                        c18Var2.V1(i6, fi7Var3, true);
                                        return;
                                    default:
                                        g76Var2.B = true;
                                        g76Var2.v();
                                        c18Var2.V1(i6, fi7Var3, false);
                                        return;
                                }
                            }
                        };
                        c18Var = this;
                        Runnable runnable2 = new Runnable(c18Var) {
                            public final c18 b;

                            {
                                this.b = c18Var;
                            }

                            @Override
                            public final void run() {
                                byte b = r5;
                                fi7 fi7Var3 = fi7Var2;
                                int i6 = i;
                                g76 g76Var2 = K;
                                c18 c18Var2 = this.b;
                                c18Var2.getClass();
                                switch (b) {
                                    case 0:
                                        g76Var2.v();
                                        c18Var2.V1(i6, fi7Var3, true);
                                        return;
                                    default:
                                        g76Var2.B = true;
                                        g76Var2.v();
                                        c18Var2.V1(i6, fi7Var3, false);
                                        return;
                                }
                            }
                        };
                        g76Var = K;
                        i2 = i;
                        fi7Var = fi7Var2;
                        g76Var.q(c18Var.N0(22, runnable, runnable2));
                        g76Var.k();
                    } else {
                        fi7Var = fi7Var2;
                        g76Var = K;
                        i2 = i;
                    }
                    final String L02 = c18Var.L0(i2, fi7Var);
                    if (L02 != null) {
                        boolean[] zArr2 = new boolean[1];
                        String G02 = voc.G0(L02, zArr2, null);
                        if (zArr2[0]) {
                            i3 = 2131751280;
                        } else {
                            i3 = 2131751279;
                        }
                        g76Var.b(2131232083, xo6.a0(null, null, i3, G02), new Runnable(c18Var) {
                            public final c18 b;

                            {
                                this.b = c18Var;
                            }

                            @Override
                            public final void run() {
                                byte b = r3;
                                String str2 = L02;
                                c18 c18Var2 = this.b;
                                switch (b) {
                                    case 0:
                                        c18Var2.K0(str2);
                                        return;
                                    default:
                                        c18Var2.K0(str2);
                                        return;
                                }
                            }
                        }, false);
                        g76Var.H();
                    }
                    g76Var.b(2131232378, xo6.M0(2131745012, null), new Runnable(c18Var) {
                        public final c18 b;

                        {
                            this.b = c18Var;
                        }

                        @Override
                        public final void run() {
                            switch (r5) {
                                case 0:
                                    this.b.Q0(i2, fi7Var, arrayList2);
                                    return;
                                default:
                                    this.b.Q0(i2, fi7Var, arrayList2);
                                    return;
                            }
                        }
                    }, false);
                    int[] iArr = new int[2];
                    c18Var.fragmentView.getLocationInWindow(iArr);
                    int R0 = c18Var.R0() + iArr[1];
                    int M = cn.M(72.0f) + ((c18Var.fragmentView.getRootView().getHeight() - iArr[1]) - c18Var.fragmentView.getHeight()) + c18Var.K;
                    float M2 = (width - cn.M(16.0f)) / xh4Var.getWidth();
                    float M3 = cn.M(22.0f) / M2;
                    g76Var.Z(new v08(M3, M2, c18Var.getThemedColor(l8c.X5)));
                    g76Var.C = cn.M(22.0f);
                    g76Var.y = true;
                    g76Var.z = true;
                    g76Var.D = 0.5f;
                    g76Var.l = (int) M3;
                    g76Var.k = 0;
                    g76Var.u = true;
                    g76Var.v = true;
                    g76Var.S = true;
                    g76Var.b0 = M2;
                    g76Var.c0 = true;
                    g76Var.a0 = true;
                    g76Var.W = R0;
                    g76Var.X = M;
                    g76Var.o0 = true;
                    g76Var.g0 = true;
                    g76Var.c0();
                }
            }
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public final void j2(int r11, boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c18.j2(int, boolean):void");
    }

    @Override
    public final lb5 k() {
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
                ArrayList d = u18.d(this.currentAccount);
                int size = d.size();
                int i = 0;
                while (i < size) {
                    Object obj = d.get(i);
                    i++;
                    hashSet.add(Integer.valueOf(((vp7) obj).a));
                }
                HashSet hashSet2 = new HashSet(this.o0);
                hashSet2.retainAll(hashSet);
                u18.n(this.currentAccount, hashSet, hashSet2);
                this.n0 = (byte) 2;
                g2(this.b[1]);
                h2(true);
                u18.l(this.currentAccount, new d08(this, (byte) 1));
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
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_feed_setInterestCategories, new al7(this, tLMethod_feed_setInterestCategories, (byte) 4)), this.classGuid);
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

    public final void l1(org.telegram.tgnet.TLObject r18, defpackage.y08 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c18.l1(org.telegram.tgnet.TLObject, y08):void");
    }

    public final void l2(int i) {
        y08 y08Var;
        int i1;
        String str;
        y08 y08Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        x08 x08Var = y08Var2.h;
        int i2 = 0;
        while (x08Var != null && i2 < x08Var.getChildCount()) {
            View childAt = x08Var.getChildAt(i2);
            if (childAt instanceof xh4) {
                xh4 xh4Var = (xh4) childAt;
                if (xh4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    fi7 message = xh4Var.getMessage();
                    float y = childAt.getY() + x08Var.getTranslationY();
                    vi4 vi4Var = (vi4) y08Var2.d.get(M1(message.k));
                    long E0 = fi7.E0(message.k);
                    Integer num = (Integer) y08Var2.e.get(M1(message.k));
                    if (num != null) {
                        i1 = num.intValue();
                    } else {
                        i1 = message.i1();
                    }
                    int i3 = i1;
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = x08Var.getPaddingTop();
                    y08Var = y08Var2;
                    float height2 = x08Var.getHeight() - Math.max(x08Var.getPaddingBottom(), this.S);
                    if (vi4Var == null) {
                        vi4Var = J0;
                    }
                    fi7 message2 = xh4Var.getMessage();
                    if (!e1(i, message2)) {
                        str = "card";
                    } else {
                        z08 z08Var = (z08) this.a0.get(I1(i, message2));
                        if (xh4Var.b0 && xh4Var.G0 > xh4Var.H0 && (z08Var == null || z08Var.b < 1.0f)) {
                            str = "cut";
                        } else {
                            str = "whole";
                        }
                    }
                    wi4 a = naf.a(E0, i3, j, y, height, paddingTop, height2, new vi4(vi4Var.a, vi4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    y08Var2 = y08Var;
                }
            }
            y08Var = y08Var2;
            i2++;
            y08Var2 = y08Var;
        }
        this.c0[i].a.d(arrayList);
    }

    public final void m1(TLObject tLObject) {
        if (this.h) {
            return;
        }
        this.n = false;
        boolean z = tLObject instanceof TL_feed.TL_interestCategories;
        y08[] y08VarArr = this.b;
        if (!z) {
            this.r = true;
            g2(y08VarArr[0]);
            return;
        }
        TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
        int i = this.currentAccount;
        u18 e = u18.e(i);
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
        g2(y08VarArr[0]);
    }

    public final void m2() {
        gu1 gu1Var;
        int i;
        int i2;
        float f;
        int i3;
        if (this.H != null && (gu1Var = this.x) != null) {
            int currentPosition = gu1Var.getCurrentPosition();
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
            tp3 tp3Var = this.H;
            int i4 = 4;
            if (V12 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            tp3Var.setVisibility(i2);
            this.H.setBlurredBackgroundVisibility(this.I);
            tp3 tp3Var2 = this.H;
            if (this.I > 0.0f) {
                f = cn.M(1.0f);
            } else {
                f = 0.0f;
            }
            tp3Var2.setTranslationZ(f);
            float f3 = 1.0f - this.I;
            q08 q08Var = this.y;
            if (q08Var != null) {
                q08Var.setAlpha(f3);
            }
            b5b b5bVar = this.W;
            if (b5bVar != null) {
                b5bVar.setAlpha(f3);
                b5b b5bVar2 = this.W;
                if (f3 > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
                b5bVar2.setVisibility(i3);
                v4b v4bVar = this.simpleActionBar;
                if (v4bVar != null) {
                    v4bVar.setMenuPillAlpha(f3);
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

    public final e18 n0(int i) {
        boolean z;
        if (i >= 0) {
            e18[] e18VarArr = this.x0;
            if (i < e18VarArr.length) {
                if (e18VarArr[i] == null) {
                    int i2 = this.currentAccount;
                    if (i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    e18VarArr[i] = new e18(i2, z);
                }
                return e18VarArr[i];
            }
            return null;
        }
        return null;
    }

    public final void n1(org.telegram.tgnet.TLObject r18, defpackage.y08 r19, int r20, boolean r21, java.lang.String r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c18.n1(org.telegram.tgnet.TLObject, y08, int, boolean, java.lang.String, boolean):void");
    }

    public final void o1(y08 y08Var, int i, zs7 zs7Var) {
        boolean z;
        if (!this.h) {
            y08Var.D = false;
            y08Var.E = true;
            if (zs7Var != null) {
                ArrayList arrayList = zs7Var.c;
                ArrayList arrayList2 = zs7Var.b;
                ArrayList arrayList3 = zs7Var.a;
                if (!arrayList2.isEmpty()) {
                    getMessagesController().o4(arrayList2, true);
                }
                if (!arrayList.isEmpty()) {
                    getMessagesController().h4(arrayList, true);
                }
                if (i == 0 && this.i0 == 0) {
                    this.i0 = zs7Var.f;
                }
                if (i == 0 && !arrayList3.isEmpty() && Math.max(0L, System.currentTimeMillis() - this.i0) >= 3600000) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && !y08Var.u) {
                    y08Var.A = true;
                }
                if (y08Var.a.isEmpty() && !arrayList3.isEmpty() && !z) {
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList3.get(i2);
                        i2++;
                        p0(y08Var, (TLRPC.Message) obj, -1);
                    }
                    y08Var.I = zs7Var.d;
                    y08Var.J = zs7Var.e;
                    y08Var.u = true;
                    x08 x08Var = y08Var.h;
                    if (x08Var != null) {
                        x08Var.j3.O(false);
                        if (i == 0) {
                            x08 x08Var2 = this.b[0].h;
                            String string = pq7.v1(this.currentAccount).d4.getString("news_for_you_post", null);
                            if (x08Var2 != null) {
                                suc sucVar = x08Var2.j3;
                                if (string != null) {
                                    int i3 = 0;
                                    while (true) {
                                        if (i3 >= sucVar.H.size()) {
                                            break;
                                        }
                                        htc G = sucVar.G(i3);
                                        if (G != null) {
                                            Object obj2 = G.H;
                                            if ((obj2 instanceof fi7) && string.equals(M1(((fi7) obj2).k))) {
                                                x08Var2.i3.g1(i3, pq7.v1(this.currentAccount).d4.getInt("news_for_you_offset", 0));
                                                break;
                                            }
                                        }
                                        i3++;
                                    }
                                }
                            }
                        }
                        y08Var.h.post(new b08(this, i, (byte) 4));
                    }
                    A1(i);
                    return;
                }
            }
            if (!y08Var.u) {
                y1(i, false);
            } else if (y08Var.G) {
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
        hx5 hx5Var = this.parentLayout;
        if (hx5Var != null && ((ActionBarLayout) hx5Var).w()) {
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
        getNotificationCenter().b(this, j38.Q);
        getNotificationCenter().b(this, 1);
        getNotificationCenter().b(this, j38.R);
        getNotificationCenter().b(this, j38.S);
        getNotificationCenter().b(this, j38.r);
        w1();
        this.k0 = u18.e(this.currentAccount).c ? 1 : 0;
        int i2 = this.currentAccount;
        ConnectionsManager.getInstance(i2).sendRequest(new TLMethod_feed_getSettings(), new az0(i2, (byte) 3));
        this.i0 = pq7.v1(this.currentAccount).d4.getLong("news_for_you_viewed", 0L);
        while (true) {
            ti4[] ti4VarArr = this.c0;
            if (i >= ti4VarArr.length) {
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
            ti4VarArr[i] = new ti4(i3, str);
            i++;
        }
        cn.h3(this.d0, 100L);
        String i4 = ui4.i(this.currentAccount);
        if (i4 != null) {
            ui4.e.postRunnable(new pz2(i4, (byte) 1));
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        ti4[] ti4VarArr;
        y08[] y08VarArr;
        HashMap hashMap = this.F0;
        for (b18 b18Var : hashMap.values()) {
            getFileLoader().f(b18Var.b);
        }
        hashMap.clear();
        a1();
        this.h = true;
        cn.r(this.d0);
        ej4 ej4Var = this.e0;
        ej4Var.e &= ej4Var.d;
        ej4Var.b();
        for (ti4 ti4Var : this.c0) {
            ti4Var.a.b(false);
            ti4Var.a();
        }
        g9b g9bVar = this.Y.c;
        if (g9bVar != null) {
            g9bVar.d();
        }
        for (z08 z08Var : this.Z.values()) {
            g9b g9bVar2 = z08Var.c;
            if (g9bVar2 != null) {
                g9bVar2.d();
            }
        }
        for (z08 z08Var2 : this.a0.values()) {
            g9b g9bVar3 = z08Var2.c;
            if (g9bVar3 != null) {
                g9bVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.O1;
        if (launchActivity != null) {
            launchActivity.j1.d.remove(this);
        }
        c08 c08Var = this.V;
        if (c08Var != null) {
            cn.r(c08Var);
        }
        getNotificationCenter().n(this, j38.Q);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, j38.R);
        getNotificationCenter().n(this, j38.S);
        getNotificationCenter().n(this, j38.r);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (y08 y08Var : this.b) {
            m08 m08Var = y08Var.K;
            if (m08Var != null) {
                cn.r(m08Var);
                y08Var.K.run();
            }
            y08Var.h = null;
            y08Var.i = null;
            y08Var.j = null;
            y08Var.k = null;
            y08Var.l = null;
            y08Var.m = null;
            y08Var.n = null;
            y08Var.o = null;
            y08Var.p = null;
            y08Var.q = null;
            y08Var.r = null;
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
        gu1 gu1Var;
        super.onResume();
        hx5 hx5Var = this.parentLayout;
        if (hx5Var == null || !((ActionBarLayout) hx5Var).w()) {
            a1();
        }
        C0();
        if (this.g0 && (gu1Var = this.x) != null) {
            A1(gu1Var.getCurrentPosition());
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            hb5 hb5Var = this.a;
            if (hb5Var != null) {
                hb5Var.a(getThemedColor(l8c.X5));
            }
            tp3 tp3Var = this.H;
            if (tp3Var != null) {
                tp3Var.updateColors();
            }
            getThemedColor(l8c.h6);
            for (int i = 0; i < 2; i++) {
                y08 y08Var = this.b[i];
                int i2 = l8c.Bi;
                int themedColor = getThemedColor(i2);
                TextView textView = y08Var.o;
                if (textView != null) {
                    textView.setTextColor(themedColor);
                }
                ImageView imageView = y08Var.n;
                if (imageView != null) {
                    imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                }
                LinearLayout linearLayout = y08Var.m;
                if (linearLayout != null) {
                    int M = cn.M(19.0f);
                    int themedColor2 = getThemedColor(l8c.xi);
                    int q1 = l8c.q1(0.18f, getThemedColor(i2));
                    linearLayout.setBackground(l8c.h0(M, M, M, M, themedColor2, q1, q1));
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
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

    public final boolean p0(y08 y08Var, TLRPC.Message message, int i) {
        int i2 = 0;
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = fi7.E0(message) + ":" + message.id;
            HashSet hashSet = y08Var.b;
            ArrayList arrayList = y08Var.a;
            if (hashSet.add(str)) {
                fi7 fi7Var = new fi7(this.currentAccount, message, false, false);
                if (y08Var == this.b[2]) {
                    fi7Var.Y5(this.U, true);
                }
                HashMap hashMap = y08Var.e;
                String M1 = M1(message);
                int i3 = message.id;
                Integer num = (Integer) hashMap.get(M1);
                if (num == null || i3 < num.intValue()) {
                    hashMap.put(M1, Integer.valueOf(i3));
                }
                if (message.grouped_id != 0) {
                    long E0 = fi7.E0(fi7Var.k);
                    long j = fi7Var.k.grouped_id;
                    while (true) {
                        IdentityHashMap identityHashMap = y08Var.c;
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        if (obj instanceof fi7) {
                            fi7 fi7Var2 = (fi7) obj;
                            TLRPC.Message message2 = fi7Var2.k;
                            if (message2.grouped_id == j && fi7.E0(message2) == E0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(fi7Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = yz6.r(fi7Var2);
                                }
                                arrayList2.add(fi7Var);
                                Collections.sort(arrayList2, new wv7((byte) 1));
                                if (TextUtils.isEmpty(fi7Var2.k.message) && !TextUtils.isEmpty(fi7Var.k.message)) {
                                    identityHashMap.remove(fi7Var2);
                                    arrayList.set(i2, fi7Var);
                                } else {
                                    fi7Var = fi7Var2;
                                }
                                identityHashMap.put(fi7Var, arrayList2);
                                return true;
                            }
                        }
                        i2++;
                    }
                }
                if (i < 0) {
                    arrayList.add(fi7Var);
                    return true;
                }
                arrayList.add(i, fi7Var);
                return true;
            }
        }
        return false;
    }

    public final yh4 p1(Context context, boolean z) {
        return new yh4(this.resourceProvider, context, !z);
    }

    @Override
    public final void q(rqd rqdVar) {
        int i = rqdVar.a.f(8).d;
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
            TL_feed.TL_interestCategories f = u18.f(i);
            if (f != null) {
                f.selected = new ArrayList<>(arrayList);
                u18.e(i).r(i);
            }
            this.s = true;
            y08[] y08VarArr = this.b;
            for (int size = y08VarArr[0].a.size() - 1; size >= 0; size--) {
                if (y08VarArr[0].a.get(size) instanceof TL_feed.TL_feedItemInterestCategories) {
                    y08VarArr[0].a.remove(size);
                }
            }
            g2(y08VarArr[0]);
            w51 Q = d61.b0(this).Q(2131623990, 36, xo6.M0(2131747863, null));
            a51 a51Var = Q.e;
            Q.l = true;
            a51Var.pillStyle = true;
            a51Var.f();
            if (a51Var instanceof d51) {
                int themedColor = getThemedColor(l8c.qj);
                ((d51) a51Var).a.setColorFilter(new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, Color.red(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.green(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.blue(themedColor), 0.33333334f, 0.33333334f, 0.33333334f, 0.0f, 0.0f}));
            }
            Q.j();
        } else {
            xyb.v(null, 2131747864, d61.b0(this), null);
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
        if (!pq7.v1(i).d4.getBoolean("news_src_archive_answered", false)) {
            pq7.v1(i).d4.edit().putBoolean("news_src_archive_answered", true).apply();
        }
        u18 e = u18.e(i);
        e.a = z;
        e.q(i);
        if (b2() != 2) {
            this.n0 = (byte) 1;
        }
        this.r0 = false;
        g2(this.b[1]);
        u18.l(this.currentAccount, new d08(this, (byte) 1));
    }

    public final void r1() {
        iq5.V0(getParentActivity(), this, this.resourceProvider, null);
    }

    public final void s0(boolean z) {
        if (this.v0) {
            return;
        }
        if (z) {
            u18.o(this.currentAccount, this.w0);
        }
        int i = this.currentAccount;
        if (!pq7.v1(i).d4.getBoolean("news_tr_answered", false)) {
            pq7.v1(i).d4.edit().putBoolean("news_tr_answered", true).apply();
        }
        u18 e = u18.e(i);
        e.d = z;
        e.q(i);
        this.v0 = true;
        g2(this.b[0]);
        h2(true);
        if (z) {
            u18.k(this.currentAccount, new d08(this, (byte) 0));
        } else {
            cn.h3(new c08(this, (byte) 4), 420L);
        }
        u0();
    }

    public final void s1(g76 g76Var, d18 d18Var) {
        g76Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = d18Var.b;
            d61 b0 = d61.b0(this);
            h8c h8cVar = this.resourceProvider;
            c08 c08Var = new c08(this, (byte) 6);
            l08 l08Var = new l08(this, d18Var, (byte) 3);
            int i2 = gt9.u1;
            if (parentActivity == null) {
                return;
            }
            TLMethod_messages_reportSponsoredMessage tLMethod_messages_reportSponsoredMessage = new TLMethod_messages_reportSponsoredMessage();
            byte[] bArr = tL_sponsoredMessage.random_id;
            tLMethod_messages_reportSponsoredMessage.random_id = bArr;
            tLMethod_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_reportSponsoredMessage, new md5(parentActivity, h8cVar, 0L, bArr, l08Var, b0, c08Var, i));
        }
    }

    public final void t0(int i) {
        View m;
        float Z0;
        float Z02;
        float max;
        u08 u08Var = this.b0[i];
        x08 x08Var = this.b[i].h;
        if (u08Var != null && x08Var != null && (m = x08Var.i3.m(u08Var.e)) != null) {
            boolean z = u08Var.h;
            z08 z08Var = this.Y;
            if (z) {
                float Z03 = Z0(m, -1.0f);
                float f = u08Var.i - (u08Var.j * Z03);
                float f2 = u08Var.k;
                if (f2 >= 1.0f) {
                    max = 0.0f;
                } else {
                    max = Math.max(0.0f, Math.min(1.0f, (z08Var.a - f2) / (1.0f - f2)));
                }
                float f3 = u08Var.n;
                float f4 = 1.0f - max;
                Z0 = f3 - (Math.max(0.0f, f3 - u08Var.l) * f4);
                float f5 = u08Var.o;
                float max2 = (Math.max(0.0f, u08Var.m - f5) * f4) + f5;
                if (f + Z03 > max2) {
                    f = max2 - Z03;
                }
                if (f >= Z0) {
                    Z0 = f;
                }
            } else {
                if (!u08Var.d) {
                    u08Var.b = Math.round(Z02) - ((u08Var.f + u08Var.g) - (Z0(m, z08Var.b) / 2.0f));
                    u08Var.d = true;
                }
                Z0 = ((u08Var.f + u08Var.g) - (Z0(m, -1.0f) / 2.0f)) + u08Var.b;
            }
            u08Var.a = Z0;
            u08Var.c = true;
            x08Var.i3.g1(u08Var.e, Math.round(Z0) - x08Var.getPaddingTop());
        }
    }

    public final void t1() {
        if (this.v0) {
            return;
        }
        this.u0 = true;
        HashSet hashSet = this.w0;
        hashSet.clear();
        HashSet g = u18.g(this.currentAccount);
        if (g == null) {
            g = u18.c(this.currentAccount);
        }
        hashSet.addAll(g);
        hashSet.remove(j28.l(this.currentAccount));
        g2(this.b[0]);
        h2(true);
    }

    public final void u0() {
        y08[] y08VarArr;
        for (y08 y08Var : this.b) {
            if (y08Var.h != null) {
                for (int i = 0; i < y08Var.h.getChildCount(); i++) {
                    View childAt = y08Var.h.getChildAt(i);
                    if (childAt instanceof xh4) {
                        ((xh4) childAt).D(true);
                    }
                }
            }
        }
        e2(0);
    }

    public final void u1(String str) {
        if (str.equals(j28.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.w0;
        if (equals) {
            ejf.b(this, mi4.S, j28.l(this.currentAccount), new HashSet(hashSet), null, new d08(this, (byte) 6));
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

    public final void v1() {
        this.glassEngine.g();
    }

    public final void w1() {
        if (!this.h && !pq7.v1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false)) {
            pq7 messagesController = getMessagesController();
            if (!messagesController.Y1.get(1) && messagesController.X0(1).size() < 1000) {
                boolean z = messagesController.Z1.get(1);
                boolean z2 = !z;
                if (!z || !messagesController.a2.get(1)) {
                    messagesController.h3(1, -1, 100, z2, null);
                }
            }
        }
    }

    public final void x0(xi4 xi4Var, boolean z, String str) {
        boolean z2;
        if (PhotoViewer.D0() && PhotoViewer.r0().W0()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.e0.a(xi4Var, z, z2);
        ui4.c(this.currentAccount, xi4Var, str);
    }

    public final void x1() {
        if (!this.n && !this.h) {
            this.n = true;
            this.r = false;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new TLMethod_feed_getInterestCategories(), new g08(this, (byte) 0)), this.classGuid);
        }
    }

    @Override
    public final void y() {
        int i;
        if (this.R) {
            i = 2;
        } else {
            gu1 gu1Var = this.x;
            if (gu1Var != null) {
                i = gu1Var.getCurrentPosition();
            } else {
                i = -1;
            }
        }
        if (i >= 0) {
            y08[] y08VarArr = this.b;
            if (y08VarArr[i].h != null) {
                if (i == 1 && y08VarArr[1].H) {
                    E1(1);
                } else {
                    S1(i);
                }
            }
        }
    }

    public final void y0(ArrayList arrayList, ArrayList arrayList2) {
        getMessagesController().o4(arrayList, false);
        getMessagesController().h4(arrayList2, false);
        getMessagesStorage().q1(arrayList, arrayList2, true, true);
    }

    public final void y1(int i, boolean z) {
        boolean z2;
        TLMethod_feed_getForYou tLMethod_feed_getForYou;
        TL_feed.FeedPosition feedPosition;
        r08 r08Var;
        y08 y08Var = this.b[i];
        if (!this.h) {
            if (y08Var.t) {
                y08Var.x |= z;
            } else if (z || !y08Var.v) {
                if (i == 2) {
                    if (!TextUtils.isEmpty(this.U)) {
                        if (!z && (this.V != null || !y08Var.u)) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                String str = this.U;
                y08Var.y = z;
                y08Var.z = z;
                if (z) {
                    y08Var.f.clear();
                    y08Var.H = false;
                    if (i == 0 || i == 1) {
                        j2(i, true);
                    }
                }
                if (z && (r08Var = y08Var.j) != null) {
                    r08Var.setRefreshing(true);
                }
                y08Var.t = true;
                y08Var.B = false;
                y08Var.w = false;
                g2(y08Var);
                if (z) {
                    P1(i);
                }
                if (i == 0 && y08Var.A) {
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
                        feedPosition = y08Var.I;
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
                    y08Var.A = false;
                    tLMethod_feed_getForYou = tLMethod_feed_getForYou2;
                }
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_feed_getForYou, new ph1(this, y08Var, i, z2, str, z)), this.classGuid);
            }
        }
    }

    public final void z0(int i) {
        this.G0[i] = -1;
        y08 y08Var = this.b[i];
        Iterator it = this.F0.entrySet().iterator();
        while (it.hasNext()) {
            b18 b18Var = (b18) ((Map.Entry) it.next()).getValue();
            if (b18Var.c == i) {
                ArrayList arrayList = y08Var.a;
                fi7 fi7Var = b18Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        if (arrayList.get(i2) == fi7Var) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(b18Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void z1(y08 y08Var) {
        x08 x08Var;
        int i;
        int i2;
        if (!this.h && (x08Var = y08Var.h) != null) {
            int K0 = x08Var.i3.K0();
            int M0 = y08Var.h.i3.M0();
            if (K0 >= 0) {
                TLRPC.Message message = null;
                while (K0 <= M0) {
                    htc G = y08Var.h.j3.G(K0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof fi7) {
                            TLRPC.Message message2 = ((fi7) obj).k;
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
                    if (d1(feedPosition, y08Var.J)) {
                        y08Var.J = feedPosition;
                        et7 messagesStorage = getMessagesStorage();
                        messagesStorage.a.b(new vn7(messagesStorage, y08Var.I, y08Var.J, (byte) 9));
                        j2(1, true);
                        m08 m08Var = y08Var.K;
                        if (m08Var != null) {
                            cn.r(m08Var);
                        }
                        m08 m08Var2 = new m08(this, y08Var, (byte) 1);
                        y08Var.K = m08Var2;
                        cn.h3(m08Var2, 500L);
                    }
                }
            }
        }
    }

    @Override
    public final void z() {
    }
}
