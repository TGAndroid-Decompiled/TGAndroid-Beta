package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.media.MediaExtractor;
import android.net.Uri;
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
import java.io.Closeable;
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
public final class sxa implements xfb, nd2, ty7, OnCompleteListener, mh9, xld, xmd {
    public final byte a;
    public Object b;
    public Object c;

    public sxa(byte b) {
        this.a = b;
        switch (b) {
            case 17:
                this.b = new ConcurrentHashMap(16, 0.75f, 10);
                this.c = new ReferenceQueue();
                return;
            default:
                this.c = new Object();
                return;
        }
    }

    public static String m(sxa sxaVar) {
        List<String> list = (List) sxaVar.c;
        StringBuilder sb = new StringBuilder("com.google.android.gms.cast.CATEGORY_CAST");
        String str = (String) sxaVar.b;
        if (str != null) {
            String upperCase = str.toUpperCase(Locale.ROOT);
            if (upperCase.matches("[A-F0-9]+")) {
                sb.append("/");
                sb.append(upperCase);
            } else {
                ih6.i("Invalid application ID: ".concat(str));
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
                    af1.b(str2);
                    if (!z) {
                        sb.append(",");
                    }
                    if (!af1.a.matcher(str2).matches()) {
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
                ih6.i("Must specify at least one namespace");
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
    public final boolean D(td2 td2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean D1(an anVar) {
        return false;
    }

    @Override
    public final kbd F0(View view, kbd kbdVar) {
        mqc mqcVar = (mqc) this.c;
        kbd i = qpc.i(view, kbdVar);
        if (i.a.n()) {
            return i;
        }
        Rect rect = (Rect) this.b;
        rect.left = i.b();
        rect.top = i.d();
        rect.right = i.c();
        rect.bottom = i.a();
        int childCount = mqcVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            kbd b = qpc.b(mqcVar.getChildAt(i2), i);
            rect.left = Math.min(b.b(), rect.left);
            rect.top = Math.min(b.d(), rect.top);
            rect.right = Math.min(b.c(), rect.right);
            rect.bottom = Math.min(b.a(), rect.bottom);
        }
        return i.f(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override
    public final boolean G0(td2 td2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final ul8 J1() {
        return null;
    }

    @Override
    public final boolean L1(long j) {
        return ((asb) this.c).r;
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final String O0(td2 td2Var) {
        return null;
    }

    @Override
    public final int P(td2 td2Var) {
        return 0;
    }

    @Override
    public final qw1 R() {
        return null;
    }

    @Override
    public final boolean R1(ca7 ca7Var) {
        return true;
    }

    @Override
    public final boolean S0(td2 td2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean V1(td2 td2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean W1(td2 td2Var) {
        return false;
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final CharacterStyle Z(td2 td2Var) {
        return null;
    }

    public final View a(int i, int i2, int i3, int i4) {
        int i5;
        x22 x22Var = (x22) this.c;
        cpc cpcVar = (cpc) this.b;
        int u = cpcVar.u();
        int F = cpcVar.F();
        if (i2 > i) {
            i5 = 1;
        } else {
            i5 = -1;
        }
        View view = null;
        while (i != i2) {
            View N = cpcVar.N(i);
            int q = cpcVar.q(N);
            int Q = cpcVar.Q(N);
            x22Var.b = u;
            x22Var.c = F;
            x22Var.d = q;
            x22Var.e = Q;
            if (i3 != 0) {
                x22Var.a = i3;
                if (x22Var.a()) {
                    return N;
                }
            }
            if (i4 != 0) {
                x22Var.a = i4;
                if (x22Var.a()) {
                    view = N;
                }
            }
            i += i5;
        }
        return view;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        int i;
        switch (this.a) {
            case 11:
                ogd ogdVar = new ogd((zd4) this.b, (TaskCompletionSource) obj2, (byte) 1);
                fgd fgdVar = (fgd) ((chd) obj).k();
                Parcel c = fgdVar.c();
                tfd.c(c, ogdVar);
                tfd.b(c, (ep) this.c);
                c.writeStrongBinder(null);
                fgdVar.d(c, 2);
                return;
            default:
                zd4 zd4Var = (zd4) this.b;
                p0e p0eVar = (p0e) obj;
                kce kceVar = new kce(zd4Var, (TaskCompletionSource) obj2);
                Context context = zd4Var.a;
                try {
                    i = fcd.a(context).b(0, context.getPackageName()).versionCode;
                } catch (PackageManager.NameNotFoundException unused) {
                    i = 0;
                }
                rg9 rg9Var = (rg9) this.c;
                rg9Var.f = i;
                r6e r6eVar = (r6e) p0eVar.k();
                hp hpVar = new hp(new bs2(-1, -1, 0, true), true);
                hpVar.c = false;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
                int i2 = bud.a;
                obtain.writeStrongBinder(kceVar);
                obtain.writeInt(1);
                rg9Var.writeToParcel(obtain, 0);
                obtain.writeInt(1);
                hpVar.writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    r6eVar.a.transact(1, obtain, obtain2, 0);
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
    public final boolean b0() {
        return false;
    }

    public final String c(String str) {
        Resources resources = (Resources) this.b;
        int identifier = resources.getIdentifier(str, "string", (String) this.c);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    public final boolean d(View view) {
        x22 x22Var = (x22) this.c;
        cpc cpcVar = (cpc) this.b;
        int u = cpcVar.u();
        int F = cpcVar.F();
        int q = cpcVar.q(view);
        int Q = cpcVar.Q(view);
        x22Var.b = u;
        x22Var.c = F;
        x22Var.d = q;
        x22Var.e = Q;
        x22Var.a = 24579;
        return x22Var.a();
    }

    @Override
    public final String e() {
        return "tg|" + ((Uri) this.b).getQueryParameter("id") + "|" + ((Long) this.c);
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final void h(String str, long j, int i, imd imdVar, long j2, long j3) {
        int i2;
        qmd qmdVar = (qmd) this.c;
        if (((xmd) this.b) != null) {
            if (i == 2001) {
                Object[] objArr = {Integer.valueOf(qmdVar.i)};
                dk6 dk6Var = qmdVar.a;
                Log.w(dk6Var.a, dk6Var.d("Possibility of local queue out of sync with receiver queue. Refetching sequence number. Current Local Sequence Number = %d", objArr));
                Iterator it = ((ph9) qmdVar.h.b).i.iterator();
                while (it.hasNext()) {
                    ((oh9) it.next()).o();
                }
                i2 = 2001;
            } else {
                i2 = i;
            }
            ((xmd) this.b).h(str, j, i2, imdVar, j2, j3);
        }
    }

    public final synchronized void i(boolean z, boolean z2) {
        boolean z3 = false;
        if (z) {
            if (((PowerManager.WakeLock) this.c) == null) {
                if (((Context) this.b).checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    hod.f("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                PowerManager powerManager = (PowerManager) ((Context) this.b).getSystemService("power");
                if (powerManager == null) {
                    hod.f("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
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
    public final boolean i2(int i) {
        return false;
    }

    @Override
    public final Closeable j(MediaExtractor mediaExtractor) {
        yfb yfbVar = new yfb(((Long) this.c).longValue(), (Uri) this.b);
        mediaExtractor.setDataSource(yfbVar);
        return yfbVar;
    }

    @Override
    public final boolean j0(td2 td2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean j2(td2 td2Var, ca7 ca7Var) {
        return false;
    }

    @Override
    public final void l(String str, long j, long j2, long j3) {
        xmd xmdVar = (xmd) this.b;
        if (xmdVar != null) {
            xmdVar.l(str, j, j2, j3);
        }
    }

    @Override
    public final mub l2() {
        return null;
    }

    @Override
    public final boolean m1() {
        return false;
    }

    @Override
    public final boolean n0(td2 td2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final boolean n1(ca7 ca7Var) {
        return kq1.a(ca7Var);
    }

    @Override
    public final boolean o1(td2 td2Var, int i) {
        return false;
    }

    @Override
    public final void onComplete(Task task) {
        switch (this.a) {
            case 9:
                wcd wcdVar = (wcd) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                synchronized (wcdVar.f) {
                    wcdVar.e.remove(taskCompletionSource);
                }
                return;
            default:
                ((Map) ((qec) this.c).c).remove((TaskCompletionSource) this.b);
                return;
        }
    }

    @Override
    public final boolean r0(td2 td2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final String t(long j) {
        String trim = ((EditTextBoldCursor) this.b).getText().toString().trim();
        if (trim.length() > 16) {
            trim = trim.substring(0, 16);
        }
        if (!((asb) this.c).r && TextUtils.isEmpty(trim)) {
            return null;
        }
        return trim;
    }

    public final String toString() {
        switch (this.a) {
            case 8:
                return "Bounds{lower=" + ((xv5) this.b) + " upper=" + ((xv5) this.c) + "}";
            default:
                return super.toString();
        }
    }

    @Override
    public final boolean u0(td2 td2Var) {
        return false;
    }

    @Override
    public final int v0() {
        return 0;
    }

    @Override
    public final boolean x0(long j) {
        return ((asb) this.c).s;
    }

    @Override
    public final void x1(td2 td2Var, TLRPC.WebPage webPage, String str, boolean z) {
        v11.u(td2Var.getContext(), str);
    }

    @Override
    public final boolean z1() {
        return false;
    }

    @Override
    public final Object zzp() {
        boolean z;
        Map map;
        wjd wjdVar = (wjd) this.b;
        fjd fjdVar = (fjd) this.c;
        fjdVar.getClass();
        if (wjd.e()) {
            z = ((Boolean) wjd.c(new af3("gms:phenotype:phenotype_flag:debug_disable_caching"))).booleanValue();
        } else {
            z = false;
        }
        if (z) {
            map = fjdVar.a();
        } else {
            map = fjdVar.e;
        }
        if (map == null) {
            synchronized (fjdVar.d) {
                Map map2 = fjdVar.e;
                map = map2;
                if (map2 == null) {
                    HashMap a = fjdVar.a();
                    fjdVar.e = a;
                    map = a;
                }
            }
        }
        if (map == null) {
            map = Collections.EMPTY_MAP;
        }
        return (String) map.get(wjdVar.b);
    }

    @Override
    public final void C1() {
    }

    @Override
    public final void T0() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void k2() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void q0() {
    }

    @Override
    public final void C0(td2 td2Var) {
    }

    @Override
    public final void F(td2 td2Var) {
    }

    @Override
    public final void H1(td2 td2Var) {
    }

    @Override
    public final void I1(td2 td2Var) {
    }

    @Override
    public final void K0(td2 td2Var) {
    }

    @Override
    public final void N1(td2 td2Var) {
    }

    @Override
    public final void O(td2 td2Var) {
    }

    @Override
    public final void P0(td2 td2Var) {
    }

    @Override
    public final void Q(td2 td2Var) {
    }

    @Override
    public final void S(ca7 ca7Var) {
    }

    @Override
    public final void X(int i) {
    }

    @Override
    public final void X0(td2 td2Var) {
    }

    @Override
    public final void b1(td2 td2Var) {
    }

    @Override
    public final void c0(ca7 ca7Var) {
    }

    @Override
    public final void d1(td2 td2Var) {
    }

    @Override
    public final void e2(td2 td2Var) {
    }

    @Override
    public final void f0(String str) {
    }

    @Override
    public final void i0(td2 td2Var) {
    }

    @Override
    public final void k(td2 td2Var) {
    }

    @Override
    public final void k1(td2 td2Var) {
    }

    @Override
    public final void m2(td2 td2Var) {
    }

    @Override
    public final void q1(z97 z97Var) {
    }

    @Override
    public final void y1(td2 td2Var) {
    }

    @Override
    public final void z(td2 td2Var) {
    }

    @Override
    public final void A0(td2 td2Var, boolean z) {
    }

    @Override
    public final void B1(td2 td2Var, rr0 rr0Var) {
    }

    @Override
    public final void I0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void K1(String str, String str2) {
    }

    @Override
    public final void M1(td2 td2Var, cb8 cb8Var) {
    }

    @Override
    public final void T(td2 td2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U1(td2 td2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void g0(td2 td2Var, int i) {
    }

    @Override
    public final void k0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void p1(td2 td2Var, boolean z) {
    }

    @Override
    public final void s0(td2 td2Var, long j) {
    }

    @Override
    public final void u1(td2 td2Var, int i) {
    }

    public sxa(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    public sxa(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public sxa(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public sxa(String str, List list) {
        this.a = (byte) 22;
        this.b = str;
        this.c = list;
    }

    public sxa(qec qecVar, TaskCompletionSource taskCompletionSource) {
        this.a = (byte) 12;
        this.b = taskCompletionSource;
        Objects.requireNonNull(qecVar);
        this.c = qecVar;
    }

    public sxa(h6d h6dVar) {
        this.a = (byte) 20;
        this.c = h6dVar == null ? null : h6dVar.b;
    }

    public sxa(Context context) {
        this.a = (byte) 2;
        f5f.h(context);
        Resources resources = context.getResources();
        this.b = resources;
        this.c = resources.getResourcePackageName(2131689567);
    }

    public sxa(int i) {
        this.a = (byte) 0;
        Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ALPHA_8);
        this.b = createBitmap;
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        this.c = new BitmapShader(createBitmap, tileMode, tileMode);
    }

    public sxa(cpc cpcVar) {
        this.a = (byte) 4;
        this.b = cpcVar;
        ?? obj = new Object();
        obj.a = 0;
        this.c = obj;
    }

    public sxa(byte b, boolean z) {
        this.a = b;
    }

    public sxa(WindowInsetsAnimation.Bounds bounds) {
        this.a = (byte) 8;
        this.b = tad.f(bounds);
        this.c = tad.e(bounds);
    }

    public sxa(mqc mqcVar) {
        this.a = (byte) 5;
        this.c = mqcVar;
        this.b = new Rect();
    }

    @Override
    public final void E(td2 td2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void G1(td2 td2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void L(td2 td2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void N0(td2 td2Var, float f, float f2) {
    }

    @Override
    public final void a2(td2 td2Var, float f, float f2) {
    }

    @Override
    public final void h2(td2 td2Var, boolean z, boolean z2) {
    }

    @Override
    public final void j1(td2 td2Var, float f, float f2) {
    }

    @Override
    public final void m0(td2 td2Var, int i, int i2) {
    }

    @Override
    public final void u(td2 td2Var, float f, float f2) {
    }

    @Override
    public final void v1(td2 td2Var, boolean z, boolean z2) {
    }

    @Override
    public final void V(td2 td2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void n(td2 td2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void p0(td2 td2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void y(td2 td2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void G(td2 td2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void Y0(td2 td2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void f1(td2 td2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void T1(td2 td2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void w1(ca7 ca7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
