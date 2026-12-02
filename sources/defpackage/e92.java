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
public final class e92 implements wk9, jj7, md, bdc, l8, as8, js2, OnFailureListener, y5a, NativeLifecycleLock.NativeRunnable, NativeLifecycleLock.NativeCallable, bc9, ac6, zb6, ia4, cc9 {
    public final byte a;
    public final Object b;
    public final Object c;

    public e92(bk bkVar, Object obj, long j) {
        this.a = (byte) 21;
        this.b = bkVar;
        this.c = obj;
    }

    @Override
    public final void J(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final Object X(rn2 rn2Var) {
        String str = (String) this.b;
        vr2 vr2Var = (vr2) this.c;
        try {
            Trace.beginSection(str);
            return vr2Var.f.X(rn2Var);
        } finally {
            Trace.endSection();
        }
    }

    @Override
    public final void a(tp4 tp4Var) {
        byte b = this.a;
        Object obj = this.c;
        SpannableString spannableString = (SpannableString) this.b;
        switch (b) {
            case 7:
                ol.d3(new po1(spannableString, tp4Var, (lg2) obj, (byte) 24));
                return;
            default:
                ol.d3(new po1(spannableString, tp4Var, (pq2) obj, (byte) 25));
                return;
        }
    }

    @Override
    public final void b(Object obj, dn4 dn4Var) {
        ((ck) obj).k((t84) this.c, new n17(dn4Var, ((dc3) this.b).e));
    }

    @Override
    public final boolean c(int i, View view) {
        om omVar;
        o04 o04Var = (o04) this.b;
        Context context = (Context) this.c;
        if (!(view instanceof h04) || (omVar = ((h04) view).c) == null) {
            return false;
        }
        a8 a8Var = new a8(o04Var.getContext(), true, true);
        a8Var.setItemHeight(48);
        a8Var.setPadding(ol.M(26.0f), 0, ol.M(26.0f), 0);
        a8Var.setText(pf6.M0(2131751724, null));
        a8Var.getTextView().setTextSize(1, 14.4f);
        a8Var.getTextView().setTypeface(ol.o());
        a8Var.setOnClickListener(new ig3(o04Var, omVar, (byte) 9));
        LinearLayout linearLayout = new LinearLayout(context);
        Drawable mutate = o04Var.getContext().getDrawable(2131232584).mutate();
        vub.x(linearLayout, mutate, xtb.G8, o04Var.H0, PorterDuff.Mode.MULTIPLY);
        linearLayout.setBackground(mutate);
        linearLayout.addView(a8Var);
        m8 m8Var = new m8(linearLayout, -2, -2);
        o04Var.w1 = m8Var;
        m8Var.setClippingEnabled(true);
        o04Var.w1.g();
        o04Var.w1.setInputMethodMode(2);
        o04Var.w1.setSoftInputMode(0);
        o04Var.w1.setOutsideTouchable(true);
        o04Var.w1.setAnimationStyle(2131755191);
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        o04Var.w1.showAtLocation(view, 51, (view.getMeasuredWidth() / 2) + (iArr[0] - ol.M(49.0f)), iArr[1] - ol.M(52.0f));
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
    public final void d() {
        if2 if2Var = (if2) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        if (if2Var.c != null) {
            if2Var.h = actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
            if2Var.a();
        }
    }

    @Override
    public final cy5 e(nl9 nl9Var) {
        stb stbVar = (stb) this.c;
        j92 j92Var = (j92) ((n17) this.b).c;
        cy5 cy5Var = new cy5(j92Var, stbVar, nl9Var, false, false, true);
        j92Var.T = cy5Var;
        return cy5Var;
    }

    @Override
    public final fa4[] f(Uri uri, Map map) {
        fa4 he3Var;
        ie3 ie3Var = (ie3) this.b;
        dr4 dr4Var = (dr4) this.c;
        if (ie3Var.c.k(dr4Var)) {
            he3Var = new jkb(ie3Var.c.w(dr4Var), null);
        } else {
            he3Var = new he3(dr4Var);
        }
        return new fa4[]{he3Var};
    }

    @Override
    public final boolean f0(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((gf2) this.b).f0(tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.c);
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
                ((rl3) obj2).O3((ql3) obj, view, i);
                return;
        }
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        bk bkVar = (bk) this.b;
        switch (b) {
            case 20:
                ((ck) obj).w(bkVar, (gx6) this.c);
                return;
            default:
                ((ck) obj).onRenderedFirstFrame(bkVar);
                return;
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                jb2 jb2Var = (jb2) obj2;
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                tL_channels_updateUsername.channel = zg7.i1((TLRPC.Chat) obj);
                tL_channels_updateUsername.username = "";
                jb2Var.getConnectionsManager().sendRequest(tL_channels_updateUsername, new va2(jb2Var, (byte) 0), 64);
                return;
            case 10:
                yv2 yv2Var = (yv2) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList = new ArrayList();
                arrayList.add(user);
                yv2Var.getContactsController().i(arrayList, true);
                user.contact = false;
                yv2Var.finishFragment();
                return;
            case 11:
                ((ContactsActivity) obj2).k0((String) obj);
                return;
            case 12:
                ContactsActivity contactsActivity = (ContactsActivity) obj2;
                TLRPC.User user2 = (TLRPC.User) obj;
                iw2 iw2Var = contactsActivity.V;
                if (iw2Var != null) {
                    iw2Var.b(user2);
                    contactsActivity.V = null;
                    return;
                }
                return;
            case 23:
                ((zh3) obj2).o0((TLRPC.User) obj);
                return;
            case 24:
                hw6 mediaDataController = ((rl3) obj2).getMediaDataController();
                long j = ((TLRPC.User) obj).id;
                for (int i2 = 0; i2 < mediaDataController.m1.size(); i2++) {
                    if (((TLRPC.TL_topPeer) mediaDataController.m1.get(i2)).peer.user_id == j) {
                        mediaDataController.m1.remove(i2);
                        TLRPC.TL_contacts_resetTopPeerRating tL_contacts_resetTopPeerRating = new TLRPC.TL_contacts_resetTopPeerRating();
                        tL_contacts_resetTopPeerRating.category = new TLRPC.TL_topPeerCategoryBotsApp();
                        tL_contacts_resetTopPeerRating.peer = mediaDataController.getMessagesController().j1(j);
                        mediaDataController.getConnectionsManager().sendRequest(tL_contacts_resetTopPeerRating, new ng2((byte) 0));
                        mediaDataController.getMessagesStorage().a.c(new cv6(mediaDataController, j, 2));
                        mediaDataController.getNotificationCenter().k(85, new Object[0]);
                        return;
                    }
                }
                return;
            case 27:
                fg7 fg7Var = (fg7) obj;
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = fg7Var.a;
                rl3 rl3Var = ((il3) obj2).b;
                rl3Var.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, null);
                rl3Var.getMessagesController().r4(fg7Var);
                pj7 messagesStorage = rl3Var.getMessagesStorage();
                messagesStorage.a.c(new wc7(messagesStorage, fg7Var, (byte) 20));
                return;
            default:
                ((yv3) obj2).a(((vt0) obj).getText().toString().trim());
                return;
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        String str;
        hy4 ey4Var;
        String str2;
        s23 r23Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 13:
                m43 m43Var = (m43) obj2;
                CancellationSignal cancellationSignal = (CancellationSignal) obj;
                exc.getClass();
                if ((exc instanceof no) && o43.b.contains(Integer.valueOf(((no) exc).getStatusCode()))) {
                    str = "GET_INTERRUPTED";
                } else {
                    str = "GET_NO_CREDENTIALS";
                }
                String str3 = "During begin sign in, failure response from one tap: " + exc.getMessage();
                int hashCode = str.hashCode();
                if (hashCode != -1567968963) {
                    if (hashCode != -154594663) {
                        if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                            ey4Var = new jr7(str3);
                        }
                        ey4Var = new gy4(str3, (byte) 2);
                    } else {
                        if (str.equals("GET_INTERRUPTED")) {
                            ey4Var = new iy4(str3);
                        }
                        ey4Var = new gy4(str3, (byte) 2);
                    }
                } else {
                    if (str.equals("GET_CANCELED_TAG")) {
                        ey4Var = new ey4(str3);
                    }
                    ey4Var = new gy4(str3, (byte) 2);
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!c53.a(cancellationSignal)) {
                    m43Var.f().execute(new l43(m43Var, ey4Var, (byte) 0));
                    return;
                }
                return;
            default:
                t43 t43Var = (t43) obj2;
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj;
                exc.getClass();
                if ((exc instanceof no) && o43.b.contains(Integer.valueOf(((no) exc).getStatusCode()))) {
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
                if (!c53.a(cancellationSignal2)) {
                    Executor executor = t43Var.g;
                    if (executor != null) {
                        executor.execute(new s43(t43Var, r23Var, (byte) 0));
                        return;
                    } else {
                        pv5.e("executor");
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
                ua2 ua2Var = (ua2) obj2;
                ua2Var.getClass();
                ((pd) obj).dismiss();
                ua2Var.O0 = false;
                if (j != 0) {
                    ua2Var.w0 = j;
                    TLRPC.Chat M0 = ua2Var.getMessagesController().M0(Long.valueOf(j));
                    ua2Var.x0 = M0;
                    TLRPC.ChatFull chatFull = ua2Var.y0;
                    if (chatFull != null) {
                        chatFull.hidden_prehistory = true;
                    }
                    if (M0.forum_tabs != ua2Var.H0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (M0.forum_sidebar != ua2Var.I0) {
                        z2 = true;
                    }
                    ua2Var.getMessagesController().n5(ua2Var.w0, ua2Var.F0, ua2Var.H0, ua2Var.I0);
                    TLRPC.Chat chat = ua2Var.x0;
                    chat.forum = ua2Var.F0;
                    chat.forum_tabs = ua2Var.H0;
                    chat.forum_sidebar = ua2Var.I0;
                    if (z || z2) {
                        ua2Var.v0(z);
                        return;
                    }
                    return;
                }
                return;
            case 2:
            default:
                yb2 yb2Var = (yb2) obj2;
                Runnable runnable = (Runnable) obj;
                if (j != 0) {
                    cc2 cc2Var = yb2Var.y.d;
                    if (cc2Var.s) {
                        cc2Var.w.set(0, cc2Var.getMessagesController().M0(Long.valueOf(j)));
                    } else {
                        cc2Var.F = j;
                        cc2Var.f = cc2Var.getMessagesController().M0(Long.valueOf(j));
                    }
                    runnable.run();
                    return;
                }
                return;
            case 3:
                cc2 cc2Var2 = (cc2) obj2;
                sg5 sg5Var = (sg5) obj;
                if (j != 0) {
                    cc2Var2.getMessagesController().o5(j, false);
                    cc2Var2.d0(cc2Var2.getMessagesController().M0(Long.valueOf(j)), sg5Var);
                    return;
                }
                return;
        }
    }

    public e92(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public e92(ContactsActivity contactsActivity, TLRPC.User user, String str) {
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
