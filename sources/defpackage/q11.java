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
public final class q11 implements RequestDelegateTimestamp, tkc, ud, ul3, yh9, t9, ed0, oe9, wh7, ak, s46, be9, lb9, qk7, ResultCallback, lp5, nf8, at5, i32 {
    public final byte a;
    public final Object b;
    public final Object c;

    public q11(xg1 xg1Var, td2 td2Var, TLRPC.User user) {
        this.a = (byte) 7;
        this.b = xg1Var;
        this.c = user;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, d65 d65Var) {
        Location location;
        i62 i62Var = (i62) this.b;
        ewb ewbVar = (ewb) this.c;
        ImageView imageView = i62Var.J;
        Property property = View.TRANSLATION_Y;
        ImageView imageView2 = i62Var.j0;
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            i62Var.r0();
        }
        if (motionEvent.getAction() == 0) {
            AnimatorSet animatorSet = i62Var.s0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            i62Var.s0 = animatorSet2;
            animatorSet2.setDuration(200L);
            i62Var.s0.playTogether(ObjectAnimator.ofFloat(imageView2, property, i62Var.B0 - am.M(10.0f)));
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
                int i = jwb.jj;
                hxb.s(imageView, i, ewbVar, PorterDuff.Mode.MULTIPLY);
                imageView.setTag(Integer.valueOf(i));
                i62Var.D0 = true;
            }
            a65 a65Var = i62Var.V;
            if (a65Var != null && (location = i62Var.A0) != null) {
                location.setLatitude(((mp5) a65Var.d().b).a);
                i62Var.A0.setLongitude(((mp5) i62Var.V.d().b).b);
            }
            i62Var.f0.L(i62Var.A0);
        }
        return d65Var.a(motionEvent).booleanValue();
    }

    @Override
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        s72 s72Var = (s72) this.b;
        vt6 vt6Var = (vt6) this.c;
        if (z && !z2 && vt6Var.M && s72Var.d.n() == null) {
            if (s72Var.d.n() != null && !s72Var.d.n().isRecycled()) {
                s72Var.d.n().recycle();
                s72Var.d.g0(null);
            }
            s72Var.d.f0(Utilities.D(imageReceiver.n(), false));
        }
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        ((hw1) this.b).Q8((Context) this.c, tL_error);
        return false;
    }

    @Override
    public final void c(of8 of8Var) {
        int i;
        TLRPC.Chat chat;
        n72 n72Var = (n72) this.b;
        of8 of8Var2 = (of8) this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = n72Var.x;
        boolean z = chatAttachAlertPhotoLayout.H0;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        if (z) {
            byte b = b32Var.Z1;
            e eVar = b32Var.k1;
            if (b == 0 && !b32Var.I0) {
                int intValue = ((Integer) of8Var.getTag()).intValue();
                vt6 photoEntry = of8Var.getPhotoEntry();
                if (!chatAttachAlertPhotoLayout.m0(photoEntry)) {
                    HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                    boolean z2 = true;
                    if (hashMap.size() + 1 > chatAttachAlertPhotoLayout.y0()) {
                        new m41(b32Var.y2, chatAttachAlertPhotoLayout.c).t(am.V2(jh6.G(eVar.getMessagesController().n4.s0.f(), "BusinessRepliesToastLimit", new Object[0])), null).j();
                        return;
                    }
                    boolean containsKey = hashMap.containsKey(Integer.valueOf(photoEntry.C));
                    boolean z3 = !containsKey;
                    int i2 = 2;
                    if (!containsKey && b32Var.W2 >= 0 && hashMap.size() >= b32Var.W2) {
                        if (b32Var.X2 && (eVar instanceof hw1) && (chat = ((hw1) eVar).e) != null && !ve2.N(chat) && chat.slowmode_enabled && chatAttachAlertPhotoLayout.a0 != 2) {
                            ck.L(chatAttachAlertPhotoLayout.getContext(), jh6.M0(2131744960, null), jh6.M0(2131744953, null), null, null, chatAttachAlertPhotoLayout.c).o();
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
                    if ((eVar instanceof hw1) && b32Var.X2) {
                        of8Var.c(i, z3, true);
                    } else {
                        of8Var.c(-1, z3, true);
                    }
                    chatAttachAlertPhotoLayout.e0(photoEntry, intValue);
                    n72 n72Var2 = chatAttachAlertPhotoLayout.M;
                    if (n72Var == n72Var2) {
                        n72 n72Var3 = chatAttachAlertPhotoLayout.S;
                        if (n72Var3.d && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
                            intValue++;
                        }
                        if (n72Var3.f && intValue >= chatAttachAlertPhotoLayout.Y0) {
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
                    of8Var2.setHasSpoiler(photoEntry.M);
                    of8Var2.setHighQuality(photoEntry.c());
                    long j = photoEntry.N;
                    if (hashMap.size() <= 1) {
                        z2 = false;
                    }
                    of8Var2.g(j, z2);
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
        return ((wh1) this.b).J0((Context) this.c, view, i);
    }

    @Override
    public final void e() {
        ((y35) this.c).g();
        ((hw1) this.b).Q7();
    }

    @Override
    public final void f(boolean z) {
        long j = ((TLRPC.User) this.c).id;
        hw1 hw1Var = ((yr1) this.b).b;
        long j2 = hw1Var.s4;
        if (j != j2) {
            return;
        }
        hw1Var.Ia(j2, false);
    }

    @Override
    public final void g(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        xkc xkcVar = (xkc) this.b;
        o51 o51Var = (o51) this.c;
        if (!arrayList.isEmpty()) {
            xkcVar.a(new yo8((ca7) arrayList.get(0)));
        }
        o51Var.W(true);
    }

    @Override
    public final void h(md0 md0Var) {
        xg1 xg1Var = (xg1) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        int ordinal = md0Var.ordinal();
        if (ordinal != 0) {
            if (ordinal == 3) {
                ch1 ch1Var = xg1Var.a;
                if (user != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    e eVar = ch1Var.n;
                    if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                        eVar.presentFragment(new hw1(bundle));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        xg1Var.a(user);
    }

    @Override
    public final void i(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        ca7 ca7Var = (ca7) this.c;
        hw1 hw1Var = ((tq1) this.b).p;
        Bundle bundle = new Bundle();
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("report_reaction_message_id", ca7Var.f1());
        bundle.putLong("report_reaction_from_dialog_id", hw1Var.l6);
        hw1Var.presentFragment(new ProfileActivity(bundle, null));
        hw1Var.N5(true);
    }

    @Override
    public final void k(Object obj, TLRPC.Document document, Boolean bool) {
        p51 p51Var = (p51) this.b;
        p51Var.x = false;
        am.r(p51Var.e);
        k51 k51Var = p51Var.n;
        p51Var.y = document;
        k51Var.setSticker(document);
        ((btb) ((View) this.c)).setValueSticker(document);
        p51Var.h0(true);
    }

    @Override
    public final void n(Object obj) {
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
    public final void onComplete(Object obj) {
        fw1 fw1Var = (fw1) this.b;
        xm7 xm7Var = (xm7) this.c;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = (Bitmap) pair.second;
            p14 p14Var = fw1Var.f;
            if (p14Var != null && longValue == p14Var.h(fw1Var.q ? 1 : 0) && bitmap != null) {
                xm7Var.I = bitmap;
                xm7Var.h();
            }
        }
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                ((w51) obj2).g0((TL_account.TL_businessChatLink) obj);
                return;
            case 6:
                v11.q(((fh1) obj2).getParentActivity(), (String) obj, true);
                return;
            case 9:
                ((wh1) obj2).H0((TL_payments.connectedBotStarRef) obj);
                return;
            default:
                ((pj1) obj2).f0((TLRPC.Chat) obj);
                return;
        }
    }

    @Override
    public final void r(Exception exc) {
        AtomicReference atomicReference = (AtomicReference) this.c;
        lf4.d("mlkit: failed to detect language in message");
        ((AtomicBoolean) this.b).set(false);
        if (atomicReference.get() != null) {
            ((Runnable) atomicReference.get()).run();
            atomicReference.set(null);
        }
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
    public final void s(int i, int i2, boolean z) {
        ca7 threadMessage;
        tca tcaVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 12:
                hw1 hw1Var = (hw1) obj2;
                hw1Var.getSendMessagesHelper().q0(gfa.b((String) obj, hw1Var.l6, hw1Var.F5, hw1Var.m4, null, false, null, null, null, z, i, 0, null, false));
                hw1Var.a0.setFieldText("");
                hw1Var.E7(false);
                return;
            case 15:
                hw1 hw1Var2 = (hw1) obj2;
                hw1Var2.H6();
                ifa.X(hw1Var2.getAccountInstance(), (Uri) obj, hw1Var2.l6, hw1Var2.F5, hw1Var2.m4, null, hw1Var2.H5, z, i, hw1Var2.Y6());
                return;
            case 18:
                rv1 rv1Var = (rv1) obj2;
                ca7 ca7Var = (ca7) obj;
                if (z) {
                    rv1Var.a.getMessagesController().t(ca7Var.k.id, i, fi3.n(ca7Var.k.peer_id), null, false);
                    return;
                }
                return;
            case 21:
                String str = (String) obj;
                ChatActivityEnterView chatActivityEnterView = ((zy1) obj2).a;
                long j = chatActivityEnterView.F3;
                ca7 ca7Var2 = chatActivityEnterView.I3;
                threadMessage = chatActivityEnterView.getThreadMessage();
                gfa b2 = gfa.b(str, j, ca7Var2, threadMessage, null, false, null, null, null, z, i, i2, null, false);
                hw1 hw1Var3 = chatActivityEnterView.E3;
                if (hw1Var3 != null) {
                    tcaVar = hw1Var3.Y6();
                } else {
                    tcaVar = null;
                }
                b2.K = tcaVar;
                b2.O = chatActivityEnterView.n7;
                ifa.B(chatActivityEnterView.R).q0(b2);
                chatActivityEnterView.setFieldText("");
                chatActivityEnterView.n0.c();
                jy1 jy1Var = chatActivityEnterView.K0;
                chatActivityEnterView.n7 = 0L;
                jy1Var.setEffect(0L);
                return;
            case 23:
                ((d02) obj2).M((dd3) obj, z, i, i2);
                return;
            default:
                v82 v82Var = (v82) obj2;
                View view = (View) obj;
                if (z) {
                    v82Var.k0 = i;
                    v82Var.j0 = 0;
                    if (view instanceof btb) {
                        v82Var.i0((btb) view, true);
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
    public final boolean t(am3 am3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, z7c z7cVar) {
        m71 m71Var = (m71) this.b;
        ArrayList arrayList2 = m71Var.c;
        ((am3) this.c).finishFragment();
        d71 d71Var = null;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            boolean z3 = true;
            if (i4 >= arrayList.size()) {
                break;
            }
            int i5 = 0;
            while (true) {
                if (i5 < m71Var.d.size()) {
                    if (((d71) m71Var.d.get(i5)).a == ((yk7) arrayList.get(i4)).a) {
                        d71Var = (d71) m71Var.d.get(i5);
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
                if (m71Var.getMessagesController().k4.c(m71Var.e) == 2) {
                    i6 = 3;
                }
                ArrayList arrayList3 = m71Var.d;
                d71 d71Var2 = new d71(((yk7) arrayList.get(i4)).a, i6);
                arrayList3.add(d71Var2);
                d71Var = d71Var2;
            }
            i4++;
        }
        m71Var.getMessagesController().k4.h(m71Var.e, m71Var.d);
        m71Var.a0();
        if (d71Var != null) {
            int i7 = 0;
            while (true) {
                if (i7 < arrayList2.size()) {
                    if (((l71) arrayList2.get(i7)).c != null && ((l71) arrayList2.get(i7)).c.a == d71Var.a) {
                        i3 = i7;
                        break;
                    }
                    i7++;
                } else {
                    break;
                }
            }
            m71Var.b.z0(i3);
            am.g3(new i41(m71Var, d71Var, (byte) 4), 150L);
        }
        return true;
    }

    @Override
    public final boolean u(am3 am3Var) {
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
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override
    public final void onError(Throwable th) {
    }

    @Override
    public final void y0(int i, Drawable drawable) {
    }
}
