package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Trace;
import android.text.SpannableString;
import android.view.View;
import android.widget.LinearLayout;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import com.google.android.gms.tasks.OnFailureListener;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.Executor;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.DataChannel;
import org.webrtc.NativeLifecycleLock;
public final class l92 implements ym9, tk7, ud, jfc, n8, nu8, ss2, OnFailureListener, e8a, NativeLifecycleLock.NativeRunnable, NativeLifecycleLock.NativeCallable, ne9, ud6, td6, oa4, oe9 {
    public final byte a;
    public final Object b;
    public final Object c;

    public l92(nk nkVar, Object obj, long j) {
        this.a = (byte) 21;
        this.b = nkVar;
        this.c = obj;
    }

    @Override
    public final void O(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void a(it4 it4Var) {
        byte b = this.a;
        Object obj = this.c;
        SpannableString spannableString = (SpannableString) this.b;
        switch (b) {
            case 7:
                am.f3(new wo1(spannableString, it4Var, (tg2) obj, (byte) 23));
                return;
            default:
                am.f3(new wo1(spannableString, it4Var, (yq2) obj, (byte) 24));
                return;
        }
    }

    @Override
    public final void b() {
        qf2 qf2Var = (qf2) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        if (qf2Var.c != null) {
            qf2Var.h = actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
            qf2Var.a();
        }
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 18:
                ((DataSettingsActivity) obj2).s0((Context) obj, view, i, f);
                return;
            default:
                ((am3) obj2).P3((zl3) obj, view, i);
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
    public final boolean d(int i, View view) {
        an anVar;
        w04 w04Var = (w04) this.b;
        Context context = (Context) this.c;
        if (!(view instanceof p04) || (anVar = ((p04) view).c) == null) {
            return false;
        }
        c8 c8Var = new c8(w04Var.getContext(), true, true);
        c8Var.setItemHeight(48);
        c8Var.setPadding(am.M(26.0f), 0, am.M(26.0f), 0);
        c8Var.setText(jh6.M0(2131751726, null));
        c8Var.getTextView().setTextSize(1, 14.4f);
        c8Var.getTextView().setTypeface(am.o());
        c8Var.setOnClickListener(new sg3(w04Var, anVar, (byte) 9));
        LinearLayout linearLayout = new LinearLayout(context);
        Drawable mutate = w04Var.getContext().getDrawable(2131232590).mutate();
        hxb.x(linearLayout, mutate, jwb.G8, w04Var.H0, PorterDuff.Mode.MULTIPLY);
        linearLayout.setBackground(mutate);
        linearLayout.addView(c8Var);
        o8 o8Var = new o8(linearLayout, -2, -2);
        w04Var.w1 = o8Var;
        o8Var.setClippingEnabled(true);
        w04Var.w1.g();
        w04Var.w1.setInputMethodMode(2);
        w04Var.w1.setSoftInputMode(0);
        w04Var.w1.setOutsideTouchable(true);
        w04Var.w1.setAnimationStyle(2131755191);
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        w04Var.w1.showAtLocation(view, 51, (view.getMeasuredWidth() / 2) + (iArr[0] - am.M(49.0f)), iArr[1] - am.M(52.0f));
        try {
            view.performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        return true;
    }

    @Override
    public final Object d0(ao2 ao2Var) {
        String str = (String) this.b;
        es2 es2Var = (es2) this.c;
        try {
            Trace.beginSection(str);
            return es2Var.f.d0(ao2Var);
        } finally {
            Trace.endSection();
        }
    }

    @Override
    public final uz5 e(pn9 pn9Var) {
        ewb ewbVar = (ewb) this.c;
        q92 q92Var = (q92) ((w27) this.b).c;
        uz5 uz5Var = new uz5(q92Var, ewbVar, pn9Var, false, false, true);
        q92Var.T = uz5Var;
        return uz5Var;
    }

    @Override
    public final void f(Object obj, sn4 sn4Var) {
        ((ok) obj).k((a94) this.c, new w27(sn4Var, ((lc3) this.b).e));
    }

    @Override
    public final la4[] g(Uri uri, Map map) {
        la4 qe3Var;
        re3 re3Var = (re3) this.b;
        sr4 sr4Var = (sr4) this.c;
        if (re3Var.c.j(sr4Var)) {
            qe3Var = new wmb(re3Var.c.v(sr4Var), null);
        } else {
            qe3Var = new qe3(sr4Var);
        }
        return new la4[]{qe3Var};
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((of2) this.b).g0(tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.c);
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        nk nkVar = (nk) this.b;
        switch (b) {
            case 20:
                ((ok) obj).w(nkVar, (qy6) this.c);
                return;
            default:
                ((ok) obj).onRenderedFirstFrame(nkVar);
                return;
        }
    }

    @Override
    public final boolean o0(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void onFailure(Exception exc) {
        String str;
        yy4 vy4Var;
        String str2;
        b33 a33Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 13:
                u43 u43Var = (u43) obj2;
                CancellationSignal cancellationSignal = (CancellationSignal) obj;
                exc.getClass();
                if ((exc instanceof ap) && w43.b.contains(Integer.valueOf(((ap) exc).getStatusCode()))) {
                    str = "GET_INTERRUPTED";
                } else {
                    str = "GET_NO_CREDENTIALS";
                }
                String str3 = "During begin sign in, failure response from one tap: " + exc.getMessage();
                int hashCode = str.hashCode();
                if (hashCode != -1567968963) {
                    if (hashCode != -154594663) {
                        if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                            vy4Var = new wt7(str3);
                        }
                        vy4Var = new xy4(str3, (byte) 2);
                    } else {
                        if (str.equals("GET_INTERRUPTED")) {
                            vy4Var = new zy4(str3);
                        }
                        vy4Var = new xy4(str3, (byte) 2);
                    }
                } else {
                    if (str.equals("GET_CANCELED_TAG")) {
                        vy4Var = new vy4(str3);
                    }
                    vy4Var = new xy4(str3, (byte) 2);
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!k53.a(cancellationSignal)) {
                    u43Var.f().execute(new t43(u43Var, vy4Var, (byte) 0));
                    return;
                }
                return;
            default:
                b53 b53Var = (b53) obj2;
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj;
                exc.getClass();
                if ((exc instanceof ap) && w43.b.contains(Integer.valueOf(((ap) exc).getStatusCode()))) {
                    str2 = "CREATE_INTERRUPTED";
                } else {
                    str2 = "CREATE_UNKNOWN";
                }
                String str4 = "During create public key credential, fido registration failure: " + exc.getMessage();
                if (str2.equals("CREATE_CANCELED")) {
                    a33Var = new z23(str4);
                } else if (str2.equals("CREATE_INTERRUPTED")) {
                    a33Var = new d33(str4);
                } else {
                    a33Var = new a33(str4, (byte) 2);
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!k53.a(cancellationSignal2)) {
                    Executor executor = b53Var.g;
                    if (executor != null) {
                        executor.execute(new a53(b53Var, a33Var, (byte) 0));
                        return;
                    } else {
                        fx5.e("executor");
                        throw null;
                    }
                }
                return;
        }
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                rb2 rb2Var = (rb2) obj2;
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                tL_channels_updateUsername.channel = li7.i1((TLRPC.Chat) obj);
                tL_channels_updateUsername.username = "";
                rb2Var.getConnectionsManager().sendRequest(tL_channels_updateUsername, new db2(rb2Var, (byte) 0), 64);
                return;
            case 10:
                gw2 gw2Var = (gw2) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList = new ArrayList();
                arrayList.add(user);
                gw2Var.getContactsController().i(arrayList, true);
                user.contact = false;
                gw2Var.finishFragment();
                return;
            case 11:
                ((ContactsActivity) obj2).k0((String) obj);
                return;
            case 12:
                ContactsActivity contactsActivity = (ContactsActivity) obj2;
                TLRPC.User user2 = (TLRPC.User) obj;
                qw2 qw2Var = contactsActivity.V;
                if (qw2Var != null) {
                    qw2Var.b(user2);
                    contactsActivity.V = null;
                    return;
                }
                return;
            case 23:
                ((ki3) obj2).p0((TLRPC.User) obj);
                return;
            case 24:
                rx6 mediaDataController = ((am3) obj2).getMediaDataController();
                long j = ((TLRPC.User) obj).id;
                for (int i2 = 0; i2 < mediaDataController.m1.size(); i2++) {
                    if (((TLRPC.TL_topPeer) mediaDataController.m1.get(i2)).peer.user_id == j) {
                        mediaDataController.m1.remove(i2);
                        TLRPC.TL_contacts_resetTopPeerRating tL_contacts_resetTopPeerRating = new TLRPC.TL_contacts_resetTopPeerRating();
                        tL_contacts_resetTopPeerRating.category = new TLRPC.TL_topPeerCategoryBotsApp();
                        tL_contacts_resetTopPeerRating.peer = mediaDataController.getMessagesController().j1(j);
                        mediaDataController.getConnectionsManager().sendRequest(tL_contacts_resetTopPeerRating, new vg2((byte) 0));
                        mediaDataController.getMessagesStorage().a.b(new mw6(mediaDataController, j, 2));
                        mediaDataController.getNotificationCenter().k(87, new Object[0]);
                        return;
                    }
                }
                return;
            case 27:
                qh7 qh7Var = (qh7) obj;
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = qh7Var.a;
                am3 am3Var = ((rl3) obj2).b;
                am3Var.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, null);
                am3Var.getMessagesController().t4(qh7Var);
                zk7 messagesStorage = am3Var.getMessagesStorage();
                messagesStorage.a.b(new zd7(messagesStorage, qh7Var, (byte) 27));
                return;
            default:
                ((gw3) obj2).a(((gu0) obj).getText().toString().trim());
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
                cb2 cb2Var = (cb2) obj2;
                cb2Var.getClass();
                ((ce) obj).dismiss();
                cb2Var.O0 = false;
                if (j != 0) {
                    cb2Var.w0 = j;
                    TLRPC.Chat M0 = cb2Var.getMessagesController().M0(Long.valueOf(j));
                    cb2Var.x0 = M0;
                    TLRPC.ChatFull chatFull = cb2Var.y0;
                    if (chatFull != null) {
                        chatFull.hidden_prehistory = true;
                    }
                    if (M0.forum_tabs != cb2Var.H0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (M0.forum_sidebar != cb2Var.I0) {
                        z2 = true;
                    }
                    cb2Var.getMessagesController().p5(cb2Var.w0, cb2Var.F0, cb2Var.H0, cb2Var.I0);
                    TLRPC.Chat chat = cb2Var.x0;
                    chat.forum = cb2Var.F0;
                    chat.forum_tabs = cb2Var.H0;
                    chat.forum_sidebar = cb2Var.I0;
                    if (z || z2) {
                        cb2Var.w0(z);
                        return;
                    }
                    return;
                }
                return;
            case 2:
            default:
                gc2 gc2Var = (gc2) obj2;
                Runnable runnable = (Runnable) obj;
                if (j != 0) {
                    kc2 kc2Var = gc2Var.y.d;
                    if (kc2Var.s) {
                        kc2Var.w.set(0, kc2Var.getMessagesController().M0(Long.valueOf(j)));
                    } else {
                        kc2Var.F = j;
                        kc2Var.f = kc2Var.getMessagesController().M0(Long.valueOf(j));
                    }
                    runnable.run();
                    return;
                }
                return;
            case 3:
                kc2 kc2Var2 = (kc2) obj2;
                ji5 ji5Var = (ji5) obj;
                if (j != 0) {
                    kc2Var2.getMessagesController().q5(j, false);
                    kc2Var2.e0(kc2Var2.getMessagesController().M0(Long.valueOf(j)), ji5Var);
                    return;
                }
                return;
        }
    }

    public l92(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public l92(ContactsActivity contactsActivity, TLRPC.User user, String str) {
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
