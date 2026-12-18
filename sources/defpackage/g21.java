package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.Editable;
import android.util.Log;
import android.util.Pair;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.car.app.CarAppPermissionActivity;
import androidx.car.app.IOnRequestPermissionsListener;
import androidx.car.app.IStartCarApp;
import androidx.car.app.notification.CarAppNotificationBroadcastReceiver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.RequestDelegateTimestamp;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.ProfileActivity;
public final class g21 implements RequestDelegateTimestamp, uvc, wd, vo3, cq9, u9, qd0, rm9, qo7, ck, ya6, em9, oj9, jr7, ResultCallback, dv5, ln8, uy5, k42 {
    public final byte a;
    public final Object b;
    public final Object c;

    public g21(vh1 vh1Var, bf2 bf2Var, TLRPC.User user) {
        this.a = (byte) 7;
        this.b = vh1Var;
        this.c = user;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        ug7 threadMessage;
        yla ylaVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 12:
                zw1 zw1Var = (zw1) obj2;
                zw1Var.getSendMessagesHelper().q0(loa.b((String) obj, zw1Var.o6, zw1Var.I5, zw1Var.p4, null, false, null, null, null, z, i, 0, null, false));
                zw1Var.d0.setFieldText("");
                zw1Var.H7(false);
                return;
            case 15:
                zw1 zw1Var2 = (zw1) obj2;
                zw1Var2.M6();
                noa.X(zw1Var2.getAccountInstance(), (Uri) obj, zw1Var2.o6, zw1Var2.I5, zw1Var2.p4, null, zw1Var2.K5, z, i, zw1Var2.d7());
                return;
            case 18:
                jw1 jw1Var = (jw1) obj2;
                ug7 ug7Var = (ug7) obj;
                if (z) {
                    jw1Var.a.getMessagesController().t(ug7Var.k.id, i, gl3.n(ug7Var.k.peer_id), null, false);
                    return;
                }
                return;
            case 21:
                String str = (String) obj;
                ChatActivityEnterView chatActivityEnterView = ((xz1) obj2).a;
                long j = chatActivityEnterView.I3;
                ug7 ug7Var2 = chatActivityEnterView.L3;
                threadMessage = chatActivityEnterView.getThreadMessage();
                loa b2 = loa.b(str, j, ug7Var2, threadMessage, null, false, null, null, null, z, i, i2, null, false);
                zw1 zw1Var3 = chatActivityEnterView.H3;
                if (zw1Var3 != null) {
                    ylaVar = zw1Var3.d7();
                } else {
                    ylaVar = null;
                }
                b2.K = ylaVar;
                b2.Q = chatActivityEnterView.y8;
                noa.B(chatActivityEnterView.U).q0(b2);
                chatActivityEnterView.setFieldText("");
                chatActivityEnterView.q0.c();
                gz1 gz1Var = chatActivityEnterView.N0;
                chatActivityEnterView.y8 = 0L;
                gz1Var.setEffect(0L);
                return;
            case 23:
                ((b12) obj2).M((kn4) obj, z, i, i2);
                return;
            default:
                y92 y92Var = (y92) obj2;
                View view = (View) obj;
                if (z) {
                    y92Var.n0 = i;
                    y92Var.m0 = 0;
                    if (view instanceof b3c) {
                        y92Var.i0((b3c) view, true);
                        return;
                    } else {
                        y92Var.N.g(y92Var.X0);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, mb5 mb5Var) {
        Location location;
        k72 k72Var = (k72) this.b;
        f6c f6cVar = (f6c) this.c;
        ImageView imageView = k72Var.M;
        Property property = View.TRANSLATION_Y;
        ImageView imageView2 = k72Var.m0;
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            k72Var.r0();
        }
        if (motionEvent.getAction() == 0) {
            AnimatorSet animatorSet = k72Var.v0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            k72Var.v0 = animatorSet2;
            animatorSet2.setDuration(200L);
            k72Var.v0.playTogether(ObjectAnimator.ofFloat(imageView2, property, k72Var.E0 - cm.M(10.0f)));
            k72Var.v0.start();
        } else if (motionEvent.getAction() == 1) {
            AnimatorSet animatorSet3 = k72Var.v0;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            k72Var.e0 = 0.0f;
            AnimatorSet animatorSet4 = new AnimatorSet();
            k72Var.v0 = animatorSet4;
            animatorSet4.setDuration(200L);
            k72Var.v0.playTogether(ObjectAnimator.ofFloat(imageView2, property, k72Var.E0));
            k72Var.v0.start();
        }
        if (motionEvent.getAction() == 2) {
            if (!k72Var.G0) {
                int i = j6c.dj;
                m7c.s(imageView, i, f6cVar, PorterDuff.Mode.MULTIPLY);
                imageView.setTag(Integer.valueOf(i));
                k72Var.G0 = true;
            }
            jb5 jb5Var = k72Var.b0;
            if (jb5Var != null && (location = k72Var.D0) != null) {
                location.setLatitude(((ev5) jb5Var.d().b).a);
                k72Var.D0.setLongitude(((ev5) k72Var.b0.d().b).b);
            }
            k72Var.i0.L(k72Var.D0);
        }
        return mb5Var.a(motionEvent).booleanValue();
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        ((zw1) this.b).T8((Context) this.c, tL_error);
        return false;
    }

    @Override
    public final void c(mn8 mn8Var) {
        int i;
        TLRPC.Chat chat;
        q82 q82Var = (q82) this.b;
        mn8 mn8Var2 = (mn8) this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = q82Var.y;
        boolean z = chatAttachAlertPhotoLayout.K0;
        d42 d42Var = chatAttachAlertPhotoLayout.d;
        if (z) {
            byte b = d42Var.c2;
            e eVar = d42Var.n1;
            if (b == 0 && !d42Var.L0) {
                int intValue = ((Integer) mn8Var.getTag()).intValue();
                p07 photoEntry = mn8Var.getPhotoEntry();
                if (!chatAttachAlertPhotoLayout.n0(photoEntry)) {
                    HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                    boolean z2 = true;
                    if (hashMap.size() + 1 > chatAttachAlertPhotoLayout.E0()) {
                        new d51(d42Var.B2, chatAttachAlertPhotoLayout.c).t(cm.V2(on6.G(eVar.getMessagesController().q4.t0.f(), "BusinessRepliesToastLimit", new Object[0])), null).j();
                        return;
                    }
                    boolean containsKey = hashMap.containsKey(Integer.valueOf(photoEntry.C));
                    boolean z3 = !containsKey;
                    int i2 = 2;
                    if (!containsKey && d42Var.Z2 >= 0 && hashMap.size() >= d42Var.Z2) {
                        if (d42Var.a3 && (eVar instanceof zw1) && (chat = ((zw1) eVar).e) != null && !dg2.N(chat) && chat.slowmode_enabled && chatAttachAlertPhotoLayout.d0 != 2) {
                            ek.L(chatAttachAlertPhotoLayout.getContext(), on6.M0(2131744908, null), on6.M0(2131744901, null), null, null, chatAttachAlertPhotoLayout.c).o();
                            if (chatAttachAlertPhotoLayout.d0 == 1) {
                                chatAttachAlertPhotoLayout.d0 = (byte) 2;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (!containsKey) {
                        i = ChatAttachAlertPhotoLayout.W1.size();
                    } else {
                        i = -1;
                    }
                    if ((eVar instanceof zw1) && d42Var.a3) {
                        mn8Var.e(i, z3, true);
                    } else {
                        mn8Var.e(-1, z3, true);
                    }
                    chatAttachAlertPhotoLayout.e0(photoEntry, intValue);
                    q82 q82Var2 = chatAttachAlertPhotoLayout.P;
                    if (q82Var == q82Var2) {
                        q82 q82Var3 = chatAttachAlertPhotoLayout.V;
                        if (q82Var3.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
                            intValue++;
                        }
                        if (q82Var3.f && intValue >= chatAttachAlertPhotoLayout.a1) {
                            intValue++;
                        }
                        q82Var3.g(intValue);
                    } else {
                        q82Var2.g(intValue);
                    }
                    if (!containsKey) {
                        i2 = 1;
                    }
                    d42Var.m1(i2);
                    mn8Var2.setHasSpoiler(photoEntry.M);
                    mn8Var2.setHighQuality(photoEntry.c());
                    long j = photoEntry.N;
                    if (hashMap.size() <= 1) {
                        z2 = false;
                    }
                    mn8Var2.j(j, z2);
                }
            }
        }
    }

    @Override
    public final void mo24call() {
        int i = CarAppNotificationBroadcastReceiver.a;
        ((IStartCarApp) this.b).startCarApp((Intent) this.c);
    }

    @Override
    public final boolean d(int i, View view) {
        return ((ti1) this.b).Q0((Context) this.c, view, i);
    }

    @Override
    public final void e() {
        ((b95) this.c).g();
        ((zw1) this.b).T7();
    }

    @Override
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        yvc yvcVar = (yvc) this.b;
        f61 f61Var = (f61) this.c;
        if (!arrayList.isEmpty()) {
            yvcVar.a(new vw8((ug7) arrayList.get(0)));
        }
        f61Var.V(true);
    }

    @Override
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        g61 g61Var = (g61) this.b;
        g61Var.x = false;
        cm.r(g61Var.e);
        b61 b61Var = g61Var.n;
        g61Var.y = document;
        b61Var.setSticker(document);
        ((b3c) ((View) this.c)).setValueSticker(document);
        g61Var.n0(true);
    }

    @Override
    public final void h(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        ug7 ug7Var = (ug7) this.c;
        zw1 zw1Var = ((or1) this.b).p;
        Bundle bundle = new Bundle();
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("report_reaction_message_id", ug7Var.f1());
        bundle.putLong("report_reaction_from_dialog_id", zw1Var.o6);
        zw1Var.presentFragment(new ProfileActivity(bundle, null));
        zw1Var.S5(true);
    }

    @Override
    public final void i(yd0 yd0Var) {
        vh1 vh1Var = (vh1) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        int ordinal = yd0Var.ordinal();
        if (ordinal != 0) {
            if (ordinal == 3) {
                zh1 zh1Var = vh1Var.a;
                if (user != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    e eVar = zh1Var.n;
                    if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                        eVar.presentFragment(new zw1(bundle));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        vh1Var.a(user);
    }

    @Override
    public final void j(Exception exc) {
        AtomicReference atomicReference = (AtomicReference) this.c;
        pj4.d("mlkit: failed to detect language in message");
        ((AtomicBoolean) this.b).set(false);
        if (atomicReference.get() != null) {
            ((Runnable) atomicReference.get()).run();
            atomicReference.set(null);
        }
    }

    @Override
    public final void m(boolean z) {
        long j = ((TLRPC.User) this.c).id;
        zw1 zw1Var = ((qs1) this.b).b;
        long j2 = zw1Var.v4;
        if (j != j2) {
            return;
        }
        zw1Var.La(j2, false);
    }

    @Override
    public final void onComplete(Object obj) {
        xw1 xw1Var = (xw1) this.b;
        rt7 rt7Var = (rt7) this.c;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = (Bitmap) pair.second;
            a54 a54Var = xw1Var.f;
            if (a54Var != null && longValue == a54Var.h(xw1Var.j ? 1 : 0) && bitmap != null) {
                rt7Var.I = bitmap;
                rt7Var.i();
            }
        }
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                ((n61) obj2).m0((TL_account.TL_businessChatLink) obj);
                return;
            case 6:
                l21.q(((ci1) obj2).getParentActivity(), (String) obj, true);
                return;
            case 9:
                ((ti1) obj2).O0((TL_payments.connectedBotStarRef) obj);
                return;
            default:
                ((mk1) obj2).l0((TLRPC.Chat) obj);
                return;
        }
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error, long j) {
        n11 n11Var;
        n11 n11Var2;
        int i;
        h21 h21Var = (h21) this.b;
        o11 o11Var = (o11) this.c;
        if (tLObject instanceof TLRPC.TL_upload_file) {
            TLRPC.TL_upload_file tL_upload_file = (TLRPC.TL_upload_file) tLObject;
            NativeByteBuffer nativeByteBuffer = tL_upload_file.bytes;
            if (nativeByteBuffer != null) {
                i = nativeByteBuffer.limit();
            } else {
                i = 0;
            }
            byte[] bArr = new byte[i];
            if (i > 0) {
                tL_upload_file.bytes.position(0);
                tL_upload_file.bytes.readBytes(bArr, false);
            }
            n11Var2 = new n11(j, bArr, 0, i);
        } else {
            if (tLObject instanceof TLRPC.TL_upload_fileCdnRedirect) {
                n11Var = new n11(j, null, 1, 0);
            } else {
                String str = (tL_error == null || (str = tL_error.text) == null) ? "" : "";
                if (!str.startsWith("FLOOD_WAIT") && !"TIME_TOO_BIG".equals(str)) {
                    if ("GROUPCALL_JOIN_MISSING".equals(str)) {
                        n11Var2 = new n11(0L, null, 3, 0);
                    } else {
                        n11Var = new n11(j, null, 2, 0);
                    }
                } else {
                    n11Var = new n11(j, null, 1, 0);
                }
            }
            n11Var2 = n11Var;
        }
        h21Var.e.execute(new n40(o11Var, n11Var2, (byte) 29));
    }

    @Override
    public final void s(Object obj) {
        CarAppPermissionActivity carAppPermissionActivity = (CarAppPermissionActivity) this.b;
        IOnRequestPermissionsListener iOnRequestPermissionsListener = (IOnRequestPermissionsListener) this.c;
        int i = CarAppPermissionActivity.N;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            Boolean bool = (Boolean) entry.getValue();
            if (bool != null && bool.booleanValue()) {
                arrayList.add((String) entry.getKey());
            } else {
                arrayList2.add((String) entry.getKey());
            }
        }
        try {
            iOnRequestPermissionsListener.onRequestPermissionsResult((String[]) arrayList.toArray(new String[0]), (String[]) arrayList2.toArray(new String[0]));
        } catch (RemoteException e) {
            Log.e("CarApp", "CarAppService dead when accepting/rejecting permissions", e);
        }
        carAppPermissionActivity.finish();
    }

    @Override
    public final boolean t(bp3 bp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, lic licVar) {
        g81 g81Var = (g81) this.b;
        ArrayList arrayList2 = g81Var.c;
        ((bp3) this.c).finishFragment();
        x71 x71Var = null;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            boolean z3 = true;
            if (i4 >= arrayList.size()) {
                break;
            }
            int i5 = 0;
            while (true) {
                if (i5 < g81Var.d.size()) {
                    if (((x71) g81Var.d.get(i5)).a == ((rr7) arrayList.get(i4)).a) {
                        x71Var = (x71) g81Var.d.get(i5);
                        break;
                    }
                    i5++;
                } else {
                    z3 = false;
                    break;
                }
            }
            if (!z3) {
                int i6 = 2;
                if (g81Var.getMessagesController().n4.c(g81Var.e) == 2) {
                    i6 = 3;
                }
                ArrayList arrayList3 = g81Var.d;
                x71 x71Var2 = new x71(((rr7) arrayList.get(i4)).a, i6);
                arrayList3.add(x71Var2);
                x71Var = x71Var2;
            }
            i4++;
        }
        g81Var.getMessagesController().n4.h(g81Var.e, g81Var.d);
        g81Var.g0();
        if (x71Var != null) {
            int i7 = 0;
            while (true) {
                if (i7 < arrayList2.size()) {
                    if (((f81) arrayList2.get(i7)).c != null && ((f81) arrayList2.get(i7)).c.a == x71Var.a) {
                        i3 = i7;
                        break;
                    }
                    i7++;
                } else {
                    break;
                }
            }
            g81Var.b.B0(i3);
            cm.g3(new m21(g81Var, x71Var, (byte) 5), 150L);
        }
        return true;
    }

    @Override
    public final void u(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        v82 v82Var = (v82) this.b;
        p07 p07Var = (p07) this.c;
        if (z && !z2 && p07Var.M && v82Var.d.m() == null) {
            if (v82Var.d.m() != null && !v82Var.d.m().isRecycled()) {
                v82Var.d.m().recycle();
                v82Var.d.f0(null);
            }
            v82Var.d.e0(Utilities.D(imageReceiver.m(), false));
        }
    }

    @Override
    public final boolean v(bp3 bp3Var) {
        return false;
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public g21(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void l(ImageReceiver imageReceiver) {
    }

    @Override
    public final void onError(Throwable th) {
    }

    @Override
    public final void E(int i, Drawable drawable) {
    }
}
