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
public final class g31 implements RequestDelegateTimestamp, gyc, we, aq3, ur9, u9, qe0, ko9, bq7, cl, gc6, yn9, il9, vs7, ResultCallback, kw5, xo8, b06, h52 {
    public final byte a;
    public final Object b;
    public final Object c;

    public g31(ti1 ti1Var, eg2 eg2Var, TLRPC.User user) {
        this.a = (byte) 7;
        this.b = ti1Var;
        this.c = user;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        fi7 threadMessage;
        pna pnaVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 12:
                yx1 yx1Var = (yx1) obj2;
                yx1Var.getSendMessagesHelper().q0(cqa.b((String) obj, yx1Var.p6, yx1Var.J5, yx1Var.q4, null, false, null, null, null, z, i, 0, null, false));
                yx1Var.e0.setFieldText("");
                yx1Var.J7(false);
                return;
            case 15:
                yx1 yx1Var2 = (yx1) obj2;
                yx1Var2.N6();
                eqa.X(yx1Var2.getAccountInstance(), (Uri) obj, yx1Var2.p6, yx1Var2.J5, yx1Var2.q4, null, yx1Var2.L5, z, i, yx1Var2.e7());
                return;
            case 18:
                ix1 ix1Var = (ix1) obj2;
                fi7 fi7Var = (fi7) obj;
                if (z) {
                    ix1Var.a.getMessagesController().t(fi7Var.k.id, i, km3.n(fi7Var.k.peer_id), null, false);
                    return;
                }
                return;
            case 21:
                String str = (String) obj;
                ChatActivityEnterView chatActivityEnterView = ((v02) obj2).a;
                long j = chatActivityEnterView.I3;
                fi7 fi7Var2 = chatActivityEnterView.L3;
                threadMessage = chatActivityEnterView.getThreadMessage();
                cqa b2 = cqa.b(str, j, fi7Var2, threadMessage, null, false, null, null, null, z, i, i2, null, false);
                yx1 yx1Var3 = chatActivityEnterView.H3;
                if (yx1Var3 != null) {
                    pnaVar = yx1Var3.e7();
                } else {
                    pnaVar = null;
                }
                b2.K = pnaVar;
                b2.Q = chatActivityEnterView.G8;
                eqa.B(chatActivityEnterView.U).q0(b2);
                chatActivityEnterView.setFieldText("");
                chatActivityEnterView.q0.c();
                e02 e02Var = chatActivityEnterView.N0;
                chatActivityEnterView.G8 = 0L;
                e02Var.setEffect(0L);
                return;
            case 23:
                ((z12) obj2).M((oo4) obj, z, i, i2);
                return;
            default:
                va2 va2Var = (va2) obj2;
                View view = (View) obj;
                if (z) {
                    va2Var.n0 = i;
                    va2Var.m0 = 0;
                    if (view instanceof c5c) {
                        va2Var.i0((c5c) view, true);
                        return;
                    } else {
                        va2Var.N.g(va2Var.X0);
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
    public final boolean a(MotionEvent motionEvent, vc5 vc5Var) {
        Location location;
        h82 h82Var = (h82) this.b;
        h8c h8cVar = (h8c) this.c;
        ImageView imageView = h82Var.M;
        Property property = View.TRANSLATION_Y;
        ImageView imageView2 = h82Var.m0;
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            h82Var.r0();
        }
        if (motionEvent.getAction() == 0) {
            AnimatorSet animatorSet = h82Var.v0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            h82Var.v0 = animatorSet2;
            animatorSet2.setDuration(200L);
            h82Var.v0.playTogether(ObjectAnimator.ofFloat(imageView2, property, h82Var.E0 - cn.M(10.0f)));
            h82Var.v0.start();
        } else if (motionEvent.getAction() == 1) {
            AnimatorSet animatorSet3 = h82Var.v0;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            h82Var.e0 = 0.0f;
            AnimatorSet animatorSet4 = new AnimatorSet();
            h82Var.v0 = animatorSet4;
            animatorSet4.setDuration(200L);
            h82Var.v0.playTogether(ObjectAnimator.ofFloat(imageView2, property, h82Var.E0));
            h82Var.v0.start();
        }
        if (motionEvent.getAction() == 2) {
            if (!h82Var.G0) {
                int i = l8c.dj;
                n9c.s(imageView, i, h8cVar, PorterDuff.Mode.MULTIPLY);
                imageView.setTag(Integer.valueOf(i));
                h82Var.G0 = true;
            }
            sc5 sc5Var = h82Var.b0;
            if (sc5Var != null && (location = h82Var.D0) != null) {
                location.setLatitude(((lw5) sc5Var.d().b).a);
                h82Var.D0.setLongitude(((lw5) h82Var.b0.d().b).b);
            }
            h82Var.i0.L(h82Var.D0);
        }
        return vc5Var.a(motionEvent).booleanValue();
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        ((yx1) this.b).W8((Context) this.c, tL_error);
        return false;
    }

    @Override
    public final void c(yo8 yo8Var) {
        int i;
        TLRPC.Chat chat;
        n92 n92Var = (n92) this.b;
        yo8 yo8Var2 = (yo8) this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = n92Var.y;
        boolean z = chatAttachAlertPhotoLayout.K0;
        a52 a52Var = chatAttachAlertPhotoLayout.d;
        if (z) {
            byte b = a52Var.c2;
            e eVar = a52Var.n1;
            if (b == 0 && !a52Var.L0) {
                int intValue = ((Integer) yo8Var.getTag()).intValue();
                a27 photoEntry = yo8Var.getPhotoEntry();
                if (!chatAttachAlertPhotoLayout.n0(photoEntry)) {
                    HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                    boolean z2 = true;
                    if (hashMap.size() + 1 > chatAttachAlertPhotoLayout.E0()) {
                        new d61(a52Var.B2, chatAttachAlertPhotoLayout.c).t(cn.W2(xo6.G(eVar.getMessagesController().r4.x0.f(), "BusinessRepliesToastLimit", new Object[0])), null).j();
                        return;
                    }
                    boolean containsKey = hashMap.containsKey(Integer.valueOf(photoEntry.C));
                    boolean z3 = !containsKey;
                    int i2 = 2;
                    if (!containsKey && a52Var.Z2 >= 0 && hashMap.size() >= a52Var.Z2) {
                        if (a52Var.a3 && (eVar instanceof yx1) && (chat = ((yx1) eVar).e) != null && !hh2.N(chat) && chat.slowmode_enabled && chatAttachAlertPhotoLayout.d0 != 2) {
                            el.L(chatAttachAlertPhotoLayout.getContext(), xo6.M0(2131744834, null), xo6.M0(2131744827, null), null, null, chatAttachAlertPhotoLayout.c).o();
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
                    if ((eVar instanceof yx1) && a52Var.a3) {
                        yo8Var.e(i, z3, true);
                    } else {
                        yo8Var.e(-1, z3, true);
                    }
                    chatAttachAlertPhotoLayout.e0(photoEntry, intValue);
                    n92 n92Var2 = chatAttachAlertPhotoLayout.P;
                    if (n92Var == n92Var2) {
                        n92 n92Var3 = chatAttachAlertPhotoLayout.V;
                        if (n92Var3.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
                            intValue++;
                        }
                        if (n92Var3.f && intValue >= chatAttachAlertPhotoLayout.a1) {
                            intValue++;
                        }
                        n92Var3.g(intValue);
                    } else {
                        n92Var2.g(intValue);
                    }
                    if (!containsKey) {
                        i2 = 1;
                    }
                    a52Var.m1(i2);
                    yo8Var2.setHasSpoiler(photoEntry.M);
                    yo8Var2.setHighQuality(photoEntry.c());
                    long j = photoEntry.N;
                    if (hashMap.size() <= 1) {
                        z2 = false;
                    }
                    yo8Var2.j(j, z2);
                }
            }
        }
    }

    @Override
    public final void mo15call() {
        int i = CarAppNotificationBroadcastReceiver.a;
        ((IStartCarApp) this.b).startCarApp((Intent) this.c);
    }

    @Override
    public final boolean d(int i, View view) {
        return ((rj1) this.b).Q0((Context) this.c, view, i);
    }

    @Override
    public final void e() {
        ((ka5) this.c).g();
        ((yx1) this.b).V7();
    }

    @Override
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        kyc kycVar = (kyc) this.b;
        f71 f71Var = (f71) this.c;
        if (!arrayList.isEmpty()) {
            kycVar.a(new iy8((fi7) arrayList.get(0)));
        }
        f71Var.V(true);
    }

    @Override
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        g71 g71Var = (g71) this.b;
        g71Var.x = false;
        cn.r(g71Var.e);
        b71 b71Var = g71Var.n;
        g71Var.y = document;
        b71Var.setSticker(document);
        ((c5c) ((View) this.c)).setValueSticker(document);
        g71Var.n0(true);
    }

    @Override
    public final void h(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        fi7 fi7Var = (fi7) this.c;
        yx1 yx1Var = ((os1) this.b).p;
        Bundle bundle = new Bundle();
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("report_reaction_message_id", fi7Var.i1());
        bundle.putLong("report_reaction_from_dialog_id", yx1Var.p6);
        yx1Var.presentFragment(new ProfileActivity(bundle, null));
        yx1Var.S5(true);
    }

    @Override
    public final void i(ye0 ye0Var) {
        ti1 ti1Var = (ti1) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        int ordinal = ye0Var.ordinal();
        if (ordinal != 0) {
            if (ordinal == 3) {
                xi1 xi1Var = ti1Var.a;
                if (user != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    e eVar = xi1Var.n;
                    if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                        eVar.presentFragment(new yx1(bundle));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        ti1Var.a(user);
    }

    @Override
    public final void j(Exception exc) {
        AtomicReference atomicReference = (AtomicReference) this.c;
        tk4.d("mlkit: failed to detect language in message");
        ((AtomicBoolean) this.b).set(false);
        if (atomicReference.get() != null) {
            ((Runnable) atomicReference.get()).run();
            atomicReference.set(null);
        }
    }

    @Override
    public final void onComplete(Object obj) {
        wx1 wx1Var = (wx1) this.b;
        dv7 dv7Var = (dv7) this.c;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = (Bitmap) pair.second;
            h64 h64Var = wx1Var.f;
            if (h64Var != null && longValue == h64Var.i(wx1Var.j ? 1 : 0) && bitmap != null) {
                dv7Var.I = bitmap;
                dv7Var.i();
            }
        }
    }

    @Override
    public final void p(boolean z) {
        long j = ((TLRPC.User) this.c).id;
        yx1 yx1Var = ((ot1) this.b).b;
        long j2 = yx1Var.w4;
        if (j != j2) {
            return;
        }
        yx1Var.Oa(j2, false);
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
        n21 n21Var;
        n21 n21Var2;
        int i;
        i31 i31Var = (i31) this.b;
        o21 o21Var = (o21) this.c;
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
            n21Var2 = new n21(j, bArr, 0, i);
        } else {
            if (tLObject instanceof TLRPC.TL_upload_fileCdnRedirect) {
                n21Var = new n21(j, null, 1, 0);
            } else {
                String str = (tL_error == null || (str = tL_error.text) == null) ? "" : "";
                if (!str.startsWith("FLOOD_WAIT") && !"TIME_TOO_BIG".equals(str)) {
                    if ("GROUPCALL_JOIN_MISSING".equals(str)) {
                        n21Var2 = new n21(0L, null, 3, 0);
                    } else {
                        n21Var = new n21(j, null, 2, 0);
                    }
                } else {
                    n21Var = new n21(j, null, 1, 0);
                }
            }
            n21Var2 = n21Var;
        }
        i31Var.e.execute(new h31(o21Var, n21Var2, (byte) 0));
    }

    @Override
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        s92 s92Var = (s92) this.b;
        a27 a27Var = (a27) this.c;
        if (z && !z2 && a27Var.M && s92Var.d.m() == null) {
            if (s92Var.d.m() != null && !s92Var.d.m().isRecycled()) {
                s92Var.d.m().recycle();
                s92Var.d.f0(null);
            }
            s92Var.d.e0(Utilities.D(imageReceiver.m(), false));
        }
    }

    @Override
    public final boolean t(gq3 gq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, qkc qkcVar) {
        g91 g91Var = (g91) this.b;
        ArrayList arrayList2 = g91Var.c;
        ((gq3) this.c).finishFragment();
        x81 x81Var = null;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            boolean z3 = true;
            if (i4 >= arrayList.size()) {
                break;
            }
            int i5 = 0;
            while (true) {
                if (i5 < g91Var.d.size()) {
                    if (((x81) g91Var.d.get(i5)).a == ((dt7) arrayList.get(i4)).a) {
                        x81Var = (x81) g91Var.d.get(i5);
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
                if (g91Var.getMessagesController().n4.c(g91Var.e) == 2) {
                    i6 = 3;
                }
                ArrayList arrayList3 = g91Var.d;
                x81 x81Var2 = new x81(((dt7) arrayList.get(i4)).a, i6);
                arrayList3.add(x81Var2);
                x81Var = x81Var2;
            }
            i4++;
        }
        g91Var.getMessagesController().n4.h(g91Var.e, g91Var.d);
        g91Var.g0();
        if (x81Var != null) {
            int i7 = 0;
            while (true) {
                if (i7 < arrayList2.size()) {
                    if (((f91) arrayList2.get(i7)).c != null && ((f91) arrayList2.get(i7)).c.a == x81Var.a) {
                        i3 = i7;
                        break;
                    }
                    i7++;
                } else {
                    break;
                }
            }
            g91Var.b.B0(i3);
            cn.h3(new h31(g91Var, x81Var, (byte) 6), 150L);
        }
        return true;
    }

    @Override
    public final boolean v(gq3 gq3Var) {
        return false;
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                ((n71) obj2).m0((TL_account.TL_businessChatLink) obj);
                return;
            case 6:
                m31.q(((aj1) obj2).getParentActivity(), (String) obj, true);
                return;
            case 9:
                ((rj1) obj2).O0((TL_payments.connectedBotStarRef) obj);
                return;
            default:
                ((ll1) obj2).l0((TLRPC.Chat) obj);
                return;
        }
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public g31(Object obj, Object obj2, byte b) {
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
