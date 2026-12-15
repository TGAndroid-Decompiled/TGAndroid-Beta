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
public final class q11 implements RequestDelegateTimestamp, vmc, vd, im3, ej9, u9, fd0, uf9, xi7, bk, r56, hf9, qc9, rl7, ResultCallback, jq5, tg8, yt5, i32 {
    public final byte a;
    public final Object b;
    public final Object c;

    public q11(bh1 bh1Var, yd2 yd2Var, TLRPC.User user) {
        this.a = (byte) 7;
        this.b = bh1Var;
        this.c = user;
    }

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final void H(int i, int i2, boolean z) {
        bb7 threadMessage;
        bea beaVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 12:
                gw1 gw1Var = (gw1) obj2;
                gw1Var.getSendMessagesHelper().q0(pga.b((String) obj, gw1Var.l6, gw1Var.F5, gw1Var.m4, null, false, null, null, null, z, i, 0, null, false));
                gw1Var.a0.setFieldText("");
                gw1Var.A7(false);
                return;
            case 15:
                gw1 gw1Var2 = (gw1) obj2;
                gw1Var2.F6();
                rga.X(gw1Var2.getAccountInstance(), (Uri) obj, gw1Var2.l6, gw1Var2.F5, gw1Var2.m4, null, gw1Var2.H5, z, i, gw1Var2.W6());
                return;
            case 18:
                qv1 qv1Var = (qv1) obj2;
                bb7 bb7Var = (bb7) obj;
                if (z) {
                    qv1Var.a.getMessagesController().t(bb7Var.k.id, i, si3.n(bb7Var.k.peer_id), null, false);
                    return;
                }
                return;
            case 21:
                String str = (String) obj;
                ChatActivityEnterView chatActivityEnterView = ((zy1) obj2).a;
                long j = chatActivityEnterView.F3;
                bb7 bb7Var2 = chatActivityEnterView.I3;
                threadMessage = chatActivityEnterView.getThreadMessage();
                pga b2 = pga.b(str, j, bb7Var2, threadMessage, null, false, null, null, null, z, i, i2, null, false);
                gw1 gw1Var3 = chatActivityEnterView.E3;
                if (gw1Var3 != null) {
                    beaVar = gw1Var3.W6();
                } else {
                    beaVar = null;
                }
                b2.K = beaVar;
                b2.Q = chatActivityEnterView.l7;
                rga.B(chatActivityEnterView.R).q0(b2);
                chatActivityEnterView.setFieldText("");
                chatActivityEnterView.n0.c();
                jy1 jy1Var = chatActivityEnterView.K0;
                chatActivityEnterView.l7 = 0L;
                jy1Var.setEffect(0L);
                return;
            case 23:
                ((d02) obj2).M((xl4) obj, z, i, i2);
                return;
            default:
                v82 v82Var = (v82) obj2;
                View view = (View) obj;
                if (z) {
                    v82Var.k0 = i;
                    v82Var.j0 = 0;
                    if (view instanceof yub) {
                        v82Var.j0((yub) view, true);
                        return;
                    } else {
                        v82Var.K.g(v82Var.U0);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final boolean a(MotionEvent motionEvent, w65 w65Var) {
        Location location;
        i62 i62Var = (i62) this.b;
        ayb aybVar = (ayb) this.c;
        ImageView imageView = i62Var.J;
        Property property = View.TRANSLATION_Y;
        ImageView imageView2 = i62Var.j0;
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            i62Var.s0();
        }
        if (motionEvent.getAction() == 0) {
            AnimatorSet animatorSet = i62Var.s0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            i62Var.s0 = animatorSet2;
            animatorSet2.setDuration(200L);
            i62Var.s0.playTogether(ObjectAnimator.ofFloat(imageView2, property, i62Var.B0 - bm.M(10.0f)));
            i62Var.s0.start();
        } else if (motionEvent.getAction() == 1) {
            AnimatorSet animatorSet3 = i62Var.s0;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            i62Var.b0 = 0.0f;
            AnimatorSet animatorSet4 = new AnimatorSet();
            i62Var.s0 = animatorSet4;
            animatorSet4.setDuration(200L);
            i62Var.s0.playTogether(ObjectAnimator.ofFloat(imageView2, property, i62Var.B0));
            i62Var.s0.start();
        }
        if (motionEvent.getAction() == 2) {
            if (!i62Var.D0) {
                int i = eyb.dj;
                gzb.s(imageView, i, aybVar, PorterDuff.Mode.MULTIPLY);
                imageView.setTag(Integer.valueOf(i));
                i62Var.D0 = true;
            }
            t65 t65Var = i62Var.V;
            if (t65Var != null && (location = i62Var.A0) != null) {
                location.setLatitude(((kq5) t65Var.d().b).a);
                i62Var.A0.setLongitude(((kq5) i62Var.V.d().b).b);
            }
            i62Var.f0.L(i62Var.A0);
        }
        return w65Var.a(motionEvent).booleanValue();
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        ((gw1) this.b).M8((Context) this.c, tL_error);
        return false;
    }

    @Override
    public final boolean c(int i, View view) {
        return ((zh1) this.b).J0((Context) this.c, view, i);
    }

    @Override
    public final void mo10call() {
        int i = CarAppNotificationBroadcastReceiver.a;
        ((IStartCarApp) this.b).startCarApp((Intent) this.c);
    }

    @Override
    public final void d(ug8 ug8Var) {
        int i;
        TLRPC.Chat chat;
        n72 n72Var = (n72) this.b;
        ug8 ug8Var2 = (ug8) this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = n72Var.y;
        boolean z = chatAttachAlertPhotoLayout.H0;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        if (z) {
            byte b = b32Var.Z1;
            e eVar = b32Var.k1;
            if (b == 0 && !b32Var.I0) {
                int intValue = ((Integer) ug8Var.getTag()).intValue();
                uu6 photoEntry = ug8Var.getPhotoEntry();
                if (!chatAttachAlertPhotoLayout.o0(photoEntry)) {
                    HashMap hashMap = ChatAttachAlertPhotoLayout.Y1;
                    boolean z2 = true;
                    if (hashMap.size() + 1 > chatAttachAlertPhotoLayout.F0()) {
                        new m41(b32Var.y2, chatAttachAlertPhotoLayout.c).t(bm.V2(ii6.G(eVar.getMessagesController().n4.s0.f(), "BusinessRepliesToastLimit", new Object[0])), null).j();
                        return;
                    }
                    boolean containsKey = hashMap.containsKey(Integer.valueOf(photoEntry.C));
                    boolean z3 = !containsKey;
                    int i2 = 2;
                    if (!containsKey && b32Var.W2 >= 0 && hashMap.size() >= b32Var.W2) {
                        if (b32Var.X2 && (eVar instanceof gw1) && (chat = ((gw1) eVar).e) != null && !bf2.N(chat) && chat.slowmode_enabled && chatAttachAlertPhotoLayout.a0 != 2) {
                            dk.L(chatAttachAlertPhotoLayout.getContext(), ii6.M0(2131744944, null), ii6.M0(2131744937, null), null, null, chatAttachAlertPhotoLayout.c).o();
                            if (chatAttachAlertPhotoLayout.a0 == 1) {
                                chatAttachAlertPhotoLayout.a0 = (byte) 2;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (!containsKey) {
                        i = ChatAttachAlertPhotoLayout.Z1.size();
                    } else {
                        i = -1;
                    }
                    if ((eVar instanceof gw1) && b32Var.X2) {
                        ug8Var.d(i, z3, true);
                    } else {
                        ug8Var.d(-1, z3, true);
                    }
                    chatAttachAlertPhotoLayout.f0(photoEntry, intValue);
                    n72 n72Var2 = chatAttachAlertPhotoLayout.M;
                    if (n72Var == n72Var2) {
                        n72 n72Var3 = chatAttachAlertPhotoLayout.S;
                        if (n72Var3.d && chatAttachAlertPhotoLayout.r1 == chatAttachAlertPhotoLayout.s1) {
                            intValue++;
                        }
                        if (n72Var3.f && intValue >= chatAttachAlertPhotoLayout.X0) {
                            intValue++;
                        }
                        n72Var3.g(intValue);
                    } else {
                        n72Var2.g(intValue);
                    }
                    if (!containsKey) {
                        i2 = 1;
                    }
                    b32Var.m1(i2);
                    ug8Var2.setHasSpoiler(photoEntry.M);
                    ug8Var2.setHighQuality(photoEntry.c());
                    long j = photoEntry.N;
                    if (hashMap.size() <= 1) {
                        z2 = false;
                    }
                    ug8Var2.i(j, z2);
                }
            }
        }
    }

    @Override
    public final void e() {
        ((m45) this.c).g();
        ((gw1) this.b).M7();
    }

    @Override
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        zmc zmcVar = (zmc) this.b;
        o51 o51Var = (o51) this.c;
        if (!arrayList.isEmpty()) {
            zmcVar.a(new cq8((bb7) arrayList.get(0)));
        }
        o51Var.W(true);
    }

    @Override
    public final void g(Object obj) {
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
    public final void h(Object obj, TLRPC.Document document, Boolean bool) {
        p51 p51Var = (p51) this.b;
        p51Var.x = false;
        bm.r(p51Var.e);
        k51 k51Var = p51Var.n;
        p51Var.y = document;
        k51Var.setSticker(document);
        ((yub) ((View) this.c)).setValueSticker(document);
        p51Var.h0(true);
    }

    @Override
    public final void i(nd0 nd0Var) {
        bh1 bh1Var = (bh1) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        int ordinal = nd0Var.ordinal();
        if (ordinal != 0) {
            if (ordinal == 3) {
                fh1 fh1Var = bh1Var.a;
                if (user != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    e eVar = fh1Var.n;
                    if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                        eVar.presentFragment(new gw1(bundle));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        bh1Var.a(user);
    }

    @Override
    public final void j(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        bb7 bb7Var = (bb7) this.c;
        gw1 gw1Var = ((rq1) this.b).p;
        Bundle bundle = new Bundle();
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("report_reaction_message_id", bb7Var.f1());
        bundle.putLong("report_reaction_from_dialog_id", gw1Var.l6);
        gw1Var.presentFragment(new ProfileActivity(bundle, null));
        gw1Var.L5(true);
    }

    @Override
    public final void k(Exception exc) {
        AtomicReference atomicReference = (AtomicReference) this.c;
        cg4.d("mlkit: failed to detect language in message");
        ((AtomicBoolean) this.b).set(false);
        if (atomicReference.get() != null) {
            ((Runnable) atomicReference.get()).run();
            atomicReference.set(null);
        }
    }

    @Override
    public final void n(boolean z) {
        long j = ((TLRPC.User) this.c).id;
        gw1 gw1Var = ((wr1) this.b).b;
        long j2 = gw1Var.s4;
        if (j != j2) {
            return;
        }
        gw1Var.Ea(j2, false);
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                ((w51) obj2).g0((TL_account.TL_businessChatLink) obj);
                return;
            case 6:
                v11.q(((ih1) obj2).getParentActivity(), (String) obj, true);
                return;
            case 9:
                ((zh1) obj2).H0((TL_payments.connectedBotStarRef) obj);
                return;
            default:
                ((sj1) obj2).f0((TLRPC.Chat) obj);
                return;
        }
    }

    @Override
    public final void onComplete(Object obj) {
        ew1 ew1Var = (ew1) this.b;
        yn7 yn7Var = (yn7) this.c;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = (Bitmap) pair.second;
            f24 f24Var = ew1Var.f;
            if (f24Var != null && longValue == f24Var.h(ew1Var.j ? 1 : 0) && bitmap != null) {
                yn7Var.I = bitmap;
                yn7Var.i();
            }
        }
    }

    @Override
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, bac bacVar) {
        p71 p71Var = (p71) this.b;
        ArrayList arrayList2 = p71Var.c;
        ((om3) this.c).finishFragment();
        g71 g71Var = null;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            boolean z3 = true;
            if (i4 >= arrayList.size()) {
                break;
            }
            int i5 = 0;
            while (true) {
                if (i5 < p71Var.d.size()) {
                    if (((g71) p71Var.d.get(i5)).a == ((zl7) arrayList.get(i4)).a) {
                        g71Var = (g71) p71Var.d.get(i5);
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
                if (p71Var.getMessagesController().k4.c(p71Var.e) == 2) {
                    i6 = 3;
                }
                ArrayList arrayList3 = p71Var.d;
                g71 g71Var2 = new g71(((zl7) arrayList.get(i4)).a, i6);
                arrayList3.add(g71Var2);
                g71Var = g71Var2;
            }
            i4++;
        }
        p71Var.getMessagesController().k4.h(p71Var.e, p71Var.d);
        p71Var.a0();
        if (g71Var != null) {
            int i7 = 0;
            while (true) {
                if (i7 < arrayList2.size()) {
                    if (((o71) arrayList2.get(i7)).c != null && ((o71) arrayList2.get(i7)).c.a == g71Var.a) {
                        i3 = i7;
                        break;
                    }
                    i7++;
                } else {
                    break;
                }
            }
            p71Var.b.A0(i3);
            bm.g3(new i41(p71Var, g71Var, (byte) 4), 150L);
        }
        return true;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error, long j) {
        x01 x01Var;
        x01 x01Var2;
        int i;
        r11 r11Var = (r11) this.b;
        y01 y01Var = (y01) this.c;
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
            x01Var2 = new x01(j, bArr, 0, i);
        } else {
            if (tLObject instanceof TLRPC.TL_upload_fileCdnRedirect) {
                x01Var = new x01(j, null, 1, 0);
            } else {
                String str = (tL_error == null || (str = tL_error.text) == null) ? "" : "";
                if (!str.startsWith("FLOOD_WAIT") && !"TIME_TOO_BIG".equals(str)) {
                    if ("GROUPCALL_JOIN_MISSING".equals(str)) {
                        x01Var2 = new x01(0L, null, 3, 0);
                    } else {
                        x01Var = new x01(j, null, 2, 0);
                    }
                } else {
                    x01Var = new x01(j, null, 1, 0);
                }
            }
            x01Var2 = x01Var;
        }
        r11Var.e.execute(new d40(y01Var, x01Var2, (byte) 28));
    }

    @Override
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        s72 s72Var = (s72) this.b;
        uu6 uu6Var = (uu6) this.c;
        if (z && !z2 && uu6Var.M && s72Var.d.n() == null) {
            if (s72Var.d.n() != null && !s72Var.d.n().isRecycled()) {
                s72Var.d.n().recycle();
                s72Var.d.g0(null);
            }
            s72Var.d.f0(Utilities.D(imageReceiver.n(), false));
        }
    }

    @Override
    public final boolean v(om3 om3Var) {
        return false;
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public q11(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onError(Throwable th) {
    }

    @Override
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override
    public final void x(int i, Drawable drawable) {
    }
}
