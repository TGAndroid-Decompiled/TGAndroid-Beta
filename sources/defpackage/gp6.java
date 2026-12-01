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
public final class gp6 implements y94, vl4, xcb, a17, ru2, s27, p27, NativeLifecycleLock.NativeDisposer, gb9, gj, em7, xn6, nhc, nq5, rv7, h0a, ed, aec, wc1 {
    public final byte a;
    public final Object b;

    public gp6(bea beaVar) {
        this.a = (byte) 3;
        Bundle bundle = Bundle.EMPTY;
        this.b = beaVar;
    }

    @Override
    public final boolean F1(int i) {
        return true;
    }

    @Override
    public final fl6 G0() {
        return null;
    }

    @Override
    public final void accept(Object obj) {
        ((al8) obj).c((ak8) this.b);
    }

    @Override
    public final void b(Canvas canvas) {
        ((Layout) this.b).draw(canvas);
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
        boolean z4 = MusicPlayerService.s;
        if (z && !TextUtils.isEmpty(musicPlayerService.n)) {
            z77 z77Var = MediaController.z().v0;
            if (z77Var != null) {
                musicPlayerService.a(z77Var, true);
            }
            musicPlayerService.n = null;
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
                final ia7 ia7Var = (ia7) obj;
                if (i >= ia7Var.J && i < ia7Var.K) {
                    try {
                        view.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final z77 z77Var = (z77) ia7Var.y.get(i - ia7Var.J);
                    final long B0 = z77.B0(z77Var.k);
                    final boolean D = bh3.D(B0);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ia7Var.getResourceProvider(), ia7Var.getParentActivity());
                    if (z77Var.w4()) {
                        if (D) {
                            i2 = 2131747505;
                        } else {
                            i2 = 2131747530;
                        }
                        arrayList.add(ue6.M0(i2, null));
                        if (D) {
                            i3 = 2131232274;
                        } else {
                            i3 = 2131232096;
                        }
                        arrayList3.add(Integer.valueOf(i3));
                    } else {
                        m00.s(null, 2131743194, arrayList, 2131232263, arrayList3);
                    }
                    arrayList2.add(0);
                    CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[arrayList2.size()]);
                    Typeface typeface = gl.a;
                    int size = arrayList3.size();
                    int[] iArr = new int[size];
                    for (int i4 = 0; i4 < size; i4++) {
                        iArr[i4] = ((Integer) arrayList3.get(i4)).intValue();
                    }
                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                        @Override
                        public final void onClick(DialogInterface dialogInterface, int i5) {
                            e fa;
                            z77 z77Var2 = z77Var;
                            boolean w4 = z77Var2.w4();
                            e eVar = ia7.this;
                            boolean z = D;
                            long j = B0;
                            if (w4) {
                                if (z) {
                                    fa = ProfileActivity.P2(j);
                                } else {
                                    fa = ov1.fa(j);
                                }
                                eVar.presentFragment(fa);
                                return;
                            }
                            Bundle bundle = new Bundle();
                            if (z) {
                                bundle.putLong("user_id", j);
                            } else {
                                bundle.putLong("chat_id", -j);
                            }
                            bundle.putInt("message_id", z77Var2.e1());
                            bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                            if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                                eVar.presentFragment(new ov1(bundle));
                            }
                        }
                    };
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.Q = charSequenceArr;
                    hdVar.R = iArr;
                    hdVar.N = onClickListener;
                    ia7Var.showDialog(hdVar);
                }
                return false;
            default:
                eu7 eu7Var = (eu7) obj;
                if (view instanceof du7) {
                    du7 du7Var = (du7) view;
                    eu7Var.b0(du7Var.e);
                    du7Var.performHapticFeedback(0);
                }
                return false;
        }
    }

    @Override
    public final Object d(Object obj, Object obj2) {
        return iye.b((List) ((Collection) obj2), new tn6(((rm7) this.b).f, obj));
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
    public final void e(zz6 zz6Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                Bundle bundle = Bundle.EMPTY;
                zz6Var.a(i, (bea) obj);
                return;
            default:
                zz6Var.f(i, (lk8) obj);
                return;
        }
    }

    @Override
    public final fl6 e1() {
        return null;
    }

    @Override
    public final void f(al8 al8Var, a07 a07Var) {
        ((ru2) this.b).accept(al8Var);
    }

    @Override
    public final void g(float f) {
        gq6 gq6Var = (gq6) this.b;
        akc akcVar = gq6Var.f1.b;
        if (akcVar.f != f) {
            akcVar.f = f;
            akcVar.c(false);
        }
        gq6Var.G0(gq6Var.d0);
    }

    @Override
    public final long get() {
        return ((th4) this.b).q();
    }

    @Override
    public final Bitmap h(BitmapFactory.Options options) {
        rr6 rr6Var = (rr6) this.b;
        String str = rr6Var.i;
        if (str == null) {
            str = rr6Var.I;
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override
    public final void i() {
        float f;
        vfb vfbVar = (vfb) this.b;
        TextView textView = vfbVar.e1;
        boolean a = vfbVar.t0.a();
        ImageView imageView = vfbVar.d1;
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
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        yx7 yx7Var;
        yx7 yx7Var2;
        int i2;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 15:
                nfb nfbVar = (nfb) obj3;
                cdc cdcVar = (cdc) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                int i3 = cdcVar.d;
                zcb zcbVar = (zcb) cdcVar.H;
                nfbVar.d(false, true);
                rgb rgbVar = nfbVar.P;
                if (zcbVar != rgbVar.L1 && !rgbVar.Y1) {
                    rgbVar.e1.setSelected(i3);
                    rgbVar.Y1 = true;
                    yh7 yh7Var = new yh7(rgbVar, i3, (byte) 21);
                    vfb vfbVar = rgbVar.w1;
                    zcb zcbVar2 = rgbVar.L1;
                    if (vfbVar != null && zcbVar2 != null) {
                        if (!vfbVar.r0()) {
                            yh7Var.run();
                            return;
                        }
                        zcbVar2.f();
                        Utilities.g.c(new taa(rgbVar, vfbVar, zcbVar2.i0, zcbVar2.j0, zcbVar2, vfbVar.E0.getPainting().E, vfbVar.r0(), yh7Var, (byte) 2));
                        return;
                    }
                    yh7Var.run();
                    return;
                }
                return;
            case 24:
                zx7 zx7Var = (zx7) obj3;
                cdc cdcVar2 = (cdc) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                float floatValue = ((Float) serializable).floatValue();
                Float f3 = (Float) serializable2;
                int i4 = cdcVar2.d;
                if (i4 == -1) {
                    boolean z = !zx7Var.d;
                    zx7Var.d = z;
                    ((wpb) view2).setChecked(z);
                    zx7Var.a.g3.O(true);
                    zx7Var.Z(true);
                    return;
                } else if (i4 == -2) {
                    ?? eVar = new e(null);
                    eVar.n = zx7Var.n;
                    eVar.c = new z55(zx7Var, view2, (byte) 15);
                    zx7Var.presentFragment((e) eVar);
                    return;
                } else if (cdcVar2.a == 5 && i4 >= 0 && i4 < zx7Var.f.length) {
                    if (!ue6.a0 ? floatValue >= view2.getMeasuredWidth() - gl.M(76.0f) : floatValue <= gl.M(76.0f)) {
                        if (zx7Var.f[cdcVar2.d].isEmpty()) {
                            ((ws7) view2).setChecked(true);
                            zx7Var.f[cdcVar2.d].add(new yx7(0, 1439));
                            zx7Var.Y(cdcVar2.d);
                        } else {
                            zx7Var.f[cdcVar2.d].clear();
                            ((ws7) view2).setChecked(false);
                        }
                        ((ws7) view2).setValue(zx7.c0(zx7Var.f[cdcVar2.d]));
                        zx7Var.Z(true);
                        return;
                    }
                    int i5 = (cdcVar2.d + 6) % 7;
                    int i6 = 0;
                    for (int i7 = 0; i7 < zx7Var.f[i5].size(); i7++) {
                        if (((yx7) zx7Var.f[i5].get(i7)).b > i6) {
                            i6 = ((yx7) zx7Var.f[i5].get(i7)).b;
                        }
                    }
                    int max = Math.max(0, i6 - 1439);
                    int i8 = (cdcVar2.d + 1) % 7;
                    int i9 = 1440;
                    for (int i10 = 0; i10 < zx7Var.f[i8].size(); i10++) {
                        if (((yx7) zx7Var.f[i8].get(i10)).a < i9) {
                            i9 = ((yx7) zx7Var.f[i8].get(i10)).a;
                        }
                    }
                    int i11 = i9 + 1439;
                    CharSequence charSequence = cdcVar2.m;
                    ArrayList arrayList = zx7Var.f[cdcVar2.d];
                    int i12 = 0;
                    for (int i13 = 0; i13 < 7; i13++) {
                        ArrayList arrayList2 = zx7Var.f[i13];
                        if (arrayList2 != null) {
                            i12 = Math.max(1, arrayList2.size()) + i12;
                        }
                    }
                    by7 by7Var = new by7(charSequence, arrayList, max, i11, 28 - i12);
                    by7Var.f = new ja7(zx7Var, (byte) 20);
                    by7Var.h = new bp7(zx7Var, cdcVar2, (byte) 16);
                    zx7Var.presentFragment(by7Var);
                    return;
                } else {
                    return;
                }
            default:
                final by7 by7Var2 = (by7) obj3;
                cdc cdcVar3 = (cdc) obj;
                final View view3 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f4 = (Float) serializable;
                Float f5 = (Float) serializable2;
                int i14 = by7Var2.c;
                int i15 = by7Var2.d;
                ArrayList arrayList3 = by7Var2.b;
                int i16 = cdcVar3.d;
                if (i16 == -1) {
                    by7Var2.r = !by7Var2.r;
                    arrayList3.clear();
                    if (by7Var2.r) {
                        arrayList3.add(new yx7(0, 1439));
                    }
                    wpb wpbVar = (wpb) view3;
                    boolean z2 = by7Var2.r;
                    cdcVar3.e = z2;
                    wpbVar.setChecked(z2);
                    boolean z3 = by7Var2.r;
                    if (z3) {
                        i2 = zsb.f6;
                    } else {
                        i2 = zsb.e6;
                    }
                    wpbVar.b(zsb.w0(null, i2, false), z3);
                    by7Var2.n.g3.O(true);
                    ja7 ja7Var = by7Var2.f;
                    if (ja7Var != null) {
                        ja7Var.run();
                        return;
                    }
                    return;
                } else if (i16 == -2) {
                    if (!arrayList3.isEmpty() && !by7Var2.Y()) {
                        int i17 = ((yx7) m00.g(1, arrayList3)).b;
                        int j = Utilities.j(i17 + 30, i15 - 1, i14);
                        arrayList3.add(new yx7(j, Utilities.j((i17 + 1560) / 2, i15, j + 1)));
                    } else {
                        if (by7Var2.Y()) {
                            arrayList3.clear();
                        }
                        int j2 = Utilities.j(480, i15 - 1, i14);
                        arrayList3.add(new yx7(j2, Utilities.j(1200, i15, j2 + 1)));
                    }
                    ja7 ja7Var2 = by7Var2.f;
                    if (ja7Var2 != null) {
                        ja7Var2.run();
                    }
                    by7Var2.n.g3.O(true);
                    return;
                } else if (cdcVar3.a == 3 && (i = i16 / 3) >= 0 && i < arrayList3.size()) {
                    int i18 = i - 1;
                    if (i18 >= 0) {
                        yx7Var = (yx7) arrayList3.get(i18);
                    } else {
                        yx7Var = null;
                    }
                    final yx7 yx7Var3 = (yx7) arrayList3.get(i);
                    int i19 = i + 1;
                    if (i19 < arrayList3.size()) {
                        yx7Var2 = (yx7) arrayList3.get(i19);
                    } else {
                        yx7Var2 = null;
                    }
                    int i20 = cdcVar3.d % 3;
                    if (i20 == 0) {
                        Activity parentActivity = by7Var2.getParentActivity();
                        String M0 = ue6.M0(2131752723, null);
                        int i21 = yx7Var3.a;
                        if (yx7Var != null) {
                            i14 = yx7Var.b + 1;
                        }
                        ij.U(parentActivity, M0, i21, i14, yx7Var3.b - 1, new phc() {
                            @Override
                            public final void a(Object obj4) {
                                byte b2 = r4;
                                yx7 yx7Var4 = yx7Var3;
                                View view4 = view3;
                                by7 by7Var3 = by7Var2;
                                Integer num4 = (Integer) obj4;
                                switch (b2) {
                                    case 0:
                                        boolean Z = by7Var3.Z();
                                        int intValue = num4.intValue();
                                        yx7Var4.a = intValue;
                                        ((spb) view4).w(yx7.a(intValue), true);
                                        if (Z != by7Var3.Z()) {
                                            by7Var3.n.g3.O(true);
                                        }
                                        ja7 ja7Var3 = by7Var3.f;
                                        if (ja7Var3 != null) {
                                            ja7Var3.run();
                                            return;
                                        }
                                        return;
                                    default:
                                        boolean Z2 = by7Var3.Z();
                                        int intValue2 = num4.intValue();
                                        yx7Var4.b = intValue2;
                                        ((spb) view4).w(yx7.a(intValue2), true);
                                        if (Z2 != by7Var3.Z()) {
                                            by7Var3.n.g3.O(true);
                                        }
                                        ja7 ja7Var4 = by7Var3.f;
                                        if (ja7Var4 != null) {
                                            ja7Var4.run();
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (i20 == 1) {
                        Activity parentActivity2 = by7Var2.getParentActivity();
                        String M02 = ue6.M0(2131752729, null);
                        int i22 = yx7Var3.b;
                        int i23 = yx7Var3.a + 1;
                        if (yx7Var2 != null) {
                            i15 = yx7Var2.a - 1;
                        }
                        ij.U(parentActivity2, M02, i22, i23, i15, new phc() {
                            @Override
                            public final void a(Object obj4) {
                                byte b2 = r4;
                                yx7 yx7Var4 = yx7Var3;
                                View view4 = view3;
                                by7 by7Var3 = by7Var2;
                                Integer num4 = (Integer) obj4;
                                switch (b2) {
                                    case 0:
                                        boolean Z = by7Var3.Z();
                                        int intValue = num4.intValue();
                                        yx7Var4.a = intValue;
                                        ((spb) view4).w(yx7.a(intValue), true);
                                        if (Z != by7Var3.Z()) {
                                            by7Var3.n.g3.O(true);
                                        }
                                        ja7 ja7Var3 = by7Var3.f;
                                        if (ja7Var3 != null) {
                                            ja7Var3.run();
                                            return;
                                        }
                                        return;
                                    default:
                                        boolean Z2 = by7Var3.Z();
                                        int intValue2 = num4.intValue();
                                        yx7Var4.b = intValue2;
                                        ((spb) view4).w(yx7.a(intValue2), true);
                                        if (Z2 != by7Var3.Z()) {
                                            by7Var3.n.g3.O(true);
                                        }
                                        ja7 ja7Var4 = by7Var3.f;
                                        if (ja7Var4 != null) {
                                            ja7Var4.run();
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
                            arrayList3.add(new yx7(0, 1439));
                        }
                        by7Var2.n.g3.O(true);
                        ja7 ja7Var3 = by7Var2.f;
                        if (ja7Var3 != null) {
                            ja7Var3.run();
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
    public final Object n(b17 b17Var, a07 a07Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                p27 p27Var = (p27) obj;
                if (b17Var.i()) {
                    return cr5.b;
                }
                b17Var.t();
                p27Var.f(b17Var.t, a07Var);
                v27.W(b17Var, a07Var, i, new afa(0));
                return cr5.b;
            default:
                return b17Var.o(a07Var, or5.u((iw6) obj), -1, -9223372036854775807L);
        }
    }

    @Override
    public final void o(int i) {
        wt7 wt7Var = (wt7) this.b;
        if (wt7Var.f == null && !wt7Var.h.e()) {
            wt7Var.n.c.c();
        }
        wt7Var.f();
    }

    @Override
    public final b8d q0(View view, b8d b8dVar) {
        dq7 dq7Var = (dq7) this.b;
        kt5 I0 = gl.I0(b8dVar, false);
        dq7Var.G = I0.d;
        dq7Var.P = b8dVar.a.f(8).d;
        view.setPadding(I0.a, view.getPaddingTop(), I0.c, 0);
        dq7Var.b1(false);
        view.post(new jp7(dq7Var, (byte) 1));
        return b8d.b;
    }

    @Override
    public final void r(hd hdVar, int i) {
        or9 or9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                ((yt7) obj).run();
                return;
            case 23:
                eu7 eu7Var = ((bu7) obj).b;
                SparseArray sparseArray = eu7Var.J;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    cu7 cu7Var = (cu7) sparseArray.valueAt(i2);
                    TLRPC.Document document = cu7Var.e;
                    if (document != null) {
                        arrayList.add(document);
                        nr9 nr9Var = eu7Var.getMediaDataController().A0;
                        TLRPC.Document document2 = cu7Var.e;
                        ArrayList arrayList2 = nr9Var.e;
                        if (document2 != null) {
                            if (!nr9Var.f) {
                                nr9Var.f(true);
                                nr9Var.f = true;
                            }
                            int i3 = 0;
                            while (true) {
                                if (i3 < arrayList2.size()) {
                                    if (((mr9) arrayList2.get(i3)).a != null && ((mr9) arrayList2.get(i3)).a.id == document2.id) {
                                        arrayList2.remove(i3);
                                    } else {
                                        i3++;
                                    }
                                }
                            }
                        }
                    }
                    if (cu7Var.g != null && (or9Var = (or9) eu7Var.getMediaDataController().a0.get(cu7Var.g)) != null) {
                        or9Var.c = true;
                        or9Var.a();
                        int i4 = or9Var.a;
                        ud4 H = ud4.H(i4);
                        String str = or9Var.b;
                        H.b(str, false);
                        nv6.d0(i4).k1(str, null, true);
                    }
                    if (cu7Var == eu7Var.H) {
                        eu7Var.N = null;
                        eu7Var.H = (cu7) eu7Var.b.get(0);
                        eu7Var.I = true;
                    }
                    eu7Var.a.remove(cu7Var);
                    eu7Var.c.remove(cu7Var);
                }
                eu7Var.getMediaDataController().A0.h();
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
                    eu7Var.getConnectionsManager().sendRequest(saveringtone, new ag2((byte) 0));
                }
                eu7Var.c0();
                eu7Var.h0();
                eu7Var.e.f();
                hdVar.dismiss();
                return;
            case 28:
                ((b18) obj).a.j2.p();
                return;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.getClass();
                sja.r = "";
                sja.w = false;
                sja.x();
                passcodeActivity.getMediaDataController().o();
                int childCount = passcodeActivity.c.getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 < childCount) {
                        View childAt = passcodeActivity.c.getChildAt(i6);
                        if (childAt instanceof qrb) {
                            xtb.X(((qrb) childAt).getTextView(), zsb.E6, null);
                        } else {
                            i6++;
                        }
                    }
                }
                kr7.e().k(51, new Object[0]);
                passcodeActivity.finishFragment();
                return;
        }
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        ((jp6) this.b).b0();
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        ka7 ka7Var = (ka7) this.b;
        if (z) {
            long j = i;
            if (ka7Var.s1 != j) {
                ka7Var.s1 = j;
                ka7Var.m1.setText(ka7.A0(j));
            }
            ka7Var.z0(true);
        }
    }

    public gp6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override
    public final void a2(ArrayList arrayList) {
    }

    @Override
    public final void B0(int i, Drawable drawable) {
    }

    @Override
    public final void D(float f, int i) {
    }
}
