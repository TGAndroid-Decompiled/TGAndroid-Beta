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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.ProfileActivity;
public final class a31 implements RequestDelegateTimestamp, mhe, ve, tp3, or9, u9, oe0, eo9, wp7, bl, yb6, sn9, cl9, rs7, ResultCallback, bw5, to8, tz5, a52 {
    public final byte a;
    public final Object b;
    public final Object c;

    public a31(ni1 ni1Var, wf2 wf2Var, TLRPC.User user) {
        this.a = (byte) 7;
        this.b = ni1Var;
        this.c = user;
    }

    @Override
    public final void D(int i, int i2, boolean z) {
        vh7 threadMessage;
        hna hnaVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 12:
                rx1 rx1Var = (rx1) obj2;
                rx1Var.getSendMessagesHelper().q0(upa.b((String) obj, rx1Var.q6, rx1Var.K5, rx1Var.q4, null, false, null, null, null, z, i, 0, null, false));
                rx1Var.e0.setFieldText("");
                rx1Var.M7(false);
                return;
            case 15:
                rx1 rx1Var2 = (rx1) obj2;
                rx1Var2.O6();
                wpa.X(rx1Var2.getAccountInstance(), (Uri) obj, rx1Var2.q6, rx1Var2.K5, rx1Var2.q4, null, rx1Var2.M5, z, i, rx1Var2.h7());
                return;
            case 18:
                bx1 bx1Var = (bx1) obj2;
                vh7 vh7Var = (vh7) obj;
                if (z) {
                    bx1Var.a.getMessagesController().t(vh7Var.k.id, i, dm3.n(vh7Var.k.peer_id), null, false);
                    return;
                }
                return;
            case 21:
                String str = (String) obj;
                ChatActivityEnterView chatActivityEnterView = ((o02) obj2).a;
                long j = chatActivityEnterView.I3;
                vh7 vh7Var2 = chatActivityEnterView.L3;
                threadMessage = chatActivityEnterView.getThreadMessage();
                upa b2 = upa.b(str, j, vh7Var2, threadMessage, null, false, null, null, null, z, i, i2, null, false);
                rx1 rx1Var3 = chatActivityEnterView.H3;
                if (rx1Var3 != null) {
                    hnaVar = rx1Var3.h7();
                } else {
                    hnaVar = null;
                }
                b2.K = hnaVar;
                b2.Q = chatActivityEnterView.G8;
                wpa.B(chatActivityEnterView.U).q0(b2);
                chatActivityEnterView.setFieldText("");
                chatActivityEnterView.q0.c();
                xz1 xz1Var = chatActivityEnterView.N0;
                chatActivityEnterView.G8 = 0L;
                xz1Var.setEffect(0L);
                return;
            case 23:
                ((s12) obj2).M((hk3) obj, z, i, i2);
                return;
            default:
                oa2 oa2Var = (oa2) obj2;
                View view = (View) obj;
                if (z) {
                    oa2Var.n0 = i;
                    oa2Var.m0 = 0;
                    if (view instanceof hod) {
                        oa2Var.j0((hod) view, true);
                        return;
                    } else {
                        oa2Var.N.g(oa2Var.X0);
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
    public final boolean a(MotionEvent motionEvent, pc5 pc5Var) {
        Location location;
        a82 a82Var = (a82) this.b;
        krd krdVar = (krd) this.c;
        ImageView imageView = a82Var.M;
        Property property = View.TRANSLATION_Y;
        ImageView imageView2 = a82Var.m0;
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            a82Var.s0();
        }
        if (motionEvent.getAction() == 0) {
            AnimatorSet animatorSet = a82Var.v0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            a82Var.v0 = animatorSet2;
            animatorSet2.setDuration(200L);
            a82Var.v0.playTogether(ObjectAnimator.ofFloat(imageView2, property, a82Var.E0 - an.M(10.0f)));
            a82Var.v0.start();
        } else if (motionEvent.getAction() == 1) {
            AnimatorSet animatorSet3 = a82Var.v0;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            a82Var.e0 = 0.0f;
            AnimatorSet animatorSet4 = new AnimatorSet();
            a82Var.v0 = animatorSet4;
            animatorSet4.setDuration(200L);
            a82Var.v0.playTogether(ObjectAnimator.ofFloat(imageView2, property, a82Var.E0));
            a82Var.v0.start();
        }
        if (motionEvent.getAction() == 2) {
            if (!a82Var.G0) {
                int i = ord.dj;
                qsd.s(imageView, i, krdVar, PorterDuff.Mode.MULTIPLY);
                imageView.setTag(Integer.valueOf(i));
                a82Var.G0 = true;
            }
            mc5 mc5Var = a82Var.b0;
            if (mc5Var != null && (location = a82Var.D0) != null) {
                location.setLatitude(((cw5) mc5Var.d().b).a);
                a82Var.D0.setLongitude(((cw5) a82Var.b0.d().b).b);
            }
            a82Var.i0.L(a82Var.D0);
        }
        return pc5Var.a(motionEvent).booleanValue();
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        ((rx1) this.b).a9((Context) this.c, tL_error);
        return false;
    }

    @Override
    public final void c(uo8 uo8Var) {
        int i;
        TLRPC.Chat chat;
        g92 g92Var = (g92) this.b;
        uo8 uo8Var2 = (uo8) this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = g92Var.y;
        boolean z = chatAttachAlertPhotoLayout.K0;
        t42 t42Var = chatAttachAlertPhotoLayout.d;
        if (z) {
            byte b = t42Var.c2;
            e eVar = t42Var.n1;
            if (b == 0 && !t42Var.L0) {
                int intValue = ((Integer) uo8Var.getTag()).intValue();
                t17 photoEntry = uo8Var.getPhotoEntry();
                if (!chatAttachAlertPhotoLayout.o0(photoEntry)) {
                    HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                    boolean z2 = true;
                    if (hashMap.size() + 1 > chatAttachAlertPhotoLayout.E0()) {
                        new x51(t42Var.B2, chatAttachAlertPhotoLayout.c).t(an.X2(qo6.G(eVar.getMessagesController().r4.z0.f(), "BusinessRepliesToastLimit", new Object[0])), null).j();
                        return;
                    }
                    boolean containsKey = hashMap.containsKey(Integer.valueOf(photoEntry.C));
                    boolean z3 = !containsKey;
                    int i2 = 2;
                    if (!containsKey && t42Var.Z2 >= 0 && hashMap.size() >= t42Var.Z2) {
                        if (t42Var.a3 && (eVar instanceof rx1) && (chat = ((rx1) eVar).e) != null && !yg2.N(chat) && chat.slowmode_enabled && chatAttachAlertPhotoLayout.d0 != 2) {
                            dl.L(chatAttachAlertPhotoLayout.getContext(), qo6.M0(2131744837, null), qo6.M0(2131744830, null), null, null, chatAttachAlertPhotoLayout.c).o();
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
                    if ((eVar instanceof rx1) && t42Var.a3) {
                        uo8Var.e(i, z3, true);
                    } else {
                        uo8Var.e(-1, z3, true);
                    }
                    chatAttachAlertPhotoLayout.f0(photoEntry, intValue);
                    g92 g92Var2 = chatAttachAlertPhotoLayout.P;
                    if (g92Var == g92Var2) {
                        g92 g92Var3 = chatAttachAlertPhotoLayout.V;
                        if (g92Var3.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
                            intValue++;
                        }
                        if (g92Var3.f && intValue >= chatAttachAlertPhotoLayout.a1) {
                            intValue++;
                        }
                        g92Var3.g(intValue);
                    } else {
                        g92Var2.g(intValue);
                    }
                    if (!containsKey) {
                        i2 = 1;
                    }
                    t42Var.m1(i2);
                    uo8Var2.setHasSpoiler(photoEntry.M);
                    uo8Var2.setHighQuality(photoEntry.c());
                    long j = photoEntry.N;
                    if (hashMap.size() <= 1) {
                        z2 = false;
                    }
                    uo8Var2.j(j, z2);
                }
            }
        }
    }

    @Override
    public final void mo10call() {
        int i = CarAppNotificationBroadcastReceiver.a;
        ((IStartCarApp) this.b).startCarApp((Intent) this.c);
    }

    @Override
    public final void d(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        qhe qheVar = (qhe) this.b;
        z61 z61Var = (z61) this.c;
        if (!arrayList.isEmpty()) {
            qheVar.a(new dy8((vh7) arrayList.get(0)));
        }
        z61Var.V(true);
    }

    @Override
    public final boolean e(int i, View view) {
        return ((lj1) this.b).Q0((Context) this.c, view, i);
    }

    @Override
    public final void f() {
        ((ea5) this.c).g();
        ((rx1) this.b).Y7();
    }

    @Override
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        a71 a71Var = (a71) this.b;
        a71Var.x = false;
        an.r(a71Var.e);
        v61 v61Var = a71Var.n;
        a71Var.y = document;
        v61Var.setSticker(document);
        ((hod) ((View) this.c)).setValueSticker(document);
        a71Var.o0(true);
    }

    @Override
    public final void h(we0 we0Var) {
        ni1 ni1Var = (ni1) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        int ordinal = we0Var.ordinal();
        if (ordinal != 0) {
            if (ordinal == 3) {
                ri1 ri1Var = ni1Var.a;
                if (user != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    e eVar = ri1Var.n;
                    if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                        eVar.presentFragment(new rx1(bundle));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        ni1Var.a(user);
    }

    @Override
    public final void i(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        vh7 vh7Var = (vh7) this.c;
        rx1 rx1Var = ((is1) this.b).p;
        Bundle bundle = new Bundle();
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("report_reaction_message_id", vh7Var.i1());
        bundle.putLong("report_reaction_from_dialog_id", rx1Var.q6);
        rx1Var.presentFragment(new ProfileActivity(bundle, null));
        rx1Var.T5(true);
    }

    @Override
    public final void j(Object obj) {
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
    public final void n(Exception exc) {
        AtomicReference atomicReference = (AtomicReference) this.c;
        mk4.d("mlkit: failed to detect language in message");
        ((AtomicBoolean) this.b).set(false);
        if (atomicReference.get() != null) {
            ((Runnable) atomicReference.get()).run();
            atomicReference.set(null);
        }
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                ((h71) obj2).n0((TL_account.TL_businessChatLink) obj);
                return;
            case 6:
                g31.q(((ui1) obj2).getParentActivity(), (String) obj, true);
                return;
            case 9:
                ((lj1) obj2).O0((j2c) obj);
                return;
            default:
                ((fl1) obj2).m0((TLRPC.Chat) obj);
                return;
        }
    }

    @Override
    public final void onComplete(Object obj) {
        px1 px1Var = (px1) this.b;
        zu7 zu7Var = (zu7) this.c;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = (Bitmap) pair.second;
            b64 b64Var = px1Var.f;
            if (b64Var != null && longValue == b64Var.i(px1Var.j ? 1 : 0) && bitmap != null) {
                zu7Var.I = bitmap;
                zu7Var.i();
            }
        }
    }

    @Override
    public final void p(boolean z) {
        long j = ((TLRPC.User) this.c).id;
        rx1 rx1Var = ((it1) this.b).b;
        long j2 = rx1Var.w4;
        if (j != j2) {
            return;
        }
        rx1Var.Sa(j2, false);
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error, long j) {
        h21 h21Var;
        h21 h21Var2;
        int i;
        c31 c31Var = (c31) this.b;
        i21 i21Var = (i21) this.c;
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
            h21Var2 = new h21(j, bArr, 0, i);
        } else {
            if (tLObject instanceof TLRPC.TL_upload_fileCdnRedirect) {
                h21Var = new h21(j, null, 1, 0);
            } else {
                String str = (tL_error == null || (str = tL_error.text) == null) ? "" : "";
                if (!str.startsWith("FLOOD_WAIT") && !"TIME_TOO_BIG".equals(str)) {
                    if ("GROUPCALL_JOIN_MISSING".equals(str)) {
                        h21Var2 = new h21(0L, null, 3, 0);
                    } else {
                        h21Var = new h21(j, null, 2, 0);
                    }
                } else {
                    h21Var = new h21(j, null, 1, 0);
                }
            }
            h21Var2 = h21Var;
        }
        c31Var.e.execute(new b31(i21Var, h21Var2, (byte) 0));
    }

    @Override
    public final boolean s(zp3 zp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, u3e u3eVar) {
        a91 a91Var = (a91) this.b;
        ArrayList arrayList2 = a91Var.c;
        ((zp3) this.c).finishFragment();
        r81 r81Var = null;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            boolean z3 = true;
            if (i4 >= arrayList.size()) {
                break;
            }
            int i5 = 0;
            while (true) {
                if (i5 < a91Var.d.size()) {
                    if (((r81) a91Var.d.get(i5)).a == ((zs7) arrayList.get(i4)).a) {
                        r81Var = (r81) a91Var.d.get(i5);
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
                if (a91Var.getMessagesController().n4.c(a91Var.e) == 2) {
                    i6 = 3;
                }
                ArrayList arrayList3 = a91Var.d;
                r81 r81Var2 = new r81(((zs7) arrayList.get(i4)).a, i6);
                arrayList3.add(r81Var2);
                r81Var = r81Var2;
            }
            i4++;
        }
        a91Var.getMessagesController().n4.h(a91Var.e, a91Var.d);
        a91Var.h0();
        if (r81Var != null) {
            int i7 = 0;
            while (true) {
                if (i7 < arrayList2.size()) {
                    if (((z81) arrayList2.get(i7)).c != null && ((z81) arrayList2.get(i7)).c.a == r81Var.a) {
                        i3 = i7;
                        break;
                    }
                    i7++;
                } else {
                    break;
                }
            }
            a91Var.b.B0(i3);
            an.i3(new b31(a91Var, r81Var, (byte) 6), 150L);
        }
        return true;
    }

    @Override
    public final boolean w(zp3 zp3Var) {
        return false;
    }

    @Override
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        l92 l92Var = (l92) this.b;
        t17 t17Var = (t17) this.c;
        if (z && !z2 && t17Var.M && l92Var.d.m() == null) {
            if (l92Var.d.m() != null && !l92Var.d.m().isRecycled()) {
                l92Var.d.m().recycle();
                l92Var.d.f0(null);
            }
            l92Var.d.e0(Utilities.D(imageReceiver.m(), false));
        }
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public a31(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onError(Throwable th) {
    }

    @Override
    public final void v(ImageReceiver imageReceiver) {
    }

    @Override
    public final void N(int i, Drawable drawable) {
    }
}
