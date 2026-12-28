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
public final class e92 implements mn9, rl7, re, g2f, l8, hv8, ps2, OnFailureListener, w8a, NativeLifecycleLock.NativeRunnable, NativeLifecycleLock.NativeCallable, ze9, xe6, we6, md3, zb4, bu5 {
    public final byte a;
    public final Object b;
    public final Object c;

    public e92(al alVar, Object obj, long j) {
        this.a = (byte) 21;
        this.b = alVar;
        this.c = obj;
    }

    @Override
    public final int a(MediaCodecInfo mediaCodecInfo) {
        wn2 wn2Var = (wn2) this.c;
        wn2Var.getClass();
        if (u64.h(mediaCodecInfo, (String) this.b, wn2Var)) {
            return 0;
        }
        return Integer.MAX_VALUE;
    }

    @Override
    public final g16 b(do9 do9Var) {
        wie wieVar = (wie) this.c;
        h92 h92Var = (h92) ((fj2) this.b).c;
        g16 g16Var = new g16(h92Var, wieVar, do9Var, false, false, true);
        h92Var.W = g16Var;
        return g16Var;
    }

    @Override
    public final void c(dy3 dy3Var) {
        byte b = this.a;
        Object obj = this.c;
        SpannableString spannableString = (SpannableString) this.b;
        switch (b) {
            case 7:
                nm.h3(new up1(spannableString, dy3Var, (og2) obj, (byte) 23));
                return;
            default:
                nm.h3(new up1(spannableString, dy3Var, (vq2) obj, (byte) 24));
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
        nf2 nf2Var = (nf2) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        if (nf2Var.c != null) {
            nf2Var.h = actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
            nf2Var.a();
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
                ((zm3) obj2).W3((ym3) obj, view, i);
                return;
        }
    }

    @Override
    public final void f(y2c y2cVar) {
        ((lf2) this.b).n0(y2cVar, (TwoStepVerificationActivity) this.c);
    }

    @Override
    public final void g(Canvas canvas, Bitmap bitmap, BitmapShader bitmapShader, int i, float f, int i2, int i3) {
        ImageReceiver imageReceiver = (ImageReceiver) this.c;
        ((yw9) this.b).a(canvas, bitmap, bitmapShader, imageReceiver.O0, imageReceiver.P0, imageReceiver.Q0, f, i2, i3);
    }

    @Override
    public final void h(Object obj, cp4 cp4Var) {
        ((bl) obj).x((ea4) this.c, new fj2(cp4Var, ((ic3) this.b).e));
    }

    @Override
    public final wb4[] i(Uri uri, Map map) {
        wb4 ze3Var;
        af3 af3Var = (af3) this.b;
        dt4 dt4Var = (dt4) this.c;
        if (af3Var.c.h(dt4Var)) {
            ze3Var = new smb(af3Var.c.m(dt4Var), null);
        } else {
            ze3Var = new ze3(dt4Var);
        }
        return new wb4[]{ze3Var};
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        al alVar = (al) this.b;
        switch (b) {
            case 20:
                ((bl) obj).u(alVar, (rz6) this.c);
                return;
            default:
                ((bl) obj).onRenderedFirstFrame(alVar);
                return;
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        String str;
        q05 n05Var;
        String str2;
        s23 r23Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 13:
                k43 k43Var = (k43) obj2;
                CancellationSignal cancellationSignal = (CancellationSignal) obj;
                exc.getClass();
                if ((exc instanceof np) && m43.b.contains(Integer.valueOf(((np) exc).getStatusCode()))) {
                    str = "GET_INTERRUPTED";
                } else {
                    str = "GET_NO_CREDENTIALS";
                }
                String str3 = "During begin sign in, failure response from one tap: " + exc.getMessage();
                int hashCode = str.hashCode();
                if (hashCode != -1567968963) {
                    if (hashCode != -154594663) {
                        if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                            n05Var = new cv7(str3);
                        }
                        n05Var = new p05(str3, (byte) 2);
                    } else {
                        if (str.equals("GET_INTERRUPTED")) {
                            n05Var = new r05(str3);
                        }
                        n05Var = new p05(str3, (byte) 2);
                    }
                } else {
                    if (str.equals("GET_CANCELED_TAG")) {
                        n05Var = new n05(str3);
                    }
                    n05Var = new p05(str3, (byte) 2);
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!a53.a(cancellationSignal)) {
                    k43Var.f().execute(new j43(k43Var, n05Var, (byte) 0));
                    return;
                }
                return;
            default:
                r43 r43Var = (r43) obj2;
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj;
                exc.getClass();
                if ((exc instanceof np) && m43.b.contains(Integer.valueOf(((np) exc).getStatusCode()))) {
                    str2 = "CREATE_INTERRUPTED";
                } else {
                    str2 = "CREATE_UNKNOWN";
                }
                String str4 = "During create public key credential, fido registration failure: " + exc.getMessage();
                if (str2.equals("CREATE_CANCELED")) {
                    r23Var = new q23(str4);
                } else if (str2.equals("CREATE_INTERRUPTED")) {
                    r23Var = new u23(str4);
                } else {
                    r23Var = new r23(str4, (byte) 2);
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!a53.a(cancellationSignal2)) {
                    Executor executor = r43Var.g;
                    if (executor != null) {
                        executor.execute(new q43(r43Var, r23Var, (byte) 0));
                        return;
                    } else {
                        uy5.f("executor");
                        throw null;
                    }
                }
                return;
        }
    }

    @Override
    public final void r(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final Object r0(un2 un2Var) {
        String str = (String) this.b;
        bs2 bs2Var = (bs2) this.c;
        try {
            Trace.beginSection(str);
            return bs2Var.f.r0(un2Var);
        } finally {
            Trace.endSection();
        }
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
                ab2 ab2Var = (ab2) obj2;
                ab2Var.getClass();
                ((ze) obj).dismiss();
                ab2Var.S0 = false;
                if (j != 0) {
                    ab2Var.A0 = j;
                    tub O0 = ab2Var.getMessagesController().O0(Long.valueOf(j));
                    ab2Var.B0 = O0;
                    vub vubVar = ab2Var.C0;
                    if (vubVar != null) {
                        vubVar.hidden_prehistory = true;
                    }
                    if (O0.forum_tabs != ab2Var.L0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (O0.forum_sidebar != ab2Var.M0) {
                        z2 = true;
                    }
                    ab2Var.getMessagesController().v5(ab2Var.A0, ab2Var.J0, ab2Var.L0, ab2Var.M0);
                    tub tubVar = ab2Var.B0;
                    tubVar.forum = ab2Var.J0;
                    tubVar.forum_tabs = ab2Var.L0;
                    tubVar.forum_sidebar = ab2Var.M0;
                    if (z || z2) {
                        ab2Var.D0(z);
                        return;
                    }
                    return;
                }
                return;
            case 2:
            default:
                kb2 kb2Var = (kb2) obj2;
                Runnable runnable = (Runnable) obj;
                if (j != 0) {
                    dc2 dc2Var = (dc2) ((m82) kb2Var.H).e;
                    if (dc2Var.s) {
                        dc2Var.w.set(0, dc2Var.getMessagesController().O0(Long.valueOf(j)));
                    } else {
                        dc2Var.I = j;
                        dc2Var.f = dc2Var.getMessagesController().O0(Long.valueOf(j));
                    }
                    runnable.run();
                    return;
                }
                return;
            case 3:
                dc2 dc2Var2 = (dc2) obj2;
                nj5 nj5Var = (nj5) obj;
                if (j != 0) {
                    dc2Var2.getMessagesController().w5(j, false);
                    dc2Var2.l0(dc2Var2.getMessagesController().O0(Long.valueOf(j)), nj5Var);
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
                nb2 nb2Var = (nb2) obj2;
                ?? tLMethod = new TLMethod();
                tLMethod.channel = gj7.k1((tub) obj);
                tLMethod.username = "";
                nb2Var.getConnectionsManager().sendRequest(tLMethod, new bb2(nb2Var, (byte) 0), 64);
                return;
            case 10:
                bw2 bw2Var = (bw2) obj2;
                qzc qzcVar = (qzc) obj;
                ArrayList arrayList = new ArrayList();
                arrayList.add(qzcVar);
                bw2Var.getContactsController().i(arrayList, true);
                qzcVar.contact = false;
                bw2Var.finishFragment();
                return;
            case 11:
                ((ContactsActivity) obj2).r0((String) obj);
                return;
            case 12:
                ContactsActivity contactsActivity = (ContactsActivity) obj2;
                qzc qzcVar2 = (qzc) obj;
                jw2 jw2Var = contactsActivity.Y;
                if (jw2Var != null) {
                    jw2Var.b(qzcVar2);
                    contactsActivity.Y = null;
                    return;
                }
                return;
            case 25:
                ((kj3) obj2).w0((qzc) obj);
                return;
            case 26:
                sy6 mediaDataController = ((zm3) obj2).getMediaDataController();
                long j = ((qzc) obj).id;
                for (int i2 = 0; i2 < mediaDataController.p1.size(); i2++) {
                    if (((tsc) mediaDataController.p1.get(i2)).peer.user_id == j) {
                        mediaDataController.p1.remove(i2);
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.category = usc.topPeerCategoryBotsApp;
                        tLMethod2.peer = mediaDataController.getMessagesController().n1(j);
                        mediaDataController.getConnectionsManager().sendRequest(tLMethod2, new ag1((byte) 2));
                        mediaDataController.getMessagesStorage().a.b(new nx6(mediaDataController, j, 2));
                        mediaDataController.getNotificationCenter().k(87, new Object[0]);
                        return;
                    }
                }
                return;
            default:
                ni7 ni7Var = (ni7) obj;
                ?? tLMethod3 = new TLMethod();
                tLMethod3.id = ni7Var.a;
                zm3 zm3Var = ((qm3) obj2).b;
                zm3Var.getConnectionsManager().sendRequest(tLMethod3, null);
                zm3Var.getMessagesController().z4(ni7Var);
                xl7 messagesStorage = zm3Var.getMessagesStorage();
                messagesStorage.a.b(new yj7(messagesStorage, ni7Var, (byte) 7));
                return;
        }
    }

    @Override
    public final boolean z(View view) {
        byte b = this.a;
        return false;
    }

    public e92(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public e92(ContactsActivity contactsActivity, qzc qzcVar, String str) {
        this.a = (byte) 12;
        this.b = contactsActivity;
        this.c = qzcVar;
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
