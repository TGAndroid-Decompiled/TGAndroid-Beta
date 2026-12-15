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
public final class hza implements vhb, sd2, yz7, OnCompleteListener, ui9, dod, dpd {
    public final byte a;
    public Object b;
    public Object c;

    public hza(byte b) {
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

    public static String k(hza hzaVar) {
        List<String> list = (List) hzaVar.c;
        StringBuilder sb = new StringBuilder("com.google.android.gms.cast.CATEGORY_CAST");
        String str = (String) hzaVar.b;
        if (str != null) {
            String upperCase = str.toUpperCase(Locale.ROOT);
            if (upperCase.matches("[A-F0-9]+")) {
                sb.append("/");
                sb.append(upperCase);
            } else {
                ji6.j("Invalid application ID: ".concat(str));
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
                    ef1.b(str2);
                    if (!z) {
                        sb.append(",");
                    }
                    if (!ef1.a.matcher(str2).matches()) {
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
                ji6.j("Must specify at least one namespace");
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
    public final boolean A1(db7 db7Var) {
        return ds1.a(db7Var);
    }

    @Override
    public final boolean B1(yd2 yd2Var, int i) {
        return false;
    }

    @Override
    public final kwb B2() {
        return null;
    }

    @Override
    public final boolean F0(yd2 yd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final boolean G(yd2 yd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean H0(yd2 yd2Var) {
        return false;
    }

    @Override
    public final int I0() {
        return 0;
    }

    @Override
    public final void J1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        v11.u(yd2Var.getContext(), str);
    }

    @Override
    public final boolean M1() {
        return false;
    }

    @Override
    public final boolean N0(long j) {
        return ((ztb) this.c).s;
    }

    @Override
    public final boolean P() {
        return false;
    }

    @Override
    public final boolean R() {
        return false;
    }

    @Override
    public final boolean S1(bn bnVar) {
        return false;
    }

    @Override
    public final int W() {
        return 0;
    }

    @Override
    public final boolean X0(yd2 yd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final int Y(yd2 yd2Var) {
        return 0;
    }

    @Override
    public final an8 Y1() {
        return null;
    }

    @Override
    public final boolean a() {
        return true;
    }

    @Override
    public final qw1 a0() {
        return null;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        int i;
        switch (this.a) {
            case 11:
                tid tidVar = new tid((qe4) this.b, (TaskCompletionSource) obj2, (byte) 1);
                kid kidVar = (kid) ((jjd) obj).k();
                Parcel c = kidVar.c();
                yhd.c(c, tidVar);
                yhd.b(c, (fp) this.c);
                c.writeStrongBinder(null);
                kidVar.d(c, 2);
                return;
            default:
                qe4 qe4Var = (qe4) this.b;
                w2e w2eVar = (w2e) obj;
                qee qeeVar = new qee(qe4Var, (TaskCompletionSource) obj2);
                Context context = qe4Var.a;
                try {
                    i = led.a(context).b(0, context.getPackageName()).versionCode;
                } catch (PackageManager.NameNotFoundException unused) {
                    i = 0;
                }
                zh9 zh9Var = (zh9) this.c;
                zh9Var.f = i;
                x8e x8eVar = (x8e) w2eVar.k();
                ip ipVar = new ip(new ns2(-1, -1, 0, true), true);
                ipVar.c = false;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
                int i2 = gwd.a;
                obtain.writeStrongBinder(qeeVar);
                obtain.writeInt(1);
                zh9Var.writeToParcel(obtain, 0);
                obtain.writeInt(1);
                ipVar.writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    x8eVar.a.transact(1, obtain, obtain2, 0);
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
    public final boolean b2(long j) {
        return ((ztb) this.c).r;
    }

    @Override
    public final String c() {
        return "tg|" + ((Uri) this.b).getQueryParameter("id") + "|" + ((Long) this.c);
    }

    public final View d(int i, int i2, int i3, int i4) {
        int i5;
        x22 x22Var = (x22) this.c;
        hrc hrcVar = (hrc) this.b;
        int h0 = hrcVar.h0();
        int O0 = hrcVar.O0();
        if (i2 > i) {
            i5 = 1;
        } else {
            i5 = -1;
        }
        View view = null;
        while (i != i2) {
            View C1 = hrcVar.C1(i);
            int L = hrcVar.L(C1);
            int U1 = hrcVar.U1(C1);
            x22Var.b = h0;
            x22Var.c = O0;
            x22Var.d = L;
            x22Var.e = U1;
            if (i3 != 0) {
                x22Var.a = i3;
                if (x22Var.a()) {
                    return C1;
                }
            }
            if (i4 != 0) {
                x22Var.a = i4;
                if (x22Var.a()) {
                    view = C1;
                }
            }
            i += i5;
        }
        return view;
    }

    public final String e(String str) {
        Resources resources = (Resources) this.b;
        int identifier = resources.getIdentifier(str, "string", (String) this.c);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    @Override
    public final String e1(yd2 yd2Var) {
        return null;
    }

    @Override
    public final Closeable f(MediaExtractor mediaExtractor) {
        whb whbVar = new whb(((Long) this.c).longValue(), (Uri) this.b);
        mediaExtractor.setDataSource(whbVar);
        return whbVar;
    }

    @Override
    public final boolean f0() {
        return false;
    }

    @Override
    public final boolean f2(db7 db7Var) {
        return true;
    }

    @Override
    public final void g(String str, long j, int i, ood oodVar, long j2, long j3) {
        int i2;
        wod wodVar = (wod) this.c;
        if (((dpd) this.b) != null) {
            if (i == 2001) {
                Object[] objArr = {Integer.valueOf(wodVar.i)};
                el6 el6Var = wodVar.a;
                Log.w(el6Var.a, el6Var.d("Possibility of local queue out of sync with receiver queue. Refetching sequence number. Current Local Sequence Number = %d", objArr));
                Iterator it = ((xi9) wodVar.h.b).i.iterator();
                while (it.hasNext()) {
                    ((wi9) it.next()).o();
                }
                i2 = 2001;
            } else {
                i2 = i;
            }
            ((dpd) this.b).g(str, j, i2, oodVar, j2, j3);
        }
    }

    @Override
    public final CharacterStyle g0(yd2 yd2Var) {
        return null;
    }

    public final boolean h(View view) {
        x22 x22Var = (x22) this.c;
        hrc hrcVar = (hrc) this.b;
        int h0 = hrcVar.h0();
        int O0 = hrcVar.O0();
        int L = hrcVar.L(view);
        int U1 = hrcVar.U1(view);
        x22Var.b = h0;
        x22Var.c = O0;
        x22Var.d = L;
        x22Var.e = U1;
        x22Var.a = 24579;
        return x22Var.a();
    }

    @Override
    public final void i(String str, long j, long j2, long j3) {
        dpd dpdVar = (dpd) this.b;
        if (dpdVar != null) {
            dpdVar.i(str, j, j2, j3);
        }
    }

    public final synchronized void j(boolean z, boolean z2) {
        boolean z3 = false;
        if (z) {
            if (((PowerManager.WakeLock) this.c) == null) {
                if (((Context) this.b).checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    nqd.f("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                PowerManager powerManager = (PowerManager) ((Context) this.b).getSystemService("power");
                if (powerManager == null) {
                    nqd.f("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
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
    public final boolean j1(yd2 yd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean j2(yd2 yd2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean k0() {
        return false;
    }

    @Override
    public final boolean k2(yd2 yd2Var) {
        return false;
    }

    @Override
    public final boolean m() {
        return true;
    }

    @Override
    public final void onComplete(Task task) {
        switch (this.a) {
            case 9:
                bfd bfdVar = (bfd) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                synchronized (bfdVar.f) {
                    bfdVar.e.remove(taskCompletionSource);
                }
                return;
            default:
                ((Map) ((ugc) this.c).c).remove((TaskCompletionSource) this.b);
                return;
        }
    }

    @Override
    public final rdd r1(View view, rdd rddVar) {
        rsc rscVar = (rsc) this.c;
        rdd i = vrc.i(view, rddVar);
        if (i.a.n()) {
            return i;
        }
        Rect rect = (Rect) this.b;
        rect.left = i.b();
        rect.top = i.d();
        rect.right = i.c();
        rect.bottom = i.a();
        int childCount = rscVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            rdd b = vrc.b(rscVar.getChildAt(i2), i);
            rect.left = Math.min(b.b(), rect.left);
            rect.top = Math.min(b.d(), rect.top);
            rect.right = Math.min(b.c(), rect.right);
            rect.bottom = Math.min(b.a(), rect.bottom);
        }
        return i.f(rect.left, rect.top, rect.right, rect.bottom);
    }

    public final String toString() {
        switch (this.a) {
            case 8:
                return "Bounds{lower=" + ((xw5) this.b) + " upper=" + ((xw5) this.c) + "}";
            default:
                return super.toString();
        }
    }

    @Override
    public final boolean u0(yd2 yd2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean w2(int i) {
        return false;
    }

    @Override
    public final String x(long j) {
        String trim = ((EditTextBoldCursor) this.b).getText().toString().trim();
        if (trim.length() > 16) {
            trim = trim.substring(0, 16);
        }
        if (!((ztb) this.c).r && TextUtils.isEmpty(trim)) {
            return null;
        }
        return trim;
    }

    @Override
    public final boolean y2(yd2 yd2Var, db7 db7Var) {
        return false;
    }

    @Override
    public final boolean z0(yd2 yd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final boolean z1() {
        return false;
    }

    @Override
    public final Object zzp() {
        boolean z;
        Map map;
        dmd dmdVar = (dmd) this.b;
        mld mldVar = (mld) this.c;
        mldVar.getClass();
        if (dmd.e()) {
            z = ((Boolean) dmd.c(new bl9("gms:phenotype:phenotype_flag:debug_disable_caching", (byte) 2))).booleanValue();
        } else {
            z = false;
        }
        if (z) {
            map = mldVar.a();
        } else {
            map = mldVar.e;
        }
        if (map == null) {
            synchronized (mldVar.d) {
                Map map2 = mldVar.e;
                map = map2;
                if (map2 == null) {
                    HashMap a = mldVar.a();
                    mldVar.e = a;
                    map = a;
                }
            }
        }
        if (map == null) {
            map = Collections.EMPTY_MAP;
        }
        return (String) map.get(dmdVar.b);
    }

    @Override
    public final void D0() {
    }

    @Override
    public final void Q1() {
    }

    @Override
    public final void k1() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void s2() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void z2() {
    }

    @Override
    public final void E(yd2 yd2Var) {
    }

    @Override
    public final void E1(ab7 ab7Var) {
    }

    @Override
    public final void E2(yd2 yd2Var) {
    }

    @Override
    public final void K(yd2 yd2Var) {
    }

    @Override
    public final void L1(yd2 yd2Var) {
    }

    @Override
    public final void R0(yd2 yd2Var) {
    }

    @Override
    public final void W1(yd2 yd2Var) {
    }

    @Override
    public final void X(yd2 yd2Var) {
    }

    @Override
    public final void X1(yd2 yd2Var) {
    }

    @Override
    public final void Z(yd2 yd2Var) {
    }

    @Override
    public final void a1(yd2 yd2Var) {
    }

    @Override
    public final void b0(db7 db7Var) {
    }

    @Override
    public final void d2(yd2 yd2Var) {
    }

    @Override
    public final void e0(int i) {
    }

    @Override
    public final void f1(yd2 yd2Var) {
    }

    @Override
    public final void l0(db7 db7Var) {
    }

    @Override
    public final void n0(String str) {
    }

    @Override
    public final void n1(yd2 yd2Var) {
    }

    @Override
    public final void p1(yd2 yd2Var) {
    }

    @Override
    public final void r(yd2 yd2Var) {
    }

    @Override
    public final void s1(yd2 yd2Var) {
    }

    @Override
    public final void t0(yd2 yd2Var) {
    }

    @Override
    public final void t2(yd2 yd2Var) {
    }

    @Override
    public final void y1(yd2 yd2Var) {
    }

    @Override
    public final void D1(yd2 yd2Var, boolean z) {
    }

    @Override
    public final void G0(yd2 yd2Var, long j) {
    }

    @Override
    public final void G1(yd2 yd2Var, int i) {
    }

    @Override
    public final void N1(yd2 yd2Var, rr0 rr0Var) {
    }

    @Override
    public final void Q0(yd2 yd2Var, boolean z) {
    }

    @Override
    public final void Z0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void a2(String str, String str2) {
    }

    @Override
    public final void c0(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void c2(yd2 yd2Var, kc8 kc8Var) {
    }

    @Override
    public final void i2(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void o0(yd2 yd2Var, int i) {
    }

    @Override
    public final void x0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    public hza(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    public hza(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public hza(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public hza(String str, List list) {
        this.a = (byte) 22;
        this.b = str;
        this.c = list;
    }

    public hza(ugc ugcVar, TaskCompletionSource taskCompletionSource) {
        this.a = (byte) 12;
        this.b = taskCompletionSource;
        Objects.requireNonNull(ugcVar);
        this.c = ugcVar;
    }

    public hza(q8d q8dVar) {
        this.a = (byte) 20;
        this.c = q8dVar == null ? null : q8dVar.b;
    }

    public hza(Context context) {
        this.a = (byte) 2;
        n7f.h(context);
        Resources resources = context.getResources();
        this.b = resources;
        this.c = resources.getResourcePackageName(2131689567);
    }

    public hza(int i) {
        this.a = (byte) 0;
        Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ALPHA_8);
        this.b = createBitmap;
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        this.c = new BitmapShader(createBitmap, tileMode, tileMode);
    }

    public hza(hrc hrcVar) {
        this.a = (byte) 4;
        this.b = hrcVar;
        ?? obj = new Object();
        obj.a = 0;
        this.c = obj;
    }

    public hza(byte b, boolean z) {
        this.a = b;
    }

    public hza(WindowInsetsAnimation.Bounds bounds) {
        this.a = (byte) 8;
        this.b = add.f(bounds);
        this.c = add.e(bounds);
    }

    public hza(rsc rscVar) {
        this.a = (byte) 5;
        this.c = rscVar;
        this.b = new Rect();
    }

    @Override
    public final void B(yd2 yd2Var, float f, float f2) {
    }

    @Override
    public final void H1(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void J(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void Q(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void V1(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void b1(yd2 yd2Var, float f, float f2) {
    }

    @Override
    public final void q2(yd2 yd2Var, float f, float f2) {
    }

    @Override
    public final void u2(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void w1(yd2 yd2Var, float f, float f2) {
    }

    @Override
    public final void y0(yd2 yd2Var, int i, int i2) {
    }

    @Override
    public final void C0(yd2 yd2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void D(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void d0(yd2 yd2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void t(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void N(yd2 yd2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void o1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void t1(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void h2(yd2 yd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void I1(db7 db7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
