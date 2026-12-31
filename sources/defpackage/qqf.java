package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public class qqf implements khb, OnCompleteListener, fe9 {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public qqf(String str, byte b) {
        this.a = b;
        switch (b) {
            case 12:
                qqf qqfVar = new qqf((byte) 11);
                this.c = qqfVar;
                this.d = qqfVar;
                this.b = str;
                return;
            case 16:
                qqf qqfVar2 = new qqf((byte) 13);
                this.c = qqfVar2;
                this.d = qqfVar2;
                this.b = str;
                return;
            case 21:
                qqf qqfVar3 = new qqf((byte) 15);
                this.c = qqfVar3;
                this.d = qqfVar3;
                this.b = str;
                return;
            default:
                xc9 xc9Var = new xc9((byte) 29, false);
                this.c = xc9Var;
                this.d = xc9Var;
                this.b = str;
                return;
        }
    }

    public static void c(Context context, yjf yjfVar, Runnable runnable) {
        qqf qqfVar = new qqf((byte) 3);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = rf6.M0(2131743608, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        LinearLayout j = dd8.j(context, 1);
        TextView textView = new TextView(context);
        textView.setLetterSpacing(0.025f);
        bwe.X(textView, ave.d5, null);
        textView.setTextSize(1, 14.0f);
        j.addView(textView, g2i.t(-1, -2, 0, 24, 0, 24, 0));
        bh2 bh2Var = new bh2(1, null, context);
        qqfVar.b = bh2Var;
        bh2Var.getTextView().getLayoutParams().width = -1;
        ((bh2) qqfVar.b).getTextView().setTextSize(1, 14.0f);
        j.addView((bh2) qqfVar.b, g2i.t(-1, 48, 3, 8, 0, 8, 0));
        boolean[] zArr = new boolean[1];
        textView.setText(pm.X2(rf6.M0(2131752862, null)));
        ((bh2) qqfVar.b).e(pm.S2(rf6.M0(2131752863, null), -1, 0, new ch1(context, (byte) 28), null), "", false, false, false);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(rf6.M0(2131751694, null), new kf((byte) 1, yjfVar, zArr));
        alertDialog$Builder.g(rf6.M0(2131752532, null), new v8f((byte) 29));
        qqfVar.c = bfVar;
        bfVar.show();
        TextView textView2 = (TextView) ((bf) qqfVar.c).d(-1);
        qqfVar.d = textView2;
        textView2.setEnabled(false);
        ((TextView) qqfVar.d).setAlpha(0.5f);
        ((bh2) qqfVar.b).setOnClickListener(new p4f(qqfVar, (byte) 11));
        ((bh2) qqfVar.b).setBackground(ave.d0(ave.v0(null, ave.c6, false), 7, -1));
        ((bf) qqfVar.c).setOnDismissListener(new ph(zArr, runnable));
    }

    @Override
    public final long F(int i) {
        boolean z;
        long[] jArr = (long[]) this.d;
        boolean z2 = false;
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        a7i.f(z);
        if (i < jArr.length) {
            z2 = true;
        }
        a7i.f(z2);
        return jArr[i];
    }

    @Override
    public final List Z(long j) {
        List list = (List) this.b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            long[] jArr = (long[]) this.c;
            int i2 = i << 1;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                r8g r8gVar = (r8g) list.get(i);
                v43 v43Var = r8gVar.a;
                if (v43Var.e == -3.4028235E38f) {
                    arrayList2.add(r8gVar);
                } else {
                    arrayList.add(v43Var);
                }
            }
        }
        Collections.sort(arrayList2, new p5g((byte) 2));
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            v43 v43Var2 = ((r8g) arrayList2.get(i3)).a;
            arrayList.add(new v43(v43Var2.a, v43Var2.b, v43Var2.c, v43Var2.d, (-1) - i3, 1, v43Var2.g, v43Var2.h, v43Var2.i, v43Var2.n, v43Var2.o, v43Var2.j, v43Var2.k, v43Var2.l, v43Var2.m, v43Var2.p, v43Var2.q, v43Var2.r));
        }
        return arrayList;
    }

    public final void a(r55 r55Var) {
        try {
            t9i t9iVar = (t9i) this.c;
            nig nigVar = new nig(r55Var);
            Parcel R = t9iVar.R();
            hug.c(R, nigVar);
            t9iVar.V(R, 9);
        } catch (RemoteException e) {
            scg.j(e);
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z;
        psg psgVar = (psg) this.b;
        String str = (String) this.c;
        t56 t56Var = (t56) this.d;
        qui quiVar = (qui) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        if (psgVar.G == 2) {
            z = true;
        } else {
            z = false;
        }
        z6i.j("Not connected to device", z);
        pkg pkgVar = (pkg) quiVar.k();
        Parcel R = pkgVar.R();
        R.writeString(str);
        ytg.c(R, t56Var);
        pkgVar.W(R, 13);
        synchronized (psgVar.s) {
            if (psgVar.p != null) {
                psgVar.i(2477);
            }
            psgVar.p = taskCompletionSource;
        }
    }

    public final kqf b(ti2 ti2Var, String str) {
        boolean isInstance;
        kqf I;
        oqf oqfVar = (oqf) this.c;
        rqf rqfVar = (rqf) this.b;
        rqfVar.getClass();
        LinkedHashMap linkedHashMap = rqfVar.a;
        kqf kqfVar = (kqf) linkedHashMap.get(str);
        Class cls = ti2Var.a;
        cls.getClass();
        Map map = ti2.b;
        map.getClass();
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            isInstance = pef.b(num.intValue(), kqfVar);
        } else {
            if (cls.isPrimitive()) {
                cls = w1i.a(fd9.a(cls));
            }
            isInstance = cls.isInstance(kqfVar);
        }
        if (isInstance) {
            if (oqfVar instanceof yx9) {
                yx9 yx9Var = (yx9) oqfVar;
                kqfVar.getClass();
                o66 o66Var = yx9Var.d;
                if (o66Var != null) {
                    cq cqVar = yx9Var.e;
                    cqVar.getClass();
                    l2i.a(kqfVar, cqVar, o66Var);
                }
            }
            kqfVar.getClass();
            return kqfVar;
        }
        fn7 fn7Var = new fn7((m23) this.d);
        ((LinkedHashMap) fn7Var.a).put(wii.e, str);
        try {
            I = oqfVar.I(ti2Var, fn7Var);
        } catch (Error unused) {
            I = oqfVar.I(ti2Var, k23.b);
        }
        I.getClass();
        kqf kqfVar2 = (kqf) linkedHashMap.put(str, I);
        if (kqfVar2 != null) {
            kqfVar2.a();
        }
        return I;
    }

    public final void d(int i, String str, String str2) {
        ((HashMap) this.b).put(str, str2);
        ((HashMap) this.c).put(str2, str);
        ((HashMap) this.d).put(str, Integer.valueOf(i));
    }

    @Override
    public final int e(long j) {
        long[] jArr = (long[]) this.d;
        int b = pjf.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    public final void f(Object obj, String str) {
        qqf qqfVar = new qqf((byte) 11);
        ((qqf) this.d).d = qqfVar;
        this.d = qqfVar;
        qqfVar.c = obj;
        qqfVar.b = str;
    }

    @Override
    public final void onComplete(Task task) {
        String str = (String) this.c;
        ScheduledFuture scheduledFuture = (ScheduledFuture) this.d;
        zoa zoaVar = ((bu9) this.b).a;
        synchronized (zoaVar) {
            zoaVar.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    public final String toString() {
        String str = "";
        switch (this.a) {
            case 9:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.b);
                sb.append('{');
                xc9 xc9Var = (xc9) this.c;
                while (true) {
                    xc9Var = (xc9) xc9Var.c;
                    if (xc9Var != null) {
                        Object obj = xc9Var.b;
                        sb.append(str);
                        if (obj != null && obj.getClass().isArray()) {
                            String deepToString = Arrays.deepToString(new Object[]{obj});
                            sb.append((CharSequence) deepToString, 1, deepToString.length() - 1);
                        } else {
                            sb.append(obj);
                        }
                        str = ", ";
                    } else {
                        sb.append('}');
                        return sb.toString();
                    }
                }
                break;
            case 12:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.b);
                sb2.append('{');
                qqf qqfVar = (qqf) ((qqf) this.c).d;
                while (qqfVar != null) {
                    Object obj2 = qqfVar.c;
                    sb2.append(str);
                    String str2 = (String) qqfVar.b;
                    if (str2 != null) {
                        sb2.append(str2);
                        sb2.append('=');
                    }
                    if (obj2 != null && obj2.getClass().isArray()) {
                        String deepToString2 = Arrays.deepToString(new Object[]{obj2});
                        sb2.append((CharSequence) deepToString2, 1, deepToString2.length() - 1);
                    } else {
                        sb2.append(obj2);
                    }
                    qqfVar = (qqf) qqfVar.d;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            case 16:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.b);
                sb3.append('{');
                qqf qqfVar2 = (qqf) ((qqf) this.c).d;
                while (qqfVar2 != null) {
                    Object obj3 = qqfVar2.c;
                    sb3.append(str);
                    String str3 = (String) qqfVar2.b;
                    if (str3 != null) {
                        sb3.append(str3);
                        sb3.append('=');
                    }
                    if (obj3 != null && obj3.getClass().isArray()) {
                        String deepToString3 = Arrays.deepToString(new Object[]{obj3});
                        sb3.append((CharSequence) deepToString3, 1, deepToString3.length() - 1);
                    } else {
                        sb3.append(obj3);
                    }
                    qqfVar2 = (qqf) qqfVar2.d;
                    str = ", ";
                }
                sb3.append('}');
                return sb3.toString();
            case 21:
                StringBuilder sb4 = new StringBuilder(32);
                sb4.append((String) this.b);
                sb4.append('{');
                qqf qqfVar3 = (qqf) ((qqf) this.c).d;
                while (qqfVar3 != null) {
                    Object obj4 = qqfVar3.c;
                    sb4.append(str);
                    String str4 = (String) qqfVar3.b;
                    if (str4 != null) {
                        sb4.append(str4);
                        sb4.append('=');
                    }
                    if (obj4 != null && obj4.getClass().isArray()) {
                        String deepToString4 = Arrays.deepToString(new Object[]{obj4});
                        sb4.append((CharSequence) deepToString4, 1, deepToString4.length() - 1);
                    } else {
                        sb4.append(obj4);
                    }
                    qqfVar3 = (qqf) qqfVar3.d;
                    str = ", ";
                }
                sb4.append('}');
                return sb4.toString();
            default:
                return super.toString();
        }
    }

    @Override
    public final int y0() {
        return ((long[]) this.d).length;
    }

    public qqf(Object obj, String str, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = str;
        this.d = obj2;
    }

    public qqf() {
        this.a = (byte) 14;
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
    }

    public qqf(ie9 ie9Var) {
        this.a = (byte) 10;
        this.d = ie9Var;
        this.c = new AtomicLong((se1.b.nextLong() & 65535) * 10000);
    }

    public qqf(o2a o2aVar, t9i t9iVar) {
        this.a = (byte) 6;
        this.c = t9iVar;
        z6i.h(o2aVar);
        this.b = o2aVar;
    }

    public qqf(byte b) {
        this.a = b;
    }

    public qqf(rqf rqfVar, oqf oqfVar, m23 m23Var) {
        this.a = (byte) 0;
        rqfVar.getClass();
        oqfVar.getClass();
        m23Var.getClass();
        this.b = rqfVar;
        this.c = oqfVar;
        this.d = m23Var;
    }

    public qqf(ArrayList arrayList) {
        this.a = (byte) 4;
        this.b = DesugarCollections.unmodifiableList(new ArrayList(arrayList));
        this.c = new long[arrayList.size() << 1];
        for (int i = 0; i < arrayList.size(); i++) {
            r8g r8gVar = (r8g) arrayList.get(i);
            int i2 = i << 1;
            long[] jArr = (long[]) this.c;
            jArr[i2] = r8gVar.b;
            jArr[i2 + 1] = r8gVar.c;
        }
        long[] jArr2 = (long[]) this.c;
        long[] copyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.d = copyOf;
        Arrays.sort(copyOf);
    }

    public qqf(View view, xrf xrfVar) {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        this.a = (byte) 1;
        ie ieVar = new ie(this, (byte) 21);
        this.b = view;
        this.c = xrfVar;
        view.addOnAttachStateChangeListener(ieVar);
        if (!view.isAttachedToWindow() || (viewTreeObserver2 = (ViewTreeObserver) this.d) == (viewTreeObserver = view.getViewTreeObserver())) {
            return;
        }
        if (viewTreeObserver2 != null) {
            if (viewTreeObserver2.isAlive()) {
                ((ViewTreeObserver) this.d).removeOnPreDrawListener(xrfVar);
            }
            this.d = null;
        }
        this.d = viewTreeObserver;
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.addOnPreDrawListener(xrfVar);
        }
    }

    public qqf(wzf wzfVar, nxc nxcVar, wud wudVar) {
        this.a = (byte) 2;
        this.d = wzfVar;
        this.b = nxcVar;
        this.c = wudVar;
    }
}
