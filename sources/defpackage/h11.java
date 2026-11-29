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
public final class h11 implements RequestDelegateTimestamp, nfc, fe, vk3, wc9, r9, wc0, k99, ke7, hk, a16, w89, d69, fh7, ResultCallback, tl5, la8, jp5, v22 {
    public final byte a;
    public final Object b;
    public final Object c;

    public h11(og1 og1Var, bd2 bd2Var, TLRPC.User user) {
        this.a = (byte) 7;
        this.b = og1Var;
        this.c = user;
    }

    @Override
    public final void A(boolean z) {
        long j = ((TLRPC.User) this.c).id;
        zv1 zv1Var = ((or1) this.b).b;
        long j2 = zv1Var.s4;
        if (j != j2) {
            return;
        }
        zv1Var.Ia(j2, false);
    }

    @Override
    public final boolean E() {
        return false;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, s25 s25Var) {
        Location location;
        t52 t52Var = (t52) this.b;
        wqb wqbVar = (wqb) this.c;
        ImageView imageView = t52Var.n;
        Property property = View.TRANSLATION_Y;
        ImageView imageView2 = t52Var.P;
        if (motionEvent.getAction() == 0) {
            AnimatorSet animatorSet = t52Var.b0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            t52Var.b0 = animatorSet2;
            animatorSet2.setDuration(200L);
            t52Var.b0.playTogether(ObjectAnimator.ofFloat(imageView2, property, t52Var.k0 - hm.L(10.0f)));
            t52Var.b0.start();
        } else if (motionEvent.getAction() == 1) {
            AnimatorSet animatorSet3 = t52Var.b0;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            t52Var.H = 0.0f;
            AnimatorSet animatorSet4 = new AnimatorSet();
            t52Var.b0 = animatorSet4;
            animatorSet4.setDuration(200L);
            t52Var.b0.playTogether(ObjectAnimator.ofFloat(imageView2, property, t52Var.k0));
            t52Var.b0.start();
        }
        if (motionEvent.getAction() == 2) {
            if (!t52Var.m0) {
                int i = brb.lj;
                asb.s(imageView, i, wqbVar, PorterDuff.Mode.MULTIPLY);
                imageView.setTag(Integer.valueOf(i));
                t52Var.m0 = true;
            }
            p25 p25Var = t52Var.E;
            if (p25Var != null && (location = t52Var.j0) != null) {
                location.setLatitude(((ul5) p25Var.d().b).a);
                t52Var.j0.setLongitude(((ul5) t52Var.E.d().b).b);
            }
            t52Var.L.L(t52Var.j0);
        }
        return s25Var.a(motionEvent).booleanValue();
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        ((zv1) this.b).Q8((Context) this.c, tL_error);
        return false;
    }

    @Override
    public final void c(Object obj) {
        CarAppPermissionActivity carAppPermissionActivity = (CarAppPermissionActivity) this.b;
        IOnRequestPermissionsListener iOnRequestPermissionsListener = (IOnRequestPermissionsListener) this.c;
        int i = CarAppPermissionActivity.K;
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
    public final void mo24call() {
        int i = CarAppNotificationBroadcastReceiver.a;
        ((IStartCarApp) this.b).startCarApp((Intent) this.c);
    }

    @Override
    public final boolean d(int i, View view) {
        return ((nh1) this.b).I0((Context) this.c, view, i);
    }

    @Override
    public final void e(ma8 ma8Var) {
        int i;
        TLRPC.Chat chat;
        x62 x62Var = (x62) this.b;
        ma8 ma8Var2 = (ma8) this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = x62Var.w;
        boolean z = chatAttachAlertPhotoLayout.w0;
        o22 o22Var = chatAttachAlertPhotoLayout.b;
        if (z) {
            byte b = o22Var.N2;
            e eVar = o22Var.Z1;
            if (b == 0 && !o22Var.B1) {
                int intValue = ((Integer) ma8Var.getTag()).intValue();
                lq6 photoEntry = ma8Var.getPhotoEntry();
                if (!chatAttachAlertPhotoLayout.Z(photoEntry)) {
                    HashMap hashMap = ChatAttachAlertPhotoLayout.z1;
                    boolean z2 = true;
                    if (hashMap.size() + 1 > chatAttachAlertPhotoLayout.j0()) {
                        new d41(o22Var.o3, chatAttachAlertPhotoLayout.a).t(hm.S2(nd6.G(eVar.getMessagesController().m4.q0.f(), "BusinessRepliesToastLimit", new Object[0])), null).j();
                        return;
                    }
                    boolean containsKey = hashMap.containsKey(Integer.valueOf(photoEntry.C));
                    boolean z3 = !containsKey;
                    int i2 = 2;
                    if (!containsKey && o22Var.P3 >= 0 && hashMap.size() >= o22Var.P3) {
                        if (o22Var.Q3 && (eVar instanceof zv1) && (chat = ((zv1) eVar).e) != null && !de2.N(chat) && chat.slowmode_enabled && chatAttachAlertPhotoLayout.M != 2) {
                            jk.L(chatAttachAlertPhotoLayout.getContext(), nd6.M0(2131745006, null), nd6.M0(2131744999, null), null, null, chatAttachAlertPhotoLayout.a).o();
                            if (chatAttachAlertPhotoLayout.M == 1) {
                                chatAttachAlertPhotoLayout.M = (byte) 2;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (!containsKey) {
                        i = ChatAttachAlertPhotoLayout.A1.size();
                    } else {
                        i = -1;
                    }
                    if ((eVar instanceof zv1) && o22Var.Q3) {
                        ma8Var.b(i, z3, true);
                    } else {
                        ma8Var.b(-1, z3, true);
                    }
                    chatAttachAlertPhotoLayout.Q(photoEntry, intValue);
                    x62 x62Var2 = chatAttachAlertPhotoLayout.w;
                    if (x62Var == x62Var2) {
                        x62 x62Var3 = chatAttachAlertPhotoLayout.H;
                        if (x62Var3.d && chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0) {
                            intValue++;
                        }
                        if (x62Var3.f && intValue >= chatAttachAlertPhotoLayout.N0) {
                            intValue++;
                        }
                        x62Var3.g(intValue);
                    } else {
                        x62Var2.g(intValue);
                    }
                    if (!containsKey) {
                        i2 = 1;
                    }
                    o22Var.G1(i2);
                    ma8Var2.setHasSpoiler(photoEntry.M);
                    ma8Var2.setHighQuality(photoEntry.c());
                    long j = photoEntry.N;
                    if (hashMap.size() <= 1) {
                        z2 = false;
                    }
                    ma8Var2.f(j, z2);
                }
            }
        }
    }

    @Override
    public final void f() {
        ((o05) this.c).g();
        ((zv1) this.b).Q7();
    }

    @Override
    public final void g(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        rfc rfcVar = (rfc) this.b;
        f51 f51Var = (f51) this.c;
        if (!arrayList.isEmpty()) {
            rfcVar.a(new tj8((s67) arrayList.get(0)));
        }
        f51Var.a(true);
    }

    @Override
    public final void h(Object obj, TLRPC.Document document, Boolean bool) {
        g51 g51Var = (g51) this.b;
        g51Var.x = false;
        hm.r(g51Var.e);
        b51 b51Var = g51Var.n;
        g51Var.y = document;
        b51Var.setSticker(document);
        ((tnb) ((View) this.c)).setValueSticker(document);
        g51Var.g0(true);
    }

    @Override
    public final void i(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        s67 s67Var = (s67) this.c;
        zv1 zv1Var = ((jq1) this.b).p;
        Bundle bundle = new Bundle();
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("report_reaction_message_id", s67Var.e1());
        bundle.putLong("report_reaction_from_dialog_id", zv1Var.l6);
        zv1Var.presentFragment(new ProfileActivity(bundle, null));
        zv1Var.M5(true);
    }

    @Override
    public final void k(ed0 ed0Var) {
        og1 og1Var = (og1) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        int ordinal = ed0Var.ordinal();
        if (ordinal != 0) {
            if (ordinal == 3) {
                tg1 tg1Var = og1Var.a;
                if (user != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    e eVar = tg1Var.n;
                    if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                        eVar.presentFragment(new zv1(bundle));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        og1Var.a(user);
    }

    @Override
    public final void n(Exception exc) {
        AtomicReference atomicReference = (AtomicReference) this.c;
        fd4.d("mlkit: failed to detect language in message");
        ((AtomicBoolean) this.b).set(false);
        if (atomicReference.get() != null) {
            ((Runnable) atomicReference.get()).run();
            atomicReference.set(null);
        }
    }

    @Override
    public final void onComplete(Object obj) {
        xv1 xv1Var = (xv1) this.b;
        lj7 lj7Var = (lj7) this.c;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = (Bitmap) pair.second;
            j04 j04Var = xv1Var.f;
            if (j04Var != null && longValue == j04Var.h(xv1Var.q ? 1 : 0) && bitmap != null) {
                lj7Var.x = bitmap;
                lj7Var.i();
            }
        }
    }

    @Override
    public final boolean q(bl3 bl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, u2c u2cVar) {
        d71 d71Var = (d71) this.b;
        ArrayList arrayList2 = d71Var.c;
        ((bl3) this.c).finishFragment();
        u61 u61Var = null;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            boolean z3 = true;
            if (i4 >= arrayList.size()) {
                break;
            }
            int i5 = 0;
            while (true) {
                if (i5 < d71Var.d.size()) {
                    if (((u61) d71Var.d.get(i5)).a == ((mh7) arrayList.get(i4)).a) {
                        u61Var = (u61) d71Var.d.get(i5);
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
                if (d71Var.getMessagesController().i4.c(d71Var.e) == 2) {
                    i6 = 3;
                }
                ArrayList arrayList3 = d71Var.d;
                u61 u61Var2 = new u61(((mh7) arrayList.get(i4)).a, i6);
                arrayList3.add(u61Var2);
                u61Var = u61Var2;
            }
            i4++;
        }
        d71Var.getMessagesController().i4.h(d71Var.e, d71Var.d);
        d71Var.Z();
        if (u61Var != null) {
            int i7 = 0;
            while (true) {
                if (i7 < arrayList2.size()) {
                    if (((c71) arrayList2.get(i7)).c != null && ((c71) arrayList2.get(i7)).c.a == u61Var.a) {
                        i3 = i7;
                        break;
                    }
                    i7++;
                } else {
                    break;
                }
            }
            d71Var.b.x0(i3);
            hm.d3(new z31(d71Var, u61Var, (byte) 4), 150L);
        }
        return true;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error, long j) {
        o01 o01Var;
        o01 o01Var2;
        int i;
        i11 i11Var = (i11) this.b;
        p01 p01Var = (p01) this.c;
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
            o01Var2 = new o01(j, bArr, 0, i);
        } else {
            if (tLObject instanceof TLRPC.TL_upload_fileCdnRedirect) {
                o01Var = new o01(j, null, 1, 0);
            } else {
                String str = (tL_error == null || (str = tL_error.text) == null) ? "" : "";
                if (!str.startsWith("FLOOD_WAIT") && !"TIME_TOO_BIG".equals(str)) {
                    if ("GROUPCALL_JOIN_MISSING".equals(str)) {
                        o01Var2 = new o01(0L, null, 3, 0);
                    } else {
                        o01Var = new o01(j, null, 2, 0);
                    }
                } else {
                    o01Var = new o01(j, null, 1, 0);
                }
            }
            o01Var2 = o01Var;
        }
        i11Var.e.execute(new x30(p01Var, o01Var2, (byte) 28));
    }

    @Override
    public final boolean s(bl3 bl3Var) {
        return false;
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                ((n51) obj2).f0((TL_account.TL_businessChatLink) obj);
                return;
            case 6:
                m11.q(((wg1) obj2).getParentActivity(), (String) obj, true);
                return;
            case 9:
                ((nh1) obj2).G0((TL_payments.connectedBotStarRef) obj);
                return;
            default:
                ((gj1) obj2).g0((TLRPC.Chat) obj);
                return;
        }
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        c72 c72Var = (c72) this.b;
        lq6 lq6Var = (lq6) this.c;
        if (z && !z2 && lq6Var.M && c72Var.d.n() == null) {
            if (c72Var.d.n() != null && !c72Var.d.n().isRecycled()) {
                c72Var.d.n().recycle();
                c72Var.d.g0(null);
            }
            c72Var.d.f0(Utilities.D(imageReceiver.n(), false));
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        s67 threadMessage;
        u7a u7aVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 12:
                zv1 zv1Var = (zv1) obj2;
                zv1Var.getSendMessagesHelper().q0(haa.b((String) obj, zv1Var.l6, zv1Var.F5, zv1Var.m4, null, false, null, null, null, z, i, 0, null, false));
                zv1Var.a0.setFieldText("");
                zv1Var.E7(false);
                return;
            case 15:
                zv1 zv1Var2 = (zv1) obj2;
                zv1Var2.G6();
                jaa.X(zv1Var2.getAccountInstance(), (Uri) obj, zv1Var2.l6, zv1Var2.F5, zv1Var2.m4, null, zv1Var2.H5, z, i, zv1Var2.X6());
                return;
            case 18:
                jv1 jv1Var = (jv1) obj2;
                s67 s67Var = (s67) obj;
                if (z) {
                    jv1Var.a.getMessagesController().t(s67Var.k.id, i, fh3.n(s67Var.k.peer_id), null, false);
                    return;
                }
                return;
            case 21:
                String str = (String) obj;
                ChatActivityEnterView chatActivityEnterView = ((sy1) obj2).a;
                long j = chatActivityEnterView.F3;
                s67 s67Var2 = chatActivityEnterView.I3;
                threadMessage = chatActivityEnterView.getThreadMessage();
                haa b2 = haa.b(str, j, s67Var2, threadMessage, null, false, null, null, null, z, i, i2, null, false);
                zv1 zv1Var3 = chatActivityEnterView.E3;
                if (zv1Var3 != null) {
                    u7aVar = zv1Var3.X6();
                } else {
                    u7aVar = null;
                }
                b2.K = u7aVar;
                b2.O = chatActivityEnterView.w7;
                jaa.B(chatActivityEnterView.R).q0(b2);
                chatActivityEnterView.setFieldText("");
                chatActivityEnterView.n0.c();
                cy1 cy1Var = chatActivityEnterView.K0;
                chatActivityEnterView.w7 = 0L;
                cy1Var.setEffect(0L);
                return;
            case 23:
                ((wz1) obj2).L((dj4) obj, z, i, i2);
                return;
            default:
                d82 d82Var = (d82) obj2;
                View view = (View) obj;
                if (z) {
                    d82Var.W = i;
                    d82Var.V = 0;
                    if (view instanceof tnb) {
                        d82Var.T((tnb) view, true);
                        return;
                    } else {
                        d82Var.r.g(d82Var.J0);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public h11(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onError(Throwable th) {
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override
    public final void G(int i, Drawable drawable) {
    }
}
