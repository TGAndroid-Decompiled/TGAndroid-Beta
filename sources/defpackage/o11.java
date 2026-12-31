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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.ProfileActivity;
public final class o11 implements RequestDelegateTimestamp, ujf, te, dl3, re9, u9, sd0, hb9, sf7, qk, r26, va9, j89, ni7, ResultCallback, in5, hd8, xq5, z12 {
    public final byte a;
    public final Object b;
    public final Object c;

    public o11(pg1 pg1Var, hc2 hc2Var, s8d s8dVar) {
        this.a = (byte) 7;
        this.b = pg1Var;
        this.c = s8dVar;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        z77 threadMessage;
        v8a v8aVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 12:
                wu1 wu1Var = (wu1) obj2;
                wu1Var.getSendMessagesHelper().q0(fba.d((String) obj, wu1Var.q6, wu1Var.K5, wu1Var.q4, null, false, null, null, null, z, i, 0, null, false));
                wu1Var.e0.setFieldText("");
                wu1Var.M7(false);
                return;
            case 15:
                wu1 wu1Var2 = (wu1) obj2;
                wu1Var2.O6();
                hba.X(wu1Var2.getAccountInstance(), (Uri) obj, wu1Var2.q6, wu1Var2.K5, wu1Var2.q4, null, wu1Var2.M5, z, i, wu1Var2.h7());
                return;
            case 18:
                iu1 iu1Var = (iu1) obj2;
                z77 z77Var = (z77) obj;
                if (z) {
                    iu1Var.a.getMessagesController().t(z77Var.k.id, i, nth.n(z77Var.k.peer_id), null, false);
                    return;
                }
                return;
            case 21:
                String str = (String) obj;
                ChatActivityEnterView chatActivityEnterView = ((tx1) obj2).a;
                long j = chatActivityEnterView.I3;
                z77 z77Var2 = chatActivityEnterView.L3;
                threadMessage = chatActivityEnterView.getThreadMessage();
                fba d = fba.d(str, j, z77Var2, threadMessage, null, false, null, null, null, z, i, i2, null, false);
                wu1 wu1Var3 = chatActivityEnterView.H3;
                if (wu1Var3 != null) {
                    v8aVar = wu1Var3.h7();
                } else {
                    v8aVar = null;
                }
                d.K = v8aVar;
                d.Q = chatActivityEnterView.G8;
                hba.B(chatActivityEnterView.U).q0(d);
                chatActivityEnterView.setFieldText("");
                chatActivityEnterView.q0.c();
                cx1 cx1Var = chatActivityEnterView.N0;
                chatActivityEnterView.G8 = 0L;
                cx1Var.setEffect(0L);
                return;
            case 23:
                ((ux1) obj2).P((lh3) obj, z, i, i2);
                return;
            default:
                i72 i72Var = (i72) obj2;
                View view = (View) obj;
                if (z) {
                    i72Var.n0 = i;
                    i72Var.m0 = 0;
                    if (view instanceof rre) {
                        i72Var.i0((rre) view, true);
                        return;
                    } else {
                        i72Var.N.g(i72Var.X0);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void C(id8 id8Var) {
        int i;
        iqb iqbVar;
        c62 c62Var = (c62) this.b;
        id8 id8Var2 = (id8) this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = c62Var.y;
        boolean z = chatAttachAlertPhotoLayout.K0;
        s12 s12Var = chatAttachAlertPhotoLayout.d;
        if (z) {
            byte b = s12Var.c2;
            e eVar = s12Var.n1;
            if (b == 0 && !s12Var.L0) {
                int intValue = ((Integer) id8Var.getTag()).intValue();
                ds6 photoEntry = id8Var.getPhotoEntry();
                if (!chatAttachAlertPhotoLayout.n0(photoEntry)) {
                    HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                    boolean z2 = true;
                    if (hashMap.size() + 1 > chatAttachAlertPhotoLayout.D0()) {
                        new j41(s12Var.B2, chatAttachAlertPhotoLayout.c).t(pm.X2(rf6.G(eVar.getMessagesController().r4.z0.f(), "BusinessRepliesToastLimit", new Object[0])), null).j();
                        return;
                    }
                    boolean containsKey = hashMap.containsKey(Integer.valueOf(photoEntry.C));
                    boolean z3 = !containsKey;
                    int i2 = 2;
                    if (!containsKey && s12Var.Z2 >= 0 && hashMap.size() >= s12Var.Z2) {
                        if (s12Var.a3 && (eVar instanceof wu1) && (iqbVar = ((wu1) eVar).e) != null && !gd2.N(iqbVar) && iqbVar.slowmode_enabled && chatAttachAlertPhotoLayout.d0 != 2) {
                            sk.L(chatAttachAlertPhotoLayout.getContext(), rf6.M0(2131744802, null), rf6.M0(2131744795, null), null, null, chatAttachAlertPhotoLayout.c).o();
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
                    if ((eVar instanceof wu1) && s12Var.a3) {
                        id8Var.e(i, z3, true);
                    } else {
                        id8Var.e(-1, z3, true);
                    }
                    chatAttachAlertPhotoLayout.e0(photoEntry, intValue);
                    c62 c62Var2 = chatAttachAlertPhotoLayout.P;
                    if (c62Var == c62Var2) {
                        c62 c62Var3 = chatAttachAlertPhotoLayout.V;
                        if (c62Var3.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
                            intValue++;
                        }
                        if (c62Var3.f && intValue >= chatAttachAlertPhotoLayout.a1) {
                            intValue++;
                        }
                        c62Var3.g(intValue);
                    } else {
                        c62Var2.g(intValue);
                    }
                    if (!containsKey) {
                        i2 = 1;
                    }
                    s12Var.m1(i2);
                    id8Var2.setHasSpoiler(photoEntry.M);
                    id8Var2.setHighQuality(photoEntry.c());
                    long j = photoEntry.N;
                    if (hashMap.size() <= 1) {
                        z2 = false;
                    }
                    id8Var2.j(j, z2);
                }
            }
        }
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final void T(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        h62 h62Var = (h62) this.b;
        ds6 ds6Var = (ds6) this.c;
        if (z && !z2 && ds6Var.M && h62Var.d.m() == null) {
            if (h62Var.d.m() != null && !h62Var.d.m().isRecycled()) {
                h62Var.d.m().recycle();
                h62Var.d.e0(null);
            }
            h62Var.d.d0(Utilities.E(imageReceiver.m(), false));
        }
    }

    @Override
    public final boolean a(MotionEvent motionEvent, s55 s55Var) {
        Location location;
        x42 x42Var = (x42) this.b;
        wue wueVar = (wue) this.c;
        ImageView imageView = x42Var.M;
        Property property = View.TRANSLATION_Y;
        ImageView imageView2 = x42Var.m0;
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            x42Var.r0();
        }
        if (motionEvent.getAction() == 0) {
            AnimatorSet animatorSet = x42Var.v0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            x42Var.v0 = animatorSet2;
            animatorSet2.setDuration(200L);
            x42Var.v0.playTogether(ObjectAnimator.ofFloat(imageView2, property, x42Var.E0 - pm.M(10.0f)));
            x42Var.v0.start();
        } else if (motionEvent.getAction() == 1) {
            AnimatorSet animatorSet3 = x42Var.v0;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            x42Var.e0 = 0.0f;
            AnimatorSet animatorSet4 = new AnimatorSet();
            x42Var.v0 = animatorSet4;
            animatorSet4.setDuration(200L);
            x42Var.v0.playTogether(ObjectAnimator.ofFloat(imageView2, property, x42Var.E0));
            x42Var.v0.start();
        }
        if (motionEvent.getAction() == 2) {
            if (!x42Var.G0) {
                int i = ave.dj;
                bwe.s(imageView, i, wueVar, PorterDuff.Mode.MULTIPLY);
                imageView.setTag(Integer.valueOf(i));
                x42Var.G0 = true;
            }
            p55 p55Var = x42Var.b0;
            if (p55Var != null && (location = x42Var.D0) != null) {
                location.setLatitude(((jn5) p55Var.d().b).a);
                x42Var.D0.setLongitude(((jn5) x42Var.b0.d().b).b);
            }
            x42Var.i0.L(x42Var.D0);
        }
        return s55Var.a(motionEvent).booleanValue();
    }

    @Override
    public final void b() {
        ((j35) this.c).g();
        ((wu1) this.b).Y7();
    }

    @Override
    public final void c(long j, rgc rgcVar) {
        z77 z77Var = (z77) this.c;
        wu1 wu1Var = ((gq1) this.b).p;
        Bundle bundle = new Bundle();
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("report_reaction_message_id", z77Var.j1());
        bundle.putLong("report_reaction_from_dialog_id", wu1Var.q6);
        wu1Var.presentFragment(new ProfileActivity(bundle, null));
        wu1Var.T5(true);
    }

    @Override
    public final void mo10call() {
        int i = CarAppNotificationBroadcastReceiver.a;
        ((IStartCarApp) this.b).startCarApp((Intent) this.c);
    }

    @Override
    public final void d(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        yjf yjfVar = (yjf) this.b;
        l51 l51Var = (l51) this.c;
        if (!arrayList.isEmpty()) {
            yjfVar.a(new rm8((z77) arrayList.get(0)));
        }
        l51Var.V(true);
    }

    @Override
    public final void e(Object obj, TLRPC.Document document, Boolean bool) {
        m51 m51Var = (m51) this.b;
        m51Var.x = false;
        pm.r(m51Var.e);
        h51 h51Var = m51Var.n;
        m51Var.y = document;
        h51Var.setSticker(document);
        ((rre) ((View) this.c)).setValueSticker(document);
        m51Var.n0(true);
    }

    @Override
    public final boolean f(int i, View view) {
        return ((mh1) this.b).Q0((Context) this.c, view, i);
    }

    @Override
    public final boolean i(jxb jxbVar) {
        ((wu1) this.b).a9((Context) this.c, jxbVar);
        return false;
    }

    @Override
    public final void j(zd0 zd0Var) {
        pg1 pg1Var = (pg1) this.b;
        s8d s8dVar = (s8d) this.c;
        int ordinal = zd0Var.ordinal();
        if (ordinal != 0) {
            if (ordinal == 3) {
                tg1 tg1Var = pg1Var.a;
                if (s8dVar != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", s8dVar.id);
                    e eVar = tg1Var.n;
                    if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                        eVar.presentFragment(new wu1(bundle));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        pg1Var.a(s8dVar);
    }

    @Override
    public final void m(Exception exc) {
        AtomicReference atomicReference = (AtomicReference) this.c;
        qe4.d("mlkit: failed to detect language in message");
        ((AtomicBoolean) this.b).set(false);
        if (atomicReference.get() != null) {
            ((Runnable) atomicReference.get()).run();
            atomicReference.set(null);
        }
    }

    @Override
    public final void onComplete(Object obj) {
        uu1 uu1Var = (uu1) this.b;
        vk7 vk7Var = (vk7) this.c;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = (Bitmap) pair.second;
            e14 e14Var = uu1Var.f;
            if (e14Var != null && longValue == e14Var.i(uu1Var.j ? 1 : 0) && bitmap != null) {
                vk7Var.I = bitmap;
                vk7Var.i();
            }
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                ((t51) obj2).n0((lnb) obj);
                return;
            case 6:
                j4h.q(((vg1) obj2).getParentActivity(), (String) obj, true);
                return;
            case 8:
                ((mh1) obj2).O0((iub) obj);
                return;
            default:
                ((ej1) obj2).l0((iqb) obj);
                return;
        }
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar, long j) {
        v01 v01Var;
        v01 v01Var2;
        int i;
        q11 q11Var = (q11) this.b;
        w01 w01Var = (w01) this.c;
        if (tLObject instanceof eud) {
            eud eudVar = (eud) tLObject;
            NativeByteBuffer nativeByteBuffer = eudVar.bytes;
            if (nativeByteBuffer != null) {
                i = nativeByteBuffer.limit();
            } else {
                i = 0;
            }
            byte[] bArr = new byte[i];
            if (i > 0) {
                eudVar.bytes.position(0);
                eudVar.bytes.readBytes(bArr, false);
            }
            v01Var2 = new v01(j, bArr, 0, i);
        } else {
            if (tLObject instanceof fud) {
                v01Var = new v01(j, null, 1, 0);
            } else {
                String str = (jxbVar == null || (str = jxbVar.text) == null) ? "" : "";
                if (!str.startsWith("FLOOD_WAIT") && !"TIME_TOO_BIG".equals(str)) {
                    if ("GROUPCALL_JOIN_MISSING".equals(str)) {
                        v01Var2 = new v01(0L, null, 3, 0);
                    } else {
                        v01Var = new v01(j, null, 2, 0);
                    }
                } else {
                    v01Var = new v01(j, null, 1, 0);
                }
            }
            v01Var2 = v01Var;
        }
        q11Var.e.execute(new p11(w01Var, v01Var2, (byte) 0));
    }

    @Override
    public final void s(boolean z) {
        long j = ((s8d) this.c).id;
        wu1 wu1Var = ((dr1) this.b).b;
        long j2 = wu1Var.w4;
        if (j != j2) {
            return;
        }
        wu1Var.Sa(j2, false);
    }

    @Override
    public final boolean t(jl3 jl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l6f l6fVar) {
        k71 k71Var = (k71) this.b;
        ArrayList arrayList2 = k71Var.c;
        ((jl3) this.c).finishFragment();
        c71 c71Var = null;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            boolean z3 = true;
            if (i4 >= arrayList.size()) {
                break;
            }
            int i5 = 0;
            while (true) {
                if (i5 < k71Var.d.size()) {
                    if (((c71) k71Var.d.get(i5)).a == ((vi7) arrayList.get(i4)).a) {
                        c71Var = (c71) k71Var.d.get(i5);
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
                if (k71Var.getMessagesController().n4.c(k71Var.e) == 2) {
                    i6 = 3;
                }
                ArrayList arrayList3 = k71Var.d;
                c71 c71Var2 = new c71(((vi7) arrayList.get(i4)).a, i6);
                arrayList3.add(c71Var2);
                c71Var = c71Var2;
            }
            i4++;
        }
        k71Var.getMessagesController().n4.h(k71Var.e, k71Var.d);
        k71Var.e0();
        if (c71Var != null) {
            int i7 = 0;
            while (true) {
                if (i7 < arrayList2.size()) {
                    if (((j71) arrayList2.get(i7)).c != null && ((j71) arrayList2.get(i7)).c.a == c71Var.a) {
                        i3 = i7;
                        break;
                    }
                    i7++;
                } else {
                    break;
                }
            }
            k71Var.b.B0(i3);
            pm.i3(new p11(k71Var, c71Var, (byte) 6), 150L);
        }
        return true;
    }

    @Override
    public final void v(Object obj) {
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
    public final boolean w(jl3 jl3Var) {
        return false;
    }

    @Override
    public final void onError(Throwable th) {
    }

    public o11(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void I(ImageReceiver imageReceiver) {
    }

    @Override
    public final void onError(jxb jxbVar) {
    }

    @Override
    public final void t0(int i, Drawable drawable) {
    }
}
