package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.Editable;
import android.text.style.CharacterStyle;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public class oo6 implements gz7, pr, vy7, y2a, z22, vkb, ud1, pd2, bk, ww3, jnc, jk4, SuccessContinuation, wp4, np3, nra {
    public static oo6 c;
    public Object a;
    public static final Object b = new Object();
    public static final m1f d = new m1f((byte) 1);

    public oo6(byte b2) {
        a8f a8fVar;
        switch (b2) {
            case 2:
                if (Build.VERSION.SDK_INT >= 26) {
                    this.a = new w4(this);
                    return;
                } else {
                    this.a = new w4(this);
                    return;
                }
            case 19:
                this.a = new LinkedHashMap();
                return;
            case 28:
                this.a = new wn6();
                return;
            default:
                try {
                    a8fVar = (a8f) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    a8fVar = d;
                }
                a8f[] a8fVarArr = {m1f.b, a8fVar};
                ?? obj = new Object();
                obj.a = a8fVarArr;
                Charset charset = c2f.a;
                this.a = obj;
                return;
        }
    }

    public static oo6 A0() {
        oo6 oo6Var;
        synchronized (b) {
            oo6Var = c;
            if (oo6Var == null) {
                HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                handlerThread.start();
                Looper looper = handlerThread.getLooper();
                ?? obj = new Object();
                Handler handler = new Handler(looper);
                Looper.getMainLooper();
                obj.a = handler;
                c = obj;
                oo6Var = obj;
            }
        }
        return oo6Var;
    }

    public static oo6 E0(int i) {
        boolean z;
        Point point = bm.q;
        int i2 = (int) (point.x * 0.5f);
        int i3 = (int) (point.y * 0.5f);
        if (i2 == i3) {
            return new oo6(i2, i3, new int[0]);
        }
        if (i == 3) {
            return new oo6(i2, i3, i3, i2);
        }
        boolean z2 = true;
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        if (i2 >= i3) {
            z2 = false;
        }
        if (z == z2) {
            return new oo6(i2, i3, new int[0]);
        }
        return new oo6(i3, i2, new int[0]);
    }

    public static Task G0(Callable callable) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        kwb.c(1, new qzd(callable, taskCompletionSource, (byte) 18));
        return taskCompletionSource.getTask();
    }

    @Override
    public final void A(int i, int i2, boolean z) {
        ((mx1) this.a).a(Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override
    public final void B(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        kk0 kk0Var = (kk0) this.a;
        if (charSequence != null) {
            if (kk0Var.S()) {
                kk0Var.X(charSequence);
            }
            vk0 vk0Var = kk0Var.m0;
            qp7 qp7Var = vk0Var.q;
            if (qp7Var == null) {
                qp7Var = new qp7();
                vk0Var.q = qp7Var;
            }
            vk0.f(qp7Var, null);
        }
    }

    public final qj2 C0() {
        boolean z;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (qj2 qj2Var : ((LinkedHashMap) this.a).values()) {
            arrayList.add(qj2Var.b);
            arrayList2.add(qj2Var.c);
            arrayList3.add(qj2Var.d);
            arrayList4.add(qj2Var.e);
        }
        int[][] iArr = (int[][]) arrayList.toArray(new int[arrayList.size()]);
        long j = 0;
        for (int[] iArr2 : iArr) {
            j += iArr2.length;
        }
        int i = (int) j;
        if (j == i) {
            z = true;
        } else {
            z = false;
        }
        p5f.d(j, "the total number of elements (%s) in the arrays must fit in an int", z);
        int[] iArr3 = new int[i];
        int i2 = 0;
        for (int[] iArr4 : iArr) {
            System.arraycopy(iArr4, 0, iArr3, i2, iArr4.length);
            i2 += iArr4.length;
        }
        return new qj2(iArr3, i2f.a((long[][]) arrayList2.toArray(new long[arrayList2.size()])), i2f.a((long[][]) arrayList3.toArray(new long[arrayList3.size()])), i2f.a((long[][]) arrayList4.toArray(new long[arrayList4.size()])));
    }

    @Override
    public final boolean C1(bn bnVar) {
        return false;
    }

    @Override
    public final boolean D(vd2 vd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    public boolean F0(int i, int i2, Bundle bundle) {
        return false;
    }

    @Override
    public final boolean H0(vd2 vd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    public final void I0() {
        ((vy0) this.a).n0 = false;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final em8 K1() {
        return null;
    }

    public final void L0(vm1 vm1Var) {
        ((vy0) this.a).G0 = vm1Var;
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final boolean M1(long j) {
        return false;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final String N0(vd2 vd2Var) {
        return null;
    }

    @Override
    public final int P(vd2 vd2Var) {
        return 0;
    }

    public final void P0() {
        ((vy0) this.a).show();
    }

    public final float Q0(int i, int i2, int i3, int i4) {
        boolean z;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z2;
        oo6 oo6Var;
        int i13;
        boolean z3 = true;
        if (Math.abs(i4 - i2) > Math.abs(i3 - i)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i6 = i;
            i5 = i2;
            i8 = i3;
            i7 = i4;
        } else {
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
        }
        int abs = Math.abs(i7 - i5);
        int abs2 = Math.abs(i8 - i6);
        int i14 = 2;
        int i15 = (-abs) / 2;
        int i16 = -1;
        if (i5 < i7) {
            i9 = 1;
        } else {
            i9 = -1;
        }
        if (i6 < i8) {
            i16 = 1;
        }
        int i17 = i7 + i9;
        int i18 = i5;
        int i19 = i6;
        int i20 = 0;
        while (true) {
            if (i18 != i17) {
                if (z) {
                    i12 = i18;
                    i11 = i19;
                } else {
                    i11 = i18;
                    i12 = i19;
                }
                boolean z4 = z;
                if (i20 == z3) {
                    z2 = z3;
                    i13 = abs;
                    oo6Var = this;
                } else {
                    z2 = false;
                    oo6Var = this;
                    i13 = abs;
                }
                if (z2 == ((al0) oo6Var.a).b(i11, i12)) {
                    if (i20 == 2) {
                        return n2f.b(i18, i19, i5, i6);
                    }
                    i20++;
                }
                i15 += abs2;
                if (i15 > 0) {
                    if (i19 == i8) {
                        i10 = 2;
                        break;
                    }
                    i19 += i16;
                    i15 -= i13;
                }
                i18 += i9;
                abs = i13;
                z = z4;
                z3 = true;
                i14 = 2;
            } else {
                i10 = i14;
                break;
            }
        }
        if (i20 == i10) {
            return n2f.b(i17, i8, i5, i6);
        }
        return Float.NaN;
    }

    @Override
    public final tw1 R() {
        return null;
    }

    @Override
    public final boolean R0(vd2 vd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean S1(pa7 pa7Var) {
        return true;
    }

    public final float T0(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        al0 al0Var = (al0) this.a;
        float Q0 = Q0(i, i2, i3, i4);
        int i5 = i - (i3 - i);
        int i6 = 0;
        if (i5 < 0) {
            f = i / (i - i5);
            i5 = 0;
        } else {
            int i7 = al0Var.a;
            if (i5 >= i7) {
                int i8 = i7 - 1;
                f = ((i7 - 1) - i) / (i5 - i);
                i5 = i8;
            } else {
                f = 1.0f;
            }
        }
        float f3 = i2;
        int i9 = (int) (f3 - ((i4 - i2) * f));
        if (i9 < 0) {
            f2 = f3 / (i2 - i9);
        } else {
            int i10 = al0Var.b;
            if (i9 >= i10) {
                f2 = ((i10 - 1) - i2) / (i9 - i2);
                i6 = i10 - 1;
            } else {
                i6 = i9;
                f2 = 1.0f;
            }
        }
        return (Q0(i, i2, (int) (((i5 - i) * f2) + i), i6) + Q0) - 1.0f;
    }

    @Override
    public final boolean U(int i, View view) {
        return false;
    }

    public final void W(qj2 qj2Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.a;
        long[] jArr = qj2Var.e;
        if (jArr.length > 0 && !linkedHashMap.containsKey(Long.valueOf(jArr[0]))) {
            linkedHashMap.put(Long.valueOf(qj2Var.e[0]), qj2Var);
        }
    }

    @Override
    public final boolean W1(vd2 vd2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean X1(vd2 vd2Var) {
        return false;
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final CharacterStyle Z(vd2 vd2Var) {
        return null;
    }

    @Override
    public final boolean b() {
        return false;
    }

    public final float b0(fl4 fl4Var, fl4 fl4Var2) {
        int i = (int) fl4Var.b;
        int i2 = (int) fl4Var2.b;
        float T0 = T0((int) fl4Var.a, i, (int) fl4Var2.a, i2);
        float T02 = T0((int) fl4Var2.a, i2, (int) fl4Var.a, i);
        if (Float.isNaN(T0)) {
            return T02 / 7.0f;
        }
        if (Float.isNaN(T02)) {
            return T0 / 7.0f;
        }
        return (T0 + T02) / 14.0f;
    }

    @Override
    public final void c(int i, boolean z) {
        tp0 tp0Var = ((mp0) this.a).d;
        tp0Var.e0 = i;
        tp0Var.J0(true);
    }

    @Override
    public final boolean c0() {
        return false;
    }

    @Override
    public final boolean e(ck4 ck4Var) {
        return false;
    }

    public v4 e0(int i) {
        return null;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final sbd f0(View view, sbd sbdVar) {
        boolean z;
        sbd sbdVar2;
        int b2;
        int c2;
        boolean z2;
        int color;
        int d2 = sbdVar.d();
        aq aqVar = (aq) this.a;
        Context context = aqVar.e;
        int d3 = sbdVar.d();
        ActionBarContextView actionBarContextView = aqVar.E;
        int i = 8;
        if (actionBarContextView != null && (actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) aqVar.E.getLayoutParams();
            boolean z3 = true;
            if (aqVar.E.isShown()) {
                if (aqVar.m0 == null) {
                    aqVar.m0 = new Rect();
                    aqVar.n0 = new Rect();
                }
                Rect rect = aqVar.m0;
                Rect rect2 = aqVar.n0;
                rect.set(sbdVar.b(), sbdVar.d(), sbdVar.c(), sbdVar.a());
                ViewGroup viewGroup = aqVar.K;
                Method method = wrc.a;
                if (method != null) {
                    try {
                        method.invoke(viewGroup, rect, rect2);
                    } catch (Exception e) {
                        Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e);
                    }
                }
                int i2 = rect.top;
                int i3 = rect.left;
                int i4 = rect.right;
                ViewGroup viewGroup2 = aqVar.K;
                WeakHashMap weakHashMap = aqc.a;
                sbd a = tpc.a(viewGroup2);
                if (a == null) {
                    c2 = 0;
                    b2 = 0;
                } else {
                    b2 = a.b();
                    c2 = a.c();
                }
                if (marginLayoutParams.topMargin == i2 && marginLayoutParams.leftMargin == i3 && marginLayoutParams.rightMargin == i4) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i2;
                    marginLayoutParams.leftMargin = i3;
                    marginLayoutParams.rightMargin = i4;
                    z2 = true;
                }
                if (i2 > 0 && aqVar.M == null) {
                    View view2 = new View(context);
                    aqVar.M = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = b2;
                    layoutParams.rightMargin = c2;
                    aqVar.K.addView(aqVar.M, -1, layoutParams);
                } else {
                    View view3 = aqVar.M;
                    if (view3 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
                        int i5 = marginLayoutParams2.height;
                        int i6 = marginLayoutParams.topMargin;
                        if (i5 != i6 || marginLayoutParams2.leftMargin != b2 || marginLayoutParams2.rightMargin != c2) {
                            marginLayoutParams2.height = i6;
                            marginLayoutParams2.leftMargin = b2;
                            marginLayoutParams2.rightMargin = c2;
                            aqVar.M.setLayoutParams(marginLayoutParams2);
                        }
                    }
                }
                View view4 = aqVar.M;
                if (view4 == null) {
                    z3 = false;
                }
                if (z3 && view4.getVisibility() != 0) {
                    View view5 = aqVar.M;
                    if ((view5.getWindowSystemUiVisibility() & 8192) != 0) {
                        color = context.getColor(2131099654);
                    } else {
                        color = context.getColor(2131099653);
                    }
                    view5.setBackgroundColor(color);
                }
                if (!aqVar.R && z3) {
                    d3 = 0;
                }
                z = z3;
                z3 = z2;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
            } else {
                z = false;
                z3 = false;
            }
            if (z3) {
                aqVar.E.setLayoutParams(marginLayoutParams);
            }
        } else {
            z = false;
        }
        View view6 = aqVar.M;
        if (view6 != null) {
            if (z) {
                i = 0;
            }
            view6.setVisibility(i);
        }
        if (d2 != d3) {
            sbdVar2 = sbdVar.f(sbdVar.b(), d3, sbdVar.c(), sbdVar.a());
        } else {
            sbdVar2 = sbdVar;
        }
        return aqc.i(view, sbdVar2);
    }

    @Override
    public final void g() {
        a.t();
        boolean z = o21.a;
        a.q();
        v11.u(((eh1) this.a).n.getParentActivity(), o21.g);
    }

    @Override
    public final Object i(xp4 xp4Var, gz2 gz2Var) {
        Object i = ((dq4) this.a).i(new ia3(xp4Var, (byte) 0), gz2Var);
        if (i == c03.a) {
            return i;
        }
        return whc.a;
    }

    @Override
    public final void invalidate() {
        ((vd2) ((md2) this.a).b).invalidate();
    }

    @Override
    public final boolean j2(int i) {
        return false;
    }

    @Override
    public final boolean k0(vd2 vd2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k2(vd2 vd2Var, pa7 pa7Var) {
        return false;
    }

    @Override
    public final void l(p1 p1Var) {
        dv7.f(p51.f0((p51) this.a)).d(p1Var);
    }

    @Override
    public final boolean l1() {
        return false;
    }

    public final fk m0(float f, float f2, int i, int i2) {
        int i3;
        fk b2;
        fk b3;
        int i4 = (int) (f2 * f);
        int max = Math.max(0, i - i4);
        al0 al0Var = (al0) this.a;
        int min = Math.min(al0Var.a - 1, i + i4) - max;
        float f3 = 3.0f * f;
        if (min >= f3) {
            int max2 = Math.max(0, i2 - i4);
            int min2 = Math.min(al0Var.b - 1, i2 + i4) - max2;
            if (min2 >= f3) {
                al0 al0Var2 = (al0) this.a;
                gk gkVar = new gk(al0Var2, max, max2, min, min2, f);
                int i5 = gkVar.e;
                int i6 = gkVar.c;
                int i7 = i5 + i6;
                int i8 = gkVar.f;
                int i9 = (i8 / 2) + gkVar.d;
                int[] iArr = new int[3];
                for (int i10 = 0; i10 < i8; i10++) {
                    if ((i10 & 1) == 0) {
                        i3 = (i10 + 1) / 2;
                    } else {
                        i3 = -((i10 + 1) / 2);
                    }
                    int i11 = i3 + i9;
                    iArr[0] = 0;
                    iArr[1] = 0;
                    iArr[2] = 0;
                    int i12 = i6;
                    while (i12 < i7 && !al0Var2.b(i12, i11)) {
                        i12++;
                    }
                    int i13 = 0;
                    while (i12 < i7) {
                        if (al0Var2.b(i12, i11)) {
                            if (i13 == 1) {
                                iArr[1] = iArr[1] + 1;
                            } else if (i13 == 2) {
                                if (gkVar.a(iArr) && (b3 = gkVar.b(i11, i12, iArr)) != null) {
                                    return b3;
                                }
                                iArr[0] = iArr[2];
                                iArr[1] = 1;
                                iArr[2] = 0;
                                i13 = 1;
                            } else {
                                i13++;
                                iArr[i13] = iArr[i13] + 1;
                            }
                        } else {
                            if (i13 == 1) {
                                i13++;
                            }
                            iArr[i13] = iArr[i13] + 1;
                        }
                        i12++;
                    }
                    if (gkVar.a(iArr) && (b2 = gkVar.b(i11, i7, iArr)) != null) {
                        return b2;
                    }
                }
                ArrayList arrayList = gkVar.b;
                if (!arrayList.isEmpty()) {
                    return (fk) arrayList.get(0);
                }
                throw nu7.a();
            }
            throw nu7.a();
        }
        throw nu7.a();
    }

    @Override
    public final boolean m1(pa7 pa7Var) {
        return nq1.a(pa7Var);
    }

    @Override
    public final qub m2() {
        return null;
    }

    @Override
    public final boolean n1(vd2 vd2Var, int i) {
        return false;
    }

    @Override
    public final boolean o(long j, int i, int i2, int i3, wkb wkbVar) {
        v91 v91Var = (v91) this.a;
        if (v91Var.b != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= v91Var.b.getChildCount()) {
                    break;
                }
                View childAt = v91Var.b.getChildAt(i4);
                if (childAt instanceof s91) {
                    s91 s91Var = (s91) childAt;
                    if (s91Var.n != null) {
                        for (int i5 = 0; i5 < s91Var.n.size(); i5++) {
                            ArrayList arrayList = ((t91) s91Var.n.valueAt(i5)).b;
                            if (arrayList != null && arrayList.contains(Integer.valueOf(i2))) {
                                int keyAt = s91Var.n.keyAt(i5);
                                v91Var.i0 = keyAt;
                                ImageReceiver imageReceiver = (ImageReceiver) s91Var.r.get(keyAt);
                                if (imageReceiver != null) {
                                    wkbVar.c = imageReceiver;
                                    lh0 lh0Var = v91Var.j0;
                                    if (lh0Var == null) {
                                        lh0Var = new lh0(this, (byte) 25);
                                        v91Var.j0 = lh0Var;
                                    }
                                    wkbVar.e = lh0Var;
                                    wkbVar.a = s91Var;
                                    wkbVar.g = v91Var.fragmentView;
                                    wkbVar.h = bm.M(36.0f);
                                    wkbVar.i = v91Var.fragmentView.getBottom();
                                    wkbVar.b = null;
                                    return true;
                                }
                            }
                        }
                        continue;
                    } else {
                        continue;
                    }
                }
                i4++;
            }
        }
        return false;
    }

    @Override
    public final boolean o0(vd2 vd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final void p(long j, int i, rd8 rd8Var) {
        v91 v91Var = (v91) this.a;
        if (v91Var.b == null) {
            rd8Var.run();
        }
        v91Var.b.post(rd8Var);
    }

    public v4 p0(int i) {
        return null;
    }

    @Override
    public final void r(pa7 pa7Var) {
        xq2 xq2Var = (xq2) this.a;
        xq2Var.p1.presentFragment(k5a.M(xq2Var.a, pa7Var));
        xq2Var.dismiss();
    }

    @Override
    public final boolean s0(vd2 vd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final String t(long j) {
        return null;
    }

    public final SparseIntArray t0(long j) {
        return (SparseIntArray) ((wn6) this.a).f(j);
    }

    @Override
    public final Task then(Object obj) {
        hja hjaVar = (hja) obj;
        e13 e13Var = ((c13) this.a).e;
        if (hjaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings, cannot send reports at crash time.", null);
            return Tasks.forResult(null);
        }
        z03 z03Var = e13.r;
        return Tasks.whenAll(e13Var.h(), e13Var.m.h((o23) e13Var.e.b, null));
    }

    public final int v0(boolean z) {
        int i;
        int i2;
        String str;
        f32 f32Var = (f32) this.a;
        if (f32Var.o()) {
            i = f32Var.C3;
        } else {
            i = f32Var.B3;
        }
        if (i <= 0) {
            SharedPreferences d1 = xi7.d1();
            if (f32Var.o()) {
                str = "kbd_height_land3";
            } else {
                str = "kbd_height";
            }
            i = d1.getInt(str, bm.M(200.0f));
        }
        int i3 = i + f32Var.T.e;
        if (z) {
            i3 += bm.M(200.0f);
        }
        int i4 = f32Var.h0;
        if (i4 > 0) {
            xw3 j0 = f32Var.j0();
            if (j0 != null) {
                i2 = j0.getMeasuredHeight();
            } else {
                i2 = 0;
            }
            return Math.max(bm.M(100.0f), Math.min(i3, ((i4 - f32Var.T.c) - f32Var.N0()) - i2));
        }
        return i3;
    }

    @Override
    public final boolean w() {
        return false;
    }

    @Override
    public final boolean w0(vd2 vd2Var) {
        return false;
    }

    @Override
    public final void w1(vd2 vd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        v11.u(vd2Var.getContext(), str);
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final boolean y0(long j) {
        return false;
    }

    @Override
    public final boolean y1() {
        return false;
    }

    @Override
    public final boolean z0() {
        return false;
    }

    @Override
    public final void B1() {
    }

    @Override
    public final void H() {
    }

    @Override
    public final void I() {
    }

    @Override
    public final void S0() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void e2() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void l2() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void r0() {
    }

    @Override
    public final void D0(vd2 vd2Var) {
    }

    @Override
    public final void F(vd2 vd2Var) {
    }

    @Override
    public final void H1(vd2 vd2Var) {
    }

    @Override
    public final void J1(vd2 vd2Var) {
    }

    @Override
    public final void K(Object obj) {
    }

    @Override
    public final void K0(vd2 vd2Var) {
    }

    @Override
    public final void O(vd2 vd2Var) {
    }

    @Override
    public final void O0(vd2 vd2Var) {
    }

    @Override
    public final void O1(vd2 vd2Var) {
    }

    @Override
    public final void Q(vd2 vd2Var) {
    }

    @Override
    public final void S(pa7 pa7Var) {
    }

    @Override
    public final void W0(vd2 vd2Var) {
    }

    @Override
    public final void X(int i) {
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void a1(vd2 vd2Var) {
    }

    @Override
    public final void c1(vd2 vd2Var) {
    }

    @Override
    public final void d0(pa7 pa7Var) {
    }

    @Override
    public final void f2(vd2 vd2Var) {
    }

    @Override
    public final void g0(String str) {
    }

    @Override
    public final void h(boolean z) {
    }

    @Override
    public final void i0(TLRPC.User user) {
    }

    @Override
    public final void j0(vd2 vd2Var) {
    }

    @Override
    public final void j1(vd2 vd2Var) {
    }

    @Override
    public final void k(vd2 vd2Var) {
    }

    @Override
    public final void n2(vd2 vd2Var) {
    }

    @Override
    public final void p1(ma7 ma7Var) {
    }

    @Override
    public void s(int i) {
    }

    @Override
    public void v(int i) {
    }

    @Override
    public final void x1(vd2 vd2Var) {
    }

    @Override
    public final void z(vd2 vd2Var) {
    }

    @Override
    public final void A1(vd2 vd2Var, qr0 qr0Var) {
    }

    @Override
    public final void B0(vd2 vd2Var, boolean z) {
    }

    @Override
    public final void J0(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void L1(String str, String str2) {
    }

    @Override
    public final void N1(vd2 vd2Var, lb8 lb8Var) {
    }

    @Override
    public final void T(vd2 vd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void V1(vd2 vd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void h0(vd2 vd2Var, int i) {
    }

    @Override
    public final void l0(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void o1(vd2 vd2Var, boolean z) {
    }

    @Override
    public final void t1(vd2 vd2Var, int i) {
    }

    @Override
    public final void u0(vd2 vd2Var, long j) {
    }

    @Override
    public final void E(vd2 vd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void G1(vd2 vd2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void L(vd2 vd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void M0(vd2 vd2Var, float f, float f2) {
    }

    @Override
    public final void b2(vd2 vd2Var, float f, float f2) {
    }

    @Override
    public final void i1(vd2 vd2Var, float f, float f2) {
    }

    @Override
    public final void i2(vd2 vd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void n(pa7 pa7Var, View view, int i) {
    }

    @Override
    public final void n0(vd2 vd2Var, int i, int i2) {
    }

    @Override
    public final void u(vd2 vd2Var, float f, float f2) {
    }

    @Override
    public final void u1(vd2 vd2Var, boolean z, boolean z2) {
    }

    public oo6(Object obj) {
        this.a = obj;
    }

    public oo6(int i, int i2, int... iArr) {
        yw5[] yw5VarArr = new yw5[(iArr.length / 2) + 1];
        this.a = yw5VarArr;
        yw5 yw5Var = new yw5(i, i2);
        int i3 = 0;
        yw5VarArr[0] = yw5Var;
        while (i3 < iArr.length / 2) {
            int i4 = i3 + 1;
            int i5 = i3 << 1;
            ((yw5[]) this.a)[i4] = new yw5(iArr[i5], iArr[i5 + 1]);
            i3 = i4;
        }
    }

    public oo6(Context context, iwb iwbVar) {
        vy0 vy0Var = new vy0(1, iwbVar, context, false);
        this.a = vy0Var;
        vy0Var.G();
    }

    @Override
    public final void V(vd2 vd2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void m(vd2 vd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void q0(vd2 vd2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void y(vd2 vd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void G(vd2 vd2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void X0(vd2 vd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void e1(vd2 vd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void U1(vd2 vd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void a0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void v1(pa7 pa7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    @Override
    public final void x0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
