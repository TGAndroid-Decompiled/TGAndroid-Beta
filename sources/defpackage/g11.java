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
public final class g11 implements RequestDelegateTimestamp, bkc, nd, ll3, tg9, s9, uc0, jd9, wg7, pj, k36, xc9, fa9, rj7, ResultCallback, co5, ke8, qr5, d32 {
    public final byte a;
    public final Object b;
    public final Object c;

    public g11(pg1 pg1Var, ld2 ld2Var, TLRPC.User user) {
        this.a = (byte) 7;
        this.b = pg1Var;
        this.c = user;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, t45 t45Var) {
        Location location;
        c62 c62Var = (c62) this.b;
        hvb hvbVar = (hvb) this.c;
        ImageView imageView = c62Var.J;
        Property property = View.TRANSLATION_Y;
        ImageView imageView2 = c62Var.j0;
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            c62Var.r0();
        }
        if (motionEvent.getAction() == 0) {
            AnimatorSet animatorSet = c62Var.s0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            c62Var.s0 = animatorSet2;
            animatorSet2.setDuration(200L);
            c62Var.s0.playTogether(ObjectAnimator.ofFloat(imageView2, property, c62Var.B0 - pl.M(10.0f)));
            c62Var.s0.start();
        } else if (motionEvent.getAction() == 1) {
            AnimatorSet animatorSet3 = c62Var.s0;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            c62Var.b0 = 0.0f;
            AnimatorSet animatorSet4 = new AnimatorSet();
            c62Var.s0 = animatorSet4;
            animatorSet4.setDuration(200L);
            c62Var.s0.playTogether(ObjectAnimator.ofFloat(imageView2, property, c62Var.B0));
            c62Var.s0.start();
        }
        if (motionEvent.getAction() == 2) {
            if (!c62Var.D0) {
                int i = lvb.lj;
                jwb.s(imageView, i, hvbVar, PorterDuff.Mode.MULTIPLY);
                imageView.setTag(Integer.valueOf(i));
                c62Var.D0 = true;
            }
            q45 q45Var = c62Var.V;
            if (q45Var != null && (location = c62Var.A0) != null) {
                location.setLatitude(((do5) q45Var.d().b).a);
                c62Var.A0.setLongitude(((do5) c62Var.V.d().b).b);
            }
            c62Var.f0.L(c62Var.A0);
        }
        return t45Var.a(motionEvent).booleanValue();
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        ((bw1) this.b).P8((Context) this.c, tL_error);
        return false;
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        m72 m72Var = (m72) this.b;
        ws6 ws6Var = (ws6) this.c;
        if (z && !z2 && ws6Var.M && m72Var.d.n() == null) {
            if (m72Var.d.n() != null && !m72Var.d.n().isRecycled()) {
                m72Var.d.n().recycle();
                m72Var.d.g0(null);
            }
            m72Var.d.f0(Utilities.D(imageReceiver.n(), false));
        }
    }

    @Override
    public final boolean c(int i, View view) {
        return ((oh1) this.b).I0((Context) this.c, view, i);
    }

    @Override
    public final void mo25call() {
        int i = CarAppNotificationBroadcastReceiver.a;
        ((IStartCarApp) this.b).startCarApp((Intent) this.c);
    }

    @Override
    public final void d(le8 le8Var) {
        int i;
        TLRPC.Chat chat;
        h72 h72Var = (h72) this.b;
        le8 le8Var2 = (le8) this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = h72Var.x;
        boolean z = chatAttachAlertPhotoLayout.H0;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        if (z) {
            byte b = w22Var.Z1;
            e eVar = w22Var.k1;
            if (b == 0 && !w22Var.I0) {
                int intValue = ((Integer) le8Var.getTag()).intValue();
                ws6 photoEntry = le8Var.getPhotoEntry();
                if (!chatAttachAlertPhotoLayout.m0(photoEntry)) {
                    HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                    boolean z2 = true;
                    if (hashMap.size() + 1 > chatAttachAlertPhotoLayout.y0()) {
                        new c41(w22Var.y2, chatAttachAlertPhotoLayout.c).t(pl.U2(ag6.G(eVar.getMessagesController().n4.s0.f(), "BusinessRepliesToastLimit", new Object[0])), null).j();
                        return;
                    }
                    boolean containsKey = hashMap.containsKey(Integer.valueOf(photoEntry.C));
                    boolean z3 = !containsKey;
                    int i2 = 2;
                    if (!containsKey && w22Var.W2 >= 0 && hashMap.size() >= w22Var.W2) {
                        if (w22Var.X2 && (eVar instanceof bw1) && (chat = ((bw1) eVar).e) != null && !ne2.N(chat) && chat.slowmode_enabled && chatAttachAlertPhotoLayout.a0 != 2) {
                            rj.L(chatAttachAlertPhotoLayout.getContext(), ag6.M0(2131744982, null), ag6.M0(2131744975, null), null, null, chatAttachAlertPhotoLayout.c).o();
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
                    if ((eVar instanceof bw1) && w22Var.X2) {
                        le8Var.c(i, z3, true);
                    } else {
                        le8Var.c(-1, z3, true);
                    }
                    chatAttachAlertPhotoLayout.e0(photoEntry, intValue);
                    h72 h72Var2 = chatAttachAlertPhotoLayout.M;
                    if (h72Var == h72Var2) {
                        h72 h72Var3 = chatAttachAlertPhotoLayout.S;
                        if (h72Var3.d && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
                            intValue++;
                        }
                        if (h72Var3.f && intValue >= chatAttachAlertPhotoLayout.Y0) {
                            intValue++;
                        }
                        h72Var3.g(intValue);
                    } else {
                        h72Var2.g(intValue);
                    }
                    if (!containsKey) {
                        i2 = 1;
                    }
                    w22Var.m1(i2);
                    le8Var2.setHasSpoiler(photoEntry.M);
                    le8Var2.setHighQuality(photoEntry.c());
                    long j = photoEntry.N;
                    if (hashMap.size() <= 1) {
                        z2 = false;
                    }
                    le8Var2.g(j, z2);
                }
            }
        }
    }

    @Override
    public final void e() {
        ((n25) this.c).g();
        ((bw1) this.b).P7();
    }

    @Override
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        fkc fkcVar = (fkc) this.b;
        e51 e51Var = (e51) this.c;
        if (!arrayList.isEmpty()) {
            fkcVar.a(new un8((e97) arrayList.get(0)));
        }
        e51Var.W(true);
    }

    @Override
    public final void g(boolean z) {
        long j = ((TLRPC.User) this.c).id;
        bw1 bw1Var = ((pr1) this.b).b;
        long j2 = bw1Var.s4;
        if (j != j2) {
            return;
        }
        bw1Var.Ha(j2, false);
    }

    @Override
    public final void h(Object obj, TLRPC.Document document, Boolean bool) {
        f51 f51Var = (f51) this.b;
        f51Var.x = false;
        pl.r(f51Var.e);
        a51 a51Var = f51Var.n;
        f51Var.y = document;
        a51Var.setSticker(document);
        ((dsb) ((View) this.c)).setValueSticker(document);
        f51Var.g0(true);
    }

    @Override
    public final void i(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        e97 e97Var = (e97) this.c;
        bw1 bw1Var = ((kq1) this.b).p;
        Bundle bundle = new Bundle();
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("report_reaction_message_id", e97Var.f1());
        bundle.putLong("report_reaction_from_dialog_id", bw1Var.l6);
        bw1Var.presentFragment(new ProfileActivity(bundle, null));
        bw1Var.M5(true);
    }

    @Override
    public final void j(cd0 cd0Var) {
        pg1 pg1Var = (pg1) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        int ordinal = cd0Var.ordinal();
        if (ordinal != 0) {
            if (ordinal == 3) {
                ug1 ug1Var = pg1Var.a;
                if (user != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    e eVar = ug1Var.n;
                    if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                        eVar.presentFragment(new bw1(bundle));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        pg1Var.a(user);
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
        ef4.d("mlkit: failed to detect language in message");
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
                l11.q(((xg1) obj2).getParentActivity(), (String) obj, true);
                return;
            case 9:
                ((oh1) obj2).G0((TL_payments.connectedBotStarRef) obj);
                return;
            default:
                ((hj1) obj2).g0((TLRPC.Chat) obj);
                return;
        }
    }

    @Override
    public final void onComplete(Object obj) {
        zv1 zv1Var = (zv1) this.b;
        yl7 yl7Var = (yl7) this.c;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = (Bitmap) pair.second;
            i14 i14Var = zv1Var.f;
            if (i14Var != null && longValue == i14Var.h(zv1Var.q ? 1 : 0) && bitmap != null) {
                yl7Var.I = bitmap;
                yl7Var.h();
            }
        }
    }

    @Override
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, f7c f7cVar) {
        c71 c71Var = (c71) this.b;
        ArrayList arrayList2 = c71Var.c;
        ((rl3) this.c).finishFragment();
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
                    if (((t61) c71Var.d.get(i6)).a == ((zj7) arrayList.get(i4)).a) {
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
                t61 t61Var2 = new t61(((zj7) arrayList.get(i4)).a, i5);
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
    public final boolean t(rl3 rl3Var) {
        return false;
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        e97 threadMessage;
        vba vbaVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 12:
                bw1 bw1Var = (bw1) obj2;
                bw1Var.getSendMessagesHelper().q0(iea.b((String) obj, bw1Var.l6, bw1Var.F5, bw1Var.m4, null, false, null, null, null, z, i, 0, null, false));
                bw1Var.a0.setFieldText("");
                bw1Var.D7(false);
                return;
            case 15:
                bw1 bw1Var2 = (bw1) obj2;
                bw1Var2.G6();
                kea.X(bw1Var2.getAccountInstance(), (Uri) obj, bw1Var2.l6, bw1Var2.F5, bw1Var2.m4, null, bw1Var2.H5, z, i, bw1Var2.X6());
                return;
            case 18:
                lv1 lv1Var = (lv1) obj2;
                e97 e97Var = (e97) obj;
                if (z) {
                    lv1Var.a.getMessagesController().t(e97Var.k.id, i, uh3.n(e97Var.k.peer_id), null, false);
                    return;
                }
                return;
            case 21:
                String str = (String) obj;
                ChatActivityEnterView chatActivityEnterView = ((uy1) obj2).a;
                long j = chatActivityEnterView.F3;
                e97 e97Var2 = chatActivityEnterView.I3;
                threadMessage = chatActivityEnterView.getThreadMessage();
                iea b2 = iea.b(str, j, e97Var2, threadMessage, null, false, null, null, null, z, i, i2, null, false);
                bw1 bw1Var3 = chatActivityEnterView.E3;
                if (bw1Var3 != null) {
                    vbaVar = bw1Var3.X6();
                } else {
                    vbaVar = null;
                }
                b2.K = vbaVar;
                b2.O = chatActivityEnterView.p7;
                kea.B(chatActivityEnterView.R).q0(b2);
                chatActivityEnterView.setFieldText("");
                chatActivityEnterView.n0.c();
                dy1 dy1Var = chatActivityEnterView.K0;
                chatActivityEnterView.p7 = 0L;
                dy1Var.setEffect(0L);
                return;
            case 23:
                ((yz1) obj2).M((yi4) obj, z, i, i2);
                return;
            default:
                o82 o82Var = (o82) obj2;
                View view = (View) obj;
                if (z) {
                    o82Var.k0 = i;
                    o82Var.j0 = 0;
                    if (view instanceof dsb) {
                        o82Var.i0((dsb) view, true);
                        return;
                    } else {
                        o82Var.K.g(o82Var.U0);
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
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override
    public final void onError(Throwable th) {
    }

    @Override
    public final void z0(int i, Drawable drawable) {
    }
}
