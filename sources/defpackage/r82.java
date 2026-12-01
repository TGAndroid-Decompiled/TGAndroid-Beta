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
public final class r82 implements ck9, pi7, ed, bcc, l8, hr8, wr2, OnFailureListener, e5a, NativeLifecycleLock.NativeRunnable, NativeLifecycleLock.NativeCallable, fb9, gb6, fb6, n94, gb9 {
    public final byte a;
    public final Object b;
    public final Object c;

    public r82(tj tjVar, Object obj, long j) {
        this.a = (byte) 21;
        this.b = tjVar;
        this.c = obj;
    }

    @Override
    public final void H(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final Object X(dn2 dn2Var) {
        String str = (String) this.b;
        ir2 ir2Var = (ir2) this.c;
        try {
            Trace.beginSection(str);
            return ir2Var.f.X(dn2Var);
        } finally {
            Trace.endSection();
        }
    }

    @Override
    public final void a(zo4 zo4Var) {
        byte b = this.a;
        Object obj = this.c;
        SpannableString spannableString = (SpannableString) this.b;
        switch (b) {
            case 7:
                gl.d3(new co1(spannableString, zo4Var, (yf2) obj, (byte) 24));
                return;
            default:
                gl.d3(new co1(spannableString, zo4Var, (cq2) obj, (byte) 25));
                return;
        }
    }

    @Override
    public final hx5 b(tk9 tk9Var) {
        vsb vsbVar = (vsb) this.c;
        w82 w82Var = (w82) ((t07) this.b).c;
        hx5 hx5Var = new hx5(w82Var, vsbVar, tk9Var, false, false, true);
        w82Var.T = hx5Var;
        return hx5Var;
    }

    @Override
    public final boolean c(int i, View view) {
        gm gmVar;
        tz3 tz3Var = (tz3) this.b;
        Context context = (Context) this.c;
        if (!(view instanceof mz3) || (gmVar = ((mz3) view).c) == null) {
            return false;
        }
        a8 a8Var = new a8(tz3Var.getContext(), true, true);
        a8Var.setItemHeight(48);
        a8Var.setPadding(gl.M(26.0f), 0, gl.M(26.0f), 0);
        a8Var.setText(ue6.M0(2131751724, null));
        a8Var.getTextView().setTextSize(1, 14.4f);
        a8Var.getTextView().setTypeface(gl.o());
        a8Var.setOnClickListener(new pf3(tz3Var, gmVar, (byte) 9));
        LinearLayout linearLayout = new LinearLayout(context);
        Drawable mutate = tz3Var.getContext().getDrawable(2131232583).mutate();
        xtb.x(linearLayout, mutate, zsb.G8, tz3Var.H0, PorterDuff.Mode.MULTIPLY);
        linearLayout.setBackground(mutate);
        linearLayout.addView(a8Var);
        m8 m8Var = new m8(linearLayout, -2, -2);
        tz3Var.w1 = m8Var;
        m8Var.setClippingEnabled(true);
        tz3Var.w1.g();
        tz3Var.w1.setInputMethodMode(2);
        tz3Var.w1.setSoftInputMode(0);
        tz3Var.w1.setOutsideTouchable(true);
        tz3Var.w1.setAnimationStyle(2131755191);
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        tz3Var.w1.showAtLocation(view, 51, (view.getMeasuredWidth() / 2) + (iArr[0] - gl.M(49.0f)), iArr[1] - gl.M(52.0f));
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
        ve2 ve2Var = (ve2) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        if (ve2Var.c != null) {
            ve2Var.h = actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
            ve2Var.a();
        }
    }

    @Override
    public final void e(Object obj, jm4 jm4Var) {
        ((uj) obj).k((y74) this.c, new t07(jm4Var, ((kb3) this.b).e));
    }

    @Override
    public final k94[] f(Uri uri, Map map) {
        k94 od3Var;
        pd3 pd3Var = (pd3) this.b;
        jq4 jq4Var = (jq4) this.c;
        if (pd3Var.c.i(jq4Var)) {
            od3Var = new mjb(pd3Var.c.v(jq4Var), null);
        } else {
            od3Var = new od3(jq4Var);
        }
        return new k94[]{od3Var};
    }

    @Override
    public final boolean f0(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((te2) this.b).e0(tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.c);
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 18:
                ((DataSettingsActivity) obj2).q0((Context) obj, view, i, f);
                return;
            default:
                ((yk3) obj2).N3((xk3) obj, view, i);
                return;
        }
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        tj tjVar = (tj) this.b;
        switch (b) {
            case 20:
                ((uj) obj).w(tjVar, (mw6) this.c);
                return;
            default:
                ((uj) obj).onRenderedFirstFrame(tjVar);
                return;
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        String str;
        mx4 jx4Var;
        String str2;
        z13 y13Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 13:
                t33 t33Var = (t33) obj2;
                CancellationSignal cancellationSignal = (CancellationSignal) obj;
                exc.getClass();
                if ((exc instanceof zn) && v33.b.contains(Integer.valueOf(((zn) exc).getStatusCode()))) {
                    str = "GET_INTERRUPTED";
                } else {
                    str = "GET_NO_CREDENTIALS";
                }
                String str3 = "During begin sign in, failure response from one tap: " + exc.getMessage();
                int hashCode = str.hashCode();
                if (hashCode != -1567968963) {
                    if (hashCode != -154594663) {
                        if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                            jx4Var = new pq7(str3);
                        }
                        jx4Var = new lx4(str3, (byte) 2);
                    } else {
                        if (str.equals("GET_INTERRUPTED")) {
                            jx4Var = new nx4(str3);
                        }
                        jx4Var = new lx4(str3, (byte) 2);
                    }
                } else {
                    if (str.equals("GET_CANCELED_TAG")) {
                        jx4Var = new jx4(str3);
                    }
                    jx4Var = new lx4(str3, (byte) 2);
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!j43.a(cancellationSignal)) {
                    t33Var.f().execute(new s33(t33Var, jx4Var, (byte) 0));
                    return;
                }
                return;
            default:
                a43 a43Var = (a43) obj2;
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj;
                exc.getClass();
                if ((exc instanceof zn) && v33.b.contains(Integer.valueOf(((zn) exc).getStatusCode()))) {
                    str2 = "CREATE_INTERRUPTED";
                } else {
                    str2 = "CREATE_UNKNOWN";
                }
                String str4 = "During create public key credential, fido registration failure: " + exc.getMessage();
                if (str2.equals("CREATE_CANCELED")) {
                    y13Var = new x13(str4);
                } else if (str2.equals("CREATE_INTERRUPTED")) {
                    y13Var = new b23(str4);
                } else {
                    y13Var = new y13(str4, (byte) 2);
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!j43.a(cancellationSignal2)) {
                    Executor executor = a43Var.g;
                    if (executor != null) {
                        executor.execute(new z33(a43Var, y13Var, (byte) 0));
                        return;
                    } else {
                        uu5.e("executor");
                        throw null;
                    }
                }
                return;
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                wa2 wa2Var = (wa2) obj2;
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                tL_channels_updateUsername.channel = fg7.i1((TLRPC.Chat) obj);
                tL_channels_updateUsername.username = "";
                wa2Var.getConnectionsManager().sendRequest(tL_channels_updateUsername, new ia2(wa2Var, (byte) 0), 64);
                return;
            case 10:
                fv2 fv2Var = (fv2) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList = new ArrayList();
                arrayList.add(user);
                fv2Var.getContactsController().i(arrayList, true);
                user.contact = false;
                fv2Var.finishFragment();
                return;
            case 11:
                ((ContactsActivity) obj2).j0((String) obj);
                return;
            case 12:
                ContactsActivity contactsActivity = (ContactsActivity) obj2;
                TLRPC.User user2 = (TLRPC.User) obj;
                pv2 pv2Var = contactsActivity.V;
                if (pv2Var != null) {
                    pv2Var.b(user2);
                    contactsActivity.V = null;
                    return;
                }
                return;
            case 23:
                ((gh3) obj2).n0((TLRPC.User) obj);
                return;
            case 24:
                nv6 mediaDataController = ((yk3) obj2).getMediaDataController();
                long j = ((TLRPC.User) obj).id;
                for (int i2 = 0; i2 < mediaDataController.m1.size(); i2++) {
                    if (((TLRPC.TL_topPeer) mediaDataController.m1.get(i2)).peer.user_id == j) {
                        mediaDataController.m1.remove(i2);
                        TLRPC.TL_contacts_resetTopPeerRating tL_contacts_resetTopPeerRating = new TLRPC.TL_contacts_resetTopPeerRating();
                        tL_contacts_resetTopPeerRating.category = new TLRPC.TL_topPeerCategoryBotsApp();
                        tL_contacts_resetTopPeerRating.peer = mediaDataController.getMessagesController().j1(j);
                        mediaDataController.getConnectionsManager().sendRequest(tL_contacts_resetTopPeerRating, new ag2((byte) 0));
                        mediaDataController.getMessagesStorage().a.c(new iu6(mediaDataController, j, 2));
                        mediaDataController.getNotificationCenter().k(85, new Object[0]);
                        return;
                    }
                }
                return;
            case 27:
                lf7 lf7Var = (lf7) obj;
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = lf7Var.a;
                yk3 yk3Var = ((pk3) obj2).b;
                yk3Var.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, null);
                yk3Var.getMessagesController().s4(lf7Var);
                ui7 messagesStorage = yk3Var.getMessagesStorage();
                messagesStorage.a.c(new dc7(messagesStorage, lf7Var, (byte) 20));
                return;
            default:
                ((ev3) obj2).a(((jt0) obj).getText().toString().trim());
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
                ha2 ha2Var = (ha2) obj2;
                ha2Var.getClass();
                ((hd) obj).dismiss();
                ha2Var.O0 = false;
                if (j != 0) {
                    ha2Var.w0 = j;
                    TLRPC.Chat M0 = ha2Var.getMessagesController().M0(Long.valueOf(j));
                    ha2Var.x0 = M0;
                    TLRPC.ChatFull chatFull = ha2Var.y0;
                    if (chatFull != null) {
                        chatFull.hidden_prehistory = true;
                    }
                    if (M0.forum_tabs != ha2Var.H0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (M0.forum_sidebar != ha2Var.I0) {
                        z2 = true;
                    }
                    ha2Var.getMessagesController().o5(ha2Var.w0, ha2Var.F0, ha2Var.H0, ha2Var.I0);
                    TLRPC.Chat chat = ha2Var.x0;
                    chat.forum = ha2Var.F0;
                    chat.forum_tabs = ha2Var.H0;
                    chat.forum_sidebar = ha2Var.I0;
                    if (z || z2) {
                        ha2Var.u0(z);
                        return;
                    }
                    return;
                }
                return;
            case 2:
            default:
                lb2 lb2Var = (lb2) obj2;
                Runnable runnable = (Runnable) obj;
                if (j != 0) {
                    pb2 pb2Var = lb2Var.y.d;
                    if (pb2Var.s) {
                        pb2Var.w.set(0, pb2Var.getMessagesController().M0(Long.valueOf(j)));
                    } else {
                        pb2Var.F = j;
                        pb2Var.f = pb2Var.getMessagesController().M0(Long.valueOf(j));
                    }
                    runnable.run();
                    return;
                }
                return;
            case 3:
                pb2 pb2Var2 = (pb2) obj2;
                xf5 xf5Var = (xf5) obj;
                if (j != 0) {
                    pb2Var2.getMessagesController().p5(j, false);
                    pb2Var2.c0(pb2Var2.getMessagesController().M0(Long.valueOf(j)), xf5Var);
                    return;
                }
                return;
        }
    }

    public r82(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public r82(ContactsActivity contactsActivity, TLRPC.User user, String str) {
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
