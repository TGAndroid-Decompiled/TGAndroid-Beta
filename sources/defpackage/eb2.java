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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.DataChannel;
import org.webrtc.NativeLifecycleLock;
public final class eb2 implements rw9, us7, ve, nbe, n8, u39, ev2, OnFailureListener, qia, NativeLifecycleLock.NativeRunnable, NativeLifecycleLock.NativeCallable, do9, cl6, bl6, jg3, pf4, rz5 {
    public final byte a;
    public final Object b;
    public final Object c;

    public eb2(nl nlVar, Object obj, long j) {
        this.a = (byte) 21;
        this.b = nlVar;
        this.c = obj;
    }

    @Override
    public final int a(MediaCodecInfo mediaCodecInfo) {
        lq2 lq2Var = (lq2) this.c;
        lq2Var.getClass();
        if (ka4.h(mediaCodecInfo, (String) this.b, lq2Var)) {
            return 0;
        }
        return Integer.MAX_VALUE;
    }

    @Override
    public final void b() {
        wh2 wh2Var = (wh2) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        if (wh2Var.c != null) {
            wh2Var.h = actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
            wh2Var.a();
        }
    }

    @Override
    public final y66 c(ix9 ix9Var) {
        krd krdVar = (krd) this.c;
        ib2 ib2Var = (ib2) ((sa7) this.b).c;
        y66 y66Var = new y66(ib2Var, krdVar, ix9Var, false, false, true);
        ib2Var.W = y66Var;
        return y66Var;
    }

    @Override
    public final Object call() {
        Boolean lambda$send$7;
        lambda$send$7 = ((DataChannel) this.b).lambda$send$7((DataChannel.Buffer) this.c);
        return lambda$send$7;
    }

    @Override
    public final void d(float f, float f2, int i, View view) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 18:
                ((DataSettingsActivity) obj2).z0((Context) obj, view, i, f);
                return;
            default:
                ((zp3) obj2).W3((yp3) obj, view, i);
                return;
        }
    }

    @Override
    public final void e(d4c d4cVar) {
        ((uh2) this.b).n0(d4cVar, (TwoStepVerificationActivity) this.c);
    }

    @Override
    public final void f(Canvas canvas, Bitmap bitmap, BitmapShader bitmapShader, int i, float f, int i2, int i3) {
        ImageReceiver imageReceiver = (ImageReceiver) this.c;
        ((g6a) this.b).a(canvas, bitmap, bitmapShader, imageReceiver.O0, imageReceiver.P0, imageReceiver.Q0, f, i2, i3);
    }

    @Override
    public final void g(Object obj, at4 at4Var) {
        ((ol) obj).x((td4) this.c, new sl2(at4Var, ((ff3) this.b).e));
    }

    @Override
    public final mf4[] h(Uri uri, Map map) {
        mf4 uh3Var;
        vh3 vh3Var = (vh3) this.b;
        cx4 cx4Var = (cx4) this.c;
        if (vh3Var.c.t(cx4Var)) {
            uh3Var = new oyb(vh3Var.c.Y(cx4Var), null);
        } else {
            uh3Var = new uh3(cx4Var);
        }
        return new mf4[]{uh3Var};
    }

    @Override
    public final void i(us4 us4Var) {
        byte b = this.a;
        Object obj = this.c;
        SpannableString spannableString = (SpannableString) this.b;
        switch (b) {
            case 7:
                an.h3(new dr1(spannableString, us4Var, (aj2) obj, (byte) 23));
                return;
            default:
                an.h3(new dr1(spannableString, us4Var, (kt2) obj, (byte) 24));
                return;
        }
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        nl nlVar = (nl) this.b;
        switch (b) {
            case 20:
                ((ol) obj).t(nlVar, (p67) this.c);
                return;
            default:
                ((ol) obj).onRenderedFirstFrame(nlVar);
                return;
        }
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                qd2 qd2Var = (qd2) obj2;
                ?? tLMethod = new TLMethod();
                tLMethod.channel = kq7.k1((TLRPC.Chat) obj);
                tLMethod.username = "";
                qd2Var.getConnectionsManager().sendRequest(tLMethod, new dd2(qd2Var, (byte) 0), 64);
                return;
            case 10:
                ty2 ty2Var = (ty2) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList = new ArrayList();
                arrayList.add(user);
                ty2Var.getContactsController().i(arrayList, true);
                user.contact = false;
                ty2Var.finishFragment();
                return;
            case 11:
                ((ContactsActivity) obj2).r0((String) obj);
                return;
            case 12:
                ContactsActivity contactsActivity = (ContactsActivity) obj2;
                TLRPC.User user2 = (TLRPC.User) obj;
                cz2 cz2Var = contactsActivity.Y;
                if (cz2Var != null) {
                    cz2Var.b(user2);
                    contactsActivity.Y = null;
                    return;
                }
                return;
            case 25:
                ((im3) obj2).w0((TLRPC.User) obj);
                return;
            case 26:
                q57 mediaDataController = ((zp3) obj2).getMediaDataController();
                long j = ((TLRPC.User) obj).id;
                for (int i2 = 0; i2 < mediaDataController.p1.size(); i2++) {
                    if (((t9c) mediaDataController.p1.get(i2)).peer.user_id == j) {
                        mediaDataController.p1.remove(i2);
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.category = u9c.topPeerCategoryBotsApp;
                        tLMethod2.peer = mediaDataController.getMessagesController().n1(j);
                        mediaDataController.getConnectionsManager().sendRequest(tLMethod2, new cj2((byte) 0));
                        mediaDataController.getMessagesStorage().a.b(new i47(mediaDataController, j, 2));
                        mediaDataController.getNotificationCenter().k(87, new Object[0]);
                        return;
                    }
                }
                return;
            default:
                qp7 qp7Var = (qp7) obj;
                ?? tLMethod3 = new TLMethod();
                tLMethod3.id = qp7Var.a;
                zp3 zp3Var = ((qp3) obj2).b;
                zp3Var.getConnectionsManager().sendRequest(tLMethod3, null);
                zp3Var.getMessagesController().z4(qp7Var);
                at7 messagesStorage = zp3Var.getMessagesStorage();
                messagesStorage.a.b(new vq7(messagesStorage, qp7Var, (byte) 8));
                return;
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        String str;
        r45 o45Var;
        String str2;
        n53 m53Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 13:
                h73 h73Var = (h73) obj2;
                CancellationSignal cancellationSignal = (CancellationSignal) obj;
                exc.getClass();
                if ((exc instanceof aq) && j73.b.contains(Integer.valueOf(((aq) exc).getStatusCode()))) {
                    str = "GET_INTERRUPTED";
                } else {
                    str = "GET_NO_CREDENTIALS";
                }
                String str3 = "During begin sign in, failure response from one tap: " + exc.getMessage();
                int hashCode = str.hashCode();
                if (hashCode != -1567968963) {
                    if (hashCode != -154594663) {
                        if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                            o45Var = new h28(str3);
                        }
                        o45Var = new q45(str3, (byte) 2);
                    } else {
                        if (str.equals("GET_INTERRUPTED")) {
                            o45Var = new s45(str3);
                        }
                        o45Var = new q45(str3, (byte) 2);
                    }
                } else {
                    if (str.equals("GET_CANCELED_TAG")) {
                        o45Var = new o45(str3);
                    }
                    o45Var = new q45(str3, (byte) 2);
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!w73.a(cancellationSignal)) {
                    h73Var.f().execute(new g73(h73Var, o45Var, (byte) 0));
                    return;
                }
                return;
            default:
                o73 o73Var = (o73) obj2;
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj;
                exc.getClass();
                if ((exc instanceof aq) && j73.b.contains(Integer.valueOf(((aq) exc).getStatusCode()))) {
                    str2 = "CREATE_INTERRUPTED";
                } else {
                    str2 = "CREATE_UNKNOWN";
                }
                String str4 = "During create public key credential, fido registration failure: " + exc.getMessage();
                if (str2.equals("CREATE_CANCELED")) {
                    m53Var = new l53(str4);
                } else if (str2.equals("CREATE_INTERRUPTED")) {
                    m53Var = new p53(str4);
                } else {
                    m53Var = new m53(str4, (byte) 2);
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!w73.a(cancellationSignal2)) {
                    Executor executor = o73Var.g;
                    if (executor != null) {
                        executor.execute(new n73(o73Var, m53Var, (byte) 0));
                        return;
                    } else {
                        i46.f("executor");
                        throw null;
                    }
                }
                return;
        }
    }

    @Override
    public final void q(View view, float f, float f2) {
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
                cd2 cd2Var = (cd2) obj2;
                cd2Var.getClass();
                ((df) obj).dismiss();
                cd2Var.S0 = false;
                if (j != 0) {
                    cd2Var.A0 = j;
                    TLRPC.Chat O0 = cd2Var.getMessagesController().O0(Long.valueOf(j));
                    cd2Var.B0 = O0;
                    TLRPC.ChatFull chatFull = cd2Var.C0;
                    if (chatFull != null) {
                        chatFull.hidden_prehistory = true;
                    }
                    if (O0.forum_tabs != cd2Var.L0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (O0.forum_sidebar != cd2Var.M0) {
                        z2 = true;
                    }
                    cd2Var.getMessagesController().v5(cd2Var.A0, cd2Var.J0, cd2Var.L0, cd2Var.M0);
                    TLRPC.Chat chat = cd2Var.B0;
                    chat.forum = cd2Var.J0;
                    chat.forum_tabs = cd2Var.L0;
                    chat.forum_sidebar = cd2Var.M0;
                    if (z || z2) {
                        cd2Var.D0(z);
                        return;
                    }
                    return;
                }
                return;
            case 2:
            default:
                he2 he2Var = (he2) obj2;
                Runnable runnable = (Runnable) obj;
                if (j != 0) {
                    le2 le2Var = he2Var.y.d;
                    if (le2Var.s) {
                        le2Var.w.set(0, le2Var.getMessagesController().O0(Long.valueOf(j)));
                    } else {
                        le2Var.I = j;
                        le2Var.f = le2Var.getMessagesController().O0(Long.valueOf(j));
                    }
                    runnable.run();
                    return;
                }
                return;
            case 3:
                le2 le2Var2 = (le2) obj2;
                ap5 ap5Var = (ap5) obj;
                if (j != 0) {
                    le2Var2.getMessagesController().w5(j, false);
                    le2Var2.l0(le2Var2.getMessagesController().O0(Long.valueOf(j)), ap5Var);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean u(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final Object x(jq2 jq2Var) {
        String str = (String) this.b;
        qu2 qu2Var = (qu2) this.c;
        try {
            Trace.beginSection(str);
            return qu2Var.f.x(jq2Var);
        } finally {
            Trace.endSection();
        }
    }

    public eb2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public eb2(ContactsActivity contactsActivity, TLRPC.User user, String str) {
        this.a = (byte) 12;
        this.b = contactsActivity;
        this.c = user;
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
