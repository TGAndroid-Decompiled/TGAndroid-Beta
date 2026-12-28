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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class st7 extends e implements cq6, uv7, dzf {
    public static final ve4 K0 = new ve4(null, 0, null);
    public pa9 A0;
    public int B0;
    public boolean C0;
    public boolean D0;
    public int E0;
    public ym5 F0;
    public final HashMap G0;
    public mm3 H;
    public final int[] H0;
    public float I;
    public ub I0;
    public ValueAnimator J;
    public kn0 J0;
    public int K;
    public am8 L;
    public v61 M;
    public Boolean N;
    public it7 O;
    public tta P;
    public boolean Q;
    public boolean R;
    public int S;
    public int T;
    public String U;
    public ss7 V;
    public sta W;
    public boolean X;
    public final pt7 Y;
    public final HashMap Z;
    public z65 a;
    public final HashMap a0;
    public final ot7[] b;
    public final kt7[] b0;
    public final ArrayList c;
    public final te4[] c0;
    public final HashSet d;
    public final ss7 d0;
    public final HashSet e;
    public final ef4 e0;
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
    public boolean t0;
    public final zu7 u0;
    public boolean v0;
    public int w;
    public boolean w0;
    public ms1 x;
    public final HashSet x0;
    public gt7 y;
    public final ut7[] y0;
    public pa9 z0;

    public st7() {
        super(null);
        float f;
        this.b = new ot7[]{new ot7(), new ot7(), new ot7()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.w = fna.S0;
        this.U = "";
        boolean z = gj7.g1().getBoolean("news_expanded", false);
        this.X = z;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.Y = new pt7(this, f, f);
        this.Z = new HashMap();
        this.a0 = new HashMap();
        this.b0 = new kt7[3];
        this.c0 = new te4[3];
        this.d0 = new ss7(this, (byte) 12);
        this.e0 = new ef4(new as3((byte) 28), new kd3(ue4.i(this.currentAccount), (byte) 1));
        this.h0 = -1;
        this.o0 = new HashSet();
        this.p0 = new HashSet();
        this.q0 = 1;
        this.u0 = new zu7(this.currentAccount, new ts7(this, (byte) 5));
        this.x0 = new HashSet();
        this.y0 = new ut7[2];
        this.B0 = -1;
        this.E0 = -1;
        this.G0 = new HashMap();
        this.H0 = new int[]{-1, -1, -1};
    }

    public static String I1(int i, xa7 xa7Var) {
        return i + "_" + xa7.E0(xa7Var.k) + "_" + xa7Var.j1();
    }

    public static String M1(TLRPC.Message message) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(xa7.E0(message));
        sb.append(":");
        if (message.grouped_id != 0) {
            valueOf = "g" + message.grouped_id;
        } else {
            valueOf = Integer.valueOf(message.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static String N1(ot7 ot7Var, int i) {
        ArrayList arrayList = ot7Var.a;
        HashSet hashSet = ot7Var.b;
        xa7 xa7Var = (xa7) arrayList.remove(i);
        ArrayList arrayList2 = (ArrayList) ot7Var.c.remove(xa7Var);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                xa7 xa7Var2 = (xa7) obj;
                if (xa7Var2 != null && xa7Var2.k != null) {
                    hashSet.remove(xa7.E0(xa7Var2.k) + ":" + xa7Var2.k.id);
                }
            }
        } else {
            hashSet.remove(xa7.E0(xa7Var.k) + ":" + xa7Var.k.id);
        }
        String M1 = M1(xa7Var.k);
        ot7Var.d.remove(M1);
        ot7Var.e.remove(M1);
        return M1;
    }

    public static boolean W0(ot7 ot7Var) {
        ArrayList arrayList = ot7Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof i0c) {
                return true;
            }
        }
        return false;
    }

    public static boolean X0(ot7 ot7Var) {
        ArrayList arrayList = ot7Var.a;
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

    public static float Z0(View view, float f) {
        int height;
        if (view instanceof xd4) {
            xd4 xd4Var = (xd4) view;
            if (f < 0.0f) {
                f = xd4Var.getProgress();
            }
            height = nm.Y1(Math.max(0.0f, Math.min(1.0f, f)), xd4Var.k0, xd4Var.l0);
        } else if (view instanceof gd4) {
            gd4 gd4Var = (gd4) view;
            if (f < 0.0f) {
                f = gd4Var.getProgress();
            }
            int i = gd4Var.V.p;
            int i2 = gd4Var.W.p;
            return (1.0f - gd4Var.j0) * nm.Y1(Math.max(0.0f, Math.min(1.0f, f)), i, i2);
        } else {
            height = view.getHeight();
        }
        return height;
    }

    public static boolean d1(l0c l0cVar, l0c l0cVar2) {
        int i;
        int i2;
        if (l0cVar2 != null && (i = l0cVar.date) <= (i2 = l0cVar2.date)) {
            if (i != i2 || l0cVar.id <= l0cVar2.id) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void f2(ot7 ot7Var) {
        ArrayList arrayList = ot7Var.a;
        int i = 0;
        int i2 = 0;
        while (i < arrayList.size()) {
            if ((arrayList.get(i) instanceof xa7) && (i2 = i2 + 1) > 300) {
                N1(ot7Var, i);
                i--;
            }
            i++;
        }
    }

    public static wie i0(st7 st7Var) {
        return st7Var.resourceProvider;
    }

    public static wie j0(st7 st7Var) {
        return st7Var.resourceProvider;
    }

    public static void p0(ke4 ke4Var, int i, HashSet hashSet) {
        String lowerCase;
        ArrayList arrayList = ke4Var.i;
        String l = zu7.l(i);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(l);
        String l2 = zu7.l(i);
        ArrayList arrayList3 = new ArrayList();
        ArrayList o = i0f.o(l2);
        int size = o.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = o.get(i3);
            i3++;
            String i4 = zu7.i(((a0f) obj).a);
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
            String H0 = yye.H0(str3);
            if (H0 == null) {
                H0 = str3;
            }
            arrayList.add(new ie4(H0, str3, null));
            if (str3.equals(l) || hashSet.contains(str3)) {
                ke4Var.j.add(str3);
            }
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131747830, null).concat(" ￼"));
        so2 so2Var = new so2(2131232464, 2);
        so2Var.c(nm.M(12.0f));
        spannableStringBuilder.setSpan(so2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        arrayList.add(new ie4(spannableStringBuilder, "more", null));
    }

    public static void r0(ViewGroup viewGroup, boolean z) {
        float f;
        av6 av6Var;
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
        ViewPropertyAnimator interpolator = animate.alpha(f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(h63.h);
        if (z) {
            av6Var = null;
        } else {
            av6Var = new av6(viewGroup, (byte) 24);
        }
        interpolator.withEndAction(av6Var).start();
    }

    public static void w0(ot7 ot7Var, List list, ve4 ve4Var) {
        HashMap hashMap = ot7Var.d;
        if (ve4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(M1(message))) {
                    hashMap.put(M1(message), ve4Var);
                }
            }
        }
    }

    public final kt7 A0(int i) {
        int U;
        nt7 nt7Var = this.b[i].h;
        if (nt7Var != null && nt7Var.getChildCount() != 0 && nt7Var.canScrollVertically(-1)) {
            float height = (nt7Var.getHeight() - nt7Var.getPaddingBottom()) / 2.0f;
            for (int i2 = 0; i2 < nt7Var.getChildCount(); i2++) {
                View childAt = nt7Var.getChildAt(i2);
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
                    ot7[] ot7VarArr = this.b;
                    ot7 ot7Var = ot7VarArr[1];
                    if (!ot7Var.E) {
                        ot7Var.G = true;
                        return;
                    }
                    ot7Var.G = false;
                    if (X0(ot7Var) && !ot7Var.t && !ot7Var.F) {
                        ot7 ot7Var2 = ot7VarArr[1];
                        ot7Var2.F = true;
                        ?? tLMethod = new TLMethod();
                        tLMethod.limit = 30;
                        tLMethod.offset_position = null;
                        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod, new eh7(this, ot7Var2, (byte) 2)), this.classGuid);
                        return;
                    }
                    return;
                }
                return;
            }
            G1();
        }
    }

    public final void B0(int i, xa7 xa7Var) {
        String j;
        String str;
        boolean z;
        int i2;
        TLRPC.Message message;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        zu7 zu7Var = this.u0;
        if (i == 0 && xa7Var != null && zu7Var.k(xa7Var.k) == 2 && (j = zu7Var.j(xa7Var.k)) != null && !"?".equals(j)) {
            i0f i0fVar = getMessagesController().o4;
            String l = zu7.l(this.currentAccount);
            i0fVar.getClass();
            StringBuilder sb = new StringBuilder("opened ");
            String str2 = null;
            if (xa7Var == null) {
                str = null;
            } else {
                str = xa7.E0(xa7Var.k) + "_" + xa7Var.j1();
            }
            ss6.x(sb, str, " ", j, ">");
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
                long E0 = xa7.E0(xa7Var.k);
                ?? obj = new Object();
                obj.a = message.edit_date;
                obj.b = j;
                obj.c = l;
                obj.d = message.translatedText;
                synchronized (i0fVar.w) {
                    i0fVar.w.put(E0 + "_" + message.id, obj);
                }
                Log.d("NEWSTR", "premium=" + i0fVar.getUserConfig().p() + " chatTr=" + i0fVar.s() + " avail=" + i0fVar.w(E0) + " hasSetting=" + i0fVar.a.indexOfKey(E0) + " hidden=" + i0fVar.A(E0) + " restricted=" + i0fVar.x(j) + " chatTo=" + i0fVar.m(E0));
                gj7 messagesController = i0fVar.getMessagesController();
                if ((messagesController.getUserConfig().p() || messagesController.r4.v0.f) && i0fVar.s() && !i0fVar.A(E0) && !i0fVar.x(j)) {
                    boolean C = i0fVar.C(E0);
                    i0fVar.x.add(Long.valueOf(E0));
                    if (i0fVar.a.indexOfKey(E0) >= 0) {
                        if (!C && i0fVar.C(E0)) {
                            yv7.f(i0fVar.currentAccount).k(134, Long.valueOf(E0), Boolean.TRUE);
                            return;
                        }
                        return;
                    }
                    synchronized (i0fVar) {
                        i0fVar.b.add(Long.valueOf(E0));
                        i0fVar.e.put(Long.valueOf(E0), j);
                        if (!l.equals(i0fVar.m(E0))) {
                            i0fVar.d.put(Long.valueOf(E0), l);
                        }
                        i0fVar.a.put(E0, Boolean.TRUE);
                    }
                    i0fVar.J();
                    ArrayList arrayList = (ArrayList) i0fVar.n.X.f(E0);
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj2 = arrayList.get(i3);
                            i3++;
                            xa7 xa7Var2 = (xa7) obj2;
                            if (xa7Var2 != null && i0fVar.a(xa7Var2.k) && xa7Var2.v6(false)) {
                                yv7.f(i0fVar.currentAccount).k(2, 0);
                            }
                        }
                    }
                    yv7.f(i0fVar.currentAccount).k(134, Long.valueOf(E0), Boolean.TRUE);
                }
            }
        }
    }

    public final void B1() {
        int i = 0;
        ot7 ot7Var = this.b[0];
        while (true) {
            nt7 nt7Var = ot7Var.h;
            if (nt7Var != null && i < nt7Var.getChildCount()) {
                View childAt = ot7Var.h.getChildAt(i);
                if (childAt instanceof xd4) {
                    xd4 xd4Var = (xd4) childAt;
                    if (xd4Var.getMessage() != null) {
                        ot7Var.g.add(M1(xd4Var.getMessage().k));
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void C0() {
        ot7[] ot7VarArr;
        int i = this.w;
        int i2 = fna.S0;
        if (i != i2) {
            this.w = i2;
            for (ot7 ot7Var : this.b) {
                nt7 nt7Var = ot7Var.h;
                if (nt7Var != null) {
                    nt7Var.getRecycledViewPool().a();
                    for (int i3 = 0; i3 < ot7Var.h.getChildCount(); i3++) {
                        View childAt = ot7Var.h.getChildAt(i3);
                        if (childAt instanceof xd4) {
                            xd4 xd4Var = (xd4) childAt;
                            if (xd4Var.J0 != fna.S0) {
                                xa7 xa7Var = xd4Var.U;
                                if (xa7Var != null) {
                                    xd4Var.x(xa7Var, xd4Var.V);
                                } else {
                                    xd4Var.a();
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
            pt7 pt7Var = this.Y;
            if (!pt7Var.b()) {
                Iterator it = this.Z.values().iterator();
                boolean z = false;
                while (it.hasNext()) {
                    pt7 pt7Var2 = (pt7) it.next();
                    if (pt7Var2.b()) {
                        z = true;
                    } else if (pt7Var2.b == pt7Var.b) {
                        it.remove();
                    }
                }
                for (pt7 pt7Var3 : this.a0.values()) {
                    z |= pt7Var3.b();
                }
                if (!z) {
                    Arrays.fill(this.b0, (Object) null);
                    ot7[] ot7VarArr = this.b;
                    for (ot7 ot7Var : ot7VarArr) {
                        nt7 nt7Var = ot7Var.h;
                        if (vs8.B(nt7Var)) {
                            int i = nt7.G3;
                            nt7Var.U1();
                        }
                    }
                    for (int i2 = 0; i2 < ot7VarArr.length; i2++) {
                        J1(i2);
                        H1(i2);
                    }
                }
            }
        }
    }

    public final void D0(int i) {
        ot7 ot7Var = this.b[i];
        ot7Var.a.clear();
        ot7Var.b.clear();
        ot7Var.c.clear();
        ot7Var.d.clear();
        ot7Var.e.clear();
        ot7Var.g.clear();
        ot7Var.q = null;
        ot7Var.s = Utilities.b.nextInt(3);
        ot7Var.I = null;
        ot7Var.v = false;
        ot7Var.L.clear();
        ut7 o0 = o0(i);
        if (o0 != null) {
            o0.d.clear();
        }
    }

    public final void D1() {
        int i = 0;
        while (true) {
            ot7[] ot7VarArr = this.b;
            if (i < ot7VarArr.length) {
                nt7 nt7Var = ot7VarArr[i].h;
                if (nt7Var != null) {
                    for (int i2 = 0; i2 < nt7Var.getChildCount(); i2++) {
                        View childAt = nt7Var.getChildAt(i2);
                        if (childAt instanceof xd4) {
                            ((xd4) childAt).B();
                        } else if (childAt instanceof gd4) {
                            ((gd4) childAt).p();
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

    public final void E0() {
        mm3 mm3Var = this.H;
        if (mm3Var != null && this.Q) {
            mm3Var.post(new av6(mm3Var, (byte) 26));
            this.H.r.getText().clear();
            nm.x1(this.H.r);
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
        ot7 ot7Var = this.b[i];
        if (ot7Var.H) {
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            ot7Var.A = z;
            ot7Var.C = true;
            ot7Var.H = false;
            j2(i, true);
            y1(i, true);
            return;
        }
        ot7Var.f.clear();
        j2(i, true);
        S1(i);
    }

    @Override
    public final d75 F() {
        return getBaseSimpleGlass().f();
    }

    public final void F0(String str) {
        if (nm.g(str)) {
            u41.b0(this).i(ki6.M0(2131743643, null)).j();
        }
    }

    public final void F1(tt7 tt7Var) {
        ut7 ut7Var;
        if (!TextUtils.isEmpty(tt7Var.f) && getParentActivity() != null) {
            ut7[] ut7VarArr = this.y0;
            int length = ut7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    ut7Var = ut7VarArr[i];
                    if (ut7Var != null && (ut7Var.d.contains(tt7Var) || ut7Var.c.contains(tt7Var))) {
                        break;
                    }
                    i++;
                } else {
                    ut7Var = null;
                    break;
                }
            }
            if (ut7Var != null) {
                ?? tLMethod = new TLMethod();
                tLMethod.random_id = tt7Var.b.random_id;
                tLMethod.media = false;
                ConnectionsManager.getInstance(ut7Var.a).sendRequest(tLMethod, null);
            }
            e21.t(getParentActivity(), Uri.parse(tt7Var.f), true, false, false, null, null, false, getMessagesController().r4.Q2.f, false, false);
        }
    }

    public final FrameLayout G0(Context context, int i) {
        int i2;
        int i3;
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(nm.M(24.0f), nm.M(24.0f), nm.M(24.0f), nm.M(24.0f));
        frameLayout.addView(linearLayout, nqh.e(-1, -2, 17));
        cg0 cg0Var = new cg0(context);
        linearLayout.addView(cg0Var, nqh.r(130, 130, 1));
        sy6.e0(this.currentAccount).g2(cg0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        if (i == 1) {
            i2 = 2131747878;
        } else if (i == 2) {
            i2 = 2131747879;
        } else {
            i2 = 2131747880;
        }
        textView.setText(ki6.M0(i2, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(nm.o());
        cke.X(textView, aje.A6, getResourceProvider());
        textView.setGravity(17);
        TextView l = g59.l(linearLayout, textView, nqh.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        if (i == 1) {
            i3 = 2131747881;
        } else if (i == 2) {
            i3 = 2131747882;
        } else {
            i3 = 2131747883;
        }
        l.setText(ki6.M0(i3, null));
        l.setTextSize(14.0f);
        cke.X(l, aje.s6, getResourceProvider());
        l.setGravity(17);
        linearLayout.addView(l, nqh.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final void G1() {
        ot7 ot7Var = this.b[0];
        if (ot7Var.E && !ot7Var.y && X0(ot7Var)) {
            long max = Math.max(0L, System.currentTimeMillis() - this.i0);
            if (max >= 600000) {
                if (max < 3600000) {
                    ot7Var.H = true;
                    j2(0, true);
                    return;
                }
                D0(0);
                ot7Var.u = false;
                ot7Var.w = false;
                ot7Var.H = false;
                ot7Var.A = true;
                ot7Var.B = ot7Var.t;
                this.b0[0] = null;
                nt7 nt7Var = ot7Var.h;
                if (nt7Var != null) {
                    nt7Var.I0();
                    ot7Var.h.j3.O(false);
                    ot7Var.h.B0(0);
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

    public final mi2 H0(Context context) {
        ?? imageView = new ImageView(context);
        imageView.f(2131624332, 130, 130, null);
        imageView.d();
        TextView textView = new TextView(context);
        textView.setText(ki6.M0(2131745362, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(nm.o());
        cke.X(textView, aje.A6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(ki6.M0(2131745369, null));
        textView2.setTextSize(14.0f);
        cke.X(textView2, aje.s6, getResourceProvider());
        textView2.setGravity(17);
        mi2 mi2Var = new mi2(context, textView, textView2, imageView);
        mi2Var.setOrientation(1);
        mi2Var.setGravity(17);
        mi2Var.setPadding(nm.M(24.0f), nm.M(12.0f), nm.M(24.0f), nm.M(12.0f));
        mi2Var.addView((View) imageView, nqh.t(130, 130, 1, 0, 0, 0, 16));
        mi2Var.addView(textView, nqh.o(-1, -2));
        mi2Var.addView(textView2, nqh.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return mi2Var;
    }

    public final void H1(int i) {
        nt7 nt7Var;
        int height;
        Iterator it;
        float size;
        tt7 tt7Var;
        int i2;
        tt7 tt7Var2;
        int indexOf;
        int i3;
        ut7 ut7Var;
        int i4;
        View view;
        Integer num;
        float f;
        ut7 o0 = o0(i);
        ot7 ot7Var = this.b[i];
        if (o0 != null) {
            ArrayList arrayList = o0.d;
            ArrayList arrayList2 = o0.c;
            if (!this.h) {
                nt7 nt7Var2 = ot7Var.h;
                HashMap hashMap = ot7Var.L;
                if (nt7Var2 != null && ot7Var.u) {
                    if ((!ot7Var.t || !ot7Var.y) && !ot7Var.w && !c1() && (height = (nt7Var = ot7Var.h).getHeight()) > 0) {
                        HashMap hashMap2 = new HashMap();
                        for (int i5 = 0; i5 < nt7Var.getChildCount(); i5++) {
                            View childAt = nt7Var.getChildAt(i5);
                            if (childAt instanceof xd4) {
                                xd4 xd4Var = (xd4) childAt;
                                if (xd4Var.getMessage() != null) {
                                    String M1 = M1(xd4Var.getMessage().k);
                                    hashMap2.put(M1, childAt);
                                    hashMap.put(M1, Integer.valueOf(childAt.getHeight()));
                                }
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = ot7Var.a;
                        int size2 = arrayList4.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            Object obj = arrayList4.get(i6);
                            i6++;
                            if (obj instanceof xa7) {
                                arrayList3.add(M1(((xa7) obj).k));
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
                                tt7Var = null;
                                if (arrayList2.isEmpty()) {
                                    break;
                                }
                                if (arrayList.isEmpty()) {
                                    tt7Var2 = null;
                                } else {
                                    tt7Var2 = (tt7) h50.g(i7, arrayList);
                                }
                                if (tt7Var2 == null) {
                                    indexOf = -1;
                                } else {
                                    indexOf = arrayList3.indexOf(tt7Var2.i);
                                }
                                if (tt7Var2 != null) {
                                    if (indexOf < 0) {
                                        break;
                                    }
                                    i2 = i7;
                                    i3 = o0.f;
                                } else {
                                    i2 = i7;
                                    i3 = o0.e;
                                }
                                int i10 = i3 + indexOf;
                                int size4 = (tt7Var2 != null && ot7Var.v) ? arrayList3.size() - 1 : arrayList3.size();
                                int i11 = indexOf + 1;
                                float f3 = 0.0f;
                                while (true) {
                                    ut7Var = o0;
                                    if (i11 >= size4) {
                                        break;
                                    }
                                    View view2 = (View) hashMap2.get(arrayList3.get(i11));
                                    if (view2 == null && i11 > i8) {
                                        i4 = i2;
                                    } else {
                                        i4 = 0;
                                    }
                                    if (i4 != 0 && tt7Var2 != null) {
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
                                    if (i11 >= i10 && (tt7Var2 == null || f3 >= (height << 1))) {
                                        if (view != null) {
                                            if (view.getBottom() >= height) {
                                                break;
                                            }
                                        } else if (i4 != 0) {
                                            break;
                                        }
                                    }
                                    i11++;
                                    o0 = ut7Var;
                                }
                                i11 = -1;
                                if (i11 < 0 && tt7Var2 == null && ot7Var.v) {
                                    i11 = Math.min(i10, arrayList3.size() - 1);
                                }
                                if (i11 < 0) {
                                    break;
                                }
                                tt7 tt7Var3 = (tt7) arrayList2.remove(0);
                                tt7Var3.i = (String) arrayList3.get(i11);
                                arrayList.add(tt7Var3);
                                i7 = i2;
                                i9 = i7;
                                o0 = ut7Var;
                            }
                            i2 = i7;
                            if (i9 != 0) {
                                g2(ot7Var);
                            }
                            if (!arrayList.isEmpty()) {
                                tt7Var = (tt7) h50.g(i2, arrayList);
                            }
                            tt7 tt7Var4 = tt7Var;
                            if (arrayList2.isEmpty()) {
                                if (tt7Var4 == null || (arrayList3.indexOf(tt7Var4.i) <= i8 && !ot7Var.v)) {
                                    P1(i);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final nt7 I0(Context context, int i) {
        ot7 ot7Var = this.b[i];
        nt7 nt7Var = new nt7(this, context, i, new e(this, i, ot7Var, context, (byte) 7), new tg(this, i, ot7Var, (byte) 10), new oi(this, i, (byte) 17));
        nt7Var.setClipToPadding(false);
        nt7Var.setPadding(0, R0(), 0, S0(i));
        nt7Var.l(new jt7(this, i, nt7Var, ot7Var));
        this.glassEngine.b(nt7Var);
        return nt7Var;
    }

    public final void J0(Context context, int i) {
        ot7 ot7Var = this.b[i];
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        qt7 qt7Var = new qt7(context);
        kn0 kn0Var = this.J0;
        if (kn0Var == null) {
            z65 z65Var = new z65();
            this.a = z65Var;
            z65Var.a(getThemedColor(aje.X5));
            kn0 kn0Var2 = new kn0(z65Var, z65Var, z65Var);
            this.J0 = kn0Var2;
            kn0Var = kn0Var2;
        }
        in0 c = kn0Var.c(qt7Var, new bn0(aje.X5, this.resourceProvider), false);
        c.r(nm.M(8.0f));
        c.s(nm.M(22.0f));
        qt7Var.setBackground(c);
        qt7Var.setPadding(nm.M(11.0f), nm.M(11.0f), nm.M(11.0f), nm.M(11.0f));
        cxh.b(qt7Var, 0.02f, 1.2f);
        int i2 = aje.Bi;
        int themedColor = getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(nm.M(14.0f), 0, nm.M(16.0f), 0);
        linearLayout.setDuplicateParentStateEnabled(true);
        int M = nm.M(19.0f);
        int themedColor2 = getThemedColor(aje.xi);
        int q1 = aje.q1(0.18f, getThemedColor(i2));
        linearLayout.setBackground(aje.h0(M, M, M, M, themedColor2, q1, q1));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232461);
        imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
        linearLayout.addView(imageView, nqh.r(16, 16, 16));
        TextView textView = new TextView(context);
        textView.setTextSize(14.0f);
        textView.setTypeface(nm.o());
        textView.setSingleLine(true);
        textView.setTextColor(themedColor);
        textView.setText(ki6.M0(2131747865, null));
        linearLayout.addView(textView, nqh.t(-2, -2, 16, 5, 0, 0, 0));
        qt7Var.addView(linearLayout, nqh.e(-2, -1, 17));
        qt7Var.setOnClickListener(new v0(this, i, (byte) 14));
        qt7Var.setVisibility(4);
        qt7Var.setAlpha(0.0f);
        frameLayout.addView(qt7Var, nqh.e(-2, -1, 17));
        ot7Var.k = frameLayout;
        ot7Var.l = qt7Var;
        ot7Var.m = linearLayout;
        ot7Var.n = imageView;
        ot7Var.o = textView;
        ot7Var.p = Boolean.FALSE;
    }

    public final void J1(int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.st7.J1(int):void");
    }

    public final void K0(String str) {
        int i;
        HashSet g = ju7.g(this.currentAccount);
        if (g == null) {
            g = new HashSet();
        }
        if (g.add(str)) {
            ju7.o(this.currentAccount, g);
            ju7.k(this.currentAccount, null);
        }
        v0();
        boolean[] zArr = new boolean[1];
        String G0 = yye.G0(str, zArr, null);
        if (zArr[0]) {
            i = 2131754349;
        } else {
            i = 2131754348;
        }
        u41.b0(this).K(2131624122, yye.A0(nm.X2(ki6.a0(null, null, i, G0))), ki6.M0(2131745051, null), new ss7(this, (byte) 13)).j();
    }

    public final void K1(yv1 yv1Var, int i, xa7 xa7Var) {
        xe4 M0 = M0(i, xa7Var, "open_post", null);
        ve4 ve4Var = M0.f;
        if (ve4Var != null) {
            yv1Var.Rb = new j01(ve4Var, new int[]{M0.d}, xa7Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        yv1Var.Sb = M0;
    }

    @Override
    public final void L() {
        C0();
        ms1 ms1Var = this.x;
        if (ms1Var != null) {
            A1(ms1Var.getCurrentPosition());
        }
    }

    public final String L0(int i, xa7 xa7Var) {
        String j;
        if (i == 0 && xa7Var != null && zu7.f(this.currentAccount)) {
            TLRPC.Message message = xa7Var.k;
            zu7 zu7Var = this.u0;
            if (zu7Var.k(message) != 0 && (j = zu7Var.j(xa7Var.k)) != null && !"?".equals(j) && yye.G0(j, null, null) != null) {
                return j;
            }
        }
        return null;
    }

    public final a8 L1(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, boolean z2, int i, String str, Runnable runnable) {
        a8 a8Var = new a8(0, this.resourceProvider, getParentActivity(), z, z2);
        a8Var.k(str, i, null);
        a8Var.setMinimumWidth(160);
        a8Var.setOnClickListener(new vy5(this, runnable, (byte) 15));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
        return a8Var;
    }

    public final xe4 M0(int i, xa7 xa7Var, String str, String str2) {
        long j;
        int j1;
        String str3;
        tub O0 = getMessagesController().O0(Long.valueOf(-xa7.E0(xa7Var.k)));
        long E0 = xa7.E0(xa7Var.k);
        if (O0 != null && !O0.min) {
            j = O0.access_hash;
        } else {
            j = 0;
        }
        ot7[] ot7VarArr = this.b;
        Integer num = (Integer) ot7VarArr[i].e.get(M1(xa7Var.k));
        if (num != null) {
            j1 = num.intValue();
        } else {
            j1 = xa7Var.j1();
        }
        if (i == 2) {
            str3 = "search";
        } else if (i == 1) {
            str3 = "added";
        } else {
            str3 = "feed";
        }
        return new xe4(E0, j, j1, str, str2, str3, (ve4) ot7VarArr[i].d.get(M1(xa7Var.k)), ue4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final LinearLayout N0(int i, Runnable runnable, Runnable runnable2) {
        boolean z;
        int i2;
        int i3;
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(nm.M(220.0f));
        linearLayout.setMinimumHeight(nm.M(64.0f));
        int themedColor = getThemedColor(aje.z8);
        int themedColor2 = getThemedColor(aje.y8);
        int themedColor3 = getThemedColor(aje.C5);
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
            linearLayout2.addView(imageView, nqh.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            if (z) {
                i3 = 2131747870;
            } else {
                i3 = 2131747863;
            }
            textView.setText(ki6.M0(i3, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, nqh.t(-2, -2, 1, 0, 3, 0, 0));
            float M = nm.M(i);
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
            linearLayout2.setOnClickListener(new dy2(z, runnable, runnable2, (byte) 2));
            linearLayout.addView(linearLayout2, nqh.l(1.0f, 0, -1));
        }
        return linearLayout;
    }

    public final void O0() {
        boolean z;
        if (gj7.w1(this.currentAccount).d4.getBoolean("news_pinch_done", false)) {
            return;
        }
        gj7.w1(this.currentAccount).d4.edit().putBoolean("news_pinch_done", true).apply();
        this.C0 = true;
        if (this.Y.b > 0.5f) {
            z = true;
        } else {
            z = false;
        }
        this.D0 = z;
        ot7[] ot7VarArr = this.b;
        g2(ot7VarArr[0]);
        g2(ot7VarArr[1]);
    }

    public final void O1(xe4 xe4Var) {
        this.e0.b();
        String i = ue4.i(this.currentAccount);
        if (i != null) {
            ue4.e.postRunnable(new oe4(i, xe4Var, (byte) 0));
        }
    }

    public final int P0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.st7.P0():int");
    }

    public final void P1(int i) {
        ut7 o0 = o0(i);
        if (o0 != null && !this.h) {
            int i2 = this.classGuid;
            rs7 rs7Var = new rs7(this, i, (byte) 1);
            if (!o0.g && !o0.h && o0.c.isEmpty()) {
                o0.g = true;
                ?? tLMethod = new TLMethod();
                tLMethod.for_you = o0.b;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(o0.a);
                int sendRequestTyped = connectionsManager.sendRequestTyped(tLMethod, new lc((byte) 0), new yf7(o0, rs7Var, (byte) 4));
                if (i2 != 0) {
                    connectionsManager.bindRequestToGuid(sendRequestTyped, i2);
                }
            }
        }
    }

    public final void Q0(int i, xa7 xa7Var, ArrayList arrayList) {
        String sb;
        tub O0 = getMessagesController().O0(Long.valueOf(-xa7.E0(xa7Var.k)));
        if (TextUtils.isEmpty(pe2.K(O0, false))) {
            sb = null;
        } else {
            String K = pe2.K(getMessagesController().O0(Long.valueOf(-xa7.E0(xa7Var.k))), false);
            String k = h50.k(new StringBuilder("https://"), getMessagesController().S2, "/");
            if (!TextUtils.isEmpty(K)) {
                StringBuilder p = vs8.p(k, K, "/");
                p.append(xa7Var.j1());
                sb = p.toString();
            } else {
                StringBuilder l = h50.l(k, "c/");
                l.append(-xa7.E0(xa7Var.k));
                l.append("/");
                l.append(xa7Var.j1());
                sb = l.toString();
            }
        }
        rma rmaVar = new rma(getParentActivity(), arrayList, null, pe2.V(O0), sb, false, this.resourceProvider);
        rmaVar.m2 = new wq(this, i, xa7Var, (byte) 11);
        showDialog(rmaVar);
    }

    public final void Q1(int i) {
        TLRPC.Message message;
        if (i != 0 && i != 1) {
            return;
        }
        ot7 ot7Var = this.b[i];
        xl7 messagesStorage = getMessagesStorage();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = ot7Var.a;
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
                ArrayList arrayList3 = (ArrayList) ot7Var.c.get(xa7Var);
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
        l0c l0cVar = ot7Var.I;
        l0c l0cVar2 = ot7Var.J;
        messagesStorage.getClass();
        messagesStorage.a.b(new qd7(messagesStorage, i, new ArrayList(arrayList), l0cVar, l0cVar2, (byte) 23));
    }

    public final int R0() {
        int i;
        mta mtaVar = this.simpleActionBar;
        if (mtaVar == null) {
            return a.getCurrentActionBarHeight();
        }
        if (mtaVar.getOccupyStatusBar()) {
            i = nm.m;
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
        nt7 nt7Var = this.b[0].h;
        String str = null;
        if (nt7Var != null && nt7Var.canScrollVertically(-1)) {
            int i2 = Integer.MAX_VALUE;
            String str2 = null;
            int i3 = 0;
            while (i < nt7Var.getChildCount()) {
                View childAt = nt7Var.getChildAt(i);
                if (childAt instanceof xd4) {
                    xd4 xd4Var = (xd4) childAt;
                    if (xd4Var.getMessage() != null && (U = RecyclerView.U(childAt)) >= 0 && U < i2 && childAt.getBottom() > nt7Var.getPaddingTop()) {
                        str2 = M1(xd4Var.getMessage().k);
                        i3 = childAt.getTop() - nt7Var.getPaddingTop();
                        i2 = U;
                    }
                }
                i++;
            }
            i = i3;
            str = str2;
        }
        gj7.w1(this.currentAccount).d4.edit().putLong("news_for_you_viewed", this.i0).putString("news_for_you_post", str).putInt("news_for_you_offset", i).apply();
    }

    public final int S0(int i) {
        int i2;
        int i3 = this.K;
        if (P0() != 0) {
            i2 = 60;
        } else {
            i2 = 0;
        }
        int M = nm.M(i2 + 72) + i3;
        if (i == 2) {
            return Math.max(M, this.S);
        }
        return M;
    }

    public final void S1(int i) {
        ot7 ot7Var;
        nt7 nt7Var;
        if (i >= 0) {
            ot7[] ot7VarArr = this.b;
            if (i < ot7VarArr.length && (nt7Var = (ot7Var = ot7VarArr[i]).h) != null) {
                if (nt7Var.i3.K0() < 2) {
                    ot7Var.h.E0(0);
                    return;
                }
                this.b0[i] = null;
                m27 m27Var = ot7Var.i;
                if (m27Var == null) {
                    nt7 nt7Var2 = ot7Var.h;
                    m27Var = new m27(nt7Var2, nt7Var2.i3);
                    ot7Var.i = m27Var;
                    m27Var.h = new ps7(this);
                    m27Var.i = new xz3(this, (byte) 2);
                }
                m27Var.e(1);
                ot7Var.i.d(0, 0, false, false);
            }
        }
    }

    public final float T0(int i) {
        float U1 = U1(i);
        int R0 = R0() - nm.M(9.0f);
        return Math.max(R0(), ((nm.M(48.0f) + R0) - nm.M(4.0f)) - U1);
    }

    public final void T1(String str) {
        boolean z;
        if (!str.equals(this.U)) {
            this.U = str;
            ot7[] ot7VarArr = this.b;
            ot7 ot7Var = ot7VarArr[2];
            ss7 ss7Var = this.V;
            if (ss7Var != null) {
                nm.r(ss7Var);
            }
            this.V = null;
            ot7Var.a.clear();
            ot7Var.b.clear();
            ot7Var.c.clear();
            ot7Var.d.clear();
            z0(2);
            ot7Var.e.clear();
            ot7Var.q = null;
            ot7Var.u = false;
            ot7Var.w = false;
            ot7Var.v = false;
            ot7Var.x = false;
            g2(ot7Var);
            if (this.Q && !TextUtils.isEmpty(this.U)) {
                z = true;
            } else {
                z = false;
            }
            if (this.R != z) {
                this.R = z;
                nt7 nt7Var = ot7VarArr[2].h;
                r0(this.x, !z);
                r0(nt7Var, z);
                if (z) {
                    nt7Var.B0(0);
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
                duration.addUpdateListener(new vs7(this, (byte) 1));
                duration.start();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            ss7 ss7Var2 = new ss7(this, (byte) 1);
            this.V = ss7Var2;
            nm.i3(ss7Var2, 500L);
        }
    }

    public final int U0() {
        int i;
        mta mtaVar = this.simpleActionBar;
        if (mtaVar != null && mtaVar.getOccupyStatusBar()) {
            i = nm.m;
        } else {
            i = 0;
        }
        return ((a.getCurrentActionBarHeight() - nm.M(48.0f)) / 2) + i;
    }

    public final float U1(int i) {
        nt7 nt7Var;
        View m;
        int M = nm.M(48.0f);
        if (i < 0 || i >= 2 || (nt7Var = this.b[i].h) == null || nt7Var.getChildCount() == 0) {
            return 0.0f;
        }
        if (nt7Var.i3.K0() > 0 || (m = nt7Var.i3.m(0)) == null || (nt7Var.Z1 && m.getTranslationY() == 0.0f)) {
            return M;
        }
        return Math.max(0.0f, Math.min(M, nt7Var.getPaddingTop() - m.getY()));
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

    public final void V1(int i, xa7 xa7Var, boolean z) {
        if (z) {
            O1(M0(i, xa7Var, "feed.likePost", null));
            du2.v(null, 2131747869, u41.b0(this), 2131624127, 36);
            return;
        }
        yj7 yj7Var = new yj7(new WeakReference(this), new int[]{2}, (byte) 22);
        this.e0.b();
        int i2 = this.currentAccount;
        xe4 M0 = M0(i, xa7Var, "feed.dislikePost", null);
        String i3 = ue4.i(i2);
        if (i3 != null) {
            ue4.e.postRunnable(new u03(M0, yj7Var, i3));
        }
        ju7.m(this.currentAccount, -xa7.E0(xa7Var.k), new aa5(this, yj7Var, (byte) 15), true);
        ot7 ot7Var = this.b[i];
        if (ot7Var.a.remove(xa7Var)) {
            ot7Var.c.remove(xa7Var);
            g2(ot7Var);
        }
        du2.v(null, 2131747862, u41.b0(this), 2131624126, 36);
    }

    @Override
    public final void W() {
        int i = this.T;
        if (this.S == i) {
            return;
        }
        this.S = i;
        h2(false);
    }

    public final void W1(boolean z, boolean z2) {
        ot7[] ot7VarArr;
        float f;
        if (this.X != z) {
            this.X = z;
            Arrays.fill(this.H0, -1);
            i2(true);
            gj7.g1().edit().putBoolean("news_expanded", z).apply();
            V0();
            int i = 0;
            while (true) {
                ot7VarArr = this.b;
                if (i >= ot7VarArr.length) {
                    break;
                }
                kt7[] kt7VarArr = this.b0;
                if (!z2) {
                    kt7VarArr[i] = A0(i);
                } else {
                    kt7 kt7Var = kt7VarArr[i];
                    if (kt7Var != null) {
                        kt7Var.d = false;
                    }
                }
                i++;
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            for (pt7 pt7Var : this.Z.values()) {
                pt7Var.a(f);
            }
            this.Y.a(f);
            if (!gj7.w1(this.currentAccount).d4.getBoolean("news_pinch_done", false) && !this.C0) {
                for (int i2 = 0; i2 < 2; i2++) {
                    g2(ot7VarArr[i2]);
                }
            }
        }
    }

    public final void X1(boolean z) {
        if (getParentLayout() != null) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof dq6) {
                    ((dq6) eVar).I.a(z, true);
                }
            }
        }
    }

    @Override
    public final View Y() {
        return this.fragmentView;
    }

    public final nn0 Y0(boolean z) {
        float f;
        float f2;
        nn0 nn0Var = new nn0(this.resourceProvider);
        nn0Var.e = new yl7((byte) 5);
        nn0Var.f(285212672, 117440511);
        nn0Var.e(536870912, 301989887);
        nn0Var.d(536870912, 83886079);
        if (z) {
            f = 1.75f;
        } else {
            f = 2.667f;
        }
        float O = nm.O(f);
        if (z) {
            f2 = 0.6f;
        } else {
            f2 = 0.85f;
        }
        float O2 = nm.O(f2);
        nn0Var.n = O;
        nn0Var.r = O2;
        float O3 = nm.O(0.4f);
        float O4 = nm.O(0.4f);
        nn0Var.f = O3;
        nn0Var.h = O4;
        return nn0Var;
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
        ofFloat.addUpdateListener(new vs7(this, (byte) 0));
        this.J.setDuration(350L);
        this.J.setInterpolator(h63.h);
        this.J.start();
        j2(0, true);
        j2(1, true);
        h2(true);
    }

    public final void Z1(gd4 gd4Var) {
        int i;
        boolean z;
        final tt7 ad = gd4Var.getAd();
        if (ad != null) {
            bpc bpcVar = ad.b;
            String str = ad.f;
            if (this.fragmentView != null) {
                final g16 L = g16.L(this, gd4Var);
                g16 M = L.M();
                a8 a8Var = null;
                M.b(2131232072, ki6.M0(2131753710, null), new dp1(L, (byte) 0), false);
                M.k();
                if (!TextUtils.isEmpty(str)) {
                    String str2 = "";
                    if (str != null) {
                        try {
                            Uri parse = Uri.parse(str);
                            if (parse.getHost() != null) {
                                str = e21.x(parse, null, null, e21.a(parse.getHost()), null);
                            }
                        } catch (Exception unused) {
                        }
                        str2 = str.replaceFirst("(?i)^https?://", "");
                    }
                    M.b(2131232219, str2, new Runnable(this) {
                        public final st7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            tt7 tt7Var = ad;
                            g16 g16Var = L;
                            st7 st7Var = this.b;
                            switch (b) {
                                case 0:
                                    g16Var.v();
                                    st7Var.F1(tt7Var);
                                    return;
                                default:
                                    st7Var.s1(g16Var, tt7Var);
                                    return;
                            }
                        }
                    }, false);
                    View C = M.C();
                    if (C instanceof a8) {
                        a8 a8Var2 = (a8) C;
                        a8Var2.setMultiline(false);
                        mn textView = a8Var2.getTextView();
                        textView.setMaxWidth(nm.M(260.0f));
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                    }
                    if (C != null) {
                        C.setOnLongClickListener(new u0(this, ad, (byte) 5));
                    }
                }
                String str3 = ad.g;
                if (str3 != null) {
                    M.b(2131232103, str3, new bt7(this, ad, (byte) 0), false);
                }
                String str4 = ad.h;
                if (str4 != null) {
                    M.b(2131232200, str4, new bt7(this, ad, (byte) 1), false);
                }
                L.b(2131232103, ki6.M0(2131744701, null), new d30(L, M, (byte) 6), false);
                L.k();
                L.b(2131232118, ki6.M0(2131751690, null), new bt7(this, ad, (byte) 2), false);
                L.b(2131232200, ki6.M0(2131754939, null), new ss7(this, (byte) 5), false);
                if (bpcVar.can_report) {
                    L.b(2131232083, ki6.M0(2131745792, null), new Runnable(this) {
                        public final st7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            tt7 tt7Var = ad;
                            g16 g16Var = L;
                            st7 st7Var = this.b;
                            switch (b) {
                                case 0:
                                    g16Var.v();
                                    st7Var.F1(tt7Var);
                                    return;
                                default:
                                    st7Var.s1(g16Var, tt7Var);
                                    return;
                            }
                        }
                    }, false);
                }
                LinearLayout linearLayout = M.I;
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
                        a8Var.n(12, true, z);
                    }
                    if (a8Var3 != null && a8Var3 != a8Var) {
                        a8Var3.n(12, false, true);
                    }
                }
                int M2 = nm.M(48.0f);
                if (bpcVar.can_report) {
                    i = 4;
                } else {
                    i = 3;
                }
                int M3 = nm.M(16.0f) + nm.M(8.0f) + (M2 * i);
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                int R0 = R0() + iArr[1];
                int M4 = nm.M(72.0f) + ((this.fragmentView.getRootView().getHeight() - iArr[1]) - this.fragmentView.getHeight()) + this.K;
                int width = gd4Var.getWidth();
                float f = width;
                float z2 = ss6.z((((this.fragmentView.getRootView().getHeight() - R0) - M4) - M3) - nm.M(16.0f), gd4Var.getHeight(), (width - nm.M(16.0f)) / f, 0.3f);
                float M5 = nm.M(22.0f) / z2;
                V0();
                L.Z(new lt7(M5, z2, getThemedColor(aje.X5)));
                L.y = true;
                L.z = true;
                L.D = 0.5f;
                L.l = (int) M5;
                L.k = 0;
                L.u = true;
                L.v = true;
                L.S = true;
                L.b0 = z2;
                L.a0 = true;
                L.W = R0;
                L.X = M4;
                L.o0 = true;
                L.g0 = true;
                L.T = (byte) 3;
                L.d0(((1.0f - z2) * f) / 2.0f, 0.0f);
                L.c0();
            }
        }
    }

    public final void a1() {
        ub ubVar = this.I0;
        if (ubVar != null && ubVar.getVisibility() == 0) {
            this.I0.setVisibility(8);
            this.I0.setBackground(null);
            X1(true);
        }
    }

    public final void a2() {
        mta mtaVar;
        View backButton;
        int i;
        nt7 nt7Var;
        if (!this.h && (this.fragmentView instanceof FrameLayout) && (mtaVar = this.simpleActionBar) != null && (backButton = mtaVar.getBackButton()) != null && backButton.getVisibility() == 0 && backButton.isAttachedToWindow()) {
            ym5 ym5Var = this.F0;
            if (ym5Var != null) {
                ym5Var.f(true);
            }
            ym5 ym5Var2 = new ym5(getParentActivity(), 1);
            ym5Var2.r(true);
            ym5Var2.d = 3500L;
            ym5Var2.a0 = true;
            ym5Var2.e = true;
            ym5Var2.s(12.0f);
            ym5Var2.o(11.0f, 7.15f, 11.0f, 6.85f);
            ym5Var2.x(14.0f);
            ym5Var2.j1 = nm.O(16.0f);
            ym5Var2.H = nm.O(7.0f);
            ym5Var2.I = nm.O(6.0f);
            ym5Var2.k1 = nm.O(2.5f);
            ym5Var2.l1 = nm.O(4.0f);
            this.F0 = ym5Var2;
            ym5Var2.setPadding(Math.round(this.simpleActionBar.getLeft() + backButton.getLeft()), 0, nm.M(8.0f), 0);
            ms1 ms1Var = this.x;
            if (ms1Var != null) {
                i = ms1Var.getCurrentPosition();
            } else {
                i = 0;
            }
            ot7 ot7Var = this.b[i];
            if (Build.VERSION.SDK_INT >= 31 && (nt7Var = ot7Var.h) != null) {
                ym5Var2.Y0 = nt7Var;
                ym5Var2.invalidate();
            } else {
                ym5Var2.l(getBaseSimpleGlass().c, null);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131747847, null));
            spannableStringBuilder.setSpan(new a3f(nm.o()), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append('\n').append((CharSequence) ki6.M0(2131747846, null));
            ym5Var2.v(spannableStringBuilder);
            ym5Var2.u0 = new yj7(this, ym5Var2, (byte) 20);
            ((FrameLayout) this.fragmentView).addView(ym5Var2, nqh.e(-1, 150, 55));
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            backButton.getLocationInWindow(iArr);
            this.fragmentView.getLocationInWindow(iArr2);
            float scaleX = ((backButton.getScaleX() * backButton.getWidth()) / 2.0f) + (iArr[0] - iArr2[0]);
            float height = backButton.getHeight() + (iArr[1] - iArr2[1]);
            ym5Var2.q(0.0f, scaleX - ym5Var2.getPaddingLeft());
            ym5Var2.setTranslationY((height - nm.O(1.67f)) + nm.M(4.0f));
            ym5Var2.y();
        }
    }

    public final boolean b1(int i) {
        if (i != 2 || !TextUtils.isEmpty(this.U)) {
            ot7 ot7Var = this.b[i];
            if ((i == 2 || ot7Var.E) && ot7Var.a.isEmpty()) {
                if (i == 2 || !ot7Var.y) {
                    if (ot7Var.t || !ot7Var.u) {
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
        if (!gj7.w1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false) && ju7.b(this.currentAccount) > 0) {
            return 1;
        }
        if (gj7.w1(this.currentAccount).d4.getBoolean("news_src_folders_answered", false) || ju7.d(this.currentAccount).isEmpty()) {
            return 0;
        }
        return 2;
    }

    public final boolean c1() {
        if (!this.Y.b()) {
            for (pt7 pt7Var : this.Z.values()) {
                if (pt7Var.b()) {
                    return true;
                }
            }
            for (pt7 pt7Var2 : this.a0.values()) {
                if (pt7Var2.b()) {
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
            if (obj instanceof xa7) {
                long E0 = xa7.E0(((xa7) obj).k);
                if (hashSet2.add(Long.valueOf(E0)) && ju7.h(this.currentAccount, E0)) {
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new fz5(this, (byte) 11));
        sta E = this.simpleActionBar.E();
        this.W = E;
        if (this.X) {
            i = 2131232465;
        } else {
            i = 2131232467;
        }
        this.P = E.a(1, i);
        i2(false);
        this.simpleActionBar.setBackButtonImage(2131232466);
        this.simpleActionBar.setBackButtonContentDescription(ki6.M0(2131747857, null));
        FrameLayout sx5Var = new sx5((byte) 8, context, this);
        ps7 ps7Var = new ps7(this);
        WeakHashMap weakHashMap = fef.a;
        xdf.i(sx5Var, ps7Var);
        int i2 = aje.X5;
        cke.h(i2, getResourceProvider(), sx5Var);
        this.fragmentView = sx5Var;
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.j1.d.add(this);
        }
        ms1 ms1Var = new ms1((byte) 5, context, this);
        this.x = ms1Var;
        ms1Var.setAllowDisallowInterceptTouch(false);
        this.x.setAdapter(new ap0((byte) 4, context, this));
        sx5Var.addView(this.x, nqh.e(-1, -1, 119));
        ot7[] ot7VarArr = this.b;
        ot7VarArr[2].h = I0(context, 2);
        ot7VarArr[2].h.setAlpha(0.0f);
        ot7VarArr[2].h.setVisibility(8);
        sx5Var.addView(ot7VarArr[2].h, nqh.c(-1.0f, -1));
        di0 baseSimpleGlass = getBaseSimpleGlass();
        ms1 ms1Var2 = this.x;
        mta mtaVar = this.simpleActionBar;
        wie wieVar = this.resourceProvider;
        baseSimpleGlass.n = sx5Var;
        baseSimpleGlass.o = ms1Var2;
        baseSimpleGlass.a.c(ms1Var2);
        baseSimpleGlass.l(sx5Var, mtaVar, wieVar);
        this.simpleActionBar.setButtonsGlassColorProvider(Y0(false));
        getBaseSimpleGlass().p = new ci0(this, sx5Var, (byte) 7);
        getBaseSimpleGlass().o = null;
        it7 it7Var = new it7(this, context);
        this.O = it7Var;
        it7Var.setImportantForAccessibility(2);
        sx5Var.addView(this.O, sx5Var.indexOfChild(this.simpleActionBar), nqh.e(-1, 0, 48));
        mm3 mm3Var = new mm3(context, this.resourceProvider, (byte) 1);
        mm3Var.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        mm3Var.setPivotX(0.0f);
        mm3Var.setPivotY(0.0f);
        String M0 = ki6.M0(2131745398, null);
        l7 l7Var = mm3Var.r;
        l7Var.setHint(M0);
        l7Var.setContentDescription(ki6.M0(2131745398, null));
        in0 c = getBaseSimpleGlass().c.c(mm3Var, null, false);
        c.q(Y0(false));
        mm3Var.setupBlurredBackground(c);
        mm3Var.setBlurredBackgroundVisibility(0.0f);
        l7Var.setOnFocusChangeListener(new lu0(this, (byte) 15));
        mm3Var.setCloseButtonOnClickListener(new ss7(this, (byte) 0));
        mm3Var.setCloseButtonHideDuration(80L);
        l7Var.addTextChangedListener(new h25(this, (byte) 11));
        this.H = mm3Var;
        sx5Var.addView(mm3Var, sx5Var.indexOfChild(this.O), nqh.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        ?? bl4Var = new bl4(context, this.resourceProvider);
        in0 c2 = getBaseSimpleGlass().c.c(bl4Var, null, false);
        c2.q(Y0(true));
        c2.s(nm.M(18.0f));
        c2.r(nm.M(6.666f));
        bl4Var.setBlurredBackground(c2);
        bl4Var.setPadding(0, nm.M(7.0f), 0, nm.M(7.0f));
        bl4Var.setDelegate(new ae3(this, (byte) 27));
        bl4Var.a(0, 0, ki6.M0(2131747872, null));
        bl4Var.a(1, 1, ki6.M0(2131754355, null));
        bl4Var.J.setItemAnimator(null);
        bl4Var.M.f();
        bl4Var.j(1.0f, 0);
        this.y = bl4Var;
        this.simpleActionBar.addView((View) bl4Var, nqh.e(-2, -2, 1));
        kn0 kn0Var = this.J0;
        if (kn0Var == null) {
            z65 z65Var = new z65();
            this.a = z65Var;
            z65Var.a(getThemedColor(i2));
            kn0 kn0Var2 = new kn0(z65Var, z65Var, z65Var);
            this.J0 = kn0Var2;
            kn0Var = kn0Var2;
        }
        am8 am8Var = new am8(context);
        this.L = am8Var;
        in0 c3 = kn0Var.c(am8Var, new bn0(i2, this.resourceProvider), false);
        c3.r(nm.M(8.0f));
        c3.s(nm.M(22.0f));
        this.L.setBackground(c3);
        cxh.b(this.L, 0.02f, 1.2f);
        v61 v61Var = new v61(this.resourceProvider, context, true);
        this.M = v61Var;
        v61Var.setUseWrapContent(true);
        this.M.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        this.M.setRoundRadius(19);
        this.M.i(ki6.M0(2131747858, null), false, true);
        this.M.setShowZero(true);
        this.M.setStateListAnimator(null);
        this.L.addView(this.M, nqh.e(-2, -1, 17));
        this.L.setOnClickListener(new qs7(this, (byte) 0));
        sx5Var.addView(this.L, nqh.e(-2, 60, 81));
        this.N = null;
        h2(false);
        x1();
        setBulletinDelegate(new tz(this, (byte) 15));
        int currentPosition = this.x.getCurrentPosition();
        int i3 = this.k0;
        if (currentPosition != i3) {
            this.l0 = true;
            this.x.setPosition(i3);
            this.l0 = false;
        }
        return sx5Var;
    }

    public final void d2(int i) {
        nt7 nt7Var;
        if (!this.h && !this.Q && i == 1) {
            ms1 ms1Var = this.x;
            if (ms1Var == null || ms1Var.getCurrentPosition() == i) {
                ot7 ot7Var = this.b[i];
                HashSet hashSet = ot7Var.f;
                if (!hashSet.isEmpty() && (nt7Var = ot7Var.h) != null && nt7Var.getChildCount() != 0) {
                    nt7 nt7Var2 = ot7Var.h;
                    int round = Math.round(T0(i));
                    int height = nt7Var2.getHeight() - nt7Var2.getPaddingBottom();
                    View m = nt7Var2.i3.m(0);
                    if (m == null || m.getTop() < round - nm.M(1.0f)) {
                        int i2 = -1;
                        if (nt7Var2.canScrollVertically(-1)) {
                            for (int i3 = 0; i3 < nt7Var2.getChildCount(); i3++) {
                                View childAt = nt7Var2.getChildAt(i3);
                                int U = RecyclerView.U(childAt);
                                if (U >= 0 && childAt.getTop() >= round - nm.M(1.0f) && childAt.getBottom() <= nm.M(1.0f) + height && (i2 < 0 || U < i2)) {
                                    i2 = U;
                                }
                            }
                            if (i2 >= 0) {
                                HashSet hashSet2 = new HashSet();
                                for (int i4 = 0; i4 < i2; i4++) {
                                    d3f G = nt7Var2.j3.G(i4);
                                    if (G != null) {
                                        Object obj = G.H;
                                        if (obj instanceof xa7) {
                                            String M1 = M1(((xa7) obj).k);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.st7.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final boolean e0(MotionEvent motionEvent, boolean z) {
        int[] iArr;
        if (!f1(z)) {
            ot7[] ot7VarArr = this.b;
            int length = ot7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    nt7 nt7Var = ot7VarArr[i].h;
                    if (vs8.B(nt7Var) && nt7Var.x3) {
                        break;
                    }
                    i++;
                } else if (motionEvent.getPointerCount() <= 1) {
                    if (!this.R) {
                        ms1 ms1Var = this.x;
                        if (ms1Var != null && !ms1Var.s()) {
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

    public final boolean e1(int i, xa7 xa7Var) {
        float f;
        pt7 pt7Var = (pt7) this.Z.get(I1(i, xa7Var));
        if (pt7Var != null) {
            f = pt7Var.b;
        } else {
            f = this.Y.b;
        }
        if (f > 0.5f) {
            return true;
        }
        return false;
    }

    public final void e2(int i) {
        ot7 ot7Var;
        nt7 nt7Var;
        zu7 zu7Var;
        if (i == 0 && zu7.f(this.currentAccount) && (nt7Var = (ot7Var = this.b[i]).h) != null && nt7Var.j3 != null) {
            int K02 = nt7Var.i3.K0();
            int M0 = ot7Var.h.i3.M0();
            if (K02 >= 0) {
                int size = ot7Var.h.j3.H.size();
                while (true) {
                    zu7Var = this.u0;
                    if (K02 > M0 || K02 >= size) {
                        break;
                    }
                    d3f G = ot7Var.h.j3.G(K02);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof xa7) {
                            TLRPC.Message message = ((xa7) obj).k;
                            int i2 = zu7Var.a;
                            if (zu7.d(message) && zu7.f(i2) && !zu7Var.l) {
                                xu7.b(i2).c(new tu7(zu7Var, message, (byte) 1));
                            }
                        }
                    }
                    K02++;
                }
                int i3 = 0;
                for (int i4 = M0 + 1; i4 < size && i3 < 12; i4++) {
                    d3f G2 = ot7Var.h.j3.G(i4);
                    if (G2 != null) {
                        Object obj2 = G2.H;
                        if (obj2 instanceof xa7) {
                            TLRPC.Message message2 = ((xa7) obj2).k;
                            int i5 = zu7Var.a;
                            if (zu7.d(message2) && zu7.f(i5) && !zu7Var.l) {
                                String g = zu7.g(message2);
                                if (!zu7Var.c.containsKey(g) && !zu7Var.d.containsKey(g)) {
                                    xu7.b(i5).c(new tu7(zu7Var, message2, (byte) 0));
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
        nt7 nt7Var;
        ot7 ot7Var;
        if (ki6.a0 == z) {
            boolean z2 = this.R;
            ot7[] ot7VarArr = this.b;
            if (z2) {
                ot7Var = ot7VarArr[2];
            } else {
                ms1 ms1Var = this.x;
                if (ms1Var != null) {
                    ot7Var = ot7VarArr[ms1Var.getCurrentPosition()];
                } else {
                    nt7Var = null;
                    if (!vs8.B(nt7Var) && nt7Var.r3) {
                        return true;
                    }
                }
            }
            nt7Var = ot7Var.h;
            return !vs8.B(nt7Var) ? false : false;
        }
        return false;
    }

    public final void g1(nt7 nt7Var) {
        this.s0 = null;
        if (this.b[1].h != nt7Var) {
            return;
        }
        nt7Var.j3.O(false);
        nt7Var.B0(0);
        nt7Var.setTranslationY(nm.M(12.0f));
        nt7Var.animate().alpha(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(h63.h).withEndAction(null).start();
        this.glassEngine.g();
    }

    public final void g2(ot7 ot7Var) {
        nt7 nt7Var = ot7Var.h;
        if (nt7Var != null) {
            nt7Var.j3.O(true);
        }
        if (ot7Var.h != null && zu7.f(this.currentAccount)) {
            int i = 0;
            while (true) {
                ot7[] ot7VarArr = this.b;
                if (i < ot7VarArr.length) {
                    if (ot7VarArr[i] == ot7Var) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                ot7Var.h.post(new rs7(this, i, (byte) 0));
            }
        }
    }

    public final void h1(int r28, defpackage.ot7 r29, android.content.Context r30, java.util.ArrayList r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.st7.h1(int, ot7, android.content.Context, java.util.ArrayList):void");
    }

    public final void h2(boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.st7.h2(boolean):void");
    }

    public final void i1(int r29, defpackage.ot7 r30, defpackage.d3f r31, android.view.View r32, java.lang.Float r33, java.lang.Float r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.st7.i1(int, ot7, d3f, android.view.View, java.lang.Float, java.lang.Float):void");
    }

    public final void i2(boolean z) {
        int i;
        pa9 pa9Var;
        tta ttaVar = this.P;
        if (ttaVar != null) {
            if (this.X) {
                i = 2131747876;
            } else {
                i = 2131747873;
            }
            ttaVar.setContentDescription(ki6.M0(i, null));
            sa9 iconView = this.P.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.z0 == null) {
                pa9 pa9Var2 = new pa9(2131624108, nm.M(24.0f), nm.M(24.0f));
                pa9Var2.N(iconView);
                pa9Var2.F(true);
                pa9Var2.h = true;
                pa9Var2.G(0);
                this.z0 = pa9Var2;
                pa9 pa9Var3 = new pa9(2131624105, nm.M(24.0f), nm.M(24.0f));
                pa9Var3.N(iconView);
                pa9Var3.F(true);
                pa9Var3.h = true;
                pa9Var3.G(0);
                this.A0 = pa9Var3;
            }
            if (this.X) {
                pa9Var = this.A0;
            } else {
                pa9Var = this.z0;
            }
            if (z && (Build.VERSION.SDK_INT < 26 || ValueAnimator.areAnimatorsEnabled())) {
                this.z0.I(0);
                this.A0.I(0);
                iconView.setImageDrawable(pa9Var);
                pa9Var.start();
                return;
            }
            pa9Var.stop();
            pa9Var.J(pa9Var.e[0] - 1, false, false);
            iconView.setImageDrawable(pa9Var);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final Boolean j1(final int i, d3f d3fVar, View view) {
        boolean z;
        final xa7 xa7Var;
        g16 g16Var;
        final int i2;
        int width;
        Bundle bundle;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        int i3;
        boolean z2;
        st7 st7Var = this;
        if (view instanceof gd4) {
            st7Var.Z1((gd4) view);
            return Boolean.TRUE;
        }
        Object obj = d3fVar.H;
        if ((obj instanceof xa7) && (view instanceof xd4)) {
            xd4 xd4Var = (xd4) view;
            final xa7 xa7Var2 = (xa7) obj;
            ArrayList arrayList = (ArrayList) d3fVar.I;
            pt7 pt7Var = (pt7) st7Var.Z.get(I1(i, xa7Var2));
            if (pt7Var == null) {
                pt7Var = st7Var.Y;
            }
            if (!pt7Var.b() && st7Var.fragmentView != null) {
                if (i != 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (arrayList == null || arrayList.isEmpty()) {
                    arrayList = new ArrayList(Collections.singletonList(xa7Var2));
                }
                final ArrayList arrayList2 = arrayList;
                int i4 = 2131751280;
                if (!st7Var.e1(i, xa7Var2)) {
                    if (st7Var.getParentActivity() != null) {
                        Point point = nm.q;
                        if (point.x <= point.y) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", -xa7.E0(xa7Var2.k));
                            bundle2.putInt("message_id", xa7Var2.j1());
                            if (st7Var.getMessagesController().C(bundle2, st7Var, null, null)) {
                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232598, 2, st7Var.resourceProvider, st7Var.getParentActivity());
                                if (z) {
                                    actionBarPopupWindow$ActionBarPopupWindowLayout2.a(st7Var.N0(12, new Runnable(st7Var) {
                                        public final st7 b;

                                        {
                                            this.b = st7Var;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            xa7 xa7Var3 = xa7Var2;
                                            int i5 = i;
                                            st7 st7Var2 = this.b;
                                            switch (b) {
                                                case 0:
                                                    st7Var2.finishPreviewFragment();
                                                    st7Var2.V1(i5, xa7Var3, true);
                                                    return;
                                                default:
                                                    st7Var2.finishPreviewFragment();
                                                    st7Var2.V1(i5, xa7Var3, false);
                                                    return;
                                            }
                                        }
                                    }, new Runnable(st7Var) {
                                        public final st7 b;

                                        {
                                            this.b = st7Var;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            xa7 xa7Var3 = xa7Var2;
                                            int i5 = i;
                                            st7 st7Var2 = this.b;
                                            switch (b) {
                                                case 0:
                                                    st7Var2.finishPreviewFragment();
                                                    st7Var2.V1(i5, xa7Var3, true);
                                                    return;
                                                default:
                                                    st7Var2.finishPreviewFragment();
                                                    st7Var2.V1(i5, xa7Var3, false);
                                                    return;
                                            }
                                        }
                                    }), nqh.o(-1, 64));
                                    actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new j8(st7Var.getParentActivity(), st7Var.resourceProvider), nqh.o(-1, 8));
                                }
                                final String L0 = st7Var.L0(i, xa7Var2);
                                if (L0 != null) {
                                    boolean z3 = !z;
                                    boolean[] zArr = new boolean[1];
                                    String G0 = yye.G0(L0, zArr, null);
                                    if (!zArr[0]) {
                                        i4 = 2131751279;
                                    }
                                    i3 = 2131745015;
                                    bundle = bundle2;
                                    actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                    L1(actionBarPopupWindow$ActionBarPopupWindowLayout2, z3, false, 2131232083, ki6.a0(null, null, i4, G0), new Runnable(st7Var) {
                                        public final st7 b;

                                        {
                                            this.b = st7Var;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            String str = L0;
                                            st7 st7Var2 = this.b;
                                            switch (b) {
                                                case 0:
                                                    st7Var2.K0(str);
                                                    return;
                                                default:
                                                    st7Var2.K0(str);
                                                    return;
                                            }
                                        }
                                    }).setMultiline(false);
                                } else {
                                    bundle = bundle2;
                                    actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                    i3 = 2131745015;
                                }
                                if (!z && L0 == null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                                L1(actionBarPopupWindow$ActionBarPopupWindowLayout3, z2, true, 2131232378, ki6.M0(i3, null), new Runnable(this) {
                                    public final st7 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void run() {
                                        switch (r5) {
                                            case 0:
                                                this.b.Q0(i, xa7Var2, arrayList2);
                                                return;
                                            default:
                                                this.b.Q0(i, xa7Var2, arrayList2);
                                                return;
                                        }
                                    }
                                });
                                V0();
                                View view2 = this.fragmentView;
                                if (view2 != null && view2.getWidth() != 0) {
                                    if (this.I0 == null) {
                                        ub ubVar = new ub((byte) 23, getParentActivity(), this);
                                        this.I0 = ubVar;
                                        ubVar.setForeground(new ColorDrawable(ro2.p(getThemedColor(aje.X5), 100)));
                                        this.I0.setImportantForAccessibility(2);
                                        this.I0.setOnClickListener(new qs7(this, (byte) 1));
                                        ((FrameLayout) this.fragmentView).addView(this.I0, nqh.c(-1.0f, -1));
                                    }
                                    int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
                                    int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
                                    Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                                    createBitmap.eraseColor(getThemedColor(aje.X5));
                                    Canvas canvas = new Canvas(createBitmap);
                                    canvas.scale(0.11111111f, 0.11111111f);
                                    this.I0.setVisibility(8);
                                    this.fragmentView.draw(canvas);
                                    Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / 180));
                                    this.I0.setBackground(new BitmapDrawable(getParentActivity().getResources(), createBitmap));
                                    this.I0.setAlpha(0.0f);
                                    this.I0.setVisibility(0);
                                    this.I0.bringToFront();
                                    X1(false);
                                }
                                B0(i, xa7Var2);
                                yv1 yv1Var = new yv1(bundle);
                                if (presentFragmentAsPreviewWithMenu(yv1Var, actionBarPopupWindow$ActionBarPopupWindowLayout3)) {
                                    yv1Var.sa = true;
                                } else {
                                    a1();
                                }
                            }
                        }
                    }
                } else {
                    final g16 K = g16.K(st7Var, xd4Var);
                    if (z) {
                        Runnable runnable = new Runnable(st7Var) {
                            public final st7 b;

                            {
                                this.b = st7Var;
                            }

                            @Override
                            public final void run() {
                                byte b = r5;
                                xa7 xa7Var3 = xa7Var2;
                                int i5 = i;
                                g16 g16Var2 = K;
                                st7 st7Var2 = this.b;
                                st7Var2.getClass();
                                switch (b) {
                                    case 0:
                                        g16Var2.v();
                                        st7Var2.V1(i5, xa7Var3, true);
                                        return;
                                    default:
                                        g16Var2.B = true;
                                        g16Var2.v();
                                        st7Var2.V1(i5, xa7Var3, false);
                                        return;
                                }
                            }
                        };
                        st7Var = this;
                        Runnable runnable2 = new Runnable(st7Var) {
                            public final st7 b;

                            {
                                this.b = st7Var;
                            }

                            @Override
                            public final void run() {
                                byte b = r5;
                                xa7 xa7Var3 = xa7Var2;
                                int i5 = i;
                                g16 g16Var2 = K;
                                st7 st7Var2 = this.b;
                                st7Var2.getClass();
                                switch (b) {
                                    case 0:
                                        g16Var2.v();
                                        st7Var2.V1(i5, xa7Var3, true);
                                        return;
                                    default:
                                        g16Var2.B = true;
                                        g16Var2.v();
                                        st7Var2.V1(i5, xa7Var3, false);
                                        return;
                                }
                            }
                        };
                        g16Var = K;
                        i2 = i;
                        xa7Var = xa7Var2;
                        g16Var.q(st7Var.N0(22, runnable, runnable2));
                        g16Var.k();
                    } else {
                        xa7Var = xa7Var2;
                        g16Var = K;
                        i2 = i;
                    }
                    final String L02 = st7Var.L0(i2, xa7Var);
                    if (L02 != null) {
                        boolean[] zArr2 = new boolean[1];
                        String G02 = yye.G0(L02, zArr2, null);
                        if (!zArr2[0]) {
                            i4 = 2131751279;
                        }
                        g16Var.b(2131232083, ki6.a0(null, null, i4, G02), new Runnable(st7Var) {
                            public final st7 b;

                            {
                                this.b = st7Var;
                            }

                            @Override
                            public final void run() {
                                byte b = r3;
                                String str = L02;
                                st7 st7Var2 = this.b;
                                switch (b) {
                                    case 0:
                                        st7Var2.K0(str);
                                        return;
                                    default:
                                        st7Var2.K0(str);
                                        return;
                                }
                            }
                        }, false);
                        g16Var.H();
                    }
                    g16Var.b(2131232378, ki6.M0(2131745015, null), new Runnable(st7Var) {
                        public final st7 b;

                        {
                            this.b = st7Var;
                        }

                        @Override
                        public final void run() {
                            switch (r5) {
                                case 0:
                                    this.b.Q0(i2, xa7Var, arrayList2);
                                    return;
                                default:
                                    this.b.Q0(i2, xa7Var, arrayList2);
                                    return;
                            }
                        }
                    }, false);
                    int[] iArr = new int[2];
                    st7Var.fragmentView.getLocationInWindow(iArr);
                    int R0 = st7Var.R0() + iArr[1];
                    int M = nm.M(72.0f) + ((st7Var.fragmentView.getRootView().getHeight() - iArr[1]) - st7Var.fragmentView.getHeight()) + st7Var.K;
                    float M2 = (width - nm.M(16.0f)) / xd4Var.getWidth();
                    float M3 = nm.M(22.0f) / M2;
                    g16Var.Z(new lt7(M3, M2, st7Var.getThemedColor(aje.X5)));
                    g16Var.C = nm.M(22.0f);
                    g16Var.y = true;
                    g16Var.z = true;
                    g16Var.D = 0.5f;
                    g16Var.l = (int) M3;
                    g16Var.k = 0;
                    g16Var.u = true;
                    g16Var.v = true;
                    g16Var.S = true;
                    g16Var.b0 = M2;
                    g16Var.c0 = true;
                    g16Var.a0 = true;
                    g16Var.W = R0;
                    g16Var.X = M;
                    g16Var.o0 = true;
                    g16Var.g0 = true;
                    g16Var.c0();
                }
            }
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public final void j2(int r11, boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.st7.j2(int, boolean):void");
    }

    @Override
    public final d75 k() {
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
                ArrayList d = ju7.d(this.currentAccount);
                int size = d.size();
                int i = 0;
                while (i < size) {
                    Object obj = d.get(i);
                    i++;
                    hashSet.add(Integer.valueOf(((ni7) obj).a));
                }
                HashSet hashSet2 = new HashSet(this.o0);
                hashSet2.retainAll(hashSet);
                ju7.n(this.currentAccount, hashSet, hashSet2);
                this.n0 = (byte) 2;
                g2(this.b[1]);
                h2(true);
                ju7.l(this.currentAccount, new ts7(this, (byte) 1));
            }
        } else if (P0 == 3) {
            t0(true);
        } else if (!this.f) {
            HashSet hashSet3 = this.d;
            if (!hashSet3.isEmpty() && !hashSet3.equals(this.e)) {
                this.f = true;
                h2(true);
                mud mudVar = new mud();
                mudVar.category_ids.addAll(hashSet3);
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(mudVar, new eh7(this, mudVar, (byte) 3)), this.classGuid);
            }
        }
    }

    public final void k2(int i) {
        FrameLayout frameLayout;
        if ((i != 0 && i != 1) || (frameLayout = this.b[i].k) == null) {
            return;
        }
        frameLayout.setTranslationY(T0(i) - nm.M(4.0f));
    }

    public final void l1(org.telegram.tgnet.TLObject r18, defpackage.ot7 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.st7.l1(org.telegram.tgnet.TLObject, ot7):void");
    }

    public final void l2(int i) {
        ot7 ot7Var;
        int j1;
        String str;
        ot7 ot7Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        nt7 nt7Var = ot7Var2.h;
        int i2 = 0;
        while (nt7Var != null && i2 < nt7Var.getChildCount()) {
            View childAt = nt7Var.getChildAt(i2);
            if (childAt instanceof xd4) {
                xd4 xd4Var = (xd4) childAt;
                if (xd4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    xa7 message = xd4Var.getMessage();
                    float y = childAt.getY() + nt7Var.getTranslationY();
                    ve4 ve4Var = (ve4) ot7Var2.d.get(M1(message.k));
                    long E0 = xa7.E0(message.k);
                    Integer num = (Integer) ot7Var2.e.get(M1(message.k));
                    if (num != null) {
                        j1 = num.intValue();
                    } else {
                        j1 = message.j1();
                    }
                    int i3 = j1;
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = nt7Var.getPaddingTop();
                    ot7Var = ot7Var2;
                    float height2 = nt7Var.getHeight() - Math.max(nt7Var.getPaddingBottom(), this.S);
                    if (ve4Var == null) {
                        ve4Var = K0;
                    }
                    xa7 message2 = xd4Var.getMessage();
                    if (!e1(i, message2)) {
                        str = "card";
                    } else {
                        pt7 pt7Var = (pt7) this.a0.get(I1(i, message2));
                        if (xd4Var.b0 && xd4Var.G0 > xd4Var.H0 && (pt7Var == null || pt7Var.b < 1.0f)) {
                            str = "cut";
                        } else {
                            str = "whole";
                        }
                    }
                    we4 a = ukh.a(E0, i3, j, y, height, paddingTop, height2, new ve4(ve4Var.a, ve4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    ot7Var2 = ot7Var;
                }
            }
            ot7Var = ot7Var2;
            i2++;
            ot7Var2 = ot7Var;
        }
        this.c0[i].a.d(arrayList);
    }

    public final void m1(TLObject tLObject) {
        if (this.h) {
            return;
        }
        this.n = false;
        boolean z = tLObject instanceof d8d;
        ot7[] ot7VarArr = this.b;
        if (!z) {
            this.r = true;
            g2(ot7VarArr[0]);
            return;
        }
        d8d d8dVar = (d8d) tLObject;
        int i = this.currentAccount;
        ju7 e = ju7.e(i);
        e.i = true;
        e.h = d8dVar;
        e.r(i);
        ArrayList arrayList = this.c;
        arrayList.clear();
        arrayList.addAll(d8dVar.categories);
        if (!this.f) {
            HashSet hashSet = this.d;
            HashSet hashSet2 = this.e;
            if (hashSet.equals(hashSet2)) {
                hashSet.clear();
                hashSet.addAll(d8dVar.selected);
                hashSet2.clear();
                hashSet2.addAll(d8dVar.selected);
            }
        }
        h2(false);
        g2(ot7VarArr[0]);
    }

    public final void m2() {
        ms1 ms1Var;
        int i;
        int i2;
        float f;
        int i3;
        if (this.H != null && (ms1Var = this.x) != null) {
            int currentPosition = ms1Var.getCurrentPosition();
            float positionAnimated = this.x.getPositionAnimated();
            float f2 = currentPosition;
            float abs = Math.abs(positionAnimated - f2);
            if (positionAnimated > f2) {
                i = currentPosition + 1;
            } else {
                i = currentPosition - 1;
            }
            float V1 = nm.V1(U1(currentPosition), U1(i), abs);
            float R0 = (R0() - nm.M(9.0f)) - V1;
            float U0 = U0();
            this.H.setTranslationY(nm.V1(R0, U0, this.I));
            this.x.setTranslationY((U0 - R0) * this.I);
            float V12 = nm.V1(1.0f - (V1 / nm.M(48.0f)), 1.0f, this.I);
            this.H.setAlpha(V12);
            mm3 mm3Var = this.H;
            int i4 = 4;
            if (V12 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            mm3Var.setVisibility(i2);
            this.H.setBlurredBackgroundVisibility(this.I);
            mm3 mm3Var2 = this.H;
            if (this.I > 0.0f) {
                f = nm.M(1.0f);
            } else {
                f = 0.0f;
            }
            mm3Var2.setTranslationZ(f);
            float f3 = 1.0f - this.I;
            gt7 gt7Var = this.y;
            if (gt7Var != null) {
                gt7Var.setAlpha(f3);
            }
            sta staVar = this.W;
            if (staVar != null) {
                staVar.setAlpha(f3);
                sta staVar2 = this.W;
                if (f3 > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
                staVar2.setVisibility(i3);
                mta mtaVar = this.simpleActionBar;
                if (mtaVar != null) {
                    mtaVar.setMenuPillAlpha(f3);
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

    public final void n1(org.telegram.tgnet.TLObject r18, defpackage.ot7 r19, int r20, boolean r21, java.lang.String r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.st7.n1(org.telegram.tgnet.TLObject, ot7, int, boolean, java.lang.String, boolean):void");
    }

    public final ut7 o0(int i) {
        boolean z;
        if (i >= 0) {
            ut7[] ut7VarArr = this.y0;
            if (i < ut7VarArr.length) {
                if (ut7VarArr[i] == null) {
                    int i2 = this.currentAccount;
                    if (i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ut7VarArr[i] = new ut7(i2, z);
                }
                return ut7VarArr[i];
            }
            return null;
        }
        return null;
    }

    public final void o1(ot7 ot7Var, int i, sl7 sl7Var) {
        boolean z;
        if (!this.h) {
            ot7Var.D = false;
            ot7Var.E = true;
            if (sl7Var != null) {
                ArrayList arrayList = sl7Var.c;
                ArrayList arrayList2 = sl7Var.b;
                ArrayList arrayList3 = sl7Var.a;
                if (!arrayList2.isEmpty()) {
                    getMessagesController().q4(arrayList2, true);
                }
                if (!arrayList.isEmpty()) {
                    getMessagesController().j4(arrayList, true);
                }
                if (i == 0 && this.i0 == 0) {
                    this.i0 = sl7Var.f;
                }
                if (i == 0 && !arrayList3.isEmpty() && Math.max(0L, System.currentTimeMillis() - this.i0) >= 3600000) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && !ot7Var.u) {
                    ot7Var.A = true;
                }
                if (ot7Var.a.isEmpty() && !arrayList3.isEmpty() && !z) {
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList3.get(i2);
                        i2++;
                        q0(ot7Var, (TLRPC.Message) obj, -1);
                    }
                    ot7Var.I = sl7Var.d;
                    ot7Var.J = sl7Var.e;
                    ot7Var.u = true;
                    nt7 nt7Var = ot7Var.h;
                    if (nt7Var != null) {
                        nt7Var.j3.O(false);
                        if (i == 0) {
                            nt7 nt7Var2 = this.b[0].h;
                            String string = gj7.w1(this.currentAccount).d4.getString("news_for_you_post", null);
                            if (nt7Var2 != null) {
                                o4f o4fVar = nt7Var2.j3;
                                if (string != null) {
                                    int i3 = 0;
                                    while (true) {
                                        if (i3 >= o4fVar.H.size()) {
                                            break;
                                        }
                                        d3f G = o4fVar.G(i3);
                                        if (G != null) {
                                            Object obj2 = G.H;
                                            if ((obj2 instanceof xa7) && string.equals(M1(((xa7) obj2).k))) {
                                                nt7Var2.i3.g1(i3, gj7.w1(this.currentAccount).d4.getInt("news_for_you_offset", 0));
                                                break;
                                            }
                                        }
                                        i3++;
                                    }
                                }
                            }
                        }
                        ot7Var.h.post(new rs7(this, i, (byte) 4));
                    }
                    A1(i);
                    return;
                }
            }
            if (!ot7Var.u) {
                y1(i, false);
            } else if (ot7Var.G) {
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
        jr5 jr5Var = this.parentLayout;
        if (jr5Var != null && ((ActionBarLayout) jr5Var).w()) {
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
        getNotificationCenter().b(this, yv7.Q);
        getNotificationCenter().b(this, 1);
        getNotificationCenter().b(this, yv7.R);
        getNotificationCenter().b(this, yv7.S);
        getNotificationCenter().b(this, yv7.W3);
        this.t0 = getMessagesController().L3();
        getNotificationCenter().b(this, yv7.r);
        w1();
        this.k0 = ju7.e(this.currentAccount).c ? 1 : 0;
        int i2 = this.currentAccount;
        ConnectionsManager.getInstance(i2).sendRequest(new hkd((byte) 23), new vx0(i2, (byte) 3));
        this.i0 = gj7.w1(this.currentAccount).d4.getLong("news_for_you_viewed", 0L);
        while (true) {
            te4[] te4VarArr = this.c0;
            if (i >= te4VarArr.length) {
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
            te4VarArr[i] = new te4(i3, str);
            i++;
        }
        nm.i3(this.d0, 100L);
        String i4 = ue4.i(this.currentAccount);
        if (i4 != null) {
            ue4.e.postRunnable(new nw2(i4, (byte) 1));
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        te4[] te4VarArr;
        ot7[] ot7VarArr;
        HashMap hashMap = this.G0;
        for (rt7 rt7Var : hashMap.values()) {
            getFileLoader().f(rt7Var.b);
        }
        hashMap.clear();
        a1();
        this.h = true;
        nm.r(this.d0);
        ef4 ef4Var = this.e0;
        ef4Var.e &= ef4Var.d;
        ef4Var.b();
        for (te4 te4Var : this.c0) {
            te4Var.a.b(false);
            te4Var.a();
        }
        xxa xxaVar = this.Y.c;
        if (xxaVar != null) {
            xxaVar.d();
        }
        for (pt7 pt7Var : this.Z.values()) {
            xxa xxaVar2 = pt7Var.c;
            if (xxaVar2 != null) {
                xxaVar2.d();
            }
        }
        for (pt7 pt7Var2 : this.a0.values()) {
            xxa xxaVar3 = pt7Var2.c;
            if (xxaVar3 != null) {
                xxaVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.j1.d.remove(this);
        }
        ss7 ss7Var = this.V;
        if (ss7Var != null) {
            nm.r(ss7Var);
        }
        getNotificationCenter().n(this, yv7.Q);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, yv7.R);
        getNotificationCenter().n(this, yv7.S);
        getNotificationCenter().n(this, yv7.W3);
        getNotificationCenter().n(this, yv7.r);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (ot7 ot7Var : this.b) {
            ct7 ct7Var = ot7Var.K;
            if (ct7Var != null) {
                nm.r(ct7Var);
                ot7Var.K.run();
            }
            ot7Var.h = null;
            ot7Var.i = null;
            ot7Var.j = null;
            ot7Var.k = null;
            ot7Var.l = null;
            ot7Var.m = null;
            ot7Var.n = null;
            ot7Var.o = null;
            ot7Var.p = null;
            ot7Var.q = null;
            ot7Var.r = null;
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
        ms1 ms1Var;
        super.onResume();
        jr5 jr5Var = this.parentLayout;
        if (jr5Var == null || !((ActionBarLayout) jr5Var).w()) {
            a1();
        }
        C0();
        if (this.g0 && (ms1Var = this.x) != null) {
            A1(ms1Var.getCurrentPosition());
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            z65 z65Var = this.a;
            if (z65Var != null) {
                z65Var.a(getThemedColor(aje.X5));
            }
            mm3 mm3Var = this.H;
            if (mm3Var != null) {
                mm3Var.updateColors();
            }
            getThemedColor(aje.h6);
            for (int i = 0; i < 2; i++) {
                ot7 ot7Var = this.b[i];
                int i2 = aje.Bi;
                int themedColor = getThemedColor(i2);
                TextView textView = ot7Var.o;
                if (textView != null) {
                    textView.setTextColor(themedColor);
                }
                ImageView imageView = ot7Var.n;
                if (imageView != null) {
                    imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                }
                LinearLayout linearLayout = ot7Var.m;
                if (linearLayout != null) {
                    int M = nm.M(19.0f);
                    int themedColor2 = getThemedColor(aje.xi);
                    int q1 = aje.q1(0.18f, getThemedColor(i2));
                    linearLayout.setBackground(aje.h0(M, M, M, M, themedColor2, q1, q1));
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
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
        ub ubVar = this.I0;
        if (ubVar != null && ubVar.getVisibility() == 0) {
            ub ubVar2 = this.I0;
            if (z) {
                f = 1.0f - f;
            }
            ubVar2.setAlpha(f);
        }
    }

    public final yd4 p1(Context context, boolean z) {
        return new yd4(this.resourceProvider, context, !z);
    }

    public final boolean q0(ot7 ot7Var, TLRPC.Message message, int i) {
        int i2 = 0;
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = xa7.E0(message) + ":" + message.id;
            HashSet hashSet = ot7Var.b;
            ArrayList arrayList = ot7Var.a;
            if (hashSet.add(str)) {
                xa7 xa7Var = new xa7(this.currentAccount, message, false, false);
                if (ot7Var == this.b[2]) {
                    xa7Var.Z5(this.U, true);
                }
                HashMap hashMap = ot7Var.e;
                String M1 = M1(message);
                int i3 = message.id;
                Integer num = (Integer) hashMap.get(M1);
                if (num == null || i3 < num.intValue()) {
                    hashMap.put(M1, Integer.valueOf(i3));
                }
                if (message.grouped_id != 0) {
                    long E0 = xa7.E0(xa7Var.k);
                    long j = xa7Var.k.grouped_id;
                    while (true) {
                        IdentityHashMap identityHashMap = ot7Var.c;
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        if (obj instanceof xa7) {
                            xa7 xa7Var2 = (xa7) obj;
                            TLRPC.Message message2 = xa7Var2.k;
                            if (message2.grouped_id == j && xa7.E0(message2) == E0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(xa7Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = ss6.t(xa7Var2);
                                }
                                arrayList2.add(xa7Var);
                                Collections.sort(arrayList2, new yk7((byte) 2));
                                if (TextUtils.isEmpty(xa7Var2.k.message) && !TextUtils.isEmpty(xa7Var.k.message)) {
                                    identityHashMap.remove(xa7Var2);
                                    arrayList.set(i2, xa7Var);
                                } else {
                                    xa7Var = xa7Var2;
                                }
                                identityHashMap.put(xa7Var, arrayList2);
                                return true;
                            }
                        }
                        i2++;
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

    public final void q1(TLObject tLObject, mud mudVar) {
        if (this.h) {
            return;
        }
        this.f = false;
        if (emb.d(hqb.boolTrue, tLObject)) {
            HashSet hashSet = this.e;
            hashSet.clear();
            hashSet.addAll(mudVar.category_ids);
            int i = this.currentAccount;
            ArrayList<Integer> arrayList = mudVar.category_ids;
            d8d f = ju7.f(i);
            if (f != null) {
                f.selected = new ArrayList<>(arrayList);
                ju7.e(i).r(i);
            }
            this.s = true;
            ot7[] ot7VarArr = this.b;
            for (int size = ot7VarArr[0].a.size() - 1; size >= 0; size--) {
                if (ot7VarArr[0].a.get(size) instanceof i0c) {
                    ot7VarArr[0].a.remove(size);
                }
            }
            g2(ot7VarArr[0]);
            n41 Q = u41.b0(this).Q(2131623990, 36, ki6.M0(2131747866, null));
            s31 s31Var = Q.e;
            Q.l = true;
            s31Var.pillStyle = true;
            s31Var.f();
            if (s31Var instanceof u31) {
                int themedColor = getThemedColor(aje.qj);
                ((u31) s31Var).a.setColorFilter(new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, Color.red(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.green(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.blue(themedColor), 0.33333334f, 0.33333334f, 0.33333334f, 0.0f, 0.0f}));
            }
            Q.j();
        } else {
            emb.w(null, 2131747867, u41.b0(this), null);
        }
        h2(true);
    }

    @Override
    public final void r(g0g g0gVar) {
        int i = g0gVar.a.f(8).d;
        if (this.S == i) {
            return;
        }
        this.S = i;
        h2(false);
    }

    public final void r1() {
        lk5.V0(getParentActivity(), this, this.resourceProvider, null);
    }

    public final void s0(boolean z) {
        if (this.n0 != 0) {
            return;
        }
        if (this.s0 == null) {
            this.s0 = c2();
        }
        int i = this.currentAccount;
        if (!gj7.w1(i).d4.getBoolean("news_src_archive_answered", false)) {
            gj7.w1(i).d4.edit().putBoolean("news_src_archive_answered", true).apply();
        }
        ju7 e = ju7.e(i);
        e.a = z;
        e.q(i);
        if (b2() != 2) {
            this.n0 = (byte) 1;
        }
        this.r0 = false;
        g2(this.b[1]);
        ju7.l(this.currentAccount, new ts7(this, (byte) 1));
    }

    public final void s1(g16 g16Var, tt7 tt7Var) {
        g16Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            bpc bpcVar = tt7Var.b;
            u41 b0 = u41.b0(this);
            wie wieVar = this.resourceProvider;
            ss7 ss7Var = new ss7(this, (byte) 6);
            bt7 bt7Var = new bt7(this, tt7Var, (byte) 3);
            int i2 = uj9.u1;
            if (parentActivity == null) {
                return;
            }
            ?? tLMethod = new TLMethod();
            byte[] bArr = bpcVar.random_id;
            tLMethod.random_id = bArr;
            tLMethod.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new d95(parentActivity, wieVar, 0L, bArr, bt7Var, b0, ss7Var, i));
        }
    }

    public final void t0(boolean z) {
        if (this.w0) {
            return;
        }
        if (z) {
            ju7.o(this.currentAccount, this.x0);
        }
        int i = this.currentAccount;
        if (!gj7.w1(i).d4.getBoolean("news_tr_answered", false)) {
            gj7.w1(i).d4.edit().putBoolean("news_tr_answered", true).apply();
        }
        ju7 e = ju7.e(i);
        e.d = z;
        e.q(i);
        this.w0 = true;
        g2(this.b[0]);
        h2(true);
        if (z) {
            ju7.k(this.currentAccount, new ts7(this, (byte) 0));
        } else {
            nm.i3(new ss7(this, (byte) 4), 420L);
        }
        v0();
    }

    public final void t1() {
        if (this.w0) {
            return;
        }
        this.v0 = true;
        HashSet hashSet = this.x0;
        hashSet.clear();
        HashSet g = ju7.g(this.currentAccount);
        if (g == null) {
            g = ju7.c(this.currentAccount);
        }
        hashSet.addAll(g);
        hashSet.remove(zu7.l(this.currentAccount));
        g2(this.b[0]);
        h2(true);
    }

    public final void u0(int i) {
        View m;
        float Z0;
        float Z02;
        float max;
        kt7 kt7Var = this.b0[i];
        nt7 nt7Var = this.b[i].h;
        if (kt7Var != null && nt7Var != null && (m = nt7Var.i3.m(kt7Var.e)) != null) {
            boolean z = kt7Var.h;
            pt7 pt7Var = this.Y;
            if (z) {
                float Z03 = Z0(m, -1.0f);
                float f = kt7Var.i - (kt7Var.j * Z03);
                float f2 = kt7Var.k;
                if (f2 >= 1.0f) {
                    max = 0.0f;
                } else {
                    max = Math.max(0.0f, Math.min(1.0f, (pt7Var.a - f2) / (1.0f - f2)));
                }
                float f3 = kt7Var.n;
                float f4 = 1.0f - max;
                Z0 = f3 - (Math.max(0.0f, f3 - kt7Var.l) * f4);
                float f5 = kt7Var.o;
                float max2 = (Math.max(0.0f, kt7Var.m - f5) * f4) + f5;
                if (f + Z03 > max2) {
                    f = max2 - Z03;
                }
                if (f >= Z0) {
                    Z0 = f;
                }
            } else {
                if (!kt7Var.d) {
                    kt7Var.b = Math.round(Z02) - ((kt7Var.f + kt7Var.g) - (Z0(m, pt7Var.b) / 2.0f));
                    kt7Var.d = true;
                }
                Z0 = ((kt7Var.f + kt7Var.g) - (Z0(m, -1.0f) / 2.0f)) + kt7Var.b;
            }
            kt7Var.a = Z0;
            kt7Var.c = true;
            nt7Var.i3.g1(kt7Var.e, Math.round(Z0) - nt7Var.getPaddingTop());
        }
    }

    public final void u1(String str) {
        if (str.equals(zu7.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.x0;
        if (equals) {
            gth.b(this, me4.S, zu7.l(this.currentAccount), new HashSet(hashSet), null, new ts7(this, (byte) 6));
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
        ot7[] ot7VarArr;
        for (ot7 ot7Var : this.b) {
            if (ot7Var.h != null) {
                for (int i = 0; i < ot7Var.h.getChildCount(); i++) {
                    View childAt = ot7Var.h.getChildAt(i);
                    if (childAt instanceof xd4) {
                        ((xd4) childAt).D(true);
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
        if (!this.h && !gj7.w1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false)) {
            gj7 messagesController = getMessagesController();
            if (!messagesController.Y1.get(1) && messagesController.Y0(1).size() < 1000) {
                boolean z = messagesController.Z1.get(1);
                boolean z2 = !z;
                if (!z || !messagesController.a2.get(1)) {
                    messagesController.i3(1, -1, 100, z2, null);
                }
            }
        }
    }

    public final void x0(xe4 xe4Var, boolean z, String str) {
        boolean z2;
        if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.e0.a(xe4Var, z, z2);
        ue4.c(this.currentAccount, xe4Var, str);
    }

    public final void x1() {
        if (!this.n && !this.h) {
            this.n = true;
            this.r = false;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new TLMethod<>(), new ws7(this, (byte) 0)), this.classGuid);
        }
    }

    @Override
    public final void y() {
        int i;
        if (this.R) {
            i = 2;
        } else {
            ms1 ms1Var = this.x;
            if (ms1Var != null) {
                i = ms1Var.getCurrentPosition();
            } else {
                i = -1;
            }
        }
        if (i >= 0) {
            ot7[] ot7VarArr = this.b;
            if (ot7VarArr[i].h != null) {
                if (i == 1 && ot7VarArr[1].H) {
                    E1(1);
                } else {
                    S1(i);
                }
            }
        }
    }

    public final void y0(ArrayList arrayList, ArrayList arrayList2) {
        getMessagesController().q4(arrayList, false);
        getMessagesController().j4(arrayList2, false);
        getMessagesStorage().r1(arrayList, arrayList2, true, true);
    }

    public final void y1(int i, boolean z) {
        boolean z2;
        TLMethod<?> tLMethod;
        l0c l0cVar;
        ht7 ht7Var;
        ot7 ot7Var = this.b[i];
        if (!this.h) {
            if (ot7Var.t) {
                ot7Var.x |= z;
            } else if (z || !ot7Var.v) {
                if (i == 2) {
                    if (!TextUtils.isEmpty(this.U)) {
                        if (!z && (this.V != null || !ot7Var.u)) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                String str = this.U;
                ot7Var.y = z;
                ot7Var.z = z;
                if (z) {
                    ot7Var.f.clear();
                    ot7Var.H = false;
                    if (i == 0 || i == 1) {
                        j2(i, true);
                    }
                }
                if (z && (ht7Var = ot7Var.j) != null) {
                    ht7Var.setRefreshing(true);
                }
                ot7Var.t = true;
                ot7Var.B = false;
                ot7Var.w = false;
                g2(ot7Var);
                if (z) {
                    P1(i);
                }
                if (i == 0 && ot7Var.A) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i != 0 && i != 2) {
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.limit = 30;
                    if (z) {
                        l0cVar = null;
                    } else {
                        l0cVar = ot7Var.I;
                    }
                    tLMethod2.offset_position = l0cVar;
                    tLMethod = tLMethod2;
                } else {
                    ?? tLMethod3 = new TLMethod();
                    tLMethod3.limit = 30;
                    if (i == 2) {
                        tLMethod3.query = str;
                    }
                    tLMethod3.refresh = z2;
                    ot7Var.A = false;
                    tLMethod = tLMethod3;
                }
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod, new cg1(this, ot7Var, i, z2, str, z)), this.classGuid);
            }
        }
    }

    public final void z0(int i) {
        this.H0[i] = -1;
        ot7 ot7Var = this.b[i];
        Iterator it = this.G0.entrySet().iterator();
        while (it.hasNext()) {
            rt7 rt7Var = (rt7) ((Map.Entry) it.next()).getValue();
            if (rt7Var.c == i) {
                ArrayList arrayList = ot7Var.a;
                xa7 xa7Var = rt7Var.a;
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
                    getFileLoader().f(rt7Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void z1(ot7 ot7Var) {
        nt7 nt7Var;
        int i;
        int i2;
        if (!this.h && (nt7Var = ot7Var.h) != null) {
            int K02 = nt7Var.i3.K0();
            int M0 = ot7Var.h.i3.M0();
            if (K02 >= 0) {
                TLRPC.Message message = null;
                while (K02 <= M0) {
                    d3f G = ot7Var.h.j3.G(K02);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof xa7) {
                            TLRPC.Message message2 = ((xa7) obj).k;
                            if (message == null || (i = message2.date) > (i2 = message.date) || (i == i2 && message2.id > message.id)) {
                                message = message2;
                            }
                        }
                    }
                    K02++;
                }
                if (message != null) {
                    ?? tLObject = new TLObject();
                    tLObject.date = message.date;
                    tLObject.peer = message.peer_id;
                    tLObject.id = message.id;
                    if (d1(tLObject, ot7Var.J)) {
                        ot7Var.J = tLObject;
                        xl7 messagesStorage = getMessagesStorage();
                        messagesStorage.a.b(new jg7(messagesStorage, ot7Var.I, ot7Var.J, (byte) 9));
                        j2(1, true);
                        ct7 ct7Var = ot7Var.K;
                        if (ct7Var != null) {
                            nm.r(ct7Var);
                        }
                        ct7 ct7Var2 = new ct7(this, ot7Var, (byte) 1);
                        ot7Var.K = ct7Var2;
                        nm.i3(ct7Var2, 500L);
                    }
                }
            }
        }
    }

    @Override
    public final void z() {
    }
}
