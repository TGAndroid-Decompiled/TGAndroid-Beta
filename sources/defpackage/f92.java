package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.media.MediaCodecInfo;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Trace;
import android.text.SpannableString;
import android.view.View;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import com.google.android.gms.tasks.OnFailureListener;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.Executor;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.DataChannel;
import org.webrtc.NativeLifecycleLock;
public final class f92 implements fp9, wm7, re, y5f, l8, bx8, qs2, OnFailureListener, raa, NativeLifecycleLock.NativeRunnable, NativeLifecycleLock.NativeCallable, rg9, bf6, af6, nd3, ac4, du5 {
    public final byte a;
    public final Object b;
    public final Object c;

    public f92(al alVar, Object obj, long j) {
        this.a = (byte) 21;
        this.b = alVar;
        this.c = obj;
    }

    @Override
    public final int a(MediaCodecInfo mediaCodecInfo) {
        xn2 xn2Var = (xn2) this.c;
        xn2Var.getClass();
        if (v64.h(mediaCodecInfo, (String) this.b, xn2Var)) {
            return 0;
        }
        return Integer.MAX_VALUE;
    }

    @Override
    public final h16 b(wp9 wp9Var) {
        ule uleVar = (ule) this.c;
        i92 i92Var = (i92) ((gj2) this.b).c;
        h16 h16Var = new h16(i92Var, uleVar, wp9Var, false, false, true);
        i92Var.W = h16Var;
        return h16Var;
    }

    @Override
    public final void c(ey3 ey3Var) {
        byte b = this.a;
        Object obj = this.c;
        SpannableString spannableString = (SpannableString) this.b;
        switch (b) {
            case 7:
                nm.h3(new ip1(spannableString, ey3Var, (pg2) obj, (byte) 24));
                return;
            default:
                nm.h3(new ip1(spannableString, ey3Var, (wq2) obj, (byte) 25));
                return;
        }
    }

    @Override
    public final Object call() {
        Boolean lambda$send$7;
        lambda$send$7 = ((DataChannel) this.b).lambda$send$7((DataChannel.Buffer) this.c);
        return lambda$send$7;
    }

    @Override
    public final void d() {
        of2 of2Var = (of2) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        if (of2Var.c != null) {
            of2Var.h = actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
            of2Var.a();
        }
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 18:
                ((DataSettingsActivity) obj2).z0((Context) obj, view, i, f);
                return;
            default:
                ((an3) obj2).W3((zm3) obj, view, i);
                return;
        }
    }

    @Override
    public final void f(p5c p5cVar) {
        ((mf2) this.b).n0(p5cVar, (TwoStepVerificationActivity) this.c);
    }

    @Override
    public final void g(Canvas canvas, Bitmap bitmap, BitmapShader bitmapShader, int i, float f, int i2, int i3) {
        ImageReceiver imageReceiver = (ImageReceiver) this.c;
        ((sy9) this.b).a(canvas, bitmap, bitmapShader, imageReceiver.O0, imageReceiver.P0, imageReceiver.Q0, f, i2, i3);
    }

    @Override
    public final void h(Object obj, dp4 dp4Var) {
        ((bl) obj).x((fa4) this.c, new gj2(dp4Var, ((jc3) this.b).e));
    }

    @Override
    public final xb4[] i(Uri uri, Map map) {
        xb4 af3Var;
        bf3 bf3Var = (bf3) this.b;
        et4 et4Var = (et4) this.c;
        if (bf3Var.c.h(et4Var)) {
            af3Var = new apb(bf3Var.c.m(et4Var), null);
        } else {
            af3Var = new af3(et4Var);
        }
        return new xb4[]{af3Var};
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        al alVar = (al) this.b;
        switch (b) {
            case 20:
                ((bl) obj).u(alVar, (y07) this.c);
                return;
            default:
                ((bl) obj).onRenderedFirstFrame(alVar);
                return;
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        String str;
        r05 o05Var;
        String str2;
        t23 s23Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 13:
                l43 l43Var = (l43) obj2;
                CancellationSignal cancellationSignal = (CancellationSignal) obj;
                exc.getClass();
                if ((exc instanceof np) && n43.b.contains(Integer.valueOf(((np) exc).getStatusCode()))) {
                    str = "GET_INTERRUPTED";
                } else {
                    str = "GET_NO_CREDENTIALS";
                }
                String str3 = "During begin sign in, failure response from one tap: " + exc.getMessage();
                int hashCode = str.hashCode();
                if (hashCode != -1567968963) {
                    if (hashCode != -154594663) {
                        if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                            o05Var = new iw7(str3);
                        }
                        o05Var = new q05(str3, (byte) 2);
                    } else {
                        if (str.equals("GET_INTERRUPTED")) {
                            o05Var = new s05(str3);
                        }
                        o05Var = new q05(str3, (byte) 2);
                    }
                } else {
                    if (str.equals("GET_CANCELED_TAG")) {
                        o05Var = new o05(str3);
                    }
                    o05Var = new q05(str3, (byte) 2);
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!b53.a(cancellationSignal)) {
                    l43Var.f().execute(new k43(l43Var, o05Var, (byte) 0));
                    return;
                }
                return;
            default:
                s43 s43Var = (s43) obj2;
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj;
                exc.getClass();
                if ((exc instanceof np) && n43.b.contains(Integer.valueOf(((np) exc).getStatusCode()))) {
                    str2 = "CREATE_INTERRUPTED";
                } else {
                    str2 = "CREATE_UNKNOWN";
                }
                String str4 = "During create public key credential, fido registration failure: " + exc.getMessage();
                if (str2.equals("CREATE_CANCELED")) {
                    s23Var = new r23(str4);
                } else if (str2.equals("CREATE_INTERRUPTED")) {
                    s23Var = new v23(str4);
                } else {
                    s23Var = new s23(str4, (byte) 2);
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!b53.a(cancellationSignal2)) {
                    Executor executor = s43Var.g;
                    if (executor != null) {
                        executor.execute(new r43(s43Var, s23Var, (byte) 0));
                        return;
                    } else {
                        vy5.f("executor");
                        throw null;
                    }
                }
                return;
        }
    }

    @Override
    public final Object q0(vn2 vn2Var) {
        String str = (String) this.b;
        cs2 cs2Var = (cs2) this.c;
        try {
            Trace.beginSection(str);
            return cs2Var.f.q0(vn2Var);
        } finally {
            Trace.endSection();
        }
    }

    @Override
    public final void r(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void run(long j) {
        boolean z;
        byte b = this.a;
        boolean z2 = false;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 1:
                bb2 bb2Var = (bb2) obj2;
                bb2Var.getClass();
                ((ze) obj).dismiss();
                bb2Var.S0 = false;
                if (j != 0) {
                    bb2Var.A0 = j;
                    bxb O0 = bb2Var.getMessagesController().O0(Long.valueOf(j));
                    bb2Var.B0 = O0;
                    dxb dxbVar = bb2Var.C0;
                    if (dxbVar != null) {
                        dxbVar.hidden_prehistory = true;
                    }
                    if (O0.forum_tabs != bb2Var.L0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (O0.forum_sidebar != bb2Var.M0) {
                        z2 = true;
                    }
                    bb2Var.getMessagesController().t5(bb2Var.A0, bb2Var.J0, bb2Var.L0, bb2Var.M0);
                    bxb bxbVar = bb2Var.B0;
                    bxbVar.forum = bb2Var.J0;
                    bxbVar.forum_tabs = bb2Var.L0;
                    bxbVar.forum_sidebar = bb2Var.M0;
                    if (z || z2) {
                        bb2Var.D0(z);
                        return;
                    }
                    return;
                }
                return;
            case 2:
            default:
                lb2 lb2Var = (lb2) obj2;
                Runnable runnable = (Runnable) obj;
                if (j != 0) {
                    ec2 ec2Var = (ec2) ((n82) lb2Var.H).e;
                    if (ec2Var.s) {
                        ec2Var.w.set(0, ec2Var.getMessagesController().O0(Long.valueOf(j)));
                    } else {
                        ec2Var.I = j;
                        ec2Var.f = ec2Var.getMessagesController().O0(Long.valueOf(j));
                    }
                    runnable.run();
                    return;
                }
                return;
            case 3:
                ec2 ec2Var2 = (ec2) obj2;
                pj5 pj5Var = (pj5) obj;
                if (j != 0) {
                    ec2Var2.getMessagesController().u5(j, false);
                    ec2Var2.l0(ec2Var2.getMessagesController().O0(Long.valueOf(j)), pj5Var);
                    return;
                }
                return;
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                ob2 ob2Var = (ob2) obj2;
                ?? tLMethod = new TLMethod();
                tLMethod.channel = mk7.k1((bxb) obj);
                tLMethod.username = "";
                ob2Var.getConnectionsManager().sendRequest(tLMethod, new cb2(ob2Var, (byte) 0), 64);
                return;
            case 10:
                cw2 cw2Var = (cw2) obj2;
                k2d k2dVar = (k2d) obj;
                ArrayList arrayList = new ArrayList();
                arrayList.add(k2dVar);
                cw2Var.getContactsController().i(arrayList, true);
                k2dVar.contact = false;
                cw2Var.finishFragment();
                return;
            case 11:
                ((ContactsActivity) obj2).r0((String) obj);
                return;
            case 12:
                ContactsActivity contactsActivity = (ContactsActivity) obj2;
                k2d k2dVar2 = (k2d) obj;
                kw2 kw2Var = contactsActivity.Y;
                if (kw2Var != null) {
                    kw2Var.b(k2dVar2);
                    contactsActivity.Y = null;
                    return;
                }
                return;
            case 25:
                ((lj3) obj2).w0((k2d) obj);
                return;
            case 26:
                zz6 mediaDataController = ((an3) obj2).getMediaDataController();
                long j = ((k2d) obj).id;
                for (int i2 = 0; i2 < mediaDataController.p1.size(); i2++) {
                    if (((mvc) mediaDataController.p1.get(i2)).peer.user_id == j) {
                        mediaDataController.p1.remove(i2);
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.category = nvc.topPeerCategoryBotsApp;
                        tLMethod2.peer = mediaDataController.getMessagesController().n1(j);
                        mediaDataController.getConnectionsManager().sendRequest(tLMethod2, new bg1((byte) 2));
                        mediaDataController.getMessagesStorage().a.b(new ty6(mediaDataController, j, 2));
                        mediaDataController.getNotificationCenter().k(87, new Object[0]);
                        return;
                    }
                }
                return;
            default:
                sj7 sj7Var = (sj7) obj;
                ?? tLMethod3 = new TLMethod();
                tLMethod3.id = sj7Var.a;
                an3 an3Var = ((rm3) obj2).b;
                an3Var.getConnectionsManager().sendRequest(tLMethod3, null);
                an3Var.getMessagesController().x4(sj7Var);
                cn7 messagesStorage = an3Var.getMessagesStorage();
                messagesStorage.a.b(new fk7(messagesStorage, sj7Var, (byte) 10));
                return;
        }
    }

    @Override
    public final boolean z(View view) {
        byte b = this.a;
        return false;
    }

    public f92(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public f92(ContactsActivity contactsActivity, k2d k2dVar, String str) {
        this.a = (byte) 12;
        this.b = contactsActivity;
        this.c = k2dVar;
    }

    private final void j(View view, float f, float f2) {
    }

    private final void k(View view, float f, float f2) {
    }

    @Override
    public final void run() {
        ((DataChannel) this.b).lambda$registerObserver$0((DataChannel.Observer) this.c);
    }
}
