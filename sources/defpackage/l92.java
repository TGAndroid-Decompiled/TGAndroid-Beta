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
public final class l92 implements jo9, wl7, vd, nhc, n8, tv8, et2, OnFailureListener, o9a, NativeLifecycleLock.NativeRunnable, NativeLifecycleLock.NativeCallable, vf9, ve6, ue6, fb4, wf9 {
    public final byte a;
    public final Object b;
    public final Object c;

    public l92(ok okVar, Object obj, long j) {
        this.a = (byte) 21;
        this.b = okVar;
        this.c = obj;
    }

    @Override
    public final Object H(mo2 mo2Var) {
        String str = (String) this.b;
        qs2 qs2Var = (qs2) this.c;
        try {
            Trace.beginSection(str);
            return qs2Var.f.H(mo2Var);
        } finally {
            Trace.endSection();
        }
    }

    @Override
    public final void a(yt4 yt4Var) {
        byte b = this.a;
        Object obj = this.c;
        SpannableString spannableString = (SpannableString) this.b;
        switch (b) {
            case 7:
                bm.f3(new ip1(spannableString, yt4Var, (ch2) obj, (byte) 22));
                return;
            default:
                bm.f3(new ip1(spannableString, yt4Var, (kr2) obj, (byte) 23));
                return;
        }
    }

    @Override
    public final void b() {
        zf2 zf2Var = (zf2) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        if (zf2Var.c != null) {
            zf2Var.h = actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
            zf2Var.a();
        }
    }

    @Override
    public final boolean c(int i, View view) {
        bn bnVar;
        m14 m14Var = (m14) this.b;
        Context context = (Context) this.c;
        if (!(view instanceof f14) || (bnVar = ((f14) view).c) == null) {
            return false;
        }
        c8 c8Var = new c8(m14Var.getContext(), true, true);
        c8Var.setItemHeight(48);
        c8Var.setPadding(bm.M(26.0f), 0, bm.M(26.0f), 0);
        c8Var.setText(ki6.M0(2131751726, null));
        c8Var.getTextView().setTextSize(1, 14.4f);
        c8Var.getTextView().setTypeface(bm.o());
        c8Var.setOnClickListener(new eh3(m14Var, bnVar, (byte) 9));
        LinearLayout linearLayout = new LinearLayout(context);
        Drawable mutate = m14Var.getContext().getDrawable(2131232590).mutate();
        izb.x(linearLayout, mutate, gyb.A8, m14Var.H0, PorterDuff.Mode.MULTIPLY);
        linearLayout.setBackground(mutate);
        linearLayout.addView(c8Var);
        o8 o8Var = new o8(linearLayout, -2, -2);
        m14Var.w1 = o8Var;
        o8Var.setClippingEnabled(true);
        m14Var.w1.g();
        m14Var.w1.setInputMethodMode(2);
        m14Var.w1.setSoftInputMode(0);
        m14Var.w1.setOutsideTouchable(true);
        m14Var.w1.setAnimationStyle(2131755191);
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        m14Var.w1.showAtLocation(view, 51, (view.getMeasuredWidth() / 2) + (iArr[0] - bm.M(49.0f)), iArr[1] - bm.M(52.0f));
        try {
            view.performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        return true;
    }

    @Override
    public final Object call() {
        Boolean lambda$send$7;
        lambda$send$7 = ((DataChannel) this.b).lambda$send$7((DataChannel.Buffer) this.c);
        return lambda$send$7;
    }

    @Override
    public final v06 d(bp9 bp9Var) {
        cyb cybVar = (cyb) this.c;
        q92 q92Var = (q92) ((x37) this.b).c;
        v06 v06Var = new v06(q92Var, cybVar, bp9Var, false, false, true);
        q92Var.T = v06Var;
        return v06Var;
    }

    @Override
    public final void e(Object obj, io4 io4Var) {
        ((pk) obj).k((r94) this.c, new x37(io4Var, ((zc3) this.b).e));
    }

    @Override
    public final cb4[] f(Uri uri, Map map) {
        cb4 ef3Var;
        ff3 ff3Var = (ff3) this.b;
        is4 is4Var = (is4) this.c;
        if (ff3Var.c.g(is4Var)) {
            ef3Var = new tob(ff3Var.c.p(is4Var), null);
        } else {
            ef3Var = new ef3(is4Var);
        }
        return new cb4[]{ef3Var};
    }

    @Override
    public final void g(float f, float f2, int i, View view) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 18:
                ((DataSettingsActivity) obj2).s0((Context) obj, view, i, f);
                return;
            default:
                ((om3) obj2).P3((nm3) obj, view, i);
                return;
        }
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((xf2) this.b).g0(tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.c);
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        ok okVar = (ok) this.b;
        switch (b) {
            case 20:
                ((pk) obj).w(okVar, (rz6) this.c);
                return;
            default:
                ((pk) obj).onRenderedFirstFrame(okVar);
                return;
        }
    }

    @Override
    public final void l(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                ub2 ub2Var = (ub2) obj2;
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                tL_channels_updateUsername.channel = oj7.i1((TLRPC.Chat) obj);
                tL_channels_updateUsername.username = "";
                ub2Var.getConnectionsManager().sendRequest(tL_channels_updateUsername, new gb2(ub2Var, (byte) 0), 64);
                return;
            case 10:
                tw2 tw2Var = (tw2) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList = new ArrayList();
                arrayList.add(user);
                tw2Var.getContactsController().i(arrayList, true);
                user.contact = false;
                tw2Var.finishFragment();
                return;
            case 11:
                ((ContactsActivity) obj2).k0((String) obj);
                return;
            case 12:
                ContactsActivity contactsActivity = (ContactsActivity) obj2;
                TLRPC.User user2 = (TLRPC.User) obj;
                dx2 dx2Var = contactsActivity.V;
                if (dx2Var != null) {
                    dx2Var.b(user2);
                    contactsActivity.V = null;
                    return;
                }
                return;
            case 23:
                ((xi3) obj2).p0((TLRPC.User) obj);
                return;
            case 24:
                sy6 mediaDataController = ((om3) obj2).getMediaDataController();
                long j = ((TLRPC.User) obj).id;
                for (int i2 = 0; i2 < mediaDataController.m1.size(); i2++) {
                    if (((TLRPC.TL_topPeer) mediaDataController.m1.get(i2)).peer.user_id == j) {
                        mediaDataController.m1.remove(i2);
                        TLRPC.TL_contacts_resetTopPeerRating tL_contacts_resetTopPeerRating = new TLRPC.TL_contacts_resetTopPeerRating();
                        tL_contacts_resetTopPeerRating.category = new TLRPC.TL_topPeerCategoryBotsApp();
                        tL_contacts_resetTopPeerRating.peer = mediaDataController.getMessagesController().j1(j);
                        mediaDataController.getConnectionsManager().sendRequest(tL_contacts_resetTopPeerRating, new eh2((byte) 0));
                        mediaDataController.getMessagesStorage().a.b(new nx6(mediaDataController, j, 2));
                        mediaDataController.getNotificationCenter().k(87, new Object[0]);
                        return;
                    }
                }
                return;
            case 27:
                ti7 ti7Var = (ti7) obj;
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = ti7Var.a;
                om3 om3Var = ((fm3) obj2).b;
                om3Var.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, null);
                om3Var.getMessagesController().t4(ti7Var);
                cm7 messagesStorage = om3Var.getMessagesStorage();
                messagesStorage.a.b(new df7(messagesStorage, ti7Var, (byte) 27));
                return;
            default:
                ((xw3) obj2).a(((gu0) obj).getText().toString().trim());
                return;
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        String str;
        rz4 oz4Var;
        String str2;
        o33 n33Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 13:
                i53 i53Var = (i53) obj2;
                CancellationSignal cancellationSignal = (CancellationSignal) obj;
                exc.getClass();
                if ((exc instanceof bp) && k53.b.contains(Integer.valueOf(((bp) exc).getStatusCode()))) {
                    str = "GET_INTERRUPTED";
                } else {
                    str = "GET_NO_CREDENTIALS";
                }
                String str3 = "During begin sign in, failure response from one tap: " + exc.getMessage();
                int hashCode = str.hashCode();
                if (hashCode != -1567968963) {
                    if (hashCode != -154594663) {
                        if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                            oz4Var = new yu7(str3);
                        }
                        oz4Var = new qz4(str3, (byte) 2);
                    } else {
                        if (str.equals("GET_INTERRUPTED")) {
                            oz4Var = new sz4(str3);
                        }
                        oz4Var = new qz4(str3, (byte) 2);
                    }
                } else {
                    if (str.equals("GET_CANCELED_TAG")) {
                        oz4Var = new oz4(str3);
                    }
                    oz4Var = new qz4(str3, (byte) 2);
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!y53.a(cancellationSignal)) {
                    i53Var.f().execute(new h53(i53Var, oz4Var, (byte) 0));
                    return;
                }
                return;
            default:
                p53 p53Var = (p53) obj2;
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj;
                exc.getClass();
                if ((exc instanceof bp) && k53.b.contains(Integer.valueOf(((bp) exc).getStatusCode()))) {
                    str2 = "CREATE_INTERRUPTED";
                } else {
                    str2 = "CREATE_UNKNOWN";
                }
                String str4 = "During create public key credential, fido registration failure: " + exc.getMessage();
                if (str2.equals("CREATE_CANCELED")) {
                    n33Var = new m33(str4);
                } else if (str2.equals("CREATE_INTERRUPTED")) {
                    n33Var = new q33(str4);
                } else {
                    n33Var = new n33(str4, (byte) 2);
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!y53.a(cancellationSignal2)) {
                    Executor executor = p53Var.g;
                    if (executor != null) {
                        executor.execute(new o53(p53Var, n33Var, (byte) 0));
                        return;
                    } else {
                        gy5.e("executor");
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
                fb2 fb2Var = (fb2) obj2;
                fb2Var.getClass();
                ((de) obj).dismiss();
                fb2Var.O0 = false;
                if (j != 0) {
                    fb2Var.w0 = j;
                    TLRPC.Chat M0 = fb2Var.getMessagesController().M0(Long.valueOf(j));
                    fb2Var.x0 = M0;
                    TLRPC.ChatFull chatFull = fb2Var.y0;
                    if (chatFull != null) {
                        chatFull.hidden_prehistory = true;
                    }
                    if (M0.forum_tabs != fb2Var.H0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (M0.forum_sidebar != fb2Var.I0) {
                        z2 = true;
                    }
                    fb2Var.getMessagesController().p5(fb2Var.w0, fb2Var.F0, fb2Var.H0, fb2Var.I0);
                    TLRPC.Chat chat = fb2Var.x0;
                    chat.forum = fb2Var.F0;
                    chat.forum_tabs = fb2Var.H0;
                    chat.forum_sidebar = fb2Var.I0;
                    if (z || z2) {
                        fb2Var.w0(z);
                        return;
                    }
                    return;
                }
                return;
            case 2:
            default:
                lc2 lc2Var = (lc2) obj2;
                Runnable runnable = (Runnable) obj;
                if (j != 0) {
                    pc2 pc2Var = lc2Var.y.d;
                    if (pc2Var.s) {
                        pc2Var.w.set(0, pc2Var.getMessagesController().M0(Long.valueOf(j)));
                    } else {
                        pc2Var.F = j;
                        pc2Var.f = pc2Var.getMessagesController().M0(Long.valueOf(j));
                    }
                    runnable.run();
                    return;
                }
                return;
            case 3:
                pc2 pc2Var2 = (pc2) obj2;
                jj5 jj5Var = (jj5) obj;
                if (j != 0) {
                    pc2Var2.getMessagesController().q5(j, false);
                    pc2Var2.e0(pc2Var2.getMessagesController().M0(Long.valueOf(j)), jj5Var);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean z(View view) {
        byte b = this.a;
        return false;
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
