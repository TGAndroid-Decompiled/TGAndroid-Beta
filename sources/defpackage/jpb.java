package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.PowerManager;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Log;
import android.view.View;
import android.view.WindowInsetsAnimation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class jpb implements gd2, lw7, OnCompleteListener, cf9, qjd, qkd {
    public final byte a;
    public Object b;
    public Object c;

    public jpb(byte b) {
        this.a = b;
        switch (b) {
            case 14:
                this.b = new ConcurrentHashMap(16, 0.75f, 10);
                this.c = new ReferenceQueue();
                return;
            default:
                this.b = new Object();
                return;
        }
    }

    public static String f(jpb jpbVar) {
        List<String> list = (List) jpbVar.c;
        StringBuilder sb = new StringBuilder("com.google.android.gms.cast.CATEGORY_CAST");
        String str = (String) jpbVar.b;
        if (str != null) {
            String upperCase = str.toUpperCase(Locale.ROOT);
            if (upperCase.matches("[A-F0-9]+")) {
                sb.append("/");
                sb.append(upperCase);
            } else {
                pf6.i("Invalid application ID: ".concat(str));
                return null;
            }
        }
        if (list != null) {
            if (!list.isEmpty()) {
                if (str == null) {
                    sb.append("/");
                }
                sb.append("/");
                boolean z = true;
                for (String str2 : list) {
                    re1.b(str2);
                    if (!z) {
                        sb.append(",");
                    }
                    if (!re1.a.matcher(str2).matches()) {
                        StringBuilder sb2 = new StringBuilder(str2.length());
                        for (int i = 0; i < str2.length(); i++) {
                            char charAt = str2.charAt(i);
                            if ((charAt < 'A' || charAt > 'Z') && ((charAt < 'a' || charAt > 'z') && ((charAt < '0' || charAt > '9') && charAt != '_' && charAt != '-' && charAt != '.' && charAt != ':'))) {
                                sb2.append(String.format("%%%04x", Integer.valueOf(charAt)));
                            } else {
                                sb2.append(charAt);
                            }
                        }
                        str2 = sb2.toString();
                    }
                    sb.append(str2);
                    z = false;
                }
            } else {
                pf6.i("Must specify at least one namespace");
                return null;
            }
        }
        if (str == null && list == null) {
            sb.append("/");
        }
        if (list == null) {
            sb.append("/");
        }
        sb.append("//ALLOW_IPV6");
        return sb.toString();
    }

    @Override
    public final boolean A1(pm pmVar) {
        return false;
    }

    @Override
    public final boolean E(md2 md2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean G0(md2 md2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final ij8 J1() {
        return null;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final boolean L1(long j) {
        return ((ppb) this.c).s;
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final String M0(md2 md2Var) {
        return null;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final int P(md2 md2Var) {
        return 0;
    }

    @Override
    public final boolean P0(md2 md2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean R1(u87 u87Var) {
        return true;
    }

    @Override
    public final lw1 S() {
        return null;
    }

    @Override
    public final boolean V1(md2 md2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean W1(md2 md2Var) {
        return false;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    public final View a(int i, int i2, int i3, int i4) {
        int i5;
        t22 t22Var = (t22) this.c;
        wmc wmcVar = (wmc) this.b;
        int A = wmcVar.A();
        int K = wmcVar.K();
        if (i2 > i) {
            i5 = 1;
        } else {
            i5 = -1;
        }
        View view = null;
        while (i != i2) {
            View R = wmcVar.R(i);
            int r = wmcVar.r(R);
            int T = wmcVar.T(R);
            t22Var.b = A;
            t22Var.c = K;
            t22Var.d = r;
            t22Var.e = T;
            if (i3 != 0) {
                t22Var.a = i3;
                if (t22Var.a()) {
                    return R;
                }
            }
            if (i4 != 0) {
                t22Var.a = i4;
                if (t22Var.a()) {
                    view = R;
                }
            }
            i += i5;
        }
        return view;
    }

    @Override
    public final CharacterStyle a0(md2 md2Var) {
        return null;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        int i;
        switch (this.a) {
            case 8:
                hed hedVar = new hed((jd4) this.b, (TaskCompletionSource) obj2, (byte) 1);
                ydd yddVar = (ydd) ((ved) obj).k();
                Parcel c = yddVar.c();
                mdd.c(c, hedVar);
                mdd.b(c, (so) this.c);
                c.writeStrongBinder(null);
                yddVar.d(c, 2);
                return;
            default:
                jd4 jd4Var = (jd4) this.b;
                jyd jydVar = (jyd) obj;
                dae daeVar = new dae(jd4Var, (TaskCompletionSource) obj2);
                Context context = jd4Var.a;
                try {
                    i = z9d.a(context).c(0, context.getPackageName()).versionCode;
                } catch (PackageManager.NameNotFoundException unused) {
                    i = 0;
                }
                he9 he9Var = (he9) this.c;
                he9Var.f = i;
                k4e k4eVar = (k4e) jydVar.k();
                vo voVar = new vo(new tr2(-1, -1, 0, true), true);
                voVar.c = false;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
                int i2 = urd.a;
                obtain.writeStrongBinder(daeVar);
                obtain.writeInt(1);
                he9Var.writeToParcel(obtain, 0);
                obtain.writeInt(1);
                voVar.writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    k4eVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
        }
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final void b0(String str, long j, int i, bkd bkdVar, long j2, long j3) {
        int i2;
        jkd jkdVar = (jkd) this.c;
        if (((qkd) this.b) != null) {
            if (i == 2001) {
                Object[] objArr = {Integer.valueOf(jkdVar.i)};
                ki6 ki6Var = jkdVar.a;
                Log.w(ki6Var.a, ki6Var.d("Possibility of local queue out of sync with receiver queue. Refetching sequence number. Current Local Sequence Number = %d", objArr));
                Iterator it = ((ff9) jkdVar.h.b).i.iterator();
                while (it.hasNext()) {
                    ((ef9) it.next()).o();
                }
                i2 = 2001;
            } else {
                i2 = i;
            }
            ((qkd) this.b).b0(str, j, i2, bkdVar, j2, j3);
        }
    }

    public final boolean c(View view) {
        t22 t22Var = (t22) this.c;
        wmc wmcVar = (wmc) this.b;
        int A = wmcVar.A();
        int K = wmcVar.K();
        int r = wmcVar.r(view);
        int T = wmcVar.T(view);
        t22Var.b = A;
        t22Var.c = K;
        t22Var.d = r;
        t22Var.e = T;
        t22Var.a = 24579;
        return t22Var.a();
    }

    @Override
    public final boolean c0() {
        return false;
    }

    public final synchronized void e(boolean z, boolean z2) {
        boolean z3 = false;
        if (z) {
            if (((PowerManager.WakeLock) this.c) == null) {
                if (((Context) this.b).checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    amd.f("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                PowerManager powerManager = (PowerManager) ((Context) this.b).getSystemService("power");
                if (powerManager == null) {
                    amd.f("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                    return;
                }
                PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                this.c = newWakeLock;
                newWakeLock.setReferenceCounted(false);
            }
        }
        PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) this.c;
        if (wakeLock == null) {
            return;
        }
        if (z && z2) {
            z3 = true;
        }
        if (z3) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final boolean i1() {
        return false;
    }

    @Override
    public final boolean i2(int i) {
        return false;
    }

    @Override
    public final boolean j1(u87 u87Var) {
        return dq1.a(u87Var);
    }

    @Override
    public final boolean j2(md2 md2Var, u87 u87Var) {
        return false;
    }

    @Override
    public final boolean k0(md2 md2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k1(md2 md2Var, int i) {
        return false;
    }

    @Override
    public final asb l2() {
        return null;
    }

    @Override
    public final boolean o0(md2 md2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final void onComplete(Task task) {
        switch (this.a) {
            case 6:
                pad padVar = (pad) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                synchronized (padVar.f) {
                    padVar.e.remove(taskCompletionSource);
                }
                return;
            default:
                ((Map) ((qib) this.c).c).remove((TaskCompletionSource) this.b);
                return;
        }
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        goc gocVar = (goc) this.c;
        d9d i = knc.i(view, d9dVar);
        if (i.a.n()) {
            return i;
        }
        Rect rect = (Rect) this.b;
        rect.left = i.b();
        rect.top = i.d();
        rect.right = i.c();
        rect.bottom = i.a();
        int childCount = gocVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            d9d b = knc.b(gocVar.getChildAt(i2), i);
            rect.left = Math.min(b.b(), rect.left);
            rect.top = Math.min(b.d(), rect.top);
            rect.right = Math.min(b.c(), rect.right);
            rect.bottom = Math.min(b.a(), rect.bottom);
        }
        return i.f(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override
    public final boolean s0(md2 md2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final void t0(String str, long j, long j2, long j3) {
        qkd qkdVar = (qkd) this.b;
        if (qkdVar != null) {
            qkdVar.t0(str, j, j2, j3);
        }
    }

    public final String toString() {
        switch (this.a) {
            case 5:
                return "Bounds{lower=" + ((gu5) this.b) + " upper=" + ((gu5) this.c) + "}";
            default:
                return super.toString();
        }
    }

    @Override
    public final String u(long j) {
        String trim = ((EditTextBoldCursor) this.b).getText().toString().trim();
        if (trim.length() > 16) {
            trim = trim.substring(0, 16);
        }
        if (!((ppb) this.c).s && TextUtils.isEmpty(trim)) {
            return null;
        }
        return trim;
    }

    @Override
    public final void u1(md2 md2Var, TLRPC.WebPage webPage, String str, boolean z) {
        l11.u(md2Var.getContext(), str);
    }

    @Override
    public final boolean w0(md2 md2Var) {
        return false;
    }

    @Override
    public final boolean w1() {
        return false;
    }

    @Override
    public final boolean y0(long j) {
        return ((ppb) this.c).w;
    }

    @Override
    public final Object zzp() {
        boolean z;
        Map map;
        qhd qhdVar = (qhd) this.b;
        zgd zgdVar = (zgd) this.c;
        zgdVar.getClass();
        if (qhd.e()) {
            z = ((Boolean) qhd.c(new jv2("gms:phenotype:phenotype_flag:debug_disable_caching"))).booleanValue();
        } else {
            z = false;
        }
        if (z) {
            map = zgdVar.a();
        } else {
            map = zgdVar.e;
        }
        if (map == null) {
            synchronized (zgdVar.d) {
                Map map2 = zgdVar.e;
                map = map2;
                if (map2 == null) {
                    HashMap a = zgdVar.a();
                    zgdVar.e = a;
                    map = a;
                }
            }
        }
        if (map == null) {
            map = Collections.EMPTY_MAP;
        }
        return (String) map.get(qhdVar.b);
    }

    @Override
    public final void Q0() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void k2() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void r0() {
    }

    @Override
    public final void z1() {
    }

    @Override
    public final void A(md2 md2Var) {
    }

    @Override
    public final void C0(md2 md2Var) {
    }

    @Override
    public final void G(md2 md2Var) {
    }

    @Override
    public final void G1(md2 md2Var) {
    }

    @Override
    public final void I1(md2 md2Var) {
    }

    @Override
    public final void J0(md2 md2Var) {
    }

    @Override
    public final void N0(md2 md2Var) {
    }

    @Override
    public final void N1(md2 md2Var) {
    }

    @Override
    public final void O(md2 md2Var) {
    }

    @Override
    public final void Q(md2 md2Var) {
    }

    @Override
    public final void T(u87 u87Var) {
    }

    @Override
    public final void T0(md2 md2Var) {
    }

    @Override
    public final void X0(md2 md2Var) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void Z0(md2 md2Var) {
    }

    @Override
    public final void d0(u87 u87Var) {
    }

    @Override
    public final void e2(md2 md2Var) {
    }

    @Override
    public final void g0(String str) {
    }

    @Override
    public final void h1(md2 md2Var) {
    }

    @Override
    public final void j0(md2 md2Var) {
    }

    @Override
    public final void l(md2 md2Var) {
    }

    @Override
    public final void m2(md2 md2Var) {
    }

    @Override
    public final void n1(r87 r87Var) {
    }

    @Override
    public final void v1(md2 md2Var) {
    }

    @Override
    public final void A0(md2 md2Var, boolean z) {
    }

    @Override
    public final void I0(md2 md2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void K1(String str, String str2) {
    }

    @Override
    public final void M1(md2 md2Var, r88 r88Var) {
    }

    @Override
    public final void U(md2 md2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U1(md2 md2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void h0(md2 md2Var, int i) {
    }

    @Override
    public final void l0(md2 md2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void l1(md2 md2Var, boolean z) {
    }

    @Override
    public final void q1(md2 md2Var, int i) {
    }

    @Override
    public final void u0(md2 md2Var, long j) {
    }

    @Override
    public final void y1(md2 md2Var, gr0 gr0Var) {
    }

    public jpb(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    public jpb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public jpb(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public jpb(String str, List list) {
        this.a = (byte) 19;
        this.b = str;
        this.c = list;
    }

    public jpb(qib qibVar, TaskCompletionSource taskCompletionSource) {
        this.a = (byte) 9;
        this.b = taskCompletionSource;
        Objects.requireNonNull(qibVar);
        this.c = qibVar;
    }

    public jpb(c4d c4dVar) {
        this.a = (byte) 17;
        this.b = c4dVar == null ? null : c4dVar.b;
    }

    public jpb(wmc wmcVar) {
        this.a = (byte) 1;
        this.b = wmcVar;
        ?? obj = new Object();
        obj.a = 0;
        this.c = obj;
    }

    public jpb(byte b, boolean z) {
        this.a = b;
    }

    public jpb(WindowInsetsAnimation.Bounds bounds) {
        this.a = (byte) 5;
        this.b = m8d.f(bounds);
        this.c = m8d.e(bounds);
    }

    public jpb(goc gocVar) {
        this.a = (byte) 2;
        this.c = gocVar;
        this.b = new Rect();
    }

    @Override
    public final void F(md2 md2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void F1(md2 md2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void K0(md2 md2Var, float f, float f2) {
    }

    @Override
    public final void L(md2 md2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void a2(md2 md2Var, float f, float f2) {
    }

    @Override
    public final void f1(md2 md2Var, float f, float f2) {
    }

    @Override
    public final void h2(md2 md2Var, boolean z, boolean z2) {
    }

    @Override
    public final void n0(md2 md2Var, int i, int i2) {
    }

    @Override
    public final void r1(md2 md2Var, boolean z, boolean z2) {
    }

    @Override
    public final void v(md2 md2Var, float f, float f2) {
    }

    @Override
    public final void W(md2 md2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void p(md2 md2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void q0(md2 md2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void z(md2 md2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void H(md2 md2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void U0(md2 md2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void b1(md2 md2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void T1(md2 md2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void t1(u87 u87Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
