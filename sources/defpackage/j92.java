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
public final class j92 implements nm9, ak7, td, xec, n8, qt8, os2, OnFailureListener, r7a, NativeLifecycleLock.NativeRunnable, NativeLifecycleLock.NativeCallable, rd9, qc6, pc6, la4, sd9 {
    public final byte a;
    public final Object b;
    public final Object c;

    public j92(ik ikVar, Object obj, long j) {
        this.a = (byte) 21;
        this.b = ikVar;
        this.c = obj;
    }

    @Override
    public final void Q(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void a(et4 et4Var) {
        byte b = this.a;
        Object obj = this.c;
        SpannableString spannableString = (SpannableString) this.b;
        switch (b) {
            case 7:
                ul.e3(new to1(spannableString, et4Var, (qg2) obj, (byte) 24));
                return;
            default:
                ul.e3(new to1(spannableString, et4Var, (uq2) obj, (byte) 25));
                return;
        }
    }

    @Override
    public final void b() {
        nf2 nf2Var = (nf2) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        if (nf2Var.c != null) {
            nf2Var.h = actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
            nf2Var.a();
        }
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 18:
                ((DataSettingsActivity) obj2).r0((Context) obj, view, i, f);
                return;
            default:
                ((xl3) obj2).O3((wl3) obj, view, i);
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
        um umVar;
        t04 t04Var = (t04) this.b;
        Context context = (Context) this.c;
        if (!(view instanceof m04) || (umVar = ((m04) view).c) == null) {
            return false;
        }
        c8 c8Var = new c8(t04Var.getContext(), true, true);
        c8Var.setItemHeight(48);
        c8Var.setPadding(ul.M(26.0f), 0, ul.M(26.0f), 0);
        c8Var.setText(fg6.M0(2131751725, null));
        c8Var.getTextView().setTextSize(1, 14.4f);
        c8Var.getTextView().setTypeface(ul.o());
        c8Var.setOnClickListener(new og3(t04Var, umVar, (byte) 9));
        LinearLayout linearLayout = new LinearLayout(context);
        Drawable mutate = t04Var.getContext().getDrawable(2131232588).mutate();
        qwb.x(linearLayout, mutate, svb.G8, t04Var.H0, PorterDuff.Mode.MULTIPLY);
        linearLayout.setBackground(mutate);
        linearLayout.addView(c8Var);
        o8 o8Var = new o8(linearLayout, -2, -2);
        t04Var.w1 = o8Var;
        o8Var.setClippingEnabled(true);
        t04Var.w1.g();
        t04Var.w1.setInputMethodMode(2);
        t04Var.w1.setSoftInputMode(0);
        t04Var.w1.setOutsideTouchable(true);
        t04Var.w1.setAnimationStyle(2131755191);
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        t04Var.w1.showAtLocation(view, 51, (view.getMeasuredWidth() / 2) + (iArr[0] - ul.M(49.0f)), iArr[1] - ul.M(52.0f));
        try {
            view.performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        return true;
    }

    @Override
    public final Object d0(vn2 vn2Var) {
        String str = (String) this.b;
        as2 as2Var = (as2) this.c;
        try {
            Trace.beginSection(str);
            return as2Var.f.d0(vn2Var);
        } finally {
            Trace.endSection();
        }
    }

    @Override
    public final sy5 e(en9 en9Var) {
        nvb nvbVar = (nvb) this.c;
        o92 o92Var = (o92) ((e27) this.b).c;
        sy5 sy5Var = new sy5(o92Var, nvbVar, en9Var, false, false, true);
        o92Var.T = sy5Var;
        return sy5Var;
    }

    @Override
    public final void f(Object obj, on4 on4Var) {
        ((jk) obj).k((x84) this.c, new e27(on4Var, ((ic3) this.b).e));
    }

    @Override
    public final ia4[] g(Uri uri, Map map) {
        ia4 ne3Var;
        oe3 oe3Var = (oe3) this.b;
        or4 or4Var = (or4) this.c;
        if (oe3Var.c.j(or4Var)) {
            ne3Var = new emb(oe3Var.c.v(or4Var), null);
        } else {
            ne3Var = new ne3(or4Var);
        }
        return new ia4[]{ne3Var};
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((lf2) this.b).f0(tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.c);
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        ik ikVar = (ik) this.b;
        switch (b) {
            case 20:
                ((jk) obj).w(ikVar, (xx6) this.c);
                return;
            default:
                ((jk) obj).onRenderedFirstFrame(ikVar);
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
        wy4 ty4Var;
        String str2;
        x23 w23Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 13:
                q43 q43Var = (q43) obj2;
                CancellationSignal cancellationSignal = (CancellationSignal) obj;
                exc.getClass();
                if ((exc instanceof to) && s43.b.contains(Integer.valueOf(((to) exc).getStatusCode()))) {
                    str = "GET_INTERRUPTED";
                } else {
                    str = "GET_NO_CREDENTIALS";
                }
                String str3 = "During begin sign in, failure response from one tap: " + exc.getMessage();
                int hashCode = str.hashCode();
                if (hashCode != -1567968963) {
                    if (hashCode != -154594663) {
                        if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                            ty4Var = new dt7(str3);
                        }
                        ty4Var = new vy4(str3, (byte) 2);
                    } else {
                        if (str.equals("GET_INTERRUPTED")) {
                            ty4Var = new xy4(str3);
                        }
                        ty4Var = new vy4(str3, (byte) 2);
                    }
                } else {
                    if (str.equals("GET_CANCELED_TAG")) {
                        ty4Var = new ty4(str3);
                    }
                    ty4Var = new vy4(str3, (byte) 2);
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!g53.a(cancellationSignal)) {
                    q43Var.f().execute(new p43(q43Var, ty4Var, (byte) 0));
                    return;
                }
                return;
            default:
                x43 x43Var = (x43) obj2;
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj;
                exc.getClass();
                if ((exc instanceof to) && s43.b.contains(Integer.valueOf(((to) exc).getStatusCode()))) {
                    str2 = "CREATE_INTERRUPTED";
                } else {
                    str2 = "CREATE_UNKNOWN";
                }
                String str4 = "During create public key credential, fido registration failure: " + exc.getMessage();
                if (str2.equals("CREATE_CANCELED")) {
                    w23Var = new v23(str4);
                } else if (str2.equals("CREATE_INTERRUPTED")) {
                    w23Var = new z23(str4);
                } else {
                    w23Var = new w23(str4, (byte) 2);
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!g53.a(cancellationSignal2)) {
                    Executor executor = x43Var.g;
                    if (executor != null) {
                        executor.execute(new w43(x43Var, w23Var, (byte) 0));
                        return;
                    } else {
                        dw5.e("executor");
                        throw null;
                    }
                }
                return;
        }
    }

    @Override
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                ob2 ob2Var = (ob2) obj2;
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                tL_channels_updateUsername.channel = qh7.i1((TLRPC.Chat) obj);
                tL_channels_updateUsername.username = "";
                ob2Var.getConnectionsManager().sendRequest(tL_channels_updateUsername, new ab2(ob2Var, (byte) 0), 64);
                return;
            case 10:
                dw2 dw2Var = (dw2) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList = new ArrayList();
                arrayList.add(user);
                dw2Var.getContactsController().i(arrayList, true);
                user.contact = false;
                dw2Var.finishFragment();
                return;
            case 11:
                ((ContactsActivity) obj2).j0((String) obj);
                return;
            case 12:
                ContactsActivity contactsActivity = (ContactsActivity) obj2;
                TLRPC.User user2 = (TLRPC.User) obj;
                nw2 nw2Var = contactsActivity.V;
                if (nw2Var != null) {
                    nw2Var.b(user2);
                    contactsActivity.V = null;
                    return;
                }
                return;
            case 23:
                ((fi3) obj2).o0((TLRPC.User) obj);
                return;
            case 24:
                yw6 mediaDataController = ((xl3) obj2).getMediaDataController();
                long j = ((TLRPC.User) obj).id;
                for (int i2 = 0; i2 < mediaDataController.m1.size(); i2++) {
                    if (((TLRPC.TL_topPeer) mediaDataController.m1.get(i2)).peer.user_id == j) {
                        mediaDataController.m1.remove(i2);
                        TLRPC.TL_contacts_resetTopPeerRating tL_contacts_resetTopPeerRating = new TLRPC.TL_contacts_resetTopPeerRating();
                        tL_contacts_resetTopPeerRating.category = new TLRPC.TL_topPeerCategoryBotsApp();
                        tL_contacts_resetTopPeerRating.peer = mediaDataController.getMessagesController().j1(j);
                        mediaDataController.getConnectionsManager().sendRequest(tL_contacts_resetTopPeerRating, new sg2((byte) 0));
                        mediaDataController.getMessagesStorage().a.b(new tv6(mediaDataController, j, 2));
                        mediaDataController.getNotificationCenter().k(87, new Object[0]);
                        return;
                    }
                }
                return;
            case 27:
                wg7 wg7Var = (wg7) obj;
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = wg7Var.a;
                xl3 xl3Var = ((ol3) obj2).b;
                xl3Var.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, null);
                xl3Var.getMessagesController().t4(wg7Var);
                gk7 messagesStorage = xl3Var.getMessagesStorage();
                messagesStorage.a.b(new od7(messagesStorage, wg7Var, (byte) 24));
                return;
            default:
                ((ew3) obj2).a(((bu0) obj).getText().toString().trim());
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
                za2 za2Var = (za2) obj2;
                za2Var.getClass();
                ((wd) obj).dismiss();
                za2Var.O0 = false;
                if (j != 0) {
                    za2Var.w0 = j;
                    TLRPC.Chat M0 = za2Var.getMessagesController().M0(Long.valueOf(j));
                    za2Var.x0 = M0;
                    TLRPC.ChatFull chatFull = za2Var.y0;
                    if (chatFull != null) {
                        chatFull.hidden_prehistory = true;
                    }
                    if (M0.forum_tabs != za2Var.H0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (M0.forum_sidebar != za2Var.I0) {
                        z2 = true;
                    }
                    za2Var.getMessagesController().p5(za2Var.w0, za2Var.F0, za2Var.H0, za2Var.I0);
                    TLRPC.Chat chat = za2Var.x0;
                    chat.forum = za2Var.F0;
                    chat.forum_tabs = za2Var.H0;
                    chat.forum_sidebar = za2Var.I0;
                    if (z || z2) {
                        za2Var.v0(z);
                        return;
                    }
                    return;
                }
                return;
            case 2:
            default:
                dc2 dc2Var = (dc2) obj2;
                Runnable runnable = (Runnable) obj;
                if (j != 0) {
                    hc2 hc2Var = dc2Var.y.d;
                    if (hc2Var.s) {
                        hc2Var.w.set(0, hc2Var.getMessagesController().M0(Long.valueOf(j)));
                    } else {
                        hc2Var.F = j;
                        hc2Var.f = hc2Var.getMessagesController().M0(Long.valueOf(j));
                    }
                    runnable.run();
                    return;
                }
                return;
            case 3:
                hc2 hc2Var2 = (hc2) obj2;
                gh5 gh5Var = (gh5) obj;
                if (j != 0) {
                    hc2Var2.getMessagesController().q5(j, false);
                    hc2Var2.d0(hc2Var2.getMessagesController().M0(Long.valueOf(j)), gh5Var);
                    return;
                }
                return;
        }
    }

    public j92(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public j92(ContactsActivity contactsActivity, TLRPC.User user, String str) {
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
