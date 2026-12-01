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
public final class hp6 implements z94, wl4, adb, b17, ru2, t27, q27, NativeLifecycleLock.NativeDisposer, jb9, gj, fm7, yn6, qhc, oq5, uv7, k0a, ed, dec, wc1 {
    public final byte a;
    public final Object b;

    public hp6(eea eeaVar) {
        this.a = (byte) 3;
        Bundle bundle = Bundle.EMPTY;
        this.b = eeaVar;
    }

    @Override
    public final boolean F1(int i) {
        return true;
    }

    @Override
    public final gl6 G0() {
        return null;
    }

    @Override
    public final void accept(Object obj) {
        ((cl8) obj).c((ck8) this.b);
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
            a87 a87Var = MediaController.z().v0;
            if (a87Var != null) {
                musicPlayerService.a(a87Var, true);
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
                final ja7 ja7Var = (ja7) obj;
                if (i >= ja7Var.J && i < ja7Var.K) {
                    try {
                        view.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final a87 a87Var = (a87) ja7Var.y.get(i - ja7Var.J);
                    final long B0 = a87.B0(a87Var.k);
                    final boolean D = bh3.D(B0);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ja7Var.getResourceProvider(), ja7Var.getParentActivity());
                    if (a87Var.w4()) {
                        if (D) {
                            i2 = 2131747505;
                        } else {
                            i2 = 2131747530;
                        }
                        arrayList.add(ve6.M0(i2, null));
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
                            a87 a87Var2 = a87Var;
                            boolean w4 = a87Var2.w4();
                            e eVar = ja7.this;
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
                            bundle.putInt("message_id", a87Var2.e1());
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
                    ja7Var.showDialog(hdVar);
                }
                return false;
            default:
                hu7 hu7Var = (hu7) obj;
                if (view instanceof gu7) {
                    gu7 gu7Var = (gu7) view;
                    hu7Var.b0(gu7Var.e);
                    gu7Var.performHapticFeedback(0);
                }
                return false;
        }
    }

    @Override
    public final Object d(Object obj, Object obj2) {
        return lye.b((List) ((Collection) obj2), new un6(((sm7) this.b).f, obj));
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
    public final void e(a07 a07Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                Bundle bundle = Bundle.EMPTY;
                a07Var.a(i, (eea) obj);
                return;
            default:
                a07Var.f(i, (nk8) obj);
                return;
        }
    }

    @Override
    public final gl6 e1() {
        return null;
    }

    @Override
    public final void f(cl8 cl8Var, b07 b07Var) {
        ((ru2) this.b).accept(cl8Var);
    }

    @Override
    public final void g(float f) {
        hq6 hq6Var = (hq6) this.b;
        dkc dkcVar = hq6Var.f1.b;
        if (dkcVar.f != f) {
            dkcVar.f = f;
            dkcVar.c(false);
        }
        hq6Var.G0(hq6Var.d0);
    }

    @Override
    public final long get() {
        return ((uh4) this.b).q();
    }

    @Override
    public final Bitmap h(BitmapFactory.Options options) {
        sr6 sr6Var = (sr6) this.b;
        String str = sr6Var.i;
        if (str == null) {
            str = sr6Var.I;
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override
    public final void i() {
        float f;
        yfb yfbVar = (yfb) this.b;
        TextView textView = yfbVar.e1;
        boolean a = yfbVar.t0.a();
        ImageView imageView = yfbVar.d1;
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
        by7 by7Var;
        by7 by7Var2;
        int i2;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 15:
                qfb qfbVar = (qfb) obj3;
                fdc fdcVar = (fdc) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                int i3 = fdcVar.d;
                cdb cdbVar = (cdb) fdcVar.H;
                qfbVar.d(false, true);
                ugb ugbVar = qfbVar.P;
                if (cdbVar != ugbVar.L1 && !ugbVar.Y1) {
                    ugbVar.e1.setSelected(i3);
                    ugbVar.Y1 = true;
                    zh7 zh7Var = new zh7(ugbVar, i3, (byte) 21);
                    yfb yfbVar = ugbVar.w1;
                    cdb cdbVar2 = ugbVar.L1;
                    if (yfbVar != null && cdbVar2 != null) {
                        if (!yfbVar.r0()) {
                            zh7Var.run();
                            return;
                        }
                        cdbVar2.f();
                        Utilities.g.c(new waa(ugbVar, yfbVar, cdbVar2.i0, cdbVar2.j0, cdbVar2, yfbVar.E0.getPainting().E, yfbVar.r0(), zh7Var, (byte) 2));
                        return;
                    }
                    zh7Var.run();
                    return;
                }
                return;
            case 24:
                cy7 cy7Var = (cy7) obj3;
                fdc fdcVar2 = (fdc) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                float floatValue = ((Float) serializable).floatValue();
                Float f3 = (Float) serializable2;
                int i4 = fdcVar2.d;
                if (i4 == -1) {
                    boolean z = !cy7Var.d;
                    cy7Var.d = z;
                    ((zpb) view2).setChecked(z);
                    cy7Var.a.g3.O(true);
                    cy7Var.Z(true);
                    return;
                } else if (i4 == -2) {
                    ?? eVar = new e(null);
                    eVar.n = cy7Var.n;
                    eVar.c = new a65(cy7Var, view2, (byte) 15);
                    cy7Var.presentFragment((e) eVar);
                    return;
                } else if (fdcVar2.a == 5 && i4 >= 0 && i4 < cy7Var.f.length) {
                    if (!ve6.a0 ? floatValue >= view2.getMeasuredWidth() - gl.M(76.0f) : floatValue <= gl.M(76.0f)) {
                        if (cy7Var.f[fdcVar2.d].isEmpty()) {
                            ((zs7) view2).setChecked(true);
                            cy7Var.f[fdcVar2.d].add(new by7(0, 1439));
                            cy7Var.Y(fdcVar2.d);
                        } else {
                            cy7Var.f[fdcVar2.d].clear();
                            ((zs7) view2).setChecked(false);
                        }
                        ((zs7) view2).setValue(cy7.c0(cy7Var.f[fdcVar2.d]));
                        cy7Var.Z(true);
                        return;
                    }
                    int i5 = (fdcVar2.d + 6) % 7;
                    int i6 = 0;
                    for (int i7 = 0; i7 < cy7Var.f[i5].size(); i7++) {
                        if (((by7) cy7Var.f[i5].get(i7)).b > i6) {
                            i6 = ((by7) cy7Var.f[i5].get(i7)).b;
                        }
                    }
                    int max = Math.max(0, i6 - 1439);
                    int i8 = (fdcVar2.d + 1) % 7;
                    int i9 = 1440;
                    for (int i10 = 0; i10 < cy7Var.f[i8].size(); i10++) {
                        if (((by7) cy7Var.f[i8].get(i10)).a < i9) {
                            i9 = ((by7) cy7Var.f[i8].get(i10)).a;
                        }
                    }
                    int i11 = i9 + 1439;
                    CharSequence charSequence = fdcVar2.m;
                    ArrayList arrayList = cy7Var.f[fdcVar2.d];
                    int i12 = 0;
                    for (int i13 = 0; i13 < 7; i13++) {
                        ArrayList arrayList2 = cy7Var.f[i13];
                        if (arrayList2 != null) {
                            i12 = Math.max(1, arrayList2.size()) + i12;
                        }
                    }
                    ey7 ey7Var = new ey7(charSequence, arrayList, max, i11, 28 - i12);
                    ey7Var.f = new gg7(cy7Var, (byte) 18);
                    ey7Var.h = new cp7(cy7Var, fdcVar2, (byte) 16);
                    cy7Var.presentFragment(ey7Var);
                    return;
                } else {
                    return;
                }
            default:
                final ey7 ey7Var2 = (ey7) obj3;
                fdc fdcVar3 = (fdc) obj;
                final View view3 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f4 = (Float) serializable;
                Float f5 = (Float) serializable2;
                int i14 = ey7Var2.c;
                int i15 = ey7Var2.d;
                ArrayList arrayList3 = ey7Var2.b;
                int i16 = fdcVar3.d;
                if (i16 == -1) {
                    ey7Var2.r = !ey7Var2.r;
                    arrayList3.clear();
                    if (ey7Var2.r) {
                        arrayList3.add(new by7(0, 1439));
                    }
                    zpb zpbVar = (zpb) view3;
                    boolean z2 = ey7Var2.r;
                    fdcVar3.e = z2;
                    zpbVar.setChecked(z2);
                    boolean z3 = ey7Var2.r;
                    if (z3) {
                        i2 = ctb.f6;
                    } else {
                        i2 = ctb.e6;
                    }
                    zpbVar.b(ctb.w0(null, i2, false), z3);
                    ey7Var2.n.g3.O(true);
                    gg7 gg7Var = ey7Var2.f;
                    if (gg7Var != null) {
                        gg7Var.run();
                        return;
                    }
                    return;
                } else if (i16 == -2) {
                    if (!arrayList3.isEmpty() && !ey7Var2.Y()) {
                        int i17 = ((by7) m00.g(1, arrayList3)).b;
                        int j = Utilities.j(i17 + 30, i15 - 1, i14);
                        arrayList3.add(new by7(j, Utilities.j((i17 + 1560) / 2, i15, j + 1)));
                    } else {
                        if (ey7Var2.Y()) {
                            arrayList3.clear();
                        }
                        int j2 = Utilities.j(480, i15 - 1, i14);
                        arrayList3.add(new by7(j2, Utilities.j(1200, i15, j2 + 1)));
                    }
                    gg7 gg7Var2 = ey7Var2.f;
                    if (gg7Var2 != null) {
                        gg7Var2.run();
                    }
                    ey7Var2.n.g3.O(true);
                    return;
                } else if (fdcVar3.a == 3 && (i = i16 / 3) >= 0 && i < arrayList3.size()) {
                    int i18 = i - 1;
                    if (i18 >= 0) {
                        by7Var = (by7) arrayList3.get(i18);
                    } else {
                        by7Var = null;
                    }
                    final by7 by7Var3 = (by7) arrayList3.get(i);
                    int i19 = i + 1;
                    if (i19 < arrayList3.size()) {
                        by7Var2 = (by7) arrayList3.get(i19);
                    } else {
                        by7Var2 = null;
                    }
                    int i20 = fdcVar3.d % 3;
                    if (i20 == 0) {
                        Activity parentActivity = ey7Var2.getParentActivity();
                        String M0 = ve6.M0(2131752723, null);
                        int i21 = by7Var3.a;
                        if (by7Var != null) {
                            i14 = by7Var.b + 1;
                        }
                        ij.U(parentActivity, M0, i21, i14, by7Var3.b - 1, new shc() {
                            @Override
                            public final void a(Object obj4) {
                                byte b2 = r4;
                                by7 by7Var4 = by7Var3;
                                View view4 = view3;
                                ey7 ey7Var3 = ey7Var2;
                                Integer num4 = (Integer) obj4;
                                switch (b2) {
                                    case 0:
                                        boolean Z = ey7Var3.Z();
                                        int intValue = num4.intValue();
                                        by7Var4.a = intValue;
                                        ((vpb) view4).w(by7.a(intValue), true);
                                        if (Z != ey7Var3.Z()) {
                                            ey7Var3.n.g3.O(true);
                                        }
                                        gg7 gg7Var3 = ey7Var3.f;
                                        if (gg7Var3 != null) {
                                            gg7Var3.run();
                                            return;
                                        }
                                        return;
                                    default:
                                        boolean Z2 = ey7Var3.Z();
                                        int intValue2 = num4.intValue();
                                        by7Var4.b = intValue2;
                                        ((vpb) view4).w(by7.a(intValue2), true);
                                        if (Z2 != ey7Var3.Z()) {
                                            ey7Var3.n.g3.O(true);
                                        }
                                        gg7 gg7Var4 = ey7Var3.f;
                                        if (gg7Var4 != null) {
                                            gg7Var4.run();
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (i20 == 1) {
                        Activity parentActivity2 = ey7Var2.getParentActivity();
                        String M02 = ve6.M0(2131752729, null);
                        int i22 = by7Var3.b;
                        int i23 = by7Var3.a + 1;
                        if (by7Var2 != null) {
                            i15 = by7Var2.a - 1;
                        }
                        ij.U(parentActivity2, M02, i22, i23, i15, new shc() {
                            @Override
                            public final void a(Object obj4) {
                                byte b2 = r4;
                                by7 by7Var4 = by7Var3;
                                View view4 = view3;
                                ey7 ey7Var3 = ey7Var2;
                                Integer num4 = (Integer) obj4;
                                switch (b2) {
                                    case 0:
                                        boolean Z = ey7Var3.Z();
                                        int intValue = num4.intValue();
                                        by7Var4.a = intValue;
                                        ((vpb) view4).w(by7.a(intValue), true);
                                        if (Z != ey7Var3.Z()) {
                                            ey7Var3.n.g3.O(true);
                                        }
                                        gg7 gg7Var3 = ey7Var3.f;
                                        if (gg7Var3 != null) {
                                            gg7Var3.run();
                                            return;
                                        }
                                        return;
                                    default:
                                        boolean Z2 = ey7Var3.Z();
                                        int intValue2 = num4.intValue();
                                        by7Var4.b = intValue2;
                                        ((vpb) view4).w(by7.a(intValue2), true);
                                        if (Z2 != ey7Var3.Z()) {
                                            ey7Var3.n.g3.O(true);
                                        }
                                        gg7 gg7Var4 = ey7Var3.f;
                                        if (gg7Var4 != null) {
                                            gg7Var4.run();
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
                            arrayList3.add(new by7(0, 1439));
                        }
                        ey7Var2.n.g3.O(true);
                        gg7 gg7Var3 = ey7Var2.f;
                        if (gg7Var3 != null) {
                            gg7Var3.run();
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
    public final Object n(c17 c17Var, b07 b07Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                q27 q27Var = (q27) obj;
                if (c17Var.i()) {
                    return dr5.b;
                }
                c17Var.t();
                q27Var.f(c17Var.t, b07Var);
                w27.W(c17Var, b07Var, i, new dfa(0));
                return dr5.b;
            default:
                return c17Var.o(b07Var, pr5.u((jw6) obj), -1, -9223372036854775807L);
        }
    }

    @Override
    public final void o(int i) {
        zt7 zt7Var = (zt7) this.b;
        if (zt7Var.f == null && !zt7Var.h.e()) {
            zt7Var.n.c.c();
        }
        zt7Var.f();
    }

    @Override
    public final e8d q0(View view, e8d e8dVar) {
        gq7 gq7Var = (gq7) this.b;
        lt5 I0 = gl.I0(e8dVar, false);
        gq7Var.G = I0.d;
        gq7Var.P = e8dVar.a.f(8).d;
        view.setPadding(I0.a, view.getPaddingTop(), I0.c, 0);
        gq7Var.d1(false);
        view.post(new kp7(gq7Var, (byte) 1));
        return e8d.b;
    }

    @Override
    public final void r(hd hdVar, int i) {
        rr9 rr9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                ((bu7) obj).run();
                return;
            case 23:
                hu7 hu7Var = ((eu7) obj).b;
                SparseArray sparseArray = hu7Var.J;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    fu7 fu7Var = (fu7) sparseArray.valueAt(i2);
                    TLRPC.Document document = fu7Var.e;
                    if (document != null) {
                        arrayList.add(document);
                        qr9 qr9Var = hu7Var.getMediaDataController().A0;
                        TLRPC.Document document2 = fu7Var.e;
                        ArrayList arrayList2 = qr9Var.e;
                        if (document2 != null) {
                            if (!qr9Var.f) {
                                qr9Var.f(true);
                                qr9Var.f = true;
                            }
                            int i3 = 0;
                            while (true) {
                                if (i3 < arrayList2.size()) {
                                    if (((pr9) arrayList2.get(i3)).a != null && ((pr9) arrayList2.get(i3)).a.id == document2.id) {
                                        arrayList2.remove(i3);
                                    } else {
                                        i3++;
                                    }
                                }
                            }
                        }
                    }
                    if (fu7Var.g != null && (rr9Var = (rr9) hu7Var.getMediaDataController().a0.get(fu7Var.g)) != null) {
                        rr9Var.c = true;
                        rr9Var.a();
                        int i4 = rr9Var.a;
                        vd4 H = vd4.H(i4);
                        String str = rr9Var.b;
                        H.b(str, false);
                        ov6.d0(i4).k1(str, null, true);
                    }
                    if (fu7Var == hu7Var.H) {
                        hu7Var.N = null;
                        hu7Var.H = (fu7) hu7Var.b.get(0);
                        hu7Var.I = true;
                    }
                    hu7Var.a.remove(fu7Var);
                    hu7Var.c.remove(fu7Var);
                }
                hu7Var.getMediaDataController().A0.h();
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
                    hu7Var.getConnectionsManager().sendRequest(saveringtone, new ag2((byte) 0));
                }
                hu7Var.c0();
                hu7Var.h0();
                hu7Var.e.f();
                hdVar.dismiss();
                return;
            case 28:
                ((e18) obj).a.j2.p();
                return;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.getClass();
                vja.r = "";
                vja.w = false;
                vja.x();
                passcodeActivity.getMediaDataController().o();
                int childCount = passcodeActivity.c.getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 < childCount) {
                        View childAt = passcodeActivity.c.getChildAt(i6);
                        if (childAt instanceof trb) {
                            aub.X(((trb) childAt).getTextView(), ctb.E6, null);
                        } else {
                            i6++;
                        }
                    }
                }
                nr7.e().k(51, new Object[0]);
                passcodeActivity.finishFragment();
                return;
        }
    }

    @Override
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        ((kp6) this.b).b0();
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

    public hp6(Object obj, byte b) {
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
