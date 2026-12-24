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
import org.telegram.tlgen.TLMethod_channels_updateUsername;
import org.telegram.tlgen.TLMethod_contacts_resetTopPeerRating;
import org.telegram.tlgen.TLMethod_messages_updateDialogFilter;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.DataChannel;
import org.webrtc.NativeLifecycleLock;
public final class g92 implements eq9, ym7, vd, bkc, n8, jx8, ct2, OnFailureListener, jba, NativeLifecycleLock.NativeRunnable, NativeLifecycleLock.NativeCallable, qh9, hf6, gf6, cb4, rh9 {
    public final byte a;
    public final Object b;
    public final Object c;

    public g92(ok okVar, Object obj, long j) {
        this.a = (byte) 21;
        this.b = okVar;
        this.c = obj;
    }

    @Override
    public final Object K(ko2 ko2Var) {
        String str = (String) this.b;
        os2 os2Var = (os2) this.c;
        try {
            Trace.beginSection(str);
            return os2Var.f.K(ko2Var);
        } finally {
            Trace.endSection();
        }
    }

    @Override
    public final void a(xq4 xq4Var) {
        byte b = this.a;
        Object obj = this.c;
        SpannableString spannableString = (SpannableString) this.b;
        switch (b) {
            case 7:
                bm.g3(new op1(spannableString, xq4Var, (ch2) obj, (byte) 23));
                return;
            default:
                bm.g3(new op1(spannableString, xq4Var, (ir2) obj, (byte) 24));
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
    public final void c(Object obj, go4 go4Var) {
        ((pk) obj).k((o94) this.c, new a57(go4Var, ((uc3) this.b).e));
    }

    @Override
    public final Object call() {
        Boolean lambda$send$7;
        lambda$send$7 = ((DataChannel) this.b).lambda$send$7((DataChannel.Buffer) this.c);
        return lambda$send$7;
    }

    @Override
    public final g16 d(wq9 wq9Var) {
        k0c k0cVar = (k0c) this.c;
        l92 l92Var = (l92) ((vj2) this.b).c;
        g16 g16Var = new g16(l92Var, k0cVar, wq9Var, false, false, true);
        l92Var.T = g16Var;
        return g16Var;
    }

    @Override
    public final boolean e(int i, View view) {
        bn bnVar;
        l14 l14Var = (l14) this.b;
        Context context = (Context) this.c;
        if (!(view instanceof e14) || (bnVar = ((e14) view).a) == null) {
            return false;
        }
        c8 c8Var = new c8(l14Var.getContext(), true, true);
        c8Var.setItemHeight(48);
        c8Var.setPadding(bm.M(26.0f), 0, bm.M(26.0f), 0);
        c8Var.setText(wi6.M0(2131751723, null));
        c8Var.getTextView().setTextSize(1, 14.4f);
        c8Var.getTextView().setTypeface(bm.o());
        c8Var.setOnClickListener(new bh3(l14Var, bnVar, (byte) 9));
        LinearLayout linearLayout = new LinearLayout(context);
        Drawable mutate = l14Var.getContext().getDrawable(2131232594).mutate();
        r1c.x(linearLayout, mutate, p0c.A8, l14Var.H0, PorterDuff.Mode.MULTIPLY);
        linearLayout.setBackground(mutate);
        linearLayout.addView(c8Var);
        o8 o8Var = new o8(linearLayout, -2, -2);
        l14Var.w1 = o8Var;
        o8Var.setClippingEnabled(true);
        l14Var.w1.g();
        l14Var.w1.setInputMethodMode(2);
        l14Var.w1.setSoftInputMode(0);
        l14Var.w1.setOutsideTouchable(true);
        l14Var.w1.setAnimationStyle(2131755191);
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        l14Var.w1.showAtLocation(view, 51, (view.getMeasuredWidth() / 2) + (iArr[0] - bm.M(49.0f)), iArr[1] - bm.M(52.0f));
        try {
            view.performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        return true;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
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
    public final za4[] g(Uri uri, Map map) {
        za4 af3Var;
        bf3 bf3Var = (bf3) this.b;
        is4 is4Var = (is4) this.c;
        if (bf3Var.c.g(is4Var)) {
            af3Var = new arb(bf3Var.c.n(is4Var), null);
        } else {
            af3Var = new af3(is4Var);
        }
        return new za4[]{af3Var};
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((xf2) this.b).f0(tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.c);
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        ok okVar = (ok) this.b;
        switch (b) {
            case 20:
                ((pk) obj).w(okVar, (t07) this.c);
                return;
            default:
                ((pk) obj).onRenderedFirstFrame(okVar);
                return;
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        String str;
        vz4 sz4Var;
        String str2;
        l33 k33Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 13:
                e53 e53Var = (e53) obj2;
                CancellationSignal cancellationSignal = (CancellationSignal) obj;
                exc.getClass();
                if ((exc instanceof bp) && g53.b.contains(Integer.valueOf(((bp) exc).getStatusCode()))) {
                    str = "GET_INTERRUPTED";
                } else {
                    str = "GET_NO_CREDENTIALS";
                }
                String str3 = "During begin sign in, failure response from one tap: " + exc.getMessage();
                int hashCode = str.hashCode();
                if (hashCode != -1567968963) {
                    if (hashCode != -154594663) {
                        if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                            sz4Var = new bw7(str3);
                        }
                        sz4Var = new uz4(str3, (byte) 2);
                    } else {
                        if (str.equals("GET_INTERRUPTED")) {
                            sz4Var = new wz4(str3);
                        }
                        sz4Var = new uz4(str3, (byte) 2);
                    }
                } else {
                    if (str.equals("GET_CANCELED_TAG")) {
                        sz4Var = new sz4(str3);
                    }
                    sz4Var = new uz4(str3, (byte) 2);
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!t53.a(cancellationSignal)) {
                    e53Var.f().execute(new d53(e53Var, sz4Var, (byte) 0));
                    return;
                }
                return;
            default:
                l53 l53Var = (l53) obj2;
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj;
                exc.getClass();
                if ((exc instanceof bp) && g53.b.contains(Integer.valueOf(((bp) exc).getStatusCode()))) {
                    str2 = "CREATE_INTERRUPTED";
                } else {
                    str2 = "CREATE_UNKNOWN";
                }
                String str4 = "During create public key credential, fido registration failure: " + exc.getMessage();
                if (str2.equals("CREATE_CANCELED")) {
                    k33Var = new j33(str4);
                } else if (str2.equals("CREATE_INTERRUPTED")) {
                    k33Var = new n33(str4);
                } else {
                    k33Var = new k33(str4, (byte) 2);
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!t53.a(cancellationSignal2)) {
                    Executor executor = l53Var.g;
                    if (executor != null) {
                        executor.execute(new k53(l53Var, k33Var, (byte) 0));
                        return;
                    } else {
                        ry5.e("executor");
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
                eb2 eb2Var = (eb2) obj2;
                eb2Var.getClass();
                ((de) obj).dismiss();
                eb2Var.P0 = false;
                if (j != 0) {
                    eb2Var.x0 = j;
                    TLRPC.Chat M0 = eb2Var.getMessagesController().M0(Long.valueOf(j));
                    eb2Var.y0 = M0;
                    TLRPC.ChatFull chatFull = eb2Var.z0;
                    if (chatFull != null) {
                        chatFull.hidden_prehistory = true;
                    }
                    if (M0.forum_tabs != eb2Var.I0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (M0.forum_sidebar != eb2Var.J0) {
                        z2 = true;
                    }
                    eb2Var.getMessagesController().r5(eb2Var.x0, eb2Var.G0, eb2Var.I0, eb2Var.J0);
                    TLRPC.Chat chat = eb2Var.y0;
                    chat.forum = eb2Var.G0;
                    chat.forum_tabs = eb2Var.I0;
                    chat.forum_sidebar = eb2Var.J0;
                    if (z || z2) {
                        eb2Var.w0(z);
                        return;
                    }
                    return;
                }
                return;
            case 2:
            default:
                kc2 kc2Var = (kc2) obj2;
                Runnable runnable = (Runnable) obj;
                if (j != 0) {
                    oc2 oc2Var = kc2Var.y.d;
                    if (oc2Var.s) {
                        oc2Var.w.set(0, oc2Var.getMessagesController().M0(Long.valueOf(j)));
                    } else {
                        oc2Var.F = j;
                        oc2Var.f = oc2Var.getMessagesController().M0(Long.valueOf(j));
                    }
                    runnable.run();
                    return;
                }
                return;
            case 3:
                oc2 oc2Var2 = (oc2) obj2;
                uj5 uj5Var = (uj5) obj;
                if (j != 0) {
                    oc2Var2.getMessagesController().s5(j, false);
                    oc2Var2.d0(oc2Var2.getMessagesController().M0(Long.valueOf(j)), uj5Var);
                    return;
                }
                return;
        }
    }

    @Override
    public final void s(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                tb2 tb2Var = (tb2) obj2;
                TLMethod_channels_updateUsername tLMethod_channels_updateUsername = new TLMethod_channels_updateUsername();
                tLMethod_channels_updateUsername.channel = pk7.i1((TLRPC.Chat) obj);
                tLMethod_channels_updateUsername.username = "";
                tb2Var.getConnectionsManager().sendRequest(tLMethod_channels_updateUsername, new fb2(tb2Var, (byte) 0), 64);
                return;
            case 10:
                qw2 qw2Var = (qw2) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList = new ArrayList();
                arrayList.add(user);
                qw2Var.getContactsController().i(arrayList, true);
                user.contact = false;
                qw2Var.finishFragment();
                return;
            case 11:
                ((ContactsActivity) obj2).j0((String) obj);
                return;
            case 12:
                ContactsActivity contactsActivity = (ContactsActivity) obj2;
                TLRPC.User user2 = (TLRPC.User) obj;
                ax2 ax2Var = contactsActivity.V;
                if (ax2Var != null) {
                    ax2Var.b(user2);
                    contactsActivity.V = null;
                    return;
                }
                return;
            case 23:
                ((vi3) obj2).p0((TLRPC.User) obj);
                return;
            case 24:
                uz6 mediaDataController = ((om3) obj2).getMediaDataController();
                long j = ((TLRPC.User) obj).id;
                for (int i2 = 0; i2 < mediaDataController.m1.size(); i2++) {
                    if (((TLRPC.TL_topPeer) mediaDataController.m1.get(i2)).peer.user_id == j) {
                        mediaDataController.m1.remove(i2);
                        TLMethod_contacts_resetTopPeerRating tLMethod_contacts_resetTopPeerRating = new TLMethod_contacts_resetTopPeerRating();
                        tLMethod_contacts_resetTopPeerRating.category = new TLRPC.TL_topPeerCategoryBotsApp();
                        tLMethod_contacts_resetTopPeerRating.peer = mediaDataController.getMessagesController().l1(j);
                        mediaDataController.getConnectionsManager().sendRequest(tLMethod_contacts_resetTopPeerRating, new eh2((byte) 0));
                        mediaDataController.getMessagesStorage().a.b(new ny6(mediaDataController, j, 2));
                        mediaDataController.getNotificationCenter().k(87, new Object[0]);
                        return;
                    }
                }
                return;
            case 27:
                vj7 vj7Var = (vj7) obj;
                TLMethod_messages_updateDialogFilter tLMethod_messages_updateDialogFilter = new TLMethod_messages_updateDialogFilter();
                tLMethod_messages_updateDialogFilter.id = vj7Var.a;
                om3 om3Var = ((em3) obj2).b;
                om3Var.getConnectionsManager().sendRequest(tLMethod_messages_updateDialogFilter, null);
                om3Var.getMessagesController().v4(vj7Var);
                en7 messagesStorage = om3Var.getMessagesStorage();
                messagesStorage.a.b(new uf7(messagesStorage, vj7Var, (byte) 29));
                return;
            default:
                ((yw3) obj2).a(((cu0) obj).getText().toString().trim());
                return;
        }
    }

    @Override
    public final boolean v(View view) {
        byte b = this.a;
        return false;
    }

    public g92(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public g92(ContactsActivity contactsActivity, TLRPC.User user, String str) {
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
