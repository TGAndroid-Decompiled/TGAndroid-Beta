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
import org.telegram.tgnet.tl.TL_map;
import org.telegram.tlgen.TLMethod_account_saveRingtone;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.webrtc.MediaSource;
import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;
public final class rq6 implements nb4, yr6, sn4, fkb, h57, cw2, z67, w67, NativeLifecycleLock.NativeDisposer, rh9, bk, kq7, ps6, aqc, ku5, l6a, vd, d18, xlc, td1 {
    public final byte a;
    public final Object b;

    public rq6(lka lkaVar) {
        this.a = (byte) 5;
        Bundle bundle = Bundle.EMPTY;
        this.b = lkaVar;
    }

    @Override
    public final void F(int i, int i2, boolean z) {
        se7 se7Var = (se7) this.b;
        if (z) {
            long j = i;
            if (se7Var.s1 != j) {
                se7Var.s1 = j;
                se7Var.m1.setText(se7.B0(j));
            }
            se7Var.A0(true);
        }
    }

    @Override
    public final boolean M1(int i) {
        return true;
    }

    @Override
    public final kp6 N0() {
        return null;
    }

    @Override
    public final void accept(Object obj) {
        ((br8) obj).b((bq8) this.b);
    }

    @Override
    public final void b(Canvas canvas) {
        ((Layout) this.b).draw(canvas);
    }

    @Override
    public final Object c(Object obj, Object obj2) {
        return e7f.b((List) ((Collection) obj2), new ls6(((xq7) this.b).f, obj));
    }

    @Override
    public final void d(f47 f47Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                Bundle bundle = Bundle.EMPTY;
                f47Var.a(i, (lka) obj);
                return;
            default:
                f47Var.f(i, (mq8) obj);
                return;
        }
    }

    @Override
    public final void dispose(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                ((MediaSource) obj).lambda$dispose$2(j);
                return;
            default:
                MediaStream.j((MediaStream) obj, j);
                return;
        }
    }

    @Override
    public final boolean e(int i, View view) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 13:
                final pe7 pe7Var = (pe7) obj;
                if (i >= pe7Var.J && i < pe7Var.K) {
                    try {
                        view.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final fc7 fc7Var = (fc7) pe7Var.y.get(i - pe7Var.J);
                    final long E0 = fc7.E0(fc7Var.k);
                    final boolean D = qi3.D(E0);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, pe7Var.getResourceProvider(), pe7Var.getParentActivity());
                    if (fc7Var.G4()) {
                        if (D) {
                            i2 = 2131747379;
                        } else {
                            i2 = 2131747404;
                        }
                        arrayList.add(wi6.M0(i2, null));
                        if (D) {
                            i3 = 2131232280;
                        } else {
                            i3 = 2131232102;
                        }
                        arrayList3.add(Integer.valueOf(i3));
                    } else {
                        o40.t(null, 2131743024, arrayList, 2131232269, arrayList3);
                    }
                    arrayList2.add(0);
                    CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[arrayList2.size()]);
                    Typeface typeface = bm.a;
                    int size = arrayList3.size();
                    int[] iArr = new int[size];
                    for (int i4 = 0; i4 < size; i4++) {
                        iArr[i4] = ((Integer) arrayList3.get(i4)).intValue();
                    }
                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                        @Override
                        public final void onClick(DialogInterface dialogInterface, int i5) {
                            e fa;
                            fc7 fc7Var2 = fc7Var;
                            boolean G4 = fc7Var2.G4();
                            e eVar = pe7.this;
                            boolean z = D;
                            long j = E0;
                            if (G4) {
                                if (z) {
                                    fa = ProfileActivity.d3(j);
                                } else {
                                    fa = zv1.fa(j);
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
                            bundle.putInt("message_id", fc7Var2.i1());
                            bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                            if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                                eVar.presentFragment(new zv1(bundle));
                            }
                        }
                    };
                    de deVar = alertDialog$Builder.a;
                    deVar.Q = charSequenceArr;
                    deVar.R = iArr;
                    deVar.N = onClickListener;
                    pe7Var.showDialog(deVar);
                }
                return false;
            default:
                nz7 nz7Var = (nz7) obj;
                if (view instanceof mz7) {
                    mz7 mz7Var = (mz7) view;
                    nz7Var.c0(mz7Var.e);
                    mz7Var.performHapticFeedback(0);
                }
                return false;
        }
    }

    @Override
    public final TLRPC.Document f(TLRPC.Document document) {
        fs6 fs6Var = (fs6) this.b;
        fs6Var.b();
        TL_map.mapIndex j = fs6Var.j();
        TLRPC.Document[] documentArr = {j.index, j.style, j.glyphs};
        for (int i = 0; i < 3; i++) {
            TLRPC.Document document2 = documentArr[i];
            if (document2.id == document.id) {
                return document2;
            }
        }
        vi6.l("MAP_DOCUMENT_GONE");
        return null;
    }

    @Override
    public final void g(br8 br8Var, g47 g47Var) {
        ((cw2) this.b).accept(br8Var);
    }

    @Override
    public final long get() {
        return ((gm3) this.b).G();
    }

    @Override
    public final void h(float f) {
        xu6 xu6Var = (xu6) this.b;
        rsc rscVar = xu6Var.f1.b;
        if (rscVar.f != f) {
            rscVar.f = f;
            rscVar.c(false);
        }
        xu6Var.G0(xu6Var.d0);
    }

    @Override
    public final Bitmap i(BitmapFactory.Options options) {
        xv6 xv6Var = (xv6) this.b;
        String str = xv6Var.i;
        if (str == null) {
            str = xv6Var.I;
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        x38 x38Var;
        x38 x38Var2;
        int i2;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 17:
                tmb tmbVar = (tmb) obj3;
                ykc ykcVar = (ykc) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                int i3 = ykcVar.d;
                hkb hkbVar = (hkb) ykcVar.H;
                tmbVar.d(false, true);
                xnb xnbVar = tmbVar.P;
                if (hkbVar != xnbVar.L1 && !xnbVar.Y1) {
                    xnbVar.e1.setSelected(i3);
                    xnbVar.Y1 = true;
                    cm7 cm7Var = new cm7(xnbVar, i3, (byte) 27);
                    bnb bnbVar = xnbVar.w1;
                    hkb hkbVar2 = xnbVar.L1;
                    if (bnbVar != null && hkbVar2 != null) {
                        if (!bnbVar.l0()) {
                            cm7Var.run();
                            return;
                        }
                        hkbVar2.f();
                        Utilities.g.b(new yga(xnbVar, bnbVar, hkbVar2.i0, hkbVar2.j0, hkbVar2, bnbVar.p0.getPainting().E, bnbVar.l0(), cm7Var, (byte) 2));
                        return;
                    }
                    cm7Var.run();
                    return;
                }
                return;
            case 26:
                y38 y38Var = (y38) obj3;
                ykc ykcVar2 = (ykc) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                float floatValue = ((Float) serializable).floatValue();
                Float f3 = (Float) serializable2;
                int i4 = ykcVar2.d;
                if (i4 == -1) {
                    boolean z = !y38Var.d;
                    y38Var.d = z;
                    ((kxb) view2).setChecked(z);
                    y38Var.a.g3.O(true);
                    y38Var.a0(true);
                    return;
                } else if (i4 == -2) {
                    ?? eVar = new e(null);
                    eVar.n = y38Var.n;
                    eVar.c = new w85(y38Var, view2, (byte) 19);
                    y38Var.presentFragment((e) eVar);
                    return;
                } else if (ykcVar2.a == 5 && i4 >= 0 && i4 < y38Var.f.length) {
                    if (!wi6.a0 ? floatValue >= view2.getMeasuredWidth() - bm.M(76.0f) : floatValue <= bm.M(76.0f)) {
                        if (y38Var.f[ykcVar2.d].isEmpty()) {
                            ((iy7) view2).setChecked(true);
                            y38Var.f[ykcVar2.d].add(new x38(0, 1439));
                            y38Var.Z(ykcVar2.d);
                        } else {
                            y38Var.f[ykcVar2.d].clear();
                            ((iy7) view2).setChecked(false);
                        }
                        ((iy7) view2).setValue(y38.d0(y38Var.f[ykcVar2.d]));
                        y38Var.a0(true);
                        return;
                    }
                    int i5 = (ykcVar2.d + 6) % 7;
                    int i6 = 0;
                    for (int i7 = 0; i7 < y38Var.f[i5].size(); i7++) {
                        if (((x38) y38Var.f[i5].get(i7)).b > i6) {
                            i6 = ((x38) y38Var.f[i5].get(i7)).b;
                        }
                    }
                    int max = Math.max(0, i6 - 1439);
                    int i8 = (ykcVar2.d + 1) % 7;
                    int i9 = 1440;
                    for (int i10 = 0; i10 < y38Var.f[i8].size(); i10++) {
                        if (((x38) y38Var.f[i8].get(i10)).a < i9) {
                            i9 = ((x38) y38Var.f[i8].get(i10)).a;
                        }
                    }
                    int i11 = i9 + 1439;
                    CharSequence charSequence = ykcVar2.m;
                    ArrayList arrayList = y38Var.f[ykcVar2.d];
                    int i12 = 0;
                    for (int i13 = 0; i13 < 7; i13++) {
                        ArrayList arrayList2 = y38Var.f[i13];
                        if (arrayList2 != null) {
                            i12 = Math.max(1, arrayList2.size()) + i12;
                        }
                    }
                    a48 a48Var = new a48(charSequence, arrayList, max, i11, 28 - i12);
                    a48Var.f = new hb7(y38Var, (byte) 29);
                    a48Var.h = new b08(y38Var, ykcVar2, (byte) 5);
                    y38Var.presentFragment(a48Var);
                    return;
                } else {
                    return;
                }
            default:
                final a48 a48Var2 = (a48) obj3;
                ykc ykcVar3 = (ykc) obj;
                final View view3 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f4 = (Float) serializable;
                Float f5 = (Float) serializable2;
                int i14 = a48Var2.c;
                int i15 = a48Var2.d;
                ArrayList arrayList3 = a48Var2.b;
                int i16 = ykcVar3.d;
                if (i16 == -1) {
                    a48Var2.r = !a48Var2.r;
                    arrayList3.clear();
                    if (a48Var2.r) {
                        arrayList3.add(new x38(0, 1439));
                    }
                    kxb kxbVar = (kxb) view3;
                    boolean z2 = a48Var2.r;
                    ykcVar3.e = z2;
                    kxbVar.setChecked(z2);
                    boolean z3 = a48Var2.r;
                    if (z3) {
                        i2 = p0c.Z5;
                    } else {
                        i2 = p0c.Y5;
                    }
                    kxbVar.b(p0c.v0(null, i2, false), z3);
                    a48Var2.n.g3.O(true);
                    hb7 hb7Var = a48Var2.f;
                    if (hb7Var != null) {
                        hb7Var.run();
                        return;
                    }
                    return;
                } else if (i16 == -2) {
                    if (!arrayList3.isEmpty() && !a48Var2.Z()) {
                        int i17 = ((x38) o40.h(1, arrayList3)).b;
                        int j = Utilities.j(i17 + 30, i15 - 1, i14);
                        arrayList3.add(new x38(j, Utilities.j((i17 + 1560) / 2, i15, j + 1)));
                    } else {
                        if (a48Var2.Z()) {
                            arrayList3.clear();
                        }
                        int j2 = Utilities.j(480, i15 - 1, i14);
                        arrayList3.add(new x38(j2, Utilities.j(1200, i15, j2 + 1)));
                    }
                    hb7 hb7Var2 = a48Var2.f;
                    if (hb7Var2 != null) {
                        hb7Var2.run();
                    }
                    a48Var2.n.g3.O(true);
                    return;
                } else if (ykcVar3.a == 3 && (i = i16 / 3) >= 0 && i < arrayList3.size()) {
                    int i18 = i - 1;
                    if (i18 >= 0) {
                        x38Var = (x38) arrayList3.get(i18);
                    } else {
                        x38Var = null;
                    }
                    final x38 x38Var3 = (x38) arrayList3.get(i);
                    int i19 = i + 1;
                    if (i19 < arrayList3.size()) {
                        x38Var2 = (x38) arrayList3.get(i19);
                    } else {
                        x38Var2 = null;
                    }
                    int i20 = ykcVar3.d % 3;
                    if (i20 == 0) {
                        Activity parentActivity = a48Var2.getParentActivity();
                        String M0 = wi6.M0(2131752725, null);
                        int i21 = x38Var3.a;
                        if (x38Var != null) {
                            i14 = x38Var.b + 1;
                        }
                        dk.U(parentActivity, M0, i21, i14, x38Var3.b - 1, new cqc() {
                            @Override
                            public final void a(Object obj4) {
                                byte b2 = r4;
                                x38 x38Var4 = x38Var3;
                                View view4 = view3;
                                a48 a48Var3 = a48Var2;
                                Integer num4 = (Integer) obj4;
                                switch (b2) {
                                    case 0:
                                        boolean a0 = a48Var3.a0();
                                        int intValue = num4.intValue();
                                        x38Var4.a = intValue;
                                        ((gxb) view4).w(x38.a(intValue), true);
                                        if (a0 != a48Var3.a0()) {
                                            a48Var3.n.g3.O(true);
                                        }
                                        hb7 hb7Var3 = a48Var3.f;
                                        if (hb7Var3 != null) {
                                            hb7Var3.run();
                                            return;
                                        }
                                        return;
                                    default:
                                        boolean a02 = a48Var3.a0();
                                        int intValue2 = num4.intValue();
                                        x38Var4.b = intValue2;
                                        ((gxb) view4).w(x38.a(intValue2), true);
                                        if (a02 != a48Var3.a0()) {
                                            a48Var3.n.g3.O(true);
                                        }
                                        hb7 hb7Var4 = a48Var3.f;
                                        if (hb7Var4 != null) {
                                            hb7Var4.run();
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (i20 == 1) {
                        Activity parentActivity2 = a48Var2.getParentActivity();
                        String M02 = wi6.M0(2131752731, null);
                        int i22 = x38Var3.b;
                        int i23 = x38Var3.a + 1;
                        if (x38Var2 != null) {
                            i15 = x38Var2.a - 1;
                        }
                        dk.U(parentActivity2, M02, i22, i23, i15, new cqc() {
                            @Override
                            public final void a(Object obj4) {
                                byte b2 = r4;
                                x38 x38Var4 = x38Var3;
                                View view4 = view3;
                                a48 a48Var3 = a48Var2;
                                Integer num4 = (Integer) obj4;
                                switch (b2) {
                                    case 0:
                                        boolean a0 = a48Var3.a0();
                                        int intValue = num4.intValue();
                                        x38Var4.a = intValue;
                                        ((gxb) view4).w(x38.a(intValue), true);
                                        if (a0 != a48Var3.a0()) {
                                            a48Var3.n.g3.O(true);
                                        }
                                        hb7 hb7Var3 = a48Var3.f;
                                        if (hb7Var3 != null) {
                                            hb7Var3.run();
                                            return;
                                        }
                                        return;
                                    default:
                                        boolean a02 = a48Var3.a0();
                                        int intValue2 = num4.intValue();
                                        x38Var4.b = intValue2;
                                        ((gxb) view4).w(x38.a(intValue2), true);
                                        if (a02 != a48Var3.a0()) {
                                            a48Var3.n.g3.O(true);
                                        }
                                        hb7 hb7Var4 = a48Var3.f;
                                        if (hb7Var4 != null) {
                                            hb7Var4.run();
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
                            arrayList3.add(new x38(0, 1439));
                        }
                        a48Var2.n.g3.O(true);
                        hb7 hb7Var3 = a48Var2.f;
                        if (hb7Var3 != null) {
                            hb7Var3.run();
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
    public final void l() {
        float f;
        bnb bnbVar = (bnb) this.b;
        TextView textView = bnbVar.R0;
        boolean a = bnbVar.e0.a();
        ImageView imageView = bnbVar.O0;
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
    public final Object m(i57 i57Var, g47 g47Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                w67 w67Var = (w67) obj;
                if (i57Var.i()) {
                    return zu5.b;
                }
                i57Var.t();
                w67Var.g(i57Var.t, g47Var);
                c77.W(i57Var, g47Var, i, new mla(0));
                return zu5.b;
            default:
                return i57Var.o(g47Var, lv5.u((p07) obj), -1, -9223372036854775807L);
        }
    }

    @Override
    public final kp6 m1() {
        return null;
    }

    @Override
    public final void o0(float f, int i) {
        byte b = this.a;
    }

    @Override
    public final void q(int i) {
        fz7 fz7Var = (fz7) this.b;
        if (fz7Var.f == null && !fz7Var.h.e()) {
            fz7Var.n.c.c();
        }
        fz7Var.f();
    }

    @Override
    public final void u(de deVar, int i) {
        sx9 sx9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 22:
                ((hz7) obj).run();
                return;
            default:
                nz7 nz7Var = ((kz7) obj).b;
                SparseArray sparseArray = nz7Var.J;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    lz7 lz7Var = (lz7) sparseArray.valueAt(i2);
                    TLRPC.Document document = lz7Var.e;
                    if (document != null) {
                        arrayList.add(document);
                        rx9 rx9Var = nz7Var.getMediaDataController().A0;
                        TLRPC.Document document2 = lz7Var.e;
                        ArrayList arrayList2 = rx9Var.e;
                        if (document2 != null) {
                            if (!rx9Var.f) {
                                rx9Var.f(true);
                                rx9Var.f = true;
                            }
                            int i3 = 0;
                            while (true) {
                                if (i3 < arrayList2.size()) {
                                    if (((qx9) arrayList2.get(i3)).a != null && ((qx9) arrayList2.get(i3)).a.id == document2.id) {
                                        arrayList2.remove(i3);
                                    } else {
                                        i3++;
                                    }
                                }
                            }
                        }
                    }
                    if (lz7Var.g != null && (sx9Var = (sx9) nz7Var.getMediaDataController().a0.get(lz7Var.g)) != null) {
                        sx9Var.c = true;
                        sx9Var.a();
                        int i4 = sx9Var.a;
                        uf4 I = uf4.I(i4);
                        String str = sx9Var.b;
                        I.b(str, false);
                        uz6.e0(i4).l1(str, null, true);
                    }
                    if (lz7Var == nz7Var.H) {
                        nz7Var.N = null;
                        nz7Var.H = (lz7) nz7Var.b.get(0);
                        nz7Var.I = true;
                    }
                    nz7Var.a.remove(lz7Var);
                    nz7Var.c.remove(lz7Var);
                }
                nz7Var.getMediaDataController().A0.h();
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    TLRPC.Document document3 = (TLRPC.Document) arrayList.get(i5);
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
                    nz7Var.getConnectionsManager().sendRequest(tLMethod_account_saveRingtone, new eh2((byte) 0));
                }
                nz7Var.d0();
                nz7Var.i0();
                nz7Var.e.f();
                deVar.dismiss();
                return;
        }
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
        boolean z4 = MusicPlayerService.s;
        if (z && !TextUtils.isEmpty(musicPlayerService.n)) {
            fc7 fc7Var = MediaController.y().v0;
            if (fc7Var != null) {
                musicPlayerService.a(fc7Var, true);
            }
            musicPlayerService.n = null;
        }
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                tq6 tq6Var = (tq6) obj;
                tq6Var.setScaleX(bm.V1(1.0f, 1.019f, f));
                tq6Var.setScaleY(bm.V1(1.0f, 1.019f, f));
                return;
            default:
                ((bu6) obj).c0();
                return;
        }
    }

    public rq6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void k2(ArrayList arrayList) {
    }

    @Override
    public final void o(ImageReceiver imageReceiver) {
    }

    private final void a(float f, int i) {
    }

    private final void k(float f, int i) {
    }

    @Override
    public final void G(int i, Drawable drawable) {
    }
}
