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
public final class e6b implements tm0, orb, xf2, x78, OnCompleteListener, ir9, b1e, z1e {
    public final byte a;
    public Object b;
    public Object c;

    public e6b(byte b) {
        this.a = b;
        switch (b) {
            case 18:
                this.b = new ConcurrentHashMap(16, 0.75f, 10);
                this.c = new ReferenceQueue();
                return;
            default:
                this.b = new Object();
                return;
        }
    }

    public static String h(e6b e6bVar) {
        List<String> list = (List) e6bVar.c;
        StringBuilder sb = new StringBuilder("com.google.android.gms.cast.CATEGORY_CAST");
        String str = (String) e6bVar.b;
        if (str != null) {
            String upperCase = str.toUpperCase(Locale.ROOT);
            if (upperCase.matches("[A-F0-9]+")) {
                sb.append("/");
                sb.append(upperCase);
            } else {
                wo6.j("Invalid application ID: ".concat(str));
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
                    vg1.b(str2);
                    if (!z) {
                        sb.append(",");
                    }
                    if (!vg1.a.matcher(str2).matches()) {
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
                wo6.j("Must specify at least one namespace");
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
    public final boolean A(eg2 eg2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final rqd A1(View view, rqd rqdVar) {
        j5d j5dVar = (j5d) this.c;
        rqd i = m4d.i(view, rqdVar);
        if (i.a.n()) {
            return i;
        }
        Rect rect = (Rect) this.b;
        rect.left = i.b();
        rect.top = i.d();
        rect.right = i.c();
        rect.bottom = i.a();
        int childCount = j5dVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            rqd b = m4d.b(j5dVar.getChildAt(i2), i);
            rect.left = Math.min(b.b(), rect.left);
            rect.top = Math.min(b.d(), rect.top);
            rect.right = Math.min(b.c(), rect.right);
            rect.bottom = Math.min(b.a(), rect.bottom);
        }
        return i.f(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final boolean G0(eg2 eg2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final cv8 H1() {
        return null;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final dl6 J(a77 a77Var) {
        dl6 J = ((re) this.b).J(a77Var);
        if (J == null) {
            return null;
        }
        return e4.o(J, new j05(this, (byte) 2));
    }

    @Override
    public final boolean J1(long j) {
        return ((b4c) this.c).r;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final String O0(eg2 eg2Var) {
        return null;
    }

    @Override
    public final int P(eg2 eg2Var) {
        return 0;
    }

    @Override
    public final boolean Q0(eg2 eg2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean Q1(fi7 fi7Var) {
        return true;
    }

    @Override
    public final iy1 R() {
        return null;
    }

    @Override
    public final boolean T1(eg2 eg2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean V1(eg2 eg2Var) {
        return false;
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final CharacterStyle Y(eg2 eg2Var) {
        return null;
    }

    @Override
    public final dl6 Z(byte[] bArr) {
        return e4.o(((re) this.b).Z(bArr), new j05(this, (byte) 2));
    }

    public final View a(int i, int i2, int i3, int i4) {
        int i5;
        w42 w42Var = (w42) this.c;
        y3d y3dVar = (y3d) this.b;
        int h0 = y3dVar.h0();
        int U0 = y3dVar.U0();
        if (i2 > i) {
            i5 = 1;
        } else {
            i5 = -1;
        }
        View view = null;
        while (i != i2) {
            View L1 = y3dVar.L1(i);
            int C = y3dVar.C(L1);
            int U1 = y3dVar.U1(L1);
            w42Var.b = h0;
            w42Var.c = U0;
            w42Var.d = C;
            w42Var.e = U1;
            if (i3 != 0) {
                w42Var.a = i3;
                if (w42Var.a()) {
                    return L1;
                }
            }
            if (i4 != 0) {
                w42Var.a = i4;
                if (w42Var.a()) {
                    view = L1;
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
            case 12:
                tvd tvdVar = new tvd((hj4) this.b, (TaskCompletionSource) obj2, (byte) 1);
                kvd kvdVar = (kvd) ((jwd) obj).k();
                Parcel c = kvdVar.c();
                yud.c(c, tvdVar);
                yud.b(c, (gq) this.c);
                c.writeStrongBinder(null);
                kvdVar.d(c, 2);
                return;
            default:
                hj4 hj4Var = (hj4) this.b;
                sfe sfeVar = (sfe) obj;
                lre lreVar = new lre(hj4Var, (TaskCompletionSource) obj2);
                Context context = hj4Var.a;
                try {
                    i = lrd.a(context).c(0, context.getPackageName()).versionCode;
                } catch (PackageManager.NameNotFoundException unused) {
                    i = 0;
                }
                nq9 nq9Var = (nq9) this.c;
                nq9Var.f = i;
                tle tleVar = (tle) sfeVar.k();
                jq jqVar = new jq(new vu2(-1, -1, 0, true), true);
                jqVar.c = false;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
                int i2 = c9e.a;
                obtain.writeStrongBinder(lreVar);
                obtain.writeInt(1);
                nq9Var.writeToParcel(obtain, 0);
                obtain.writeInt(1);
                jqVar.writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    tleVar.a.transact(1, obtain, obtain2, 0);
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

    @Override
    public final boolean d() {
        return true;
    }

    public final boolean e(View view) {
        w42 w42Var = (w42) this.c;
        y3d y3dVar = (y3d) this.b;
        int h0 = y3dVar.h0();
        int U0 = y3dVar.U0();
        int C = y3dVar.C(view);
        int U1 = y3dVar.U1(view);
        w42Var.b = h0;
        w42Var.c = U0;
        w42Var.d = C;
        w42Var.e = U1;
        w42Var.a = 24579;
        return w42Var.a();
    }

    @Override
    public final boolean e1() {
        return false;
    }

    @Override
    public final boolean e2(int i) {
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final boolean f1(fi7 fi7Var) {
        return ds1.a(fi7Var);
    }

    @Override
    public final boolean f2(eg2 eg2Var, fi7 fi7Var) {
        return false;
    }

    public final synchronized void g(boolean z, boolean z2) {
        boolean z3 = false;
        if (z) {
            if (((PowerManager.WakeLock) this.c) == null) {
                if (((Context) this.b).checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    j3e.g("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                PowerManager powerManager = (PowerManager) ((Context) this.b).getSystemService("power");
                if (powerManager == null) {
                    j3e.g("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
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
    public final boolean g1(eg2 eg2Var, int i) {
        return false;
    }

    @Override
    public final n6c h2() {
        return null;
    }

    @Override
    public final boolean i0(eg2 eg2Var, boolean z) {
        return false;
    }

    @Override
    public final void l(String str, long j, long j2, long j3) {
        z1e z1eVar = (z1e) this.b;
        if (z1eVar != null) {
            z1eVar.l(str, j, j2, j3);
        }
    }

    @Override
    public final void m(String str, long j, int i, npd npdVar, long j2, long j3) {
        int i2;
        s1e s1eVar = (s1e) this.c;
        if (((z1e) this.b) != null) {
            if (i == 2001) {
                Object[] objArr = {Integer.valueOf(s1eVar.i)};
                sr6 sr6Var = s1eVar.a;
                Log.w(sr6Var.a, sr6Var.d("Possibility of local queue out of sync with receiver queue. Refetching sequence number. Current Local Sequence Number = %d", objArr));
                Iterator it = ((lr9) s1eVar.h.b).i.iterator();
                while (it.hasNext()) {
                    ((kr9) it.next()).o();
                }
                i2 = 2001;
            } else {
                i2 = i;
            }
            ((z1e) this.b).m(str, j, i2, npdVar, j2, j3);
        }
    }

    @Override
    public final boolean m0(eg2 eg2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final String n() {
        return "tg|" + ((Uri) this.b).getQueryParameter("id") + "|" + ((Long) this.c);
    }

    @Override
    public final void onComplete(Task task) {
        switch (this.a) {
            case 10:
                bsd bsdVar = (bsd) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                synchronized (bsdVar.f) {
                    bsdVar.e.remove(taskCompletionSource);
                }
                return;
            default:
                ((Map) ((s8b) this.c).c).remove((TaskCompletionSource) this.b);
                return;
        }
    }

    @Override
    public final Closeable p(MediaExtractor mediaExtractor) {
        prb prbVar = new prb(((Long) this.c).longValue(), (Uri) this.b);
        mediaExtractor.setDataSource(prbVar);
        return prbVar;
    }

    @Override
    public final boolean p0(eg2 eg2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final void r1(eg2 eg2Var, TLRPC.WebPage webPage, String str, boolean z) {
        m31.u(eg2Var.getContext(), str);
    }

    @Override
    public final String s(long j) {
        String trim = ((EditTextBoldCursor) this.b).getText().toString().trim();
        if (trim.length() > 16) {
            trim = trim.substring(0, 16);
        }
        if (!((b4c) this.c).r && TextUtils.isEmpty(trim)) {
            return null;
        }
        return trim;
    }

    @Override
    public final boolean s0(eg2 eg2Var) {
        return false;
    }

    @Override
    public final int t0() {
        return 0;
    }

    @Override
    public final boolean t1() {
        return false;
    }

    public final String toString() {
        switch (this.a) {
            case 9:
                return "Bounds{lower=" + ((b36) this.b) + " upper=" + ((b36) this.c) + "}";
            default:
                return super.toString();
        }
    }

    @Override
    public final boolean x0(long j) {
        return ((b4c) this.c).s;
    }

    @Override
    public final boolean y1(co coVar) {
        return false;
    }

    @Override
    public final Object zzp() {
        boolean z;
        Map map;
        bzd bzdVar = (bzd) this.b;
        nyd nydVar = (nyd) this.c;
        nydVar.getClass();
        if (bzd.e()) {
            z = ((Boolean) bzd.c(new oi3("gms:phenotype:phenotype_flag:debug_disable_caching"))).booleanValue();
        } else {
            z = false;
        }
        if (z) {
            map = nydVar.a();
        } else {
            map = nydVar.e;
        }
        if (map == null) {
            synchronized (nydVar.d) {
                Map map2 = nydVar.e;
                map = map2;
                if (map2 == null) {
                    HashMap a = nydVar.a();
                    nydVar.e = a;
                    map = a;
                }
            }
        }
        if (map == null) {
            map = Collections.EMPTY_MAP;
        }
        return (String) map.get(bzdVar.b);
    }

    @Override
    public final void R0() {
    }

    @Override
    public final void a2() {
    }

    @Override
    public final void g2() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void o0() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void x1() {
    }

    @Override
    public final void C0(eg2 eg2Var) {
    }

    @Override
    public final void E(eg2 eg2Var) {
    }

    @Override
    public final void E1(eg2 eg2Var) {
    }

    @Override
    public final void G1(eg2 eg2Var) {
    }

    @Override
    public final void L0(eg2 eg2Var) {
    }

    @Override
    public final void M1(eg2 eg2Var) {
    }

    @Override
    public final void O(eg2 eg2Var) {
    }

    @Override
    public final void P0(eg2 eg2Var) {
    }

    @Override
    public final void Q(eg2 eg2Var) {
    }

    @Override
    public final void S(fi7 fi7Var) {
    }

    @Override
    public final void S0(eg2 eg2Var) {
    }

    @Override
    public final void V0(eg2 eg2Var) {
    }

    @Override
    public final void W(int i) {
    }

    @Override
    public final void X0(eg2 eg2Var) {
    }

    @Override
    public final void b2(eg2 eg2Var) {
    }

    @Override
    public final void c0(fi7 fi7Var) {
    }

    @Override
    public final void d0(String str) {
    }

    @Override
    public final void d1(eg2 eg2Var) {
    }

    @Override
    public final void g0(eg2 eg2Var) {
    }

    @Override
    public final void i2(eg2 eg2Var) {
    }

    @Override
    public final void j1(ci7 ci7Var) {
    }

    @Override
    public final void k(eg2 eg2Var) {
    }

    @Override
    public final void s1(eg2 eg2Var) {
    }

    @Override
    public final void z(eg2 eg2Var) {
    }

    @Override
    public final void A0(eg2 eg2Var, boolean z) {
    }

    @Override
    public final void I0(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void I1(String str, String str2) {
    }

    @Override
    public final void S1(eg2 eg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void T(eg2 eg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U(eg2 eg2Var, ad8 ad8Var) {
    }

    @Override
    public final void e0(eg2 eg2Var, int i) {
    }

    @Override
    public final void h1(eg2 eg2Var, boolean z) {
    }

    @Override
    public final void j0(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void o1(eg2 eg2Var, int i) {
    }

    @Override
    public final void r0(eg2 eg2Var, long j) {
    }

    @Override
    public final void u1(eg2 eg2Var, ht0 ht0Var) {
    }

    public e6b(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    public e6b(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public e6b(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public e6b(String str, List list) {
        this.a = (byte) 23;
        this.b = str;
        this.c = list;
    }

    public e6b(s8b s8bVar, TaskCompletionSource taskCompletionSource) {
        this.a = (byte) 13;
        this.b = taskCompletionSource;
        Objects.requireNonNull(s8bVar);
        this.c = s8bVar;
    }

    public e6b(lld lldVar) {
        this.a = (byte) 21;
        this.b = lldVar == null ? null : lldVar.b;
    }

    public e6b(Context context) {
        this.a = (byte) 3;
        zkf.h(context);
        Resources resources = context.getResources();
        this.b = resources;
        this.c = resources.getResourcePackageName(2131689567);
    }

    public e6b(int i) {
        this.a = (byte) 1;
        Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ALPHA_8);
        this.b = createBitmap;
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        this.c = new BitmapShader(createBitmap, tileMode, tileMode);
    }

    public e6b(y3d y3dVar) {
        this.a = (byte) 5;
        this.b = y3dVar;
        ?? obj = new Object();
        obj.a = 0;
        this.c = obj;
    }

    public e6b(byte b, boolean z) {
        this.a = b;
    }

    public e6b(WindowInsetsAnimation.Bounds bounds) {
        this.a = (byte) 9;
        this.b = aqd.f(bounds);
        this.c = aqd.e(bounds);
    }

    public e6b(j5d j5dVar) {
        this.a = (byte) 6;
        this.c = j5dVar;
        this.b = new Rect();
    }

    @Override
    public final void C1(eg2 eg2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void D(eg2 eg2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void H(eg2 eg2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void M0(eg2 eg2Var, float f, float f2) {
    }

    @Override
    public final void Z1(eg2 eg2Var, float f, float f2) {
    }

    @Override
    public final void c1(eg2 eg2Var, float f, float f2) {
    }

    @Override
    public final void d2(eg2 eg2Var, boolean z, boolean z2) {
    }

    @Override
    public final void l0(eg2 eg2Var, int i, int i2) {
    }

    @Override
    public final void p1(eg2 eg2Var, boolean z, boolean z2) {
    }

    @Override
    public final void v(eg2 eg2Var, float f, float f2) {
    }

    @Override
    public final void V(eg2 eg2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void n0(eg2 eg2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void o(eg2 eg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void y(eg2 eg2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void F(eg2 eg2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void T0(eg2 eg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void Z0(eg2 eg2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void R1(eg2 eg2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void q1(fi7 fi7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
