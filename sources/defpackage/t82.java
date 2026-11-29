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
public final class t82 implements di9, ih7, fe, cac, l8, hp8, zr2, OnFailureListener, g3a, NativeLifecycleLock.NativeRunnable, NativeLifecycleLock.NativeCallable, j99, aa6, z96, k94, k99 {
    public final byte a;
    public final Object b;
    public final Object c;

    public t82(uk ukVar, Object obj, long j) {
        this.a = (byte) 21;
        this.b = ukVar;
        this.c = obj;
    }

    @Override
    public final void a(do4 do4Var) {
        byte b = this.a;
        Object obj = this.c;
        SpannableString spannableString = (SpannableString) this.b;
        switch (b) {
            case 7:
                hm.c3(new oo1(spannableString, do4Var, (bg2) obj, (byte) 25));
                return;
            default:
                hm.c3(new oo1(spannableString, do4Var, (fq2) obj, (byte) 26));
                return;
        }
    }

    @Override
    public final bw5 b(vi9 vi9Var) {
        wqb wqbVar = (wqb) this.c;
        y82 y82Var = (y82) ((nz6) this.b).c;
        bw5 bw5Var = new bw5(y82Var, wqbVar, vi9Var, false, false, true);
        y82Var.I = bw5Var;
        return bw5Var;
    }

    @Override
    public final Object b0(hn2 hn2Var) {
        String str = (String) this.b;
        lr2 lr2Var = (lr2) this.c;
        try {
            Trace.beginSection(str);
            return lr2Var.f.b0(hn2Var);
        } finally {
            Trace.endSection();
        }
    }

    @Override
    public final void c() {
        ye2 ye2Var = (ye2) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        if (ye2Var.c != null) {
            ye2Var.h = actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
            ye2Var.a();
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
        hn hnVar;
        qz3 qz3Var = (qz3) this.b;
        Context context = (Context) this.c;
        if (!(view instanceof jz3) || (hnVar = ((jz3) view).c) == null) {
            return false;
        }
        a8 a8Var = new a8(qz3Var.getContext(), true, true);
        a8Var.setItemHeight(48);
        a8Var.setPadding(hm.L(26.0f), 0, hm.L(26.0f), 0);
        a8Var.setText(nd6.M0(2131751700, null));
        a8Var.getTextView().setTextSize(1, 14.4f);
        a8Var.getTextView().setTypeface(hm.o());
        a8Var.setOnClickListener(new sf3(qz3Var, hnVar, (byte) 9));
        LinearLayout linearLayout = new LinearLayout(context);
        Drawable mutate = qz3Var.getContext().getDrawable(2131232581).mutate();
        asb.x(linearLayout, mutate, brb.G8, qz3Var.J0, PorterDuff.Mode.MULTIPLY);
        linearLayout.setBackground(mutate);
        linearLayout.addView(a8Var);
        m8 m8Var = new m8(linearLayout, -2, -2);
        qz3Var.A1 = m8Var;
        m8Var.setClippingEnabled(true);
        qz3Var.A1.g();
        qz3Var.A1.setInputMethodMode(2);
        qz3Var.A1.setSoftInputMode(0);
        qz3Var.A1.setOutsideTouchable(true);
        qz3Var.A1.setAnimationStyle(2131755191);
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        qz3Var.A1.showAtLocation(view, 51, (view.getMeasuredWidth() / 2) + (iArr[0] - hm.L(49.0f)), iArr[1] - hm.L(52.0f));
        try {
            view.performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        return true;
    }

    @Override
    public final void e(Object obj, pl4 pl4Var) {
        ((vk) obj).y((v74) this.c, new si2(pl4Var, ((mb3) this.b).e));
    }

    @Override
    public final h94[] f(Uri uri, Map map) {
        h94 qd3Var;
        rd3 rd3Var = (rd3) this.b;
        np4 np4Var = (np4) this.c;
        if (rd3Var.c.j(np4Var)) {
            qd3Var = new nhb(rd3Var.c.r(np4Var), null);
        } else {
            qd3Var = new qd3(np4Var);
        }
        return new h94[]{qd3Var};
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 18:
                ((DataSettingsActivity) obj2).r0((Context) obj, view, i, f);
                return;
            default:
                ((bl3) obj2).O3((al3) obj, view, i);
                return;
        }
    }

    @Override
    public final void i(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((we2) this.b).f0(tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.c);
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        uk ukVar = (uk) this.b;
        switch (b) {
            case 20:
                ((vk) obj).u(ukVar, (hv6) this.c);
                return;
            default:
                ((vk) obj).onRenderedFirstFrame(ukVar);
                return;
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        String str;
        qw4 nw4Var;
        String str2;
        b23 a23Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 13:
                v33 v33Var = (v33) obj2;
                CancellationSignal cancellationSignal = (CancellationSignal) obj;
                exc.getClass();
                if ((exc instanceof bp) && x33.b.contains(Integer.valueOf(((bp) exc).getStatusCode()))) {
                    str = "GET_INTERRUPTED";
                } else {
                    str = "GET_NO_CREDENTIALS";
                }
                String str3 = "During begin sign in, failure response from one tap: " + exc.getMessage();
                int hashCode = str.hashCode();
                if (hashCode != -1567968963) {
                    if (hashCode != -154594663) {
                        if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                            nw4Var = new to7(str3);
                        }
                        nw4Var = new pw4(str3, (byte) 2);
                    } else {
                        if (str.equals("GET_INTERRUPTED")) {
                            nw4Var = new rw4(str3);
                        }
                        nw4Var = new pw4(str3, (byte) 2);
                    }
                } else {
                    if (str.equals("GET_CANCELED_TAG")) {
                        nw4Var = new nw4(str3);
                    }
                    nw4Var = new pw4(str3, (byte) 2);
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!k43.a(cancellationSignal)) {
                    v33Var.f().execute(new u33(v33Var, nw4Var, (byte) 0));
                    return;
                }
                return;
            default:
                c43 c43Var = (c43) obj2;
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj;
                exc.getClass();
                if ((exc instanceof bp) && x33.b.contains(Integer.valueOf(((bp) exc).getStatusCode()))) {
                    str2 = "CREATE_INTERRUPTED";
                } else {
                    str2 = "CREATE_UNKNOWN";
                }
                String str4 = "During create public key credential, fido registration failure: " + exc.getMessage();
                if (str2.equals("CREATE_CANCELED")) {
                    a23Var = new z13(str4);
                } else if (str2.equals("CREATE_INTERRUPTED")) {
                    a23Var = new d23(str4);
                } else {
                    a23Var = new a23(str4, (byte) 2);
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!k43.a(cancellationSignal2)) {
                    Executor executor = c43Var.g;
                    if (executor != null) {
                        executor.execute(new b43(c43Var, a23Var, (byte) 0));
                        return;
                    } else {
                        pt5.e("executor");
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
    public final void run(long j) {
        boolean z;
        byte b = this.a;
        boolean z2 = false;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 1:
                ja2 ja2Var = (ja2) obj2;
                ja2Var.getClass();
                ((ie) obj).dismiss();
                ja2Var.O0 = false;
                if (j != 0) {
                    ja2Var.w0 = j;
                    TLRPC.Chat N0 = ja2Var.getMessagesController().N0(Long.valueOf(j));
                    ja2Var.x0 = N0;
                    TLRPC.ChatFull chatFull = ja2Var.y0;
                    if (chatFull != null) {
                        chatFull.hidden_prehistory = true;
                    }
                    if (N0.forum_tabs != ja2Var.H0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (N0.forum_sidebar != ja2Var.I0) {
                        z2 = true;
                    }
                    ja2Var.getMessagesController().p5(ja2Var.w0, ja2Var.F0, ja2Var.H0, ja2Var.I0);
                    TLRPC.Chat chat = ja2Var.x0;
                    chat.forum = ja2Var.F0;
                    chat.forum_tabs = ja2Var.H0;
                    chat.forum_sidebar = ja2Var.I0;
                    if (z || z2) {
                        ja2Var.v0(z);
                        return;
                    }
                    return;
                }
                return;
            case 2:
            default:
                nb2 nb2Var = (nb2) obj2;
                Runnable runnable = (Runnable) obj;
                if (j != 0) {
                    rb2 rb2Var = nb2Var.y.d;
                    if (rb2Var.s) {
                        rb2Var.w.set(0, rb2Var.getMessagesController().N0(Long.valueOf(j)));
                    } else {
                        rb2Var.F = j;
                        rb2Var.f = rb2Var.getMessagesController().N0(Long.valueOf(j));
                    }
                    runnable.run();
                    return;
                }
                return;
            case 3:
                rb2 rb2Var2 = (rb2) obj2;
                re5 re5Var = (re5) obj;
                if (j != 0) {
                    rb2Var2.getMessagesController().q5(j, false);
                    rb2Var2.d0(rb2Var2.getMessagesController().N0(Long.valueOf(j)), re5Var);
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
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                ya2 ya2Var = (ya2) obj2;
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                tL_channels_updateUsername.channel = ye7.j1((TLRPC.Chat) obj);
                tL_channels_updateUsername.username = "";
                ya2Var.getConnectionsManager().sendRequest(tL_channels_updateUsername, new ka2(ya2Var, (byte) 0), 64);
                return;
            case 10:
                hv2 hv2Var = (hv2) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList = new ArrayList();
                arrayList.add(user);
                hv2Var.getContactsController().i(arrayList, true);
                user.contact = false;
                hv2Var.finishFragment();
                return;
            case 11:
                ((ContactsActivity) obj2).k0((String) obj);
                return;
            case 12:
                ContactsActivity contactsActivity = (ContactsActivity) obj2;
                TLRPC.User user2 = (TLRPC.User) obj;
                rv2 rv2Var = contactsActivity.V;
                if (rv2Var != null) {
                    rv2Var.b(user2);
                    contactsActivity.V = null;
                    return;
                }
                return;
            case 23:
                ((kh3) obj2).o0((TLRPC.User) obj);
                return;
            case 24:
                iu6 mediaDataController = ((bl3) obj2).getMediaDataController();
                long j = ((TLRPC.User) obj).id;
                for (int i2 = 0; i2 < mediaDataController.m1.size(); i2++) {
                    if (((TLRPC.TL_topPeer) mediaDataController.m1.get(i2)).peer.user_id == j) {
                        mediaDataController.m1.remove(i2);
                        TLRPC.TL_contacts_resetTopPeerRating tL_contacts_resetTopPeerRating = new TLRPC.TL_contacts_resetTopPeerRating();
                        tL_contacts_resetTopPeerRating.category = new TLRPC.TL_topPeerCategoryBotsApp();
                        tL_contacts_resetTopPeerRating.peer = mediaDataController.getMessagesController().k1(j);
                        mediaDataController.getConnectionsManager().sendRequest(tL_contacts_resetTopPeerRating, new dg2((byte) 0));
                        mediaDataController.getMessagesStorage().a.c(new dt6(mediaDataController, j, 2));
                        mediaDataController.getNotificationCenter().k(85, new Object[0]);
                        return;
                    }
                }
                return;
            case 27:
                ee7 ee7Var = (ee7) obj;
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = ee7Var.a;
                bl3 bl3Var = ((rk3) obj2).b;
                bl3Var.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, null);
                bl3Var.getMessagesController().t4(ee7Var);
                nh7 messagesStorage = bl3Var.getMessagesStorage();
                messagesStorage.a.c(new sa7(messagesStorage, ee7Var, (byte) 21));
                return;
            default:
                ((fv3) obj2).a(((wc) obj).getText().toString().trim());
                return;
        }
    }

    public t82(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public t82(ContactsActivity contactsActivity, TLRPC.User user, String str) {
        this.a = (byte) 12;
        this.b = contactsActivity;
        this.c = user;
    }

    private final void g(View view, float f, float f2) {
    }

    private final void j(View view, float f, float f2) {
    }

    @Override
    public final void run() {
        ((DataChannel) this.b).lambda$registerObserver$0((DataChannel.Observer) this.c);
    }
}
