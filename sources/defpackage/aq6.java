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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.ProfileActivity;
import org.webrtc.MediaSource;
import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;
public final class aq6 implements ta4, qm4, udb, u17, kv2, m37, j37, NativeLifecycleLock.NativeDisposer, cc9, oj, vm7, ro6, oic, ir5, b1a, md, afc, id1, wx4 {
    public final byte a;
    public final Object b;

    public aq6(uea ueaVar) {
        this.a = (byte) 3;
        Bundle bundle = Bundle.EMPTY;
        this.b = ueaVar;
    }

    @Override
    public final boolean C1(int i) {
        return true;
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        ((dq6) this.b).c0();
    }

    @Override
    public final am6 D0() {
        return null;
    }

    @Override
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
        boolean z4 = MusicPlayerService.s;
        if (z && !TextUtils.isEmpty(musicPlayerService.n)) {
            t87 t87Var = MediaController.y().v0;
            if (t87Var != null) {
                musicPlayerService.a(t87Var, true);
            }
            musicPlayerService.n = null;
        }
    }

    @Override
    public final void a(Canvas canvas) {
        ((Layout) this.b).draw(canvas);
    }

    @Override
    public final am6 a1() {
        return null;
    }

    @Override
    public final void accept(Object obj) {
        ((ul8) obj).c((uk8) this.b);
    }

    @Override
    public final void b(t07 t07Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                Bundle bundle = Bundle.EMPTY;
                t07Var.a(i, (uea) obj);
                return;
            default:
                t07Var.f(i, (fl8) obj);
                return;
        }
    }

    @Override
    public final boolean c(int i, View view) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                final cb7 cb7Var = (cb7) obj;
                if (i >= cb7Var.J && i < cb7Var.K) {
                    try {
                        view.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final t87 t87Var = (t87) cb7Var.y.get(i - cb7Var.J);
                    final long B0 = t87.B0(t87Var.k);
                    final boolean D = uh3.D(B0);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cb7Var.getResourceProvider(), cb7Var.getParentActivity());
                    if (t87Var.w4()) {
                        if (D) {
                            i2 = 2131747500;
                        } else {
                            i2 = 2131747525;
                        }
                        arrayList.add(pf6.M0(i2, null));
                        if (D) {
                            i3 = 2131232274;
                        } else {
                            i3 = 2131232096;
                        }
                        arrayList3.add(Integer.valueOf(i3));
                    } else {
                        z00.s(null, 2131743188, arrayList, 2131232263, arrayList3);
                    }
                    arrayList2.add(0);
                    CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[arrayList2.size()]);
                    Typeface typeface = ol.a;
                    int size = arrayList3.size();
                    int[] iArr = new int[size];
                    for (int i4 = 0; i4 < size; i4++) {
                        iArr[i4] = ((Integer) arrayList3.get(i4)).intValue();
                    }
                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                        @Override
                        public final void onClick(DialogInterface dialogInterface, int i5) {
                            e ga;
                            t87 t87Var2 = t87Var;
                            boolean w4 = t87Var2.w4();
                            e eVar = cb7.this;
                            boolean z = D;
                            long j = B0;
                            if (w4) {
                                if (z) {
                                    ga = ProfileActivity.Q2(j);
                                } else {
                                    ga = bw1.ga(j);
                                }
                                eVar.presentFragment(ga);
                                return;
                            }
                            Bundle bundle = new Bundle();
                            if (z) {
                                bundle.putLong("user_id", j);
                            } else {
                                bundle.putLong("chat_id", -j);
                            }
                            bundle.putInt("message_id", t87Var2.e1());
                            bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                            if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                                eVar.presentFragment(new bw1(bundle));
                            }
                        }
                    };
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.Q = charSequenceArr;
                    pdVar.R = iArr;
                    pdVar.N = onClickListener;
                    cb7Var.showDialog(pdVar);
                }
                return false;
            default:
                yu7 yu7Var = (yu7) obj;
                if (view instanceof xu7) {
                    xu7 xu7Var = (xu7) view;
                    yu7Var.c0(xu7Var.e);
                    xu7Var.performHapticFeedback(0);
                }
                return false;
        }
    }

    @Override
    public final Object d(Object obj, Object obj2) {
        return kze.b((List) ((Collection) obj2), new no6(((in7) this.b).f, obj));
    }

    @Override
    public final void dispose(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                ((MediaSource) obj).lambda$dispose$2(j);
                return;
            default:
                MediaStream.j((MediaStream) obj, j);
                return;
        }
    }

    @Override
    public final void e(ul8 ul8Var, u07 u07Var) {
        ((kv2) this.b).accept(ul8Var);
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        sy7 sy7Var;
        sy7 sy7Var2;
        int i2;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 15:
                kgb kgbVar = (kgb) obj3;
                cec cecVar = (cec) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                int i3 = cecVar.d;
                wdb wdbVar = (wdb) cecVar.H;
                kgbVar.d(false, true);
                ohb ohbVar = kgbVar.P;
                if (wdbVar != ohbVar.L1 && !ohbVar.Y1) {
                    ohbVar.e1.setSelected(i3);
                    ohbVar.Y1 = true;
                    ni7 ni7Var = new ni7(ohbVar, i3, (byte) 23);
                    sgb sgbVar = ohbVar.w1;
                    wdb wdbVar2 = ohbVar.L1;
                    if (sgbVar != null && wdbVar2 != null) {
                        if (!sgbVar.t0()) {
                            ni7Var.run();
                            return;
                        }
                        wdbVar2.f();
                        Utilities.g.c(new mba(ohbVar, sgbVar, wdbVar2.i0, wdbVar2.j0, wdbVar2, sgbVar.I0.getPainting().E, sgbVar.t0(), ni7Var, (byte) 2));
                        return;
                    }
                    ni7Var.run();
                    return;
                }
                return;
            case 23:
                ty7 ty7Var = (ty7) obj3;
                cec cecVar2 = (cec) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                float floatValue = ((Float) serializable).floatValue();
                Float f3 = (Float) serializable2;
                int i4 = cecVar2.d;
                if (i4 == -1) {
                    boolean z = !ty7Var.d;
                    ty7Var.d = z;
                    ((uqb) view2).setChecked(z);
                    ty7Var.a.g3.O(true);
                    ty7Var.a0(true);
                    return;
                } else if (i4 == -2) {
                    ?? eVar = new e(null);
                    eVar.n = ty7Var.n;
                    eVar.c = new u65(ty7Var, view2, (byte) 15);
                    ty7Var.presentFragment((e) eVar);
                    return;
                } else if (cecVar2.a == 5 && i4 >= 0 && i4 < ty7Var.f.length) {
                    if (!pf6.a0 ? floatValue >= view2.getMeasuredWidth() - ol.M(76.0f) : floatValue <= ol.M(76.0f)) {
                        if (ty7Var.f[cecVar2.d].isEmpty()) {
                            ((qt7) view2).setChecked(true);
                            ty7Var.f[cecVar2.d].add(new sy7(0, 1439));
                            ty7Var.Z(cecVar2.d);
                        } else {
                            ty7Var.f[cecVar2.d].clear();
                            ((qt7) view2).setChecked(false);
                        }
                        ((qt7) view2).setValue(ty7.d0(ty7Var.f[cecVar2.d]));
                        ty7Var.a0(true);
                        return;
                    }
                    int i5 = (cecVar2.d + 6) % 7;
                    int i6 = 0;
                    for (int i7 = 0; i7 < ty7Var.f[i5].size(); i7++) {
                        if (((sy7) ty7Var.f[i5].get(i7)).b > i6) {
                            i6 = ((sy7) ty7Var.f[i5].get(i7)).b;
                        }
                    }
                    int max = Math.max(0, i6 - 1439);
                    int i8 = (cecVar2.d + 1) % 7;
                    int i9 = 1440;
                    for (int i10 = 0; i10 < ty7Var.f[i8].size(); i10++) {
                        if (((sy7) ty7Var.f[i8].get(i10)).a < i9) {
                            i9 = ((sy7) ty7Var.f[i8].get(i10)).a;
                        }
                    }
                    int i11 = i9 + 1439;
                    CharSequence charSequence = cecVar2.m;
                    ArrayList arrayList = ty7Var.f[cecVar2.d];
                    int i12 = 0;
                    for (int i13 = 0; i13 < 7; i13++) {
                        ArrayList arrayList2 = ty7Var.f[i13];
                        if (arrayList2 != null) {
                            i12 = Math.max(1, arrayList2.size()) + i12;
                        }
                    }
                    vy7 vy7Var = new vy7(charSequence, arrayList, max, i11, 28 - i12);
                    vy7Var.f = new of7(ty7Var, (byte) 20);
                    vy7Var.h = new sp7(ty7Var, cecVar2, (byte) 17);
                    ty7Var.presentFragment(vy7Var);
                    return;
                } else {
                    return;
                }
            default:
                final vy7 vy7Var2 = (vy7) obj3;
                cec cecVar3 = (cec) obj;
                final View view3 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f4 = (Float) serializable;
                Float f5 = (Float) serializable2;
                int i14 = vy7Var2.c;
                int i15 = vy7Var2.d;
                ArrayList arrayList3 = vy7Var2.b;
                int i16 = cecVar3.d;
                if (i16 == -1) {
                    vy7Var2.r = !vy7Var2.r;
                    arrayList3.clear();
                    if (vy7Var2.r) {
                        arrayList3.add(new sy7(0, 1439));
                    }
                    uqb uqbVar = (uqb) view3;
                    boolean z2 = vy7Var2.r;
                    cecVar3.e = z2;
                    uqbVar.setChecked(z2);
                    boolean z3 = vy7Var2.r;
                    if (z3) {
                        i2 = xtb.f6;
                    } else {
                        i2 = xtb.e6;
                    }
                    uqbVar.b(xtb.w0(null, i2, false), z3);
                    vy7Var2.n.g3.O(true);
                    of7 of7Var = vy7Var2.f;
                    if (of7Var != null) {
                        of7Var.run();
                        return;
                    }
                    return;
                } else if (i16 == -2) {
                    if (!arrayList3.isEmpty() && !vy7Var2.Z()) {
                        int i17 = ((sy7) z00.g(1, arrayList3)).b;
                        int j = Utilities.j(i17 + 30, i15 - 1, i14);
                        arrayList3.add(new sy7(j, Utilities.j((i17 + 1560) / 2, i15, j + 1)));
                    } else {
                        if (vy7Var2.Z()) {
                            arrayList3.clear();
                        }
                        int j2 = Utilities.j(480, i15 - 1, i14);
                        arrayList3.add(new sy7(j2, Utilities.j(1200, i15, j2 + 1)));
                    }
                    of7 of7Var2 = vy7Var2.f;
                    if (of7Var2 != null) {
                        of7Var2.run();
                    }
                    vy7Var2.n.g3.O(true);
                    return;
                } else if (cecVar3.a == 3 && (i = i16 / 3) >= 0 && i < arrayList3.size()) {
                    int i18 = i - 1;
                    if (i18 >= 0) {
                        sy7Var = (sy7) arrayList3.get(i18);
                    } else {
                        sy7Var = null;
                    }
                    final sy7 sy7Var3 = (sy7) arrayList3.get(i);
                    int i19 = i + 1;
                    if (i19 < arrayList3.size()) {
                        sy7Var2 = (sy7) arrayList3.get(i19);
                    } else {
                        sy7Var2 = null;
                    }
                    int i20 = cecVar3.d % 3;
                    if (i20 == 0) {
                        Activity parentActivity = vy7Var2.getParentActivity();
                        String M0 = pf6.M0(2131752723, null);
                        int i21 = sy7Var3.a;
                        if (sy7Var != null) {
                            i14 = sy7Var.b + 1;
                        }
                        qj.U(parentActivity, M0, i21, i14, sy7Var3.b - 1, new qic() {
                            @Override
                            public final void a(Object obj4) {
                                byte b2 = r4;
                                sy7 sy7Var4 = sy7Var3;
                                View view4 = view3;
                                vy7 vy7Var3 = vy7Var2;
                                Integer num4 = (Integer) obj4;
                                switch (b2) {
                                    case 0:
                                        boolean a0 = vy7Var3.a0();
                                        int intValue = num4.intValue();
                                        sy7Var4.a = intValue;
                                        ((qqb) view4).w(sy7.a(intValue), true);
                                        if (a0 != vy7Var3.a0()) {
                                            vy7Var3.n.g3.O(true);
                                        }
                                        of7 of7Var3 = vy7Var3.f;
                                        if (of7Var3 != null) {
                                            of7Var3.run();
                                            return;
                                        }
                                        return;
                                    default:
                                        boolean a02 = vy7Var3.a0();
                                        int intValue2 = num4.intValue();
                                        sy7Var4.b = intValue2;
                                        ((qqb) view4).w(sy7.a(intValue2), true);
                                        if (a02 != vy7Var3.a0()) {
                                            vy7Var3.n.g3.O(true);
                                        }
                                        of7 of7Var4 = vy7Var3.f;
                                        if (of7Var4 != null) {
                                            of7Var4.run();
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (i20 == 1) {
                        Activity parentActivity2 = vy7Var2.getParentActivity();
                        String M02 = pf6.M0(2131752729, null);
                        int i22 = sy7Var3.b;
                        int i23 = sy7Var3.a + 1;
                        if (sy7Var2 != null) {
                            i15 = sy7Var2.a - 1;
                        }
                        qj.U(parentActivity2, M02, i22, i23, i15, new qic() {
                            @Override
                            public final void a(Object obj4) {
                                byte b2 = r4;
                                sy7 sy7Var4 = sy7Var3;
                                View view4 = view3;
                                vy7 vy7Var3 = vy7Var2;
                                Integer num4 = (Integer) obj4;
                                switch (b2) {
                                    case 0:
                                        boolean a0 = vy7Var3.a0();
                                        int intValue = num4.intValue();
                                        sy7Var4.a = intValue;
                                        ((qqb) view4).w(sy7.a(intValue), true);
                                        if (a0 != vy7Var3.a0()) {
                                            vy7Var3.n.g3.O(true);
                                        }
                                        of7 of7Var3 = vy7Var3.f;
                                        if (of7Var3 != null) {
                                            of7Var3.run();
                                            return;
                                        }
                                        return;
                                    default:
                                        boolean a02 = vy7Var3.a0();
                                        int intValue2 = num4.intValue();
                                        sy7Var4.b = intValue2;
                                        ((qqb) view4).w(sy7.a(intValue2), true);
                                        if (a02 != vy7Var3.a0()) {
                                            vy7Var3.n.g3.O(true);
                                        }
                                        of7 of7Var4 = vy7Var3.f;
                                        if (of7Var4 != null) {
                                            of7Var4.run();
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
                            arrayList3.add(new sy7(0, 1439));
                        }
                        vy7Var2.n.g3.O(true);
                        of7 of7Var3 = vy7Var2.f;
                        if (of7Var3 != null) {
                            of7Var3.run();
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
    public final void g(float f) {
        ar6 ar6Var = (ar6) this.b;
        blc blcVar = ar6Var.f1.b;
        if (blcVar.f != f) {
            blcVar.f = f;
            blcVar.c(false);
        }
        ar6Var.G0(ar6Var.d0);
    }

    @Override
    public final long get() {
        return ((co4) this.b).r();
    }

    @Override
    public final Bitmap h(BitmapFactory.Options options) {
        ls6 ls6Var = (ls6) this.b;
        String str = ls6Var.i;
        if (str == null) {
            str = ls6Var.I;
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override
    public final void i() {
        float f;
        sgb sgbVar = (sgb) this.b;
        TextView textView = sgbVar.i1;
        boolean a = sgbVar.x0.a();
        ImageView imageView = sgbVar.h1;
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
    public final Object j(Object obj) {
        nl7 nl7Var = (nl7) obj;
        return Float.valueOf(((pn4) this.b).a / 100.0f);
    }

    @Override
    public final Object l(v17 v17Var, u07 u07Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                j37 j37Var = (j37) obj;
                if (v17Var.i()) {
                    return xr5.b;
                }
                v17Var.t();
                j37Var.e(v17Var.t, u07Var);
                p37.W(v17Var, u07Var, i, new tfa(0));
                return xr5.b;
            default:
                return v17Var.o(u07Var, js5.u((cx6) obj), -1, -9223372036854775807L);
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        js9 js9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 20:
                ((su7) obj).run();
                return;
            case 22:
                yu7 yu7Var = ((vu7) obj).b;
                SparseArray sparseArray = yu7Var.J;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    wu7 wu7Var = (wu7) sparseArray.valueAt(i2);
                    TLRPC.Document document = wu7Var.e;
                    if (document != null) {
                        arrayList.add(document);
                        hs9 hs9Var = yu7Var.getMediaDataController().A0;
                        TLRPC.Document document2 = wu7Var.e;
                        ArrayList arrayList2 = hs9Var.e;
                        if (document2 != null) {
                            if (!hs9Var.f) {
                                hs9Var.f(true);
                                hs9Var.f = true;
                            }
                            int i3 = 0;
                            while (true) {
                                if (i3 < arrayList2.size()) {
                                    if (((gs9) arrayList2.get(i3)).a != null && ((gs9) arrayList2.get(i3)).a.id == document2.id) {
                                        arrayList2.remove(i3);
                                    } else {
                                        i3++;
                                    }
                                }
                            }
                        }
                    }
                    if (wu7Var.g != null && (js9Var = (js9) yu7Var.getMediaDataController().a0.get(wu7Var.g)) != null) {
                        js9Var.c = true;
                        js9Var.a();
                        int i4 = js9Var.a;
                        qe4 H = qe4.H(i4);
                        String str = js9Var.b;
                        H.b(str, false);
                        hw6.d0(i4).k1(str, null, true);
                    }
                    if (wu7Var == yu7Var.H) {
                        yu7Var.N = null;
                        yu7Var.H = (wu7) yu7Var.b.get(0);
                        yu7Var.I = true;
                    }
                    yu7Var.a.remove(wu7Var);
                    yu7Var.c.remove(wu7Var);
                }
                yu7Var.getMediaDataController().A0.h();
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    TLRPC.Document document3 = (TLRPC.Document) arrayList.get(i5);
                    TL_account.saveRingtone saveringtone = new TL_account.saveRingtone();
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    saveringtone.id = tL_inputDocument;
                    tL_inputDocument.id = document3.id;
                    tL_inputDocument.access_hash = document3.access_hash;
                    byte[] bArr = document3.file_reference;
                    tL_inputDocument.file_reference = bArr;
                    if (bArr == null) {
                        tL_inputDocument.file_reference = new byte[0];
                    }
                    saveringtone.unsave = true;
                    yu7Var.getConnectionsManager().sendRequest(saveringtone, new ng2((byte) 0));
                }
                yu7Var.d0();
                yu7Var.i0();
                yu7Var.e.f();
                pdVar.dismiss();
                return;
            case 27:
                ((v18) obj).a.n2.p();
                return;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.getClass();
                mka.q = "";
                mka.v = false;
                mka.x();
                passcodeActivity.getMediaDataController().o();
                int childCount = passcodeActivity.c.getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 < childCount) {
                        View childAt = passcodeActivity.c.getChildAt(i6);
                        if (childAt instanceof osb) {
                            vub.X(((osb) childAt).getTextView(), xtb.E6, null);
                        } else {
                            i6++;
                        }
                    }
                }
                es7.e().k(51, new Object[0]);
                passcodeActivity.finishFragment();
                return;
        }
    }

    @Override
    public final void o(int i) {
        qu7 qu7Var = (qu7) this.b;
        if (qu7Var.f == null && !qu7Var.h.e()) {
            qu7Var.n.c.c();
        }
        qu7Var.f();
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        db7 db7Var = (db7) this.b;
        if (z) {
            long j = i;
            if (db7Var.s1 != j) {
                db7Var.s1 = j;
                db7Var.m1.setText(db7.A0(j));
            }
            db7Var.z0(true);
        }
    }

    public aq6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void X1(ArrayList arrayList) {
    }

    @Override
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override
    public final void G(float f, int i) {
    }

    @Override
    public final void H(int i, Drawable drawable) {
    }
}
