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
public final class e31 implements RequestDelegateTimestamp, ywc, we, yp3, uq9, u9, qe0, kn9, op7, cl, dc6, ym9, ik9, hs7, ResultCallback, gw5, xn8, xz5, f52 {
    public final byte a;
    public final Object b;
    public final Object c;

    public e31(ri1 ri1Var, dg2 dg2Var, TLRPC.User user) {
        this.a = (byte) 7;
        this.b = ri1Var;
        this.c = user;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        qh7 threadMessage;
        pma pmaVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 12:
                wx1 wx1Var = (wx1) obj2;
                wx1Var.getSendMessagesHelper().q0(cpa.b((String) obj, wx1Var.p6, wx1Var.J5, wx1Var.q4, null, false, null, null, null, z, i, 0, null, false));
                wx1Var.e0.setFieldText("");
                wx1Var.J7(false);
                return;
            case 15:
                wx1 wx1Var2 = (wx1) obj2;
                wx1Var2.N6();
                epa.X(wx1Var2.getAccountInstance(), (Uri) obj, wx1Var2.p6, wx1Var2.J5, wx1Var2.q4, null, wx1Var2.L5, z, i, wx1Var2.e7());
                return;
            case 18:
                gx1 gx1Var = (gx1) obj2;
                qh7 qh7Var = (qh7) obj;
                if (z) {
                    gx1Var.a.getMessagesController().t(qh7Var.k.id, i, im3.n(qh7Var.k.peer_id), null, false);
                    return;
                }
                return;
            case 21:
                String str = (String) obj;
                ChatActivityEnterView chatActivityEnterView = ((t02) obj2).a;
                long j = chatActivityEnterView.I3;
                qh7 qh7Var2 = chatActivityEnterView.L3;
                threadMessage = chatActivityEnterView.getThreadMessage();
                cpa b2 = cpa.b(str, j, qh7Var2, threadMessage, null, false, null, null, null, z, i, i2, null, false);
                wx1 wx1Var3 = chatActivityEnterView.H3;
                if (wx1Var3 != null) {
                    pmaVar = wx1Var3.e7();
                } else {
                    pmaVar = null;
                }
                b2.K = pmaVar;
                b2.Q = chatActivityEnterView.G8;
                epa.B(chatActivityEnterView.U).q0(b2);
                chatActivityEnterView.setFieldText("");
                chatActivityEnterView.q0.c();
                c02 c02Var = chatActivityEnterView.N0;
                chatActivityEnterView.G8 = 0L;
                c02Var.setEffect(0L);
                return;
            case 23:
                ((x12) obj2).M((mo4) obj, z, i, i2);
                return;
            default:
                ta2 ta2Var = (ta2) obj2;
                View view = (View) obj;
                if (z) {
                    ta2Var.n0 = i;
                    ta2Var.m0 = 0;
                    if (view instanceof w3c) {
                        ta2Var.i0((w3c) view, true);
                        return;
                    } else {
                        ta2Var.N.g(ta2Var.X0);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, sc5 sc5Var) {
        Location location;
        f82 f82Var = (f82) this.b;
        z6c z6cVar = (z6c) this.c;
        ImageView imageView = f82Var.M;
        Property property = View.TRANSLATION_Y;
        ImageView imageView2 = f82Var.m0;
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            f82Var.r0();
        }
        if (motionEvent.getAction() == 0) {
            AnimatorSet animatorSet = f82Var.v0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            f82Var.v0 = animatorSet2;
            animatorSet2.setDuration(200L);
            f82Var.v0.playTogether(ObjectAnimator.ofFloat(imageView2, property, f82Var.E0 - cn.M(10.0f)));
            f82Var.v0.start();
        } else if (motionEvent.getAction() == 1) {
            AnimatorSet animatorSet3 = f82Var.v0;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            f82Var.e0 = 0.0f;
            AnimatorSet animatorSet4 = new AnimatorSet();
            f82Var.v0 = animatorSet4;
            animatorSet4.setDuration(200L);
            f82Var.v0.playTogether(ObjectAnimator.ofFloat(imageView2, property, f82Var.E0));
            f82Var.v0.start();
        }
        if (motionEvent.getAction() == 2) {
            if (!f82Var.G0) {
                int i = d7c.dj;
                f8c.s(imageView, i, z6cVar, PorterDuff.Mode.MULTIPLY);
                imageView.setTag(Integer.valueOf(i));
                f82Var.G0 = true;
            }
            pc5 pc5Var = f82Var.b0;
            if (pc5Var != null && (location = f82Var.D0) != null) {
                location.setLatitude(((hw5) pc5Var.d().b).a);
                f82Var.D0.setLongitude(((hw5) f82Var.b0.d().b).b);
            }
            f82Var.i0.L(f82Var.D0);
        }
        return sc5Var.a(motionEvent).booleanValue();
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        ((wx1) this.b).X8((Context) this.c, tL_error);
        return false;
    }

    @Override
    public final void c(yn8 yn8Var) {
        int i;
        TLRPC.Chat chat;
        l92 l92Var = (l92) this.b;
        yn8 yn8Var2 = (yn8) this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = l92Var.y;
        boolean z = chatAttachAlertPhotoLayout.K0;
        y42 y42Var = chatAttachAlertPhotoLayout.d;
        if (z) {
            byte b = y42Var.c2;
            e eVar = y42Var.n1;
            if (b == 0 && !y42Var.L0) {
                int intValue = ((Integer) yn8Var.getTag()).intValue();
                l17 photoEntry = yn8Var.getPhotoEntry();
                if (!chatAttachAlertPhotoLayout.n0(photoEntry)) {
                    HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                    boolean z2 = true;
                    if (hashMap.size() + 1 > chatAttachAlertPhotoLayout.E0()) {
                        new b61(y42Var.B2, chatAttachAlertPhotoLayout.c).t(cn.W2(uo6.G(eVar.getMessagesController().r4.x0.f(), "BusinessRepliesToastLimit", new Object[0])), null).j();
                        return;
                    }
                    boolean containsKey = hashMap.containsKey(Integer.valueOf(photoEntry.C));
                    boolean z3 = !containsKey;
                    int i2 = 2;
                    if (!containsKey && y42Var.Z2 >= 0 && hashMap.size() >= y42Var.Z2) {
                        if (y42Var.a3 && (eVar instanceof wx1) && (chat = ((wx1) eVar).e) != null && !fh2.N(chat) && chat.slowmode_enabled && chatAttachAlertPhotoLayout.d0 != 2) {
                            el.L(chatAttachAlertPhotoLayout.getContext(), uo6.M0(2131744837, null), uo6.M0(2131744830, null), null, null, chatAttachAlertPhotoLayout.c).o();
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
                    if ((eVar instanceof wx1) && y42Var.a3) {
                        yn8Var.e(i, z3, true);
                    } else {
                        yn8Var.e(-1, z3, true);
                    }
                    chatAttachAlertPhotoLayout.e0(photoEntry, intValue);
                    l92 l92Var2 = chatAttachAlertPhotoLayout.P;
                    if (l92Var == l92Var2) {
                        l92 l92Var3 = chatAttachAlertPhotoLayout.V;
                        if (l92Var3.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
                            intValue++;
                        }
                        if (l92Var3.f && intValue >= chatAttachAlertPhotoLayout.a1) {
                            intValue++;
                        }
                        l92Var3.g(intValue);
                    } else {
                        l92Var2.g(intValue);
                    }
                    if (!containsKey) {
                        i2 = 1;
                    }
                    y42Var.m1(i2);
                    yn8Var2.setHasSpoiler(photoEntry.M);
                    yn8Var2.setHighQuality(photoEntry.c());
                    long j = photoEntry.N;
                    if (hashMap.size() <= 1) {
                        z2 = false;
                    }
                    yn8Var2.j(j, z2);
                }
            }
        }
    }

    @Override
    public final void mo17call() {
        int i = CarAppNotificationBroadcastReceiver.a;
        ((IStartCarApp) this.b).startCarApp((Intent) this.c);
    }

    @Override
    public final boolean d(int i, View view) {
        return ((pj1) this.b).Q0((Context) this.c, view, i);
    }

    @Override
    public final void e() {
        ((ia5) this.c).g();
        ((wx1) this.b).V7();
    }

    @Override
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        cxc cxcVar = (cxc) this.b;
        d71 d71Var = (d71) this.c;
        if (!arrayList.isEmpty()) {
            cxcVar.a(new ix8((qh7) arrayList.get(0)));
        }
        d71Var.V(true);
    }

    @Override
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        e71 e71Var = (e71) this.b;
        e71Var.x = false;
        cn.r(e71Var.e);
        z61 z61Var = e71Var.n;
        e71Var.y = document;
        z61Var.setSticker(document);
        ((w3c) ((View) this.c)).setValueSticker(document);
        e71Var.n0(true);
    }

    @Override
    public final void h(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        qh7 qh7Var = (qh7) this.c;
        wx1 wx1Var = ((ms1) this.b).p;
        Bundle bundle = new Bundle();
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("report_reaction_message_id", qh7Var.i1());
        bundle.putLong("report_reaction_from_dialog_id", wx1Var.p6);
        wx1Var.presentFragment(new ProfileActivity(bundle, null));
        wx1Var.S5(true);
    }

    @Override
    public final void i(ye0 ye0Var) {
        ri1 ri1Var = (ri1) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        int ordinal = ye0Var.ordinal();
        if (ordinal != 0) {
            if (ordinal == 3) {
                vi1 vi1Var = ri1Var.a;
                if (user != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    e eVar = vi1Var.n;
                    if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                        eVar.presentFragment(new wx1(bundle));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        ri1Var.a(user);
    }

    @Override
    public final void j(Exception exc) {
        AtomicReference atomicReference = (AtomicReference) this.c;
        rk4.d("mlkit: failed to detect language in message");
        ((AtomicBoolean) this.b).set(false);
        if (atomicReference.get() != null) {
            ((Runnable) atomicReference.get()).run();
            atomicReference.set(null);
        }
    }

    @Override
    public final void onComplete(Object obj) {
        ux1 ux1Var = (ux1) this.b;
        pu7 pu7Var = (pu7) this.c;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = (Bitmap) pair.second;
            f64 f64Var = ux1Var.f;
            if (f64Var != null && longValue == f64Var.i(ux1Var.j ? 1 : 0) && bitmap != null) {
                pu7Var.I = bitmap;
                pu7Var.i();
            }
        }
    }

    @Override
    public final void p(boolean z) {
        long j = ((TLRPC.User) this.c).id;
        wx1 wx1Var = ((mt1) this.b).b;
        long j2 = wx1Var.w4;
        if (j != j2) {
            return;
        }
        wx1Var.Pa(j2, false);
    }

    @Override
    public final void q(Object obj) {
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
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error, long j) {
        l21 l21Var;
        l21 l21Var2;
        int i;
        g31 g31Var = (g31) this.b;
        m21 m21Var = (m21) this.c;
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
            l21Var2 = new l21(j, bArr, 0, i);
        } else {
            if (tLObject instanceof TLRPC.TL_upload_fileCdnRedirect) {
                l21Var = new l21(j, null, 1, 0);
            } else {
                String str = (tL_error == null || (str = tL_error.text) == null) ? "" : "";
                if (!str.startsWith("FLOOD_WAIT") && !"TIME_TOO_BIG".equals(str)) {
                    if ("GROUPCALL_JOIN_MISSING".equals(str)) {
                        l21Var2 = new l21(0L, null, 3, 0);
                    } else {
                        l21Var = new l21(j, null, 2, 0);
                    }
                } else {
                    l21Var = new l21(j, null, 1, 0);
                }
            }
            l21Var2 = l21Var;
        }
        g31Var.e.execute(new f31(m21Var, l21Var2, (byte) 0));
    }

    @Override
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        q92 q92Var = (q92) this.b;
        l17 l17Var = (l17) this.c;
        if (z && !z2 && l17Var.M && q92Var.d.m() == null) {
            if (q92Var.d.m() != null && !q92Var.d.m().isRecycled()) {
                q92Var.d.m().recycle();
                q92Var.d.f0(null);
            }
            q92Var.d.e0(Utilities.D(imageReceiver.m(), false));
        }
    }

    @Override
    public final boolean t(eq3 eq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, gjc gjcVar) {
        e91 e91Var = (e91) this.b;
        ArrayList arrayList2 = e91Var.c;
        ((eq3) this.c).finishFragment();
        v81 v81Var = null;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            boolean z3 = true;
            if (i4 >= arrayList.size()) {
                break;
            }
            int i5 = 0;
            while (true) {
                if (i5 < e91Var.d.size()) {
                    if (((v81) e91Var.d.get(i5)).a == ((ps7) arrayList.get(i4)).a) {
                        v81Var = (v81) e91Var.d.get(i5);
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
                if (e91Var.getMessagesController().n4.c(e91Var.e) == 2) {
                    i6 = 3;
                }
                ArrayList arrayList3 = e91Var.d;
                v81 v81Var2 = new v81(((ps7) arrayList.get(i4)).a, i6);
                arrayList3.add(v81Var2);
                v81Var = v81Var2;
            }
            i4++;
        }
        e91Var.getMessagesController().n4.h(e91Var.e, e91Var.d);
        e91Var.g0();
        if (v81Var != null) {
            int i7 = 0;
            while (true) {
                if (i7 < arrayList2.size()) {
                    if (((d91) arrayList2.get(i7)).c != null && ((d91) arrayList2.get(i7)).c.a == v81Var.a) {
                        i3 = i7;
                        break;
                    }
                    i7++;
                } else {
                    break;
                }
            }
            e91Var.b.B0(i3);
            cn.h3(new f31(e91Var, v81Var, (byte) 6), 150L);
        }
        return true;
    }

    @Override
    public final boolean v(eq3 eq3Var) {
        return false;
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                ((l71) obj2).m0((TL_account.TL_businessChatLink) obj);
                return;
            case 6:
                k31.q(((yi1) obj2).getParentActivity(), (String) obj, true);
                return;
            case 9:
                ((pj1) obj2).O0((TL_payments.connectedBotStarRef) obj);
                return;
            default:
                ((jl1) obj2).l0((TLRPC.Chat) obj);
                return;
        }
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public e31(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onError(Throwable th) {
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override
    public final void A(int i, Drawable drawable) {
    }
}
