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
public final class i01 implements RequestDelegateTimestamp, cfc, ed, xj3, mc9, r9, wb0, b99, od7, gj, f06, p89, v59, jg7, ResultCallback, yk5, aa8, no5, z12 {
    public final byte a;
    public final Object b;
    public final Object c;

    public i01(qf1 qf1Var, ec2 ec2Var, TLRPC.User user) {
        this.a = (byte) 7;
        this.b = qf1Var;
        this.c = user;
    }

    @Override
    public final void A(boolean z) {
        long j = ((TLRPC.User) this.c).id;
        cv1 cv1Var = ((qq1) this.b).b;
        long j2 = cv1Var.s4;
        if (j != j2) {
            return;
        }
        cv1Var.Ha(j2, false);
    }

    @Override
    public final boolean E() {
        return false;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, x15 x15Var) {
        Location location;
        x42 x42Var = (x42) this.b;
        kqb kqbVar = (kqb) this.c;
        ImageView imageView = x42Var.n;
        Property property = View.TRANSLATION_Y;
        ImageView imageView2 = x42Var.P;
        if (motionEvent.getAction() == 0) {
            AnimatorSet animatorSet = x42Var.b0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            x42Var.b0 = animatorSet2;
            animatorSet2.setDuration(200L);
            x42Var.b0.playTogether(ObjectAnimator.ofFloat(imageView2, property, x42Var.k0 - gl.M(10.0f)));
            x42Var.b0.start();
        } else if (motionEvent.getAction() == 1) {
            AnimatorSet animatorSet3 = x42Var.b0;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            x42Var.H = 0.0f;
            AnimatorSet animatorSet4 = new AnimatorSet();
            x42Var.b0 = animatorSet4;
            animatorSet4.setDuration(200L);
            x42Var.b0.playTogether(ObjectAnimator.ofFloat(imageView2, property, x42Var.k0));
            x42Var.b0.start();
        }
        if (motionEvent.getAction() == 2) {
            if (!x42Var.m0) {
                int i = pqb.lj;
                nrb.s(imageView, i, kqbVar, PorterDuff.Mode.MULTIPLY);
                imageView.setTag(Integer.valueOf(i));
                x42Var.m0 = true;
            }
            u15 u15Var = x42Var.E;
            if (u15Var != null && (location = x42Var.j0) != null) {
                location.setLatitude(((zk5) u15Var.d().b).a);
                x42Var.j0.setLongitude(((zk5) x42Var.E.d().b).b);
            }
            x42Var.L.L(x42Var.j0);
        }
        return x15Var.a(motionEvent).booleanValue();
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        ((cv1) this.b).P8((Context) this.c, tL_error);
        return false;
    }

    @Override
    public final void c(ba8 ba8Var) {
        int i;
        TLRPC.Chat chat;
        a62 a62Var = (a62) this.b;
        ba8 ba8Var2 = (ba8) this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = a62Var.w;
        boolean z = chatAttachAlertPhotoLayout.w0;
        s12 s12Var = chatAttachAlertPhotoLayout.b;
        if (z) {
            byte b = s12Var.N2;
            e eVar = s12Var.Z1;
            if (b == 0 && !s12Var.B1) {
                int intValue = ((Integer) ba8Var.getTag()).intValue();
                rp6 photoEntry = ba8Var.getPhotoEntry();
                if (!chatAttachAlertPhotoLayout.X(photoEntry)) {
                    HashMap hashMap = ChatAttachAlertPhotoLayout.v1;
                    boolean z2 = true;
                    if (hashMap.size() + 1 > chatAttachAlertPhotoLayout.h0()) {
                        new e31(s12Var.o3, chatAttachAlertPhotoLayout.a).t(gl.T2(sc6.G(eVar.getMessagesController().l4.q0.f(), "BusinessRepliesToastLimit", new Object[0])), null).j();
                        return;
                    }
                    boolean containsKey = hashMap.containsKey(Integer.valueOf(photoEntry.C));
                    boolean z3 = !containsKey;
                    int i2 = 2;
                    if (!containsKey && s12Var.P3 >= 0 && hashMap.size() >= s12Var.P3) {
                        if (s12Var.Q3 && (eVar instanceof cv1) && (chat = ((cv1) eVar).e) != null && !fd2.N(chat) && chat.slowmode_enabled && chatAttachAlertPhotoLayout.M != 2) {
                            ij.L(chatAttachAlertPhotoLayout.getContext(), sc6.M0(2131745030, null), sc6.M0(2131745023, null), null, null, chatAttachAlertPhotoLayout.a).o();
                            if (chatAttachAlertPhotoLayout.M == 1) {
                                chatAttachAlertPhotoLayout.M = (byte) 2;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (!containsKey) {
                        i = ChatAttachAlertPhotoLayout.w1.size();
                    } else {
                        i = -1;
                    }
                    if ((eVar instanceof cv1) && s12Var.Q3) {
                        ba8Var.b(i, z3, true);
                    } else {
                        ba8Var.b(-1, z3, true);
                    }
                    chatAttachAlertPhotoLayout.Q(photoEntry, intValue);
                    a62 a62Var2 = chatAttachAlertPhotoLayout.w;
                    if (a62Var == a62Var2) {
                        a62 a62Var3 = chatAttachAlertPhotoLayout.H;
                        if (a62Var3.d && chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0) {
                            intValue++;
                        }
                        if (a62Var3.f && intValue >= chatAttachAlertPhotoLayout.N0) {
                            intValue++;
                        }
                        a62Var3.g(intValue);
                    } else {
                        a62Var2.g(intValue);
                    }
                    if (!containsKey) {
                        i2 = 1;
                    }
                    s12Var.G1(i2);
                    ba8Var2.setHasSpoiler(photoEntry.M);
                    ba8Var2.setHighQuality(photoEntry.c());
                    long j = photoEntry.N;
                    if (hashMap.size() <= 1) {
                        z2 = false;
                    }
                    ba8Var2.f(j, z2);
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
    public final void d(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        gfc gfcVar = (gfc) this.b;
        g41 g41Var = (g41) this.c;
        if (!arrayList.isEmpty()) {
            gfcVar.a(new jj8((y57) arrayList.get(0)));
        }
        g41Var.a(true);
    }

    @Override
    public final boolean e(int i, View view) {
        return ((pg1) this.b).H0((Context) this.c, view, i);
    }

    @Override
    public final void f() {
        ((sz4) this.c).g();
        ((cv1) this.b).P7();
    }

    @Override
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        h41 h41Var = (h41) this.b;
        h41Var.x = false;
        gl.r(h41Var.e);
        c41 c41Var = h41Var.n;
        h41Var.y = document;
        c41Var.setSticker(document);
        ((hnb) ((View) this.c)).setValueSticker(document);
        h41Var.e0(true);
    }

    @Override
    public final void h(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        y57 y57Var = (y57) this.c;
        cv1 cv1Var = ((lp1) this.b).p;
        Bundle bundle = new Bundle();
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("report_reaction_message_id", y57Var.e1());
        bundle.putLong("report_reaction_from_dialog_id", cv1Var.l6);
        cv1Var.presentFragment(new ProfileActivity(bundle, null));
        cv1Var.L5(true);
    }

    @Override
    public final void j(ec0 ec0Var) {
        qf1 qf1Var = (qf1) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        int ordinal = ec0Var.ordinal();
        if (ordinal != 0) {
            if (ordinal == 3) {
                vf1 vf1Var = qf1Var.a;
                if (user != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    e eVar = vf1Var.n;
                    if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                        eVar.presentFragment(new cv1(bundle));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        qf1Var.a(user);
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
        yc4.d("mlkit: failed to detect language in message");
        ((AtomicBoolean) this.b).set(false);
        if (atomicReference.get() != null) {
            ((Runnable) atomicReference.get()).run();
            atomicReference.set(null);
        }
    }

    @Override
    public final void onComplete(Object obj) {
        av1 av1Var = (av1) this.b;
        pi7 pi7Var = (pi7) this.c;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = (Bitmap) pair.second;
            nz3 nz3Var = av1Var.f;
            if (nz3Var != null && longValue == nz3Var.h(av1Var.q ? 1 : 0) && bitmap != null) {
                pi7Var.x = bitmap;
                pi7Var.i();
            }
        }
    }

    @Override
    public final boolean q(dk3 dk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, k2c k2cVar) {
        e61 e61Var = (e61) this.b;
        ArrayList arrayList2 = e61Var.c;
        ((dk3) this.c).finishFragment();
        v51 v51Var = null;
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
                if (i6 < e61Var.d.size()) {
                    if (((v51) e61Var.d.get(i6)).a == ((qg7) arrayList.get(i4)).a) {
                        v51Var = (v51) e61Var.d.get(i6);
                        break;
                    }
                    i6++;
                } else {
                    z3 = false;
                    break;
                }
            }
            if (!z3) {
                if (e61Var.getMessagesController().i4.c(e61Var.e) != 2) {
                    i5 = 2;
                }
                ArrayList arrayList3 = e61Var.d;
                v51 v51Var2 = new v51(((qg7) arrayList.get(i4)).a, i5);
                arrayList3.add(v51Var2);
                v51Var = v51Var2;
            }
            i4++;
        }
        e61Var.getMessagesController().i4.h(e61Var.e, e61Var.d);
        e61Var.X();
        if (v51Var != null) {
            int i7 = 0;
            while (true) {
                if (i7 < arrayList2.size()) {
                    if (((d61) arrayList2.get(i7)).c != null && ((d61) arrayList2.get(i7)).c.a == v51Var.a) {
                        i3 = i7;
                        break;
                    }
                    i7++;
                } else {
                    break;
                }
            }
            e61Var.b.y0(i3);
            gl.e3(new a31(e61Var, v51Var, (byte) 3), 150L);
        }
        return true;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error, long j) {
        pz0 pz0Var;
        pz0 pz0Var2;
        int i;
        j01 j01Var = (j01) this.b;
        qz0 qz0Var = (qz0) this.c;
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
            pz0Var2 = new pz0(j, bArr, 0, i);
        } else {
            if (tLObject instanceof TLRPC.TL_upload_fileCdnRedirect) {
                pz0Var = new pz0(j, null, 1, 0);
            } else {
                String str = (tL_error == null || (str = tL_error.text) == null) ? "" : "";
                if (!str.startsWith("FLOOD_WAIT") && !"TIME_TOO_BIG".equals(str)) {
                    if ("GROUPCALL_JOIN_MISSING".equals(str)) {
                        pz0Var2 = new pz0(0L, null, 3, 0);
                    } else {
                        pz0Var = new pz0(j, null, 2, 0);
                    }
                } else {
                    pz0Var = new pz0(j, null, 1, 0);
                }
            }
            pz0Var2 = pz0Var;
        }
        j01Var.e.execute(new z20(qz0Var, pz0Var2, (byte) 27));
    }

    @Override
    public final boolean s(dk3 dk3Var) {
        return false;
    }

    @Override
    public final void v(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        f62 f62Var = (f62) this.b;
        rp6 rp6Var = (rp6) this.c;
        if (z && !z2 && rp6Var.M && f62Var.d.n() == null) {
            if (f62Var.d.n() != null && !f62Var.d.n().isRecycled()) {
                f62Var.d.n().recycle();
                f62Var.d.g0(null);
            }
            f62Var.d.f0(Utilities.D(imageReceiver.n(), false));
        }
    }

    @Override
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                ((o41) obj2).d0((TL_account.TL_businessChatLink) obj);
                return;
            case 6:
                n01.q(((yf1) obj2).getParentActivity(), (String) obj, true);
                return;
            case 9:
                ((pg1) obj2).F0((TL_payments.connectedBotStarRef) obj);
                return;
            default:
                ((ii1) obj2).e0((TLRPC.Chat) obj);
                return;
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        y57 threadMessage;
        n7a n7aVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 12:
                cv1 cv1Var = (cv1) obj2;
                cv1Var.getSendMessagesHelper().q0(caa.b((String) obj, cv1Var.l6, cv1Var.F5, cv1Var.m4, null, false, null, null, null, z, i, 0, null, false));
                cv1Var.a0.setFieldText("");
                cv1Var.D7(false);
                return;
            case 15:
                cv1 cv1Var2 = (cv1) obj2;
                cv1Var2.F6();
                eaa.X(cv1Var2.getAccountInstance(), (Uri) obj, cv1Var2.l6, cv1Var2.F5, cv1Var2.m4, null, cv1Var2.H5, z, i, cv1Var2.W6());
                return;
            case 18:
                mu1 mu1Var = (mu1) obj2;
                y57 y57Var = (y57) obj;
                if (z) {
                    mu1Var.a.getMessagesController().t(y57Var.k.id, i, fg3.n(y57Var.k.peer_id), null, false);
                    return;
                }
                return;
            case 21:
                String str = (String) obj;
                ChatActivityEnterView chatActivityEnterView = ((vx1) obj2).a;
                long j = chatActivityEnterView.F3;
                y57 y57Var2 = chatActivityEnterView.I3;
                threadMessage = chatActivityEnterView.getThreadMessage();
                caa b2 = caa.b(str, j, y57Var2, threadMessage, null, false, null, null, null, z, i, i2, null, false);
                cv1 cv1Var3 = chatActivityEnterView.E3;
                if (cv1Var3 != null) {
                    n7aVar = cv1Var3.W6();
                } else {
                    n7aVar = null;
                }
                b2.K = n7aVar;
                b2.O = chatActivityEnterView.o7;
                eaa.B(chatActivityEnterView.R).q0(b2);
                chatActivityEnterView.setFieldText("");
                chatActivityEnterView.n0.c();
                ex1 ex1Var = chatActivityEnterView.K0;
                chatActivityEnterView.o7 = 0L;
                ex1Var.setEffect(0L);
                return;
            case 23:
                ((zy1) obj2).L((hk4) obj, z, i, i2);
                return;
            default:
                g72 g72Var = (g72) obj2;
                View view = (View) obj;
                if (z) {
                    g72Var.W = i;
                    g72Var.V = 0;
                    if (view instanceof hnb) {
                        g72Var.T((hnb) view, true);
                        return;
                    } else {
                        g72Var.r.g(g72Var.J0);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public i01(Object obj, Object obj2, byte b) {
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
    public final void z(int i, Drawable drawable) {
    }
}
