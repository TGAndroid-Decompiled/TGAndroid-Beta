package defpackage;

import android.content.Context;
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
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_updateUsername;
import org.telegram.tlgen.TLMethod_contacts_resetTopPeerRating;
import org.telegram.tlgen.TLMethod_messages_updateDialogFilter;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.DataChannel;
import org.webrtc.NativeLifecycleLock;
public final class lb2 implements yw9, ys7, we, jsc, n8, z39, mv2, OnFailureListener, yia, NativeLifecycleLock.NativeRunnable, NativeLifecycleLock.NativeCallable, jo9, il6, hl6, rg3, wf4 {
    public final byte a;
    public final Object b;
    public final Object c;

    public lb2(pl plVar, Object obj, long j) {
        this.a = (byte) 21;
        this.b = plVar;
        this.c = obj;
    }

    @Override
    public final boolean G(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final int a(MediaCodecInfo mediaCodecInfo) {
        tq2 tq2Var = (tq2) this.c;
        tq2Var.getClass();
        if (qa4.h(mediaCodecInfo, (String) this.b, tq2Var)) {
            return 0;
        }
        return Integer.MAX_VALUE;
    }

    @Override
    public final void b() {
        fi2 fi2Var = (fi2) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        if (fi2Var.c != null) {
            fi2Var.h = actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
            fi2Var.a();
        }
    }

    @Override
    public final g76 c(px9 px9Var) {
        h8c h8cVar = (h8c) this.c;
        qb2 qb2Var = (qb2) ((ab7) this.b).c;
        g76 g76Var = new g76(qb2Var, h8cVar, px9Var, false, false, true);
        qb2Var.W = g76Var;
        return g76Var;
    }

    @Override
    public final Object call() {
        Boolean lambda$send$7;
        lambda$send$7 = ((DataChannel) this.b).lambda$send$7((DataChannel.Buffer) this.c);
        return lambda$send$7;
    }

    @Override
    public final void d(Object obj, ht4 ht4Var) {
        ((ql) obj).x((ae4) this.c, new bm2(ht4Var, ((nf3) this.b).e));
    }

    @Override
    public final tf4[] e(Uri uri, Map map) {
        tf4 ci3Var;
        di3 di3Var = (di3) this.b;
        ix4 ix4Var = (ix4) this.c;
        if (di3Var.c.t(ix4Var)) {
            ci3Var = new uyb(di3Var.c.M(ix4Var), null);
        } else {
            ci3Var = new ci3(ix4Var);
        }
        return new tf4[]{ci3Var};
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 18:
                ((DataSettingsActivity) obj2).z0((Context) obj, view, i, f);
                return;
            default:
                ((gq3) obj2).W3((fq3) obj, view, i);
                return;
        }
    }

    @Override
    public final void g(ct4 ct4Var) {
        byte b = this.a;
        Object obj = this.c;
        SpannableString spannableString = (SpannableString) this.b;
        switch (b) {
            case 7:
                cn.g3(new jr1(spannableString, ct4Var, (jj2) obj, (byte) 23));
                return;
            default:
                cn.g3(new jr1(spannableString, ct4Var, (st2) obj, (byte) 24));
                return;
        }
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((di2) this.b).m0(tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.c);
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        pl plVar = (pl) this.b;
        switch (b) {
            case 20:
                ((ql) obj).t(plVar, (w67) this.c);
                return;
            default:
                ((ql) obj).onRenderedFirstFrame(plVar);
                return;
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        String str;
        w45 t45Var;
        String str2;
        v53 u53Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 13:
                q73 q73Var = (q73) obj2;
                CancellationSignal cancellationSignal = (CancellationSignal) obj;
                exc.getClass();
                if ((exc instanceof cq) && s73.b.contains(Integer.valueOf(((cq) exc).getStatusCode()))) {
                    str = "GET_INTERRUPTED";
                } else {
                    str = "GET_NO_CREDENTIALS";
                }
                String str3 = "During begin sign in, failure response from one tap: " + exc.getMessage();
                int hashCode = str.hashCode();
                if (hashCode != -1567968963) {
                    if (hashCode != -154594663) {
                        if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                            t45Var = new m28(str3);
                        }
                        t45Var = new v45(str3, (byte) 2);
                    } else {
                        if (str.equals("GET_INTERRUPTED")) {
                            t45Var = new x45(str3);
                        }
                        t45Var = new v45(str3, (byte) 2);
                    }
                } else {
                    if (str.equals("GET_CANCELED_TAG")) {
                        t45Var = new t45(str3);
                    }
                    t45Var = new v45(str3, (byte) 2);
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!f83.a(cancellationSignal)) {
                    q73Var.f().execute(new p73(q73Var, t45Var, (byte) 0));
                    return;
                }
                return;
            default:
                x73 x73Var = (x73) obj2;
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj;
                exc.getClass();
                if ((exc instanceof cq) && s73.b.contains(Integer.valueOf(((cq) exc).getStatusCode()))) {
                    str2 = "CREATE_INTERRUPTED";
                } else {
                    str2 = "CREATE_UNKNOWN";
                }
                String str4 = "During create public key credential, fido registration failure: " + exc.getMessage();
                if (str2.equals("CREATE_CANCELED")) {
                    u53Var = new t53(str4);
                } else if (str2.equals("CREATE_INTERRUPTED")) {
                    u53Var = new x53(str4);
                } else {
                    u53Var = new u53(str4, (byte) 2);
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!f83.a(cancellationSignal2)) {
                    Executor executor = x73Var.g;
                    if (executor != null) {
                        executor.execute(new w73(x73Var, u53Var, (byte) 0));
                        return;
                    } else {
                        q46.e("executor");
                        throw null;
                    }
                }
                return;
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
                jd2 jd2Var = (jd2) obj2;
                jd2Var.getClass();
                ((ef) obj).dismiss();
                jd2Var.S0 = false;
                if (j != 0) {
                    jd2Var.A0 = j;
                    TLRPC.Chat N0 = jd2Var.getMessagesController().N0(Long.valueOf(j));
                    jd2Var.B0 = N0;
                    TLRPC.ChatFull chatFull = jd2Var.C0;
                    if (chatFull != null) {
                        chatFull.hidden_prehistory = true;
                    }
                    if (N0.forum_tabs != jd2Var.L0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (N0.forum_sidebar != jd2Var.M0) {
                        z2 = true;
                    }
                    jd2Var.getMessagesController().t5(jd2Var.A0, jd2Var.J0, jd2Var.L0, jd2Var.M0);
                    TLRPC.Chat chat = jd2Var.B0;
                    chat.forum = jd2Var.J0;
                    chat.forum_tabs = jd2Var.L0;
                    chat.forum_sidebar = jd2Var.M0;
                    if (z || z2) {
                        jd2Var.D0(z);
                        return;
                    }
                    return;
                }
                return;
            case 2:
            default:
                pe2 pe2Var = (pe2) obj2;
                Runnable runnable = (Runnable) obj;
                if (j != 0) {
                    te2 te2Var = pe2Var.y.d;
                    if (te2Var.s) {
                        te2Var.w.set(0, te2Var.getMessagesController().N0(Long.valueOf(j)));
                    } else {
                        te2Var.I = j;
                        te2Var.f = te2Var.getMessagesController().N0(Long.valueOf(j));
                    }
                    runnable.run();
                    return;
                }
                return;
            case 3:
                te2 te2Var2 = (te2) obj2;
                jp5 jp5Var = (jp5) obj;
                if (j != 0) {
                    te2Var2.getMessagesController().u5(j, false);
                    te2Var2.k0(te2Var2.getMessagesController().N0(Long.valueOf(j)), jp5Var);
                    return;
                }
                return;
        }
    }

    @Override
    public final Object w(rq2 rq2Var) {
        String str = (String) this.b;
        yu2 yu2Var = (yu2) this.c;
        try {
            Trace.beginSection(str);
            return yu2Var.f.w(rq2Var);
        } finally {
            Trace.endSection();
        }
    }

    @Override
    public final void x(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                yd2 yd2Var = (yd2) obj2;
                TLMethod_channels_updateUsername tLMethod_channels_updateUsername = new TLMethod_channels_updateUsername();
                tLMethod_channels_updateUsername.channel = pq7.j1((TLRPC.Chat) obj);
                tLMethod_channels_updateUsername.username = "";
                yd2Var.getConnectionsManager().sendRequest(tLMethod_channels_updateUsername, new kd2(yd2Var, (byte) 0), 64);
                return;
            case 10:
                bz2 bz2Var = (bz2) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList = new ArrayList();
                arrayList.add(user);
                bz2Var.getContactsController().i(arrayList, true);
                user.contact = false;
                bz2Var.finishFragment();
                return;
            case 11:
                ((ContactsActivity) obj2).q0((String) obj);
                return;
            case 12:
                ContactsActivity contactsActivity = (ContactsActivity) obj2;
                TLRPC.User user2 = (TLRPC.User) obj;
                kz2 kz2Var = contactsActivity.Y;
                if (kz2Var != null) {
                    kz2Var.b(user2);
                    contactsActivity.Y = null;
                    return;
                }
                return;
            case 24:
                ((pm3) obj2).w0((TLRPC.User) obj);
                return;
            case 25:
                x57 mediaDataController = ((gq3) obj2).getMediaDataController();
                long j = ((TLRPC.User) obj).id;
                for (int i2 = 0; i2 < mediaDataController.p1.size(); i2++) {
                    if (((TLRPC.TL_topPeer) mediaDataController.p1.get(i2)).peer.user_id == j) {
                        mediaDataController.p1.remove(i2);
                        TLMethod_contacts_resetTopPeerRating tLMethod_contacts_resetTopPeerRating = new TLMethod_contacts_resetTopPeerRating();
                        tLMethod_contacts_resetTopPeerRating.category = new TLRPC.TL_topPeerCategoryBotsApp();
                        tLMethod_contacts_resetTopPeerRating.peer = mediaDataController.getMessagesController().m1(j);
                        mediaDataController.getConnectionsManager().sendRequest(tLMethod_contacts_resetTopPeerRating, new lj2((byte) 0));
                        mediaDataController.getMessagesStorage().a.b(new p47(mediaDataController, j, 2));
                        mediaDataController.getNotificationCenter().k(87, new Object[0]);
                        return;
                    }
                }
                return;
            case 28:
                vp7 vp7Var = (vp7) obj;
                TLMethod_messages_updateDialogFilter tLMethod_messages_updateDialogFilter = new TLMethod_messages_updateDialogFilter();
                tLMethod_messages_updateDialogFilter.id = vp7Var.a;
                gq3 gq3Var = ((xp3) obj2).b;
                gq3Var.getConnectionsManager().sendRequest(tLMethod_messages_updateDialogFilter, null);
                gq3Var.getMessagesController().x4(vp7Var);
                et7 messagesStorage = gq3Var.getMessagesStorage();
                messagesStorage.a.b(new ar7(messagesStorage, vp7Var, (byte) 8));
                return;
            default:
                ((s04) obj2).a(((ad) obj).getText().toString().trim());
                return;
        }
    }

    public lb2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public lb2(ContactsActivity contactsActivity, TLRPC.User user, String str) {
        this.a = (byte) 12;
        this.b = contactsActivity;
        this.c = user;
    }

    private final void i(View view, float f, float f2) {
    }

    private final void j(View view, float f, float f2) {
    }

    @Override
    public final void run() {
        ((DataChannel) this.b).lambda$registerObserver$0((DataChannel.Observer) this.c);
    }
}
