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
public final class g11 implements RequestDelegateTimestamp, mic, nd, ml3, of9, r9, uc0, cc9, mg7, pj, b36, pb9, x89, gj7, ResultCallback, vn5, cd8, jr5, e32 {
    public final byte a;
    public final Object b;
    public final Object c;

    public g11(qg1 qg1Var, md2 md2Var, TLRPC.User user) {
        this.a = (byte) 7;
        this.b = qg1Var;
        this.c = user;
    }

    @Override
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        n72 n72Var = (n72) this.b;
        ms6 ms6Var = (ms6) this.c;
        if (z && !z2 && ms6Var.M && n72Var.d.n() == null) {
            if (n72Var.d.n() != null && !n72Var.d.n().isRecycled()) {
                n72Var.d.n().recycle();
                n72Var.d.g0(null);
            }
            n72Var.d.f0(Utilities.D(imageReceiver.n(), false));
        }
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, l45 l45Var) {
        Location location;
        d62 d62Var = (d62) this.b;
        stb stbVar = (stb) this.c;
        ImageView imageView = d62Var.J;
        Property property = View.TRANSLATION_Y;
        ImageView imageView2 = d62Var.j0;
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            d62Var.r0();
        }
        if (motionEvent.getAction() == 0) {
            AnimatorSet animatorSet = d62Var.s0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            d62Var.s0 = animatorSet2;
            animatorSet2.setDuration(200L);
            d62Var.s0.playTogether(ObjectAnimator.ofFloat(imageView2, property, d62Var.B0 - pl.M(10.0f)));
            d62Var.s0.start();
        } else if (motionEvent.getAction() == 1) {
            AnimatorSet animatorSet3 = d62Var.s0;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            d62Var.b0 = 0.0f;
            AnimatorSet animatorSet4 = new AnimatorSet();
            d62Var.s0 = animatorSet4;
            animatorSet4.setDuration(200L);
            d62Var.s0.playTogether(ObjectAnimator.ofFloat(imageView2, property, d62Var.B0));
            d62Var.s0.start();
        }
        if (motionEvent.getAction() == 2) {
            if (!d62Var.D0) {
                int i = wtb.lj;
                uub.s(imageView, i, stbVar, PorterDuff.Mode.MULTIPLY);
                imageView.setTag(Integer.valueOf(i));
                d62Var.D0 = true;
            }
            i45 i45Var = d62Var.V;
            if (i45Var != null && (location = d62Var.A0) != null) {
                location.setLatitude(((wn5) i45Var.d().b).a);
                d62Var.A0.setLongitude(((wn5) d62Var.V.d().b).b);
            }
            d62Var.f0.L(d62Var.A0);
        }
        return l45Var.a(motionEvent).booleanValue();
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        ((cw1) this.b).P8((Context) this.c, tL_error);
        return false;
    }

    @Override
    public final boolean c(int i, View view) {
        return ((ph1) this.b).I0((Context) this.c, view, i);
    }

    @Override
    public final void mo19call() {
        int i = CarAppNotificationBroadcastReceiver.a;
        ((IStartCarApp) this.b).startCarApp((Intent) this.c);
    }

    @Override
    public final void d(dd8 dd8Var) {
        int i;
        TLRPC.Chat chat;
        i72 i72Var = (i72) this.b;
        dd8 dd8Var2 = (dd8) this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = i72Var.x;
        boolean z = chatAttachAlertPhotoLayout.H0;
        x22 x22Var = chatAttachAlertPhotoLayout.d;
        if (z) {
            byte b = x22Var.Z1;
            e eVar = x22Var.k1;
            if (b == 0 && !x22Var.I0) {
                int intValue = ((Integer) dd8Var.getTag()).intValue();
                ms6 photoEntry = dd8Var.getPhotoEntry();
                if (!chatAttachAlertPhotoLayout.m0(photoEntry)) {
                    HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                    boolean z2 = true;
                    if (hashMap.size() + 1 > chatAttachAlertPhotoLayout.y0()) {
                        new c41(x22Var.y2, chatAttachAlertPhotoLayout.c).t(pl.U2(qf6.G(eVar.getMessagesController().n4.r0.f(), "BusinessRepliesToastLimit", new Object[0])), null).j();
                        return;
                    }
                    boolean containsKey = hashMap.containsKey(Integer.valueOf(photoEntry.C));
                    boolean z3 = !containsKey;
                    int i2 = 2;
                    if (!containsKey && x22Var.W2 >= 0 && hashMap.size() >= x22Var.W2) {
                        if (x22Var.X2 && (eVar instanceof cw1) && (chat = ((cw1) eVar).e) != null && !oe2.N(chat) && chat.slowmode_enabled && chatAttachAlertPhotoLayout.a0 != 2) {
                            rj.L(chatAttachAlertPhotoLayout.getContext(), qf6.M0(2131745022, null), qf6.M0(2131745015, null), null, null, chatAttachAlertPhotoLayout.c).o();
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
                    if ((eVar instanceof cw1) && x22Var.X2) {
                        dd8Var.c(i, z3, true);
                    } else {
                        dd8Var.c(-1, z3, true);
                    }
                    chatAttachAlertPhotoLayout.e0(photoEntry, intValue);
                    i72 i72Var2 = chatAttachAlertPhotoLayout.M;
                    if (i72Var == i72Var2) {
                        i72 i72Var3 = chatAttachAlertPhotoLayout.S;
                        if (i72Var3.d && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
                            intValue++;
                        }
                        if (i72Var3.f && intValue >= chatAttachAlertPhotoLayout.Y0) {
                            intValue++;
                        }
                        i72Var3.g(intValue);
                    } else {
                        i72Var2.g(intValue);
                    }
                    if (!containsKey) {
                        i2 = 1;
                    }
                    x22Var.m1(i2);
                    dd8Var2.setHasSpoiler(photoEntry.M);
                    dd8Var2.setHighQuality(photoEntry.c());
                    long j = photoEntry.N;
                    if (hashMap.size() <= 1) {
                        z2 = false;
                    }
                    dd8Var2.g(j, z2);
                }
            }
        }
    }

    @Override
    public final void e() {
        ((f25) this.c).g();
        ((cw1) this.b).P7();
    }

    @Override
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        qic qicVar = (qic) this.b;
        e51 e51Var = (e51) this.c;
        if (!arrayList.isEmpty()) {
            qicVar.a(new nm8((u87) arrayList.get(0)));
        }
        e51Var.W(true);
    }

    @Override
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        f51 f51Var = (f51) this.b;
        f51Var.x = false;
        pl.r(f51Var.e);
        a51 a51Var = f51Var.n;
        f51Var.y = document;
        a51Var.setSticker(document);
        ((qqb) ((View) this.c)).setValueSticker(document);
        f51Var.g0(true);
    }

    @Override
    public final void h(Object obj) {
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
    public final void i(boolean z) {
        long j = ((TLRPC.User) this.c).id;
        cw1 cw1Var = ((qr1) this.b).b;
        long j2 = cw1Var.s4;
        if (j != j2) {
            return;
        }
        cw1Var.Ha(j2, false);
    }

    @Override
    public final void j(cd0 cd0Var) {
        qg1 qg1Var = (qg1) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        int ordinal = cd0Var.ordinal();
        if (ordinal != 0) {
            if (ordinal == 3) {
                vg1 vg1Var = qg1Var.a;
                if (user != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    e eVar = vg1Var.n;
                    if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                        eVar.presentFragment(new cw1(bundle));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        qg1Var.a(user);
    }

    @Override
    public final void k(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        u87 u87Var = (u87) this.c;
        cw1 cw1Var = ((lq1) this.b).p;
        Bundle bundle = new Bundle();
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("report_reaction_message_id", u87Var.f1());
        bundle.putLong("report_reaction_from_dialog_id", cw1Var.l6);
        cw1Var.presentFragment(new ProfileActivity(bundle, null));
        cw1Var.M5(true);
    }

    @Override
    public final void l(Exception exc) {
        AtomicReference atomicReference = (AtomicReference) this.c;
        ve4.d("mlkit: failed to detect language in message");
        ((AtomicBoolean) this.b).set(false);
        if (atomicReference.get() != null) {
            ((Runnable) atomicReference.get()).run();
            atomicReference.set(null);
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                ((m51) obj2).f0((TL_account.TL_businessChatLink) obj);
                return;
            case 6:
                l11.q(((yg1) obj2).getParentActivity(), (String) obj, true);
                return;
            case 9:
                ((ph1) obj2).G0((TL_payments.connectedBotStarRef) obj);
                return;
            default:
                ((ij1) obj2).g0((TLRPC.Chat) obj);
                return;
        }
    }

    @Override
    public final void onComplete(Object obj) {
        aw1 aw1Var = (aw1) this.b;
        nl7 nl7Var = (nl7) this.c;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = (Bitmap) pair.second;
            i14 i14Var = aw1Var.f;
            if (i14Var != null && longValue == i14Var.h(aw1Var.q ? 1 : 0) && bitmap != null) {
                nl7Var.I = bitmap;
                nl7Var.h();
            }
        }
    }

    @Override
    public final boolean r(sl3 sl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r5c r5cVar) {
        c71 c71Var = (c71) this.b;
        ArrayList arrayList2 = c71Var.c;
        ((sl3) this.c).finishFragment();
        t61 t61Var = null;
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
                if (i6 < c71Var.d.size()) {
                    if (((t61) c71Var.d.get(i6)).a == ((oj7) arrayList.get(i4)).a) {
                        t61Var = (t61) c71Var.d.get(i6);
                        break;
                    }
                    i6++;
                } else {
                    z3 = false;
                    break;
                }
            }
            if (!z3) {
                if (c71Var.getMessagesController().k4.c(c71Var.e) != 2) {
                    i5 = 2;
                }
                ArrayList arrayList3 = c71Var.d;
                t61 t61Var2 = new t61(((oj7) arrayList.get(i4)).a, i5);
                arrayList3.add(t61Var2);
                t61Var = t61Var2;
            }
            i4++;
        }
        c71Var.getMessagesController().k4.h(c71Var.e, c71Var.d);
        c71Var.Z();
        if (t61Var != null) {
            int i7 = 0;
            while (true) {
                if (i7 < arrayList2.size()) {
                    if (((b71) arrayList2.get(i7)).c != null && ((b71) arrayList2.get(i7)).c.a == t61Var.a) {
                        i3 = i7;
                        break;
                    }
                    i7++;
                } else {
                    break;
                }
            }
            c71Var.b.z0(i3);
            pl.f3(new y31(c71Var, t61Var, (byte) 3), 150L);
        }
        return true;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error, long j) {
        n01 n01Var;
        n01 n01Var2;
        int i;
        h11 h11Var = (h11) this.b;
        o01 o01Var = (o01) this.c;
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
            n01Var2 = new n01(j, bArr, 0, i);
        } else {
            if (tLObject instanceof TLRPC.TL_upload_fileCdnRedirect) {
                n01Var = new n01(j, null, 1, 0);
            } else {
                String str = (tL_error == null || (str = tL_error.text) == null) ? "" : "";
                if (!str.startsWith("FLOOD_WAIT") && !"TIME_TOO_BIG".equals(str)) {
                    if ("GROUPCALL_JOIN_MISSING".equals(str)) {
                        n01Var2 = new n01(0L, null, 3, 0);
                    } else {
                        n01Var = new n01(j, null, 2, 0);
                    }
                } else {
                    n01Var = new n01(j, null, 1, 0);
                }
            }
            n01Var2 = n01Var;
        }
        h11Var.e.execute(new x30(o01Var, n01Var2, (byte) 27));
    }

    @Override
    public final boolean t(sl3 sl3Var) {
        return false;
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        u87 threadMessage;
        naa naaVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 12:
                cw1 cw1Var = (cw1) obj2;
                cw1Var.getSendMessagesHelper().q0(bda.b((String) obj, cw1Var.l6, cw1Var.F5, cw1Var.m4, null, false, null, null, null, z, i, 0, null, false));
                cw1Var.a0.setFieldText("");
                cw1Var.D7(false);
                return;
            case 15:
                cw1 cw1Var2 = (cw1) obj2;
                cw1Var2.G6();
                dda.X(cw1Var2.getAccountInstance(), (Uri) obj, cw1Var2.l6, cw1Var2.F5, cw1Var2.m4, null, cw1Var2.H5, z, i, cw1Var2.X6());
                return;
            case 18:
                mv1 mv1Var = (mv1) obj2;
                u87 u87Var = (u87) obj;
                if (z) {
                    mv1Var.a.getMessagesController().t(u87Var.k.id, i, vh3.n(u87Var.k.peer_id), null, false);
                    return;
                }
                return;
            case 21:
                String str = (String) obj;
                ChatActivityEnterView chatActivityEnterView = ((vy1) obj2).a;
                long j = chatActivityEnterView.F3;
                u87 u87Var2 = chatActivityEnterView.I3;
                threadMessage = chatActivityEnterView.getThreadMessage();
                bda b2 = bda.b(str, j, u87Var2, threadMessage, null, false, null, null, null, z, i, i2, null, false);
                cw1 cw1Var3 = chatActivityEnterView.E3;
                if (cw1Var3 != null) {
                    naaVar = cw1Var3.X6();
                } else {
                    naaVar = null;
                }
                b2.K = naaVar;
                b2.O = chatActivityEnterView.p7;
                dda.B(chatActivityEnterView.R).q0(b2);
                chatActivityEnterView.setFieldText("");
                chatActivityEnterView.n0.c();
                ey1 ey1Var = chatActivityEnterView.K0;
                chatActivityEnterView.p7 = 0L;
                ey1Var.setEffect(0L);
                return;
            case 23:
                ((zz1) obj2).M((do4) obj, z, i, i2);
                return;
            default:
                p82 p82Var = (p82) obj2;
                View view = (View) obj;
                if (z) {
                    p82Var.k0 = i;
                    p82Var.j0 = 0;
                    if (view instanceof qqb) {
                        p82Var.i0((qqb) view, true);
                        return;
                    } else {
                        p82Var.K.g(p82Var.U0);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public g11(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onError(Throwable th) {
    }

    @Override
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override
    public final void H(int i, Drawable drawable) {
    }
}
