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
public final class n92 implements hn9, gl7, vd, rfc, n8, wu8, ts2, OnFailureListener, l8a, NativeLifecycleLock.NativeRunnable, NativeLifecycleLock.NativeCallable, we9, vd6, ud6, pa4, xe9 {
    public final byte a;
    public final Object b;
    public final Object c;

    public n92(ok okVar, Object obj, long j) {
        this.a = (byte) 21;
        this.b = okVar;
        this.c = obj;
    }

    @Override
    public final void Q(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void a(kt4 kt4Var) {
        byte b = this.a;
        Object obj = this.c;
        SpannableString spannableString = (SpannableString) this.b;
        switch (b) {
            case 7:
                bm.f3(new yo1(spannableString, kt4Var, (ug2) obj, (byte) 24));
                return;
            default:
                bm.f3(new yo1(spannableString, kt4Var, (zq2) obj, (byte) 25));
                return;
        }
    }

    @Override
    public final void b() {
        rf2 rf2Var = (rf2) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        if (rf2Var.c != null) {
            rf2Var.h = actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
            rf2Var.a();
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
                ((bm3) obj2).O3((am3) obj, view, i);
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
        bn bnVar;
        y04 y04Var = (y04) this.b;
        Context context = (Context) this.c;
        if (!(view instanceof r04) || (bnVar = ((r04) view).c) == null) {
            return false;
        }
        c8 c8Var = new c8(y04Var.getContext(), true, true);
        c8Var.setItemHeight(48);
        c8Var.setPadding(bm.M(26.0f), 0, bm.M(26.0f), 0);
        c8Var.setText(kh6.M0(2131751725, null));
        c8Var.getTextView().setTextSize(1, 14.4f);
        c8Var.getTextView().setTypeface(bm.o());
        c8Var.setOnClickListener(new tg3(y04Var, bnVar, (byte) 9));
        LinearLayout linearLayout = new LinearLayout(context);
        Drawable mutate = y04Var.getContext().getDrawable(2131232590).mutate();
        lxb.x(linearLayout, mutate, nwb.G8, y04Var.H0, PorterDuff.Mode.MULTIPLY);
        linearLayout.setBackground(mutate);
        linearLayout.addView(c8Var);
        o8 o8Var = new o8(linearLayout, -2, -2);
        y04Var.w1 = o8Var;
        o8Var.setClippingEnabled(true);
        y04Var.w1.g();
        y04Var.w1.setInputMethodMode(2);
        y04Var.w1.setSoftInputMode(0);
        y04Var.w1.setOutsideTouchable(true);
        y04Var.w1.setAnimationStyle(2131755191);
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        y04Var.w1.showAtLocation(view, 51, (view.getMeasuredWidth() / 2) + (iArr[0] - bm.M(49.0f)), iArr[1] - bm.M(52.0f));
        try {
            view.performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        return true;
    }

    @Override
    public final wz5 e(yn9 yn9Var) {
        iwb iwbVar = (iwb) this.c;
        s92 s92Var = (s92) ((i37) this.b).c;
        wz5 wz5Var = new wz5(s92Var, iwbVar, yn9Var, false, false, true);
        s92Var.T = wz5Var;
        return wz5Var;
    }

    @Override
    public final Object e0(ao2 ao2Var) {
        String str = (String) this.b;
        fs2 fs2Var = (fs2) this.c;
        try {
            Trace.beginSection(str);
            return fs2Var.f.e0(ao2Var);
        } finally {
            Trace.endSection();
        }
    }

    @Override
    public final void f(Object obj, tn4 tn4Var) {
        ((pk) obj).k((b94) this.c, new i37(tn4Var, ((nc3) this.b).e));
    }

    @Override
    public final ma4[] g(Uri uri, Map map) {
        ma4 se3Var;
        te3 te3Var = (te3) this.b;
        ur4 ur4Var = (ur4) this.c;
        if (te3Var.c.j(ur4Var)) {
            se3Var = new anb(te3Var.c.v(ur4Var), null);
        } else {
            se3Var = new se3(ur4Var);
        }
        return new ma4[]{se3Var};
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((pf2) this.b).f0(tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.c);
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        ok okVar = (ok) this.b;
        switch (b) {
            case 20:
                ((pk) obj).w(okVar, (cz6) this.c);
                return;
            default:
                ((pk) obj).onRenderedFirstFrame(okVar);
                return;
        }
    }

    @Override
    public final void m(de deVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                tb2 tb2Var = (tb2) obj2;
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                tL_channels_updateUsername.channel = xi7.i1((TLRPC.Chat) obj);
                tL_channels_updateUsername.username = "";
                tb2Var.getConnectionsManager().sendRequest(tL_channels_updateUsername, new fb2(tb2Var, (byte) 0), 64);
                return;
            case 10:
                iw2 iw2Var = (iw2) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList = new ArrayList();
                arrayList.add(user);
                iw2Var.getContactsController().i(arrayList, true);
                user.contact = false;
                iw2Var.finishFragment();
                return;
            case 11:
                ((ContactsActivity) obj2).j0((String) obj);
                return;
            case 12:
                ContactsActivity contactsActivity = (ContactsActivity) obj2;
                TLRPC.User user2 = (TLRPC.User) obj;
                sw2 sw2Var = contactsActivity.V;
                if (sw2Var != null) {
                    sw2Var.b(user2);
                    contactsActivity.V = null;
                    return;
                }
                return;
            case 23:
                ((li3) obj2).o0((TLRPC.User) obj);
                return;
            case 24:
                dy6 mediaDataController = ((bm3) obj2).getMediaDataController();
                long j = ((TLRPC.User) obj).id;
                for (int i2 = 0; i2 < mediaDataController.m1.size(); i2++) {
                    if (((TLRPC.TL_topPeer) mediaDataController.m1.get(i2)).peer.user_id == j) {
                        mediaDataController.m1.remove(i2);
                        TLRPC.TL_contacts_resetTopPeerRating tL_contacts_resetTopPeerRating = new TLRPC.TL_contacts_resetTopPeerRating();
                        tL_contacts_resetTopPeerRating.category = new TLRPC.TL_topPeerCategoryBotsApp();
                        tL_contacts_resetTopPeerRating.peer = mediaDataController.getMessagesController().j1(j);
                        mediaDataController.getConnectionsManager().sendRequest(tL_contacts_resetTopPeerRating, new wg2((byte) 0));
                        mediaDataController.getMessagesStorage().a.b(new yw6(mediaDataController, j, 2));
                        mediaDataController.getNotificationCenter().k(87, new Object[0]);
                        return;
                    }
                }
                return;
            case 27:
                di7 di7Var = (di7) obj;
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = di7Var.a;
                bm3 bm3Var = ((sl3) obj2).b;
                bm3Var.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, null);
                bm3Var.getMessagesController().t4(di7Var);
                ml7 messagesStorage = bm3Var.getMessagesStorage();
                messagesStorage.a.b(new le7(messagesStorage, di7Var, (byte) 27));
                return;
            default:
                ((iw3) obj2).a(((gu0) obj).getText().toString().trim());
                return;
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        String str;
        az4 xy4Var;
        String str2;
        d33 c33Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 13:
                w43 w43Var = (w43) obj2;
                CancellationSignal cancellationSignal = (CancellationSignal) obj;
                exc.getClass();
                if ((exc instanceof ap) && y43.b.contains(Integer.valueOf(((ap) exc).getStatusCode()))) {
                    str = "GET_INTERRUPTED";
                } else {
                    str = "GET_NO_CREDENTIALS";
                }
                String str3 = "During begin sign in, failure response from one tap: " + exc.getMessage();
                int hashCode = str.hashCode();
                if (hashCode != -1567968963) {
                    if (hashCode != -154594663) {
                        if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                            xy4Var = new iu7(str3);
                        }
                        xy4Var = new zy4(str3, (byte) 2);
                    } else {
                        if (str.equals("GET_INTERRUPTED")) {
                            xy4Var = new bz4(str3);
                        }
                        xy4Var = new zy4(str3, (byte) 2);
                    }
                } else {
                    if (str.equals("GET_CANCELED_TAG")) {
                        xy4Var = new xy4(str3);
                    }
                    xy4Var = new zy4(str3, (byte) 2);
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!m53.a(cancellationSignal)) {
                    w43Var.f().execute(new v43(w43Var, xy4Var, (byte) 0));
                    return;
                }
                return;
            default:
                d53 d53Var = (d53) obj2;
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj;
                exc.getClass();
                if ((exc instanceof ap) && y43.b.contains(Integer.valueOf(((ap) exc).getStatusCode()))) {
                    str2 = "CREATE_INTERRUPTED";
                } else {
                    str2 = "CREATE_UNKNOWN";
                }
                String str4 = "During create public key credential, fido registration failure: " + exc.getMessage();
                if (str2.equals("CREATE_CANCELED")) {
                    c33Var = new b33(str4);
                } else if (str2.equals("CREATE_INTERRUPTED")) {
                    c33Var = new f33(str4);
                } else {
                    c33Var = new c33(str4, (byte) 2);
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!m53.a(cancellationSignal2)) {
                    Executor executor = d53Var.g;
                    if (executor != null) {
                        executor.execute(new c53(d53Var, c33Var, (byte) 0));
                        return;
                    } else {
                        hx5.e("executor");
                        throw null;
                    }
                }
                return;
        }
    }

    @Override
    public final boolean p0(View view) {
        byte b = this.a;
        return false;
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
                eb2 eb2Var = (eb2) obj2;
                eb2Var.getClass();
                ((de) obj).dismiss();
                eb2Var.O0 = false;
                if (j != 0) {
                    eb2Var.w0 = j;
                    TLRPC.Chat M0 = eb2Var.getMessagesController().M0(Long.valueOf(j));
                    eb2Var.x0 = M0;
                    TLRPC.ChatFull chatFull = eb2Var.y0;
                    if (chatFull != null) {
                        chatFull.hidden_prehistory = true;
                    }
                    if (M0.forum_tabs != eb2Var.H0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (M0.forum_sidebar != eb2Var.I0) {
                        z2 = true;
                    }
                    eb2Var.getMessagesController().p5(eb2Var.w0, eb2Var.F0, eb2Var.H0, eb2Var.I0);
                    TLRPC.Chat chat = eb2Var.x0;
                    chat.forum = eb2Var.F0;
                    chat.forum_tabs = eb2Var.H0;
                    chat.forum_sidebar = eb2Var.I0;
                    if (z || z2) {
                        eb2Var.v0(z);
                        return;
                    }
                    return;
                }
                return;
            case 2:
            default:
                ic2 ic2Var = (ic2) obj2;
                Runnable runnable = (Runnable) obj;
                if (j != 0) {
                    mc2 mc2Var = ic2Var.y.d;
                    if (mc2Var.s) {
                        mc2Var.w.set(0, mc2Var.getMessagesController().M0(Long.valueOf(j)));
                    } else {
                        mc2Var.F = j;
                        mc2Var.f = mc2Var.getMessagesController().M0(Long.valueOf(j));
                    }
                    runnable.run();
                    return;
                }
                return;
            case 3:
                mc2 mc2Var2 = (mc2) obj2;
                ki5 ki5Var = (ki5) obj;
                if (j != 0) {
                    mc2Var2.getMessagesController().q5(j, false);
                    mc2Var2.d0(mc2Var2.getMessagesController().M0(Long.valueOf(j)), ki5Var);
                    return;
                }
                return;
        }
    }

    public n92(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public n92(ContactsActivity contactsActivity, TLRPC.User user, String str) {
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
