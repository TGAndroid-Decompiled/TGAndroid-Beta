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
public final class t01 implements RequestDelegateTimestamp, rhc, ed, sk3, ye9, r9, gc0, kb9, rf7, gj, f26, xa9, f89, mi7, ResultCallback, zm5, mc8, nq5, q22 {
    public final byte a;
    public final Object b;
    public final Object c;

    public t01(cg1 cg1Var, yc2 yc2Var, TLRPC.User user) {
        this.a = (byte) 7;
        this.b = cg1Var;
        this.c = user;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, p35 p35Var) {
        Location location;
        p52 p52Var = (p52) this.b;
        atb atbVar = (atb) this.c;
        ImageView imageView = p52Var.J;
        Property property = View.TRANSLATION_Y;
        ImageView imageView2 = p52Var.j0;
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            p52Var.r0();
        }
        if (motionEvent.getAction() == 0) {
            AnimatorSet animatorSet = p52Var.s0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            p52Var.s0 = animatorSet2;
            animatorSet2.setDuration(200L);
            p52Var.s0.playTogether(ObjectAnimator.ofFloat(imageView2, property, p52Var.B0 - gl.M(10.0f)));
            p52Var.s0.start();
        } else if (motionEvent.getAction() == 1) {
            AnimatorSet animatorSet3 = p52Var.s0;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            p52Var.b0 = 0.0f;
            AnimatorSet animatorSet4 = new AnimatorSet();
            p52Var.s0 = animatorSet4;
            animatorSet4.setDuration(200L);
            p52Var.s0.playTogether(ObjectAnimator.ofFloat(imageView2, property, p52Var.B0));
            p52Var.s0.start();
        }
        if (motionEvent.getAction() == 2) {
            if (!p52Var.D0) {
                int i = etb.lj;
                cub.s(imageView, i, atbVar, PorterDuff.Mode.MULTIPLY);
                imageView.setTag(Integer.valueOf(i));
                p52Var.D0 = true;
            }
            m35 m35Var = p52Var.V;
            if (m35Var != null && (location = p52Var.A0) != null) {
                location.setLatitude(((an5) m35Var.d().b).a);
                p52Var.A0.setLongitude(((an5) p52Var.V.d().b).b);
            }
            p52Var.f0.L(p52Var.A0);
        }
        return p35Var.a(motionEvent).booleanValue();
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        ((ov1) this.b).P8((Context) this.c, tL_error);
        return false;
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        z62 z62Var = (z62) this.b;
        rr6 rr6Var = (rr6) this.c;
        if (z && !z2 && rr6Var.M && z62Var.d.n() == null) {
            if (z62Var.d.n() != null && !z62Var.d.n().isRecycled()) {
                z62Var.d.n().recycle();
                z62Var.d.g0(null);
            }
            z62Var.d.f0(Utilities.D(imageReceiver.n(), false));
        }
    }

    @Override
    public final boolean c(int i, View view) {
        return ((bh1) this.b).I0((Context) this.c, view, i);
    }

    @Override
    public final void mo25call() {
        int i = CarAppNotificationBroadcastReceiver.a;
        ((IStartCarApp) this.b).startCarApp((Intent) this.c);
    }

    @Override
    public final void d(nc8 nc8Var) {
        int i;
        TLRPC.Chat chat;
        u62 u62Var = (u62) this.b;
        nc8 nc8Var2 = (nc8) this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = u62Var.x;
        boolean z = chatAttachAlertPhotoLayout.H0;
        j22 j22Var = chatAttachAlertPhotoLayout.d;
        if (z) {
            byte b = j22Var.Z1;
            e eVar = j22Var.k1;
            if (b == 0 && !j22Var.I0) {
                int intValue = ((Integer) nc8Var.getTag()).intValue();
                rr6 photoEntry = nc8Var.getPhotoEntry();
                if (!chatAttachAlertPhotoLayout.m0(photoEntry)) {
                    HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                    boolean z2 = true;
                    if (hashMap.size() + 1 > chatAttachAlertPhotoLayout.y0()) {
                        new p31(j22Var.y2, chatAttachAlertPhotoLayout.c).t(gl.T2(ue6.G(eVar.getMessagesController().l4.q0.f(), "BusinessRepliesToastLimit", new Object[0])), null).j();
                        return;
                    }
                    boolean containsKey = hashMap.containsKey(Integer.valueOf(photoEntry.C));
                    boolean z3 = !containsKey;
                    int i2 = 2;
                    if (!containsKey && j22Var.W2 >= 0 && hashMap.size() >= j22Var.W2) {
                        if (j22Var.X2 && (eVar instanceof ov1) && (chat = ((ov1) eVar).e) != null && !ae2.N(chat) && chat.slowmode_enabled && chatAttachAlertPhotoLayout.a0 != 2) {
                            ij.L(chatAttachAlertPhotoLayout.getContext(), ue6.M0(2131745028, null), ue6.M0(2131745021, null), null, null, chatAttachAlertPhotoLayout.c).o();
                            if (chatAttachAlertPhotoLayout.a0 == 1) {
                                chatAttachAlertPhotoLayout.a0 = (byte) 2;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (!containsKey) {
                        i = ChatAttachAlertPhotoLayout.M1.size();
                    } else {
                        i = -1;
                    }
                    if ((eVar instanceof ov1) && j22Var.X2) {
                        nc8Var.c(i, z3, true);
                    } else {
                        nc8Var.c(-1, z3, true);
                    }
                    chatAttachAlertPhotoLayout.e0(photoEntry, intValue);
                    u62 u62Var2 = chatAttachAlertPhotoLayout.M;
                    if (u62Var == u62Var2) {
                        u62 u62Var3 = chatAttachAlertPhotoLayout.S;
                        if (u62Var3.d && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
                            intValue++;
                        }
                        if (u62Var3.f && intValue >= chatAttachAlertPhotoLayout.Y0) {
                            intValue++;
                        }
                        u62Var3.g(intValue);
                    } else {
                        u62Var2.g(intValue);
                    }
                    if (!containsKey) {
                        i2 = 1;
                    }
                    j22Var.m1(i2);
                    nc8Var2.setHasSpoiler(photoEntry.M);
                    nc8Var2.setHighQuality(photoEntry.c());
                    long j = photoEntry.N;
                    if (hashMap.size() <= 1) {
                        z2 = false;
                    }
                    nc8Var2.g(j, z2);
                }
            }
        }
    }

    @Override
    public final void e() {
        ((j15) this.c).g();
        ((ov1) this.b).P7();
    }

    @Override
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        vhc vhcVar = (vhc) this.b;
        r41 r41Var = (r41) this.c;
        if (!arrayList.isEmpty()) {
            vhcVar.a(new xl8((z77) arrayList.get(0)));
        }
        r41Var.W(true);
    }

    @Override
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        s41 s41Var = (s41) this.b;
        s41Var.x = false;
        gl.r(s41Var.e);
        n41 n41Var = s41Var.n;
        s41Var.y = document;
        n41Var.setSticker(document);
        ((xpb) ((View) this.c)).setValueSticker(document);
        s41Var.g0(true);
    }

    @Override
    public final void h(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        z77 z77Var = (z77) this.c;
        ov1 ov1Var = ((xp1) this.b).p;
        Bundle bundle = new Bundle();
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("report_reaction_message_id", z77Var.e1());
        bundle.putLong("report_reaction_from_dialog_id", ov1Var.l6);
        ov1Var.presentFragment(new ProfileActivity(bundle, null));
        ov1Var.M5(true);
    }

    @Override
    public final void i(boolean z) {
        long j = ((TLRPC.User) this.c).id;
        ov1 ov1Var = ((cr1) this.b).b;
        long j2 = ov1Var.s4;
        if (j != j2) {
            return;
        }
        ov1Var.Ha(j2, false);
    }

    @Override
    public final void j(oc0 oc0Var) {
        cg1 cg1Var = (cg1) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        int ordinal = oc0Var.ordinal();
        if (ordinal != 0) {
            if (ordinal == 3) {
                hg1 hg1Var = cg1Var.a;
                if (user != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    e eVar = hg1Var.n;
                    if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                        eVar.presentFragment(new ov1(bundle));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        cg1Var.a(user);
    }

    @Override
    public final void k(Object obj) {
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
    public final void l(Exception exc) {
        AtomicReference atomicReference = (AtomicReference) this.c;
        zd4.d("mlkit: failed to detect language in message");
        ((AtomicBoolean) this.b).set(false);
        if (atomicReference.get() != null) {
            ((Runnable) atomicReference.get()).run();
            atomicReference.set(null);
        }
    }

    @Override
    public final void onComplete(Object obj) {
        mv1 mv1Var = (mv1) this.b;
        tk7 tk7Var = (tk7) this.c;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = (Bitmap) pair.second;
            m04 m04Var = mv1Var.f;
            if (m04Var != null && longValue == m04Var.h(mv1Var.q ? 1 : 0) && bitmap != null) {
                tk7Var.x = bitmap;
                tk7Var.i();
            }
        }
    }

    @Override
    public final boolean q(yk3 yk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, y4c y4cVar) {
        p61 p61Var = (p61) this.b;
        ArrayList arrayList2 = p61Var.c;
        ((yk3) this.c).finishFragment();
        g61 g61Var = null;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int i5 = 3;
            boolean z3 = true;
            if (i4 >= arrayList.size()) {
                break;
            }
            int i6 = 0;
            while (true) {
                if (i6 < p61Var.d.size()) {
                    if (((g61) p61Var.d.get(i6)).a == ((ui7) arrayList.get(i4)).a) {
                        g61Var = (g61) p61Var.d.get(i6);
                        break;
                    }
                    i6++;
                } else {
                    z3 = false;
                    break;
                }
            }
            if (!z3) {
                if (p61Var.getMessagesController().i4.c(p61Var.e) != 2) {
                    i5 = 2;
                }
                ArrayList arrayList3 = p61Var.d;
                g61 g61Var2 = new g61(((ui7) arrayList.get(i4)).a, i5);
                arrayList3.add(g61Var2);
                g61Var = g61Var2;
            }
            i4++;
        }
        p61Var.getMessagesController().i4.h(p61Var.e, p61Var.d);
        p61Var.Z();
        if (g61Var != null) {
            int i7 = 0;
            while (true) {
                if (i7 < arrayList2.size()) {
                    if (((o61) arrayList2.get(i7)).c != null && ((o61) arrayList2.get(i7)).c.a == g61Var.a) {
                        i3 = i7;
                        break;
                    }
                    i7++;
                } else {
                    break;
                }
            }
            p61Var.b.z0(i3);
            gl.e3(new l31(p61Var, g61Var, (byte) 3), 150L);
        }
        return true;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                ((z41) obj2).f0((TL_account.TL_businessChatLink) obj);
                return;
            case 6:
                y01.q(((kg1) obj2).getParentActivity(), (String) obj, true);
                return;
            case 9:
                ((bh1) obj2).G0((TL_payments.connectedBotStarRef) obj);
                return;
            default:
                ((ui1) obj2).g0((TLRPC.Chat) obj);
                return;
        }
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error, long j) {
        a01 a01Var;
        a01 a01Var2;
        int i;
        u01 u01Var = (u01) this.b;
        b01 b01Var = (b01) this.c;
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
            a01Var2 = new a01(j, bArr, 0, i);
        } else {
            if (tLObject instanceof TLRPC.TL_upload_fileCdnRedirect) {
                a01Var = new a01(j, null, 1, 0);
            } else {
                String str = (tL_error == null || (str = tL_error.text) == null) ? "" : "";
                if (!str.startsWith("FLOOD_WAIT") && !"TIME_TOO_BIG".equals(str)) {
                    if ("GROUPCALL_JOIN_MISSING".equals(str)) {
                        a01Var2 = new a01(0L, null, 3, 0);
                    } else {
                        a01Var = new a01(j, null, 2, 0);
                    }
                } else {
                    a01Var = new a01(j, null, 1, 0);
                }
            }
            a01Var2 = a01Var;
        }
        u01Var.e.execute(new j30(b01Var, a01Var2, (byte) 27));
    }

    @Override
    public final boolean s(yk3 yk3Var) {
        return false;
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        z77 threadMessage;
        y9a y9aVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 12:
                ov1 ov1Var = (ov1) obj2;
                ov1Var.getSendMessagesHelper().q0(mca.b((String) obj, ov1Var.l6, ov1Var.F5, ov1Var.m4, null, false, null, null, null, z, i, 0, null, false));
                ov1Var.a0.setFieldText("");
                ov1Var.D7(false);
                return;
            case 15:
                ov1 ov1Var2 = (ov1) obj2;
                ov1Var2.G6();
                oca.X(ov1Var2.getAccountInstance(), (Uri) obj, ov1Var2.l6, ov1Var2.F5, ov1Var2.m4, null, ov1Var2.H5, z, i, ov1Var2.X6());
                return;
            case 18:
                yu1 yu1Var = (yu1) obj2;
                z77 z77Var = (z77) obj;
                if (z) {
                    yu1Var.a.getMessagesController().t(z77Var.k.id, i, bh3.n(z77Var.k.peer_id), null, false);
                    return;
                }
                return;
            case 21:
                String str = (String) obj;
                ChatActivityEnterView chatActivityEnterView = ((hy1) obj2).a;
                long j = chatActivityEnterView.F3;
                z77 z77Var2 = chatActivityEnterView.I3;
                threadMessage = chatActivityEnterView.getThreadMessage();
                mca b2 = mca.b(str, j, z77Var2, threadMessage, null, false, null, null, null, z, i, i2, null, false);
                ov1 ov1Var3 = chatActivityEnterView.E3;
                if (ov1Var3 != null) {
                    y9aVar = ov1Var3.X6();
                } else {
                    y9aVar = null;
                }
                b2.K = y9aVar;
                b2.O = chatActivityEnterView.o7;
                oca.B(chatActivityEnterView.R).q0(b2);
                chatActivityEnterView.setFieldText("");
                chatActivityEnterView.n0.c();
                qx1 qx1Var = chatActivityEnterView.K0;
                chatActivityEnterView.o7 = 0L;
                qx1Var.setEffect(0L);
                return;
            case 23:
                ((lz1) obj2).L((th4) obj, z, i, i2);
                return;
            default:
                b82 b82Var = (b82) obj2;
                View view = (View) obj;
                if (z) {
                    b82Var.k0 = i;
                    b82Var.j0 = 0;
                    if (view instanceof xpb) {
                        b82Var.i0((xpb) view, true);
                        return;
                    } else {
                        b82Var.K.g(b82Var.U0);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public t01(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override
    public final void onError(Throwable th) {
    }

    @Override
    public final void B0(int i, Drawable drawable) {
    }
}
