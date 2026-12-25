package defpackage;

import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Layout;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_deleteAccount_layer142;
import org.telegram.tlgen.TLMethod_account_saveRingtone;
import org.telegram.tlgen.TLMethod_auth_resetLoginEmail;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.webrtc.MediaSource;
import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;
public final class gs6 implements we, fg4, rs4, arb, sa7, ly2, kc7, hc7, NativeLifecycleLock.NativeDisposer, kn9, cl, aw7, cy6, axc, xz5, vca, xsc {
    public final byte a;
    public final Object b;

    public gs6(dra draVar) {
        this.a = (byte) 7;
        Bundle bundle = Bundle.EMPTY;
        this.b = draVar;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        ek7 ek7Var = (ek7) this.b;
        if (z) {
            long j = i;
            if (ek7Var.v1 != j) {
                ek7Var.v1 = j;
                ek7Var.p1.setText(ek7.B0(j));
            }
            ek7Var.A0(true);
        }
    }

    @Override
    public final jv6 G0() {
        return null;
    }

    @Override
    public final void a() {
        float f;
        ytb ytbVar = (ytb) this.b;
        TextView textView = ytbVar.U0;
        boolean a = ytbVar.h0.a();
        ImageView imageView = ytbVar.R0;
        imageView.animate().cancel();
        ViewPropertyAnimator animate = imageView.animate();
        float f2 = 0.6f;
        if (a) {
            f = 1.0f;
        } else {
            f = 0.6f;
        }
        animate.alpha(f).translationY(0.0f).setDuration(150L).start();
        imageView.setClickable(a);
        textView.animate().cancel();
        ViewPropertyAnimator animate2 = textView.animate();
        if (a) {
            f2 = 1.0f;
        }
        animate2.alpha(f2).translationY(0.0f).setDuration(150L).start();
        textView.setClickable(a);
    }

    @Override
    public final void accept(Object obj) {
        ((pw8) obj).b((ov8) this.b);
    }

    @Override
    public final void b(Canvas canvas) {
        ((Layout) this.b).draw(canvas);
    }

    @Override
    public final Object c(Object obj, Object obj2) {
        return uff.b((List) ((Collection) obj2), new yx6(((nw7) this.b).f, obj));
    }

    @Override
    public final boolean d(int i, View view) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                final bk7 bk7Var = (bk7) obj;
                if (i >= bk7Var.M && i < bk7Var.N) {
                    try {
                        view.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final qh7 qh7Var = (qh7) bk7Var.y.get(i - bk7Var.M);
                    final long E0 = qh7.E0(qh7Var.k);
                    final boolean D = im3.D(E0);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bk7Var.getResourceProvider(), bk7Var.getParentActivity());
                    if (qh7Var.I4()) {
                        if (D) {
                            i2 = 2131747351;
                        } else {
                            i2 = 2131747376;
                        }
                        arrayList.add(uo6.M0(i2, null));
                        if (D) {
                            i3 = 2131232281;
                        } else {
                            i3 = 2131232103;
                        }
                        arrayList3.add(Integer.valueOf(i3));
                    } else {
                        y50.t(null, 2131742996, arrayList, 2131232270, arrayList3);
                    }
                    arrayList2.add(0);
                    CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[arrayList2.size()]);
                    Typeface typeface = cn.a;
                    int size = arrayList3.size();
                    int[] iArr = new int[size];
                    for (int i4 = 0; i4 < size; i4++) {
                        iArr[i4] = ((Integer) arrayList3.get(i4)).intValue();
                    }
                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                        @Override
                        public final void onClick(DialogInterface dialogInterface, int i5) {
                            e oa;
                            qh7 qh7Var2 = qh7Var;
                            boolean I4 = qh7Var2.I4();
                            e eVar = bk7.this;
                            boolean z = D;
                            long j = E0;
                            if (I4) {
                                if (z) {
                                    oa = ProfileActivity.m3(j);
                                } else {
                                    oa = wx1.oa(j);
                                }
                                eVar.presentFragment(oa);
                                return;
                            }
                            Bundle bundle = new Bundle();
                            if (z) {
                                bundle.putLong("user_id", j);
                            } else {
                                bundle.putLong("chat_id", -j);
                            }
                            bundle.putInt("message_id", qh7Var2.i1());
                            bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                            if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                                eVar.presentFragment(new wx1(bundle));
                            }
                        }
                    };
                    ef efVar = alertDialog$Builder.a;
                    efVar.T = charSequenceArr;
                    efVar.U = iArr;
                    efVar.Q = onClickListener;
                    bk7Var.showDialog(efVar);
                }
                return false;
            default:
                m58 m58Var = (m58) obj;
                if (view instanceof l58) {
                    l58 l58Var = (l58) view;
                    m58Var.j0(l58Var.e);
                    l58Var.performHapticFeedback(0);
                }
                return false;
        }
    }

    @Override
    public final void dispose(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 13:
                ((MediaSource) obj).lambda$dispose$2(j);
                return;
            default:
                MediaStream.j((MediaStream) obj, j);
                return;
        }
    }

    @Override
    public final void e(r97 r97Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                Bundle bundle = Bundle.EMPTY;
                r97Var.a(i, (dra) obj);
                return;
            default:
                r97Var.f(i, (aw8) obj);
                return;
        }
    }

    @Override
    public final void f(pw8 pw8Var, s97 s97Var) {
        ((ly2) this.b).accept(pw8Var);
    }

    @Override
    public final void g(float f) {
        n07 n07Var = (n07) this.b;
        yzc yzcVar = n07Var.i1.b;
        if (yzcVar.f != f) {
            yzcVar.f = f;
            yzcVar.c(false);
        }
        n07Var.G0(n07Var.g0);
    }

    @Override
    public final boolean h1(int i) {
        return true;
    }

    @Override
    public final Bitmap i(BitmapFactory.Options options) {
        l17 l17Var = (l17) this.b;
        String str = l17Var.i;
        if (str == null) {
            str = l17Var.I;
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override
    public final Object j(ta7 ta7Var, s97 s97Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                hc7 hc7Var = (hc7) obj;
                if (ta7Var.i()) {
                    return m06.b;
                }
                ta7Var.t();
                hc7Var.f(ta7Var.t, s97Var);
                nc7.W(ta7Var, s97Var, i, new csa(0));
                return m06.b;
            default:
                return ta7Var.o(s97Var, x06.u((d67) obj), -1, -9223372036854775807L);
        }
    }

    @Override
    public final void l(int i) {
        e58 e58Var = (e58) this.b;
        if (e58Var.f == null && !e58Var.h.e()) {
            e58Var.n.c.c();
        }
        e58Var.f();
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        n98 n98Var;
        n98 n98Var2;
        int i2;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 19:
                qtb qtbVar = (qtb) obj3;
                yrc yrcVar = (yrc) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                int i3 = yrcVar.d;
                crb crbVar = (crb) yrcVar.H;
                qtbVar.d(false, true);
                uub uubVar = qtbVar.S;
                if (crbVar != uubVar.O1 && !uubVar.b2) {
                    uubVar.h1.setSelected(i3);
                    uubVar.b2 = true;
                    pr7 pr7Var = new pr7(uubVar, i3, (byte) 27);
                    ytb ytbVar = uubVar.z1;
                    crb crbVar2 = uubVar.O1;
                    if (ytbVar != null && crbVar2 != null) {
                        if (!ytbVar.l0()) {
                            pr7Var.run();
                            return;
                        }
                        crbVar2.f();
                        Utilities.g.b(new ona(uubVar, ytbVar, crbVar2.i0, crbVar2.j0, crbVar2, ytbVar.s0.getPainting().E, ytbVar.l0(), pr7Var, (byte) 2));
                        return;
                    }
                    pr7Var.run();
                    return;
                }
                return;
            case 27:
                o98 o98Var = (o98) obj3;
                yrc yrcVar2 = (yrc) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                float floatValue = ((Float) serializable).floatValue();
                Float f3 = (Float) serializable2;
                int i4 = yrcVar2.d;
                if (i4 == -1) {
                    boolean z = !o98Var.d;
                    o98Var.d = z;
                    ((a4c) view2).setChecked(z);
                    o98Var.a.j3.O(true);
                    o98Var.h0(true);
                    return;
                } else if (i4 == -2) {
                    ?? eVar = new e(null);
                    eVar.n = o98Var.n;
                    eVar.c = new fe5(o98Var, view2, (byte) 19);
                    o98Var.presentFragment((e) eVar);
                    return;
                } else if (yrcVar2.a == 5 && i4 >= 0 && i4 < o98Var.f.length) {
                    if (!uo6.a0 ? floatValue >= view2.getMeasuredWidth() - cn.M(76.0f) : floatValue <= cn.M(76.0f)) {
                        if (o98Var.f[yrcVar2.d].isEmpty()) {
                            ((g48) view2).setChecked(true);
                            o98Var.f[yrcVar2.d].add(new n98(0, 1439));
                            o98Var.g0(yrcVar2.d);
                        } else {
                            o98Var.f[yrcVar2.d].clear();
                            ((g48) view2).setChecked(false);
                        }
                        ((g48) view2).setValue(o98.k0(o98Var.f[yrcVar2.d]));
                        o98Var.h0(true);
                        return;
                    }
                    int i5 = (yrcVar2.d + 6) % 7;
                    int i6 = 0;
                    for (int i7 = 0; i7 < o98Var.f[i5].size(); i7++) {
                        if (((n98) o98Var.f[i5].get(i7)).b > i6) {
                            i6 = ((n98) o98Var.f[i5].get(i7)).b;
                        }
                    }
                    int max = Math.max(0, i6 - 1439);
                    int i8 = (yrcVar2.d + 1) % 7;
                    int i9 = 1440;
                    for (int i10 = 0; i10 < o98Var.f[i8].size(); i10++) {
                        if (((n98) o98Var.f[i8].get(i10)).a < i9) {
                            i9 = ((n98) o98Var.f[i8].get(i10)).a;
                        }
                    }
                    int i11 = i9 + 1439;
                    CharSequence charSequence = yrcVar2.m;
                    ArrayList arrayList = o98Var.f[yrcVar2.d];
                    int i12 = 0;
                    for (int i13 = 0; i13 < 7; i13++) {
                        ArrayList arrayList2 = o98Var.f[i13];
                        if (arrayList2 != null) {
                            i12 = Math.max(1, arrayList2.size()) + i12;
                        }
                    }
                    q98 q98Var = new q98(charSequence, arrayList, max, i11, 28 - i12);
                    q98Var.f = new p18(o98Var, (byte) 9);
                    q98Var.h = new t18(o98Var, yrcVar2, (byte) 12);
                    o98Var.presentFragment(q98Var);
                    return;
                } else {
                    return;
                }
            default:
                final q98 q98Var2 = (q98) obj3;
                yrc yrcVar3 = (yrc) obj;
                final View view3 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f4 = (Float) serializable;
                Float f5 = (Float) serializable2;
                int i14 = q98Var2.c;
                int i15 = q98Var2.d;
                ArrayList arrayList3 = q98Var2.b;
                int i16 = yrcVar3.d;
                if (i16 == -1) {
                    q98Var2.r = !q98Var2.r;
                    arrayList3.clear();
                    if (q98Var2.r) {
                        arrayList3.add(new n98(0, 1439));
                    }
                    a4c a4cVar = (a4c) view3;
                    boolean z2 = q98Var2.r;
                    yrcVar3.e = z2;
                    a4cVar.setChecked(z2);
                    boolean z3 = q98Var2.r;
                    if (z3) {
                        i2 = d7c.Z5;
                    } else {
                        i2 = d7c.Y5;
                    }
                    a4cVar.b(d7c.v0(null, i2, false), z3);
                    q98Var2.n.j3.O(true);
                    p18 p18Var = q98Var2.f;
                    if (p18Var != null) {
                        p18Var.run();
                        return;
                    }
                    return;
                } else if (i16 == -2) {
                    if (!arrayList3.isEmpty() && !q98Var2.g0()) {
                        int i17 = ((n98) y50.g(1, arrayList3)).b;
                        int j = Utilities.j(i17 + 30, i15 - 1, i14);
                        arrayList3.add(new n98(j, Utilities.j((i17 + 1560) / 2, i15, j + 1)));
                    } else {
                        if (q98Var2.g0()) {
                            arrayList3.clear();
                        }
                        int j2 = Utilities.j(480, i15 - 1, i14);
                        arrayList3.add(new n98(j2, Utilities.j(1200, i15, j2 + 1)));
                    }
                    p18 p18Var2 = q98Var2.f;
                    if (p18Var2 != null) {
                        p18Var2.run();
                    }
                    q98Var2.n.j3.O(true);
                    return;
                } else if (yrcVar3.a == 3 && (i = i16 / 3) >= 0 && i < arrayList3.size()) {
                    int i18 = i - 1;
                    if (i18 >= 0) {
                        n98Var = (n98) arrayList3.get(i18);
                    } else {
                        n98Var = null;
                    }
                    final n98 n98Var3 = (n98) arrayList3.get(i);
                    int i19 = i + 1;
                    if (i19 < arrayList3.size()) {
                        n98Var2 = (n98) arrayList3.get(i19);
                    } else {
                        n98Var2 = null;
                    }
                    int i20 = yrcVar3.d % 3;
                    if (i20 == 0) {
                        Activity parentActivity = q98Var2.getParentActivity();
                        String M0 = uo6.M0(2131752693, null);
                        int i21 = n98Var3.a;
                        if (n98Var != null) {
                            i14 = n98Var.b + 1;
                        }
                        el.U(parentActivity, M0, i21, i14, n98Var3.b - 1, new cxc() {
                            @Override
                            public final void a(Object obj4) {
                                byte b2 = r4;
                                n98 n98Var4 = n98Var3;
                                View view4 = view3;
                                q98 q98Var3 = q98Var2;
                                Integer num4 = (Integer) obj4;
                                switch (b2) {
                                    case 0:
                                        boolean h0 = q98Var3.h0();
                                        int intValue = num4.intValue();
                                        n98Var4.a = intValue;
                                        ((w3c) view4).w(n98.a(intValue), true);
                                        if (h0 != q98Var3.h0()) {
                                            q98Var3.n.j3.O(true);
                                        }
                                        p18 p18Var3 = q98Var3.f;
                                        if (p18Var3 != null) {
                                            p18Var3.run();
                                            return;
                                        }
                                        return;
                                    default:
                                        boolean h02 = q98Var3.h0();
                                        int intValue2 = num4.intValue();
                                        n98Var4.b = intValue2;
                                        ((w3c) view4).w(n98.a(intValue2), true);
                                        if (h02 != q98Var3.h0()) {
                                            q98Var3.n.j3.O(true);
                                        }
                                        p18 p18Var4 = q98Var3.f;
                                        if (p18Var4 != null) {
                                            p18Var4.run();
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (i20 == 1) {
                        Activity parentActivity2 = q98Var2.getParentActivity();
                        String M02 = uo6.M0(2131752699, null);
                        int i22 = n98Var3.b;
                        int i23 = n98Var3.a + 1;
                        if (n98Var2 != null) {
                            i15 = n98Var2.a - 1;
                        }
                        el.U(parentActivity2, M02, i22, i23, i15, new cxc() {
                            @Override
                            public final void a(Object obj4) {
                                byte b2 = r4;
                                n98 n98Var4 = n98Var3;
                                View view4 = view3;
                                q98 q98Var3 = q98Var2;
                                Integer num4 = (Integer) obj4;
                                switch (b2) {
                                    case 0:
                                        boolean h0 = q98Var3.h0();
                                        int intValue = num4.intValue();
                                        n98Var4.a = intValue;
                                        ((w3c) view4).w(n98.a(intValue), true);
                                        if (h0 != q98Var3.h0()) {
                                            q98Var3.n.j3.O(true);
                                        }
                                        p18 p18Var3 = q98Var3.f;
                                        if (p18Var3 != null) {
                                            p18Var3.run();
                                            return;
                                        }
                                        return;
                                    default:
                                        boolean h02 = q98Var3.h0();
                                        int intValue2 = num4.intValue();
                                        n98Var4.b = intValue2;
                                        ((w3c) view4).w(n98.a(intValue2), true);
                                        if (h02 != q98Var3.h0()) {
                                            q98Var3.n.j3.O(true);
                                        }
                                        p18 p18Var4 = q98Var3.f;
                                        if (p18Var4 != null) {
                                            p18Var4.run();
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (i20 == 2) {
                        arrayList3.remove(i);
                        if (arrayList3.isEmpty()) {
                            arrayList3.add(new n98(0, 1439));
                        }
                        q98Var2.n.j3.O(true);
                        p18 p18Var3 = q98Var2.f;
                        if (p18Var3 != null) {
                            p18Var3.run();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
        }
    }

    @Override
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
        boolean z4 = MusicPlayerService.s;
        if (z && !TextUtils.isEmpty(musicPlayerService.n)) {
            qh7 qh7Var = MediaController.x().y0;
            if (qh7Var != null) {
                musicPlayerService.a(qh7Var, true);
            }
            musicPlayerService.n = null;
        }
    }

    @Override
    public final jv6 t0() {
        return null;
    }

    @Override
    public final void u0(float f, int i) {
        byte b = this.a;
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                rw6 rw6Var = (rw6) obj;
                rw6Var.setScaleX(cn.V1(1.0f, 1.019f, f));
                rw6Var.setScaleY(cn.V1(1.0f, 1.019f, f));
                return;
            default:
                ((qz6) obj).j0();
                return;
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        int i2;
        j3a j3aVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ns6 ns6Var = (ns6) obj;
                Bundle bundle = new Bundle();
                bundle.putString("phone", ns6Var.M);
                bundle.putString("ephone", ns6Var.N);
                bundle.putString("phoneFormated", ns6Var.P);
                TLMethod_auth_resetLoginEmail tLMethod_auth_resetLoginEmail = new TLMethod_auth_resetLoginEmail();
                tLMethod_auth_resetLoginEmail.phone_number = ns6Var.P;
                tLMethod_auth_resetLoginEmail.phone_code_hash = ns6Var.Q;
                ns6Var.d0.getConnectionsManager().sendRequest(tLMethod_auth_resetLoginEmail, new ds6(ns6Var, bundle, tLMethod_auth_resetLoginEmail, (byte) 1), 10);
                return;
            case 1:
                vs6 vs6Var = (vs6) obj;
                vs6Var.H.f2(vs6Var.s, vs6Var.w, vs6Var.x);
                return;
            case 2:
                ot6 ot6Var = (ot6) obj;
                bv6 bv6Var = ot6Var.K;
                bv6Var.R1(0, true);
                TLMethod_account_deleteAccount_layer142 tLMethod_account_deleteAccount_layer142 = new TLMethod_account_deleteAccount_layer142();
                tLMethod_account_deleteAccount_layer142.reason = "Forgot password";
                i2 = ((e) bv6Var).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_deleteAccount_layer142, new qk5(ot6Var, (byte) 5), 10);
                return;
            case 24:
                ((g58) obj).run();
                return;
            default:
                m58 m58Var = ((j58) obj).b;
                SparseArray sparseArray = m58Var.M;
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                    k58 k58Var = (k58) sparseArray.valueAt(i3);
                    TLRPC.Document document = k58Var.e;
                    if (document != null) {
                        arrayList.add(document);
                        i3a i3aVar = m58Var.getMediaDataController().D0;
                        TLRPC.Document document2 = k58Var.e;
                        ArrayList arrayList2 = i3aVar.e;
                        if (document2 != null) {
                            if (!i3aVar.f) {
                                i3aVar.f(true);
                                i3aVar.f = true;
                            }
                            int i4 = 0;
                            while (true) {
                                if (i4 < arrayList2.size()) {
                                    if (((h3a) arrayList2.get(i4)).a != null && ((h3a) arrayList2.get(i4)).a.id == document2.id) {
                                        arrayList2.remove(i4);
                                    } else {
                                        i4++;
                                    }
                                }
                            }
                        }
                    }
                    if (k58Var.g != null && (j3aVar = (j3a) m58Var.getMediaDataController().d0.get(k58Var.g)) != null) {
                        j3aVar.c = true;
                        j3aVar.a();
                        int i5 = j3aVar.a;
                        mk4 I = mk4.I(i5);
                        String str = j3aVar.b;
                        I.b(str, false);
                        i57.e0(i5).l1(str, null, true);
                    }
                    if (k58Var == m58Var.K) {
                        m58Var.Q = null;
                        m58Var.K = (k58) m58Var.b.get(0);
                        m58Var.L = true;
                    }
                    m58Var.a.remove(k58Var);
                    m58Var.c.remove(k58Var);
                }
                m58Var.getMediaDataController().D0.h();
                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                    TLRPC.Document document3 = (TLRPC.Document) arrayList.get(i6);
                    TLMethod_account_saveRingtone tLMethod_account_saveRingtone = new TLMethod_account_saveRingtone();
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    tLMethod_account_saveRingtone.id = tL_inputDocument;
                    tL_inputDocument.id = document3.id;
                    tL_inputDocument.access_hash = document3.access_hash;
                    byte[] bArr = document3.file_reference;
                    tL_inputDocument.file_reference = bArr;
                    if (bArr == null) {
                        tL_inputDocument.file_reference = new byte[0];
                    }
                    tLMethod_account_saveRingtone.unsave = true;
                    m58Var.getConnectionsManager().sendRequest(tLMethod_account_saveRingtone, new jj2((byte) 0));
                }
                m58Var.k0();
                m58Var.p0();
                m58Var.e.f();
                efVar.dismiss();
                return;
        }
    }

    public gs6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void k1(ArrayList arrayList) {
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
    }

    private final void h(float f, int i) {
    }

    private final void k(float f, int i) {
    }

    @Override
    public final void A(int i, Drawable drawable) {
    }
}
