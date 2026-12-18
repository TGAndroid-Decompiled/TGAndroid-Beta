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
public final class hsa implements tc9, tl0, npb, ve2, i68, OnCompleteListener, qp9, nyd, lzd {
    public final byte a;
    public Object b;
    public Object c;

    public hsa(byte b) {
        this.a = b;
        switch (b) {
            case 19:
                this.b = new ConcurrentHashMap(16, 0.75f, 10);
                this.c = new ReferenceQueue();
                return;
            default:
                this.b = new Object();
                return;
        }
    }

    public static String g(hsa hsaVar) {
        List<String> list = (List) hsaVar.c;
        StringBuilder sb = new StringBuilder("com.google.android.gms.cast.CATEGORY_CAST");
        String str = (String) hsaVar.b;
        if (str != null) {
            String upperCase = str.toUpperCase(Locale.ROOT);
            if (upperCase.matches("[A-F0-9]+")) {
                sb.append("/");
                sb.append(upperCase);
            } else {
                nn6.k("Invalid application ID: ".concat(str));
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
                    vf1.b(str2);
                    if (!z) {
                        sb.append(",");
                    }
                    if (!vf1.a.matcher(str2).matches()) {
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
                nn6.k("Must specify at least one namespace");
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
    public final boolean A(bf2 bf2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean H0(bf2 bf2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final qt8 H1() {
        return null;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final cod J0(View view, cod codVar) {
        z2d z2dVar = (z2d) this.c;
        cod i = c2d.i(view, codVar);
        if (i.a.n()) {
            return i;
        }
        Rect rect = (Rect) this.b;
        rect.left = i.b();
        rect.top = i.d();
        rect.right = i.c();
        rect.bottom = i.a();
        int childCount = z2dVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            cod b = c2d.b(z2dVar.getChildAt(i2), i);
            rect.left = Math.min(b.b(), rect.left);
            rect.top = Math.min(b.d(), rect.top);
            rect.right = Math.min(b.c(), rect.right);
            rect.bottom = Math.min(b.a(), rect.bottom);
        }
        return i.f(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final boolean K1(long j) {
        return ((a2c) this.c).r;
    }

    @Override
    public final uj6 L(o57 o57Var) {
        uj6 L = ((rd) this.b).L(o57Var);
        if (L == null) {
            return null;
        }
        return e4.o(L, new ez4(this, (byte) 2));
    }

    @Override
    public final boolean O1(ug7 ug7Var) {
        return true;
    }

    @Override
    public final int P() {
        return 0;
    }

    @Override
    public final String P0(bf2 bf2Var) {
        return null;
    }

    @Override
    public final int R(bf2 bf2Var) {
        return 0;
    }

    @Override
    public final boolean R0(bf2 bf2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean R1(bf2 bf2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final jx1 T() {
        return null;
    }

    @Override
    public final boolean U1(bf2 bf2Var) {
        return false;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    public final View a(int i, int i2, int i3, int i4) {
        int i5;
        z32 z32Var = (z32) this.c;
        o1d o1dVar = (o1d) this.b;
        int i0 = o1dVar.i0();
        int V0 = o1dVar.V0();
        if (i2 > i) {
            i5 = 1;
        } else {
            i5 = -1;
        }
        View view = null;
        while (i != i2) {
            View L1 = o1dVar.L1(i);
            int G = o1dVar.G(L1);
            int T1 = o1dVar.T1(L1);
            z32Var.b = i0;
            z32Var.c = V0;
            z32Var.d = G;
            z32Var.e = T1;
            if (i3 != 0) {
                z32Var.a = i3;
                if (z32Var.a()) {
                    return L1;
                }
            }
            if (i4 != 0) {
                z32Var.a = i4;
                if (z32Var.a()) {
                    view = L1;
                }
            }
            i += i5;
        }
        return view;
    }

    @Override
    public final CharacterStyle a0(bf2 bf2Var) {
        return null;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        int i;
        switch (this.a) {
            case 13:
                gtd gtdVar = new gtd((di4) this.b, (TaskCompletionSource) obj2, (byte) 1);
                xsd xsdVar = (xsd) ((wtd) obj).k();
                Parcel c = xsdVar.c();
                lsd.c(c, gtdVar);
                lsd.b(c, (gp) this.c);
                c.writeStrongBinder(null);
                xsdVar.d(c, 2);
                return;
            default:
                di4 di4Var = (di4) this.b;
                bde bdeVar = (bde) obj;
                woe woeVar = new woe(di4Var, (TaskCompletionSource) obj2);
                Context context = di4Var.a;
                try {
                    i = wod.a(context).c(0, context.getPackageName()).versionCode;
                } catch (PackageManager.NameNotFoundException unused) {
                    i = 0;
                }
                uo9 uo9Var = (uo9) this.c;
                uo9Var.f = i;
                dje djeVar = (dje) bdeVar.k();
                jp jpVar = new jp(new st2(-1, -1, 0, true), true);
                jpVar.c = false;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
                int i2 = n6e.a;
                obtain.writeStrongBinder(woeVar);
                obtain.writeInt(1);
                uo9Var.writeToParcel(obtain, 0);
                obtain.writeInt(1);
                jpVar.writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    djeVar.a.transact(1, obtain, obtain2, 0);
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
    public final uj6 b0(byte[] bArr) {
        return e4.o(((rd) this.b).b0(bArr), new ez4(this, (byte) 2));
    }

    @Override
    public final boolean b2(int i) {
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
    public final boolean c0() {
        return false;
    }

    @Override
    public final boolean c2(bf2 bf2Var, ug7 ug7Var) {
        return false;
    }

    @Override
    public final boolean d() {
        return true;
    }

    public final boolean e(View view) {
        z32 z32Var = (z32) this.c;
        o1d o1dVar = (o1d) this.b;
        int i0 = o1dVar.i0();
        int V0 = o1dVar.V0();
        int G = o1dVar.G(view);
        int T1 = o1dVar.T1(view);
        z32Var.b = i0;
        z32Var.c = V0;
        z32Var.d = G;
        z32Var.e = T1;
        z32Var.a = 24579;
        return z32Var.a();
    }

    @Override
    public final l4c e2() {
        return null;
    }

    public final synchronized void f(boolean z, boolean z2) {
        boolean z3 = false;
        if (z) {
            if (((PowerManager.WakeLock) this.c) == null) {
                if (((Context) this.b).checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    v0e.g("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                PowerManager powerManager = (PowerManager) ((Context) this.b).getSystemService("power");
                if (powerManager == null) {
                    v0e.g("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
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
    public final Object mo4get() {
        return new gsa((hta) ((tc9) this.b).mo4get(), (hta) ((tc9) this.c).mo4get());
    }

    @Override
    public final boolean h1() {
        return false;
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final boolean i1(ug7 ug7Var) {
        return fr1.a(ug7Var);
    }

    @Override
    public final void j(String str, long j, long j2, long j3) {
        lzd lzdVar = (lzd) this.b;
        if (lzdVar != null) {
            lzdVar.j(str, j, j2, j3);
        }
    }

    @Override
    public final boolean j0(bf2 bf2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean j1(bf2 bf2Var, int i) {
        return false;
    }

    @Override
    public final String l() {
        return "tg|" + ((Uri) this.b).getQueryParameter("id") + "|" + ((Long) this.c);
    }

    @Override
    public final boolean m0(bf2 bf2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final Closeable o(MediaExtractor mediaExtractor) {
        opb opbVar = new opb(((Long) this.c).longValue(), (Uri) this.b);
        mediaExtractor.setDataSource(opbVar);
        return opbVar;
    }

    @Override
    public final void onComplete(Task task) {
        switch (this.a) {
            case 11:
                npd npdVar = (npd) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                synchronized (npdVar.f) {
                    npdVar.e.remove(taskCompletionSource);
                }
                return;
            default:
                ((Map) ((iga) this.c).c).remove((TaskCompletionSource) this.b);
                return;
        }
    }

    @Override
    public final boolean q0(bf2 bf2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final void s1(bf2 bf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        l21.u(bf2Var.getContext(), str);
    }

    @Override
    public final String t(long j) {
        String trim = ((EditTextBoldCursor) this.b).getText().toString().trim();
        if (trim.length() > 16) {
            trim = trim.substring(0, 16);
        }
        if (!((a2c) this.c).r && TextUtils.isEmpty(trim)) {
            return null;
        }
        return trim;
    }

    public final String toString() {
        switch (this.a) {
            case 10:
                return "Bounds{lower=" + ((u16) this.b) + " upper=" + ((u16) this.c) + "}";
            default:
                return super.toString();
        }
    }

    @Override
    public final boolean u0(bf2 bf2Var) {
        return false;
    }

    @Override
    public final boolean u1() {
        return false;
    }

    @Override
    public final int v0() {
        return 0;
    }

    @Override
    public final void x(String str, long j, int i, ymd ymdVar, long j2, long j3) {
        int i2;
        ezd ezdVar = (ezd) this.c;
        if (((lzd) this.b) != null) {
            if (i == 2001) {
                Object[] objArr = {Integer.valueOf(ezdVar.i)};
                jq6 jq6Var = ezdVar.a;
                Log.w(jq6Var.a, jq6Var.d("Possibility of local queue out of sync with receiver queue. Refetching sequence number. Current Local Sequence Number = %d", objArr));
                Iterator it = ((tp9) ezdVar.h.b).i.iterator();
                while (it.hasNext()) {
                    ((sp9) it.next()).o();
                }
                i2 = 2001;
            } else {
                i2 = i;
            }
            ((lzd) this.b).x(str, j, i2, ymdVar, j2, j3);
        }
    }

    @Override
    public final boolean y0(long j) {
        return ((a2c) this.c).s;
    }

    @Override
    public final boolean z1(cn cnVar) {
        return false;
    }

    @Override
    public final Object zzp() {
        boolean z;
        Map map;
        nwd nwdVar = (nwd) this.b;
        zvd zvdVar = (zvd) this.c;
        zvdVar.getClass();
        if (nwd.e()) {
            z = ((Boolean) nwd.c(new ix2("gms:phenotype:phenotype_flag:debug_disable_caching", (byte) 2))).booleanValue();
        } else {
            z = false;
        }
        if (z) {
            map = zvdVar.a();
        } else {
            map = zvdVar.e;
        }
        if (map == null) {
            synchronized (zvdVar.d) {
                Map map2 = zvdVar.e;
                map = map2;
                if (map2 == null) {
                    HashMap a = zvdVar.a();
                    zvdVar.e = a;
                    map = a;
                }
            }
        }
        if (map == null) {
            map = Collections.EMPTY_MAP;
        }
        return (String) map.get(nwdVar.b);
    }

    @Override
    public final void S0() {
    }

    @Override
    public final void X1() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void k() {
    }

    @Override
    public final void p0() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void y1() {
    }

    @Override
    public final void D0(bf2 bf2Var) {
    }

    @Override
    public final void E(bf2 bf2Var) {
    }

    @Override
    public final void E1(bf2 bf2Var) {
    }

    @Override
    public final void G1(bf2 bf2Var) {
    }

    @Override
    public final void L0(bf2 bf2Var) {
    }

    @Override
    public final void M1(bf2 bf2Var) {
    }

    @Override
    public final void Q(bf2 bf2Var) {
    }

    @Override
    public final void Q0(bf2 bf2Var) {
    }

    @Override
    public final void S(bf2 bf2Var) {
    }

    @Override
    public final void T0(bf2 bf2Var) {
    }

    @Override
    public final void U(ug7 ug7Var) {
    }

    @Override
    public final void W0(bf2 bf2Var) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void Y0(bf2 bf2Var) {
    }

    @Override
    public final void Y1(bf2 bf2Var) {
    }

    @Override
    public final void d0(ug7 ug7Var) {
    }

    @Override
    public final void e0(String str) {
    }

    @Override
    public final void f2(bf2 bf2Var) {
    }

    @Override
    public final void g1(bf2 bf2Var) {
    }

    @Override
    public final void h0(bf2 bf2Var) {
    }

    @Override
    public final void l1(rg7 rg7Var) {
    }

    @Override
    public final void m(bf2 bf2Var) {
    }

    @Override
    public final void t1(bf2 bf2Var) {
    }

    @Override
    public final void z(bf2 bf2Var) {
    }

    public hsa(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override
    public final void B0(bf2 bf2Var, boolean z) {
    }

    @Override
    public final void I0(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void J1(String str, String str2) {
    }

    @Override
    public final void Q1(bf2 bf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void V(bf2 bf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void W(bf2 bf2Var, lb8 lb8Var) {
    }

    @Override
    public final void f0(bf2 bf2Var, int i) {
    }

    @Override
    public final void k0(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void k1(bf2 bf2Var, boolean z) {
    }

    @Override
    public final void p1(bf2 bf2Var, int i) {
    }

    @Override
    public final void t0(bf2 bf2Var, long j) {
    }

    @Override
    public final void v1(bf2 bf2Var, hs0 hs0Var) {
    }

    public hsa(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public hsa(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public hsa(String str, List list) {
        this.a = (byte) 24;
        this.b = str;
        this.c = list;
    }

    public hsa(iga igaVar, TaskCompletionSource taskCompletionSource) {
        this.a = (byte) 14;
        this.b = taskCompletionSource;
        Objects.requireNonNull(igaVar);
        this.c = igaVar;
    }

    public hsa(wid widVar) {
        this.a = (byte) 22;
        this.b = widVar == null ? null : widVar.b;
    }

    public hsa(Context context) {
        this.a = (byte) 4;
        mif.h(context);
        Resources resources = context.getResources();
        this.b = resources;
        this.c = resources.getResourcePackageName(2131689567);
    }

    public hsa(int i) {
        this.a = (byte) 2;
        Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ALPHA_8);
        this.b = createBitmap;
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        this.c = new BitmapShader(createBitmap, tileMode, tileMode);
    }

    public hsa(o1d o1dVar) {
        this.a = (byte) 6;
        this.b = o1dVar;
        ?? obj = new Object();
        obj.a = 0;
        this.c = obj;
    }

    public hsa(byte b, boolean z) {
        this.a = b;
    }

    public hsa(WindowInsetsAnimation.Bounds bounds) {
        this.a = (byte) 10;
        this.b = lnd.f(bounds);
        this.c = lnd.e(bounds);
    }

    public hsa(z2d z2dVar) {
        this.a = (byte) 7;
        this.c = z2dVar;
        this.b = new Rect();
    }

    @Override
    public final void D(bf2 bf2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void D1(bf2 bf2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void J(bf2 bf2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void M0(bf2 bf2Var, float f, float f2) {
    }

    @Override
    public final void W1(bf2 bf2Var, float f, float f2) {
    }

    @Override
    public final void a2(bf2 bf2Var, boolean z, boolean z2) {
    }

    @Override
    public final void f1(bf2 bf2Var, float f, float f2) {
    }

    @Override
    public final void l0(bf2 bf2Var, int i, int i2) {
    }

    @Override
    public final void q1(bf2 bf2Var, boolean z, boolean z2) {
    }

    @Override
    public final void v(bf2 bf2Var, float f, float f2) {
    }

    @Override
    public final void X(bf2 bf2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void o0(bf2 bf2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void p(bf2 bf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void y(bf2 bf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void H(bf2 bf2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void U0(bf2 bf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void a1(bf2 bf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void P1(bf2 bf2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void r1(ug7 ug7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
